package lehjr.numina.common.registration;

import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.constants.NuminaRegistryNames;
import lehjr.numina.common.constants.NuminaSlotBackgrounds;
import lehjr.numina.common.item.Battery;
import lehjr.numina.common.item.ComponentItem;
import lehjr.numina.common.item.NuminaArmorStandItem;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SmithingTemplateItem;
import net.minecraft.world.item.component.ItemContainerContents;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import javax.annotation.Nonnull;
import java.util.List;
import java.util.function.Supplier;

public class NuminaItems {
    public static final DeferredRegister.Items NUMINA_ITEMS = DeferredRegister.createItems(NuminaConstants.MOD_ID);

    // Block Items --------------------------------------------------------------------------------
    // Charging base
    public static final DeferredHolder<Item, BlockItem> CHARGING_BASE_ITEM = NUMINA_ITEMS.register(NuminaRegistryNames.CHARGING_BASE_REGNAME.getPath(),
            () -> new BlockItem(NuminaBlocks.CHARGING_BASE_BLOCK.get(), new Item.Properties().stacksTo(1)
                .component(DataComponents.CONTAINER, ItemContainerContents.EMPTY)
                .component(NuminaCodecs.ENERGY, 0)));
    // Armor Stand --------------------------------------------------------------------------------
    public static final DeferredHolder<Item, NuminaArmorStandItem> ARMOR_STAND_ITEM = NUMINA_ITEMS.register(NuminaRegistryNames.ARMORSTAND_REGNAME.getPath(),
            () -> new NuminaArmorStandItem(new Item.Properties()));//.setISTER(() -> NuminaArmorStandItemRenderer::new)));

    // Modules ------------------------------------------------------------------------------------
    // Energy Storage
    public static final DeferredHolder<Item, Battery> BATTERY_1 = registerBattery(NuminaRegistryNames.MODULE_BATTERY_1__REGNAME);
    public static final DeferredHolder<Item, Battery> BATTERY_2 = registerBattery(NuminaRegistryNames.MODULE_BATTERY_2__REGNAME);
    public static final DeferredHolder<Item, Battery> BATTERY_3 = registerBattery(NuminaRegistryNames.MODULE_BATTERY_3__REGNAME);
    public static final DeferredHolder<Item, Battery> BATTERY_4 = registerBattery(NuminaRegistryNames.MODULE_BATTERY_4__REGNAME);

    // Components ---------------------------------------------------------------------------------
    public static final DeferredHolder<Item, ComponentItem> ARTIFICIAL_MUSCLE = registerComponent(NuminaRegistryNames.COMPONENT__ARTIFICIAL_MUSCLE__REGNAME);
    public static final DeferredHolder<Item, ComponentItem> CARBON_MYOFIBER = registerComponent(NuminaRegistryNames.COMPONENT__CARBON_MYOFIBER__REGNAME);
    public static final DeferredHolder<Item, ComponentItem> CAPACITOR_1 = registerComponent(NuminaRegistryNames.COMPONENT__CAPACAITOR_1__REGNAME);
    public static final DeferredHolder<Item, ComponentItem> CAPACITOR_2 = registerComponent(NuminaRegistryNames.COMPONENT__CAPACAITOR_2__REGNAME);
    public static final DeferredHolder<Item, ComponentItem> CAPACITOR_3 = registerComponent(NuminaRegistryNames.COMPONENT__CAPACAITOR_3__REGNAME);
    public static final DeferredHolder<Item, ComponentItem> CAPACITOR_4 = registerComponent(NuminaRegistryNames.COMPONENT__CAPACAITOR_4__REGNAME);
    public static final DeferredHolder<Item, ComponentItem> COMPUTER_CHIP = registerComponent(NuminaRegistryNames.COMPONENT__COMPUTER_CHIP__REGNAME);
    public static final DeferredHolder<Item, ComponentItem> CONTROL_CIRCUIT_1 = registerComponent(NuminaRegistryNames.COMPONENT__CONTROL_CIRCUIT_1__REGNAME);
    public static final DeferredHolder<Item, ComponentItem> CONTROL_CIRCUIT_2 = registerComponent(NuminaRegistryNames.COMPONENT__CONTROL_CIRCUIT_2__REGNAME);
    public static final DeferredHolder<Item, ComponentItem> CONTROL_CIRCUIT_3 = registerComponent(NuminaRegistryNames.COMPONENT__CONTROL_CIRCUIT_3__REGNAME);
    public static final DeferredHolder<Item, ComponentItem> CONTROL_CIRCUIT_4 = registerComponent(NuminaRegistryNames.COMPONENT__CONTROL_CIRCUIT_4__REGNAME);
    public static final DeferredHolder<Item, ComponentItem> FIELD_EMITTER = registerComponent(NuminaRegistryNames.COMPONENT__FIELD_EMITTER__REGNAME);
    public static final DeferredHolder<Item, ComponentItem> GLIDER_WING = registerComponent(NuminaRegistryNames.COMPONENT__GLIDER_WING__REGNAME);
    public static final DeferredHolder<Item, ComponentItem> ION_THRUSTER = registerComponent(NuminaRegistryNames.COMPONENT__ION_THRUSTER__REGNAME);
    public static final DeferredHolder<Item, ComponentItem> LASER_EMITTER = registerComponent(NuminaRegistryNames.COMPONENT__LASER_EMITTER__REGNAME);
    public static final DeferredHolder<Item, ComponentItem> MAGNET = registerComponent(NuminaRegistryNames.COMPONENT__MAGNET__REGNAME);
    public static final DeferredHolder<Item, ComponentItem> MYOFIBER_GEL = registerComponent(NuminaRegistryNames.COMPONENT__MYOFIBER_GEL__REGNAME);
    public static final DeferredHolder<Item, ComponentItem> PARACHUTE = registerComponent(NuminaRegistryNames.COMPONENT__PARACHUTE__REGNAME);
    public static final DeferredHolder<Item, ComponentItem> PLATING_IRON = registerComponent(NuminaRegistryNames.COMPONENT__PLATING_IRON__REGNAME);
    public static final DeferredHolder<Item, ComponentItem> PLATING_DIAMOND = registerComponent(NuminaRegistryNames.COMPONENT__PLATING_DIAMOND__REGNAME);
    public static final DeferredHolder<Item, ComponentItem> PLATING_NETHERITE = registerComponent(NuminaRegistryNames.COMPONENT__PLATING_NETHERITE__REGNAME);
    public static final DeferredHolder<Item, ComponentItem> RUBBER_HOSE = registerComponent(NuminaRegistryNames.COMPONENT__RUBBER_HOSE__REGNAME);
    public static final DeferredHolder<Item, ComponentItem> SERVO = registerComponent(NuminaRegistryNames.COMPONENT__SERVO__REGNAME);
    public static final DeferredHolder<Item, ComponentItem> SOLAR_PANEL = registerComponent(NuminaRegistryNames.COMPONENT__SOLAR_PANEL__REGNAME);
    public static final DeferredHolder<Item, ComponentItem> SOLENOID = registerComponent(NuminaRegistryNames.COMPONENT__SOLENOID__REGNAME);
    public static final DeferredHolder<Item, ComponentItem> WIRING_COPPER = registerComponent(NuminaRegistryNames.COMPONENT__WIRING_COPPER__REGNAME);
    public static final DeferredHolder<Item, ComponentItem> WIRING_GOLD = registerComponent(NuminaRegistryNames.COMPONENT__WIRING_GOLD__REGNAME);

