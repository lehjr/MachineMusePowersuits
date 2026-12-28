package lehjr.powersuits.client.control;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.mojang.blaze3d.platform.InputConstants;
import lehjr.numina.common.base.NuminaLogger;
import lehjr.numina.common.config.ConfigHelper;
import lehjr.powersuits.client.overlay.MPSOverlay;
import lehjr.powersuits.common.constants.MPSConstants;
import net.neoforged.neoforge.client.settings.KeyModifier;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.nio.file.Files;
import java.util.Collection;
import java.util.Map;

public enum KeyMappingReaderWriter {
    INSTANCE;

    static final int CURRENT_FORMAT_VERSION = 4;
    static final String FORMAT_VERSION_KEY = "formatVersion";
    static final String SHOW_ON_HUD_KEY = "showOnHud";

    File getKeyBindConfig() {
        return new File(ConfigHelper.setupConfigFile("powersuits-keybinds.json", MPSConstants.MOD_ID).getAbsolutePath());
    }

    public Collection<MPSKeyMapping> getMPSKeyBinds() {
        return KeymappingKeyHandler.keyMappings.values();
    }

    public void writeOutKeybindSetings() {
        try {
            File file = getKeyBindConfig();
            Files.createDirectories(file.toPath().getParent());

            JsonObject kbSettings = new JsonObject();
            kbSettings.addProperty(FORMAT_VERSION_KEY, CURRENT_FORMAT_VERSION);

            for (MPSKeyMapping keyBinding : getMPSKeyBinds()) {
                kbSettings.addProperty(keyBinding.getName(), keyBinding.showOnHud);
            }

            Gson gson = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
            try (FileWriter writer = new FileWriter(file)) {
                writer.write(gson.toJson(kbSettings));
            }
        } catch (Exception e) {
            NuminaLogger.logException("Problem writing out keyconfig :(", e);
        }
    }

    public void readInKeybinds() {
        File file = getKeyBindConfig();
        if (!file.exists()) {
            writeOutKeybindSetings();
            MPSOverlay.makeKBDisplayList();
            return;
        }

        try (FileReader reader = new FileReader(file)) {
            JsonObject jsonObject = JsonParser.parseReader(reader).getAsJsonObject();
            int version = jsonObject.has(FORMAT_VERSION_KEY) ? jsonObject.get(FORMAT_VERSION_KEY).getAsInt() : 0;

            if (version == CURRENT_FORMAT_VERSION) {
                for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                    if (entry.getValue() instanceof JsonPrimitive primitive && primitive.isBoolean()) {
                        MPSKeyMapping mapping = KeymappingKeyHandler.keyMappings.get(entry.getKey());
                        if (mapping != null) {
                            mapping.showOnHud = primitive.getAsBoolean();
                        }
                    }
                }
            } else if (version == 3) {
                // One-time migration from formatVersion 3: preserve both showOnHud and bound keys into options.txt
                for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                    if (!(entry.getValue() instanceof JsonObject data)) {
                        continue;
                    }
                    String moduleGroup = data.has("moduleGroup") ? data.get("moduleGroup").getAsString() : "";
                    String migratedName = !moduleGroup.isEmpty() ? "keybinding." + moduleGroup.replace(':', '.') : entry.getKey();
                    MPSKeyMapping mapping = KeymappingKeyHandler.keyMappings.get(migratedName);
                    if (mapping != null) {
                        if (data.has(SHOW_ON_HUD_KEY)) {
                            mapping.showOnHud = data.get(SHOW_ON_HUD_KEY).getAsBoolean();
                        }
                        int keyCode = data.has("defaultKey") ? data.get("defaultKey").getAsInt() : InputConstants.UNKNOWN.getValue();
                        InputConstants.Type keyType = InputConstants.Type.KEYSYM;
                        if (data.has("keyType")) {
                            try {
                                String rawType = data.get("keyType").getAsString();
                                keyType = "KEYBOARD".equals(rawType) ? InputConstants.Type.KEYSYM : InputConstants.Type.valueOf(rawType);
                            } catch (IllegalArgumentException ignored) {
                            }
                        }
                        KeyModifier modifier = KeyModifier.NONE;
                        if (data.has("keyModifier")) {
                            try {
                                modifier = KeyModifier.valueOf(data.get("keyModifier").getAsString());
                            } catch (IllegalArgumentException ignored) {
                            }
                        }
                        InputConstants.Key key = (keyCode < 0 || (keyType == InputConstants.Type.KEYSYM && keyCode == 0))
                            ? InputConstants.UNKNOWN
                            : keyType.getOrCreate(keyCode);
                        if (key != InputConstants.UNKNOWN) {
                            mapping.setKeyModifierAndCodeInternal(modifier, key);
                        }
                    }
                }
                writeOutKeybindSetings();
            } else {
                writeOutKeybindSetings();
            }
        } catch (Exception e) {
            NuminaLogger.logException("Problem reading in keyconfig :(", e);
        }
        MPSOverlay.makeKBDisplayList();
    }
}
