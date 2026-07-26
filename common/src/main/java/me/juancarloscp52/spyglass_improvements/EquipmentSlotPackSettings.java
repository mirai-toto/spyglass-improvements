package me.juancarloscp52.spyglass_improvements;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class EquipmentSlotPackSettings {

    public static boolean isEquipmentSlotEnabled() {
        File file = new File("./config/spyglass-improvements/settings.json");
        if (!file.exists()) return true;
        try (FileReader reader = new FileReader(file)) {
            JsonObject json = JsonParser.parseReader(reader).getAsJsonObject();
            if (json.has("addEquipmentSlot")) {
                return json.get("addEquipmentSlot").getAsBoolean();
            }
        } catch (IOException | IllegalStateException ignored) {
        }
        return true;
    }
}