    // Smithing Upgrades ==============================================================================================
    public static final DeferredHolder<Item, SmithingTemplateItem> TIER_2_SMITHING_UPGRADE_TEMPLATE = NUMINA_ITEMS.register(NuminaConstants.TIER_2_SMITHING_TEMPLATE.getPath(),
        ()-> new SmithingTemplateItem(
            NuminaConstants.TIER_2_UPGRADE_APPLIES_TO,
            NuminaConstants.TIER_2_UPGRADE_INGREDIENTS,
            NuminaConstants.TIER_2_UPGRADE,
            NuminaConstants.TIER_2_UPGRADE_BASE_SLOT_DESCRIPTION,
            NuminaConstants.TIER_2_UPGRADE_ADDITIONS_SLOT_DESCRIPTION,
            NuminaSlotBackgrounds.createItemUpgradeIconList(),
            createNetheriteUpgradeMaterialList()));
    public static final DeferredHolder<Item, SmithingTemplateItem> TIER_3_SMITHING_UPGRADE_TEMPLATE = NUMINA_ITEMS.register(NuminaConstants.TIER_3_SMITHING_TEMPLATE.getPath(),
        ()-> new SmithingTemplateItem(
            NuminaConstants.TIER_3_UPGRADE_APPLIES_TO,
            NuminaConstants.TIER_3_UPGRADE_INGREDIENTS,
            NuminaConstants.TIER_3_UPGRADE,
            NuminaConstants.TIER_3_UPGRADE_BASE_SLOT_DESCRIPTION,
            NuminaConstants.TIER_3_UPGRADE_ADDITIONS_SLOT_DESCRIPTION,
            NuminaSlotBackgrounds.createItemUpgradeIconList(),
            createNetheriteUpgradeMaterialList()));

    public static final DeferredHolder<Item, SmithingTemplateItem> TIER_4_SMITHING_UPGRADE_TEMPLATE = NUMINA_ITEMS.register(NuminaConstants.TIER_4_SMITHING_TEMPLATE.getPath(),
        ()-> new SmithingTemplateItem(
            NuminaConstants.TIER_4_UPGRADE_APPLIES_TO,
            NuminaConstants.TIER_4_UPGRADE_INGREDIENTS,
            NuminaConstants.TIER_4_UPGRADE,
            NuminaConstants.TIER_4_UPGRADE_BASE_SLOT_DESCRIPTION,
            NuminaConstants.TIER_4_UPGRADE_ADDITIONS_SLOT_DESCRIPTION,
            NuminaSlotBackgrounds.createItemUpgradeIconList(),
            createNetheriteUpgradeMaterialList()));

    private static List<ResourceLocation> createNetheriteUpgradeMaterialList() {
        return List.of(NuminaSlotBackgrounds.EMPTY_SLOT_INGOT);
    }

    static DeferredHolder<Item, ComponentItem> registerComponent(ResourceLocation name) {
        return NUMINA_ITEMS.register(name.getPath(), ComponentItem::new);
    }

    static DeferredHolder<Item, Battery> registerBattery(ResourceLocation name) {
        return NUMINA_ITEMS.register(name.getPath(), Battery::new);
    }

    public static final DeferredRegister<CreativeModeTab> NUMINA_CREATIVE_MODE_TAB =
        DeferredRegister.create(Registries.CREATIVE_MODE_TAB, NuminaConstants.MOD_ID);

    public static final Supplier<CreativeModeTab> NUMINA_TAB = NUMINA_CREATIVE_MODE_TAB.register("creative.mode.tab",
        ()-> CreativeModeTab.builder().icon(()->new ItemStack(ARMOR_STAND_ITEM.get()))
            .title(Component.translatable(NuminaConstants.CREATIVE_TAB_TRANSLATION_KEY))
            .displayItems((parameters, output) -> NUMINA_ITEMS.getEntries().forEach(item -> output.accept(item.get())))
            .build());
}
