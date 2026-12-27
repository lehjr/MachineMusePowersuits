package lehjr.powersuits.client.gui.module.install_salvage;

import com.mojang.blaze3d.platform.InputConstants;
import lehjr.numina.client.gui.ExtendedContainerScreen;
import lehjr.numina.client.gui.frame.ModularItemSelectionFrameContainered;
import lehjr.numina.client.gui.geometry.MusePoint2D;
import lehjr.numina.client.gui.geometry.Rect;
import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.utils.ItemUtils;
import lehjr.powersuits.client.gui.common.ScrollableInventoryFrame2;
import lehjr.powersuits.client.gui.common.TabSelectFrame;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.container.InstallSalvageMenu;
import lehjr.powersuits.common.network.MPSPackets;
import lehjr.powersuits.common.network.packets.serverbound.CreativeInstallPacketServerBound;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.NonNull;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

public class InstallSalvageGui extends ExtendedContainerScreen<InstallSalvageMenu> {
    Component modularItemInventoryLabel = Component.translatable("gui." + MPSConstants.MOD_ID + ".modularitem.inventory");
    Component moduleSelectionFrameLabel = Component.translatable(MPSConstants.GUI_COMPATIBLE_MODULES);
    public static final Identifier BACKGROUND = Identifier.fromNamespaceAndPath(MPSConstants.MOD_ID, "textures/gui/background/install_salvage.png");
    protected TabSelectFrame tabSelectFrame;
    ModularItemSelectionFrameContainered<InstallSalvageMenu> itemSelectFrame;

    ScrollableInventoryFrame2<InstallSalvageMenu> modularItemInventory;
    protected CompatibleModuleDisplayFrame moduleSelectFrame;

    Inventory playerInventory;

    public InstallSalvageGui(InstallSalvageMenu container, Inventory playerInventory, Component title) {
        super(container, playerInventory, title, 352, 217);
        this.playerInventory = playerInventory;
    }

    public void restoreMouse() {
        if (menu.preserveMouse()) {
            Minecraft mc = Minecraft.getInstance();
            InputConstants.releaseMouse(mc.getWindow(), menu.getMouseX(), menu.getMouseY());
        }
    }

    @Override
    public void init() {
        super.init();
        this.inventoryLabelX = this.imageWidth - 170;
        this.inventoryLabelY = this.imageHeight - 94;
        this.titleLabelX = 12;
        this.titleLabelY = 5;

        tabSelectFrame = new TabSelectFrame(this.leftPos, this.topPos, this.imageWidth, playerInventory.player, 0);
        tabSelectFrame.setPosition(center());
        tabSelectFrame.setBottom(topPos);
        addFrame(tabSelectFrame);

        itemSelectFrame = new ModularItemSelectionFrameContainered<>(menu, new MusePoint2D(leftPos - 30, topPos), menu.getEquipmentSlot());
        addFrame(itemSelectFrame);

        moduleSelectFrame = new CompatibleModuleDisplayFrame(itemSelectFrame, new Rect(leftPos + 8, topPos + 13, leftPos + 172, topPos + 208));
        itemSelectFrame.getCreativeInstallButton().setOnPressed(pressed -> {
            itemSelectFrame.getCreativeInstallButton().playDownSound(Minecraft.getInstance().getSoundManager());
            if (moduleSelectFrame.getSelectedModule() != null && itemSelectFrame.selectedType().isPresent()) {
                MPSPackets.sendToServer(new CreativeInstallPacketServerBound(itemSelectFrame.selectedType().get(), ItemUtils.getRegistryName(moduleSelectFrame.getSelectedModule().getModule())));
            }
        });

        itemSelectFrame.getCreativeInstallAllButton().setOnPressed(pressed -> {
            IModularItem modularItemCap = itemSelectFrame.getModularItemCapability();
            if (modularItemCap != null && itemSelectFrame.selectedType().isPresent()) {
                itemSelectFrame.getCreativeInstallAllButton().playDownSound(Minecraft.getInstance().getSoundManager());
                NonNullList<ItemStack> compatibleModules = getCompatibleModuleList();
                int modularItemTier = modularItemCap.getTier();

                Map<String, ItemStack> bestByGroup = new LinkedHashMap<>();
                for (ItemStack module : compatibleModules) {
                    IPowerModule powerModule = modularItemCap.getModuleCapability(module);
                    if (powerModule != null) {
                        int tier = powerModule.getTier();
                        if (tier <= modularItemTier) {
                            String group = powerModule.getModuleGroup();
                            String key = (group != null && !group.isEmpty())
                                ? group
                                : ItemUtils.getRegistryName(module).toString();
                            ItemStack existing = bestByGroup.get(key);
                            if (existing == null) {
                                bestByGroup.put(key, module);
                            } else {
                                IPowerModule existingPm = modularItemCap.getModuleCapability(existing);
                                if (existingPm == null || tier > existingPm.getTier()) {
                                    bestByGroup.put(key, module);
                                }
                            }
                        }
                    }
                }

                for (ItemStack module : bestByGroup.values()) {
                    MPSPackets.sendToServer(new CreativeInstallPacketServerBound(
                        itemSelectFrame.selectedType().get(),
                        ItemUtils.getRegistryName(module)
                    ));
                }
            }
        });

        addFrame(moduleSelectFrame);

        boolean keepOnReload = moduleSelectFrame != null;
        modularItemInventory = new ScrollableInventoryFrame2<>(menu, new Rect(178, 14, 353, 118), itemSelectFrame, this.ulGetter());
        moduleSelectFrame.loadModules(keepOnReload);
        addFrame(modularItemInventory);
    }

    @Override
    protected void containerTick() {
        super.containerTick();
        if (Objects.requireNonNull(getMinecraft().player).isCreative()) {
            itemSelectFrame.getCreativeInstallButton().enableAndShow();
            itemSelectFrame.getCreativeInstallAllButton().enableAndShow();
        } else {
            itemSelectFrame.getCreativeInstallButton().disableAndHide();
            itemSelectFrame.getCreativeInstallAllButton().disableAndHide();
        }
    }

    NonNullList<ItemStack> getCompatibleModuleList() {
        return moduleSelectFrame.getPossibleItems();
    }

    @Override
    public void extractRenderState(@NonNull GuiGraphicsExtractor gfx, int mouseX, int mouseY, float frameTime) {
        super.extractRenderState(gfx, mouseX, mouseY, frameTime);
        this.extractTooltip(gfx, mouseX, mouseY);
    }

    @Override
    protected void extractLabels(GuiGraphicsExtractor gfx, int mouseX, int mouseY) {
        gfx.text(this.font,
            this.moduleSelectionFrameLabel,
            this.titleLabelX,
            this.titleLabelY,
            0xFF404040, false);

        gfx.text(this.font,
            this.modularItemInventoryLabel,
            this.titleLabelX + 173,
            this.titleLabelY,
            0xFF404040, false);

        gfx.text(this.font,
            this.playerInventory.getDisplayName(),
            this.inventoryLabelX,
            inventoryLabelY,
            0xFF404040,
            false);
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float partialTick) {
        super.extractBackground(gfx, mouseX, mouseY, partialTick);
        int i = this.leftPos;
        int j = this.topPos;
        gfx.blit(RenderPipelines.GUI_TEXTURED, BACKGROUND, i, j, 0.0F, 0.0F, imageWidth, imageHeight, 512, 512);
    }
}
