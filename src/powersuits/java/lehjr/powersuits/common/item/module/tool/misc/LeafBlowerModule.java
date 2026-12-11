package lehjr.powersuits.common.item.module.tool.misc;

import lehjr.numina.client.config.NuminaClientConfig;
import lehjr.numina.client.sound.Musique;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.rightclick.IRightClickModule;
import lehjr.numina.common.capabilities.module.tickable.PlayerTickModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.powersuits.client.sound.MPSSoundDictionary;
import lehjr.powersuits.common.config.module.ToolModuleConfig;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.VegetationBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.IShearable;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nonnull;

/**
 * Created by User: Andrew2448
 * 7:13 PM 4/21/13
 */
public class LeafBlowerModule extends AbstractPowerModule {
    public LeafBlowerModule(Properties properties) {
        super(properties);
    }

    public static class Ticker extends PlayerTickModule implements IRightClickModule {
        public Ticker(ItemStack module) {
            super(module, ModuleCategory.TOOL, ModuleTarget.TOOLONLY);
            addBaseProperty(ModuleProperties.ENERGY_CONSUMPTION, ToolModuleConfig.leafBlowerModuleEnergyConsumptionBase, "FE");
            addTradeoffProperty(ModuleProperties.RADIUS, ModuleProperties.ENERGY_CONSUMPTION, ToolModuleConfig.leafBlowerModuleEnergyConsumptionRadiusMultipler);

            addBaseProperty(ModuleProperties.RADIUS, 1, "m");
            addIntTradeoffProperty(ModuleProperties.RADIUS, ModuleProperties.RADIUS, ToolModuleConfig.leafBlowerModuleRadiusMax - 1, "m", 1, 1);
        }

        @Override
        public boolean onPlayerTickActive(Player player, Level level, @Nonnull ItemStack itemStackIn, int moduleIndex) {
            double energyUsage = getEnergyUsage();
            if (getPlayerEnergy(player) < energyUsage) {
                toggleModule(false);
                player.stopUsingItem();
            } else if (player.isUsingItem()) {
                useBlower(player, level, 60);
                if (!level.isClientSide()) {
                    ElectricItemUtils.drainPlayerEnergy(player, energyUsage, false);
                }
            } else if (level.isClientSide()) {
                Musique.stopPlayerSound(player, MPSSoundDictionary.SOUND_EVENT_LEAF_BLOWER.get());
            }
            return false;
        }

        @Override
        public boolean onPlayerTickInactive(Player player, Level level, @NotNull ItemStack itemStackIn, int moduleIndex) {
            if (level.isClientSide()) {
                Musique.stopPlayerSound(player, MPSSoundDictionary.SOUND_EVENT_LEAF_BLOWER.get());
            }
            return false;
        }

        @Override
        public InteractionResult use(ItemStack itemStackIn, Level level, Player player, InteractionHand hand) {
            if (isModuleOnline()) {
                if (getPlayerEnergy(player) >= getEnergyUsage()) {
                    player.startUsingItem(hand);
                    return InteractionResult.SUCCESS;
                }
            }
            return InteractionResult.PASS;
        }

        @Override
        public int getTier() {
            return 1;
        }

        @Override
        public String getModuleGroup() {
            return "";
        }

        @Override
        public boolean isAllowed() {
            return ToolModuleConfig.leafBlowerModuleIsAllowed;
        }

