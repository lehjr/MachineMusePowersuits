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
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemInstance;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.ItemAbility;

public class PowerFist extends AbstractElectricTool {
    public static final ToolMaterial FIST_MATERIAL = new ToolMaterial(
        BlockTags.INCORRECT_FOR_WOODEN_TOOL,
        0,
        0.0F,
        0.0F,
        0,
        ItemTags.PLANKS
    );

    public PowerFist(Item.Properties properties) {
        super(FIST_MATERIAL, BlockTags.BUTTONS, properties.stacksTo(1));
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
    public boolean isDamageable(ItemStack stack) {
        return false;
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack fist = ItemUtils.getItemFromEntityHand(player, hand);
        final InteractionResult fallback = InteractionResult.PASS;
        IModeChangingItem mci = NuminaCapabilities.getModeChangingModularItem(fist);
        if (mci != null) {
            return mci.use(level, player, hand, fallback);
        }
        return fallback;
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
        final InteractionHand hand = context.getHand();
        if (hand != InteractionHand.MAIN_HAND) {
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
                return rightClickModule.interactLivingEntity(itemStack, player, entity, hand);
            }
        }
        return super.interactLivingEntity(itemStack, player, entity, hand);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        final InteractionResult fallback = InteractionResult.PASS;
        final InteractionHand hand = context.getHand();
        if (hand != InteractionHand.MAIN_HAND) {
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
    public void hurtEnemy(ItemStack itemStack, LivingEntity target, LivingEntity attacker) {
        if (attacker instanceof Player player && target.level() instanceof ServerLevel serverLevel) {
            IModeChangingItem mci = NuminaCapabilities.getModeChangingModularItem(itemStack);
            if (mci != null) {
                int index = mci.findInstalledModule(MPSRegistryNames.MELEE_ASSIST_MODULE);
                if (mci.isSlotValid(index)) {
                    ItemStack meleeStack = mci.getResource(index).toStack(mci.getAmountAsInt(index));
                    IPowerModule pm = mci.getModuleCapability(meleeStack);
                    if (pm != null) {
                        double drain = pm.applyPropertyModifiers(ModuleProperties.ENERGY_CONSUMPTION);
                        if (ElectricItemUtils.getPlayerEnergy(player) > drain) {
                            ElectricItemUtils.drainPlayerEnergy(player, (int) drain, false);
                            double damage = pm.applyPropertyModifiers(ModuleProperties.PUNCH_DAMAGE);
                            double knockback = pm.applyPropertyModifiers(ModuleProperties.PUNCH_KNOCKBACK);
                            DamageSource damageSource = attacker.damageSources().playerAttack(player);
                            if (target.hurtServer(serverLevel, damageSource, (float) (int) damage)) {
                                Vec3 lookVec = player.getLookAngle();
                                target.push(lookVec.x * knockback, Math.abs(lookVec.y + 0.2f) * knockback, lookVec.z * knockback);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override
    public boolean canPerformAction(ItemInstance stack, ItemAbility toolAction) {
        ItemStack itemStack = stack instanceof ItemStack is
            ? is
            : new ItemStack(stack.typeHolder(), stack.count());
        IModeChangingItem mci = NuminaCapabilities.getModeChangingModularItem(itemStack);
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
    public ItemUseAnimation getUseAnimation(ItemStack pStack) {
        return ItemUseAnimation.BOW;
    }
}
