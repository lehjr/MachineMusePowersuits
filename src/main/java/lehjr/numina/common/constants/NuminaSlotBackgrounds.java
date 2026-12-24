package lehjr.numina.common.constants;

import com.mojang.datafixers.util.Pair;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.inventory.InventoryMenu;

import javax.annotation.Nullable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NuminaSlotBackgrounds {
    public static final ResourceLocation EMPTY_SLOT_HOE = ResourceLocation.withDefaultNamespace("item/empty_slot_hoe");
    public static final ResourceLocation EMPTY_SLOT_AXE = ResourceLocation.withDefaultNamespace("item/empty_slot_axe");
    public static final ResourceLocation EMPTY_SLOT_SWORD = ResourceLocation.withDefaultNamespace("item/empty_slot_sword");
    public static final ResourceLocation EMPTY_SLOT_SHOVEL = ResourceLocation.withDefaultNamespace("item/empty_slot_shovel");
    public static final ResourceLocation EMPTY_SLOT_PICKAXE = ResourceLocation.withDefaultNamespace("item/empty_slot_pickaxe");
    public static final ResourceLocation EMPTY_SLOT_INGOT = ResourceLocation.withDefaultNamespace("item/empty_slot_ingot");

    public static final ResourceLocation ENERGY_STORAGE_ICON = registerSlotBackground("icons/energystorage");
    public static final ResourceLocation ENERGY_GENERATION_ICON = registerSlotBackground("icons/energygeneration");
    public static final ResourceLocation FLUID_STORAGE_ICON = registerSlotBackground("icons/droplet");

    public static final ResourceLocation SLOT_BACKGROUND = ResourceLocation.fromNamespaceAndPath(NuminaConstants.MOD_ID, "textures/gui/sprites/container/slot/slot_rect.png");

    public static final Map<EquipmentSlot, ResourceLocation> ARMOR_SLOT_TEXTURES = new HashMap<>(){{
        put(EquipmentSlot.HEAD, InventoryMenu.EMPTY_ARMOR_SLOT_HELMET);
        put(EquipmentSlot.CHEST, InventoryMenu.EMPTY_ARMOR_SLOT_CHESTPLATE);
        put(EquipmentSlot.LEGS, InventoryMenu.EMPTY_ARMOR_SLOT_LEGGINGS);
        put(EquipmentSlot.FEET, InventoryMenu.EMPTY_ARMOR_SLOT_BOOTS);
        put(EquipmentSlot.OFFHAND, InventoryMenu.EMPTY_ARMOR_SLOT_SHIELD);
        put(EquipmentSlot.MAINHAND, EMPTY_SLOT_SWORD);
    }};

    public static final Pair<ResourceLocation, ResourceLocation> getSlotBackground(EquipmentSlot slotType) {
        return Pair.of(InventoryMenu.BLOCK_ATLAS, ARMOR_SLOT_TEXTURES.get(slotType));
    }

    static final Map<ModuleCategory, Pair<ResourceLocation, ResourceLocation>> slotBackgrounds = new HashMap<>(){{
        put(ModuleCategory.PICKAXE, Pair.of(InventoryMenu.BLOCK_ATLAS, EMPTY_SLOT_PICKAXE));
        put(ModuleCategory.SHOVEL, Pair.of(InventoryMenu.BLOCK_ATLAS, EMPTY_SLOT_SHOVEL));
        put(ModuleCategory.AXE, Pair.of(InventoryMenu.BLOCK_ATLAS, EMPTY_SLOT_AXE));
        put(ModuleCategory.HOE, Pair.of(InventoryMenu.BLOCK_ATLAS, EMPTY_SLOT_HOE));

        put(ModuleCategory.ARMOR, Pair.of(InventoryMenu.BLOCK_ATLAS, InventoryMenu.EMPTY_ARMOR_SLOT_SHIELD));

        put(ModuleCategory.ENERGY_STORAGE, Pair.of(InventoryMenu.BLOCK_ATLAS, ENERGY_STORAGE_ICON));
        put(ModuleCategory.ENERGY_GENERATION, Pair.of(InventoryMenu.BLOCK_ATLAS, ENERGY_GENERATION_ICON));
        put(ModuleCategory.FLUID_STORAGE, Pair.of(InventoryMenu.BLOCK_ATLAS, FLUID_STORAGE_ICON));
    }};

    @Nullable
    public static Pair<ResourceLocation, ResourceLocation> getIconLocationPairForCategory(ModuleCategory category) {
        if(slotBackgrounds.containsKey(category)) {
            return slotBackgrounds.get(category);
        }
        return null;
    }

    private static ResourceLocation registerSlotBackground(String name) {
        return ResourceLocation.fromNamespaceAndPath(NuminaConstants.MOD_ID, name);
    }

    public static List<ResourceLocation> createItemUpgradeIconList() {
        return List.of(
                getSlotBackground(EquipmentSlot.HEAD).getSecond(),
                EMPTY_SLOT_SWORD,
                getSlotBackground(EquipmentSlot.CHEST).getSecond(),
                EMPTY_SLOT_PICKAXE,
                getSlotBackground(EquipmentSlot.LEGS).getSecond(),
                EMPTY_SLOT_AXE,
                getSlotBackground(EquipmentSlot.FEET).getSecond(),
                EMPTY_SLOT_HOE,
                EMPTY_SLOT_SHOVEL);
    }
}
