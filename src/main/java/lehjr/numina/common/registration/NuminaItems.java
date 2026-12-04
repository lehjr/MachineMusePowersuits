package lehjr.numina.common.registration;

import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.constants.NuminaSlotBackgrounds;
import lehjr.numina.common.item.Battery;
import lehjr.numina.common.item.ComponentItem;
import lehjr.numina.common.item.NuminaArmorStandItem;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SmithingTemplateItem;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.item.component.TooltipDisplay;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class NuminaItems {
    public static final DeferredRegister.Items NUMINA_ITEMS = DeferredRegister.createItems(NuminaConstants.MOD_ID);

    // Block Items --------------------------------------------------------------------------------
    public static final DeferredItem<BlockItem> CHARGING_BASE_ITEM = NUMINA_ITEMS.registerItem(
        NuminaConstants.CHARGING_BASE_REGNAME,
        props -> new BlockItem(
            NuminaBlocks.CHARGING_BASE_BLOCK.get(),
            props.stacksTo(1)
                .component(DataComponents.CONTAINER, ItemContainerContents.EMPTY)
                .component(NuminaCodecs.ENERGY, 0)
        ) {
            @Override
            public void appendHoverText(
                ItemStack stack,
                Item.TooltipContext context,
                TooltipDisplay display,
                Consumer<Component> tooltipAdder,
                TooltipFlag flag
            ) {
                super.appendHoverText(stack, context, display, tooltipAdder, flag);
                tooltipAdder.accept(Component.translatable(NuminaConstants.TOOLTIP_CHARGING_BASE, Integer.toString(1000)));
            }
        }
    );

    // Armor Stand --------------------------------------------------------------------------------
    public static final DeferredItem<NuminaArmorStandItem> ARMOR_STAND_ITEM = NUMINA_ITEMS.registerItem(
        NuminaConstants.ARMORSTAND_REGNAME,
        NuminaArmorStandItem::new
    );

    // Modules ------------------------------------------------------------------------------------
    public static final DeferredItem<Battery> BATTERY_1 = registerBattery(NuminaConstants.MODULE_BATTERY_1__REGNAME);
    public static final DeferredItem<Battery> BATTERY_2 = registerBattery(NuminaConstants.MODULE_BATTERY_2__REGNAME);
    public static final DeferredItem<Battery> BATTERY_3 = registerBattery(NuminaConstants.MODULE_BATTERY_3__REGNAME);
    public static final DeferredItem<Battery> BATTERY_4 = registerBattery(NuminaConstants.MODULE_BATTERY_4__REGNAME);

    // Components ---------------------------------------------------------------------------------
    public static final DeferredItem<ComponentItem> ARTIFICIAL_MUSCLE = registerComponent(NuminaConstants.COMPONENT__ARTIFICIAL_MUSCLE__REGNAME);
    public static final DeferredItem<ComponentItem> CARBON_MYOFIBER = registerComponent(NuminaConstants.COMPONENT__CARBON_MYOFIBER__REGNAME);
    public static final DeferredItem<ComponentItem> CAPACITOR_1 = registerComponent(NuminaConstants.COMPONENT__CAPACAITOR_1__REGNAME);
    public static final DeferredItem<ComponentItem> CAPACITOR_2 = registerComponent(NuminaConstants.COMPONENT__CAPACAITOR_2__REGNAME);
    public static final DeferredItem<ComponentItem> CAPACITOR_3 = registerComponent(NuminaConstants.COMPONENT__CAPACAITOR_3__REGNAME);
    public static final DeferredItem<ComponentItem> CAPACITOR_4 = registerComponent(NuminaConstants.COMPONENT__CAPACAITOR_4__REGNAME);
    public static final DeferredItem<ComponentItem> COMPUTER_CHIP = registerComponent(NuminaConstants.COMPONENT__COMPUTER_CHIP__REGNAME);
    public static final DeferredItem<ComponentItem> CONTROL_CIRCUIT_1 = registerComponent(NuminaConstants.COMPONENT__CONTROL_CIRCUIT_1__REGNAME);
    public static final DeferredItem<ComponentItem> CONTROL_CIRCUIT_2 = registerComponent(NuminaConstants.COMPONENT__CONTROL_CIRCUIT_2__REGNAME);
    public static final DeferredItem<ComponentItem> CONTROL_CIRCUIT_3 = registerComponent(NuminaConstants.COMPONENT__CONTROL_CIRCUIT_3__REGNAME);
    public static final DeferredItem<ComponentItem> CONTROL_CIRCUIT_4 = registerComponent(NuminaConstants.COMPONENT__CONTROL_CIRCUIT_4__REGNAME);
    public static final DeferredItem<ComponentItem> FIELD_EMITTER = registerComponent(NuminaConstants.COMPONENT__FIELD_EMITTER__REGNAME);
    public static final DeferredItem<ComponentItem> GLIDER_WING = registerComponent(NuminaConstants.COMPONENT__GLIDER_WING__REGNAME);
    public static final DeferredItem<ComponentItem> ION_THRUSTER = registerComponent(NuminaConstants.COMPONENT__ION_THRUSTER__REGNAME);
    public static final DeferredItem<ComponentItem> LASER_EMITTER = registerComponent(NuminaConstants.COMPONENT__LASER_EMITTER__REGNAME);
    public static final DeferredItem<ComponentItem> MAGNET = registerComponent(NuminaConstants.COMPONENT__MAGNET__REGNAME);
    public static final DeferredItem<ComponentItem> MYOFIBER_GEL = registerComponent(NuminaConstants.COMPONENT__MYOFIBER_GEL__REGNAME);
    public static final DeferredItem<ComponentItem> PARACHUTE = registerComponent(NuminaConstants.COMPONENT__PARACHUTE__REGNAME);
    public static final DeferredItem<ComponentItem> PLATING_IRON = registerComponent(NuminaConstants.COMPONENT__PLATING_IRON__REGNAME);
    public static final DeferredItem<ComponentItem> PLATING_DIAMOND = registerComponent(NuminaConstants.COMPONENT__PLATING_DIAMOND__REGNAME);
    public static final DeferredItem<ComponentItem> PLATING_NETHERITE = registerComponent(NuminaConstants.COMPONENT__PLATING_NETHERITE__REGNAME);
    public static final DeferredItem<ComponentItem> RUBBER_HOSE = registerComponent(NuminaConstants.COMPONENT__RUBBER_HOSE__REGNAME);
    public static final DeferredItem<ComponentItem> SERVO = registerComponent(NuminaConstants.COMPONENT__SERVO__REGNAME);
    public static final DeferredItem<ComponentItem> SOLAR_PANEL = registerComponent(NuminaConstants.COMPONENT__SOLAR_PANEL__REGNAME);
    public static final DeferredItem<ComponentItem> SOLENOID = registerComponent(NuminaConstants.COMPONENT__SOLENOID__REGNAME);
    public static final DeferredItem<ComponentItem> WIRING_COPPER = registerComponent(NuminaConstants.COMPONENT__WIRING_COPPER__REGNAME);
    public static final DeferredItem<ComponentItem> WIRING_GOLD = registerComponent(NuminaConstants.COMPONENT__WIRING_GOLD__REGNAME);

    // Smithing Upgrades ==============================================================================================
    public static final DeferredItem<SmithingTemplateItem> TIER_2_SMITHING_UPGRADE_TEMPLATE = NUMINA_ITEMS.registerItem(
        NuminaConstants.TIER_2_SMITHING_TEMPLATE.getPath(),
        props -> new SmithingTemplateItem(
            NuminaConstants.TIER_2_UPGRADE_APPLIES_TO,
            NuminaConstants.TIER_2_UPGRADE_INGREDIENTS,
            NuminaConstants.TIER_2_UPGRADE_BASE_SLOT_DESCRIPTION,
            NuminaConstants.TIER_2_UPGRADE_ADDITIONS_SLOT_DESCRIPTION,
            createItemUpgradeIconList(),
            createNetheriteUpgradeMaterialList(),
            props
        )
    );

    public static final DeferredItem<SmithingTemplateItem> TIER_3_SMITHING_UPGRADE_TEMPLATE = NUMINA_ITEMS.registerItem(
        NuminaConstants.TIER_3_SMITHING_TEMPLATE.getPath(),
        props -> new SmithingTemplateItem(
            NuminaConstants.TIER_3_UPGRADE_APPLIES_TO,
            NuminaConstants.TIER_3_UPGRADE_INGREDIENTS,
            NuminaConstants.TIER_3_UPGRADE_BASE_SLOT_DESCRIPTION,
            NuminaConstants.TIER_3_UPGRADE_ADDITIONS_SLOT_DESCRIPTION,
            createItemUpgradeIconList(),
            createNetheriteUpgradeMaterialList(),
            props
        )
    );

    public static final DeferredItem<SmithingTemplateItem> TIER_4_SMITHING_UPGRADE_TEMPLATE = NUMINA_ITEMS.registerItem(
        NuminaConstants.TIER_4_SMITHING_TEMPLATE.getPath(),
        props -> new SmithingTemplateItem(
            NuminaConstants.TIER_4_UPGRADE_APPLIES_TO,
            NuminaConstants.TIER_4_UPGRADE_INGREDIENTS,
            NuminaConstants.TIER_4_UPGRADE_BASE_SLOT_DESCRIPTION,
            NuminaConstants.TIER_4_UPGRADE_ADDITIONS_SLOT_DESCRIPTION,
            createItemUpgradeIconList(),
            createNetheriteUpgradeMaterialList(),
            props
        )
    );


    private static List<Identifier> createItemUpgradeIconList() {
        return List.of(
            NuminaSlotBackgrounds.EMPTY_ARMOR_SLOT_HELMET,
            NuminaSlotBackgrounds.EMPTY_SLOT_SWORD,
            NuminaSlotBackgrounds.EMPTY_ARMOR_SLOT_CHESTPLATE,
            NuminaSlotBackgrounds.EMPTY_SLOT_PICKAXE,
            NuminaSlotBackgrounds.EMPTY_ARMOR_SLOT_LEGGINGS,
            NuminaSlotBackgrounds.EMPTY_SLOT_AXE,
            NuminaSlotBackgrounds.EMPTY_ARMOR_SLOT_BOOTS,
            NuminaSlotBackgrounds.EMPTY_SLOT_HOE,
            NuminaSlotBackgrounds.EMPTY_SLOT_SHOVEL);
    }

    private static List<Identifier> createNetheriteUpgradeMaterialList() {
        return List.of(NuminaSlotBackgrounds.EMPTY_SLOT_INGOT);
    }

    static DeferredItem<ComponentItem> registerComponent(String name) {
        return NUMINA_ITEMS.registerItem(name, ComponentItem::new);
    }

    static DeferredItem<Battery> registerBattery(String name) {
        return NUMINA_ITEMS.registerItem(name, Battery::new);
    }

    public static final DeferredRegister<CreativeModeTab> NUMINA_CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, NuminaConstants.MOD_ID);

    public static final Supplier<CreativeModeTab> NUMINA_TAB = NUMINA_CREATIVE_MODE_TAB.register("creative.mode.tab",
            ()-> CreativeModeTab.builder().icon(()->new ItemStack(ARMOR_STAND_ITEM.get()))
//            ()-> CreativeModeTab.builder().icon(()->new ItemStack(Items.STICK))
                    .title(Component.translatable(NuminaConstants.CREATIVE_TAB_TRANSLATION_KEY))
                    .displayItems((parameters, output) -> {
                        // Components ------------------------------------------------------------------
                        output.accept(ARTIFICIAL_MUSCLE.get());
                        output.accept(CARBON_MYOFIBER.get());
                        output.accept(CAPACITOR_1.get());
                        output.accept(CAPACITOR_2.get());
                        output.accept(CAPACITOR_3.get());
                        output.accept(CAPACITOR_4.get());
                        output.accept(COMPUTER_CHIP.get());
                        output.accept(CONTROL_CIRCUIT_1.get());
                        output.accept(CONTROL_CIRCUIT_2.get());
                        output.accept(CONTROL_CIRCUIT_3.get());
                        output.accept(CONTROL_CIRCUIT_4.get());
                        output.accept(FIELD_EMITTER.get());
                        output.accept(GLIDER_WING.get());
                        output.accept(ION_THRUSTER.get());
                        output.accept(LASER_EMITTER.get());
                        output.accept(MAGNET.get());
                        output.accept(MYOFIBER_GEL.get());
                        output.accept(PARACHUTE.get());
                        output.accept(PLATING_IRON.get());
                        output.accept(PLATING_DIAMOND.get());
                        output.accept(PLATING_NETHERITE.get());
                        output.accept(RUBBER_HOSE.get());
                        output.accept(SERVO.get());
                        output.accept(SOLAR_PANEL.get());
                        output.accept(SOLENOID.get());
                        output.accept(WIRING_COPPER.get());
                        output.accept(WIRING_GOLD.get());

                        // Smithing Templates -------------------------------------------------------------------------
                        output.accept(TIER_2_SMITHING_UPGRADE_TEMPLATE.get());
                        output.accept(TIER_3_SMITHING_UPGRADE_TEMPLATE.get());
                        output.accept(TIER_4_SMITHING_UPGRADE_TEMPLATE.get());

                        // Modules ------------------------------------------------------------------------------------
                        // Energy Storage
//                        output.accept(getBattery(BATTERY_1.get()));
//                        output.accept(getBattery(BATTERY_2.get()));
//                        output.accept(getBattery(BATTERY_3.get()));
//                        output.accept(getBattery(BATTERY_4.get()));

                        output.accept(BATTERY_1.get());
                        output.accept(BATTERY_2.get());
                        output.accept(BATTERY_3.get());
                        output.accept(BATTERY_4.get());

                        // Armor Stand --------------------------------------------------------------------------------
                        output.accept(ARMOR_STAND_ITEM.get());

                        // Block Items --------------------------------------------------------------------------------
                        // Charging base
                        output.accept(CHARGING_BASE_ITEM.get());
                    })
                    .build());
}
