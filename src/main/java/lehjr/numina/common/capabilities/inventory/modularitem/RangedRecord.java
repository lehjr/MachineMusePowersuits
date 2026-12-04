package lehjr.numina.common.capabilities.inventory.modularitem;

import com.mojang.datafixers.util.Pair;

public record RangedRecord(int minSlot, int maxSlot) {
    public boolean containsSlot(int slot) {
        return slot >= minSlot && slot < maxSlot;
    }

    public int size() {
        return Math.max(0, maxSlot - minSlot);
    }

    public Pair<Integer, Integer> toPair() {
        return Pair.of(minSlot, maxSlot);
    }
}
