package org.cocos2dx.lib.js;

import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes12.dex */
public class CanvasLinearGradient extends CanvasGradient {
    private Shader mShader;
    public float x0;
    public float x1;
    public float y0;
    public float y1;

    public CanvasLinearGradient(float r1, float r2, float r3, float r4) {
        this.x0 = r1;
        this.y0 = r2;
        this.x1 = r3;
        this.y1 = r4;
    }

    private CanvasLinearGradient(CanvasLinearGradient r2) {
        super(r2);
        this.x0 = r2.x0;
        this.y0 = r2.y0;
        this.x1 = r2.x1;
        this.y1 = r2.y1;
    }

    @Override // org.cocos2dx.lib.js.CanvasGradient
    public void apply(Paint r9, float r10) {
        r9.setARGB((int) ((r10 * 255.0f) + 0.5f), 255, 255, 255);
        if (this.mShader != null) goto L5;
        this.mShader = new LinearGradient(this.x0, this.y0, this.x1, this.y1, getColors(), getPositions(), Shader.TileMode.CLAMP);
    L5:
        r9.setShader(this.mShader);
    }

    @Override // org.cocos2dx.lib.js.CanvasGradient
    public CanvasGradient cloneCanvasGradient() {
        return new CanvasLinearGradient(this);
    }

    public void setRect(float r1, float r2, float r3, float r4) {
        this.x0 = r1;
        this.y0 = r2;
        this.x1 = r3;
        this.y1 = r4;
    }
}
