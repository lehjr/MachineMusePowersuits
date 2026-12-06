package lehjr.numina.common.capabilities.module.externalitems;

import lehjr.numina.common.capabilities.inventory.modechanging.IModeChangingItem;
import lehjr.numina.common.capabilities.module.rightclick.IRightClickModule;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.TagUtils;
import lehjr.numina.imixin.common.item.IUseOnContextMixn;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

public interface IOtherModItemsAsModules extends IRightClickModule {
    String MODE_CHANGING_MODULAR_ITEM = "modeChangingModularItem";

    @Override
    default InteractionResult use(@NonNull ItemStack itemStackIn, Level level, Player playerIn, InteractionHand hand) {
        InteractionResult result = getModule().use(level, playerIn, hand);
        return result.consumesAction() ? InteractionResult.SUCCESS : result;
    }

    @Override
    default InteractionResult interactLivingEntity(ItemStack itemStackIn, Player playerIn, LivingEntity entity, InteractionHand hand) {
        return getModule().interactLivingEntity(playerIn, entity, hand);
    }

    default boolean onUseTick(Level level, LivingEntity entity, int ticksRemaining) {
        getModule().onUseTick(level, entity, ticksRemaining);
        return false;
    }

    @Override
    default InteractionResult useOn(UseOnContext context) {
        return getModule().useOn(new UseOnContext(context.getLevel(), context.getPlayer(), context.getHand(), getModule(), ((IUseOnContextMixn) context).machineMusePowersuits$getBlockHitResult()));
    }

    @Override
    default InteractionResult onItemUseFirst(ItemStack stack, UseOnContext context) {
        return getModule().onItemUseFirst(new UseOnContext(context.getLevel(), context.getPlayer(), context.getHand(), getModule(), ((IUseOnContextMixn) context).machineMusePowersuits$getBlockHitResult()));
    }

    @Override
    default void releaseUsing(@NonNull ItemStack stack, Level levelIn, LivingEntity entityLiving, int timeLeft) {
        getModule().releaseUsing(levelIn, entityLiving, timeLeft);
    }

    @Override
    default ItemStack finishUsingItem(ItemStack itemStack, Level level, LivingEntity entity) {
        getModule().finishUsingItem(level, entity);
        return itemStack;
    }

    default boolean hasHostStack(ItemStack stack) {
        CompoundTag tag = TagUtils.getModuleTag(stack);
        return tag.contains(MODE_CHANGING_MODULAR_ITEM);
    }

    default void storeHostStack(HolderLookup.Provider provider, @NonNull ItemStack hostStack) {
        ItemStack module = getModule();
        CompoundTag tag = TagUtils.getModuleTag(module);
        Tag encoded = ItemStack.CODEC.encodeStart(provider.createSerializationContext(NbtOps.INSTANCE), hostStack)
            .getOrThrow();
        tag.put(MODE_CHANGING_MODULAR_ITEM, encoded);

        TagUtils.setModuleTag(module, tag);
        setModuleStack(module);
    }

    @NonNull
    default ItemStack retrieveHostStack(HolderLookup.Provider provider) {
        ItemStack module = getModule();
        CompoundTag tag = TagUtils.getModuleTag(module);
        if (tag.contains(MODE_CHANGING_MODULAR_ITEM)) {
            CompoundTag stackTag = tag.getCompoundOrEmpty(MODE_CHANGING_MODULAR_ITEM);

            tag.remove(MODE_CHANGING_MODULAR_ITEM);
            TagUtils.setModuleTag(module, tag);
            return ItemStack.CODEC.parse(provider.createSerializationContext(NbtOps.INSTANCE), stackTag)
                .result()
                .orElse(ItemStack.EMPTY);
        }
        return ItemStack.EMPTY;
    }

    @Nullable
    default IModeChangingItem getStoredModeChangingModuleCapInStorage(HolderLookup.Provider provider) {
        ItemStack module = getModule();
        CompoundTag tag = TagUtils.getModuleTag(module);
        if (tag.contains(MODE_CHANGING_MODULAR_ITEM)) {
            CompoundTag stackTag = tag.getCompoundOrEmpty(MODE_CHANGING_MODULAR_ITEM);
            Optional<ItemStack> optionalStack = ItemStack.CODEC.parse(provider.createSerializationContext(NbtOps.INSTANCE), stackTag)
                .result();
            if (optionalStack.isPresent()) {
                return NuminaCapabilities.getModeChangingModularItem(optionalStack.get());
            }
        }
        return null;
    }

    void setModuleStack(@NonNull ItemStack stack);
}
