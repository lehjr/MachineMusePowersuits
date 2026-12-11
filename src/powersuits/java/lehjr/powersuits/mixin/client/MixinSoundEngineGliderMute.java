package lehjr.powersuits.mixin.client;

import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.constants.MPSRegistryNames;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.ElytraOnPlayerSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.SoundEngine;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Stops the elytra flight sound so we can launch our own
 */
@Mixin(SoundEngine.class)
public class MixinSoundEngineGliderMute {
    @Inject(method = "play", at = @At("HEAD"), cancellable = true)
    private void interceptAndMuteGlider(SoundInstance instance, CallbackInfoReturnable<SoundEngine.PlayResult> cir) {
        if (instance instanceof ElytraOnPlayerSoundInstance) {
            var player = Minecraft.getInstance().player;
            if (player != null) {
                ItemStack stack = player.getItemBySlot(EquipmentSlot.CHEST);
                IModularItem chestCap =  NuminaCapabilities.getModularItem(stack);;
                if (chestCap != null && chestCap.isModuleOnline(MPSRegistryNames.GLIDER_MODULE)) {
                    cir.setReturnValue(SoundEngine.PlayResult.NOT_STARTED);
                }
            }
        }
    }
}

