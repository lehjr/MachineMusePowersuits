package lehjr.powersuits.common.item.block;

import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.rightclick.RightClickModule;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.container.InstallSalvageMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

import javax.annotation.Nonnull;

public class TinkerTableItem extends BlockItem {
    public TinkerTableItem(Block blockIn) {
        super(blockIn, new Item.Properties()
            .stacksTo(1)
            .setNoRepair());
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player playerIn, InteractionHand hand) {
        ItemStack stack = playerIn.getItemInHand(hand);
        if (!level.isClientSide() && playerIn instanceof ServerPlayer serverPlayer) {
            openGui(serverPlayer);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    public static void openGui(ServerPlayer serverPlayer) {
        SimpleMenuProvider container = new SimpleMenuProvider(
            (id, inventory, player) -> new InstallSalvageMenu(id, inventory, EquipmentSlot.MAINHAND, false, -1.0, -1.0),
            Component.translatable(MPSConstants.GUI_INSTALL_SALVAGE)
        );
        serverPlayer.openMenu(container, buffer -> {
            buffer.writeEnum(EquipmentSlot.MAINHAND);
            buffer.writeBoolean(false);
            buffer.writeDouble(-1.0);
            buffer.writeDouble(-1.0);
        });
    }

    public static class RightClickie extends RightClickModule {
        public RightClickie(@Nonnull ItemStack module) {
            super(module, ModuleCategory.TOOL, ModuleTarget.TOOLONLY);
        }

        @Override
        public boolean isModuleOnline() {
            return true;
        }

        @Override
        public InteractionResultHolder<ItemStack> use(@Nonnull ItemStack itemStackIn, Level level, Player playerIn, InteractionHand hand) {
            if (!level.isClientSide() && playerIn instanceof ServerPlayer serverPlayer) {
                openGui(serverPlayer);
            }
            return InteractionResultHolder.sidedSuccess(itemStackIn, level.isClientSide());
        }

        @Override
        public int getTier() {
            return 1;
        }

        @Override
        public boolean isAllowed() {
            return true;
        }
    }
}
