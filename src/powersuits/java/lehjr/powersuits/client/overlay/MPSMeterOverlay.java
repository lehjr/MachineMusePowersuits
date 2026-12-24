package lehjr.powersuits.client.overlay;

import lehjr.numina.client.gui.meter.EnergyMeter;
import lehjr.numina.client.gui.meter.HeatMeter;
import lehjr.numina.client.gui.meter.PlasmaChargeMeter;
import lehjr.numina.client.gui.meter.WaterMeter;
import lehjr.numina.common.capabilities.inventory.modechanging.IModeChangingItem;
import lehjr.numina.common.capabilities.module.chargable.IChargeableModule;
import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.numina.common.utils.HeatUtils;
import lehjr.numina.common.utils.ItemUtils;
import lehjr.numina.common.utils.StringUtils;
import lehjr.powersuits.client.config.MPSClientConfig;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.fluid.FluidResource;

import java.util.stream.IntStream;

public class MPSMeterOverlay {
    private static final FluidResource WATER_TEST = FluidResource.of(Fluids.WATER);
    private static HeatMeter heatMeter = null;
    private static EnergyMeter energyMeter = null;
    private static WaterMeter waterMeter = null;
    private static PlasmaChargeMeter plasmaMeter = null;

    private static void drawRightAligned(GuiGraphicsExtractor gfx, Font font, String text, float rightX, float y) {
        gfx.text(font, text, Math.round(rightX - font.width(text)), Math.round(y), 0xFFFFFFFF, true);
    }

    public static void render(Player player, GuiGraphicsExtractor gfx, DeltaTracker deltaTracker, float scaledWidth, float scaledHeight) {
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
        ResourceHandler<FluidResource> fh = NuminaCapabilities.getItemCapability(chestPlate, Capabilities.Fluid.ITEM);
        if (fh != null) {
            for (int i : IntStream.range(0, fh.size()).toArray()) {
                if (fh.isValid(i, WATER_TEST)) {
                    int tankCap = fh.getCapacityAsInt(i, WATER_TEST);
                    maxWater += tankCap;
                    if (tankCap > 0) {
                        FluidResource stored = fh.getResource(i);
                        if (stored.is(Fluids.WATER)) {
                            currWater += fh.getAmountAsInt(i);
                        }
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
            ItemStack host = player.getItemInHand(player.getUsedItemHand());
            IModeChangingItem modeChanging = NuminaCapabilities.getModeChangingModularItem(host);
            if (modeChanging != null) {
                ItemStack module = modeChanging.getActiveModule();
                IPowerModule pm = modeChanging.getModuleCapability(module);
                if (pm instanceof IChargeableModule chargeable) {
                    currentPlasma = chargeable.getChargePercent(host, player) * 100.0F;
                    maxPlasma = 100.0F;
                } else if (!module.isEmpty()) {
                    int maxDuration = modeChanging.getModularItemStack().getUseDuration(player);
                    int actualCount = maxDuration - player.getUseItemRemainingTicks();
                    currentPlasma = Math.min(actualCount, 40) * 2.5F;
                    maxPlasma = 100.0F;
                }
            }
        }

        String currPlasmaStr = StringUtils.formatNumberShort((int) currentPlasma) + "%";
        String maxPlasmaStr = StringUtils.formatNumberShort(maxPlasma);

        if (MPSClientConfig.hud_use_graphical_meters) {
            int row = 0;

            if (Double.compare(maxEnergy, 0.0) == 1) {
                if (energyMeter == null) {
                    energyMeter = new EnergyMeter(MPSClientConfig::getEnergyMeterConfig);
                }
                float y = top + row * 9;
                energyMeter.draw(gfx, left, y, Mth.clamp((float) (currEnergy / maxEnergy), 0.0F, 1.0F));
                drawRightAligned(gfx, font, currEnergyStr, stringX, y);
                row++;
            }

            if (Float.compare(maxHeat, 0.0F) == 1) {
                if (heatMeter == null) {
                    heatMeter = new HeatMeter(MPSClientConfig::getHeatMeterConfig);
                }
                float y = top + row * 9;
                heatMeter.draw(gfx, left, y, Mth.clamp(currHeat / maxHeat, 0.0F, 1.0F));
                drawRightAligned(gfx, font, currHeatStr, stringX, y);
                row++;
            }

            if (Float.compare(maxWater, 0.0F) == 1) {
                if (waterMeter == null) {
                    waterMeter = new WaterMeter(MPSClientConfig::getWaterMeterConfig);
                }
                float y = top + row * 9;
                waterMeter.draw(gfx, left, y, Mth.clamp(currWater / maxWater, 0.0F, 1.0F));
                drawRightAligned(gfx, font, currWaterStr, stringX, y);
                row++;
            }

            if (Float.compare(maxPlasma, 0.0F) == 1) {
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

            if (Double.compare(maxEnergy, 0.0) == 1) {
                drawRightAligned(gfx, font, currEnergyStr + "/" + maxEnergyStr, stringX, top + row * 9);
                row++;
            }

            if (Float.compare(maxHeat, 0.0F) == 1) {
                drawRightAligned(gfx, font, currHeatStr + "/" + maxHeatStr + " C", stringX, top + row * 9);
                row++;
            }

            if (Float.compare(maxWater, 0.0F) == 1) {
                drawRightAligned(gfx, font, currWaterStr + "/" + maxWaterStr + " mB", stringX, top + row * 9);
                row++;
            }

            if (Float.compare(maxPlasma, 0.0F) == 1) {
                drawRightAligned(gfx, font, currPlasmaStr + "/" + maxPlasmaStr + "%", stringX, top + row * 9);
            }
        }
    }
}
