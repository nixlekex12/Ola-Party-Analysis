package com.handmark.pulltorefresh.library.internal;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.ColorInt;
import com.live.party.R;
import com.yy.base.ani.h;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.q1;
import com.yy.base.utils.w0;

/* JADX INFO: loaded from: classes3.dex */
public class BallRotationProgressBar extends YYView {
    private static final int A = 0;
    private static final int B = 0;
    private static final int y = 0;
    private static final int z = 0;
    private Paint f;
    private float g;
    private float h;
    private int i;
    private long j;
    private c k;
    private c l;
    private float m;
    private float n;
    private float o;
    private AnimatorSet p;
    private ValueAnimator q;
    private ValueAnimator r;
    private Context s;
    private boolean t;
    private boolean u;
    private int v;
    float w;
    private boolean x;

    class a implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ BallRotationProgressBar a;

        a(BallRotationProgressBar r1) {
            this.a = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator r3) {
            BallRotationProgressBar.d(this.a).c(BallRotationProgressBar.b(this.a) + (BallRotationProgressBar.c(this.a) * ((Float) r3.getAnimatedValue()).floatValue()));
            this.a.invalidate();
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ BallRotationProgressBar a;

        b(BallRotationProgressBar r1) {
            this.a = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator r3) {
            BallRotationProgressBar.e(this.a).c(BallRotationProgressBar.b(this.a) + (BallRotationProgressBar.c(this.a) * ((Float) r3.getAnimatedValue()).floatValue()));
        }
    }

    public class c {
        private float a;
        private float b;
        private int c;
        final /* synthetic */ BallRotationProgressBar d;

        public c(BallRotationProgressBar r1) {
            this.d = r1;
        }

        public float a() {
            return this.b;
        }

        public int b() {
            return this.c;
        }

        public void c(float r1) {
            this.b = r1;
        }

        public void d(int r1) {
            this.c = r1;
        }

        public void e(float r1) {
            this.a = r1;
        }
    }

    static {
        y = w0.d(5.0f);
        z = w0.d(15.0f);
        A = Color.parseColor("#cecece");
        B = Color.parseColor("#fac200");
    }

    public BallRotationProgressBar(Context r2) {
        this(r2, null);
    }

    public BallRotationProgressBar(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public BallRotationProgressBar(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        int r6 = y;
        this.g = r6;
        this.h = r6;
        this.i = z;
        this.j = 1000;
        g(r3, r4);
    }

    static /* synthetic */ float b(BallRotationProgressBar r0) {
        return r0.m;
    }

    static /* synthetic */ int c(BallRotationProgressBar r0) {
        return r0.i;
    }

    static /* synthetic */ c d(BallRotationProgressBar r0) {
        return r0.k;
    }

    static /* synthetic */ c e(BallRotationProgressBar r0) {
        return r0.l;
    }

    private void f() {
        if (this.q == null) goto L5;
        return;
    L5:
        ValueAnimator r1 = h.ofFloat(new float[]{-1.0f, 0.0f, 1.0f, 0.0f, -1.0f});
        this.q = r1;
        com.yy.base.ani.a.c(r1, this, "");
        this.q.setRepeatCount(-1);
        this.q.addUpdateListener(new a(this));
        ValueAnimator r0 = h.ofFloat(new float[]{1.0f, 0.0f, -1.0f, 0.0f, 1.0f});
        this.r = r0;
        com.yy.base.ani.a.c(r0, this, "");
        this.r.setRepeatCount(-1);
        this.r.addUpdateListener(new b(this));
    }

    private void g(Context r3, AttributeSet r4) {
        this.s = r3;
        TypedArray r5 = r3.obtainStyledAttributes(r4, new int[]{R.attr.brOnscroll, R.attr.brVibrator});
        this.k = new c(this);
        this.l = new c(this);
        this.k.d(A);
        this.l.d(B);
        c r6 = this.k;
        int r0 = y;
        r6.e(r0);
        this.l.e(r0);
        this.f = new Paint(1);
        if (r5.hasValue(0) == false) goto L6;
        this.u = r5.getBoolean(0, false);
    L6:
        if (r5.hasValue(1) == false) goto L8;
        this.t = r5.getBoolean(1, false);
    L8:
        f();
    }

    private void h() {
        if (this.p == null) goto L5;
        return;
    L5:
        AnimatorSet r0 = com.yy.base.ani.f.a();
        this.p = r0;
        com.yy.base.ani.a.c(r0, this, "");
        this.p.playTogether(new Animator[]{this.q, this.r});
        this.p.setDuration(this.j);
        this.p.setInterpolator(new DecelerateInterpolator());
        com.yy.base.ani.a.c(this.p, this, "");
    }

    private void l() {
        m.l("BallRotationProgressBar", "end!", new Object[0]);
        AnimatorSet r0 = this.p;
        if (r0 == null) goto L20;
        r0.removeAllListeners();
        if (this.p.isRunning() == false) goto L7;
    L8:
        this.p.end();
        this.p.cancel();
    L9:
        this.q.removeAllListeners();
        this.q.removeAllUpdateListeners();
        if (this.q.isRunning() == false) goto L12;
    L13:
        this.q.end();
        this.q.cancel();
    L14:
        this.r.removeAllListeners();
        this.r.removeAllUpdateListeners();
        if (this.r.isRunning() == false) goto L17;
    L18:
        this.r.end();
        this.r.cancel();
    L19:
        this.p = null;
        this.q = null;
        this.r = null;
        goto L20
    L17:
        if (this.r.isStarted() == false) goto L19;
    L12:
        if (this.q.isStarted() == false) goto L14;
    L7:
        if (this.p.isStarted() == false) goto L9;
    L20:
        this.k.c(this.m);
        this.l.c(this.m);
    }

    @Override // android.view.View
    public void addOnLayoutChangeListener(View.OnLayoutChangeListener r1) {
        super.addOnLayoutChangeListener(r1);
    }

    public float getMscrolly() {
        return this.o;
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void i() {
        if (getVisibility() == 0) goto L6;
        return;
    L6:
        if (isAttachToWindow() == true) goto L8;
        this.x = true;
    L8:
        AnimatorSet r0 = this.p;
        if (r0 != null) goto L11;
    L13:
        f();
        h();
        m.l("BallRotationProgressBar", "start!", new Object[0]);
        AnimatorSet r1 = this.p;
        if (r1 == null) goto L17;
        r1.start();
        return;
    L17:
        return;
    L11:
        if (r0.isRunning() == false) goto L13;
    }

    public void j() {
        if (this.t == false) goto L8;
        long[] r0 = {0, 15, 10, 15};
        if (q1.p(this.s) == null) goto L9;
        q1.p(this.s).vibrate(r0, -1);
        return;
    L9:
        return;
    }

    public void k() {
        this.x = false;
        l();
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.x == false) goto L6;
        i();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.p == null) goto L6;
        l();
        this.x = true;
        return;
    }

