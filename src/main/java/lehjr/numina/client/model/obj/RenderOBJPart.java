package lehjr.numina.client.model.obj;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import lehjr.numina.common.capabilities.render.modelspec.ObjPartSpec;
import lehjr.numina.common.math.Color;
import lehjr.numina.common.utils.MathUtils;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.UVPair;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.LightCoordsUtil;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@OnlyIn(Dist.CLIENT)
public class RenderOBJPart extends ModelPart {
    public float xOffset = 0;
    public float yOffset = 0;
    public float zOffset = 0;
    public float xRotOffset = 0;
    public float yRotOffset = 0;
    public float zRotOffset = 0;

    ModelPart parent;

    public RenderOBJPart(Model<?> base, ModelPart parent) {
        super(new ArrayList<>(), new HashMap<>());
        this.parent = parent;
    }

    public void copyFrom(ModelPart pModelPart) {
        this.xScale = pModelPart.xScale;
        this.yScale = pModelPart.yScale;
        this.zScale = pModelPart.zScale;
        this.xRot = pModelPart.xRot + this.xRotOffset;
        this.yRot = pModelPart.yRot + this.yRotOffset;
        this.zRot = pModelPart.zRot + this.zRotOffset;
        this.x = pModelPart.x + this.xOffset;
        this.y = pModelPart.y + this.yOffset;
        this.z = pModelPart.z + this.zOffset;
    }

    public void render(ObjPartSpec partSpec, CompoundTag tag, PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, Color color, boolean glow) {
        partSpec.getPart().ifPresent(objBakedPart -> {
            if (this.visible) {
                poseStack.pushPose();
                translateAndRotate(poseStack);

                renderQuads(poseStack.last(),
                    buffer,
                    objBakedPart.getQuads(),
                    glow ? LightCoordsUtil.FULL_BRIGHT : packedLight,
                    packedOverlay,
                    color.getARGBInt(),
                    glow);
                poseStack.popPose();
            }
        });
    }

    @Override
    public void translateAndRotate(PoseStack matrixStackIn) {
        matrixStackIn.translate(0, -yOffset * MathUtils.DIV_16F, 0);
        super.translateAndRotate(matrixStackIn);
        matrixStackIn.mulPose(new Matrix4f().rotationX((float) Math.PI));
        matrixStackIn.translate(0, -yOffset * MathUtils.DIV_16F, 0);
    }

    public void renderQuads(PoseStack.Pose entry,
        VertexConsumer bufferIn,
        List<BakedQuad> quadsIn,
        int combinedLightIn,
        int combinedOverlayIn,
        int color,
        boolean glow) {
        for (BakedQuad bakedQuad : quadsIn) {
            addVertexData(bufferIn, entry, bakedQuad, combinedLightIn, combinedOverlayIn, color, glow);
        }
    }

    void addVertexData(VertexConsumer bufferIn,
        PoseStack.Pose pose,
        BakedQuad bakedQuad,
        int lightmapCoordIn,
        int packedOverlay,
        int color,
        boolean glow) {
        Matrix4f matrix4f = pose.pose();
        float scale = 0.0625F;
        int packedLight = glow ? LightCoordsUtil.FULL_BRIGHT : lightmapCoordIn;

        Vector3fc dirNormal = bakedQuad.direction().getUnitVec3f();
        Vector3f normal = pose.transformNormal(dirNormal.x(), dirNormal.y(), dirNormal.z(), new Vector3f());

        for (int i = 0; i < 4; i++) {
            Vector3fc vertPos = bakedQuad.position(i);
            long packedUV = bakedQuad.packedUV(i);
            float u = UVPair.unpackU(packedUV);
            float v = UVPair.unpackV(packedUV);

            Vector4f pos = matrix4f.transform(new Vector4f(vertPos.x() * scale, vertPos.y() * scale, vertPos.z() * scale, 1.0F));

            bufferIn.addVertex(
                pos.x(), pos.y(), pos.z(),
                color,
                u, v,
                packedOverlay,
                packedLight,
                normal.x(), normal.y(), normal.z()
            );
        }
    }

    @Override
    public void render(PoseStack pPoseStack, VertexConsumer pVertexConsumer, int pPackedLight, int pPackedOverlay) {
    }
}
