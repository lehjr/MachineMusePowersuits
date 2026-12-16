package lehjr.powersuits.client.event;

import lehjr.numina.client.event.NuminaModelBakeEventHandler;
import lehjr.numina.client.sound.Musique;
import lehjr.numina.common.capabilities.inventory.modechanging.IModeChangingItem;
import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.numina.common.capabilities.module.blockbreaking.IBlockBreakingModule;
import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.capabilities.player.keystates.IPlayerKeyStates;
import lehjr.numina.common.capabilities.render.highlight.IHighlight;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.network.NuminaPackets;
import lehjr.numina.common.network.serverbound.PlayerUpdatePacketServerBound;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.numina.common.utils.ItemUtils;
import lehjr.powersuits.client.control.KeyMappingReaderWriter;
import lehjr.powersuits.client.control.KeymappingKeyHandler;
import lehjr.powersuits.client.gui.module.install_salvage.InstallSalvageGui;
import lehjr.powersuits.client.overlay.MPSOverlay;
import lehjr.powersuits.client.render.SonicBeamRenderer;
import lehjr.powersuits.client.render.block.LuxCapacitorBER;
import lehjr.powersuits.client.render.block.TinkerTableBER;
import lehjr.powersuits.client.render.entity.LuxCapacitorEntityRenderer;
import lehjr.powersuits.client.render.entity.PlasmaBoltEntityRenderer;
import lehjr.powersuits.client.render.entity.SpinningBladeEntityRenderer;
import lehjr.powersuits.client.render.item.LuxCapacitorSpecialRenderer;
import lehjr.powersuits.client.render.item.PowerFistSpecialRenderer;
import lehjr.powersuits.client.render.item.TinkerTableSpecialRenderer;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.constants.MPSRegistryNames;
import lehjr.powersuits.common.registration.MPSBlockEntities;
import lehjr.powersuits.common.registration.MPSEntities;
import lehjr.powersuits.common.registration.MPSMenuTypes;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.ComputeFovModifierEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.ExtractBlockOutlineRenderStateEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.event.RegisterSpecialModelRendererEvent;
import net.neoforged.neoforge.client.event.ScreenEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

import java.util.Arrays;
import java.util.Map;

