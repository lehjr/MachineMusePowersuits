package lehjr.numina.client.model.item.armor;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import lehjr.numina.client.model.obj.RenderOBJPart;
import lehjr.numina.common.base.NuminaLogger;
import lehjr.numina.common.capabilities.render.modelspec.MorphTarget;
import lehjr.numina.common.capabilities.render.modelspec.ObjPartSpec;
import lehjr.numina.common.math.Color;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.HumanoidArm;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

import java.util.HashMap;
import java.util.Map;

/**
 * Author: MachineMuse (Claire Semple)
 * Created: 9:24 PM, 11/07/13
 * <p>
 * Ported to Java by lehjr on 11/7/16.
 * <p>
 */
@OnlyIn(Dist.CLIENT)
public class HighPolyArmor<S extends HumanoidRenderState> extends HumanoidModel<S> {
    public CompoundTag renderSpec = null;
    public EquipmentSlot visibleSection = EquipmentSlot.HEAD;
    Map<ModelPart, RenderOBJPart> mpToRp = new HashMap<>();

    public HighPolyArmor(ModelPart root) {
        super(root);
        init();
    }

    public void copyPropertiesFrom(HumanoidModel<?> otherModel) {
        if (!mpToRp.isEmpty()) {
            mpToRp.get(head).copyFrom(otherModel.head);
            mpToRp.get(body).copyFrom(otherModel.body);
            mpToRp.get(rightArm).copyFrom(otherModel.rightArm);
            mpToRp.get(leftArm).copyFrom(otherModel.leftArm);
            mpToRp.get(rightLeg).copyFrom(otherModel.rightLeg);
            mpToRp.get(leftLeg).copyFrom(otherModel.leftLeg);
        }
    }

    public RenderOBJPart getPart(MorphTarget target) {
        return mpToRp.get(target.apply(this));
    }


    public void renderToBuffer(ObjPartSpec partSpec, CompoundTag tag, PoseStack poseStack, VertexConsumer pBuffer, int packedLight, int packedOverlay, Color color) {
        RenderOBJPart part = mpToRp.get(partSpec.getBinding().getTarget().apply(this));
        if (part != null ) {
            poseStack.pushPose();
            part.render(partSpec, tag, poseStack, pBuffer, packedLight, packedOverlay, color, partSpec.getGlow());
            poseStack.popPose();
        } else {
            NuminaLogger.logError("cannot render null part");
        }
    }

    @Override
    public ModelPart getArm(HumanoidArm pSide) {
        return mpToRp.get(super.getArm(pSide));
    }

    @Override
    public ModelPart getHead() {
        return mpToRp.get(head);
    }

    public void init() {
        addPartWithInitialOffsets(head, 0.0F, 25.0F, 0.0F);
        addPartWithInitialOffsets(body, 0.0F, 24.0F, 0.0F);
        addPartWithInitialOffsets(rightArm, 5.0F, 24.0F, 0.0F);
        addPartWithInitialOffsets(leftArm, -5.0F, 24.0F, 0.0F);
        addPartWithInitialOffsets(rightLeg, 1.9F, 12.0F, 0.0F);
        addPartWithInitialOffsets(leftLeg, -1.9F, 12.0F, 0.0F);
    }

    public void addPartWithInitialOffsets(ModelPart mp, float x, float y, float z) {
        RenderOBJPart rp = new RenderOBJPart(this, mp);
        rp.setPos(x, y, z);

        rp.xOffset = x;
        rp.yOffset = y;
        rp.zOffset = z;
        mpToRp.put(mp, rp);
    }
}
