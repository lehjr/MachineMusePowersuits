package lehjr.numina.mixin.common.recipe;

import lehjr.numina.common.recipe.SmithingUpgradeRecipe;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.ItemCombinerMenu;
import net.minecraft.world.inventory.ItemCombinerMenuSlotDefinition;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.SmithingMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SmithingMenu.class)
public abstract class SmithingMenuMixin extends ItemCombinerMenu {
    @Shadow @Final public static int ADDITIONAL_SLOT;

    public SmithingMenuMixin(@Nullable MenuType<?> type, int containerId, Inventory playerInventory, ContainerLevelAccess access) {
        super(type, containerId, playerInventory, access);
    }

    @Inject(method = "onTake", at = @At("HEAD"))
    private void numina$consumeExtraAdditionalItems(Player player, ItemStack stack, CallbackInfo ci) {
        if (!(player.level() instanceof ServerLevel serverLevel)) {
            return;
        }
        ItemStack addition = this.inputSlots.getItem(ADDITIONAL_SLOT);
        if (addition.isEmpty()) {
            return;
        }

        serverLevel.getRecipeManager()
                .getRecipeFor(RecipeType.SMITHING, this.inputSlots, serverLevel)
                .filter(SmithingUpgradeRecipe.class::isInstance)
                .map(SmithingUpgradeRecipe.class::cast)
                .ifPresent(recipe -> {
                    int extraCount = recipe.getAdditionCount() - 1;
                    if (extraCount > 0) {
                        addition.shrink(extraCount);
                        this.inputSlots.setItem(ADDITIONAL_SLOT, addition);
                    }
                });
    }
}
