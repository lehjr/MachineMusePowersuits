package lehjr.powersuits.client.overlay;

import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.capabilities.render.hud.IHudModule;
import lehjr.numina.common.math.Color;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.IconUtils;
import lehjr.numina.common.utils.ItemUtils;
import lehjr.numina.common.utils.StringUtils;
import lehjr.powersuits.client.config.MPSClientConfig;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.item.module.environmental.AutoFeederModule;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.transfer.access.ItemAccess;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

public class MPSHUD {
    static final ItemStack food = new ItemStack(Items.COOKED_BEEF);

    public static void render(Player player, GuiGraphicsExtractor gfx, float top , float left) {
        Level level = player.level();
        int yOffsetString = 18;
        float yOffsetIcon = 16.0F;
        // Misc Overlay Items ---------------------------------------------------------------------------------
        int index = 0;
        // Helmet modules with overlay
        ItemStack helmet = ItemUtils.getItemFromEntitySlot(player, EquipmentSlot.HEAD);
        IModularItem iModularItem = helmet.getCapability(NuminaCapabilities.Inventory.MODULAR_ITEM, ItemAccess.forStack(helmet));
        if(iModularItem != null) {
            for (int i = 0; i < iModularItem.size(); i++) {
                ItemStack module = iModularItem.getStackInSlot(i);
                IPowerModule pm = iModularItem.getModuleCapability(module);
                if (pm != null) {
                    if (pm.isModuleOnline()) {
                        // AutoFeeder
                        if (ItemUtils.getRegistryName(module).equals(MPSConstants.AUTO_FEEDER_MODULE)) {
                            // FIXME!!!
                            int foodLevel =  (int) AutoFeederModule.getFoodLevel(module);

                            String num = StringUtils.formatNumberShort(foodLevel);
                            StringUtils.drawShadowedString(gfx, num, 17, 4 + top + (yOffsetString * index));
                            // FIXME
                            IconUtils.drawItemAt(gfx, -1.0, top + (yOffsetIcon * index), food, Color.WHITE);
                            index += 1;

                            // Clock
                        } else if (Objects.equals(ItemUtils.getRegistryName(module), ItemUtils.getRegistryName(Items.CLOCK))) {
                            if (pm.isModuleOnline()) {
                                String ampm;
                                long time = level.dimensionType().defaultClock()
                                    .map(clock -> level.clockManager().getInstance(clock).totalTicks())
                                    .orElse(0L);
                                long hour = ((time % 24000) / 1000);
                                if (MPSClientConfig.hud_use_24_hour_clock) {
                                    if (hour < 19) {
                                        hour += 6;
                                    } else {
                                        hour -= 18;
                                    }
                                    ampm = "iModularItem1";
                                } else {
                                    if (hour < 6) {
                                        hour += 6;
                                        ampm = " AM";
                                    } else if (hour == 6) {
                                        hour = 12;
                                        ampm = " PM";
                                    } else if (hour > 6 && hour < 18) {
                                        hour -= 6;
                                        ampm = " PM";
                                    } else if (hour == 18) {
                                        hour = 12;
                                        ampm = " AM";
                                    } else {
                                        hour -= 18;
                                        ampm = " AM";
                                    }
                                }
                                StringUtils.drawShadowedString(gfx, hour + ampm, left + 17, 4 + top + (yOffsetString * index));
                                IconUtils.drawItemAt(gfx, left - 1.0, top + (yOffsetIcon * index), module, Color.WHITE);
                                index += 1;
                            }
                            // Generic modules
                        } else if (pm instanceof IHudModule) {
                            IconUtils.drawItemAt(gfx, left - 1.0, top + (yOffsetIcon * index), module, Color.WHITE);
                            index +=1;
                        }
                    }
                }
            }
        }
    }
}
