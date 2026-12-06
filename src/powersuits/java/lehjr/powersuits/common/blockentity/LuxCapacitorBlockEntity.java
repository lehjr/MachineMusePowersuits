package lehjr.powersuits.common.blockentity;

import lehjr.numina.common.capabilities.render.color.ColorAttachmentStorage;
import lehjr.numina.common.capabilities.render.color.IColorTag;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.math.Color;
import lehjr.powersuits.common.registration.MPSBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.common.util.Lazy;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public class LuxCapacitorBlockEntity extends BlockEntity {
    private final ColorAttachmentStorage colorStorage = createColorStorage();

    public LuxCapacitorBlockEntity(BlockPos blockPos, BlockState state) {
        super(MPSBlockEntities.LUX_CAP_BLOCK_ENTITY_TYPE.get(), blockPos, state);
    }

    private final Lazy<IColorTag> colorHandler = Lazy.of(() -> colorStorage);

    public Color getStoredColor() {
        return getColorHandler().getColor();
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        colorStorage.serialize(output.child(NuminaConstants.COLOR));
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        input.child(NuminaConstants.COLOR).ifPresent(colorStorage::deserialize);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return this.saveWithoutMetadata(registries);
    }

    @Nullable
    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @NonNull
    private ColorAttachmentStorage createColorStorage() {
        return new ColorAttachmentStorage(this) {
            @Override
            public void setColor(Color color) {
                super.setColor(color);
                if (level != null) {
                    BlockState state = getBlockState();
                    level.sendBlockUpdated(worldPosition, state, state, Block.UPDATE_ALL);
                }
            }
        };
    }

    public void setColor(int argbColor) {
        setColor(Color.fromARGB(argbColor));
    }

    public void setColor(Color color) {
        colorHandler.get().setColor(color);
    }

    public IColorTag getColorHandler() {
        return colorHandler.get();
    }

    public void tickServer() {
    }
}
