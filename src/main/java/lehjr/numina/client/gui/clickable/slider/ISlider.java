package lehjr.numina.client.gui.clickable.slider;

public interface ISlider {
    void setOnUpdated(IUpdated updated);

    void onUpdated();

    interface IUpdated {
        void onUpdated();
    }
}
