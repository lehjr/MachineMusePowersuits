package lehjr.powersuits.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import lehjr.numina.common.capabilities.inventory.modechanging.IModeChangingItem;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.TagUtils;
import lehjr.powersuits.common.item.module.weapon.SonicWeaponModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.event.SubmitCustomGeometryEvent;

public final class SonicBeamRenderer {
    private static final Identifier GUARDIAN_BEAM_LOCATION = Identifier.withDefaultNamespace("textures/entity/guardian/guardian_beam.png");
    private static final RenderType BEAM_RENDER_TYPE = RenderTypes.entityCutout(GUARDIAN_BEAM_LOCATION);

    private SonicBeamRenderer() {
    }

    public static void onSubmitCustomGeometry(SubmitCustomGeometryEvent event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null) {
            return;
        }

        float partialTick = mc.getDeltaTracker().getGameTimeDeltaPartialTick(true);
        Vec3 camPos = event.getLevelRenderState().cameraRenderState.pos;
        PoseStack poseStack = event.getPoseStack();
        SubmitNodeCollector collector = event.getSubmitNodeCollector();

        for (Player player : mc.level.players()) {
            ItemStack mainHand = player.getMainHandItem();
            IModeChangingItem mci = NuminaCapabilities.getModeChangingModularItem(mainHand);
            if (mci == null) {
                continue;
            }

            ItemStack activeModule = mci.getActiveModule();
            if (!(activeModule.getItem() instanceof SonicWeaponModule)) {
                continue;
            }

            int targetId = TagUtils.getModuleInt(activeModule, SonicWeaponModule.TAG_TARGET_ID);
            int chargeTicks = TagUtils.getModuleInt(activeModule, SonicWeaponModule.TAG_CHARGE_TICKS);
            if (targetId <= 0 || chargeTicks <= 0) {
                continue;
            }

            Entity targetEntity = mc.level.getEntity(targetId);
            if (!(targetEntity instanceof LivingEntity target) || !target.isAlive()) {
                continue;
            }

            float attackTime = chargeTicks + partialTick;
            float scale = Mth.clamp(attackTime / (float) SonicWeaponModule.MAX_CHARGE_TICKS, 0.0F, 1.0F);
            float texVOff = attackTime * 0.5F % 1.0F;

            Vec3 eyePos = player.getEyePosition(partialTick);
            Vec3 look = player.getViewVector(partialTick);
            Vec3 right = look.cross(new Vec3(0.0, 1.0, 0.0));
            if (right.lengthSqr() > 1.0E-6) {
                right = right.normalize().scale(0.28);
            }
            Vec3 startPos = eyePos.add(right).add(look.scale(0.35)).add(0.0, -0.15, 0.0);
            Vec3 targetPos = getInterpolatedPos(target, target.getBbHeight() * 0.5, partialTick);

            poseStack.pushPose();
            poseStack.translate(startPos.x - camPos.x, startPos.y - camPos.y, startPos.z - camPos.z);
            renderBeam(poseStack, collector, targetPos.subtract(startPos), attackTime, scale, texVOff);
            poseStack.popPose();
        }
    }

    private static Vec3 getInterpolatedPos(LivingEntity entity, double yOffset, float partialTick) {
        double x = Mth.lerp(partialTick, entity.xOld, entity.getX());
        double y = Mth.lerp(partialTick, entity.yOld, entity.getY()) + yOffset;
        double z = Mth.lerp(partialTick, entity.zOld, entity.getZ());
        return new Vec3(x, y, z);
    }

    private static void renderBeam(PoseStack poseStack, SubmitNodeCollector collector, Vec3 beamVector, float timeInTicks, float scale, float texVOff) {
        float length = (float) (beamVector.length() + 0.5);
        beamVector = beamVector.normalize();
        float xRot = (float) Math.acos(beamVector.y);
        float yRot = (float) (Math.PI / 2.0) - (float) Math.atan2(beamVector.z, beamVector.x);
        poseStack.rotateDegrees(Axis.YP, yRot * (180.0F / (float) Math.PI));
        poseStack.rotateDegrees(Axis.XP, xRot * (180.0F / (float) Math.PI));

        float rot = timeInTicks * 0.05F * -1.5F;
        float colorScale = scale * scale;
        int red = 64 + (int) (colorScale * 191.0F);
        int green = 32 + (int) (colorScale * 191.0F);
        int blue = 128 - (int) (colorScale * 64.0F);

        float wnx = Mth.cos(rot + (float) (Math.PI * 3.0 / 4.0)) * 0.282F;
        float wnz = Mth.sin(rot + (float) (Math.PI * 3.0 / 4.0)) * 0.282F;
        float enx = Mth.cos(rot + (float) (Math.PI / 4.0)) * 0.282F;
        float enz = Mth.sin(rot + (float) (Math.PI / 4.0)) * 0.282F;
        float wsx = Mth.cos(rot + (float) (Math.PI * 5.0 / 4.0)) * 0.282F;
        float wsz = Mth.sin(rot + (float) (Math.PI * 5.0 / 4.0)) * 0.282F;
        float esx = Mth.cos(rot + (float) (Math.PI * 7.0 / 4.0)) * 0.282F;
        float esz = Mth.sin(rot + (float) (Math.PI * 7.0 / 4.0)) * 0.282F;

        float wx = Mth.cos(rot + (float) Math.PI) * 0.2F;
        float wz = Mth.sin(rot + (float) Math.PI) * 0.2F;
        float ex = Mth.cos(rot) * 0.2F;
        float ez = Mth.sin(rot) * 0.2F;
        float nx = Mth.cos(rot + (float) (Math.PI / 2.0)) * 0.2F;
        float nz = Mth.sin(rot + (float) (Math.PI / 2.0)) * 0.2F;
        float sx = Mth.cos(rot + (float) (Math.PI * 3.0 / 2.0)) * 0.2F;
        float sz = Mth.sin(rot + (float) (Math.PI * 3.0 / 2.0)) * 0.2F;

        float minV = -1.0F + texVOff;
        float maxV = minV + length * 2.5F;

        collector.submitCustomGeometry(poseStack, BEAM_RENDER_TYPE, (pose, buffer) -> {
            vertex(buffer, pose, wx, length, wz, red, green, blue, 0.4999F, maxV);
            vertex(buffer, pose, wx, 0.0F, wz, red, green, blue, 0.4999F, minV);
            vertex(buffer, pose, ex, 0.0F, ez, red, green, blue, 0.0F, minV);
            vertex(buffer, pose, ex, length, ez, red, green, blue, 0.0F, maxV);

            vertex(buffer, pose, nx, length, nz, red, green, blue, 0.4999F, maxV);
            vertex(buffer, pose, nx, 0.0F, nz, red, green, blue, 0.4999F, minV);
            vertex(buffer, pose, sx, 0.0F, sz, red, green, blue, 0.0F, minV);
            vertex(buffer, pose, sx, length, sz, red, green, blue, 0.0F, maxV);

            float vBase = Mth.floor(timeInTicks) % 2 == 0 ? 0.5F : 0.0F;
            vertex(buffer, pose, wnx, length, wnz, red, green, blue, 0.5F, vBase + 0.5F);
            vertex(buffer, pose, enx, length, enz, red, green, blue, 1.0F, vBase + 0.5F);
            vertex(buffer, pose, esx, length, esz, red, green, blue, 1.0F, vBase);
            vertex(buffer, pose, wsx, length, wsz, red, green, blue, 0.5F, vBase);
        });
    }

    private static void vertex(VertexConsumer builder, PoseStack.Pose pose, float x, float y, float z, int red, int green, int blue, float u, float v) {
        builder.addVertex(pose, x, y, z)
            .setColor(red, green, blue, 255)
            .setUv(u, v)
            .setOverlay(OverlayTexture.NO_OVERLAY)
            .setLight(15728880)
            .setNormal(pose, 0.0F, 1.0F, 0.0F);
    }
}
