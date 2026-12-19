package com.yy.weight.indicator;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class CircleIndicatorView extends YYView {
    private static final float n = 0.0f;
    private static final float o = 0.0f;
    private float f;
    private float g;
    private int h;
    private int i;
    private int j;
    private int k;
    private List<a> l;
    private Paint m;

    private static class a {
        private float a;
        private float b;

        private a() {
        }

        /* synthetic */ a(com.yy.weight.indicator.a r1) {
            this();
        }

        static /* bridge */ /* synthetic */ float a(a r0) {
            return r0.a;
        }

        static /* bridge */ /* synthetic */ float b(a r0) {
            return r0.b;
        }

        static /* bridge */ /* synthetic */ void c(a r0, float r1) {
            r0.a = r1;
        }

        static /* bridge */ /* synthetic */ void d(a r0, float r1) {
            r0.b = r1;
        }
    }

    static {
        n = w0.d(3.0f);
        o = w0.d(3.0f);
    }

    public CircleIndicatorView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public CircleIndicatorView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.f = n;
        this.g = o;
        this.h = -2565928;
        this.i = -16126;
        this.j = 4;
        b(r1, r2);
    }

    private void b(Context r3, AttributeSet r4) {
        TypedArray r5 = r3.obtainStyledAttributes(r4, new int[]{R.attr.indicatorColor, R.attr.indicatorDistance, R.attr.indicatorRadius, R.attr.indicatorSelectColor});
        this.f = r5.getDimension(2, n);
        this.g = r5.getDimension(1, o);
        this.h = r5.getColor(0, this.h);
        this.i = r5.getColor(3, this.i);
        r5.recycle();
        Paint r6 = new Paint();
        this.m = r6;
        r6.setAntiAlias(true);
        this.m.setDither(true);
        this.m.setStyle(Paint.Style.FILL);
        this.l = new ArrayList();
    }

    public int getCount() {
        return this.j;
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View
    protected void onDraw(Canvas r6) {
        super.onDraw(r6);
        int r0 = 0;
    L4:
        if (r0 >= this.l.size()) goto L10;
        a r1 = this.l.get(r0);
        float r2 = a.a(r1);
        float r3 = a.b(r1);
        if (this.k != r0) goto L8;
        Paint r4 = this.m;
        int r5 = this.i;
    L9:
        r4.setColor(r5);
        r6.drawCircle(r2, r3, this.f, this.m);
        r0 = r0 + 1;
        goto L4
    L8:
        r4 = this.m;
        r5 = this.h;
        goto L9
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    protected void onMeasure(int r5, int r6) {
        super.onMeasure(r5, r6);
        float r7 = this.f;
        int r8 = this.j;
        setMeasuredDimension((int) (((r8 * r7) * 2.0f) + (this.g * (r8 - 1))), ((int) r7) * 2);
        this.l.clear();
        float r9 = 0.0f;
        int r10 = 0;
    L4:
        if (r10 >= this.j) goto L10;
        a r0 = new a(null);
        if (r10 != 0) goto L8;
        r9 = this.f;
    L9:
        a.c(r0, r9);
        a.d(r0, getMeasuredHeight() / 2);
        this.l.add(r0);
        r10 = r10 + 1;
        goto L4
    L8:
        r9 = r9 + ((this.f * 2.0f) + this.g);
        goto L9
    }

    public void setCount(int r1) {
        this.j = r1;
        invalidate();
    }

    public void setPosition(int r1) {
        this.k = r1;
        requestLayout();
    }
}
