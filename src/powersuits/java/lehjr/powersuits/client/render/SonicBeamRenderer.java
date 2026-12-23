package lehjr.powersuits.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import lehjr.numina.common.capabilities.inventory.modechanging.IModeChangingItem;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.TagUtils;
import lehjr.powersuits.common.item.module.weapon.SonicWeaponModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

public final class SonicBeamRenderer {
    private static final ResourceLocation GUARDIAN_BEAM_LOCATION = ResourceLocation.withDefaultNamespace("textures/entity/guardian_beam.png");
    private static final RenderType BEAM_RENDER_TYPE = RenderType.entityCutoutNoCull(GUARDIAN_BEAM_LOCATION);

    private SonicBeamRenderer() {
    }

    public static void onRenderLevelStage(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_ENTITIES) {
            return;
        }

        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null) {
            return;
        }

        float partialTick = event.getPartialTick();
        Vec3 camPos = event.getCamera().getPosition();
        PoseStack poseStack = event.getPoseStack();
        MultiBufferSource.BufferSource bufferSource = mc.renderBuffers().bufferSource();
        boolean renderedAny = false;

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
            renderBeam(poseStack, bufferSource, targetPos.subtract(startPos), attackTime, scale, texVOff);
            poseStack.popPose();
            renderedAny = true;
        }

        if (renderedAny) {
            bufferSource.endBatch(BEAM_RENDER_TYPE);
        }
    }

    private static Vec3 getInterpolatedPos(LivingEntity entity, double yOffset, float partialTick) {
        double x = Mth.lerp(partialTick, entity.xOld, entity.getX());
        double y = Mth.lerp(partialTick, entity.yOld, entity.getY()) + yOffset;
        double z = Mth.lerp(partialTick, entity.zOld, entity.getZ());
        return new Vec3(x, y, z);
    }

    private static void renderBeam(PoseStack poseStack, MultiBufferSource bufferSource, Vec3 beamVector, float timeInTicks, float scale, float texVOff) {
        float length = (float) (beamVector.length() + 0.5);
        beamVector = beamVector.normalize();
        float xRot = (float) Math.acos(beamVector.y);
        float yRot = (float) (Math.PI / 2.0) - (float) Math.atan2(beamVector.z, beamVector.x);
        poseStack.mulPose(Axis.YP.rotationDegrees(yRot * (180.0F / (float) Math.PI)));
        poseStack.mulPose(Axis.XP.rotationDegrees(xRot * (180.0F / (float) Math.PI)));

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

        PoseStack.Pose pose = poseStack.last();
        Matrix4f poseMatrix = pose.pose();
        Matrix3f normalMatrix = pose.normal();
        VertexConsumer buffer = bufferSource.getBuffer(BEAM_RENDER_TYPE);

        vertex(buffer, poseMatrix, normalMatrix, wx, length, wz, red, green, blue, 0.4999F, maxV);
        vertex(buffer, poseMatrix, normalMatrix, wx, 0.0F, wz, red, green, blue, 0.4999F, minV);
        vertex(buffer, poseMatrix, normalMatrix, ex, 0.0F, ez, red, green, blue, 0.0F, minV);
        vertex(buffer, poseMatrix, normalMatrix, ex, length, ez, red, green, blue, 0.0F, maxV);

        vertex(buffer, poseMatrix, normalMatrix, nx, length, nz, red, green, blue, 0.4999F, maxV);
        vertex(buffer, poseMatrix, normalMatrix, nx, 0.0F, nz, red, green, blue, 0.4999F, minV);
        vertex(buffer, poseMatrix, normalMatrix, sx, 0.0F, sz, red, green, blue, 0.0F, minV);
        vertex(buffer, poseMatrix, normalMatrix, sx, length, sz, red, green, blue, 0.0F, maxV);

        float vBase = Mth.floor(timeInTicks) % 2 == 0 ? 0.5F : 0.0F;
        vertex(buffer, poseMatrix, normalMatrix, wnx, length, wnz, red, green, blue, 0.5F, vBase + 0.5F);
        vertex(buffer, poseMatrix, normalMatrix, enx, length, enz, red, green, blue, 1.0F, vBase + 0.5F);
        vertex(buffer, poseMatrix, normalMatrix, esx, length, esz, red, green, blue, 1.0F, vBase);
        vertex(buffer, poseMatrix, normalMatrix, wsx, length, wsz, red, green, blue, 0.5F, vBase);
    }

    private static void vertex(VertexConsumer builder, Matrix4f poseMatrix, Matrix3f normalMatrix, float x, float y, float z, int red, int green, int blue, float u, float v) {
        builder.vertex(poseMatrix, x, y, z)
                .color(red, green, blue, 255)
                .uv(u, v)
                .overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(15728880)
                .normal(normalMatrix, 0.0F, 1.0F, 0.0F)
                .endVertex();
    }
}