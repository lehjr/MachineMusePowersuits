//package lehjr.powersuits.client.model.item;
//
//import lehjr.powersuits.common.constants.MPSConstants;
//import net.minecraft.client.model.Model;
//import net.minecraft.client.model.geom.ModelLayerLocation;
//import net.minecraft.client.model.geom.ModelPart;
//import net.minecraft.client.model.geom.PartPose;
//import net.minecraft.client.model.geom.builders.CubeDeformation;
//import net.minecraft.client.model.geom.builders.CubeListBuilder;
//import net.minecraft.client.model.geom.builders.LayerDefinition;
//import net.minecraft.client.model.geom.builders.MeshDefinition;
//import net.minecraft.client.model.geom.builders.PartDefinition;
//import net.minecraft.client.renderer.rendertype.RenderTypes;
//import net.minecraft.resources.Identifier;
//import net.minecraft.util.Unit;
//
//public class ToolModel2 extends Model<Unit> {
//    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(Identifier.fromNamespaceAndPath(MPSConstants.MOD_ID, "toolmodel"), "main");
//    public static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(MPSConstants.MOD_ID, "textures/item/toolmodel.png");
//
//    public ToolModel2(ModelPart root) {
//        super(root, RenderTypes::entitySolid);
//    }
//
//    public static LayerDefinition createLayer() {
//        MeshDefinition meshdefinition = new MeshDefinition();
//        PartDefinition partdefinition = meshdefinition.getRoot();
//
//        partdefinition.addOrReplaceChild("mainarm",
//            CubeListBuilder.create().texOffs(0, 16)
//                .addBox(-3.0F, 0.0F, -8.0F, 6.0F, 6.0F, 10.0F, new CubeDeformation(0.0F)),
//            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2618F, 0.0F, 0.0F));
//
//        partdefinition.addOrReplaceChild("armorright",
//            CubeListBuilder.create().texOffs(42, 0).mirror().addBox(-4.0F, -1.0F, -9.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)).mirror(false),
//            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2618F, 0.0F, 0.0F));
//
//        partdefinition.addOrReplaceChild("armorleft",
//            CubeListBuilder.create().texOffs(42, 0).addBox(1.0F, -1.0F, -9.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)),
//            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2618F, 0.0F, 0.0F));
//
//        partdefinition.addOrReplaceChild("wristtopright",
//            CubeListBuilder.create().texOffs(0, 11).addBox(-2.0F, 1.0F, 2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)),
//            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2618F, 0.0F, 0.0F));
//
//        partdefinition.addOrReplaceChild("wristtopleft",
//            CubeListBuilder.create().texOffs(0, 11).addBox(1.0F, 1.0F, 2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)),
//            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2618F, 0.0F, 0.0F));
//
//        partdefinition.addOrReplaceChild("wristbottomright",
//            CubeListBuilder.create().texOffs(0, 11).addBox(-2.0F, 3.0F, 2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)),
//            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2618F, 0.0F, 0.0F));
//
//        partdefinition.addOrReplaceChild("wristbottomleft",
//            CubeListBuilder.create().texOffs(0, 11).addBox(1.0F, 3.0F, 2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)),
//            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2618F, 0.0F, 0.0F));
//
//        PartDefinition index1 = partdefinition.addOrReplaceChild("index1",
//            CubeListBuilder.create(), PartPose.offsetAndRotation(-3.5F, -1.5F, 10.0F, 0.2618F, 0.0F, 0.0F));
//        index1.addOrReplaceChild("index2",
//            CubeListBuilder.create(), PartPose.offset(-3.5F, -1.5F, 10.0F));
//
//        PartDefinition middlefinger1 = partdefinition.addOrReplaceChild("middlefinger1",
//            CubeListBuilder.create(), PartPose.offsetAndRotation(-1.5F, -1.5F, 10.0F, 0.2618F, 0.0F, 0.0F));
//        middlefinger1.addOrReplaceChild("middlefinger2",
//            CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3444F, 0.0F, 0.0F));
//
//        PartDefinition ringfinger1 = partdefinition.addOrReplaceChild("ringfinger1",
//            CubeListBuilder.create(), PartPose.offsetAndRotation(0.5F, -1.5F, 10.0F, 0.2618F, 0.0F, 0.0F));
//        ringfinger1.addOrReplaceChild("ringfinger2",
//            CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.2618F, 0.0F, 0.0F));
//
//        PartDefinition pinky1 = partdefinition.addOrReplaceChild("pinky1",
//            CubeListBuilder.create(), PartPose.offsetAndRotation(2.5F, -1.5F, 10.0F, 0.2618F, 0.0F, 0.0F));
//        pinky1.addOrReplaceChild("pinky2",
//            CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.4538F, 0.0F, 0.0F));
//
//        PartDefinition thumb1 = partdefinition.addOrReplaceChild("thumb1",
//            CubeListBuilder.create(), PartPose.offsetAndRotation(-4.0F, 1.5F, 8.0F, 0.0F, -0.4014F, 0.0F));
//        thumb1.addOrReplaceChild("thumb2",
//            CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
//
//        partdefinition.addOrReplaceChild("fingerguard",
//            CubeListBuilder.create().texOffs(28, 9).addBox(-2.0F, -2.0F, 8.1F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)),
//            PartPose.offset(0.0F, 0.0F, 0.0F));
//
//        partdefinition.addOrReplaceChild("crystalholder",
//            CubeListBuilder.create().texOffs(48, 13).addBox(-2.0F, -1.0F, -3.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)),
//            PartPose.offset(0.0F, 0.0F, 0.0F));
//
//        partdefinition.addOrReplaceChild("crystal",
//            CubeListBuilder.create().texOffs(32, 27).addBox(-1.0F, -2.0F, -2.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)),
//            PartPose.offset(0.0F, 0.0F, 0.0F));
//
//        partdefinition.addOrReplaceChild("supportright1",
//            CubeListBuilder.create().texOffs(54, 27).addBox(-2.2F, -0.8F, -6.0667F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
//            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2723F, -1.067F, 0.0F));
//
//        partdefinition.addOrReplaceChild("supportright2",
//            CubeListBuilder.create().texOffs(52, 21).addBox(-6.0F, 0.4667F, 2.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)),
//            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.633F, 0.0F));
//
//        partdefinition.addOrReplaceChild("supportright3",
//            CubeListBuilder.create().texOffs(52, 21).addBox(-6.1F, 1.0F, -0.8333F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
//            PartPose.offset(0.0F, 0.0F, 0.0F));
//
//        partdefinition.addOrReplaceChild("supportright4",
//            CubeListBuilder.create().texOffs(52, 21).addBox(-7.6333F, 0.4667F, 1.7F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)),
//            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.3688F, 0.0F));
//
//        partdefinition.addOrReplaceChild("supportright5",
//            CubeListBuilder.create().texOffs(54, 27).addBox(-1.1333F, 1.0F, 6.3333F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
//            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7714F, 0.0F));
//
//        partdefinition.addOrReplaceChild("supportbaseright",
//            CubeListBuilder.create().texOffs(47, 21).addBox(-4.4333F, -0.6667F, -5.4F, 3.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)),
//            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2618F, 0.0F, 0.0F));
//
//        partdefinition.addOrReplaceChild("palm",
//            CubeListBuilder.create().texOffs(18, 0).addBox(-3.0F, -1.0F, 5.0F, 7.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)),
//            PartPose.offset(0.0F, 0.0F, 0.0F));
//
//        partdefinition.addOrReplaceChild("supportbaseleft",
//            CubeListBuilder.create().texOffs(47, 21).addBox(1.4F, -0.6667F, -5.4F, 3.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)),
//            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2618F, 0.0F, 0.0F));
//
//        partdefinition.addOrReplaceChild("supportleftfront",
//            CubeListBuilder.create().texOffs(49, 23).addBox(3.3333F, 0.3333F, 4.6667F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)),
//            PartPose.offset(0.0F, 0.0F, 0.0F));
//
//        partdefinition.addOrReplaceChild("supportrightfront",
//            CubeListBuilder.create().texOffs(49, 23).addBox(-3.3F, 0.3333F, 4.6667F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)),
//            PartPose.offset(0.0F, 0.0F, 0.0F));
//
//        partdefinition.addOrReplaceChild("supportleft1",
//            CubeListBuilder.create().texOffs(54, 27).addBox(-1.8F, -0.4F, -6.0667F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
//            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2723F, 1.067F, 0.0F));
//
//        partdefinition.addOrReplaceChild("supportleft2",
//            CubeListBuilder.create().texOffs(52, 21).addBox(4.0F, 0.4667F, 2.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)),
//            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.633F, 0.0F));
//
//        partdefinition.addOrReplaceChild("supportleft3",
//            CubeListBuilder.create().texOffs(52, 21).addBox(5.5F, 1.0F, -0.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
//            PartPose.offset(0.0F, 0.0F, 0.0F));
//
//        partdefinition.addOrReplaceChild("supportleft4",
//            CubeListBuilder.create().texOffs(52, 21).addBox(5.9F, 0.4667F, 1.7F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)),
//            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.3688F, 0.0F));
//
//        partdefinition.addOrReplaceChild("supportleft5",
//            CubeListBuilder.create().texOffs(54, 27).addBox(-3.1333F, 1.0F, 7.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
//            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.7714F, 0.0F));
//
//        return LayerDefinition.create(meshdefinition, 64, 32);
//    }
//}
