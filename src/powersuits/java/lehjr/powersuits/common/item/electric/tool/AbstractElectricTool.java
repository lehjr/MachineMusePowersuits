package lehjr.powersuits.common.item.electric.tool;

import lehjr.numina.common.capabilities.inventory.modechanging.IModeChangingItem;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.AdditionalInfo;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;

import java.util.List;

public class AbstractElectricTool extends Item {
    public AbstractElectricTool(Properties properties) {
        super(properties);
    }

    @Override
    public void setDamage(ItemStack stack, int damage) {
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> components, TooltipFlag flag) {
        super.appendHoverText(stack, context, components, flag);
        AdditionalInfo.appendHoverText(stack, components);
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        IModeChangingItem mci = NuminaCapabilities.getModeChangingModularItem(stack);
        if (mci != null) {
            return Math.min(mci.getUseDuration(entity), 7200);
        }
        return 7200;
    }

    @Override
    public void releaseUsing(ItemStack stack, Level level, LivingEntity entityLiving, int timeLeft) {
        IModeChangingItem mci = NuminaCapabilities.getModeChangingModularItem(stack);
        if (mci != null) {
            mci.releaseUsing(stack, level, entityLiving, timeLeft);
        }
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) {
        IModeChangingItem mci = NuminaCapabilities.getModeChangingModularItem(stack);
        if (mci != null) {
            return mci.finishUsingItem(stack, level, livingEntity);
        }
        return stack;
    }

    /** Durability bar for showing energy level ------------------------------------------------------------------ */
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
}
