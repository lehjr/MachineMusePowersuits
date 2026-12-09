package lehjr.numina.client.render.item;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Transformation;
import lehjr.numina.client.model.helper.ModelTransformCalibration;
import lehjr.numina.client.model.item.armor.ArmorModelInstance;
import lehjr.numina.client.model.item.armor.HighPolyArmor;
import lehjr.numina.common.base.NuminaLogger;
import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.numina.common.capabilities.render.modelspec.IModelSpec;
import lehjr.numina.common.capabilities.render.modelspec.JavaPartSpec;
import lehjr.numina.common.capabilities.render.modelspec.NuminaModelSpecRegistry;
import lehjr.numina.common.capabilities.render.modelspec.ObjPartSpec;
import lehjr.numina.common.capabilities.render.modelspec.PartSpecBase;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.math.Color;
import lehjr.numina.common.registration.NuminaCapabilities;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.ArmorModelSet;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.Identifier;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.Equippable;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import org.jspecify.annotations.Nullable;

import javax.annotation.Nonnull;
import java.util.Map;

public class NuminaArmorLayer<S extends HumanoidRenderState, M extends HumanoidModel<S>> extends RenderLayer<S, M> {
    private final ModelTransformCalibration calibration = ModelTransformCalibration.CALIBRATION;
    private final Identifier powersuitsTransparentArmor = Identifier.fromNamespaceAndPath("powersuits", "transparent_armor");

    private final ArmorModelSet<HumanoidModel<S>> armorModels;

    public NuminaArmorLayer(RenderLayerParent<S, M> entityRenderer, EntityModelSet modelSet) {
        super(entityRenderer);
        this.armorModels = ArmorModelSet.bake(ModelLayers.PLAYER_ARMOR, modelSet, HumanoidModel::new);
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector nodeCollector, int packedLight, S state, float yRot, float xRot) {
        renderArmorPiece(poseStack, nodeCollector, state, EquipmentSlot.HEAD, state.headEquipment, packedLight);
        renderArmorPiece(poseStack, nodeCollector, state, EquipmentSlot.CHEST, state.chestEquipment, packedLight);
        renderArmorPiece(poseStack, nodeCollector, state, EquipmentSlot.LEGS, state.legsEquipment, packedLight);
        renderArmorPiece(poseStack, nodeCollector, state, EquipmentSlot.FEET, state.feetEquipment, packedLight);
    }

    private void renderArmorPiece(
        PoseStack poseStack,
        SubmitNodeCollector nodeCollector,
        S state,
        EquipmentSlot slot,
        ItemStack itemstack,
        int packedLight
    ) {

        if (itemstack.isEmpty()) {
            return;
        }

        Equippable equippable = itemstack.get(DataComponents.EQUIPPABLE);
        IModelSpec renderCapability = getRenderCapability(itemstack);

        if (equippable == null || equippable.slot() != slot || renderCapability == null) {
            return;
        }

        if (doesBypassRender(itemstack)) {
            return;
        }

        CompoundTag renderTag = renderCapability.getRenderTagOrDefault();
        if (renderTag == null || renderTag.isEmpty()) {
            return;
        }

        int[] colors = renderTag.getIntArray(NuminaConstants.COLORS).orElseGet(() -> new int[0]);
        if (colors.length == 0) {
            colors = new int[]{Color.WHITE.getARGBInt()};
        }
        // FIXME: rendering stops here. Find out where the render tag breaks... model spec not loading?
        for (Map.Entry<String, Tag> entry : renderTag.entrySet()) {
            if (!(entry.getValue() instanceof CompoundTag tag)) {
                continue;
            }

            PartSpecBase partSpec = NuminaModelSpecRegistry.getInstance().getPart(tag);
            if (partSpec == null) {
                continue;
            }

            int ix = partSpec.getColorIndex(tag);
            int partColor = (ix < colors.length && ix >= 0) ? colors[ix] : -1;
            Color color = new Color(partColor);
            boolean glow = partSpec.getGlow(tag);
            int light = glow ? LightCoordsUtil.FULL_BRIGHT : packedLight;

//            if (partSpec instanceof JavaPartSpec javaPartSpec) {
//                Identifier location = javaPartSpec.getTextureLocation();
//                M parentModel = this.getParentModel();
//                ModelPart part = partSpec.getBinding().target().apply(parentModel);
//                if (part != null) {
//                    poseStack.pushPose();
//                    part.translateAndRotate(poseStack);
//                    nodeCollector.submitCustomGeometry(
//                        poseStack,
//                        RenderTypes.entityTranslucent(location),
//                        (pose, consumer) -> part.compile(pose, consumer, light, OverlayTexture.NO_OVERLAY, color.getARGBInt())
//                    );
//                    poseStack.popPose();
//                }
            if (partSpec instanceof JavaPartSpec javaPartSpec) {
                Identifier location = javaPartSpec.getTextureLocation();
                HumanoidModel<S> armorModel = this.armorModels.get(slot);
                armorModel.setupAnim(state);
                ModelPart part = partSpec.getBinding().target().apply(armorModel);
                if (part != null) {
                    poseStack.pushPose();
                    part.translateAndRotate(poseStack);
                    nodeCollector.submitCustomGeometry(
                        poseStack,
                        RenderTypes.entityTranslucent(location),
                        (pose, consumer) -> part.compile(pose, consumer, light, OverlayTexture.NO_OVERLAY, color.getARGBInt())
                    );
                    poseStack.popPose();
                }
            } else if (partSpec instanceof ObjPartSpec objPartSpec) {
                poseStack.pushPose();
                Transformation transform = calibration.getTransform();
                if (!transform.isIdentity()) {
                    poseStack.mulPose(transform);
                }

                HighPolyArmor highPolyArmor = ArmorModelInstance.getInstance();
                highPolyArmor.copyPropertiesFrom(getParentModel());
                nodeCollector.submitCustomGeometry(
                    poseStack,
                    RenderTypes.entityTranslucent(TextureAtlas.LOCATION_ITEMS),
                    (pose, consumer) -> {
                        PoseStack innerPose = new PoseStack();
                        innerPose.last().pose().set(pose.pose());
                        innerPose.last().normal().set(pose.normal());
                        highPolyArmor.renderToBuffer(objPartSpec, tag, innerPose, consumer, light, OverlayTexture.NO_OVERLAY, color);
                    }
                );

                poseStack.popPose();
            }
        }
    }

    boolean doesBypassRender(@Nonnull ItemStack itemStack) {
        IModularItem iModularItem =  NuminaCapabilities.getModularItem(itemStack);
        if (iModularItem != null) {
            return iModularItem.isModuleOnline(powersuitsTransparentArmor);
        }
        return false;
    }

    @Nullable
    IModelSpec getRenderCapability(ItemStack itemStack) {
        return NuminaCapabilities.getRenderCapability(itemStack);
    }
}
