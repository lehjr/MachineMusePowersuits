package lehjr.powersuits.client.overlay;

import lehjr.numina.client.gui.meter.EnergyMeter;
import lehjr.numina.client.gui.meter.HeatMeter;
import lehjr.numina.client.gui.meter.PlasmaChargeMeter;
import lehjr.numina.client.gui.meter.WaterMeter;
import lehjr.numina.common.base.NuminaLogger;
import lehjr.numina.common.capabilities.inventory.modechanging.IModeChangingItem;
import lehjr.numina.common.capabilities.module.chargable.IChargeableModule;
import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.numina.common.utils.HeatUtils;
import lehjr.numina.common.utils.ItemUtils;
import lehjr.numina.common.utils.MathUtils;
import lehjr.numina.common.utils.StringUtils;
import lehjr.powersuits.client.config.MPSClientConfig;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.constants.MPSRegistryNames;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.fluid.FluidResource;

import java.util.Objects;

public class MPSMeterOverlay {
    private static HeatMeter heatMeter = null;
    private static HeatMeter energyMeter = null;
    private static WaterMeter waterMeter = null;
    private static PlasmaChargeMeter plasmaMeter = null;
    final static double meterTextOffsetY = 0;

    /**
     *
     * @param player
     * @param gfx
     * @param deltaTracker unused, left for potential future "features"
     * @param scaledWidth
     * @param scaledHeight
     */
    public static void render(Player player, GuiGraphicsExtractor gfx, DeltaTracker deltaTracker, float scaledWidth, float scaledHeight) {
        float top = scaledHeight / 2.0F - 16F;
        float left = scaledWidth - 36;
        double stringX = left - 2;

        // energy
        double maxEnergy = ElectricItemUtils.getMaxPlayerEnergy(player);
        double currEnergy = ElectricItemUtils.getPlayerEnergy(player);
        String currEnergyStr = StringUtils.formatNumberShort(currEnergy) + "FE";
        String maxEnergyStr = StringUtils.formatNumberShort(maxEnergy) + "FE";

        // heat
        HeatUtils.PlayerHeat playerHeat = HeatUtils.getPlayerHeat(player);
        float maxHeat = (float) playerHeat.maxHeat();
        float currHeat = (float) playerHeat.currentHeat();

        String currHeatStr = StringUtils.formatNumberShort(currHeat);
        String maxHeatStr = StringUtils.formatNumberShort(maxHeat);

        // Water
        float currWater = 0;
        float maxWater = 0;
        String currWaterStr = "";
        String maxWaterStr = "";

        ItemStack chestPlate = ItemUtils.getItemFromEntitySlot(player, EquipmentSlot.CHEST);
        ResourceHandler<FluidResource> fh = NuminaCapabilities.getItemCapability(chestPlate, Capabilities.Fluid.ITEM);
        if (fh != null) {
            FluidResource waterResource = FluidResource.of(Fluids.WATER);
            for (int i = 0; i < fh.size(); i++) {
                if (fh.isValid(i, waterResource)) {
                    int tankCap = fh.getCapacityAsInt(i, waterResource);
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

        // Plasma
        float currentPlasma = 0;
        float maxPlasma = 0;
        if (player.isUsingItem()) {
            ItemStack heldItem = player.getMainHandItem();
            IModeChangingItem modeChanging = NuminaCapabilities.getModeChangingModularItem(heldItem);
            if (modeChanging != null) {
                ItemStack module = modeChanging.getActiveModule();
                int maxDuration = modeChanging.getModularItemStack().getUseDuration(player);
                if (!module.isEmpty()) {
                    IPowerModule pm = NuminaCapabilities.getPowerModuleCapability(module);
                    if(pm instanceof IChargeableModule chargeableModule) {
                        currentPlasma = chargeableModule.getChargePercent(heldItem, player) * 100;
                        NuminaLogger.logDebug("currentPlasma: " + currentPlasma);
                        maxPlasma = 100;

                        // Ore Scanner or whatever
                    } else {
                        int actualCount = (maxDuration - player.getUseItemRemainingTicks());
                        currentPlasma = currentPlasma + (Math.min(actualCount, 40)) * 2.5F;
                        maxPlasma = maxPlasma + 100F;
                    }
                }
            }
        }

        float val = currentPlasma;
        String currPlasmaStr = StringUtils.formatNumberShort((int) val) + "%";
        String maxPlasmaStr = StringUtils.formatNumberShort(maxPlasma);

        if (MPSClientConfig.hud_use_graphical_meters) {
            int numMeters = 0;

            numMeters++;
            if (energyMeter == null) {
                energyMeter = new EnergyMeter(MPSClientConfig::getEnergyMeterConfig);
            }

            numMeters++;
            if (heatMeter == null) {
                heatMeter = new HeatMeter(MPSClientConfig::getHeatMeterConfig);
            }

            numMeters++;
            if (waterMeter == null) {
                waterMeter = new WaterMeter(MPSClientConfig::getWaterMeterConfig);
            }

            numMeters++;
            if (plasmaMeter == null) {
                plasmaMeter = new PlasmaChargeMeter(MPSClientConfig::getPlasmaMeterConfig);
            }

            final int totalMeters = numMeters;

            if (energyMeter != null) {
                energyMeter.draw(gfx, left, top + (totalMeters - numMeters) * 9, maxEnergy > 0 ? (float) (currEnergy / maxEnergy) : 0F);
                StringUtils.drawRightAlignedShadowedString(gfx, currEnergyStr, stringX, meterTextOffsetY + top);
                numMeters--;
            }

            if (heatMeter != null) {
                heatMeter.draw(gfx, left, top + (totalMeters - numMeters) * 9, maxHeat > 0 ? MathUtils.clampFloat(currHeat, 0, maxHeat) / maxHeat : 0F);
                StringUtils.drawRightAlignedShadowedString(gfx, currHeatStr, stringX, meterTextOffsetY + top + (totalMeters - numMeters) * 9);
                numMeters--;
            }

            if (waterMeter != null) {
                waterMeter.draw(gfx, left, top + (totalMeters - numMeters) * 9, maxWater > 0 ? MathUtils.clampFloat(currWater, 0, maxWater) / maxWater : 0F);
                StringUtils.drawRightAlignedShadowedString(gfx, currWaterStr, stringX, meterTextOffsetY + top + (totalMeters - numMeters) * 9);
                numMeters--;
            }

            if (plasmaMeter != null) {
                plasmaMeter.draw(gfx, left, top + (totalMeters - numMeters) * 9, maxPlasma > 0 ? currentPlasma / maxPlasma : 0F);
                StringUtils.drawRightAlignedShadowedString(gfx, currPlasmaStr, stringX, meterTextOffsetY + top + (totalMeters - numMeters) * 9);
            }

        } else {
            stringX = left + 30;

            int numReadouts = 0;
            if (maxEnergy > 0) {
                StringUtils.drawRightAlignedShadowedString(gfx, currEnergyStr + '/' + maxEnergyStr, stringX, top);
                numReadouts += 1;
            }

            StringUtils.drawRightAlignedShadowedString(gfx, currHeatStr + '/' + maxHeatStr + " C", stringX, top + (numReadouts * 9));
            numReadouts += 1;

            if (maxWater > 0) {
                StringUtils.drawRightAlignedShadowedString(gfx, currWaterStr + '/' + maxWaterStr + " buckets", stringX, top + (numReadouts * 9));
                numReadouts += 1;
            }

            if (maxPlasma > 0) {
                StringUtils.drawRightAlignedShadowedString(gfx, currPlasmaStr + '/' + maxPlasmaStr + "%", stringX, top + (numReadouts * 9));
            }
        }
    }
}
