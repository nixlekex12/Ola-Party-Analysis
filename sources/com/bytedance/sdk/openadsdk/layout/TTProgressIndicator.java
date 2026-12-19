package com.bytedance.sdk.openadsdk.layout;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class TTProgressIndicator extends View {
    private float icD;
    private final Paint pvs;
    private float vG;

    public TTProgressIndicator(Context r2) {
        super(r2);
        setBackgroundColor(Color.parseColor("#8A8A8A"));
        Paint r3 = new Paint();
        this.pvs = r3;
        r3.setColor(-1);
        r3.setStyle(Paint.Style.FILL);
        r3.setStrokeCap(Paint.Cap.ROUND);
    }

    @Override // android.view.View
    protected void onDraw(Canvas r7) {
        super.onDraw(r7);
        float r3 = this.vG;
        if (r3 <= 0.0f) goto L6;
        float r4 = this.icD;
        r7.drawLine(0.0f, r4, r3, r4, this.pvs);
        return;
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        float r5 = r2;
        this.icD = (1.0f * r5) / 2.0f;
        this.pvs.setStrokeWidth(r5);
    }

    public void setProgress(float r2) {
        this.vG = getWidth() * r2;
        invalidate();
    }
}
