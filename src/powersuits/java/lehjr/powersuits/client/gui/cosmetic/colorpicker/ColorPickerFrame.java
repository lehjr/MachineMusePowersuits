package lehjr.powersuits.client.gui.cosmetic.colorpicker;

import lehjr.numina.client.gui.clickable.Clickable;
import lehjr.numina.client.gui.clickable.ClickableLabel;
import lehjr.numina.client.gui.clickable.slider.VanillaFrameScrollBar;
import lehjr.numina.client.gui.clickable.slider.VanillaSlider;
import lehjr.numina.client.gui.frame.ModularItemSelectionFrame;
import lehjr.numina.client.gui.frame.ScrollableFrame;
import lehjr.numina.client.gui.geometry.IRect;
import lehjr.numina.client.gui.geometry.Rect;
import lehjr.numina.common.capabilities.render.modelspec.IModelSpec;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.math.Color;
import lehjr.numina.common.network.NuminaPackets;
import lehjr.numina.common.network.serverbound.ColorInfoPacketServerBound;
import lehjr.numina.common.network.serverbound.CosmeticInfoPacketServerBound;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.StringUtils;
import lehjr.powersuits.common.constants.MPSConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.IntArrayTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class ColorPickerFrame extends ScrollableFrame {
    private static final Identifier COLOR_CLICKER_SPRITE = Identifier.fromNamespaceAndPath(NuminaConstants.MOD_ID, "gui/colorclicker");
    private static final Identifier ARMOR_SELECT_SPRITE = Identifier.fromNamespaceAndPath(NuminaConstants.MOD_ID, "gui/armordisplayselect");
    private static final Identifier MINUS_SIGN_SPRITE = Identifier.fromNamespaceAndPath(NuminaConstants.MOD_ID, "gui/minussign");
    private static final Identifier PLUS_SIGN_SPRITE = Identifier.fromNamespaceAndPath(NuminaConstants.MOD_ID, "gui/plussign");

    public ModularItemSelectionFrame itemSelector;
    protected List<IRect> rects = new ArrayList<>();
    static final List<String> slidersIds = new ArrayList<>(Arrays.asList("red", "green", "blue", "alpha"));
    ColorBox colorBox;
    static final Component COLOR_PREFIX = Component.translatable(MPSConstants.GUI_COLOR_PREFIX);
    public ClickableLabel colorLabel;
    public Optional<VanillaSlider> selectedSlider;
    public int selectedColor;
    public int decrAbove;
    VanillaFrameScrollBar scrollBar;
    public List<Integer> colors = new ArrayList<>();
    public List<Integer> colorsOld = new ArrayList<>();
    boolean updating = false;

    public ColorPickerFrame(ModularItemSelectionFrame itemSelector, double left, double top, double right, double bottom) {
        super(new Rect(left, top, right, bottom));
        this.scrollBar = new VanillaFrameScrollBar(this, "slider");
        this.itemSelector = itemSelector;

        /** color sliders ( boxes 0-3 ) ------------------------------------------------------- */
        for (int i = 0; i != 4; i++) {
            makeSlider(slidersIds.get(i));
        }

        /** color selector box ( box 4 ) ------------------------------------------------------ */
        this.colorBox = new ColorBox(left() + 2, top(), left() + width() - 8);
        colorBox.setBelow(rects.get(rects.size() - 1));
        this.totalSize += colorBox.height();

        /** label ( box 5 ) -------------------------------------------------------------------- */
        this.colorLabel = new ClickableLabel(COLOR_PREFIX, new Rect(
            left() + 2, top(), left() + width() - 8, top() + Math.max(StringUtils.getStringHeight(), 20)));
        colorLabel.setBelow(colorBox);

        colorLabel.setOnPressed(pressed -> {
            if (colors.size() > selectedColor) {
                Minecraft.getInstance().keyboardHandler.setClipboard(new Color(colors.get(selectedColor)).rgbaHexColor());
            }
        });
        this.totalSize += colorLabel.height();

        this.selectedSlider = Optional.empty();
        this.selectedColor = 0;
        this.decrAbove = -1;
    }

    public void makeSlider(String id) {
        Rect spacer = new Rect(left() + 2, top(), left() + width() - 10, top() + 4);
        if (!rects.isEmpty()) {
            spacer.setBelow(rects.get(rects.size() - 1));
        }
        rects.add(spacer);
        this.totalSize += spacer.height();

        VanillaSlider slider = new VanillaSlider(left() + 2, top(), width() - 10, id) {
            @Override
            public void updateSlider() {
                String valString = Integer.toString((int) Math.round(100 * sliderValue * (maxValue - minValue) + minValue));
                setMessage(Component.empty().append(displayString.getString()).append(" ").append(valString).append(suffix));
            }
        };

        slider.setDisplayString(Component.translatable(NuminaConstants.MODULE_TRADEOFF_PREFIX + id));
        slider.setShowDecimal(false);
        slider.setSuffix("%");
        slider.setActive(true);
        slider.setBelow(spacer);
        rects.add(slider);
        this.totalSize += (int) slider.height();
    }

    public int[] getColorsAsArray(List<Integer> colorsIn) {
        int[] array = new int[colorsIn.size()];
        for (int i = 0; i != colorsIn.size(); i++) {
            array[i] = colorsIn.get(i);
        }
        return array;
    }

    List<Integer> setColor(List<Integer> colorsIn, int index, int value) {
        List<Integer> out = new ArrayList<>();
        for (int i = 0; i != colorsIn.size(); i++) {
            if (i == index) {
                out.add(value);
            } else {
                out.add(colorsIn.get(i));
            }
        }
        return out;
    }

    public IntArrayTag getOrCreateColorTag() {
        final int[] newColorArray = new int[]{-1};
        IModelSpec spec = this.itemSelector.getModularItemOrEmpty().getCapability(NuminaCapabilities.RENDER);
        if (spec != null) {
            CompoundTag renderTag = spec.getRenderTag();
            if (renderTag.isEmpty()) {
                sendCosmeticInfoPacket(NuminaConstants.RENDER_TAG, spec.getDefaultRenderTag());
            } else {
                int[] defaultColors = spec.getColorArrayOrDefault();
                if (spec.getColorArray().length == 0) {
                    sendColorPacket(defaultColors.length > 0 ? defaultColors : newColorArray);
                }
                return new IntArrayTag(spec.getColorArray());
            }
        }
        return new IntArrayTag(newColorArray);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        double y = mouseY + currentScrollPixels;
        if (super.mouseClicked(mouseX, mouseY, button)) {
            selectedSlider = rects.stream().filter(VanillaSlider.class::isInstance).map(VanillaSlider.class::cast).filter(slider -> slider.mouseClicked(mouseX, y, button)).findAny();
            if (selectedSlider.isPresent()) {
                return true;
            }

            if (colorLabel.mouseClicked(mouseX, y, button)) {
                return true;
            }
            if (colorBox.addColor(mouseX, y)) {
                return true;
            }
            if (colorBox.removeColor(mouseX, y)) {
                return true;
            }

            return scrollBar.mouseClicked(mouseX, mouseY, button);
        }
        return false;
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (this.isEnabled()) {
            this.selectedSlider = Optional.empty();
            return scrollBar.mouseReleased(mouseX, mouseY, button);
        }
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double dWheel) {
        boolean retVal = super.mouseScrolled(mouseX, mouseY, dWheel);
        scrollBar.setValue(currentScrollPixels);
        return retVal;
    }

    public void onSelectColor(int i) {
        Color c = new Color(this.colors.get(i));
        rects.stream().filter(VanillaSlider.class::isInstance).map(VanillaSlider.class::cast).forEach(slider -> {
            int index = slidersIds.indexOf(slider.id());
            switch (index) {
            case 0 -> slider.setValue(c.r);
            case 1 -> slider.setValue(c.g);
            case 2 -> slider.setValue(c.b);
            case 3 -> slider.setValue(c.a);
            }
        });
        this.selectedColor = i;
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float partialTick) {
        double scrolledY = mouseY + currentScrollPixels;
        super.extractRenderState(gfx, mouseX, mouseY, partialTick);
        scrollBar.extractRenderState(gfx, mouseX, mouseY, partialTick);

        if (this.isVisible() && this.isEnabled()) {
            if (colors.size() > selectedColor) {
                colorLabel.setLabel(Component.empty().append(COLOR_PREFIX).append(" 0X").append(new Color(colors.get(selectedColor)).rgbaHexColor()));
            }
            super.preRender(gfx, mouseX, mouseY, partialTick);
            gfx.pose().pushMatrix();
            gfx.pose().translate(0.0F, (float) -this.currentScrollPixels);

            rects.stream().filter(VanillaSlider.class::isInstance).map(VanillaSlider.class::cast).forEach(slider ->
                slider.extractRenderState(gfx, mouseX, (int) scrolledY, partialTick));
            this.colorBox.extractRenderState(gfx, mouseX, (int) scrolledY, partialTick);
            this.colorLabel.extractRenderState(gfx, mouseX, (int) scrolledY, partialTick);
            gfx.pose().popMatrix();
            super.postRender(gfx, mouseX, mouseY, partialTick);
        } else {
            super.preRender(gfx, mouseX, mouseY, partialTick);
            super.postRender(gfx, mouseX, mouseY, partialTick);
        }
    }
    @Override
    public void update(double mousex, double mousey) {
        super.update(mousex, mousey);
        IModelSpec spec = this.itemSelector.getModularItemOrEmpty().getCapability(NuminaCapabilities.RENDER);
        if (spec != null) {
            CompoundTag renderTag = spec.getRenderTag();
            if (!renderTag.isEmpty()) {
                List testList = Arrays.stream(renderTag.getIntArray(NuminaConstants.COLORS).orElse(new int[0])).boxed().toList();
                if (updating && testList.equals(colors)) {
                    updating = false;
                } else {
                    colors = testList;
                }
            }
        }
        if (!itemSelector.playerHasModularItems()) {
            this.disable();
        } else {
            this.enable();
        }
        if (this.isEnabled()) {
            if (selectedSlider.isPresent()) {
                this.selectedSlider.ifPresent(slider -> {
                    slider.setValueByMouse(mousex);
                    if (colors.size() > selectedColor) {
                        int color = Color.getARGBInt(
                            (float) ((VanillaSlider) rects.get(1)).getSliderInternalValue(),
                            (float) ((VanillaSlider) rects.get(3)).getSliderInternalValue(),
                            (float) ((VanillaSlider) rects.get(5)).getSliderInternalValue(),
                            (float) ((VanillaSlider) rects.get(7)).getSliderInternalValue());
                        sendColorPacket(setColor(colors, selectedColor, color));
                    }
                });
            } else if (!itemSelector.getModularItemOrEmpty().isEmpty() && !colors.isEmpty()) {
                if (selectedColor <= colors.size() - 1) {
                    onSelectColor(selectedColor);
                }
            }
        }
        scrollBar.setMaxValue(getMaxScrollPixels());
        scrollBar.setValueByMouse(mousey);
        setCurrentScrollPixels(scrollBar.getValue());
    }
    class ColorBox extends Clickable {
        public ColorBox(double left, double top, double right) {
            super(left, top, right, top + 18);
        }
        public int[] getIntArray(IntArrayTag e) {
            if (e == null) {
                return new int[0];
            }
            return e.getAsIntArray();
        }
        boolean addColor(double x, double y) {
            if (y > this.top() + 8.0 && y < this.bottom()) {
                int colorCol = (int) (x - left() - 8.0) / 8;
                if (colorCol >= 0 && colorCol != colors.size() && colorCol <= colors.size()) {
                    onSelectColor(colorCol);
                } else if (colorCol == colors.size()) {
                    List copy = new ArrayList<>(colors);
                    copy.add(Color.WHITE.getARGBInt());
                    sendColorPacket(copy);
                }
                return true;
            }
            return false;
        }
        boolean removeColor(double x, double y) {
            if (y > this.top() + 1.5 && y < this.top() + 7 && x > left() + 8 + selectedColor * 8 && x < left() + 16 + selectedColor * 8) {
                IntArrayTag intArrayTag = getOrCreateColorTag();
                List copy = new ArrayList<>(colors);
                if (copy.size() > 1 && selectedColor <= copy.size() - 1) {
                    copy.remove(selectedColor);
                    decrAbove = selectedColor;
                    if (selectedColor == getIntArray(intArrayTag).length) {
                        selectedColor = selectedColor - 1;
                    }
                    sendColorPacket(copy);
                }
                return true;
            }
            return false;
        }
        @Override
        public void extractRenderState(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float partialTick) {
            int baseX = (int) this.left() + 8;
            int rowY = (int) this.top() + 8;
            for (int i = 0; i != colors.size(); i++) {
                gfx.blitSprite(RenderPipelines.GUI_TEXTURED, COLOR_CLICKER_SPRITE, baseX + i * 8, rowY, 8, 8, colors.get(i));
            }
            gfx.blitSprite(RenderPipelines.GUI_TEXTURED, COLOR_CLICKER_SPRITE, baseX + colors.size() * 8, rowY, 8, 8, Color.WHITE.getARGBInt());
            gfx.blitSprite(RenderPipelines.GUI_TEXTURED, ARMOR_SELECT_SPRITE, baseX + selectedColor * 8, rowY, 8, 8, Color.WHITE.getARGBInt());
            gfx.blitSprite(RenderPipelines.GUI_TEXTURED, MINUS_SIGN_SPRITE, baseX + selectedColor * 8, (int) this.top(), 8, 8, Color.RED.getARGBInt());
            gfx.blitSprite(RenderPipelines.GUI_TEXTURED, PLUS_SIGN_SPRITE, baseX + colors.size() * 8, rowY, 8, 8, Color.GREEN.getARGBInt());
        }
    }
    void sendColorPacket(int[] array) {
        if (itemSelector.selectedType().isPresent()) {
            EquipmentSlot type = itemSelector.selectedType().get();
            colorsOld = colors;
            NuminaPackets.sendToServer(new ColorInfoPacketServerBound(type, array));
            colors = Arrays.stream(array).boxed().toList();
            updating = true;
        }
    }
    void sendColorPacket(List list) {
        if (itemSelector.selectedType().isPresent()) {
            EquipmentSlot type = itemSelector.selectedType().get();
            colorsOld = colors;
            NuminaPackets.sendToServer(new ColorInfoPacketServerBound(type, getColorsAsArray(list)));
            colors = list;
            updating = true;
        }
    }
    void sendCosmeticInfoPacket(String tagName, CompoundTag tag) {
        if (itemSelector.selectedType().isPresent()) {
            EquipmentSlot type = itemSelector.selectedType().get();
            colorsOld = colors;
            NuminaPackets.sendToServer(new CosmeticInfoPacketServerBound(type, tagName, tag));
            updating = true;
        }
    }
}
