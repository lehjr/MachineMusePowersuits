package lehjr.powersuits.common.event;

import com.mojang.datafixers.util.Pair;
import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.powersuits.common.item.electric.armor.PowerArmorItem;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.living.ArmorHurtEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import java.util.stream.IntStream;

public class PlayerEventHandler {
    @SubscribeEvent(priority = EventPriority.NORMAL)
    public static void onPlayerUpdate(PlayerTickEvent.Post event) {
        MovementManager.playerMovementTick(event.getEntity(), event.getEntity().level());
    }

    @SubscribeEvent
    public static void onArmorHurt(ArmorHurtEvent event) {
        LivingEntity entity = event.getEntity();
        for (EquipmentSlot slot : event.getArmorMap().keySet()) {
            ItemStack stack = event.getArmorItemStack(slot);
            if (stack.getItem() instanceof PowerArmorItem) {
                int enerConsum = 0;
                IModularItem iModularItem = NuminaCapabilities.getModularItem(stack);
                if (iModularItem != null) {
                    Pair<Integer, Integer> range = iModularItem.getRangeForCategory(ModuleCategory.ARMOR);
                    if (range != null) {
                        for (int x : IntStream.rangeClosed(range.getFirst(), range.getSecond()).toArray()) {
                            ItemStack moduleStack = iModularItem.getResource(x).toStack(iModularItem.getAmountAsInt(x));
                            IPowerModule pm = iModularItem.getModuleCapability(moduleStack);
                            if (pm != null && pm.isModuleOnline()) {
                                enerConsum += (int) pm.applyPropertyModifiers(ModuleProperties.ARMOR_ENERGY_CONSUMPTION);
                            }
                        }
                    }
                    if (enerConsum > 0) {
                        ElectricItemUtils.drainPlayerEnergy(entity, enerConsum, false);
                    }
                }
            }
        }
    }
}
