package com.bytedance.adsdk.ugeno.component.frame;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.adsdk.ugeno.core.qh;
import com.bytedance.adsdk.ugeno.icD;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class UGFrameLayout extends FrameLayout {
    private Map<Integer, qh> icD;
    private icD pvs;

    public UGFrameLayout(Context r1) {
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

    @Override // android.view.ViewGroup, android.view.View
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

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r3) {
        Map<Integer, qh> r0 = this.icD;
        if (r0 == null) goto L9;
        if (r0.containsKey(4) == false) goto L9;
        return true;
    L9:
        return super.onInterceptTouchEvent(r3);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r2, int r3, int r4, int r5, int r6) {
        icD r0 = this.pvs;
        if (r0 == null) goto L5;
        r0.NB();
    L5:
        super.onLayout(r2, r3, r4, r5, r6);
        icD r7 = this.pvs;
        if (r7 == null) goto L9;
        r7.pvs(r3, r4, r5, r6);
        return;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r2, int r3) {
        icD r0 = this.pvs;
        if (r0 == null) goto L5;
        int[] r4 = r0.pvs(r2, r3);
        super.onMeasure(r4[0], r4[1]);
    L6:
        icD r5 = this.pvs;
        if (r5 == null) goto L10;
        r5.Jd();
        return;
    L10:
        return;
    L5:
        super.onMeasure(r2, r3);
        goto L6
    }

    public void pvs(icD r1) {
        this.pvs = r1;
    }

    public void setEventMap(Map<Integer, qh> r1) {
        this.icD = r1;
    }
}
