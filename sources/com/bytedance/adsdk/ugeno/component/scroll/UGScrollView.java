package com.bytedance.adsdk.ugeno.component.scroll;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.ScrollView;
import com.bytedance.adsdk.ugeno.icD;

/* JADX INFO: loaded from: classes.dex */
public class UGScrollView extends ScrollView {
    private icD pvs;

    public UGScrollView(Context r1) {
        super(r1);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        icD r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.sUS();
        return;
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        icD r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.yiw();
        return;
    }

    @Override // android.view.View
    protected void onDraw(Canvas r1) {
        super.onDraw(r1);
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r2, int r3, int r4, int r5, int r6) {
        icD r0 = this.pvs;
        if (r0 == null) goto L5;
        r0.pvs(r3, r4, r5, r6);
    L5:
        super.onLayout(r2, r3, r4, r5, r6);
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r4, int r5) {
        icD r0 = this.pvs;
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

    public void pvs(icD r1) {
        this.pvs = r1;
    }
}
