package lehjr.powersuits.client.overlay;

import lehjr.numina.client.gui.meter.EnergyMeter;
import lehjr.numina.client.gui.meter.HeatMeter;
import lehjr.numina.client.gui.meter.PlasmaChargeMeter;
import lehjr.numina.client.gui.meter.WaterMeter;
import lehjr.numina.common.capabilities.inventory.modechanging.IModeChangingItem;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.numina.common.utils.HeatUtils;
import lehjr.numina.common.utils.ItemUtils;
import lehjr.numina.common.utils.StringUtils;
import lehjr.powersuits.client.config.MPSClientConfig;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.constants.MPSRegistryNames;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.material.Fluids;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;

import java.util.Objects;

public class MPSMeterOverlay {
    private static final FluidStack WATER_TEST = new FluidStack(Fluids.WATER, 1000);
    private static HeatMeter heatMeter = null;
    private static EnergyMeter energyMeter = null;
    private static WaterMeter waterMeter = null;
    private static PlasmaChargeMeter plasmaMeter = null;

    private static void drawRightAligned(GuiGraphics gfx, Font font, String text, float rightX, float y) {
        gfx.drawString(font, text, Math.round(rightX - font.width(text)), Math.round(y), 0xFFFFFFFF, true);
    }

    public static void render(Player player, GuiGraphics gfx, float partialTick, float scaledWidth, float scaledHeight) {
        Font font = Minecraft.getInstance().font;
        float top = scaledHeight / 2.0F - 16.0F;
        float left = scaledWidth - 36.0F;
        float stringX = left - 2.0F;

        // Energy
        double maxEnergy = ElectricItemUtils.getMaxPlayerEnergy(player);
        double currEnergy = ElectricItemUtils.getPlayerEnergy(player);
        String currEnergyStr = StringUtils.formatNumberShort(currEnergy) + "FE";
        String maxEnergyStr = StringUtils.formatNumberShort(maxEnergy) + "FE";

        // Heat
        HeatUtils.PlayerHeat playerHeat = HeatUtils.getPlayerHeat(player);
        float maxHeat = (float) playerHeat.maxHeat();
        float currHeat = (float) playerHeat.currentHeat();
        String currHeatStr = StringUtils.formatNumberShort(currHeat);
        String maxHeatStr = StringUtils.formatNumberShort(maxHeat);

        // Water
        float currWater = 0.0F;
        float maxWater = 0.0F;
        String currWaterStr = "";
        String maxWaterStr = "";

        ItemStack chestPlate = ItemUtils.getItemFromEntitySlot(player, EquipmentSlot.CHEST);
        IFluidHandlerItem fh = chestPlate.getCapability(ForgeCapabilities.FLUID_HANDLER_ITEM).resolve().orElse(null);
        if (fh != null) {
            for (int i = 0; i < fh.getTanks(); i++) {
                if (fh.isFluidValid(i, WATER_TEST)) {
                    maxWater += fh.getTankCapacity(i);
                    FluidStack fluidStack = fh.getFluidInTank(i);
                    if (fluidStack.getFluid() == Fluids.WATER) {
                        currWater += fluidStack.getAmount();
                    }
                }
            }
            currWaterStr = StringUtils.formatNumberShort(currWater);
            maxWaterStr = StringUtils.formatNumberShort(maxWater);
        }

        // Plasma / Charge
        float currentPlasma = 0.0F;
        float maxPlasma = 0.0F;
        if (player.isUsingItem()) {
            IModeChangingItem modeChanging = NuminaCapabilities.getModeChangingModularItem(player.getItemInHand(player.getUsedItemHand()));
            if (modeChanging != null) {
                ItemStack module = modeChanging.getActiveModule();
                int maxDuration = modeChanging.getModularItemStack().getUseDuration();
                if (!module.isEmpty()) {
                    int actualCount = maxDuration - player.getUseItemRemainingTicks();
                    if (Objects.equals(ItemUtils.getRegistryName(module), MPSRegistryNames.PLASMA_CANNON_MODULE)) {
                        currentPlasma = Math.min(actualCount, 50) * 2.0F;
                        maxPlasma = 100.0F;
                    } else {
                        currentPlasma = Math.min(actualCount, 40) * 2.5F;
                        maxPlasma = 100.0F;
                    }
                }
            }
        }

        String currPlasmaStr = StringUtils.formatNumberShort((int) currentPlasma) + "%";
        String maxPlasmaStr = StringUtils.formatNumberShort(maxPlasma);

        if (MPSClientConfig.hud_use_graphical_meters) {
            int row = 0;

            if (maxEnergy > 0) {
                if (energyMeter == null) {
                    energyMeter = new EnergyMeter(MPSClientConfig::getEnergyMeterConfig);
                }
                float y = top + row * 9;
                energyMeter.draw(gfx, left, y, Mth.clamp((float) (currEnergy / maxEnergy), 0.0F, 1.0F));
                drawRightAligned(gfx, font, currEnergyStr, stringX, y);
                row++;
            }

            if (maxHeat > 0) {
                if (heatMeter == null) {
                    heatMeter = new HeatMeter(MPSClientConfig::getHeatMeterConfig);
                }
                float y = top + row * 9;
                heatMeter.draw(gfx, left, y, Mth.clamp(currHeat / maxHeat, 0.0F, 1.0F));
                drawRightAligned(gfx, font, currHeatStr, stringX, y);
                row++;
            }

            if (maxWater > 0) {
                if (waterMeter == null) {
                    waterMeter = new WaterMeter(MPSClientConfig::getWaterMeterConfig);
                }
                float y = top + row * 9;
                waterMeter.draw(gfx, left, y, Mth.clamp(currWater / maxWater, 0.0F, 1.0F));
                drawRightAligned(gfx, font, currWaterStr, stringX, y);
                row++;
            }

            if (maxPlasma > 0) {
                if (plasmaMeter == null) {
                    plasmaMeter = new PlasmaChargeMeter(MPSClientConfig::getPlasmaMeterConfig);
                }
                float y = top + row * 9;
                plasmaMeter.draw(gfx, left, y, Mth.clamp(currentPlasma / maxPlasma, 0.0F, 1.0F));
                drawRightAligned(gfx, font, currPlasmaStr, stringX, y);
            }
        } else {
            stringX = left + 30.0F;
            int row = 0;

            if (maxEnergy > 0) {
                drawRightAligned(gfx, font, currEnergyStr + "/" + maxEnergyStr, stringX, top + row * 9);
                row++;
            }

            if (maxHeat > 0) {
                drawRightAligned(gfx, font, currHeatStr + "/" + maxHeatStr + " C", stringX, top + row * 9);
                row++;
            }

            if (maxWater > 0) {
                drawRightAligned(gfx, font, currWaterStr + "/" + maxWaterStr + " mB", stringX, top + row * 9);
                row++;
            }

            if (maxPlasma > 0) {
                drawRightAligned(gfx, font, currPlasmaStr + "/" + maxPlasmaStr + "%", stringX, top + row * 9);
            }
        }
    }
}