package lehjr.powersuits.common.item.electric.armor;

import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.AdditionalInfo;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.constants.MPSRegistryNames;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.util.Unit;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.item.equipment.Equippable;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class PowerArmorItem extends Item {
    protected final EquipmentSlot slot;

    public static final ResourceKey<EquipmentAsset> POWER_ARMOR_ASSET = ResourceKey.create(
        EquipmentAssets.ROOT_ID,
        Identifier.fromNamespaceAndPath(MPSConstants.MOD_ID, "power_armor")
    );

    public PowerArmorItem(EquipmentSlot slot, Item.Properties properties) {
        super(properties
            .stacksTo(1)
            .component(DataComponents.EQUIPPABLE, Equippable.builder(slot)
                .setEquipSound(SoundEvents.ARMOR_EQUIP_IRON)
                .setAsset(POWER_ARMOR_ASSET)
                .build()));
        this.slot = slot;
    }

    public EquipmentSlot getSlot() {
        return this.slot;
    }

    @Override
    public boolean isDamageable(ItemStack stack) {
        return false;
    }

    @Override
    public void inventoryTick(ItemStack stack, ServerLevel level, Entity entity, @Nullable EquipmentSlot slot) {
        if (slot == EquipmentSlot.CHEST) {
            IModularItem iModularItem = NuminaCapabilities.getModularItem(stack);
            boolean canGlide = iModularItem != null && iModularItem.isModuleOnline(MPSRegistryNames.GLIDER_MODULE);
            if (canGlide != stack.has(DataComponents.GLIDER)) {
                if (canGlide) {
                    stack.set(DataComponents.GLIDER, Unit.INSTANCE);
                } else {
                    stack.remove(DataComponents.GLIDER);
                }
            }
        }
    }

    @Override
    public ItemAttributeModifiers getDefaultAttributeModifiers(ItemStack stack) {
        return ItemAttributeModifiers.EMPTY;
    }

    @Override
    public boolean canWalkOnPowderedSnow(ItemStack stack, LivingEntity wearer) {
        return this.slot == EquipmentSlot.FEET;
    }

    @Override
    public boolean makesPiglinsNeutral(ItemStack stack, LivingEntity wearer) {
        IModularItem iModularItem =  NuminaCapabilities.getModularItem(stack);
        if (iModularItem != null) {
            return iModularItem.isModuleOnline(MPSRegistryNames.PIGLIN_PACIFICATION_MODULE);
        }
        return false;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay tooltipDisplay, Consumer<Component> tooltipAdder, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltipDisplay, tooltipAdder, flag);
        List<Component> extra = new ArrayList<>();
        AdditionalInfo.appendHoverText(stack, extra);
        extra.forEach(tooltipAdder);
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        return stack.getCapability(Capabilities.Energy.ITEM, ItemAccess.forStack(stack)) != null;
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        double retVal = 1;
        EnergyHandler energyHandler = stack.getCapability(Capabilities.Energy.ITEM, ItemAccess.forStack(stack));
        if (energyHandler != null && energyHandler.getCapacityAsInt() > 0) {
            retVal = energyHandler.getAmountAsInt() * 13D / energyHandler.getCapacityAsInt();
        }
        return (int) retVal;
    }

    @Override
    public int getBarColor(ItemStack stack) {
        EnergyHandler energy = stack.getCapability(Capabilities.Energy.ITEM, ItemAccess.forStack(stack));
        if (energy == null || energy.getCapacityAsInt() <= 0) {
            return super.getBarColor(stack);
        }
        return Mth.hsvToRgb(Math.max(0.0F, (float) energy.getAmountAsInt() / (float) energy.getCapacityAsInt()) / 3.0F, 1.0F, 1.0F);
    }

    @Override
    public void setDamage(ItemStack stack, int damage) {
    }

    @Override
    public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) {
        return false;
    }
}
