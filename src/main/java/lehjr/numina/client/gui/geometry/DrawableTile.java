/*
 * Copyright (c) 2021. MachineMuse, Lehjr
 *  All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *
 *      Redistributions of source code must retain the above copyright notice, this
 *      list of conditions and the following disclaimer.
 *
 *     Redistributions in binary form must reproduce the above copyright notice,
 *     this list of conditions and the following disclaimer in the documentation
 *     and/or other materials provided with the distribution.
 *
 *  THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS" AND
 *  ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED
 *  WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE
 *  DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR CONTRIBUTORS BE LIABLE FOR
 *  ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES
 *  (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES;
 *  LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND
 *  ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT
 *  (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF THIS
 *  SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */

package lehjr.numina.client.gui.geometry;

import lehjr.numina.common.math.Color;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class DrawableTile extends Rect implements IDrawableRect {
    final float lineWidth = 1F;
    Color topBorderColor = new Color(0.216F, 0.216F, 0.216F, 1F);
    Color bottomBorderColor = Color.WHITE.withAlpha(0.8F);
    Color backgroundColor = new Color(0.545F, 0.545F, 0.545F, 1F);
    float zLevel = 0;
    float shrinkBoarderBy = 0;

    public DrawableTile(double left, double top, double right, double bottom, boolean growFromMiddle) {
        super(left, top, right, bottom, growFromMiddle);
    }

    public DrawableTile(double left, double top, double right, double bottom) {
        super(left, top, right, bottom, false);
    }

    public DrawableTile(MusePoint2D ul, MusePoint2D br) {
        super(ul, br);
    }

    public DrawableTile setTopBorderColor(Color topBorderColor) {
        this.topBorderColor = topBorderColor;
        return this;
    }

    public Color getTopBorderColor() {
        return this.topBorderColor;
    }

    public DrawableTile setBottomBorderColor(Color bottomBorderColor) {
        this.bottomBorderColor = bottomBorderColor;
        return this;
    }

    public Color getBottomBorderColor() {
        return this.bottomBorderColor;
    }

    public DrawableTile setBackgroundColor(Color insideColor) {
        this.backgroundColor = insideColor;
        return this;
    }

    public Color getBackgroundColor() {
        return this.backgroundColor;
    }

    public DrawableTile setBorderShrinkValue(float shrinkBy) {
        this.shrinkBoarderBy = shrinkBy;
        return this;
    }

    public void internalDrawRect(GuiGraphicsExtractor gfx, double left, double top, double right, double bottom, Color colorIn) {
        gfx.fill(
            (int) Math.round(left),
            (int) Math.round(top),
            (int) Math.round(right),
            (int) Math.round(bottom),
            colorIn.getARGBInt()
        );
    }

    public void drawBackground(GuiGraphicsExtractor gfx) {
        internalDrawRect(gfx, left(), top(), right(), bottom(), backgroundColor);
    }

    public void drawBorder(GuiGraphicsExtractor gfx, double shrinkBy) {
        drawDualColorBorder(gfx, (float) shrinkBy);
    }

    public void drawDualColorBorder(GuiGraphicsExtractor gfx, float shrinkBy) {
        float halfWidth = lineWidth * 0.5F;

        // Top line
        internalDrawRect(gfx,
            left() + shrinkBy - halfWidth,
            top() + shrinkBy - halfWidth,
            right() - shrinkBy + halfWidth,
            top() + shrinkBy + halfWidth,
            topBorderColor);

        // Left line
        internalDrawRect(gfx,
            left() + shrinkBy - halfWidth,
            top() + shrinkBy - halfWidth,
            left() + shrinkBy + halfWidth,
            bottom() - shrinkBy + halfWidth,
            topBorderColor);

        // Bottom line
        internalDrawRect(gfx,
            left() + shrinkBy - halfWidth,
            bottom() - shrinkBy - halfWidth,
            right() - shrinkBy + halfWidth,
            bottom() - shrinkBy + halfWidth,
            bottomBorderColor);

        // Right line
        internalDrawRect(gfx,
            right() - shrinkBy - halfWidth,
            top() + shrinkBy - halfWidth,
            right() - shrinkBy + halfWidth,
            bottom() - shrinkBy + halfWidth,
            bottomBorderColor);
    }
    @Override
    public void extractRenderState(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float partialTick) {
//        ShaderInstance oldShader = RenderSystem.getShader();
        drawBackground(gfx);
        if (topBorderColor.equals(bottomBorderColor)) {
            drawBorder(gfx, shrinkBoarderBy);
        } else {
            drawDualColorBorder(gfx, shrinkBoarderBy);
        }
//        RenderSystem.setShader(() -> oldShader);
    }

    @Override
    public float getZLevel() {
        return zLevel;
    }

    @Override
    public IDrawable setZLevel(float zLevelIn) {
        this.zLevel = zLevelIn;
        return this;
    }

    @Override
    public String toString() {
        StringBuilder stringbuilder = new StringBuilder(super.toString());
        stringbuilder.append("Background Color: ").append(backgroundColor).append("\n");
        stringbuilder.append("Top Border Color: ").append(topBorderColor).append("\n");
        stringbuilder.append("Bottom Border Color: ").append(bottomBorderColor).append("\n");
        return stringbuilder.toString();
    }
}
