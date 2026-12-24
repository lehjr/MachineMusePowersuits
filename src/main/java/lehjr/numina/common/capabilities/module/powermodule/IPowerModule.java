package lehjr.numina.common.capabilities.module.powermodule;

import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.numina.common.utils.ItemUtils;
import lehjr.numina.common.utils.TagUtils;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Map;

public interface IPowerModule {
    ModuleCategory getCategory();

    int getTier();

    ModuleTarget getTarget();

    default String getModuleGroup() {
        return ItemUtils.getRegistryName(getModule()).toString();
    }
    default boolean isGroup(String group) {
        return group.equalsIgnoreCase(getModuleGroup());
    }

    ItemStack getModule();

    @Nullable
    default CompoundTag getModuleTag() {
        return TagUtils.getModuleTagReadOnly(getModule());
    }

    boolean isAllowed();

    boolean isModuleOnline();

    default void addUnitLabel(String propertyName, String unit) {
        UnitMap.addUnitLabel(propertyName, unit);
    }

    Map<String, List<IPropertyModifier>> getPropertyModifiers();

    default double getEnergyUsage() {
        return 0;
    }

    default double getPlayerEnergy(Player player) {
        return ElectricItemUtils.getPlayerEnergy(player);
    }

    default void addSimpleTradeoff(String tradeoffName,
                                   String firstPropertyName,
                                   String firstUnits,
                                   double firstPropertyBase,
                                   double firstPropertyMultiplier,
                                   String secondPropertyName,
                                   String secondUnits,
                                   double secondPropertyBase,
                                   double secondPropertyMultiplier) {
        addBaseProperty(firstPropertyName, firstPropertyBase, firstUnits);
        addTradeoffProperty(tradeoffName, firstPropertyName, firstPropertyMultiplier);
        addBaseProperty(secondPropertyName, secondPropertyBase, secondUnits);
        addTradeoffProperty(tradeoffName, secondPropertyName, secondPropertyMultiplier);
    }

    void addBaseProperty(String propertyName, double configValue);

    void addBaseProperty(String propertyName, double configValue, String unit);

    void addTradeoffProperty(String tradeoffName, String propertyName, double multiplierConfigValue);

    void addTradeoffProperty(String tradeoffName, String propertyName, double mulitiplierConfigValue, String unit);

    void addIntTradeoffProperty(String tradeoffName, String propertyName, int mulitiplierConfigValue, String unit, int roundTo, int offset);

    void addPropertyModifier(String propertyName, IPropertyModifier modifier);

    default double applyPropertyModifiers(String propertyName) {
        return applyPropertyModifiers(propertyName, getModuleTag(), 0);
    }

    default double applyPropertyModifiers(String propertyName, CompoundTag moduleTag) {
        return applyPropertyModifiers(propertyName, moduleTag, 0);
    }

    default double applyPropertyModifiers(String propertyName, double propertyValue) {
        return applyPropertyModifiers(propertyName, getModuleTag(), propertyValue);
    }

    default double applyPropertyModifiers(String propertyName, @Nullable CompoundTag moduleTag, double propertyValue) {
        if (getPropertyModifiers().containsKey(propertyName)) {
            Iterable<IPropertyModifier> propertyModifiersIterable = getPropertyModifiers().get(propertyName);
            for (IPropertyModifier modifier : propertyModifiersIterable) {
                propertyValue = modifier.applyModifier(moduleTag, propertyValue);
            }
        }
        return propertyValue;
    }

    interface IPropertyModifier {
        double applyModifier(@Nullable CompoundTag moduleTag, double value);
    }

    class PropertyModifierFlatAdditive implements IPropertyModifier {
        double configValue;

        public PropertyModifierFlatAdditive(double configValue) {
            this.configValue = configValue;
        }

        /**
         * @param ignoredTag unused
         * @param value
         * @return getValue + this.valueAdded
         */
        @Override
        public double applyModifier(@Nullable CompoundTag ignoredTag, double value) {
            return value + configValue;
        }

        @Override
        public String toString() {
            return "Class: " + getClass() + "\n"
                    + "configValue: " + configValue;
        }
    }

    class PropertyModifierIntLinearAdditive extends PropertyModifierLinearAdditive {
        protected int roundTo = 1;
        protected int offset = 0;

        public PropertyModifierIntLinearAdditive(
                double multiplier,
                String tradeoffName,
                int roundTo,
                int offset) {
            super(multiplier, tradeoffName);
            this.roundTo = roundTo;
            this.offset = offset;
        }

        int getMultiplier() {
            return (int) multiplier;
        }

        @Override
        public double applyModifier(@Nullable CompoundTag moduleTag, double value) {
            long result = (long) (value + getMultiplier() * TagUtils.getDouble(moduleTag, tradeoffName));
            return (double) roundWithOffset(result);
        }

        public double getScaledDouble(CompoundTag moduleTag, double value) {
            double scaledVal = applyModifier(moduleTag, value);
            double ret = (scaledVal - value)/ getMultiplier();
            TagUtils.setDouble(moduleTag, tradeoffName, ret);
            return ret;
        }

        public long roundWithOffset(double input) {
            return Math.round((input + offset) / roundTo) * roundTo - offset;
        }

        @Override
        public String toString() {
            return "Class: " + getClass() + "\n"
                    + "roundTo: " + roundTo +"\n"
                    + "offset: " + offset  +"\n"
                    + "multiplier: " + multiplier  +"\n"
                    + "tradeoffName: " + tradeoffName;
        }
    }

    class PropertyModifierLinearAdditive implements IPropertyModifier {
        public final String tradeoffName;
        double multiplier;

        public PropertyModifierLinearAdditive(double multiplier, String tradeoffName) {
            this.tradeoffName = tradeoffName;
            this.multiplier = multiplier;
        }

        @Override
        public double applyModifier(@Nullable CompoundTag moduleTag, double value) {
            return value + multiplier * TagUtils.getDouble(moduleTag, tradeoffName);
        }

        public String getTradeoffName() {
            return tradeoffName;
        }

        @Override
        public String toString() {
            return "Class: " + getClass() + "\n"
                    + "multiplier: " + multiplier  +"\n"
                    + "tradeoffName: " + tradeoffName;
        }
    }
}