        private void useBlower(Player player, Level level, double fovDegrees) {
            double playerEnergy = ElectricItemUtils.getPlayerEnergy(player);
            if (playerEnergy >= getEnergyUsage()) {
                int radius = (int) applyPropertyModifiers(ModuleProperties.RADIUS);

                if (level.isClientSide()) {
                    if (NuminaClientConfig.useSounds) {
                        Musique.playerSound(player, MPSSoundDictionary.SOUND_EVENT_LEAF_BLOWER.get(), SoundSource.PLAYERS, 1, 1F, true);
                    }
                    return;
                }

                double eyeX = player.getX();
                double eyeY = player.getEyeY();
                double eyeZ = player.getZ();
                Vec3 lookAngle = player.getLookAngle().normalize();

                double maxAngleRad = Math.toRadians(fovDegrees / 2.0);
                double cosThreshold = Math.cos(maxAngleRad);
                double radiusSq = radius * radius;

                int minX = (int) Math.floor(eyeX - radius);
                int maxX = (int) Math.ceil(eyeX + radius);
                int minY = (int) Math.floor(eyeY - radius);
                int maxY = (int) Math.ceil(eyeY + radius);
                int minZ = (int) Math.floor(eyeZ - radius);
                int maxZ = (int) Math.ceil(eyeZ + radius);

                for (int x = minX; x <= maxX; x++) {
                    for (int y = minY; y <= maxY; y++) {
                        for (int z = minZ; z <= maxZ; z++) {
                            double dx = (x + 0.5) - eyeX;
                            double dy = (y + 0.5) - eyeY;
                            double dz = (z + 0.5) - eyeZ;

                            double distSq = dx * dx + dy * dy + dz * dz;
                            if (distSq > radiusSq || distSq == 0) {
                                continue;
                            }

                            double dist = Math.sqrt(distSq);
                            double dirX = dx / dist;
                            double dirY = dy / dist;
                            double dirZ = dz / dist;

                            double dotProduct = (lookAngle.x * dirX) + (lookAngle.y * dirY) + (lookAngle.z * dirZ);
                            if (dotProduct >= cosThreshold) {
                                blockCheckAndHarvest(player, level, new BlockPos(x, y, z));
                            }
                        }
                    }
                }
            }
        }

        @Override
        public double getEnergyUsage() {
            return applyPropertyModifiers(ModuleProperties.ENERGY_CONSUMPTION);
        }
    }

    static void blockCheckAndHarvest(Player player, Level world, BlockPos pos) {
        BlockState state = world.getBlockState(pos);
        Block block = state.getBlock();

        if(player instanceof ServerPlayer serverPlayer && world instanceof ServerLevel serverWorld) {
            if (world.isEmptyBlock(pos) || block == Blocks.BEDROCK) {
                return;
            }

            if (block == Blocks.SNOW || block == Blocks.SNOW_BLOCK || block == Blocks.POWDER_SNOW) {
                block.playerDestroy(serverWorld, serverPlayer, pos, state, world.getBlockEntity(pos), new ItemStack(Items.DIAMOND_SHOVEL));
                world.removeBlock(pos, false);
                return;
            }

            ItemStack shears = new ItemStack(Items.SHEARS);
            if (shears.isCorrectToolForDrops(state)) {
                block.playerDestroy(serverWorld, serverPlayer, pos, state, world.getBlockEntity(pos), new ItemStack(Items.SHEARS));
                world.removeBlock(pos, false);
                return;
            }

            if ((block instanceof IShearable || block instanceof VegetationBlock || block instanceof LeavesBlock)
                && block.canHarvestBlock(state, world, pos, player)) {
                block.playerDestroy(serverWorld, serverPlayer, pos, state, world.getBlockEntity(pos), new ItemStack(Items.SHEARS));
                world.removeBlock(pos, false);
            }
        }
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) {
        releaseUsing(stack, level, livingEntity, 99);
        return super.finishUsingItem(stack, level, livingEntity);
    }

    @Override
    public boolean releaseUsing(ItemStack itemStack, Level level, LivingEntity entity, int remainingTime) {
        if (level.isClientSide() && entity instanceof Player player) {
            Musique.stopPlayerSound(player, MPSSoundDictionary.SOUND_EVENT_LEAF_BLOWER.get());
        }
        return super.releaseUsing(itemStack, level, entity, remainingTime);
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 100;
    }
}
