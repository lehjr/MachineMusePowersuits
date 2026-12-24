package lehjr.powersuits.client.overlay;

import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.capabilities.render.hud.IHudModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.ItemUtils;
import lehjr.numina.common.utils.StringUtils;
import lehjr.powersuits.client.config.MPSClientConfig;
import lehjr.powersuits.common.constants.MPSRegistryNames;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

import java.util.Objects;
import java.util.stream.IntStream;

public class MPSHUD {
    static final ItemStack FOOD_ICON = new ItemStack(Items.COOKED_BEEF);

    public static void render(Player player, GuiGraphicsExtractor gfx, float top, float left) {
        ItemStack helmet = ItemUtils.getItemFromEntitySlot(player, EquipmentSlot.HEAD);
        IModularItem iModularItem = NuminaCapabilities.getModularItem(helmet);
        if (iModularItem == null) {
            return;
        }

        Level level = player.level();
        Font font = Minecraft.getInstance().font;
        int rowHeight = 16;
        int index = 0;

        for (int i : IntStream.range(0, iModularItem.size()).toArray()) {
            ItemStack module = iModularItem.getStackInSlot(i);
            IPowerModule pm = iModularItem.getModuleCapability(module);
            if (pm == null || !pm.isModuleOnline()) {
                continue;
            }

            int iconX = Math.round(left - 1.0F);
            int iconY = Math.round(top + (rowHeight * index));
            int textX = Math.round(left + 17.0F);
            int textY = iconY + 4;

            if (Objects.equals(ItemUtils.getRegistryName(module), MPSRegistryNames.AUTO_FEEDER_MODULE)) {
                int foodLevel = (int) iModularItem.getModuleFloat(i, ModuleProperties.TAG_FOOD);
                String num = StringUtils.formatNumberShort(foodLevel);
                gfx.text(font, num, textX, textY, 0xFFFFFFFF, true);
                gfx.item(FOOD_ICON, iconX, iconY);
                index++;
            } else if (Objects.equals(ItemUtils.getRegistryName(module), ItemUtils.getRegistryName(Items.CLOCK))) {
                String ampm;
                long time = level.dimensionType().defaultClock()
                    .map(clock -> level.clockManager().getInstance(clock).totalTicks())
                    .orElse(0L);
                long hour = (time % 24000) / 1000;
                if (MPSClientConfig.hud_use_24_hour_clock) {
                    hour = (hour < 19) ? hour + 6 : hour - 18;
                    ampm = ":00";
                } else {
                    if (hour < 6) {
                        hour += 6;
                        ampm = " AM";
                    } else if (hour == 6) {
                        hour = 12;
                        ampm = " PM";
                    } else if (hour < 18) {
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
                gfx.text(font, hour + ampm, textX, textY, 0xFFFFFFFF, true);
                gfx.item(module, iconX, iconY);
                index++;
            } else if (pm instanceof IHudModule) {
                gfx.item(module, iconX, iconY);
                index++;
            }
        }
    }
}
