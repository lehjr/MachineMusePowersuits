package lehjr.powersuits.common.capabilities.armor;

import lehjr.numina.common.capabilities.heat.AbstractModularItemHeatWrapper;
import lehjr.numina.common.utils.ItemUtils;
import lehjr.powersuits.common.config.ArmorConfig;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.NonNull;

public class PowerArmorHeatWrapper extends AbstractModularItemHeatWrapper {
    public PowerArmorHeatWrapper(@NonNull ItemStack itemStack, int tier) {
        super(itemStack, tier);
    }

    @Override
    public double getBaseMaxHeat(ItemStack modularItem, int tier) {
        if (ArmorConfig.ARMOR_CONFIG_SPEC.isLoaded()) {
            EquipmentSlot slot = ItemUtils.getEquipmentSlotForItem(modularItem);
            switch (slot) {
            case HEAD -> {
                switch (tier) {
                case 1 -> {
                    return ArmorConfig.helmMaxHeat1;
                }
                case 2 -> {
                    return ArmorConfig.helmMaxHeat2;
                }
                case 3 -> {
                    return ArmorConfig.helmMaxHeat3;
                }
                case 4 -> {
                    return ArmorConfig.helmMaxHeat4;
                }
                }
            }
            case CHEST -> {
                switch (tier) {
                case 1 -> {
                    return ArmorConfig.chestPlateMaxHeat1;
                }
                case 2 -> {
                    return ArmorConfig.chestPlateMaxHeat2;
                }
                case 3 -> {
                    return ArmorConfig.chestPlateMaxHeat3;
                }
                case 4 -> {
                    return ArmorConfig.chestPlateMaxHeat4;
                }
                }
            }
            case LEGS -> {
                switch (tier) {
                case 1 -> {
                    return ArmorConfig.leggingsMaxHeat1;
                }
                case 2 -> {
                    return ArmorConfig.leggingsMaxHeat2;
                }
                case 3 -> {
                    return ArmorConfig.leggingsMaxHeat3;
                }
                case 4 -> {
                    return ArmorConfig.leggingsMaxHeat4;
                }
                }
            }
            case FEET -> {
                switch (tier) {
                case 1 -> {
                    return ArmorConfig.bootsMaxHeat1;
                }
                case 2 -> {
                    return ArmorConfig.bootsMaxHeat2;
                }
                case 3 -> {
                    return ArmorConfig.bootsMaxHeat3;
                }
                case 4 -> {
                    return ArmorConfig.bootsMaxHeat4;
                }
                }
            }
            default -> {
            }
            }
        }
        return 4;
    }
}
