package lehjr.powersuits.common.event;

import com.mojang.datafixers.util.Pair;
import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.numina.common.utils.ItemUtils;
import lehjr.powersuits.common.item.electric.armor.PowerArmorItem;
import lehjr.powersuits.common.network.MPSPackets;
import lehjr.powersuits.common.network.packets.clientbound.ToggleableModuleListClientBound;
import lehjr.powersuits.common.registration.MPSCapabilities;
import net.minecraft.core.NonNullList;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.living.ArmorHurtEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

public class PlayerEventHandler {
    @SubscribeEvent(priority = EventPriority.NORMAL)
    public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        Player player = event.getEntity();
        NonNullList<Identifier> moduleNames = NonNullList.create();
//        for (Item item : BuiltInRegistries.ITEM.stream().toList()) {
//            ItemStack module = new ItemStack(item);
//            IPowerModule pm = module.getCapability(NuminaCapabilities.Module.POWER_MODULE);
//            if (pm != null && pm.isAllowed() && pm instanceof IToggleableModule) {
//                moduleNames.add(ItemUtils.getRegistryName(item));
//            }
//        }

        // Addons would need to register in the MPSCapabilities toggleableModules list
        for(ItemLike itemLike : MPSCapabilities.toggleableModules) {
            if(itemLike instanceof Item item && item != Items.AIR) {
                moduleNames.add(ItemUtils.getRegistryName(item));
            }
        }

        if(!moduleNames.isEmpty()) {
            MPSPackets.sendToPlayer(new ToggleableModuleListClientBound(moduleNames), (ServerPlayer) player);
        }
    }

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
                        for (int x = range.getFirst(); x < range.getSecond(); x++) {
                            ItemStack moduleStack = iModularItem.getResource(x).toStack(iModularItem.getAmountAsInt(x));
                            IPowerModule pm = iModularItem.getModuleCapability(moduleStack);
                            if (pm != null) {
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
