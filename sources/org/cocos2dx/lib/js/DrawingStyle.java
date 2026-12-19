package org.cocos2dx.lib.js;

import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes12.dex */
public class DrawingStyle {
    private int color;
    private String colorStr;
    private CanvasGradient gradient;
    private CanvasPattern pattern;

    public DrawingStyle() {
        this.color = -16777216;
        this.colorStr = "#000";
    }

    public DrawingStyle(DrawingStyle r2) {
        this.color = -16777216;
        this.colorStr = "#000";
        this.color = r2.color;
        this.colorStr = r2.colorStr;
        CanvasGradient r0 = r2.gradient;
        if (r0 == null) goto L6;
        this.gradient = r0.cloneCanvasGradient();
    L6:
        if (this.pattern == null) goto L9;
        this.pattern = new CanvasPattern(r2.pattern);
        return;
    }

    public void apply(Paint r4, float r5, Shader r6) {
        CanvasGradient r0 = this.gradient;
        if (r0 == null) goto L5;
        r0.apply(r4, r5);
        return;
    L5:
        CanvasPattern r1 = this.pattern;
        if (r1 == null) goto L8;
        r1.apply(r4, r5);
        return;
    L8:
        r4.setShader(r6);
        r4.setARGB((int) ((Color.alpha(this.color) * r5) + 0.5f), Color.red(this.color), Color.green(this.color), Color.blue(this.color));
    }

    public String getColorStr() {
        return this.colorStr;
    }

    public int getColorValue() {
        return this.color;
    }

    public CanvasGradient getGradient() {
        return this.gradient;
    }

    public CanvasPattern getPattern() {
        return this.pattern;
    }

    public void reset() {
        this.color = -16777216;
        this.colorStr = "#000";
        this.gradient = null;
        this.pattern = null;
    }

    public void setColor(int r1, String r2) {
        this.color = r1;
        this.colorStr = r2;
        this.gradient = null;
        this.pattern = null;
    }

    public void setGradient(CanvasGradient r2) {
        this.color = -16777216;
        this.colorStr = "#000";
        this.gradient = r2;
        this.pattern = null;
    }

    public void setPattern(CanvasPattern r2) {
        this.color = -16777216;
        this.colorStr = "#000";
        this.gradient = null;
        this.pattern = r2;
    }
}
