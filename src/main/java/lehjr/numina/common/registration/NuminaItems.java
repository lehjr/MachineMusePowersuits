package lehjr.numina.common.registration;

import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.constants.NuminaRegistryNames;
import lehjr.numina.common.constants.NuminaSlotBackgrounds;
import lehjr.numina.common.item.Battery;
import lehjr.numina.common.item.ComponentItem;
import lehjr.numina.common.item.NuminaArmorStandItem;
import lehjr.numina.common.item.NuminaSmithingTemplateItem;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;

import static lehjr.numina.common.registration.NuminaBlocks.CHARGING_BASE_BLOCK;

public class NuminaItems {
    public static final DeferredRegister<Item> NUMINA_ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, NuminaConstants.MOD_ID);

    // Components ---------------------------------------------------------------------------------
    public static final RegistryObject<Item> ARTIFICIAL_MUSCLE = registerComponent(NuminaRegistryNames.COMPONENT__ARTIFICIAL_MUSCLE__REGNAME.getPath());
    public static final RegistryObject<Item> CARBON_MYOFIBER = registerComponent(NuminaRegistryNames.COMPONENT__CARBON_MYOFIBER__REGNAME.getPath());
    public static final RegistryObject<Item> CAPACITOR_1 = registerComponent(NuminaRegistryNames.COMPONENT__CAPACAITOR_1__REGNAME.getPath());
    public static final RegistryObject<Item> CAPACITOR_2 = registerComponent(NuminaRegistryNames.COMPONENT__CAPACAITOR_2__REGNAME.getPath());
    public static final RegistryObject<Item> CAPACITOR_3 = registerComponent(NuminaRegistryNames.COMPONENT__CAPACAITOR_3__REGNAME.getPath());
    public static final RegistryObject<Item> CAPACITOR_4 = registerComponent(NuminaRegistryNames.COMPONENT__CAPACAITOR_4__REGNAME.getPath());
    public static final RegistryObject<Item> COMPUTER_CHIP = registerComponent(NuminaRegistryNames.COMPONENT__COMPUTER_CHIP__REGNAME.getPath());
    public static final RegistryObject<Item> CONTROL_CIRCUIT_1 = registerComponent(NuminaRegistryNames.COMPONENT__CONTROL_CIRCUIT_1__REGNAME.getPath());
    public static final RegistryObject<Item> CONTROL_CIRCUIT_2 = registerComponent(NuminaRegistryNames.COMPONENT__CONTROL_CIRCUIT_2__REGNAME.getPath());
    public static final RegistryObject<Item> CONTROL_CIRCUIT_3 = registerComponent(NuminaRegistryNames.COMPONENT__CONTROL_CIRCUIT_3__REGNAME.getPath());
    public static final RegistryObject<Item> CONTROL_CIRCUIT_4 = registerComponent(NuminaRegistryNames.COMPONENT__CONTROL_CIRCUIT_4__REGNAME.getPath());
    public static final RegistryObject<Item> FIELD_EMITTER = registerComponent(NuminaRegistryNames.COMPONENT__FIELD_EMITTER__REGNAME.getPath());
    public static final RegistryObject<Item> GLIDER_WING = registerComponent(NuminaRegistryNames.COMPONENT__GLIDER_WING__REGNAME.getPath());
    public static final RegistryObject<Item> ION_THRUSTER = registerComponent(NuminaRegistryNames.COMPONENT__ION_THRUSTER__REGNAME.getPath());
    public static final RegistryObject<Item> LASER_EMITTER = registerComponent(NuminaRegistryNames.COMPONENT__LASER_EMITTER__REGNAME.getPath());
    public static final RegistryObject<Item> MAGNET = registerComponent(NuminaRegistryNames.COMPONENT__MAGNET__REGNAME.getPath());
    public static final RegistryObject<Item> MYOFIBER_GEL = registerComponent(NuminaRegistryNames.COMPONENT__MYOFIBER_GEL__REGNAME.getPath());
    public static final RegistryObject<Item> PARACHUTE = registerComponent(NuminaRegistryNames.COMPONENT__PARACHUTE__REGNAME.getPath());
    public static final RegistryObject<Item> PLATING_IRON = registerComponent(NuminaRegistryNames.COMPONENT__PLATING_IRON__REGNAME.getPath());
    public static final RegistryObject<Item> PLATING_DIAMOND = registerComponent(NuminaRegistryNames.COMPONENT__PLATING_DIAMOND__REGNAME.getPath());
    public static final RegistryObject<Item> PLATING_NETHERITE = registerComponent(NuminaRegistryNames.COMPONENT__PLATING_NETHERITE__REGNAME.getPath());
    public static final RegistryObject<Item> RUBBER_HOSE = registerComponent(NuminaRegistryNames.COMPONENT__RUBBER_HOSE__REGNAME.getPath());
    public static final RegistryObject<Item> SERVO = registerComponent(NuminaRegistryNames.COMPONENT__SERVO__REGNAME.getPath());
    public static final RegistryObject<Item> SOLAR_PANEL = registerComponent(NuminaRegistryNames.COMPONENT__SOLAR_PANEL__REGNAME.getPath());
    public static final RegistryObject<Item> SOLENOID = registerComponent(NuminaRegistryNames.COMPONENT__SOLENOID__REGNAME.getPath());
    public static final RegistryObject<Item> WIRING_COPPER = registerComponent(NuminaRegistryNames.COMPONENT__WIRING_COPPER__REGNAME.getPath());
    public static final RegistryObject<Item> WIRING_GOLD = registerComponent(NuminaRegistryNames.COMPONENT__WIRING_GOLD__REGNAME.getPath());

    // Smithing Upgrades ==============================================================================================
    public static final RegistryObject<Item> TIER_2_SMITHING_UPGRADE_TEMPLATE = NUMINA_ITEMS.register(NuminaConstants.TIER_2_SMITHING_TEMPLATE.getPath(),
            ()-> new NuminaSmithingTemplateItem(
                    NuminaConstants.TIER_2_UPGRADE_APPLIES_TO,
                    NuminaConstants.TIER_2_UPGRADE_INGREDIENTS,
                    NuminaConstants.TIER_2_UPGRADE,
                    NuminaConstants.TIER_2_UPGRADE_BASE_SLOT_DESCRIPTION,
                    NuminaConstants.TIER_2_UPGRADE_ADDITIONS_SLOT_DESCRIPTION,
                    createItemUpgradeIconList(),
                    createNetheriteUpgradeMaterialList()));

    public static final RegistryObject<Item> TIER_3_SMITHING_UPGRADE_TEMPLATE = NUMINA_ITEMS.register(NuminaConstants.TIER_3_SMITHING_TEMPLATE.getPath(),
            ()-> new NuminaSmithingTemplateItem(
                    NuminaConstants.TIER_3_UPGRADE_APPLIES_TO,
                    NuminaConstants.TIER_3_UPGRADE_INGREDIENTS,
                    NuminaConstants.TIER_3_UPGRADE,
                    NuminaConstants.TIER_3_UPGRADE_BASE_SLOT_DESCRIPTION,
                    NuminaConstants.TIER_3_UPGRADE_ADDITIONS_SLOT_DESCRIPTION,
                    createItemUpgradeIconList(),
                    createNetheriteUpgradeMaterialList()));

    public static final RegistryObject<Item> TIER_4_SMITHING_UPGRADE_TEMPLATE = NUMINA_ITEMS.register(NuminaConstants.TIER_4_SMITHING_TEMPLATE.getPath(),
            ()-> new NuminaSmithingTemplateItem(
                    NuminaConstants.TIER_4_UPGRADE_APPLIES_TO,
                    NuminaConstants.TIER_4_UPGRADE_INGREDIENTS,
                    NuminaConstants.TIER_4_UPGRADE,
                    NuminaConstants.TIER_4_UPGRADE_BASE_SLOT_DESCRIPTION,
                    NuminaConstants.TIER_4_UPGRADE_ADDITIONS_SLOT_DESCRIPTION,
                    createItemUpgradeIconList(),
                    createNetheriteUpgradeMaterialList()));

    private static List<ResourceLocation> createItemUpgradeIconList() {
        return List.of(
                NuminaSlotBackgrounds.getSlotBackground(EquipmentSlot.HEAD).getSecond(),
                NuminaSlotBackgrounds.EMPTY_SLOT_SWORD,
                NuminaSlotBackgrounds.getSlotBackground(EquipmentSlot.CHEST).getSecond(),
                NuminaSlotBackgrounds.EMPTY_SLOT_PICKAXE,
                NuminaSlotBackgrounds.getSlotBackground(EquipmentSlot.LEGS).getSecond(),
                NuminaSlotBackgrounds.EMPTY_SLOT_AXE,
                NuminaSlotBackgrounds.getSlotBackground(EquipmentSlot.FEET).getSecond(),
                NuminaSlotBackgrounds.EMPTY_SLOT_HOE,
                NuminaSlotBackgrounds.EMPTY_SLOT_SHOVEL);
    }

    private static List<ResourceLocation> createNetheriteUpgradeMaterialList() {
        return List.of(NuminaSlotBackgrounds.EMPTY_SLOT_INGOT);
    }

    static RegistryObject<Item> registerComponent(String name) {
        return NUMINA_ITEMS.register(name, ComponentItem::new);
    }

    // Modules ------------------------------------------------------------------------------------
    // Energy Storage
    public static final RegistryObject<Item> BATTERY_1 = NUMINA_ITEMS.register(NuminaRegistryNames.MODULE_BATTERY_1__REGNAME.getPath(), ()-> new Battery(1));
    public static final RegistryObject<Item> BATTERY_2 = NUMINA_ITEMS.register(NuminaRegistryNames.MODULE_BATTERY_2__REGNAME.getPath(), ()-> new Battery(2));
    public static final RegistryObject<Item> BATTERY_3 = NUMINA_ITEMS.register(NuminaRegistryNames.MODULE_BATTERY_3__REGNAME.getPath(), ()-> new Battery(3));
    public static final RegistryObject<Item> BATTERY_4 = NUMINA_ITEMS.register(NuminaRegistryNames.MODULE_BATTERY_4__REGNAME.getPath(), ()-> new Battery(4));

    // Block Items --------------------------------------------------------------------------------
    // Charging base
    public static final RegistryObject<Item> CHARGING_BASE_ITEM = NUMINA_ITEMS.register(NuminaRegistryNames.CHARGING_BASE_REGNAME.getPath(), () -> new BlockItem(CHARGING_BASE_BLOCK.get(), new Item.Properties()));

    // Armor stand
    public static final RegistryObject<Item> ARMOR_STAND_ITEM = NUMINA_ITEMS.register(NuminaRegistryNames.ARMORSTAND_REGNAME.getPath(), () -> new NuminaArmorStandItem(new Item.Properties()));//.setISTER(() -> NuminaArmorStandItemRenderer::new)));

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, NuminaConstants.MOD_ID);

    public static final RegistryObject<CreativeModeTab> NUMINA_TAB = CREATIVE_MODE_TABS.register("creative.mode.tab",
            ()-> CreativeModeTab.builder().icon(()->new ItemStack(ARMOR_STAND_ITEM.get()))
                    .title(Component.translatable(NuminaConstants.CREATIVE_TAB_TRANSLATION_KEY))
                    .displayItems((parameters, output) -> NUMINA_ITEMS.getEntries().forEach(item -> output.accept(item.get())))
                    .build());
}
