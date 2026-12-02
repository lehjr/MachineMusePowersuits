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


import lehjr.numina.client.gui.NuminaIcons;
import lehjr.numina.client.model.helper.ModelLayerHelper;
import lehjr.numina.client.overlay.ModeChangingIconOverlay;
import lehjr.numina.client.render.entity.NuminaArmorStandRenderer;
import lehjr.numina.client.render.item.NuminaArmorLayer;
import lehjr.numina.client.render.item.NuminaArmorStandItemRenderer;
import lehjr.numina.client.screen.ArmorStandScreen;
import lehjr.numina.client.screen.ChargingBaseScreen;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.registration.NuminaEntities;
import lehjr.numina.common.registration.NuminaItems;
import lehjr.numina.common.registration.NuminaMenus;
import lehjr.numina.common.utils.IconUtils;
import net.forge.client.NuminaObjLoader;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.entity.ArmorStandRenderer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.resources.PlayerSkin;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.event.RegisterClientReloadListenersEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.common.NeoForge;

import java.util.Set;

@EventBusSubscriber(modid = NuminaConstants.MOD_ID, value = Dist.CLIENT)
public class NuminaClientEventBusSubscriber {
    @SubscribeEvent
    public static void onRegisterRenderers(final EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(NuminaEntities.ARMOR_STAND__ENTITY_TYPE.get(), NuminaArmorStandRenderer::new);
    }

    @SubscribeEvent
    public static void registerKeyBinding(RegisterKeyMappingsEvent event) {
        event.register(NuminaFOVUpdateEventHandler.fovToggleKey.get());
    }

    @SubscribeEvent
    public static void registerScreen(RegisterMenuScreensEvent event) {
        event.register(NuminaMenus.CHARGING_BASE_CONTAINER_TYPE.get(), ChargingBaseScreen::new);
        event.register(NuminaMenus.ARMOR_STAND_CONTAINER_TYPE.get(), ArmorStandScreen::new);
    }

    @SubscribeEvent
    public static void onRegisterReloadListenerEvent(RegisterClientReloadListenersEvent event) {
        NuminaIcons icon = IconUtils.getIcon();
        event.registerReloadListener(icon.getSpriteUploader());
    }

    @SubscribeEvent
    public static void modelRegistry(ModelEvent.RegisterGeometryLoaders event) {
        event.register(ResourceLocation.fromNamespaceAndPath(NuminaConstants.MOD_ID, "obj"), NuminaObjLoader.INSTANCE);
    }

    @SubscribeEvent
    public static void registerOverlay(RegisterGuiLayersEvent event) {
        event.registerAboveAll(NuminaConstants.MODE_CHANGING_ICON_RENDERER, ModeChangingIconOverlay.MODE_CHANGING_ICON_OVERLAY);
    }

    @SubscribeEvent
    public static void addLayers(EntityRenderersEvent.AddLayers event) {
        // 1. Get the ModelManager needed for the super constructor
        var modelManager = event.getContext().getModelManager();

        // 2. Fix for Armor Stands
        addLayerToArmorStandRenderer(event.getRenderer(EntityType.ARMOR_STAND), modelManager);
        addLayerToArmorStandRenderer(event.getRenderer(NuminaEntities.ARMOR_STAND__ENTITY_TYPE.get()), modelManager);

        //        NuminaLogger.logDebug("adding layers");

        // Add our own custom armor and elytra (TODO? jetpack maybe?) layer to the various player renderers
        for (PlayerSkin.Model skin : event.getSkins()) {
            //Note: We expect this to always be an instanceof PlayerRenderer, but we just bother checking if it is a LivingEntityRenderer
            // additional note: this should also apply to most humanoid mobs
            if (event.getSkin(skin) instanceof LivingEntityRenderer<?, ?> renderer) {
                Set<EntityType<?>> x = event.getEntityTypes();
//                for (EntityType<?> e : x) {
//                    ModelLayerHelper.addCustomLayers(e, renderer, event.getContext());
////                    NuminaLogger.logDebug("render layer for type: " + e);
//                }
                ModelLayerHelper.addCustomLayers(EntityType.PLAYER, renderer, event.getContext());
            }
        }
    }

    static void addLayerToArmorStandRenderer(ArmorStandRenderer armorStandRenderer, ModelManager modelManager) {
        if (armorStandRenderer != null) {
            // Find the vanilla armor layer to pass into your constructor
            HumanoidArmorLayer<?, ?, ?> vanillaArmorLayer = null;
            for (var layer : armorStandRenderer.layers) {
                if (layer instanceof HumanoidArmorLayer) {
                    vanillaArmorLayer = (HumanoidArmorLayer<?, ?, ?>) layer;
                    break;
                }
            }

            if (vanillaArmorLayer != null) {
                // Construct and add your custom layer to the armor stand renderer
                NuminaArmorLayer newLayer = new NuminaArmorLayer(
                    armorStandRenderer,
                    vanillaArmorLayer,
                    modelManager
                );

                // Add the layer so it executes during the render pass
                armorStandRenderer.addLayer(newLayer);
            }
        }
    }

    @SubscribeEvent
    public static void onAddAdditional(ModelEvent.RegisterAdditional e) {
        ModelBakeEventHandler.onAddAdditional(e);
    }

    @SubscribeEvent
    public static void doClientStuff(final FMLClientSetupEvent event) {
        NeoForge.EVENT_BUS.register(NuminaFOVUpdateEventHandler.class);
    }

    @SubscribeEvent
    public static void clientExtensionEvent(RegisterClientExtensionsEvent event) {
        event.registerItem(new IClientItemExtensions() {
                               private final BlockEntityWithoutLevelRenderer renderer = new NuminaArmorStandItemRenderer();
                               @Override
                               public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                   return renderer;
                               }
                           }, NuminaItems.ARMOR_STAND_ITEM.get()
        );
    }
}