@EventBusSubscriber(modid = MPSConstants.MOD_ID, value = Dist.CLIENT)
public class ClientEventBusSubscriber {
    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        NeoForge.EVENT_BUS.addListener(ClientEventBusSubscriber::onFOVUpdate);
        NeoForge.EVENT_BUS.addListener(ClientEventBusSubscriber::renderBlockHighlight);
        NeoForge.EVENT_BUS.register(new KeymappingKeyHandler());
        event.enqueueWork(() -> KeyMappingReaderWriter.INSTANCE.readInKeybinds());
        NeoForge.EVENT_BUS.addListener(SonicBeamRenderer::onSubmitCustomGeometry);
        NuminaModelBakeEventHandler.registerLocationProvider(() ->
            NuminaModelBakeEventHandler.addLocation(LuxCapacitorSpecialRenderer.MODEL_ID)
        );
    }

    @SubscribeEvent
    public static void registerKeyBinding(RegisterKeyMappingsEvent event) {
        event.registerCategory(KeymappingKeyHandler.MPS_CATEGORY);
        Arrays.stream(KeymappingKeyHandler.keybindArray).forEach(event::register);

        KeymappingKeyHandler.checkCapabilitiesForMoreModules();
        KeyMappingReaderWriter.INSTANCE.readInKeybinds();

        KeymappingKeyHandler.keyMappings.values().forEach(event::register);
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();

        // Check if the player is in-game but a screen is open OR window is unfocused
        if (mc.player != null && (mc.gui.screen() != null || !mc.isWindowActive())) {
            IPlayerKeyStates keyStates = mc.player.getCapability(NuminaCapabilities.PLAYER_KEYSTATES);

            // If your local cache thinks keys are pressed, force a release
            if (keyStates != null && keyStates.getStates() > 0) {
                keyStates.setStates((byte) 0);

                // Pack your cleared byte (0) and send to server
                byte clearedByte = 0;
                NuminaPackets.sendToServer(new PlayerUpdatePacketServerBound(clearedByte));
            }
        }
    }


    @SubscribeEvent
    public static void onRegisterRenderers(final EntityRenderersEvent.RegisterRenderers event) {
        //        event.registerEntityRenderer(MPSEntities.RAILGUN_BOLT_ENTITY_TYPE.get(), RailGunBoltRenderer::new);
        event.registerEntityRenderer(MPSEntities.LUX_CAPACITOR_ENTITY_TYPE.get(), LuxCapacitorEntityRenderer::new);
        event.registerEntityRenderer(MPSEntities.PLASMA_BALL_ENTITY_TYPE.get(), PlasmaBoltEntityRenderer::new);
        //        event.registerEntityRenderer(MPSEntities.PLASMA_BALL_ENTITY_TYPE.get(), PlasmaBallEntityRenderer2::new);
        event.registerEntityRenderer(MPSEntities.SPINNING_BLADE_ENTITY_TYPE.get(), SpinningBladeEntityRenderer::new);
        event.registerBlockEntityRenderer(MPSBlockEntities.TINKER_TABLE_BLOCKENTITY_TYPE.get(), TinkerTableBER::new);
        event.registerBlockEntityRenderer(MPSBlockEntities.LUX_CAP_BLOCK_ENTITY_TYPE.get(), LuxCapacitorBER::new);
    }

    @SubscribeEvent
    public static void registerScreen(RegisterMenuScreensEvent event) {
        event.register(MPSMenuTypes.INSTALL_SALVAGE_MENU_TYPE.get(), InstallSalvageGui::new);
    }


    @SubscribeEvent
    public static void registerOverlay(RegisterGuiLayersEvent event) {
        event.registerAboveAll(Identifier.fromNamespaceAndPath(MPSConstants.MOD_ID, "keybinds"), MPSOverlay.MPS_KEYBIND_OVERLAY);
        //        event.registerAboveAll("mps_hud", MPSOverlay.MPS_HUD);
    }

    //    @SubscribeEvent
    public static void onFOVUpdate(ComputeFovModifierEvent e) {
        ItemStack helmet = ItemUtils.getItemFromEntitySlot(e.getPlayer(), EquipmentSlot.HEAD);
        IModularItem cap = NuminaCapabilities.getModularItem(helmet);
        if(cap != null) {
            ItemStack binoculars = cap.getOnlineModuleOrEmpty(MPSRegistryNames.BINOCULARS_MODULE);
            if (!binoculars.isEmpty()) {
                IPowerModule pm = cap.getModuleCapability(binoculars);
                if (pm != null) {
                    e.setNewFovModifier((float) (e.getFovModifier() / pm.applyPropertyModifiers(ModuleProperties.FOV)));
                }
            }
        }
    }

    /**
     * Just for a couple modules that can break multiple blocks at once
     * @param event
     */
    @SubscribeEvent
    public static void renderBlockHighlight(ExtractBlockOutlineRenderStateEvent event) {
        Level level = event.getLevel();
        if (!(event.getCamera().entity() instanceof Player player) || level == null) {
            return;
        }

        BlockHitResult result = event.getHitResult();
        if (result.getType() != HitResult.Type.BLOCK) {
            return;
        }

        double playerEnergy = ElectricItemUtils.getPlayerEnergy(player);
        ItemStack heldItem = player.getMainHandItem();
        IModeChangingItem mci = NuminaCapabilities.getModeChangingModularItem(heldItem);
        if (mci == null) {
            return;
        }

        ItemStack module = mci.getActiveModule();
        IPowerModule pm = mci.getModuleCapability(module);
        if (!(pm instanceof IHighlight highlight) || !pm.isModuleOnline()) {
            return;
        }

        playerEnergy = playerEnergy - pm.getEnergyUsage();
        NonNullList<IBlockBreakingModule> modules = NonNullList.create();
        for (int i = 0; i < mci.size(); i++) {
            IPowerModule pm1 = mci.getModuleCapability(mci.getStackInSlot(i));
            if (pm1 instanceof IBlockBreakingModule bbm && pm1 != pm) {
                modules.add(bbm);
            }
        }

        Map<IHighlight.BlockPostionData, Integer> blockPositions = Map.copyOf(
            highlight.getBlockPositions(heldItem, result, player, level, modules, playerEnergy)
        );
        if (blockPositions.isEmpty()) {
            return;
        }

        BlockPos targetPos = result.getBlockPos();

        event.addCustomRenderer((renderState, submitNodeCollector, poseStack, levelRenderState) -> {
            Vec3 cameraPos = levelRenderState.cameraRenderState.pos;
            double camX = cameraPos.x();
            double camY = cameraPos.y();
            double camZ = cameraPos.z();

            blockPositions.forEach((blockPostionData, miningLevel) -> {
                BlockPos blockPos = blockPostionData.pos();

                float r = 0.0F;
                float g = 0.0F;
                float b = 0.0F;
                float a = 0.2F;

                if (blockPos.equals(targetPos)) {
                    a = 1.0F;
                }

                if (blockPostionData.canHarvest()) {
                    g = (miningLevel == 1) ? 0.8F : 1.0F;
                } else {
                    r = 1.0F;
                }

                int color = net.minecraft.util.ARGB.colorFromFloat(a, r, g, b);

                poseStack.pushPose();
                poseStack.translate(blockPos.getX() - camX, blockPos.getY() - camY, blockPos.getZ() - camZ);
                submitNodeCollector.submitShapeOutline(
                    poseStack,
                    net.minecraft.world.phys.shapes.Shapes.block(),
                    net.minecraft.client.renderer.rendertype.RenderTypes.lines(),
                    color,
                    2.0F,
                    false
                );
                poseStack.popPose();
            });

            return true;
        });
    }

    @SubscribeEvent
    public static void onPlayerLogout(PlayerEvent.PlayerLoggedOutEvent event) {
        Musique.stopAllPlayerSounds();
    }

    @SubscribeEvent
    public static void onScreenInitPost(ScreenEvent.Init.Post event) {
        if(event.getScreen() instanceof InstallSalvageGui) {
            ((InstallSalvageGui) event.getScreen()).restoreMouse();
        }
    }

    @SubscribeEvent
    public static void onRegisterSpecialModelRenderers(RegisterSpecialModelRendererEvent event) {
        event.register(
            Identifier.fromNamespaceAndPath(MPSConstants.MOD_ID, "power_fist"),
            PowerFistSpecialRenderer.Unbaked.MAP_CODEC
        );
        event.register(
            Identifier.fromNamespaceAndPath(MPSConstants.MOD_ID, "tinker_table"),
            TinkerTableSpecialRenderer.Unbaked.MAP_CODEC
        );
        event.register(
            Identifier.fromNamespaceAndPath(MPSConstants.MOD_ID, "lux_capacitor"),
            LuxCapacitorSpecialRenderer.Unbaked.MAP_CODEC
        );
    }
}
