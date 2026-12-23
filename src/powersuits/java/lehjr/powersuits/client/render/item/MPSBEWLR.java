package lehjr.powersuits.client.render.item;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import lehjr.numina.common.capabilities.inventory.modechanging.IModeChangingItem;
import lehjr.numina.common.capabilities.module.chargable.IChargeableModule;
import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.math.Color;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.tags.NBTTagAccessor;
import lehjr.numina.common.utils.ItemUtils;
import lehjr.powersuits.client.model.block.TinkerTableModel;
import lehjr.powersuits.client.model.item.PowerFistModel2;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.constants.MPSRegistryNames;
import lehjr.powersuits.common.item.electric.tool.PowerFist;
import lehjr.powersuits.common.registration.MPSItems;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.capabilities.ForgeCapabilities;

import javax.annotation.Nullable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

public class MPSBEWLR extends BlockEntityWithoutLevelRenderer {
    TinkerTableModel tinkerTableModel;
    PowerFistModel2 powerFistModelRight;
    PowerFistModel2 powerFistModelLeft;

    public MPSBEWLR() {
        super(Minecraft.getInstance().getBlockEntityRenderDispatcher(), new EntityModelSet());
        tinkerTableModel = new TinkerTableModel();
        powerFistModelRight = new PowerFistModel2(true);
        powerFistModelLeft = new PowerFistModel2(false);
    }

    @Override
    public void renderByItem(ItemStack itemStack, ItemDisplayContext transformType, PoseStack poseStack, MultiBufferSource buffer, int packedLight, int packedOverlay) {
        Item item = itemStack.getItem();
        /** Important: the render types used here are not the same for each transform due to issues each one has in different perspectives (rendering issues with the screens) */
        if (item.equals(MPSItems.TINKER_TABLE_ITEM.get())) {
            switch (transformType) {
                case FIRST_PERSON_LEFT_HAND ->
                        tinkerTableModel.renderToBuffer(poseStack, buffer.getBuffer(RenderType.entityTranslucentCull(TinkerTableModel.TEXTURE)), packedLight, packedOverlay, 1F, 1F, 1F, 1F);
                case FIRST_PERSON_RIGHT_HAND ->
                        tinkerTableModel.renderToBuffer(poseStack, buffer.getBuffer(RenderType.entityTranslucentCull(TinkerTableModel.TEXTURE)), packedLight, packedOverlay, 1F, 1F, 1F, 1F);
                case GUI ->
                        tinkerTableModel.renderToBuffer(poseStack, buffer.getBuffer(RenderType.entityTranslucentCull(TinkerTableModel.TEXTURE)), packedLight, packedOverlay, 1F, 1F, 1F, 1F);
                case HEAD ->
                        tinkerTableModel.renderToBuffer(poseStack, buffer.getBuffer(RenderType.entityTranslucentCull(TinkerTableModel.TEXTURE)), packedLight, packedOverlay, 1F, 1F, 1F, 1F);
                case FIXED ->
                        tinkerTableModel.renderToBuffer(poseStack, buffer.getBuffer(RenderType.itemEntityTranslucentCull(TinkerTableModel.TEXTURE)), packedLight, packedOverlay, 1F, 1F, 1F, 1F);
                case GROUND ->
                        tinkerTableModel.renderToBuffer(poseStack, buffer.getBuffer(RenderType.itemEntityTranslucentCull(TinkerTableModel.TEXTURE)), packedLight, packedOverlay, 1F, 1F, 1F, 1F);
                case THIRD_PERSON_LEFT_HAND ->
                        tinkerTableModel.renderToBuffer(poseStack, buffer.getBuffer(RenderType.itemEntityTranslucentCull(TinkerTableModel.TEXTURE)), packedLight, packedOverlay, 1F, 1F, 1F, 1F);
                case THIRD_PERSON_RIGHT_HAND ->
                        tinkerTableModel.renderToBuffer(poseStack, buffer.getBuffer(RenderType.itemEntityTranslucentCull(TinkerTableModel.TEXTURE)), packedLight, packedOverlay, 1F, 1F, 1F, 1F);
            }
        }
        if (item instanceof PowerFist) {
            float firingPercent = 0.0F;
            IModeChangingItem modeChanging = NuminaCapabilities.getModeChangingModularItem(itemStack);
            if (modeChanging != null) {
                ItemStack activeModule = modeChanging.getActiveModule();
                IPowerModule pm = modeChanging.getModuleCapability(activeModule);
                if (pm instanceof IChargeableModule chargeableModule) {
                    Player holder = findHoldingPlayer(itemStack);
                    if (holder != null) {
                        firingPercent = chargeableModule.getChargePercent(itemStack, holder);
                    }
                }
            }

            final float resolvedFiringPercent = firingPercent;
            itemStack.getCapability(NuminaCapabilities.RENDER).ifPresent(specNBTCap -> {
                CompoundTag renderTag = specNBTCap.getRenderTag();
                PowerFistModel2 modelToRender = (transformType == ItemDisplayContext.FIRST_PERSON_LEFT_HAND || transformType == ItemDisplayContext.THIRD_PERSON_LEFT_HAND)
                        ? powerFistModelLeft
                        : powerFistModelRight;

                if (resolvedFiringPercent > 0) {
                    modelToRender.setFiringPose(resolvedFiringPercent);
                } else {
                    modelToRender.setNeutralPose();
                }

                VertexConsumer consumer = buffer.getBuffer(RenderType.entityTranslucentCull(PowerFistModel2.TEXTURE));

                if (renderTag != null && !renderTag.isEmpty()) {
                    int[] colors = renderTag.getIntArray(ModuleProperties.COLORS);
                    if (colors.length == 0) {
                        colors = new int[]{Color.WHITE.getARGBInt()};
                    }
                    for (CompoundTag nbt : NBTTagAccessor.getValues(renderTag)) {
                        modelToRender.renderPart(nbt, colors, poseStack, consumer, packedLight, packedOverlay);
                    }
                } else {
                    modelToRender.resetAllPartsVisible();
                    modelToRender.renderToBuffer(poseStack, consumer, packedLight, packedOverlay, 1, 1, 1, 1);
                }
            });
        }
    }

    @Nullable
    private static Player findHoldingPlayer(ItemStack stack) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player != null && (ItemStack.matches(stack, mc.player.getMainHandItem()) || ItemStack.matches(stack, mc.player.getOffhandItem()))) {
            return mc.player;
        }
        if (mc.level != null) {
            for (Player player : mc.level.players()) {
                if (ItemStack.matches(stack, player.getMainHandItem()) || ItemStack.matches(stack, player.getOffhandItem())) {
                    return player;
                }
            }
        }
        return null;
    }

    FiringData firingData = null;

    public void setFiringData(FiringData firingData) {
        this.firingData = firingData;
    }

    public record FiringData(LocalPlayer player, HumanoidArm arm, ItemStack itemInHand) {
        public FiringData {
            Objects.requireNonNull(arm);
            Objects.requireNonNull(itemInHand);
            Objects.requireNonNull(player);
        }
    }
}
