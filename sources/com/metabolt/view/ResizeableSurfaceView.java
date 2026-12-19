package com.metabolt.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.SurfaceView;

/* JADX INFO: loaded from: classes4.dex */
public class ResizeableSurfaceView extends SurfaceView {
    private int mHeight;
    private int mWidth;

    public ResizeableSurfaceView(Context r1) {
        super(r1);
        this.mWidth = -1;
        this.mHeight = -1;
    }

    public ResizeableSurfaceView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.mWidth = -1;
        this.mHeight = -1;
    }

    public ResizeableSurfaceView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.mWidth = -1;
        this.mHeight = -1;
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onMeasure(int r4, int r5) {
        int r0 = this.mWidth;
        if ((-1) == r0) goto L8;
        int r2 = this.mHeight;
        if ((-1) == r2) goto L8;
        setMeasuredDimension(r0, r2);
        return;
    L8:
        super.onMeasure(r4, r5);
    }

    public void refresh() {
        requestLayout();
        invalidate();
    }

    public void resize(int r2, int r3) {
        this.mWidth = r2;
        this.mHeight = r3;
        getHolder().setFixedSize(r2, r3);
    }
}
