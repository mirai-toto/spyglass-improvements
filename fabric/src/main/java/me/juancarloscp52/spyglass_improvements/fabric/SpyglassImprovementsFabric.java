package me.juancarloscp52.spyglass_improvements.fabric;

import me.juancarloscp52.spyglass_improvements.EquipmentSlotPackSettings;
import me.juancarloscp52.spyglass_improvements.client.SpyglassImprovementsClient;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.ResourcePackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.resources.Identifier;

public final class SpyglassImprovementsFabric implements ModInitializer {

    @Override
    public void onInitialize() {
        if (!EquipmentSlotPackSettings.isEquipmentSlotEnabled()) return;

        FabricLoader.getInstance()
            .getModContainer(SpyglassImprovementsClient.MOD_ID)
            .ifPresent(container ->
                ResourceManagerHelper.registerBuiltinResourcePack(
                    Identifier.fromNamespaceAndPath(SpyglassImprovementsClient.MOD_ID, "equipment_slot_pack"),
                    container,
                    ResourcePackActivationType.ALWAYS_ENABLED
                )
            );
    }
}
