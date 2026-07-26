package me.juancarloscp52.spyglass_improvements.neoforge;

import me.juancarloscp52.spyglass_improvements.EquipmentSlotPackSettings;
import me.juancarloscp52.spyglass_improvements.client.SpyglassImprovementsClient;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.PackSelectionConfig;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PathPackResources;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.AddPackFindersEvent;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;

@Mod(SpyglassImprovementsClient.MOD_ID)
public class SpyglassImprovementsNeoForge {

    public SpyglassImprovementsNeoForge(IEventBus modEventBus) {
        if (EquipmentSlotPackSettings.isEquipmentSlotEnabled()) {
            modEventBus.addListener(this::addPackFinders);
        }
    }

    private void addPackFinders(AddPackFindersEvent event) {
        if (event.getPackType() != PackType.SERVER_DATA) return;

        Path packPath = ModList.get()
            .getModFileById(SpyglassImprovementsClient.MOD_ID)
            .getFile()
            .getContents()
            .getContentRoots()
            .stream()
            .map(root -> root.resolve("resourcepacks/equipment_slot_pack"))
            .filter(Files::exists)
            .findFirst()
            .orElseThrow(() -> new RuntimeException("equipment_slot_pack not found in spyglass_improvements mod file"));

        PackLocationInfo locationInfo = new PackLocationInfo(
            SpyglassImprovementsClient.MOD_ID + ":equipment_slot",
            Component.literal("Spyglass Improvements: Equipment Slot"),
            PackSource.BUILT_IN,
            Optional.empty()
        );

        Pack.ResourcesSupplier supplier = new Pack.ResourcesSupplier() {
            @Override
            public PackResources openPrimary(PackLocationInfo info) {
                return new PathPackResources(info, packPath);
            }

            @Override
            public PackResources openFull(PackLocationInfo info, Pack.Metadata metadata) {
                return new PathPackResources(info, packPath);
            }
        };

        event.addRepositorySource(consumer -> {
            Pack pack = Pack.readMetaAndCreate(
                locationInfo,
                supplier,
                PackType.SERVER_DATA,
                new PackSelectionConfig(true, Pack.Position.TOP, false)
            );
            if (pack != null) consumer.accept(pack);
        });
    }
}
