package lehjr.powersuits.common.item.electric.armor;

import lehjr.powersuits.common.constants.MPSConstants;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Util;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;

import java.util.EnumMap;

public class MPSArmorMaterial {
    public static final ResourceKey<EquipmentAsset> NOTHING_ASSET = ResourceKey.create(
        EquipmentAssets.ROOT_ID,
        Identifier.fromNamespaceAndPath(MPSConstants.MOD_ID, "nothing")
    );

    public static final TagKey<Item> EMPTY_REPAIR = TagKey.create(
        Registries.ITEM,
        Identifier.fromNamespaceAndPath(MPSConstants.MOD_ID, "empty_repair")
    );

    public static final ArmorMaterial NOTHING = new ArmorMaterial(
        0,
        Util.make(new EnumMap<>(ArmorType.class), map -> {
            map.put(ArmorType.BOOTS, 0);
            map.put(ArmorType.LEGGINGS, 0);
            map.put(ArmorType.CHESTPLATE, 0);
            map.put(ArmorType.HELMET, 0);
            map.put(ArmorType.BODY, 0);
        }),
        15,
        SoundEvents.ARMOR_EQUIP_GENERIC,
        0.0F,
        0.0F,
        EMPTY_REPAIR,
        NOTHING_ASSET
    );
}
