package lehjr.powersuits.client.model.block;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import lehjr.numina.common.math.Color;
import lehjr.powersuits.common.constants.MPSConstants;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.Unit;
import net.neoforged.neoforge.common.util.TransformationHelper;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.util.Random;

public class TinkerTableModel extends Model<Unit> {
    public static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(MPSConstants.MOD_ID, "textures/models/tinkertable_tx.png");
    private final ModelPart root;
    private static Random random = new Random();
    public TinkerTableModel(ModelPart root) {
        super(root, RenderTypes::itemTranslucent);
        this.root = root;
    }

    public TinkerTableModel() {
        this(createLayer().bakeRoot());
    }

    public static LayerDefinition createLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        partdefinition.addOrReplaceChild("foot1", CubeListBuilder.create().texOffs( 82, 13).addBox(0.0F, 0.0F, 0.0F, 4.0F, 3.0F, 3.0F).mirror(), PartPose.offset(-7.0F, 21.0F, -2.0F));
        partdefinition.addOrReplaceChild("fatfoot1", CubeListBuilder.create().texOffs( 96, 13).addBox(0.0F, 0.0F, 0.0F, 4.0F, 3.0F, 4.0F).mirror(), PartPose.offset(-2.0F, 21.0F, 2.0F));
        partdefinition.addOrReplaceChild("fatfoot2", CubeListBuilder.create().texOffs( 96, 13).addBox(0.0F, 0.0F, 0.0F, 4.0F, 3.0F, 4.0F).mirror(), PartPose.offsetAndRotation(2.0F, 21.0F, -3.0F,3.141592653589793F, -8.742277643018003E-8F, 3.141592653589793F));
        partdefinition.addOrReplaceChild("cube", CubeListBuilder.create().texOffs( 96, 20).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F).mirror(), PartPose.offset(0.0F, 0.0F, 0.0F));
        partdefinition.addOrReplaceChild("screen3", CubeListBuilder.create().texOffs( 1, 1).addBox(0.0F, 0.0F, 0.0F, 11.0F, 0.0F, 14.0F).mirror(), PartPose.offset(-9.67F, 3.47F, -7.0F));
        partdefinition.addOrReplaceChild("screen2", CubeListBuilder.create().texOffs( 0, 32).addBox(0.0F, 0.0F, 0.0F, 8.0F, 0.0F, 11.0F).mirror(), PartPose.offset(2.0F, 4.966667F, -6.0F));
        partdefinition.addOrReplaceChild("screen1", CubeListBuilder.create().texOffs( 3, 20).addBox(0.0F, 0.0F, 0.0F, 14.0F, 0.0F, 7.0F).mirror(), PartPose.offset(-6.0F, 2.47F, 3.0F));
        partdefinition.addOrReplaceChild("middletable", CubeListBuilder.create().texOffs( 40, 49).addBox(-5.0F, 1.0F, -5.0F, 17.0F, 3.0F, 18.0F), PartPose.offset(-4.0F, 10.0F, -4.0F));
        partdefinition.addOrReplaceChild("uppertable", CubeListBuilder.create().texOffs( 56, 28).addBox(0.0F, 0.0F, 0.0F, 12.0F, 5.0F, 16.0F).mirror(), PartPose.offset(-8.0F, 10.0F, -8.0F));
        partdefinition.addOrReplaceChild("particles", CubeListBuilder.create().texOffs( 90, 0).addBox(0.0F, 0.0F, 0.0F, 6.0F, 7.0F, 5.0F).mirror(), PartPose.offset(-3.0F, 15.0F, -3.0F));
        partdefinition.addOrReplaceChild("footbase",  CubeListBuilder.create().texOffs( 0, 54).addBox(-5.0F, 8.0F, -5.0F, 12.0F, 2.0F, 11.0F).mirror(), PartPose.offset(-1.0F, 14.0F, -1.0F));
        partdefinition.addOrReplaceChild("backsupport", CubeListBuilder.create().texOffs( 38, 34).addBox(0.0F, 0.0F, -2.0F, 2.0F, 8.0F, 7.0F).mirror(), PartPose.offset(3.0F, 14.0F, -2.0F));
        partdefinition.addOrReplaceChild("tank3", CubeListBuilder.create().texOffs( 51, 18).addBox(0.0F, 0.0F, 0.0F, 3.0F, 5.0F, 3.0F), PartPose.offset(6.0F, 10.0F, 3.0F));
        partdefinition.addOrReplaceChild("tank2", CubeListBuilder.create().texOffs( 51, 18).addBox(0.0F, 0.0F, 0.0F, 3.0F, 5.0F, 3.0F), PartPose.offset(6.0F, 10.0F, -2.0F));
        partdefinition.addOrReplaceChild("tank1", CubeListBuilder.create().texOffs( 51, 18).addBox(0.0F, 0.0F, 0.0F, 3.0F, 5.0F, 3.0F), PartPose.offset(6.0F, 10.0F, -7.0F));
        partdefinition.addOrReplaceChild("wireshort4", CubeListBuilder.create().texOffs( 71, 15).addBox(0.0F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F).mirror(), PartPose.offset(7.0F, 15.0F, -1.0F));
        partdefinition.addOrReplaceChild("wireshort3", CubeListBuilder.create().texOffs( 71, 15).addBox(0.0F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F).mirror(), PartPose.offset(7.0F, 15.0F, -6.0F));
        partdefinition.addOrReplaceChild("wireshort2", CubeListBuilder.create().texOffs( 69, 13).addBox(0.0F, 0.0F, 0.0F, 2.0F, 1.0F, 1.0F).mirror(), PartPose.offset(5.0F, 17.0F, -1.0F));
        partdefinition.addOrReplaceChild("wireshort1",  CubeListBuilder.create().texOffs( 71, 15).addBox(0.0F, 0.0F, 5.0F, 1.0F, 2.0F, 1.0F).mirror(), PartPose.offset(7.0F, 15.0F, -1.0F));
        partdefinition.addOrReplaceChild("wirelong1", CubeListBuilder.create().texOffs( 77, 1).addBox(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 11.0F).mirror(), PartPose.offset(7.0F, 17.0F, -6.0F));

        return LayerDefinition.create(meshdefinition, 112, 70);
    }

    public void renderModel(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        int timestep = (int) ((System.currentTimeMillis()) % 10000);
        double angle = timestep * Math.PI / 5000.0;

        // 1. Render static table body (excluding floating cube and screens)
        poseStack.pushPose();
        poseStack.mulPose(TransformationHelper.quatFromXYZ(new Vector3f(180.0F, 0.0F, 0.0F), true).get(new Matrix4f()));
        poseStack.translate(0.5F, -1.5F, -0.5F);
        root.children.forEach((name, part) -> {
            if (!name.equals("cube") && !name.startsWith("screen")) {
                part.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
            }
        });

        // 2. Render fullbright holographic screens with subtle out-of-phase bobbing
        int screenLight = LightCoordsUtil.FULL_BRIGHT;
        int screenColor = Color.WHITE.withAlpha(0.85F).getARGBInt();
        String[] screens = {"screen1", "screen2", "screen3"};
        for (int i = 0; i < screens.length; i++) {
            ModelPart screen = root.children.get(screens[i]);
            if (screen != null) {
                poseStack.pushPose();
                float bob = (float) Math.sin(angle * 2.0 + (i * 2.1)) * 0.15F;
                poseStack.translate(0.0F, bob, 0.0F);
                screen.render(poseStack, vertexConsumer, screenLight, packedOverlay, screenColor);
                poseStack.popPose();
            }
        }
        poseStack.popPose();

        // 3. Render corner-balanced spinning & bobbing cube
        poseStack.pushPose();
        poseStack.translate(0.5F, 1.05F + (float) (0.02 * Math.sin(angle * 3.0)), 0.5F);
        poseStack.mulPose(Axis.YP.rotationDegrees((float) Math.toDegrees(angle)).get(new Matrix4f()));
        poseStack.mulPose(Axis.ZP.rotationDegrees(35.2643897F).get(new Matrix4f()));
        poseStack.mulPose(Axis.XP.rotationDegrees(45.0F).get(new Matrix4f()));
        poseStack.scale(0.5F, 0.5F, 0.5F);
        root.children.get("cube").render(
            poseStack,
            vertexConsumer,
            LightCoordsUtil.FULL_BRIGHT,
            packedOverlay,
            Color.WHITE.withAlpha(0.8F).getARGBInt()
        );
        poseStack.popPose();
    }

    // FIXME!! remove when done figurign out
    @FunctionalInterface
    public interface Axis1 {
        Axis1 XN = (xrot) -> (new Quaternionf()).rotationX(-xrot);
        Axis1 XP = (xrot) -> (new Quaternionf()).rotationX(xrot);
        Axis1 YN = (yrot) -> (new Quaternionf()).rotationY(-yrot);
        Axis1 YP = (yrot) -> (new Quaternionf()).rotationY(yrot);
        Axis1 ZN = (zrot) -> (new Quaternionf()).rotationZ(-zrot);
        Axis1 ZP = (zrot) -> (new Quaternionf()).rotationZ(zrot);

        static Axis1 of(Vector3f pAxis) {
            return (rot) -> (new Quaternionf()).rotationAxis(rot, pAxis);
        }

        Quaternionf rotation(float pRadians);

        default Quaternionf rotationDegrees(float pDegrees) {
            return this.rotation(pDegrees * ((float)Math.PI / 180F));
        }
    }
}
