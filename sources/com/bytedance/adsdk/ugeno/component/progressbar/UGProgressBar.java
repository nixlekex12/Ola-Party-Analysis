package com.bytedance.adsdk.ugeno.component.progressbar;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.adsdk.ugeno.icD;

/* JADX INFO: loaded from: classes.dex */
public class UGProgressBar extends FrameLayout {
    private TextView Jd;
    private int NB;
    private View icD;
    private icD pvs;
    private View vG;

    public UGProgressBar(Context r1) {
        super(r1);
        pvs(r1);
    }

    private int pvs(int r3, int r4) {
        int r0 = View.MeasureSpec.getMode(r4);
        int r5 = View.MeasureSpec.getSize(r4);
        if (r0 != 1073741824) goto L6;
        return r5;
    L6:
        if (r0 == Integer.MIN_VALUE) goto L8;
        return r3;
    L8:
        return Math.min(r3, r5);
    }

    private void pvs(Context r4) {
        this.icD = new View(r4);
        this.vG = new View(r4);
        addView(this.icD);
        addView(this.vG);
        FrameLayout.LayoutParams r0 = (FrameLayout.LayoutParams) this.icD.getLayoutParams();
        r0.width = 0;
        r0.height = -1;
        r0.gravity = 3;
        this.icD.setLayoutParams(r0);
        FrameLayout.LayoutParams r1 = (FrameLayout.LayoutParams) this.vG.getLayoutParams();
        r1.width = this.NB;
        r1.gravity = 5;
        this.vG.setLayoutParams(r1);
        TextView r2 = new TextView(r4);
        this.Jd = r2;
        r2.setTextColor(-1);
        this.Jd.setTextSize(16.0f);
        this.Jd.setGravity(17);
        addView(this.Jd);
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

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r2, int r3, int r4, int r5, int r6) {
        icD r0 = this.pvs;
        if (r0 == null) goto L5;
        r0.pvs(r3, r4, r5, r6);
    L5:
        super.onLayout(r2, r3, r4, r5, r6);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r2, int r3) {
        icD r0 = this.pvs;
        if (r0 == null) goto L5;
        r0.pvs(r2, r3);
    L5:
        super.onMeasure(r2, r3);
        this.NB = pvs(0, r2);
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        this.NB = r1;
    }

    public void pvs(icD r1) {
        this.pvs = r1;
    }

    public void setProgress(float r5) {
        int r0 = getWidth();
        FrameLayout.LayoutParams r1 = (FrameLayout.LayoutParams) this.icD.getLayoutParams();
        float r2 = r0;
        float r6 = (r5 / 100.0f) * r2;
        r1.width = (int) r6;
        this.icD.setLayoutParams(r1);
        FrameLayout.LayoutParams r3 = (FrameLayout.LayoutParams) this.vG.getLayoutParams();
        r3.width = (int) (r2 - r6);
        this.vG.setLayoutParams(r3);
        FrameLayout.LayoutParams r7 = (FrameLayout.LayoutParams) this.Jd.getLayoutParams();
        r7.width = r0;
        r7.gravity = 17;
        requestLayout();
    }

    public void setProgressBgColor(int r2) {
        this.vG.setBackgroundColor(r2);
    }

    public void setProgressColor(int r2) {
        this.icD.setBackgroundColor(r2);
    }

    public void setText(String r2) {
        this.Jd.setText(r2);
    }

    public void setTextColor(int r2) {
        this.Jd.setTextColor(r2);
    }
}
