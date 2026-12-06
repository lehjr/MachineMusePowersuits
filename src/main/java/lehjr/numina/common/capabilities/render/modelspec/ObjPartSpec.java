package lehjr.numina.common.capabilities.render.modelspec;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Transformation;
import lehjr.numina.client.model.obj.OBJBakedPart;
import lehjr.numina.common.math.Color;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.joml.Matrix4f;
import org.joml.Quaternionf;

import java.util.Optional;

/**
 * Ported to Java by lehjr on 11/8/16.
 */
@OnlyIn(Dist.CLIENT)
public class ObjPartSpec extends PartSpecBase {
    private Transformation partTransform = Transformation.IDENTITY;

    public ObjPartSpec(final ObjModelSpec objModelSpec,
                       final SpecBinding binding,
                       final String partName,
                       final Color color,
                       final Boolean defaultglow) {
        super(objModelSpec, binding, partName, color, defaultglow);
    }

    public Transformation getPartTransform() {
        return partTransform;
    }

    public void setPartTransform(Transformation partTransform) {
        this.partTransform = partTransform;
    }

    @Override
    String getNamePrefix() {
        return "model.";
    }

    public Optional<OBJBakedPart> getPart() {
        return getParent().getModel().map(objBakedCompositeModel -> objBakedCompositeModel.getPart(this.partName));
    }

//    public void applyTransform(PoseStack poseStack) {
//        if (partTransform != Transformation.identity()) {
//            PoseStack stack = new PoseStack();
//            stack.pushTransformation(partTransform);
//            // Apply the transformation to the real matrix stack
//            Matrix4f tMat = stack.last().pose();
//            Matrix3f nMat = stack.last().normal();
//            poseStack.last().pose().mul(tMat);
//            poseStack.last().normal().mul(nMat);
//        }
//    }

    ObjModelSpec getParent() {
        return (ObjModelSpec) this.spec;
    }

    public void apply(boolean pLeftHand, PoseStack pPoseStack) {
        if (this.partTransform != Transformation.IDENTITY) {
            if (!pLeftHand) {
                pPoseStack.mulPose(this.partTransform.getMatrix());
                return;
            }

            float f = this.partTransform.leftRotation().x();
            float f1 = -this.partTransform.leftRotation().y();
            float f2 = -this.partTransform.leftRotation().z();

            Matrix4f mat = new Matrix4f()
                .translate(-this.partTransform.translation().x(), this.partTransform.translation().y(), this.partTransform.translation().z())
                .rotate(new Quaternionf(f, f1, f2, this.partTransform.leftRotation().w()))
                .scale(this.partTransform.scale().x(), this.partTransform.scale().y(), this.partTransform.scale().z())
                .rotate(new Quaternionf(
                    this.partTransform.rightRotation().x(),
                    -this.partTransform.rightRotation().y(),
                    -this.partTransform.rightRotation().z(),
                    this.partTransform.rightRotation().w()
                ));
            pPoseStack.mulPose(mat);
        }
    }
}
