package lehjr.powersuits.client.render.item;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.serialization.MapCodec;
import lehjr.numina.common.capabilities.inventory.modechanging.IModeChangingItem;
import lehjr.numina.common.capabilities.module.chargable.IChargeableModule;
import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.capabilities.render.modelspec.IModelSpec;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.math.Color;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.tags.NBTTagAccessor;
import lehjr.powersuits.client.model.item.PowerFistModel2;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.function.Consumer;

public class PowerFistSpecialRenderer implements SpecialModelRenderer<PowerFistSpecialRenderer.RenderData> {
    private static final int WHITE = Color.WHITE.getARGBInt();

    private final PowerFistModel2 powerFistModelRight;
    private final PowerFistModel2 powerFistModelLeft;

    public PowerFistSpecialRenderer() {
        this.powerFistModelRight = new PowerFistModel2(true);
        this.powerFistModelLeft = new PowerFistModel2(false);
    }

    @Nullable
    @Override
    public RenderData extractArgument(ItemStack itemStack) {
        IModelSpec specNBTCap = NuminaCapabilities.getRenderCapability(itemStack);
        if (specNBTCap == null) {
            return null;
        }

        float firingPercent = 0.0F;
        IModeChangingItem modeChanging = NuminaCapabilities.getModeChangingModularItem(itemStack);
        if (modeChanging != null) {
            ItemStack activeModule = modeChanging.getActiveModule();
            IPowerModule pm = NuminaCapabilities.getPowerModuleCapability(activeModule);
            if(pm instanceof IChargeableModule chargeableModule) {
                Player holder = findHoldingPlayer(itemStack);
                if (holder != null) {
                    firingPercent = chargeableModule.getChargePercent(itemStack, holder);
                }
            }
        }

        CompoundTag renderTag = specNBTCap.getRenderTagOrDefault();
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
