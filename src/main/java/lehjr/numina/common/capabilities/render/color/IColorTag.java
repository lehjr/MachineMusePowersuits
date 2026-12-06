package lehjr.numina.common.capabilities.render.color;

import lehjr.numina.common.math.Color;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.common.util.ValueIOSerializable;

public interface IColorTag extends ValueIOSerializable {

    Color getColor();

    void setColor(Color color);

    @Override
    default void serialize(ValueOutput output) {
        output.putInt("color", getColor().getARGBInt());
    }

    @Override
    default void deserialize(ValueInput input) {
        setColor(new Color(input.getIntOr("color", Color.WHITE.getARGBInt())));
    }
}
