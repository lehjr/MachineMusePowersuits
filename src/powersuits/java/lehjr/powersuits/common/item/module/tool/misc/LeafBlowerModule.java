package lehjr.powersuits.common.item.module.tool.misc;

import lehjr.numina.client.config.NuminaClientConfig;
import lehjr.numina.client.sound.Musique;
import lehjr.numina.common.capabilities.inventory.modechanging.IModeChangingItem;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.rightclick.IRightClickModule;
import lehjr.numina.common.capabilities.module.tickable.PlayerTickModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.powersuits.client.sound.MPSSoundDictionary;
import lehjr.powersuits.common.config.module.ToolModuleConfig;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.IShearable;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nonnull;
import java.util.stream.IntStream;

public class LeafBlowerModule extends AbstractPowerModule {
    private static final ItemStack VIRTUAL_SHOVEL = new ItemStack(Items.DIAMOND_SHOVEL);
    private static final ItemStack VIRTUAL_SHEARS = new ItemStack(Items.SHEARS);

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 100;
    }

    public static class Ticker extends PlayerTickModule implements IRightClickModule {
        public Ticker(ItemStack module) {
            super(module, ModuleCategory.TOOL, ModuleTarget.TOOLONLY);
            addBaseProperty(ModuleProperties.ENERGY_CONSUMPTION, ToolModuleConfig.leafBlowerModuleEnergyConsumptionBase, "FE");
            addTradeoffProperty(ModuleProperties.RADIUS, ModuleProperties.ENERGY_CONSUMPTION, ToolModuleConfig.leafBlowerModuleEnergyConsumptionRadiusMultipler);

            addBaseProperty(ModuleProperties.RADIUS, 1, "m");
            addIntTradeoffProperty(ModuleProperties.RADIUS, ModuleProperties.RADIUS, ToolModuleConfig.leafBlowerModuleRadiusMax - 1, "m", 1, 1);
        }

        private boolean isActivelyUsingBlower(Player player) {
            if (!player.isUsingItem()) {
                return false;
            }
            ItemStack usedItem = player.getUseItem();
            IModeChangingItem mci = NuminaCapabilities.getModeChangingModularItem(usedItem);
            return mci != null && mci.getActiveModule().is(getModule().getItem());
        }

        @Override
        public boolean onPlayerTickActive(Player player, Level level, @Nonnull ItemStack itemStackIn, int moduleIndex) {
            double energyUsage = getEnergyUsage();
            if (isActivelyUsingBlower(player)) {
                if (Double.compare(ElectricItemUtils.getPlayerEnergy(player), energyUsage) == -1) {
                    player.stopUsingItem();
                    if (level.isClientSide()) {
                        Musique.stopPlayerSound(player, MPSSoundDictionary.SOUND_EVENT_LEAF_BLOWER.get());
                    }
                } else {
                    useBlower(player, level, 60);
                    if (!level.isClientSide()) {
                        ElectricItemUtils.drainPlayerEnergy(player, energyUsage, false);
                    }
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
        public InteractionResultHolder<ItemStack> use(ItemStack itemStackIn, Level level, Player player, InteractionHand hand) {
            if (isModuleOnline() && Double.compare(ElectricItemUtils.getPlayerEnergy(player), getEnergyUsage()) != -1) {
                player.startUsingItem(hand);
                return InteractionResultHolder.success(itemStackIn);
            }
            return InteractionResultHolder.pass(itemStackIn);
        }

        @Override
        public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) {
            releaseUsing(stack, level, livingEntity, 99);
            return stack;
        }

        @Override
        public void releaseUsing(ItemStack stack, Level level, LivingEntity livingEntity, int timeCharged) {
            if (level.isClientSide() && livingEntity instanceof Player player) {
                Musique.stopPlayerSound(player, MPSSoundDictionary.SOUND_EVENT_LEAF_BLOWER.get());
            }
        }

        @Override
        public int getTier() {
            return 1;
        }

        @Override
        public boolean isAllowed() {
            return ToolModuleConfig.leafBlowerModuleIsAllowed;
        }

        private void useBlower(Player player, Level level, double fovDegrees) {
            if (level.isClientSide()) {
                if (NuminaClientConfig.useSounds) {
                    Musique.playerSound(player, MPSSoundDictionary.SOUND_EVENT_LEAF_BLOWER.get(), SoundSource.PLAYERS, 1.0F, 1.0F, true);
                }
                return;
            }

            int radius = (int) applyPropertyModifiers(ModuleProperties.RADIUS);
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

            for (int x : IntStream.rangeClosed(minX, maxX).toArray()) {
                for (int y : IntStream.rangeClosed(minY, maxY).toArray()) {
                    for (int z : IntStream.rangeClosed(minZ, maxZ).toArray()) {
                        double dx = (x + 0.5) - eyeX;
                        double dy = (y + 0.5) - eyeY;
                        double dz = (z + 0.5) - eyeZ;
                        double distSq = dx * dx + dy * dy + dz * dz;

                        if (Double.compare(distSq, radiusSq) == 1 || Double.compare(distSq, 0.0) == 0) {
                            continue;
                        }

                        double dist = Math.sqrt(distSq);
                        double dotProduct = (lookAngle.x * (dx / dist)) + (lookAngle.y * (dy / dist)) + (lookAngle.z * (dz / dist));

                        if (Double.compare(dotProduct, cosThreshold) != -1) {
                            blockCheckAndHarvest(player, level, new BlockPos(x, y, z));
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
        if (world.isClientSide() || !world.mayInteract(player, pos)) {
            return;
        }
        BlockState state = world.getBlockState(pos);
        Block block = state.getBlock();

        if (world.isEmptyBlock(pos) || block == Blocks.BEDROCK) {
            return;
        }

        if (block == Blocks.SNOW || block == Blocks.SNOW_BLOCK || block == Blocks.POWDER_SNOW) {
            block.playerDestroy(world, player, pos, state, world.getBlockEntity(pos), VIRTUAL_SHOVEL.copy());
            world.removeBlock(pos, false);
            return;
        }

        if (VIRTUAL_SHEARS.isCorrectToolForDrops(state)) {
            block.playerDestroy(world, player, pos, state, world.getBlockEntity(pos), VIRTUAL_SHEARS.copy());
            world.removeBlock(pos, false);
            return;
        }

        if ((block instanceof IShearable || block instanceof BushBlock || block instanceof LeavesBlock)
            && block.canHarvestBlock(state, world, pos, player)) {
            block.playerDestroy(world, player, pos, state, world.getBlockEntity(pos), VIRTUAL_SHEARS.copy());
            world.removeBlock(pos, false);
        }
    }
}
