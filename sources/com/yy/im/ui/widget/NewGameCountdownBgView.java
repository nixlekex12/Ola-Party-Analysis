package com.yy.im.ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.im.base.t;

/* JADX INFO: loaded from: classes9.dex */
public class NewGameCountdownBgView extends YYView {
    private Paint f;
    private Paint g;
    private long h;
    private int i;
    private int j;
    private RectF k;
    private boolean l;
    private int m;
    private Runnable n;

    class a implements Runnable {
        final /* synthetic */ NewGameCountdownBgView a;

        a(NewGameCountdownBgView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (NewGameCountdownBgView.b(this.a) == true) goto L5;
            return;
        L5:
            this.a.postInvalidate();
            if (this.a.getProgress() >= NewGameCountdownBgView.c(this.a)) goto L10;
            this.a.postDelayed(this, 1000);
            return;
        }
    }

    public NewGameCountdownBgView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public NewGameCountdownBgView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.m = 1;
        this.n = new a(this);
        float r4 = r1.getResources().getDisplayMetrics().density;
        this.k = new RectF();
        this.j = (int) (18.0f * r4);
        this.i = (int) (r4 * 3.0f);
        Paint r5 = new Paint();
        this.f = r5;
        r5.setColor(2130706432);
        this.f.setAntiAlias(true);
        Paint r6 = new Paint();
        this.g = r6;
        r6.setColor(-1);
        this.g.setStyle(Paint.Style.STROKE);
        this.g.setStrokeWidth(this.i);
        this.g.setAntiAlias(true);
    }

    static /* synthetic */ boolean b(NewGameCountdownBgView r0) {
        return r0.l;
    }

    static /* synthetic */ int c(NewGameCountdownBgView r0) {
        return r0.getMax();
    }

    private int getMax() {
        return 30;
    }

    public void d(int r1, long r2) {
        this.m = r1;
        this.h = r2;
    }

    public void destroy() {
        this.l = false;
        removeCallbacks(this.n);
    }

    public void e() {
        this.l = true;
        removeCallbacks(this.n);
        post(this.n);
    }

    public void f() {
        this.l = false;
        removeCallbacks(this.n);
    }

    public int getProgress() {
        int r0 = this.m;
        if (r0 != 2) goto L8;
        long r1 = t.a();
    L6:
        return ((int) (r1 - this.h)) / 1000;
    L8:
        if (r0 != 1) goto L10;
        r1 = System.currentTimeMillis();
        goto L6
    L10:
        return 0;
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View
    protected void onDraw(Canvas r9) {
        super.onDraw(r9);
        r9.save();
        r9.translate(getPaddingLeft(), getPaddingTop());
        int r0 = this.j;
        r9.drawCircle(r0, r0, r0 - (this.i / 2), this.f);
        float r1 = ((getProgress() * 1.0f) / getMax()) * 360.0f;
        RectF r3 = this.k;
        int r2 = this.i;
        float r4 = r2 / 2;
        r3.top = r4;
        r3.left = r4;
        float r5 = (this.j * 2) - (r2 / 2);
        r3.bottom = r5;
        r3.right = r5;
        r9.drawArc(r3, r1 - 90.0f, 360.0f - r1, false, this.g);
        r9.restore();
    }

    @Override // android.view.View
    public void setBackgroundColor(int r2) {
        Paint r0 = this.f;
        if (r0 == null) goto L6;
        r0.setColor(r2);
        return;
    }
}