    @Override // android.view.View
    protected void onDraw(Canvas r7) {
        int r0 = y;
        float r1 = r0;
        if (this.u == false) goto L11;
        float r2 = this.o;
        float r3 = this.w;
        if (r2 <= r3) goto L10;
        int r4 = this.v;
        if (r2 < r4) goto L9;
        r1 = r0;
        goto L11
    L9:
        r1 = r1 * ((r2 - r3) / (r4 - r3));
        goto L11
    L10:
        r1 = 0.1f;
    L11:
        this.f.setColor(this.k.b());
        r7.drawCircle(this.k.a(), this.n, r1, this.f);
        this.f.setColor(this.l.b());
        r7.drawCircle(this.l.a(), this.n, r1, this.f);
    }

    @Override // android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
    }

    @Override // android.view.View
    protected void onMeasure(int r1, int r2) {
        super.onMeasure(r1, r2);
        this.m = getWidth() / 2;
        this.n = getHeight() / 2;
        this.k.c(this.m);
        this.l.c(this.m);
        this.w = (this.v - getBottom()) + this.n;
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        float r5 = r1 / 2;
        this.m = r5;
        this.n = r2 / 2;
        this.k.c(r5);
        this.l.c(this.m);
        this.w = (this.v - getBottom()) + this.n;
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View r1, int r2) {
        super.onVisibilityChanged(r1, r2);
    }

    public void setDistance(int r1) {
        this.i = r1;
    }

    public void setDuration(long r2) {
        this.j = r2;
        AnimatorSet r0 = this.p;
        if (r0 == null) goto L6;
        r0.setDuration(r2);
        return;
    }

    public void setIsVibrator(boolean r1) {
        this.t = r1;
    }

    public void setMaxRadius(float r1) {
        this.g = r1;
        f();
    }

    public void setMinRadius(float r1) {
        this.h = r1;
        f();
    }

    public void setMscrolly(float r2) {
        if (r2 >= 0.0f) goto L6;
        this.o = Math.abs(r2);
        invalidate();
        return;
    }

    public void setOneBallColor(@ColorInt int r2) {
        this.k.d(r2);
    }

    public void setRelase_durtion(int r1) {
        this.v = r1;
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, android.view.View
    public void setVisibility(int r2) {
        if (getVisibility() == r2) goto L6;
        super.setVisibility(r2);
        return;
    }

    public void setmTwoBallColor(@ColorInt int r2) {
        this.l.d(r2);
    }
}
