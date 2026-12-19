package com.bytedance.sdk.openadsdk.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
public class PangleViewStub extends View {
    private View icD;
    private final pvs pvs;

    public interface pvs {
        View pvs(Context r1);
    }

    public PangleViewStub(Context r1, pvs r2) {
        super(r1);
        this.pvs = r2;
        pvs();
    }

    private View icD() {
        if (this.icD != null) goto L8;
        pvs r0 = this.pvs;
        if (r0 == null) goto L8;
        this.icD = r0.pvs(getContext());
        ViewParent r1 = getParent();
        pvs(this.icD, (ViewGroup) r1);
    L8:
        return this.icD;
    }

    private void pvs() {
        setVisibility(8);
        setWillNotDraw(true);
    }

    private void pvs(View r3, ViewGroup r4) {
        int r0 = r4.indexOfChild(this);
        r4.removeViewInLayout(this);
        ViewGroup.LayoutParams r1 = getLayoutParams();
        if (r1 == null) goto L6;
        r4.addView(r3, r0, r1);
        return;
    L6:
        r4.addView(r3, r0);
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    protected void dispatchDraw(Canvas r1) {
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas r1) {
    }

    @Override // android.view.View
    protected void onMeasure(int r1, int r2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public void setVisibility(int r2) {
        View r0 = this.icD;
        if (r0 == null) goto L6;
        r0.setVisibility(r2);
        return;
    L6:
        super.setVisibility(r2);
        if (r2 != 0) goto L9;
    L10:
        icD();
        return;
    L9:
        if (r2 == 4) goto L10;
    }
}
