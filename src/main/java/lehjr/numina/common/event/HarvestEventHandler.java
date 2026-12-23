package lehjr.numina.common.event;

import lehjr.numina.common.capabilities.inventory.modechanging.IModeChangingItem;
import lehjr.numina.common.capabilities.module.blockbreaking.IBlockBreakingModule;
import lehjr.numina.common.capabilities.module.enhancement.IMiningEnhancementModule;
import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.capabilities.render.highlight.IHighlight;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.ElectricItemUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.NonNullList;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

public class HarvestEventHandler {
    @SubscribeEvent
    public static void handleHarvestCheck(PlayerEvent.HarvestCheck event) {
        Player player = event.getEntity();
        BlockState state = event.getTargetBlock();

        IModeChangingItem mci = NuminaCapabilities.getModeChangingModularItem(player.getMainHandItem());
        if (mci == null) {
            return;
        }

        if (!state.requiresCorrectToolForDrops()) {
            event.setCanHarvest(true);
            return;
        }

        HitResult rayTraceResult = pick(player, 1.0F);
        if (!(rayTraceResult instanceof BlockHitResult blockHitResult)) {
            return;
        }

        BlockPos pos = blockHitResult.getBlockPos();
        double playerEnergy = ElectricItemUtils.getPlayerEnergy(player);
        for (IBlockBreakingModule bbm : getOnlineBlockBreakingModules(mci)) {
            if (bbm.canHarvestBlock(mci.getModularItemStack(), state, player, pos, playerEnergy)) {
                event.setCanHarvest(true);
                return;
            }
        }
    }

    @SubscribeEvent
    public static void onBlockBreak(BlockEvent.BreakEvent event) {
        Player player = event.getPlayer();
        ItemStack tool = player.getMainHandItem();
        IModeChangingItem mci = NuminaCapabilities.getModeChangingModularItem(tool);
        if (mci != null) {
            BlockHitResult blockHitResult = resolveBlockHit(player, event.getPos());
            event.setCanceled(mci.onBlockStartBreak(tool, blockHitResult, player, player.level()));
        }
    }

    @SubscribeEvent
    public static void handleBreakSpeed(PlayerEvent.BreakSpeed event) {
        Player player = event.getEntity();
        Level level = player.level();
        ItemStack tool = player.getInventory().getSelected();
        IModeChangingItem mci = NuminaCapabilities.getModeChangingModularItem(tool);
        if (mci == null) {
            return;
        }

        double playerEnergy = ElectricItemUtils.getPlayerEnergy(player);
        NonNullList<IBlockBreakingModule> modules = getOnlineBlockBreakingModules(mci);
        BlockState state = event.getState();
        BlockHitResult blockHitResult = resolveBlockHit(player, event.getPosition().orElse(null));
        BlockPos pos = blockHitResult.getBlockPos().immutable();

        ItemStack activeModule = mci.getActiveModule();
        IPowerModule moduleCap = mci.getModuleCapability(activeModule);
        if (moduleCap instanceof IMiningEnhancementModule me && me.isModuleOnline()) {
            HashMap<IHighlight.BlockPostionData, Integer> blockPositionsMap = me.getBlockPositions(
                    tool,
                    blockHitResult,
                    player,
                    level,
                    modules,
                    playerEnergy
            );

            if (!blockPositionsMap.isEmpty()) {
                List<Double> toolSpeeds = new ArrayList<>();
                for (Map.Entry<IHighlight.BlockPostionData, Integer> entry : blockPositionsMap.entrySet()) {
                    IHighlight.BlockPostionData data = entry.getKey();
                    if (data.canHarvest() && data.bbm() != null) {
                        toolSpeeds.add(data.bbm().applyPropertyModifiers(ModuleProperties.HARVEST_SPEED));
                    }
                }

                double avgToolSpeed = toolSpeeds.stream().mapToDouble(Double::doubleValue).average().orElse(1.0);
                double enhancementMultiplier = me.applyPropertyModifiers(ModuleProperties.HARVEST_SPEED);
                event.setNewSpeed((float) (avgToolSpeed * enhancementMultiplier));
                return;
            }
        }

        boolean handled = false;
        for (IBlockBreakingModule bbm : modules) {
            if (bbm.canHarvestBlock(tool, state, player, pos, playerEnergy)) {
                if (event.getNewSpeed() == 0) {
                    event.setNewSpeed(1);
                }
                handled = true;
                bbm.handleBreakSpeed(event);
                break;
            }
        }
        if (!handled) {
            if (state.requiresCorrectToolForDrops()) {
                event.setNewSpeed(0);
            } else {
                event.setNewSpeed(1.0F);
            }
        }
    }

