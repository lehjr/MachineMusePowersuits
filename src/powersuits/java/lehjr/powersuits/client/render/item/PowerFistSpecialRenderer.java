package lehjr.powersuits.client.render.item;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.serialization.MapCodec;
import lehjr.numina.common.base.NuminaLogger;
import lehjr.numina.common.capabilities.inventory.modechanging.IModeChangingItem;
import lehjr.numina.common.capabilities.render.modelspec.IModelSpec;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.math.Color;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.tags.NBTTagAccessor;
import lehjr.numina.common.utils.ItemUtils;
import lehjr.powersuits.client.model.item.PowerFistModel2;
import lehjr.powersuits.common.constants.MPSConstants;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

public class PowerFistSpecialRenderer implements SpecialModelRenderer<PowerFistSpecialRenderer.RenderData> {
    public static final Identifier POWER_FIST_ICON = Identifier.fromNamespaceAndPath(MPSConstants.MOD_ID, "textures/item/handitem.png");
    private static final int WHITE = Color.WHITE.getARGBInt();

    private final PowerFistModel2 powerFistModelRight;
    private final PowerFistModel2 powerFistModelLeft;

    @Nullable
    private static FiringData firingData = null;

    public PowerFistSpecialRenderer() {
        this.powerFistModelRight = new PowerFistModel2(true);
        this.powerFistModelLeft = new PowerFistModel2(false);
    }

    @Nullable
    public static FiringData getFiringData() {
        return firingData;
    }

    public static void setFiringData(@Nullable FiringData data) {
        firingData = data;
    }

    @Nullable
    @Override
    public RenderData extractArgument(ItemStack itemStack) {
        IModelSpec specNBTCap = NuminaCapabilities.getRenderCapability(itemStack);

        if (specNBTCap == null) {
            return null;
        }

        float firingPercent = 0F;
        if (firingData != null && ItemStack.matches(itemStack, firingData.itemInHand()) && firingData.player().isUsingItem()) {
            LocalPlayer player = firingData.player();
            IModeChangingItem modeChanging = NuminaCapabilities.getModeChangingModularItem(firingData.itemInHand());
            if (modeChanging != null) {
                ItemStack module = modeChanging.getActiveModule();
                int maxDuration = modeChanging.getModularItemStack().getUseDuration(player);
                if (!module.isEmpty()) {
                    int actualCount = maxDuration - player.getUseItemRemainingTicks();
                    float currentPlasma = Objects.equals(ItemUtils.getRegistryName(module), MPSConstants.PLASMA_CANNON_MODULE)
                        ? Math.min(actualCount, 50F) * 2F
                        : Math.min(actualCount, 40F) * 2.5F;
                    if (currentPlasma > 0) {
                        firingPercent = currentPlasma * 0.01F;
                    }
                }
            }
        }

        CompoundTag renderTag = specNBTCap != null ? specNBTCap.getRenderTag() : null;
        int[] colors = new int[]{WHITE};
        List<CompoundTag> parts = List.of();
        if (renderTag != null && !renderTag.isEmpty()) {
            colors = renderTag.getIntArray(NuminaConstants.COLORS).orElse(new int[]{WHITE});
            if (colors.length == 0) {
                colors = new int[]{WHITE};
            }
            parts = NBTTagAccessor.getValues(renderTag);
        }

        return new RenderData(firingPercent, colors, parts);
    }

    @Override
    public void submit(@Nullable RenderData data, PoseStack poseStack, SubmitNodeCollector collector, int packedLight, int packedOverlay, boolean hasFoil, int outlineColor) {
        if (data == null) {
            return;
        }

        boolean isLeftHand = poseStack.last().pose().determinant() < 0.0F;
        PowerFistModel2 modelToRender = isLeftHand ? powerFistModelLeft : powerFistModelRight;

        if (data.firingPercent() > 0) {
            modelToRender.setFiringPose(data.firingPercent());
        } else {
            modelToRender.setNeutralPose();
        }

        collector.submitCustomGeometry(poseStack, RenderTypes.entityTranslucentCull(PowerFistModel2.TEXTURE), (pose, consumer) -> {
            PoseStack localStack = new PoseStack();
            localStack.last().pose().set(pose.pose());
            localStack.last().normal().set(pose.normal());

            if (!data.parts().isEmpty()) {
                for (CompoundTag nbt : data.parts()) {
                    modelToRender.renderPart(nbt, data.colors(), localStack, consumer, packedLight, packedOverlay);
                }
            } else {
                modelToRender.resetAllPartsVisible();
                modelToRender.renderToBuffer(localStack, consumer, packedLight, packedOverlay, WHITE);
            }
        });
    }

    @Override
    public void getExtents(Consumer<Vector3fc> output) {
        output.accept(new Vector3f(-1.0F, -1.0F, -1.0F));
        output.accept(new Vector3f(1.0F, 1.0F, 1.0F));
    }

    public record RenderData(float firingPercent, int[] colors, List<CompoundTag> parts) {
    }

    public record FiringData(LocalPlayer player, HumanoidArm arm, ItemStack itemInHand) {
        public FiringData {
            Objects.requireNonNull(arm);
            Objects.requireNonNull(itemInHand);
            Objects.requireNonNull(player);
        }
    }

    public record Unbaked() implements SpecialModelRenderer.Unbaked<PowerFistSpecialRenderer.RenderData> {
        public static final MapCodec<Unbaked> MAP_CODEC = MapCodec.unit(Unbaked::new);

        @Override
        public SpecialModelRenderer<PowerFistSpecialRenderer.RenderData> bake(BakingContext context) {
            return new PowerFistSpecialRenderer();
        }

        @Override
        public MapCodec<Unbaked> type() {
            return MAP_CODEC;
        }
    }
}
