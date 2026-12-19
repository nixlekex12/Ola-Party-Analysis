package com.yy.weight.bubble;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.w0;

/* JADX INFO: loaded from: classes10.dex */
public class ArrowView extends YYView {
    private int f;
    private int g;
    private Paint h;
    private Path i;
    private int j;
    private int k;

    public ArrowView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public ArrowView(Context r2, AttributeSet r3, int r4) {
        super(r2, r3, r4);
        this.f = w0.d(4.0f);
        this.g = -1;
        this.j = w0.d(30.0f);
        this.k = w0.d(30.0f);
        b(r2, r3);
    }

    private void b(Context r3, AttributeSet r4) {
        TypedArray r5 = r3.obtainStyledAttributes(r4, new int[]{R.attr.arrow_color, R.attr.arrow_width});
        this.f = (int) r5.getDimension(1, 4.0f);
        this.g = r5.getColor(0, -1);
        r5.recycle();
        Paint r6 = new Paint(1);
        this.h = r6;
        r6.setDither(true);
        this.h.setColor(this.g);
        this.h.setStyle(Paint.Style.STROKE);
        this.h.setStrokeWidth(this.f);
        this.h.setPathEffect(new CornerPathEffect(1.0f));
    }

    private int c(int r3, String r4) {
        int r0 = View.MeasureSpec.getSize(r3);
        int r5 = View.MeasureSpec.getMode(r3);
        if (r5 != 1073741824) goto L6;
        return r0;
    L6:
        if ("spec_typeWith".equals(r4) == false) goto L8;
        int r6 = this.j;
    L10:
        if (r5 != Integer.MIN_VALUE) goto L13;
        return Math.min(r6, r0);
    L13:
        return r6;
    L8:
        r6 = this.k;
        goto L10
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View
    protected void onDraw(Canvas r3) {
        super.onDraw(r3);
        r3.drawPath(this.i, this.h);
    }

    @Override // android.view.View
    protected void onMeasure(int r2, int r3) {
        super.onMeasure(r2, r3);
        setMeasuredDimension(c(r2, "spec_typeWith"), c(r3, ""));
        this.j = getMeasuredWidth();
        this.k = getMeasuredHeight();
    }

    @Override // android.view.View
    protected void onSizeChanged(int r4, int r5, int r6, int r7) {
        super.onSizeChanged(r4, r5, r6, r7);
        this.i = new Path();
        float r8 = getPaddingTop() + ((this.f * 1.0f) / 2.0f);
        float r9 = getPaddingLeft() + ((this.f * 1.0f) / 2.0f);
        float r0 = (this.j - getPaddingRight()) - ((this.f * 1.0f) / 2.0f);
        float r1 = ((((this.k - getPaddingBottom()) - getPaddingTop()) - ((this.f * 1.0f) / 2.0f)) / 2.0f) + r8;
        this.i.moveTo(r9, r8);
        this.i.lineTo(r0, r1);
        this.i.lineTo(r9, (this.k - getPaddingBottom()) - (this.f / 2));
    }
}
