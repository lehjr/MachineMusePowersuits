package lehjr.powersuits.client.control;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.platform.InputConstants;
import lehjr.numina.common.base.NuminaLogger;
import lehjr.numina.common.config.ConfigHelper;
import lehjr.numina.common.utils.ItemUtils;
import lehjr.powersuits.client.overlay.MPSOverlay;
import lehjr.powersuits.common.constants.MPSConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Items;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/**
 * For setting up the keybindings used in the onscreen display
 */
public enum KeyMappingReaderWriter {
    INSTANCE;
    static final String formatVersionKey = "formatVersion";
    static final String registryNameKey = "registryName";
    static final String showOnHudKey = "showOnHud";
    static final String defaultKeyKey = "defaultKey"; // :-p

    File getLegacyKeyBindConfig() {
        return new File(ConfigHelper.setupConfigFile("powersuits-keybinds.cfg", MPSConstants.MOD_ID).getAbsolutePath());
    }

    File getKeyBindConfig() {
        return new File(ConfigHelper.setupConfigFile("powersuits-keybinds.json", MPSConstants.MOD_ID).getAbsolutePath());
    }

    @SuppressWarnings("ConstantValue")
    public void writeOutKeybindSetings() {
        try {
            File file = getKeyBindConfig();
            if (!file.exists()) {
                Files.createDirectories(file.toPath().getParent());
                if (file.createNewFile()) {}
            }
            JsonObject kbSettings = new JsonObject();
            kbSettings.addProperty(formatVersionKey, 2);

            getMPSKeyBinds().forEach(keyBinding -> {
                JsonObject jsonKBSetting = new JsonObject();
                jsonKBSetting.addProperty(registryNameKey, keyBinding.registryName.toString());
                jsonKBSetting.addProperty(showOnHudKey, keyBinding.showOnHud);
                jsonKBSetting.addProperty(defaultKeyKey, keyBinding.getKey().getValue());
                kbSettings.add(keyBinding.getName(), jsonKBSetting);
            });

            if (Minecraft.getInstance().options != null && Minecraft.getInstance().options.keyMappings != null) {
                Arrays.stream(Minecraft.getInstance().options.keyMappings)
                    .filter(MPSKeyMapping.class::isInstance)
                    .map(MPSKeyMapping.class::cast)
                    .forEach(keyBinding -> {
                        JsonObject jsonKBSetting = new JsonObject();
                        jsonKBSetting.addProperty(registryNameKey, keyBinding.registryName.toString());
                        jsonKBSetting.addProperty(showOnHudKey, keyBinding.showOnHud);
                        jsonKBSetting.addProperty(defaultKeyKey, keyBinding.getKey().getValue());
                        kbSettings.add(keyBinding.getName(), jsonKBSetting);
                    });
            }
            Gson gson = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
            JsonObject jsonObject = JsonParser.parseString(kbSettings.toString()).getAsJsonObject();
            String prettyJsonString = gson.toJson(jsonObject);
            fileWriter(file, prettyJsonString, true);
        } catch (Exception e) {
            NuminaLogger.logException("Problem writing out keyconfig :(", e);
        }
    }

    public void fileWriter(File file, String string, boolean overwrite) {
        try {
            Files.createDirectories(file.toPath().getParent());
            if (overwrite || !file.exists()) {
                FileWriter fileWriter = new FileWriter(file);
                fileWriter.write(string);
                fileWriter.flush();
                fileWriter.close();
            }
        } catch (IOException e) {
            NuminaLogger.logException("failed to write keybinds: ", e);
        }
    }

    public Collection<MPSKeyMapping> getMPSKeyBinds() {
        return KeymappingKeyHandler.keyMappings.values();
    }

    public void readInKeybinds() {
        File file = getKeyBindConfig();
        if (!file.exists()) {
            readLegacyKeybinds();
            return;
        }

        try (FileReader reader = new FileReader(getKeyBindConfig())) {
            JsonObject jsonObject = JsonParser.parseReader(reader).getAsJsonObject();
            Set<Map.Entry<String, JsonElement>> elements = jsonObject.entrySet();

            if (jsonObject.has(formatVersionKey) && jsonObject.get(formatVersionKey).getAsInt() == 2) {
                NuminaLogger.logDebug("loading keybind format 2.0");

                for (Map.Entry<String, JsonElement> entry : elements) {
                    String name = entry.getKey();
                    if (!(entry.getValue() instanceof JsonObject)) continue;
                    JsonObject data = entry.getValue().getAsJsonObject();
                    boolean showOnHud = data.get(showOnHudKey).getAsBoolean();
                    int defaultKey = data.get(defaultKeyKey).getAsInt();
                    Identifier registryName = Identifier.parse(data.get(registryNameKey).getAsString());
                    KeymappingKeyHandler.registerKeyBinding(registryName, name, defaultKey, KeymappingKeyHandler.MPS_CATEGORY, showOnHud, true);
                }
            } else {
                NuminaLogger.logDebug("loading keybind format 1.2");
                for (Map.Entry<String, JsonElement> entry : elements) {
                    String name = entry.getKey();
                    boolean value = jsonObject.get(name).getAsBoolean();
                    String name1 = name
                        .replace("keybinding.powersuits.clock", "keybinding.minecraft.clock")
                        .replace("keybinding.powersuits.compass", "keybinding.minecraft.compass");
                    KeymappingKeyHandler.registerKeyBinding(ItemUtils.getRegistryName(Items.AIR), name1, InputConstants.UNKNOWN.getValue(), KeymappingKeyHandler.MPS_CATEGORY, value, true);
                }
            }
        } catch (Exception e) {
            NuminaLogger.logException("Problem reading in keyconfig :(", e);
        }
        MPSOverlay.makeKBDisplayList();
    }

    public void readLegacyKeybinds() {
        try {
            File file = getLegacyKeyBindConfig();
            if (!file.exists()) {
                NuminaLogger.logger.error("No modular power armor keybind file found.");
                writeOutKeybindSetings();
                return;
            }
            writeOutKeybindSetings();

            BufferedReader reader = new BufferedReader(new FileReader(file));
            boolean displayOnHUD = false;
            boolean toggleval = false;
            InputConstants.Key id = null;

            while (reader.ready()) {
                String line = reader.readLine();
                if (line.contains(":")) {
                    String[] exploded = line.split(":");
                    if (id == null) {
                        id = getInputByCode(Integer.parseInt(exploded[0]));
                        displayOnHUD = exploded.length > 3 && Boolean.parseBoolean(exploded[3]);
                        toggleval = exploded.length > 4 && Boolean.parseBoolean(exploded[4]);
                    } else {
                        id = null;
                    }
                } else if (line.contains("~") && id != null) {
                    String[] exploded = line.split("~");
                    Identifier regName = Identifier.fromNamespaceAndPath(MPSConstants.MOD_ID, exploded[0]);
                    boolean finalDisplayOnHUD = displayOnHUD;
                    InputConstants.Key finalId = id;
                    boolean finalToggleVal = toggleval;
                    getMPSKeyBinds().stream().filter(kb -> kb.registryName.equals(regName)).findFirst().ifPresent(kb -> {
                        kb.showOnHud = finalDisplayOnHUD;
                        if (finalId != null) kb.setKeyInternal(finalId);
                        kb.toggleVal = finalToggleVal;
                    });
                }
            }
            reader.close();
        } catch (Exception e) {
            NuminaLogger.logException("Problem reading in keyconfig :(", e);
        }
    }

    public InputConstants.Key getInputByCode(int keyCode) {
        return InputConstants.Type.KEYBOARD.getOrCreate(keyCode);
    }
}
