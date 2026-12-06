package lehjr.powersuits.common.item.electric.tool;

import lehjr.numina.common.capabilities.inventory.modechanging.IModeChangingItem;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.AdditionalInfo;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class AbstractElectricTool extends Item {
    protected AbstractElectricTool(ToolMaterial material, TagKey<Block> blocks, Properties properties) {
        super(properties);
    }

    @Override
    public void setDamage(ItemStack stack, int damage) {
        // TODO: drain energy?
    }

    @Override
    public boolean isDamageable(ItemStack stack) {
        return false;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay tooltipDisplay, Consumer<Component> tooltipAdder, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltipDisplay, tooltipAdder, flag);
        List<Component> extra = new ArrayList<>();
        AdditionalInfo.appendHoverText(stack, extra);
        extra.forEach(tooltipAdder);
    }

    /**
     * Checks module first and falls back to default value of 7200
     */
    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        IModeChangingItem mci = NuminaCapabilities.getModeChangingModularItem(stack);
        if (mci != null) {
            return Math.min(mci.getUseDuration(entity), 7200);
        }
        return 7200;
    }

    /**
     * Called when the player releases before the full timer has passed
     */
    @Override
    public boolean releaseUsing(ItemStack stack, Level level, LivingEntity entityLiving, int timeLeft) {
        IModeChangingItem mci = NuminaCapabilities.getModeChangingModularItem(stack);
        if (mci != null) {
            mci.releaseUsing(stack, level, entityLiving, timeLeft);
            return true;
        }
        return super.releaseUsing(stack, level, entityLiving, timeLeft);
    }

    /**
     * Called when enough ticks have passed
     */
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
}
