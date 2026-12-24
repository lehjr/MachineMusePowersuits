package lehjr.powersuits.common.item.electric.tool;

import lehjr.numina.common.capabilities.inventory.modechanging.IModeChangingItem;
import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.capabilities.module.rightclick.IRightClickModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.numina.common.utils.ItemUtils;
import lehjr.powersuits.common.constants.MPSRegistryNames;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.ItemAbility;

public class PowerFist extends AbstractElectricTool {
    public PowerFist() {
        super(new Properties().setNoRepair().stacksTo(1));
    }

    @Override
    public boolean isDamageable(ItemStack stack) {
        return false;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack fist = ItemUtils.getItemFromEntityHand(player, hand);
        final InteractionResultHolder<ItemStack> fallback = new InteractionResultHolder<>(InteractionResult.PASS, fist);
        IModeChangingItem mci = NuminaCapabilities.getModeChangingModularItem(fist);
        if (mci != null) {
            return new InteractionResultHolder<>(mci.use(level, player, hand, fallback).getResult(), fist);
        }
        return fallback;
    }

    @Override
    public float getDestroySpeed(ItemStack stack, BlockState state) {
        IModeChangingItem mci = NuminaCapabilities.getModeChangingModularItem(stack);
        if (mci != null) {
            return mci.getDestroySpeed(stack, state);
        }
        return super.getDestroySpeed(stack, state);
    }

    @Override
    public boolean mineBlock(ItemStack powerFist, Level worldIn, BlockState state, BlockPos pos, LivingEntity entityLiving) {
        IModeChangingItem mci = NuminaCapabilities.getModeChangingModularItem(powerFist);
        if (mci != null) {
            return mci.mineBlock(powerFist, worldIn, state, pos, entityLiving);
        }
        return false;
    }

    @Override
    public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) {
        return false;
    }

    @Override
    public boolean doesSneakBypassUse(ItemStack stack, LevelReader level, BlockPos pos, Player player) {
        return true;
    }

    @Override
    public InteractionResult onItemUseFirst(ItemStack itemStack, UseOnContext context) {
        final InteractionResult fallback = InteractionResult.PASS;
        if (context.getHand() != InteractionHand.MAIN_HAND) {
            return fallback;
        }
        IModeChangingItem mci = NuminaCapabilities.getModeChangingModularItem(itemStack);
        if (mci != null) {
            return mci.onItemUseFirst(itemStack, context, fallback);
        }
        return fallback;
    }

    @Override
    public InteractionResult interactLivingEntity(ItemStack itemStack, Player player, LivingEntity entity, InteractionHand hand) {
        IModeChangingItem mci = NuminaCapabilities.getModeChangingModularItem(itemStack);
        if (mci != null) {
            ItemStack module = mci.getActiveModule();
            IPowerModule pm = mci.getModuleCapability(module);
            if (pm instanceof IRightClickModule rightClickModule) {
                return rightClickModule.interactLivingEntity(itemStack, player, entity, hand).getResult();
            }
        }
        return super.interactLivingEntity(itemStack, player, entity, hand);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        final InteractionResult fallback = InteractionResult.PASS;
        if (context.getHand() != InteractionHand.MAIN_HAND) {
            return fallback;
        }
        IModeChangingItem mci = NuminaCapabilities.getModeChangingModularItem(context.getItemInHand());
        if (mci != null) {
            return mci.useOn(context, fallback);
        }
        return fallback;
    }

    @Override
    public boolean isCorrectToolForDrops(ItemStack itemStack, BlockState state) {
        IModeChangingItem mci = NuminaCapabilities.getModeChangingModularItem(itemStack);
        return mci != null && mci.isCorrectToolForDrops(itemStack, state);
    }

    @Override
    public boolean hurtEnemy(ItemStack itemStack, LivingEntity target, LivingEntity attacker) {
        if (attacker instanceof Player player) {
            IModeChangingItem mci = NuminaCapabilities.getModeChangingModularItem(itemStack);
            if (mci != null) {
                int index = mci.findInstalledModule(MPSRegistryNames.MELEE_ASSIST_MODULE);
                if (mci.isSlotValid(index)) {
                    IPowerModule pm = mci.getModuleCapability(mci.getStackInSlot(index));
                    if (pm != null && pm.isModuleOnline() && pm.isAllowed()) {
                        double drain = pm.applyPropertyModifiers(ModuleProperties.ENERGY_CONSUMPTION);
                        if (Double.compare(ElectricItemUtils.getPlayerEnergy(player), drain) == 1) {
                            ElectricItemUtils.drainPlayerEnergy(player, (int) drain, false);
                            double damage = pm.applyPropertyModifiers(ModuleProperties.PUNCH_DAMAGE);
                            double knockback = pm.applyPropertyModifiers(ModuleProperties.PUNCH_KNOCKBACK);
                            DamageSource damageSource = attacker.damageSources().playerAttack(player);
                            if (target.hurt(damageSource, (float) (int) damage)) {
                                Vec3 lookVec = player.getLookAngle();
                                target.push(lookVec.x * knockback, Math.abs(lookVec.y + 0.2f) * knockback, lookVec.z * knockback);
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override
    public boolean canPerformAction(ItemStack stack, ItemAbility toolAction) {
        IModeChangingItem mci = NuminaCapabilities.getModeChangingModularItem(stack);
        return mci != null && mci.canPerformAction(toolAction);
    }

    @Override
    public boolean shouldCauseBlockBreakReset(ItemStack oldStack, ItemStack newStack) {
        return false;
    }

    @Override
    public boolean canContinueUsing(ItemStack oldStack, ItemStack newStack) {
        IModeChangingItem mci = NuminaCapabilities.getModeChangingModularItem(oldStack);
        if (mci != null) {
            return mci.canContinueUsing(newStack);
        }
        return false;
    }

    @Override
    public UseAnim getUseAnimation(ItemStack pStack) {
        return UseAnim.BOW;
    }
}
