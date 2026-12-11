package lehjr.numina.client.event;

import lehjr.numina.client.model.helper.ModelLayerHelper;
import lehjr.numina.client.overlay.ModeChangingIconOverlay;
import lehjr.numina.client.render.entity.NuminaArmorStandRenderer;
import lehjr.numina.client.render.item.NuminaArmorLayer;
import lehjr.numina.client.render.item.NuminaArmorStandItemRenderer;
import lehjr.numina.client.screen.ArmorStandScreen;
import lehjr.numina.client.screen.ChargingBaseScreen;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.constants.NuminaRegistryNames;
import lehjr.numina.common.registration.NuminaEntities;
import lehjr.numina.common.registration.NuminaMenus;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.ArmorStandRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.player.PlayerModelType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.event.RegisterSpecialModelRendererEvent;
import net.neoforged.neoforge.common.NeoForge;

@EventBusSubscriber(modid = NuminaConstants.MOD_ID, value = Dist.CLIENT)
public class NuminaClientEventBusSubscriber {
    @SubscribeEvent
    public static void onRegisterRenderers(final EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(NuminaEntities.ARMOR_STAND__ENTITY_TYPE.get(), NuminaArmorStandRenderer::new);
    }

    @SubscribeEvent
    public static void registerKeyBinding(RegisterKeyMappingsEvent event) {
        event.registerCategory(NuminaFOVUpdateEventHandler.NUMINA_CATEGORY);
        event.register(NuminaFOVUpdateEventHandler.fovToggleKey.get());
    }

    @SubscribeEvent
    public static void registerScreen(RegisterMenuScreensEvent event) {
        event.register(NuminaMenus.CHARGING_BASE_CONTAINER_TYPE.get(), ChargingBaseScreen::new);
        event.register(NuminaMenus.ARMOR_STAND_CONTAINER_TYPE.get(), ArmorStandScreen::new);
    }

    @SubscribeEvent
    public static void registerOverlay(RegisterGuiLayersEvent event) {
        event.registerAboveAll(NuminaRegistryNames.MODE_CHANGING_ICON_RENDERER, ModeChangingIconOverlay.MODE_CHANGING_ICON_OVERLAY);
    }

    @SubscribeEvent
    public static void addLayers(EntityRenderersEvent.AddLayers event) {
        // 1. Armor Stands
        addLayerToArmorStandRenderer(event.getRenderer(EntityTypes.ARMOR_STAND), event.getContext());
        addLayerToArmorStandRenderer(event.getRenderer(NuminaEntities.ARMOR_STAND__ENTITY_TYPE.get()), event.getContext());

        // 2. Player skins (WIDE / SLIM)
        for (PlayerModelType skin : event.getSkins()) {
            AvatarRenderer<AbstractClientPlayer> playerRenderer = event.getPlayerRenderer(skin);
            if (playerRenderer != null) {
                ModelLayerHelper.addCustomLayers(EntityTypes.PLAYER, playerRenderer, event.getContext());
            }
        }
    }

    static void addLayerToArmorStandRenderer(ArmorStandRenderer armorStandRenderer, EntityRendererProvider.Context context) {
        if (armorStandRenderer != null) {
            armorStandRenderer.addLayer(new NuminaArmorLayer<>(armorStandRenderer, context.getModelSet()));
        }
    }

    @SubscribeEvent
    public static void doClientStuff(final FMLClientSetupEvent event) {
        NeoForge.EVENT_BUS.register(NuminaFOVUpdateEventHandler.class);
    }

    @SubscribeEvent
    public static void registerSpecialModelEvent(RegisterSpecialModelRendererEvent event) {
        event.register(
            Identifier.fromNamespaceAndPath(NuminaConstants.MOD_ID, "armor_stand"),
            NuminaArmorStandItemRenderer.Unbaked.CODEC
        );
    }
}
