package com.yy.game.gamerecom.ui.v2.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes5.dex */
public class EatBeansLoadingView extends AbstractLoadingView {
    private Paint f;
    private Paint g;
    private float h;
    private float i;
    private float j;
    private float k;
    private float l;
    int m;
    private float n;
    private float o;
    private float p;
    private float q;

    public EatBeansLoadingView(Context r2) {
        super(r2);
        this.j = 5.0f;
        this.k = 40.0f;
        this.m = 5;
        this.n = 5.0f;
        this.o = 34.0f;
        this.p = 34.0f;
        this.q = 360.0f - (34.0f * 2.0f);
    }

    public EatBeansLoadingView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.j = 5.0f;
        this.k = 40.0f;
        this.m = 5;
        this.n = 5.0f;
        this.o = 34.0f;
        this.p = 34.0f;
        this.q = 360.0f - (34.0f * 2.0f);
    }

    public EatBeansLoadingView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.j = 5.0f;
        this.k = 40.0f;
        this.m = 5;
        this.n = 5.0f;
        this.o = 34.0f;
        this.p = 34.0f;
        this.q = 360.0f - (34.0f * 2.0f);
    }

    private void c() {
        Paint r0 = new Paint();
        this.f = r0;
        r0.setAntiAlias(true);
        this.f.setStyle(Paint.Style.FILL);
        this.f.setColor(-1);
        Paint r1 = new Paint();
        this.g = r1;
        r1.setAntiAlias(true);
        this.g.setStyle(Paint.Style.FILL);
        this.g.setColor(-16777216);
    }

    @Override // com.yy.game.gamerecom.ui.v2.widget.AbstractLoadingView
    protected void b() {
        c();
    }

    @Override // com.yy.game.gamerecom.ui.v2.widget.AbstractLoadingView, com.yy.base.memoryrecycle.views.YYView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View
    protected void onDraw(Canvas r9) {
        super.onDraw(r9);
        float r0 = (this.j + this.k) + this.l;
        float r1 = this.j + this.l;
        float r3 = this.i;
        float r5 = this.k;
        r9.drawArc(new RectF(r1, (r3 / 2.0f) - (r5 / 2.0f), r0, (r3 / 2.0f) + (r5 / 2.0f)), this.p, this.q, true, this.f);
        float r2 = this.j + this.l;
        float r4 = this.k;
        r9.drawCircle(r2 + (r4 / 2.0f), (this.i / 2.0f) - (r4 / 4.0f), this.n / 2.0f, this.g);
        int r6 = (int) ((((this.h - (this.j * 2.0f)) - this.k) / this.n) / 2.0f);
        int r7 = 0;
    L3:
        if (r7 >= r6) goto L8;
        float r8 = this.n;
        float r10 = (((r6 * r7) + (r8 / 2.0f)) + this.j) + this.k;
        if (r10 <= r0) goto L7;
        r9.drawCircle(r10, this.i / 2.0f, r8 / 2.0f, this.f);
    L7:
        r7 = r7 + 1;
        goto L3
    }

    @Override // android.view.View
    protected void onMeasure(int r1, int r2) {
        super.onMeasure(r1, r2);
        this.h = getMeasuredWidth();
        this.i = getMeasuredHeight();
    }

    public void setEyeColor(int r2) {
        this.g.setColor(r2);
        postInvalidate();
    }

    public void setViewColor(int r2) {
        this.f.setColor(r2);
        postInvalidate();
    }
}
