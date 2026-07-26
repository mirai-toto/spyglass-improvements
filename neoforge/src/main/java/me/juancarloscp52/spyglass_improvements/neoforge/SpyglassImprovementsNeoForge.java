package me.juancarloscp52.spyglass_improvements.neoforge;

import me.juancarloscp52.spyglass_improvements.EquipmentSlotPackSettings;
import me.juancarloscp52.spyglass_improvements.client.SpyglassImprovementsClient;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackSelectionConfig;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PathPackResources;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.AddPackFindersEvent;

import java.nio.file.Path;
import java.util.Optional;

@Mod(SpyglassImprovementsClient.MOD_ID)
public class SpyglassImprovementsNeoForge {

    public SpyglassImprovementsNeoForge(IEventBus modEventBus) {
        if (EquipmentSlotPackSettings.isEquipmentSlotEnabled()) {
            modEventBus.addListener(this::addPackFinders);
        }
    }

    // NOTE: Pack construction APIs (PackLocationInfo, PackSelectionConfig, PathPackResources)
    // changed across NeoForge releases — verify these constructor calls compile against your pinned version.
    private void addPackFinders(AddPackFindersEvent event) {
        if (event.getPackType() != PackType.SERVER_DATA) return;

        Path packPath = ModList.get()
            .getModFileById(SpyglassImprovementsClient.MOD_ID)
            .getFile()
            .findResource("equipment_slot_pack");

        event.addRepositorySource(consumer -> {
            Pack pack = Pack.readMetaAndCreate(
                new PackLocationInfo(
                    SpyglassImprovementsClient.MOD_ID + ":equipment_slot",
                    Component.literal("Spyglass Improvements: Equipment Slot"),
                    PackSource.BUILT_IN,
                    Optional.empty()
                ),
                id -> new PathPackResources(id, packPath),
                PackType.SERVER_DATA,
                new PackSelectionConfig(true, Pack.Position.TOP, false)
            );
            if (pack != null) consumer.accept(pack);
        });
    }
}
