package lehjr.powersuits.common.item.electric.armor;

import com.mojang.datafixers.util.Pair;
import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.toggleable.IToggleableModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.AdditionalInfo;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.numina.common.utils.ItemUtils;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.constants.MPSRegistryNames;
import lehjr.powersuits.common.registration.MPSArmorMaterial;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.function.Consumer;
import java.util.stream.IntStream;

public class AbstractElectricArmor extends ArmorItem {
    public AbstractElectricArmor(Type pType) {
        super(MPSArmorMaterial.NOTHING, pType, new Properties().setNoRepair());
    }

    @Override
    public boolean isDamageable(ItemStack stack) {
        return false;
    }

    @Override
    public @Nullable ResourceLocation getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, ArmorMaterial.Layer layer, boolean innerModel) {
        return NuminaConstants.BLANK_ARMOR_MODEL_PATH;
    }

    @Override
    public ItemAttributeModifiers getDefaultAttributeModifiers(ItemStack stack) {
        ItemAttributeModifiers.Builder builder = ItemAttributeModifiers.builder();

        if (stack.getItem() instanceof ArmorItem) {
            EquipmentSlot slotType = ItemUtils.getEquipmentSlotForItem(stack);
            EquipmentSlotGroup equipmentSlotGroup = EquipmentSlotGroup.bySlot(type.getSlot());
            ResourceLocation modifierId = ResourceLocation.fromNamespaceAndPath(MPSConstants.MOD_ID, "armor." + type.getName());

            double armorVal = 0;
            double toughness = 0;
            double knockbackResistance = 0;
            double speed = 0;
            double movementResistance = 0;
            float stepHeight = 0.0F;

            IModularItem iModularItem = stack.getCapability(NuminaCapabilities.Inventory.MODULAR_ITEM);
            if (iModularItem != null) {
                movementResistance = iModularItem.getMovementResistance();
                Pair<Integer, Integer> range = iModularItem.getRangeForCategory(ModuleCategory.ARMOR);
                if (range != null) {
                    for (int i : IntStream.rangeClosed(range.getFirst(), range.getSecond()).toArray()) {
                        if (iModularItem.isSlotValid(i)) {
                            IPowerModule pm = iModularItem.getModuleCapability(iModularItem.getStackInSlot(i));
                            if (pm != null && pm.isAllowed() && pm.isModuleOnline()) {
                                armorVal += pm.applyPropertyModifiers(ModuleProperties.ARMOR_VALUE_PHYSICAL);
                                if (pm instanceof IToggleableModule) {
                                    armorVal += pm.applyPropertyModifiers(ModuleProperties.ARMOR_VALUE_ENERGY);
                                }
                                knockbackResistance += pm.applyPropertyModifiers(ModuleProperties.KNOCKBACK_RESISTANCE);
                                toughness += pm.applyPropertyModifiers(ModuleProperties.ARMOR_TOUGHNESS);
                            }
                        }
                    }
                }

                if (slotType == EquipmentSlot.LEGS) {
                    int climbIndex = iModularItem.findInstalledModule(MPSRegistryNames.CLIMB_ASSIST_MODULE);
                    if (iModularItem.isSlotValid(climbIndex)) {
                        IPowerModule pm = iModularItem.getModuleCapability(iModularItem.getStackInSlot(climbIndex));
                        if (pm != null && pm.isAllowed() && pm.isModuleOnline()) {
                            stepHeight = (float) pm.applyPropertyModifiers(ModuleProperties.STEP_HEIGHT);
                        }
                    }

                    int sprintIndex = iModularItem.findInstalledModule(MPSRegistryNames.SPRINT_ASSIST_MODULE);
                    if (iModularItem.isSlotValid(sprintIndex)) {
                        IPowerModule pm = iModularItem.getModuleCapability(iModularItem.getStackInSlot(sprintIndex));
                        if (pm != null && pm.isAllowed() && pm.isModuleOnline()) {
                            speed = iModularItem.getModuleDouble(sprintIndex, ModuleProperties.MOVEMENT_SPEED);
                        }
                    }
                }
            }

            if (Double.compare(armorVal, 0.0) == 1) {
                builder.add(Attributes.ARMOR, new AttributeModifier(modifierId, armorVal, AttributeModifier.Operation.ADD_VALUE), equipmentSlotGroup);
            }

            if (Double.compare(knockbackResistance, 0.0) == 1) {
                builder.add(Attributes.KNOCKBACK_RESISTANCE, new AttributeModifier(modifierId, knockbackResistance, AttributeModifier.Operation.ADD_VALUE), equipmentSlotGroup);
            }

            if (Double.compare(toughness, 0.0) == 1) {
                builder.add(Attributes.ARMOR_TOUGHNESS, new AttributeModifier(modifierId, toughness, AttributeModifier.Operation.ADD_VALUE), equipmentSlotGroup);
            }

            if (Float.compare(stepHeight, 0.0F) == 1) {
                builder.add(Attributes.STEP_HEIGHT, new AttributeModifier(modifierId, stepHeight, AttributeModifier.Operation.ADD_VALUE), equipmentSlotGroup);
            }

            double netSpeed = speed - movementResistance * 0.16;
            if (Double.compare(netSpeed, 0.0) != 0) {
                builder.add(Attributes.MOVEMENT_SPEED, new AttributeModifier(modifierId, netSpeed, AttributeModifier.Operation.ADD_VALUE), equipmentSlotGroup);
            }
        }
        return builder.build();
    }

    @Override
    public boolean canWalkOnPowderedSnow(ItemStack stack, LivingEntity wearer) {
        return this.type == Type.BOOTS;
    }

    @Override
    public boolean canElytraFly(ItemStack stack, LivingEntity entity) {
        IModularItem iModularItem = stack.getCapability(NuminaCapabilities.Inventory.MODULAR_ITEM);
        if (iModularItem != null) {
            return iModularItem.isModuleOnline(MPSRegistryNames.GLIDER_MODULE);
        }
        return false;
    }

    @Override
    public boolean elytraFlightTick(ItemStack stack, LivingEntity entity, int flightTicks) {
        return true;
    }

    @Override
    public <T extends LivingEntity> int damageItem(ItemStack stack, int amount, @Nullable T entity, Consumer<Item> onBroken) {
        int enerConsum = 0;
        IModularItem iModularItem = NuminaCapabilities.getModularItem(stack);
        if (iModularItem != null) {
            Pair<Integer, Integer> range = iModularItem.getRangeForCategory(ModuleCategory.ARMOR);
            if (range != null) {
                for (int x : IntStream.rangeClosed(range.getFirst(), range.getSecond()).toArray()) {
                    IPowerModule pm = iModularItem.getModuleCapability(iModularItem.getStackInSlot(x));
                    if (pm != null && pm.isModuleOnline()) {
                        enerConsum += (int) pm.applyPropertyModifiers(ModuleProperties.ARMOR_ENERGY_CONSUMPTION);
                    }
                }
            }

            if (enerConsum > 0 && entity != null) {
                ElectricItemUtils.drainPlayerEnergy(entity, enerConsum, false);
            }
        }
        return 0;
    }

    @Override
    public boolean makesPiglinsNeutral(ItemStack stack, LivingEntity wearer) {
        IModularItem iModularItem = stack.getCapability(NuminaCapabilities.Inventory.MODULAR_ITEM);
        if (iModularItem != null) {
            return iModularItem.isModuleOnline(MPSRegistryNames.PIGLIN_PACIFICATION_MODULE);
        }
        return false;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> components, TooltipFlag flag) {
        super.appendHoverText(stack, context, components, flag);
        AdditionalInfo.appendHoverText(stack, components);
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        IEnergyStorage energy = stack.getCapability(Capabilities.EnergyStorage.ITEM);
        return energy != null && energy.getMaxEnergyStored() > 1;
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        IEnergyStorage energy = stack.getCapability(Capabilities.EnergyStorage.ITEM);
        if (energy != null && energy.getMaxEnergyStored() > 0) {
            return (int) Math.round(energy.getEnergyStored() * 13.0D / energy.getMaxEnergyStored());
        }
        return 0;
    }

    @Override
    public int getBarColor(ItemStack stack) {
        IEnergyStorage energy = stack.getCapability(Capabilities.EnergyStorage.ITEM);
        if (energy == null || energy.getMaxEnergyStored() <= 0) {
            return super.getBarColor(stack);
        }
        return Mth.hsvToRgb(Math.max(0.0F, (float) energy.getEnergyStored() / (float) energy.getMaxEnergyStored()) / 3.0F, 1.0F, 1.0F);
    }
    @Override
    public void setDamage(ItemStack stack, int damage) {
    }
    @Override
    public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) {
        return false;
    }
}
