package org.cocos2dx.lib.js;

import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes12.dex */
public class CanvasRadialGradient extends CanvasGradient {
    private Shader mShader;
    public float r0;
    public float r1;
    public float x0;
    public float x1;
    public float y0;
    public float y1;

    public CanvasRadialGradient(float r1, float r2, float r3, float r4, float r5, float r6) {
        this.x0 = r1;
        this.y0 = r2;
        this.r0 = r3;
        this.x1 = r4;
        this.y1 = r5;
        this.r1 = r6;
        this.r1 = Math.max(0.1f, r6);
    }

    public CanvasRadialGradient(CanvasRadialGradient r2) {
        super(r2);
        this.x0 = r2.x0;
        this.y0 = r2.y0;
        this.r0 = r2.r0;
        this.x1 = r2.x1;
        this.y1 = r2.y1;
        float r3 = r2.r1;
        this.r1 = r3;
        this.r1 = Math.max(0.1f, r3);
    }

    @Override // org.cocos2dx.lib.js.CanvasGradient
    public void apply(Paint r8, float r9) {
        r8.setARGB((int) ((r9 * 255.0f) + 0.5f), 255, 255, 255);
        if (this.mShader != null) goto L5;
        this.mShader = new RadialGradient(this.x0, this.y0, this.r1, getColors(), getPositions(), Shader.TileMode.CLAMP);
    L5:
        r8.setShader(this.mShader);
    }

    @Override // org.cocos2dx.lib.js.CanvasGradient
    public CanvasGradient cloneCanvasGradient() {
        return new CanvasRadialGradient(this);
    }
}
