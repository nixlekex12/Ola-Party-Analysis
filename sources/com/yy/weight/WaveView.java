package com.yy.weight;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.yy.base.memoryrecycle.views.YYView;
import java.util.Iterator;
import java.util.Vector;

/* JADX INFO: loaded from: classes10.dex */
public class WaveView extends YYView {
    private float f;
    private float g;
    private float h;
    private long i;
    private int j;
    private float k;
    private boolean l;
    private boolean m;
    private long n;
    private Vector<b> o;
    private Interpolator p;
    private Paint q;
    private boolean r;
    private Runnable s;

    class a implements Runnable {
        final /* synthetic */ WaveView a;

        a(WaveView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (WaveView.g(this.a) == false) goto L9;
            WaveView.l(this.a);
            if (WaveView.h(this.a) == false) goto L7;
            WaveView r0 = this.a;
            r0.removeCallbacks(WaveView.c(r0));
            WaveView r1 = this.a;
            r1.postDelayed(WaveView.c(r1), WaveView.j(this.a) + 10);
            return;
        L7:
            WaveView r2 = this.a;
            r2.removeCallbacks(WaveView.c(r2));
            WaveView.k(this.a, false);
            return;
        }
    }

    private class b {
        private long a;
        final /* synthetic */ WaveView b;

        b(WaveView r3) {
            this.b = r3;
            this.a = System.currentTimeMillis();
        }

        static /* bridge */ /* synthetic */ long a(b r2) {
            return r2.a;
        }

        int b() {
            float r0 = (c() - WaveView.e(this.b)) / (WaveView.i(this.b) - WaveView.e(this.b));
            return (int) ((WaveView.b(this.b) * 255.0f) - ((WaveView.f(this.b).getInterpolation(r0) * 255.0f) * WaveView.b(this.b)));
        }

        float c() {
            return WaveView.e(this.b) + (WaveView.f(this.b).getInterpolation(((System.currentTimeMillis() - this.a) * 1.0f) / WaveView.d(this.b)) * (WaveView.i(this.b) - WaveView.e(this.b)));
        }
    }

    public WaveView(Context r3) {
        super(r3);
        this.h = 1.0f;
        this.i = 2000;
        this.j = 500;
        this.k = 1.0f;
        this.o = new Vector();
        this.p = new LinearInterpolator();
        this.q = new Paint(1);
        this.r = false;
        this.s = new a(this);
        m();
    }

    public WaveView(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.h = 1.0f;
        this.i = 2000;
        this.j = 500;
        this.k = 1.0f;
        this.o = new Vector();
        this.p = new LinearInterpolator();
        this.q = new Paint(1);
        this.r = false;
        this.s = new a(this);
        m();
    }

    static /* bridge */ /* synthetic */ float b(WaveView r0) {
        return r0.h;
    }

    static /* bridge */ /* synthetic */ Runnable c(WaveView r0) {
        return r0.s;
    }

    static /* bridge */ /* synthetic */ long d(WaveView r2) {
        return r2.i;
    }

    static /* bridge */ /* synthetic */ float e(WaveView r0) {
        return r0.f;
    }

    static /* bridge */ /* synthetic */ Interpolator f(WaveView r0) {
        return r0.p;
    }

    static /* bridge */ /* synthetic */ boolean g(WaveView r0) {
        return r0.m;
    }

    static /* bridge */ /* synthetic */ boolean h(WaveView r0) {
        return r0.r;
    }

    static /* bridge */ /* synthetic */ float i(WaveView r0) {
        return r0.g;
    }

    static /* bridge */ /* synthetic */ int j(WaveView r0) {
        return r0.j;
    }

    static /* bridge */ /* synthetic */ void k(WaveView r0, boolean r1) {
        r0.m = r1;
    }

    static /* bridge */ /* synthetic */ void l(WaveView r0) {
        r0.n();
    }

    private void m() {
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
    }

    private void n() {
        long r0 = System.currentTimeMillis();
        if ((r0 - this.n) >= this.j) goto L5;
        return;
    L5:
        this.o.add(new b(this));
        this.n = r0;
        invalidate();
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void o() {
        if (this.m == true) goto L6;
        this.m = true;
        post(this.s);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q();
    }

    @Override // android.view.View
    protected void onDraw(Canvas r9) {
        Iterator<b> r0 = this.o.iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        b r1 = r0.next();
        float r2 = r1.c();
        if ((System.currentTimeMillis() - b.a(r1)) < this.i) goto L7;
        r0.remove();
        goto L4
    L7:
        this.q.setAlpha(r1.b());
        r9.drawCircle(getWidth() >> 1, getHeight() >> 1, r2, this.q);
        goto L4
    L10:
        if (this.o.size() <= 0) goto L19;
        postInvalidateDelayed(16);
        return;
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        if (this.l == true) goto L6;
        this.g = (Math.min(r1, r2) * this.k) / 2.0f;
        return;
    }

    public void p() {
        this.m = false;
    }

    public void q() {
        this.m = false;
        this.o.clear();
        invalidate();
    }

    public void setAlphaPct(float r1) {
        this.h = r1;
    }

    public void setColor(int r2) {
        this.q.setColor(r2);
    }

    public void setDuration(long r1) {
        this.i = r1;
    }

    public void setInitialRadius(float r1) {
        this.f = r1;
    }

    public void setInterpolator(Interpolator r1) {
        this.p = r1;
        if (r1 != null) goto L6;
        this.p = new LinearInterpolator();
        return;
    }

    public void setLooping(boolean r1) {
        this.r = r1;
    }

    public void setMaxRadius(float r1) {
        this.g = r1;
        this.l = true;
    }

    public void setMaxRadiusRate(float r1) {
        this.k = r1;
    }

    public void setSpeed(int r1) {
        this.j = r1;
    }

    public void setStyle(Paint.Style r2) {
        this.q.setStyle(r2);
    }
}
