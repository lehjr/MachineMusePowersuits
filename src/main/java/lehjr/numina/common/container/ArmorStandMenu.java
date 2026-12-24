package lehjr.numina.common.container;

import com.mojang.datafixers.util.Pair;
import lehjr.numina.common.constants.NuminaSlotBackgrounds;
import lehjr.numina.common.registration.NuminaMenus;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentEffectComponents;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

public class ArmorStandMenu extends AbstractContainerMenu {
    private final SimpleContainer armorStandInventory;
    private static final EquipmentSlot[] VALID_EQUIPMENT_SLOTS = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
    private final Player player;
    private final ArmorStand armorStandEntity;

    public ArmorStandMenu(int windowID, Inventory playerInventory, final ArmorStand armorStand) {
        super(NuminaMenus.ARMOR_STAND_CONTAINER_TYPE.get(), windowID);
        this.player = playerInventory.player;
        this.armorStandEntity = armorStand;

        armorStandInventory = new SimpleContainer(
            armorStand.getItemBySlot(EquipmentSlot.MAINHAND), // 0
            armorStand.getItemBySlot(EquipmentSlot.OFFHAND),  // 1
            armorStand.getItemBySlot(EquipmentSlot.FEET),     // 2
            armorStand.getItemBySlot(EquipmentSlot.LEGS),     // 3
            armorStand.getItemBySlot(EquipmentSlot.CHEST),    // 4
            armorStand.getItemBySlot(EquipmentSlot.HEAD)      // 5
        );

        // ArmorStand Equipment (container slots 0-3)
        for (int k = 0; k < 4; ++k) {
            final EquipmentSlot equipmentSlot = VALID_EQUIPMENT_SLOTS[k];
            this.addSlot(new Slot(armorStandInventory, 5 - k, 152, 8 + k * 18) {
                @Override
                public int getMaxStackSize() {
                    return 1;
                }

                @Override
                public boolean mayPlace(ItemStack stack) {
                    return stack.canEquip(equipmentSlot, player);
                }

                @Override
                public boolean mayPickup(Player playerIn) {
                    ItemStack itemstack = this.getItem();
                    return (itemstack.isEmpty() || playerIn.isCreative() || !EnchantmentHelper.has(itemstack, EnchantmentEffectComponents.PREVENT_ARMOR_CHANGE)) && super.mayPickup(playerIn);
                }

                @Override
                public void set(ItemStack stack) {
                    armorStand.setItemSlot(equipmentSlot, stack.copy());
                    super.set(stack);
                }

                @OnlyIn(Dist.CLIENT)
                @Override
                public Pair<ResourceLocation, ResourceLocation> getNoItemIcon() {
                    return Pair.of(InventoryMenu.BLOCK_ATLAS, NuminaSlotBackgrounds.ARMOR_SLOT_TEXTURES.get(equipmentSlot));
                }
            });
        }

        // ArmorStand OffHand (container slot 4)
        this.addSlot(new Slot(armorStandInventory, 1, 83, 8) {
            @OnlyIn(Dist.CLIENT)
            @Override
            public Pair<ResourceLocation, ResourceLocation> getNoItemIcon() {
                return NuminaSlotBackgrounds.getSlotBackground(EquipmentSlot.OFFHAND);
            }

            @Override
            public void set(ItemStack stack) {
                armorStand.setItemSlot(EquipmentSlot.OFFHAND, stack.copy());
                super.set(stack);
            }
        });

        // ArmorStand MainHand (container slot 5)
        this.addSlot(new Slot(armorStandInventory, 0, 83, 26) {
            @OnlyIn(Dist.CLIENT)
            @Override
            public Pair<ResourceLocation, ResourceLocation> getNoItemIcon() {
                return NuminaSlotBackgrounds.getSlotBackground(EquipmentSlot.MAINHAND);
            }

            @Override
            public void set(ItemStack stack) {
                armorStand.setItemSlot(EquipmentSlot.MAINHAND, stack.copy());
                super.set(stack);
            }
        });

        // Player Equipment (container slots 6-9)
        for (int k = 0; k < 4; ++k) {
            final EquipmentSlot equipmentSlot = VALID_EQUIPMENT_SLOTS[k];
            this.addSlot(new Slot(playerInventory, 39 - k, 8, 8 + k * 18) {
                @Override
                public int getMaxStackSize() {
                    return 1;
                }

                @Override
                public boolean mayPlace(ItemStack stack) {
                    return stack.canEquip(equipmentSlot, player);
                }

                @Override
                public boolean mayPickup(Player playerIn) {
                    ItemStack itemstack = this.getItem();
                    return (itemstack.isEmpty() || playerIn.isCreative() || !EnchantmentHelper.has(itemstack, EnchantmentEffectComponents.PREVENT_ARMOR_CHANGE)) && super.mayPickup(playerIn);
                }

                @OnlyIn(Dist.CLIENT)
                @Override
                public Pair<ResourceLocation, ResourceLocation> getNoItemIcon() {
                    return Pair.of(InventoryMenu.BLOCK_ATLAS, NuminaSlotBackgrounds.ARMOR_SLOT_TEXTURES.get(equipmentSlot));
                }
            });
        }

        // Player Inventory (container slots 10-36)
        for (int l = 0; l < 3; ++l) {
            for (int j1 = 0; j1 < 9; ++j1) {
                this.addSlot(new Slot(playerInventory, j1 + (l + 1) * 9, 8 + j1 * 18, 84 + l * 18));
            }
        }

        // Hotbar (container slots 37-45)
        for (int i1 = 0; i1 < 9; ++i1) {
            this.addSlot(new Slot(playerInventory, i1, 8 + i1 * 18, 142));
        }

        // Player Shield / Offhand (container slot 45)
        this.addSlot(new Slot(playerInventory, 40, 77, 62) {
            @OnlyIn(Dist.CLIENT)
            @Override
            public Pair<ResourceLocation, ResourceLocation> getNoItemIcon() {
                return Pair.of(InventoryMenu.BLOCK_ATLAS, InventoryMenu.EMPTY_ARMOR_SLOT_SHIELD);
            }
        });
    }

