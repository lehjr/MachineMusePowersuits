package lehjr.powersuits.client.control;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.platform.InputConstants;
import lehjr.numina.common.base.NuminaLogger;
import lehjr.numina.common.config.ConfigHelper;
import lehjr.powersuits.client.overlay.MPSOverlay;
import lehjr.powersuits.common.constants.MPSConstants;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.settings.KeyModifier;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.nio.file.Files;
import java.util.Collection;
import java.util.Map;

public enum KeyMappingReaderWriter {
    INSTANCE;

    static final int CURRENT_FORMAT_VERSION = 3;
    static final String FORMAT_VERSION_KEY = "formatVersion";
    static final String REGISTRY_NAME_KEY = "registryName";
    static final String MODULE_GROUP_KEY = "moduleGroup";
    static final String SHOW_ON_HUD_KEY = "showOnHud";
    static final String DEFAULT_KEY_KEY = "defaultKey";
    static final String KEY_TYPE_KEY = "keyType";
    static final String KEY_MODIFIER_KEY = "keyModifier";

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
                JsonObject jsonKBSetting = new JsonObject();
                jsonKBSetting.addProperty(REGISTRY_NAME_KEY, keyBinding.registryName.toString());
                jsonKBSetting.addProperty(MODULE_GROUP_KEY, keyBinding.moduleGroup);
                jsonKBSetting.addProperty(SHOW_ON_HUD_KEY, keyBinding.showOnHud);
                jsonKBSetting.addProperty(DEFAULT_KEY_KEY, keyBinding.getKey().getValue());
                jsonKBSetting.addProperty(KEY_TYPE_KEY, keyBinding.getKey().getType().name());
                jsonKBSetting.addProperty(KEY_MODIFIER_KEY, keyBinding.getKeyModifier().name());
                kbSettings.add(keyBinding.getName(), jsonKBSetting);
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

            if (jsonObject.has(FORMAT_VERSION_KEY) && jsonObject.get(FORMAT_VERSION_KEY).getAsInt() == CURRENT_FORMAT_VERSION) {
                for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                    if (!(entry.getValue() instanceof JsonObject data)) {
                        continue;
                    }
                    boolean showOnHud = data.has(SHOW_ON_HUD_KEY) && data.get(SHOW_ON_HUD_KEY).getAsBoolean();
                    int keyCode = data.has(DEFAULT_KEY_KEY) ? data.get(DEFAULT_KEY_KEY).getAsInt() : InputConstants.UNKNOWN.getValue();
                    ResourceLocation registryName = ResourceLocation.parse(data.get(REGISTRY_NAME_KEY).getAsString());
                    String moduleGroup = data.has(MODULE_GROUP_KEY) ? data.get(MODULE_GROUP_KEY).getAsString() : registryName.toString();
                    String migratedName = "keybinding." + moduleGroup.replace(':', '.');

                    InputConstants.Type keyType = InputConstants.Type.KEYSYM;
                    if (data.has(KEY_TYPE_KEY)) {
                        try {
                            String rawType = data.get(KEY_TYPE_KEY).getAsString();
                            // Support reading 26.3's "KEYBOARD" enum name as well as 1.20.1's "KEYSYM"
                            keyType = "KEYBOARD".equals(rawType) ? InputConstants.Type.KEYSYM : InputConstants.Type.valueOf(rawType);
                        } catch (IllegalArgumentException ignored) {
                        }
                    }

                    KeyModifier modifier = KeyModifier.NONE;
                    if (data.has(KEY_MODIFIER_KEY)) {
                        try {
                            modifier = KeyModifier.valueOf(data.get(KEY_MODIFIER_KEY).getAsString());
                        } catch (IllegalArgumentException ignored) {
                        }
                    }

                    InputConstants.Key key = (keyCode < 0 || (keyType == InputConstants.Type.KEYSYM && keyCode == 0))
                            ? InputConstants.UNKNOWN
                            : keyType.getOrCreate(keyCode);

                    KeymappingKeyHandler.registerKeyBinding(
                            registryName,
                            moduleGroup,
                            migratedName,
                            key,
                            modifier,
                            KeymappingKeyHandler.MPS_CATEGORY,
                            showOnHud,
                            true
                    );
                }
            } else {
                writeOutKeybindSetings();
            }
        } catch (Exception e) {
            NuminaLogger.logException("Problem reading in keyconfig :(", e);
        }
        MPSOverlay.makeKBDisplayList();
    }
}
