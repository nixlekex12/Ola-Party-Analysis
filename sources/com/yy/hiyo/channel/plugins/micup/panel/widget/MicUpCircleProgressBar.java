package com.yy.hiyo.channel.plugins.micup.panel.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;

/* JADX INFO: loaded from: classes7.dex */
public class MicUpCircleProgressBar extends YYView {
    private Paint f;
    private float g;
    private float h;
    private float i;
    int j;
    private float k;
    private RectF l;
    private int m;

    public MicUpCircleProgressBar(Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public MicUpCircleProgressBar(Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.f = new Paint(1);
        this.g = -90.0f;
        this.h = 0.0f;
        this.i = w0.d(4.0f);
        this.l = new RectF();
        c(w0.d(68.0f), false);
        b();
    }

    private void b() {
        this.f.setColor(Color.parseColor("#FFFFDE3B"));
        this.f.setStyle(Paint.Style.STROKE);
        this.f.setStrokeWidth(this.i);
        this.f.setStrokeCap(Paint.Cap.SQUARE);
    }

    public void c(float r2, boolean r3) {
        this.k = r2 / 2.0f;
        this.j = (int) (r2 + this.i);
        if (r3 == false) goto L6;
        invalidate();
        requestLayout();
        return;
    }

    public void d(int r1, int r2) {
        this.m = r1;
        if (r2 != 0) goto L5;
        float r3 = 0.0f;
    L6:
        this.h = r3;
        invalidate();
        return;
    L5:
        r3 = (r1 * 360) / r2;
        goto L6
    }

    public int getProgress() {
        return this.m;
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View
    protected void onDraw(Canvas r14) {
        super.onDraw(r14);
        RectF r0 = this.l;
        float r1 = this.i;
        float r5 = this.k;
        r0.set(r1 / 2.0f, r1 / 2.0f, (r5 * 2.0f) + (r1 / 2.0f), (r5 * 2.0f) + (r1 / 2.0f));
        r14.drawArc(this.l, this.g, this.h, false, this.f);
    }

    @Override // android.view.View
    protected void onMeasure(int r1, int r2) {
        super.onMeasure(r1, r2);
        int r3 = this.j;
        setMeasuredDimension(r3, r3);
    }
}