    private static NonNullList<IBlockBreakingModule> getOnlineBlockBreakingModules(IModeChangingItem mci) {
        NonNullList<IBlockBreakingModule> modules = NonNullList.create();
        IntStream.range(0, mci.getSlots()).forEach(i -> {
            IPowerModule pm = mci.getModuleCapability(mci.getStackInSlot(i));
            if (pm instanceof IBlockBreakingModule bbm && bbm.isModuleOnline()) {
                modules.add(bbm);
            }
        });
        return modules;
    }

    private static BlockHitResult resolveBlockHit(Player player, @Nullable BlockPos fallbackPos) {
        HitResult rayTraceResult = pick(player, 1.0F);
        if (rayTraceResult instanceof BlockHitResult hit && (fallbackPos == null || hit.getBlockPos().equals(fallbackPos))) {
            return hit;
        }
        BlockPos pos = fallbackPos != null ? fallbackPos : BlockPos.containing(player.getEyePosition(1.0F).add(player.getViewVector(1.0F).scale(player.getBlockReach())));
        Vec3 look = player.getViewVector(1.0F);
        Direction face = Direction.getNearest(look.x, look.y, look.z).getOpposite();
        return new BlockHitResult(Vec3.atCenterOf(pos), face, pos, false);
    }

    private static HitResult pick(Player player, float partialTick) {
        double blockInteractionRange = player.getBlockReach();
        double entityInteractionRange = player.getEntityReach();
        double max = Math.max(blockInteractionRange, entityInteractionRange);
        double maxSquared = Mth.square(max);

        Vec3 eyePosition = player.getEyePosition(partialTick);
        HitResult hitresult = player.pick(max, partialTick, false);
        double distanceToEyeSqr = hitresult.getLocation().distanceToSqr(eyePosition);
        if (hitresult.getType() != HitResult.Type.MISS) {
            maxSquared = distanceToEyeSqr;
            max = Math.sqrt(distanceToEyeSqr);
        }

        Vec3 vec31 = player.getViewVector(partialTick);
        Vec3 vec32 = eyePosition.add(vec31.x * max, vec31.y * max, vec31.z * max);
        AABB aabb = player.getBoundingBox().expandTowards(vec31.scale(max)).inflate(1.0, 1.0, 1.0);
        EntityHitResult entityhitresult = ProjectileUtil.getEntityHitResult(
                player,
                eyePosition,
                vec32,
                aabb,
                entity -> !entity.isSpectator() && entity.isPickable(),
                maxSquared
        );
        if (entityhitresult != null && entityhitresult.getLocation().distanceToSqr(eyePosition) - distanceToEyeSqr <= 0) {
            return filterHitResult(entityhitresult, eyePosition, entityInteractionRange);
        }
        return filterHitResult(hitresult, eyePosition, blockInteractionRange);
    }

    private static HitResult filterHitResult(HitResult hitResult, Vec3 pos, double interactionRange) {
        Vec3 loc = hitResult.getLocation();
        if (!loc.closerThan(pos, interactionRange)) {
            Direction direction = Direction.getNearest(loc.x - pos.x, loc.y - pos.y, loc.z - pos.z);
            return BlockHitResult.miss(loc, direction, BlockPos.containing(loc));
        }
        return hitResult;
    }
}