package lehjr.numina.common.constants;

import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import org.jspecify.annotations.Nullable;

import java.util.EnumMap;
import java.util.Map;

public class NuminaSlotBackgrounds {
    // Vanilla locations
    public static final Identifier EMPTY_ARMOR_SLOT_HELMET = Identifier.withDefaultNamespace("container/slot/helmet");
    public static final Identifier EMPTY_ARMOR_SLOT_CHESTPLATE = Identifier.withDefaultNamespace("container/slot/chestplate");
    public static final Identifier EMPTY_ARMOR_SLOT_LEGGINGS = Identifier.withDefaultNamespace("container/slot/leggings");
    public static final Identifier EMPTY_ARMOR_SLOT_BOOTS = Identifier.withDefaultNamespace("container/slot/boots");
    public static final Identifier EMPTY_ARMOR_SLOT_SHIELD = Identifier.withDefaultNamespace("container/slot/shield");

    public static final Identifier EMPTY_SLOT_HOE = Identifier.withDefaultNamespace("container/slot/hoe");
    public static final Identifier EMPTY_SLOT_AXE = Identifier.withDefaultNamespace("container/slot/axe");
    public static final Identifier EMPTY_SLOT_SWORD = Identifier.withDefaultNamespace("container/slot/sword");
    public static final Identifier EMPTY_SLOT_SHOVEL = Identifier.withDefaultNamespace("container/slot/shovel");
    public static final Identifier EMPTY_SLOT_PICKAXE = Identifier.withDefaultNamespace("container/slot/pickaxe");
    public static final Identifier EMPTY_SLOT_INGOT = Identifier.withDefaultNamespace("container/slot/ingot");

    public static final Identifier ENERGY_STORAGE_ICON = registerSlotBackground("container/slot/energystorage");
    public static final Identifier ENERGY_GENERATION_ICON = registerSlotBackground("container/slot/energygeneration");
    public static final Identifier FLUID_STORAGE_ICON = registerSlotBackground("container/slot/droplet");

    private static final Map<EquipmentSlot, Identifier> ARMOR_SLOT_TEXTURES = new EnumMap<>(EquipmentSlot.class) {{
        put(EquipmentSlot.HEAD, EMPTY_ARMOR_SLOT_HELMET);
        put(EquipmentSlot.CHEST, EMPTY_ARMOR_SLOT_CHESTPLATE);
        put(EquipmentSlot.LEGS, EMPTY_ARMOR_SLOT_LEGGINGS);
        put(EquipmentSlot.FEET, EMPTY_ARMOR_SLOT_BOOTS);
        put(EquipmentSlot.OFFHAND, EMPTY_ARMOR_SLOT_SHIELD);
        put(EquipmentSlot.MAINHAND, EMPTY_SLOT_SWORD);
    }};

    @Nullable
    public static Identifier getSlotSprite(EquipmentSlot slotType) {
        return ARMOR_SLOT_TEXTURES.get(slotType);
    }

    private static final Map<ModuleCategory, Identifier> slotSprites = new EnumMap<>(ModuleCategory.class) {{
        put(ModuleCategory.PICKAXE, EMPTY_SLOT_PICKAXE);
        put(ModuleCategory.SHOVEL, EMPTY_SLOT_SHOVEL);
        put(ModuleCategory.AXE, EMPTY_SLOT_AXE);
        put(ModuleCategory.HOE, EMPTY_SLOT_HOE);
        put(ModuleCategory.ARMOR, EMPTY_ARMOR_SLOT_SHIELD);
        put(ModuleCategory.ENERGY_STORAGE, ENERGY_STORAGE_ICON);
        put(ModuleCategory.ENERGY_GENERATION, ENERGY_GENERATION_ICON);
        put(ModuleCategory.FLUID_STORAGE, FLUID_STORAGE_ICON);
    }};

    @Nullable
    public static Identifier getIconSpriteForCategory(ModuleCategory category) {
        return slotSprites.get(category);
    }

    private static Identifier registerSlotBackground(String name) {
        return Identifier.fromNamespaceAndPath(NuminaConstants.MOD_ID, name);
    }
}
