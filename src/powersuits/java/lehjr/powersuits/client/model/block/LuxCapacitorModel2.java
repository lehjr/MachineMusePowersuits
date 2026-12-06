package lehjr.powersuits.client.model.block;

import lehjr.powersuits.common.constants.MPSConstants;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;

import java.util.function.Function;

public class LuxCapacitorModel2 extends Model<Void> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(Identifier.fromNamespaceAndPath(MPSConstants.MOD_ID, "luxcapacitor"), "main");
    public final ModelPart baseLower;
    public final ModelPart baseUpper;
    public final ModelPart lens;

    public LuxCapacitorModel2(Function<Identifier, RenderType> pRenderType) {
        super(createLayer().bakeRoot(), pRenderType);
        this.baseLower = this.root.getChild("baseLower");
        this.baseUpper = this.root.getChild("baseUpper");
        this.lens = this.root.getChild("lens");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        partdefinition.addOrReplaceChild("baseLower", CubeListBuilder.create().texOffs(0, 0).addBox(-6.5F, 22.0F, -6.5F, 13.0F, 2.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        partdefinition.addOrReplaceChild("baseUpper", CubeListBuilder.create().texOffs(0, 0).addBox(-5.25F, 21.0F, -5.75F, 11.0F, 2.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        partdefinition.addOrReplaceChild("lens", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, 20.8F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 16, 16);
    }
}
