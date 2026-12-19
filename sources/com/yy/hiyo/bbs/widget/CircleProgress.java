package com.yy.hiyo.bbs.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.w0;

/* JADX INFO: loaded from: classes6.dex */
public class CircleProgress extends YYView {
    private int f;
    private int g;
    private float h;
    private Paint i;
    private float j;
    private int k;
    private RectF l;
    private float m;

    public CircleProgress(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public CircleProgress(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.f = 1364664;
        this.g = 2132071096;
        this.h = 7.0f;
        b(r1.obtainStyledAttributes(r2, new int[]{R.attr.backgroundColor, R.attr.outRingColor, R.attr.strokeWidth}));
    }

    private void b(TypedArray r4) {
        this.f = r4.getColor(0, 1364664);
        this.g = r4.getColor(1, 2132071096);
        this.h = r4.getDimension(2, 7.0f);
        r4.recycle();
        float r5 = w0.d((int) this.h);
        this.h = r5;
        this.m = r5 / 2.0f;
        Paint r6 = new Paint(1);
        this.i = r6;
        r6.setStyle(Paint.Style.STROKE);
        this.i.setColor(this.f);
        this.i.setStrokeWidth(this.h);
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    protected void onDraw(Canvas r9) {
        super.onDraw(r9);
        this.i.setColor(this.f);
        float r0 = this.m;
        int r1 = this.k;
        r9.drawArc(new RectF(r0, r0, (r1 * 2) - r0, (r1 * 2) - r0), 0.0f, 360.0f, false, this.i);
        float r2 = this.m;
        int r3 = this.k;
        this.l = new RectF(r2, r2, (r3 * 2) - r2, (r3 * 2) - r2);
        this.i.setColor(this.g);
        r9.drawArc(this.l, -90.0f, this.j, false, this.i);
    }

    @Override // android.view.View
    protected void onMeasure(int r2, int r3) {
        super.onMeasure(r2, r3);
        int r4 = Math.min(View.getDefaultSize(getSuggestedMinimumWidth(), r2), View.getDefaultSize(getSuggestedMinimumHeight(), r3)) / 2;
        this.k = r4;
        setMeasuredDimension(r4 * 2, r4 * 2);
    }

    public void setSweepAngle(float r1) {
        this.j = r1;
        invalidate();
    }
}
