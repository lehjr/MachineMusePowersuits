package lehjr.numina.common.container.slot;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.datafixers.util.Pair;
import lehjr.numina.client.gui.NuminaIcons;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.math.Color;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;

public class CategoryIconSlotItemHandler extends IconSlotItemHandler {
    final ModuleCategory category;

    public CategoryIconSlotItemHandler(ResourceHandler<ItemResource> itemHandler, int parent, int index, int xPosition, int yPosition, ModuleCategory category) {
        super(itemHandler, parent, index, xPosition, yPosition);
        this.category = category;
    }

    @OnlyIn(Dist.CLIENT)
    @Override
    public void drawIconAt(PoseStack matrixStack, double posX, double posY, Color color) {
        Pair<Identifier, Identifier> iconPair = SlotBackgrounds.getIconLocationPairForCategory(category);
        if (iconPair != null) {
            NuminaIcons.DrawableIcon icon = NuminaIcons.getIcon(iconPair.getSecond());
            if (icon != null) {
                icon.renderIconScaledWithColor(matrixStack, posX, posY, 16, 16, Color.WHITE);
            }
        }
    }
}
