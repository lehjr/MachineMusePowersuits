package lehjr.numina.common.item;

import lehjr.numina.common.utils.AdditionalInfo;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;

import java.util.List;
import java.util.function.Consumer;

public class ComponentItem extends Item {
    public ComponentItem(Item.Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(
        ItemStack itemStack,
        TooltipContext context,
        TooltipDisplay tooltipDisplay,
        Consumer<Component> tooltipAdder,
        TooltipFlag flags
    ) {
        super.appendHoverText(itemStack, context, tooltipDisplay, tooltipAdder, flags);
        AdditionalInfo.appendHoverText(itemStack, tooltipAdder);
    }
}
