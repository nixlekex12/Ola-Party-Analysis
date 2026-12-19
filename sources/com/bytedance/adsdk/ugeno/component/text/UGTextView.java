package com.bytedance.adsdk.ugeno.component.text;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import com.bytedance.adsdk.ugeno.core.IAnimation;

/* JADX INFO: loaded from: classes.dex */
public class UGTextView extends TextView implements IAnimation {
    private float icD;
    private com.bytedance.adsdk.ugeno.icD pvs;

    public UGTextView(Context r1) {
        super(r1);
    }

    @Override // com.bytedance.adsdk.ugeno.core.IAnimation
    public float getRipple() {
        return this.icD;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.adsdk.ugeno.icD r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.sUS();
        return;
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.bytedance.adsdk.ugeno.icD r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.yiw();
        return;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas r2) {
        super.onDraw(r2);
        com.bytedance.adsdk.ugeno.icD r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.pvs(r2, this);
        return;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean r2, int r3, int r4, int r5, int r6) {
        com.bytedance.adsdk.ugeno.icD r0 = this.pvs;
        if (r0 == null) goto L5;
        r0.pvs(r3, r4, r5, r6);
    L5:
        super.onLayout(r2, r3, r4, r5, r6);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int r4, int r5) {
        com.bytedance.adsdk.ugeno.icD r0 = this.pvs;
        if (r0 == null) goto L5;
        int[] r1 = r0.pvs(r4, r5);
        super.onMeasure(r1[0], r1[1]);
    L6:
        super.onMeasure(r4, r5);
        return;
    L5:
        super.onMeasure(r4, r5);
        goto L6
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        com.bytedance.adsdk.ugeno.icD r5 = this.pvs;
        if (r5 == null) goto L6;
        r5.icD(r1, r2, r3, r3);
        return;
    }

    public void pvs(com.bytedance.adsdk.ugeno.icD r1) {
        this.pvs = r1;
    }

    @Override // com.bytedance.adsdk.ugeno.core.IAnimation
    public void setRipple(float r1) {
        this.icD = r1;
        postInvalidate();
    }
}
