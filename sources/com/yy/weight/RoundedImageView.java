package com.yy.weight;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public class RoundedImageView extends RecycleImageView {
    private int m;
    private int n;
    private float o;
    private float p;
    private float q;
    private float r;
    private Path s;

    public RoundedImageView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public RoundedImageView(Context r2, AttributeSet r3, int r4) {
        super(r2, r3, r4);
        super.setScaleType(ImageView.ScaleType.CENTER_CROP);
        TypedArray r5 = r2.obtainStyledAttributes(r3, new int[]{R.attr.bottomLeftRadius, R.attr.bottomRightRadius, R.attr.round_radius, R.attr.topLeftRadius, R.attr.topRightRadius});
        if (r5.hasValue(2) == false) goto L8;
        float r6 = r5.getDimensionPixelSize(2, 0);
        if (r6 < 0.0f) goto L10;
        this.o = r6;
        this.p = r6;
        this.q = r6;
        this.r = r6;
        return;
    L10:
        return;
    L8:
        this.o = r5.getDimensionPixelSize(3, 0);
        this.p = r5.getDimensionPixelSize(4, 0);
        this.q = r5.getDimensionPixelSize(0, 0);
        this.r = r5.getDimensionPixelSize(1, 0);
        r5.recycle();
    }

    private void n() {
        Path r0 = new Path();
        this.s = r0;
        RectF r1 = new RectF(0.0f, 0.0f, this.m, this.n);
        float r3 = this.o;
        float r4 = this.p;
        float r5 = this.q;
        float r6 = this.r;
        r0.addRoundRect(r1, new float[]{r3, r3, r4, r4, r5, r5, r6, r6}, Path.Direction.CW);
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r2) {
        Path r0 = this.s;
        if (r0 == null) goto L5;
        r2.clipPath(r0);
    L5:
        super.onDraw(r2);
    }

    @Override // android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        this.m = getWidth();
        this.n = getHeight();
        n();
    }

    public void setRadius(float r2) {
        if (r2 < 0.0f) goto L6;
        this.o = r2;
        this.p = r2;
        this.q = r2;
        this.r = r2;
        invalidate();
        return;
    }
}
