package lehjr.powersuits.common.item.block;

import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.rightclick.IRightClickModule;
import lehjr.numina.common.capabilities.module.rightclick.RightClickModule;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.powersuits.client.event.ModelBakeEventHandler;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.container.InstallSalvageMenu;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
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
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.network.NetworkHooks;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.function.Consumer;

public class TinkerTableItem extends BlockItem {
    public TinkerTableItem(Block blockIn) {
        super(blockIn, new Item.Properties()
                .stacksTo(1)
                .defaultDurability(-1)
                .setNoRepair());
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player playerIn, InteractionHand hand) {
        if (!level.isClientSide() && playerIn instanceof ServerPlayer serverPlayer) {
            openGui(serverPlayer);
        }
        return InteractionResultHolder.sidedSuccess(playerIn.getItemInHand(hand), level.isClientSide());
    }

    public static void openGui(ServerPlayer serverPlayer) {
        SimpleMenuProvider container = new SimpleMenuProvider(
                (id, inventory, player) -> new InstallSalvageMenu(id, inventory, EquipmentSlot.MAINHAND),
                Component.translatable(MPSConstants.GUI_INSTALL_SALVAGE)
        );
        NetworkHooks.openScreen(serverPlayer, container, buffer -> buffer.writeEnum(EquipmentSlot.MAINHAND));
    }

    @Nullable
    @Override
    public ICapabilityProvider initCapabilities(ItemStack stack, @Nullable CompoundTag nbt) {
        return new CapProvider(stack);
    }

    class CapProvider implements ICapabilityProvider {
        ItemStack module;
        IRightClickModule rightClick;

        public CapProvider(@Nonnull ItemStack module) {
            this.module = module;
            this.rightClick = new RightClickie(module);
        }

        @Nonnull
        @Override
        public <T> LazyOptional<T> getCapability(@Nonnull Capability<T> cap, @Nullable Direction side) {
            return NuminaCapabilities.Module.POWER_MODULE.orEmpty(cap, LazyOptional.of(() -> rightClick));
        }

        class RightClickie extends RightClickModule {
            public RightClickie(@Nonnull ItemStack module) {
                super(module, ModuleCategory.TOOL, ModuleTarget.TOOLONLY);
            }

            @Override
            public InteractionResultHolder<ItemStack> use(@Nonnull ItemStack itemStackIn, Level worldIn, Player playerIn, InteractionHand hand) {
                if (!worldIn.isClientSide() && playerIn instanceof ServerPlayer serverPlayer) {
                    openGui(serverPlayer);
                }
                return InteractionResultHolder.sidedSuccess(itemStackIn, worldIn.isClientSide());
            }

            @Override
            public boolean isModuleOnline() {
                return true;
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

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            private final BlockEntityWithoutLevelRenderer renderer = ModelBakeEventHandler.INSTANCE.MPSBERINSTANCE;

            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                return renderer;
            }
        });
    }
}
