package lehjr.powersuits.common.event;

import com.mojang.datafixers.util.Pair;
import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.ItemUtils;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.item.electric.armor.PowerArmorItem;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.ItemAttributeModifierEvent;

@EventBusSubscriber(modid = MPSConstants.MOD_ID)
public class ItemEvent {

    /*
     * Fired from CommonHooks.computeModifiedAttributes
     * When an ItemStack has DataComponents.ATTRIBUTE_MODIFIERS
     */
    @SubscribeEvent
    public static void onAttributeEvent(ItemAttributeModifierEvent event) {
        ItemStack stack = event.getItemStack();
        if (stack.getItem() instanceof PowerArmorItem) {
            IModularItem iModularItem = NuminaCapabilities.getModularItem(stack);
            if (iModularItem != null) {
                ItemAttributeModifiers modifiers = getAttributeModifiers(stack);
                EquipmentSlot slot = ItemUtils.getEquipmentSlotForItem(stack);
                EquipmentSlotGroup equipmentslotgroup = EquipmentSlotGroup.bySlot(slot);

                for (ItemAttributeModifiers.Entry entry : modifiers.modifiers()) {
                    event.addModifier(entry.attribute(), entry.modifier(), equipmentslotgroup);
                }
            }
        }
    }

    public static ItemAttributeModifiers getAttributeModifiers(ItemStack stack) {
        if (!(stack.getItem() instanceof PowerArmorItem)) {
            return ItemAttributeModifiers.EMPTY;
        }
        EquipmentSlot slot = ItemUtils.getEquipmentSlotForItem(stack);

        ItemAttributeModifiers.Builder builder = ItemAttributeModifiers.builder();
        Identifier modifierId = MovementManager.getArmorAttributeIdentifierBySlot(slot);

        double armorVal = 0;
        double toughnessVal = 0;
        double knockbackResistance = 0;
        double speed = 0;
        double movementResistance = 0;
        float stepHeight = 0.0F;

        IModularItem iModularItem = NuminaCapabilities.getModularItem(stack);
        if (iModularItem != null) {
            // Armor **should** only occupy one slot
            Pair<Integer, Integer> range = iModularItem.getRangeForCategory(ModuleCategory.ARMOR);
            if (range != null) {
                for (int i = range.getFirst(); i < range.getSecond(); i++) {
                    ItemStack module = iModularItem.getStackInSlot(i);
                    IPowerModule pm = iModularItem.getModuleCapability(module);
                    if (pm != null && pm.isAllowed() && pm.isModuleOnline()) {
                        // physical armor and hybrid energy/physical armor
                        armorVal += pm.applyPropertyModifiers(ModuleProperties.ARMOR_VALUE_PHYSICAL);
                        armorVal += pm.applyPropertyModifiers(ModuleProperties.ARMOR_VALUE_ENERGY);
                        knockbackResistance += pm.applyPropertyModifiers(ModuleProperties.KNOCKBACK_RESISTANCE);
                        toughnessVal += pm.applyPropertyModifiers(ModuleProperties.ARMOR_TOUGHNESS);
                    }
                }
            }

            movementResistance = iModularItem.getMovementResistance();

            if (slot == EquipmentSlot.LEGS) {
                for (int i = 0; i < iModularItem.size(); i++) {
                    /** Note: attribute should already be removed when module is offline */
                    ItemStack module = iModularItem.getStackInSlot(i);
                    IPowerModule iPowerModule = iModularItem.getModuleCapability(module);
                    if (iPowerModule != null && iPowerModule.isModuleOnline()) {
                        movementResistance += iPowerModule.applyPropertyModifiers(ModuleProperties.MOVEMENT_RESISTANCE);
                        ItemAttributeModifiers moduleModifiers = iPowerModule.getModule()
                            .getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY);

                        speed += iModularItem.getModuleDouble(i, ModuleProperties.MOVEMENT_SPEED);

                        for (ItemAttributeModifiers.Entry entry : moduleModifiers.modifiers()) {
                            if (entry.attribute().is(Attributes.STEP_HEIGHT)) {
                                stepHeight = 0.5F;
                            }
                        }
                    }
                }
            }
        }

        if (armorVal > 0) {
            builder.add(Attributes.ARMOR, new AttributeModifier(modifierId, armorVal, AttributeModifier.Operation.ADD_VALUE),
                EquipmentSlotGroup.bySlot(slot));
        }

        if (knockbackResistance > 0) {
            builder.add(Attributes.KNOCKBACK_RESISTANCE,
                new AttributeModifier(modifierId, knockbackResistance, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.bySlot(slot));
        }

        if (toughnessVal > 0) {
            builder.add(Attributes.ARMOR_TOUGHNESS, new AttributeModifier(modifierId, toughnessVal, AttributeModifier.Operation.ADD_VALUE),
                EquipmentSlotGroup.bySlot(slot));
        }

        if (stepHeight > 0.0F) {
            builder.add(Attributes.STEP_HEIGHT, new AttributeModifier(modifierId, stepHeight, AttributeModifier.Operation.ADD_VALUE),
                EquipmentSlotGroup.bySlot(slot));
        }

        if (speed != 0 || movementResistance != 0) {
            // up to 80% walking speed restriction
            builder.add(Attributes.MOVEMENT_SPEED, new AttributeModifier(modifierId, (speed - movementResistance * 0.16), AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.bySlot(slot));
        }

        return builder.build();
    }
}
