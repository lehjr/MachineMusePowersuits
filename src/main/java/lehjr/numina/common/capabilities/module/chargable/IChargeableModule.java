package lehjr.numina.common.capabilities.module.chargable;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public interface IChargeableModule {
    float getChargePercent(ItemStack host, LivingEntity user);
}
