package lehjr.powersuits.common.network.packets.serverbound;

import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.ItemUtils;
import lehjr.powersuits.common.constants.MPSConstants;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.transaction.Transaction;

public record CreativeInstallPacketServerBound(EquipmentSlot slotType, Identifier regName) implements CustomPacketPayload {
    public static final Type<CreativeInstallPacketServerBound> ID = new Type<>(Identifier.fromNamespaceAndPath(MPSConstants.MOD_ID, "creative_install_to_server"));

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return ID;
    }

    public static final StreamCodec<RegistryFriendlyByteBuf, CreativeInstallPacketServerBound> STREAM_CODEC =
        StreamCodec.ofMember(CreativeInstallPacketServerBound::write, CreativeInstallPacketServerBound::new);

    public void write(RegistryFriendlyByteBuf packetBuffer) {
        packetBuffer.writeEnum(slotType);
        packetBuffer.writeIdentifier(regName);
    }

    public CreativeInstallPacketServerBound(RegistryFriendlyByteBuf packetBuffer) {
        this(packetBuffer.readEnum(EquipmentSlot.class), packetBuffer.readIdentifier());
    }

    public static void handle(CreativeInstallPacketServerBound data, IPayloadContext ctx) {
        ctx.enqueueWork(() -> {
            final Player player = ctx.player();
            if (!player.isCreative()) {
                return;
            }
            EquipmentSlot slotType = data.slotType;
            Identifier regName = data.regName;
            Item item = BuiltInRegistries.ITEM.getValue(regName);
            ItemStack module = new ItemStack(item, 1);

            EnergyHandler energyHandler = module.getCapability(Capabilities.Energy.ITEM, ItemAccess.forStack(module));
            if (energyHandler != null) {
                try (Transaction tx = Transaction.openRoot()) {
                    while (energyHandler.getAmountAsInt() < energyHandler.getCapacityAsInt()) {
                        int inserted = energyHandler.insert(energyHandler.getCapacityAsInt(), tx);
                        if (inserted <= 0) {
                            break;
                        }
                    }
                    tx.commit();
                }
            }

            ItemStack equippedStack = ItemUtils.getItemFromEntitySlot(player, slotType);
            IModularItem iModularItem = NuminaCapabilities.getModularItemOrModeChangingCapability(equippedStack);
            if (iModularItem != null) {
                int index = iModularItem.findInstalledModule(module);
                if (index < 0) {
                    for (index = 0; index < iModularItem.size(); index++) {
                        if (iModularItem.isModuleValidForPlacement(index, module)) {
                            try (Transaction tx = Transaction.openRoot()) {
                                if (iModularItem.insert(index, ItemResource.of(module), 1, tx) == 1) {
                                    tx.commit();
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    ItemStack existing = iModularItem.getStackInSlot(index);
                    try (Transaction tx = Transaction.openRoot()) {
                        int extracted = iModularItem.extract(index, ItemResource.of(existing), existing.getCount(), tx);
                        if (extracted > 0 && iModularItem.isModuleValidForPlacement(index, module)) {
                            if (iModularItem.insert(index, ItemResource.of(module), 1, tx) == 1) {
                                tx.commit();
                            }
                        }
                    }
                }
            }
        });
    }
}