    public ArmorStand getArmorStand() {
        return armorStandEntity;
    }

    @Override
    public boolean stillValid(Player playerIn) {
        return true;
    }

    @Override
    public ItemStack quickMoveStack(Player playerIn, int index) {
        ItemStack itemstack = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);

        if (slot.hasItem()) {
            ItemStack itemstack1 = slot.getItem();
            itemstack = itemstack1.copy();
            EquipmentSlot equipmentslottype = player.getEquipmentSlotForItem(itemstack);

            // from Armor Stand (0-5) to Player Inventory + Hotbar (10-44)
            if (index < 6) {
                if (!this.moveItemStackTo(itemstack1, 10, 45, true)) {
                    return ItemStack.EMPTY;
                }

                // from Player Armor Slots (6-9) to Player Inventory + Hotbar (10-44)
            } else if (index < 10) {
                if (!this.moveItemStackTo(itemstack1, 10, 45, false)) {
                    return ItemStack.EMPTY;
                }

                // to Armor Stand Armor (0-3) from Player Inventory
            } else if (equipmentslottype.getType() == EquipmentSlot.Type.HUMANOID_ARMOR && !this.slots.get(3 - equipmentslottype.getIndex()).hasItem()) {
                int i = 3 - equipmentslottype.getIndex();
                if (!this.moveItemStackTo(itemstack1, i, i + 1, false)) {
                    return ItemStack.EMPTY;
                }

                // to Player Armor (6-9) from Player Inventory
            } else if (equipmentslottype.getType() == EquipmentSlot.Type.HUMANOID_ARMOR && !this.slots.get(9 - equipmentslottype.getIndex()).hasItem()) {
                int i = 9 - equipmentslottype.getIndex();
                if (!this.moveItemStackTo(itemstack1, i, i + 1, false)) {
                    return ItemStack.EMPTY;
                }

                // to Armor Stand Offhand (4)
            } else if (equipmentslottype == EquipmentSlot.OFFHAND && !this.slots.get(4).hasItem()) {
                if (!this.moveItemStackTo(itemstack1, 4, 5, false)) {
                    return ItemStack.EMPTY;
                }

                // to Player Offhand (45)
            } else if (equipmentslottype == EquipmentSlot.OFFHAND && !this.slots.get(45).hasItem()) {
                if (!this.moveItemStackTo(itemstack1, 45, 46, false)) {
                    return ItemStack.EMPTY;
                }

                // Player Main Inventory (10-36) -> Hotbar (37-44)
            } else if (index < 37) {
                if (!this.moveItemStackTo(itemstack1, 37, 45, false)) {
                    return ItemStack.EMPTY;
                }

                // Player Hotbar (37-44) -> Main Inventory (10-36)
            } else if (index < 45) {
                if (!this.moveItemStackTo(itemstack1, 10, 37, false)) {
                    return ItemStack.EMPTY;
                }

                // Player Offhand (45) -> Main Inventory + Hotbar (10-44)
            } else if (!this.moveItemStackTo(itemstack1, 10, 45, false)) {
                return ItemStack.EMPTY;
            }

            if (itemstack1.isEmpty()) {
                slot.set(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }

            if (itemstack1.getCount() == itemstack.getCount()) {
                return ItemStack.EMPTY;
            }
        }
        return itemstack;
    }
    @Override
    public void removed(Player playerIn) {
        super.removed(playerIn);
        this.armorStandInventory.stopOpen(playerIn);
    }
}
