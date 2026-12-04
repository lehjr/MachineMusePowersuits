package lehjr.numina.common.blockentity;

import lehjr.numina.common.capabilities.energy.BlockEnergyWrapper;
import lehjr.numina.common.config.NuminaCommonConfig;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.registration.NuminaBlockEntities;
import lehjr.numina.common.utils.ElectricItemUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import net.neoforged.neoforge.transfer.energy.SimpleEnergyHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.transaction.Transaction;

import java.util.List;

public class ChargingBaseBlockEntity extends BlockEntity {

    public static final String ITEMS_TAG = "Inventory";

    public static final int SLOT_COUNT = 1;
    public static final int SLOT = 0;

    private final ItemStacksResourceHandler itemHandler;
    private final SimpleEnergyHandler internalEnergyHandler;
    private final EnergyHandler energyHandler;

    public ChargingBaseBlockEntity(BlockPos pos, BlockState state) {
        super(NuminaBlockEntities.CHARGING_BASE_BLOCK_ENTITY.get(), pos, state);

        itemHandler = new ItemStacksResourceHandler(SLOT_COUNT) {
            @Override
            protected void onContentsChanged(int index, ItemStack previousContents) {
                setChanged();
            }

            @Override
            public boolean isValid(int index, ItemResource resource) {
                if (resource.isEmpty()) {
                    return true;
                }
                ItemStack stack = resource.toStack();
                return stack.getCapability(Capabilities.Energy.ITEM, ItemAccess.forStack(stack)) != null;
            }
        };

        internalEnergyHandler = new SimpleEnergyHandler(
            NuminaCommonConfig.chargingBaseMaxEnergy,
            NuminaCommonConfig.chargingBaseMaxTransfer,
            NuminaCommonConfig.chargingBaseMaxTransfer
        ) {
            @Override
            protected void onEnergyChanged(int previousAmount) {
                setChanged();
            }
        };

        energyHandler = new BlockEnergyWrapper(internalEnergyHandler, itemHandler);
    }

    /**
     * Fetch the entities within a given position
     */
    public List<LivingEntity> getEntities() {
        assert level != null;
        return level.getEntitiesOfClass(LivingEntity.class, new AABB(this.worldPosition));
    }

    public void tickServer() {
        for (LivingEntity entity : getEntities()) {
            distributeEnergy(entity);
        }
    }

    private void distributeEnergy(LivingEntity entity) {
        int energyStored = getStoredPower();
        if (energyStored == 0) {
            return;
        }

        int given = (int) ElectricItemUtils.givePlayerEnergy(entity, energyStored, false);
        if (given != 0) {
            try (Transaction tx = Transaction.openRoot()) {
                int extracted = energyHandler.extract(given, tx);
                if (extracted != 0) {
                    tx.commit();
                    setChanged();
                }
            }
        }
    }

    public ItemStacksResourceHandler getItems() {
        return itemHandler;
    }

    public int getStoredPower() {
        return energyHandler.getAmountAsInt();
    }

    public int getMaxPower() {
        return energyHandler.getCapacityAsInt();
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        itemHandler.serialize(output.child(ITEMS_TAG));
        internalEnergyHandler.serialize(output.child(NuminaConstants.ENERGY_TAG));
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        input.child(ITEMS_TAG).ifPresent(itemHandler::deserialize);
        input.child(NuminaConstants.ENERGY_TAG).ifPresent(internalEnergyHandler::deserialize);
    }

    public ResourceHandler<ItemResource> getItemHandler() {
        return itemHandler;
    }

    public EnergyHandler getEnergyHandler() {
        return energyHandler;
    }
}
