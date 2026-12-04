/*
 * Copyright (c) 2021. MachineMuse, Lehjr
 *  All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *
 *      Redistributions of source code must retain the above copyright notice, this
 *      list of conditions and the following disclaimer.
 *
 *     Redistributions in binary form must reproduce the above copyright notice,
 *     this list of conditions and the following disclaimer in the documentation
 *     and/or other materials provided with the distribution.
 *
 *  THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS" AND
 *  ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED
 *  WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE
 *  DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR CONTRIBUTORS BE LIABLE FOR
 *  ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES
 *  (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES;
 *  LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND
 *  ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT
 *  (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF THIS
 *  SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */

package lehjr.numina.client.event;

import com.mojang.blaze3d.platform.InputConstants;
import lehjr.numina.client.config.NuminaClientConfig;
import lehjr.numina.common.constants.NuminaConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.ComputeFovModifierEvent;
import net.neoforged.neoforge.common.util.Lazy;

/**
 * Author: MachineMuse (Claire Semple)
 * Created: 10:07 PM, 10/17/13
 * <p>
 * Ported to Java by lehjr on 10/10/16.
 */

@OnlyIn(Dist.CLIENT)
public class NuminaFOVUpdateEventHandler {
    public static final KeyMapping.Category NUMINA_CATEGORY =
        new KeyMapping.Category(Identifier.fromNamespaceAndPath(NuminaConstants.MOD_ID, "main"));

    public static final Lazy<KeyMapping> fovToggleKey = Lazy.of(() ->
        new KeyMapping("key.numina.fovfixtoggle", InputConstants.UNKNOWN.getValue(), NUMINA_CATEGORY)
    );

    public static boolean fovIsActive = NuminaClientConfig.fovFixDefaultState;

    @SubscribeEvent
    public static void onFOVUpdate(ComputeFovModifierEvent e) {
        if (NuminaClientConfig.useFovFix) {
            Player player = e.getPlayer();
            if (fovToggleKey.get().consumeClick()) {
                fovIsActive = !fovIsActive;
                if (fovIsActive) {
                    player.sendSystemMessage(Component.translatable("message.numina.fovfixtoggle.disabled"));//, player.getUUID());
                } else {
                    player.sendSystemMessage(Component.translatable("message.numina.fovfixtoggle.disabled"));//, player.getUUID());
                }
            }

            if (fovIsActive) {
                AttributeInstance attributeinstance = player.getAttribute(Attributes.MOVEMENT_SPEED);
                assert attributeinstance != null;
                e.setNewFovModifier((float) (e.getNewFovModifier() / ((attributeinstance.getValue() / player.getAbilities().getWalkingSpeed() + 1.0) / 2.0)));if (NuminaClientConfig.useFovNormalize) {
                    if (player.isSprinting() && !player.isInWater()) {
                        e.setNewFovModifier(e.getNewFovModifier() + 0.15F);
                    }
                }
            }
        }
    }
}
