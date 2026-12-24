package lehjr.numina.common.container.slot;

import lehjr.numina.client.gui.geometry.MusePoint2D;

public interface IHideableSlot {
    void enable();

    void disable();

    boolean isActive();

    void setPosition(MusePoint2D position);
}
