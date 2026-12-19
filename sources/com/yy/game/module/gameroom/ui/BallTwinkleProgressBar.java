package com.yy.game.module.gameroom.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.ColorInt;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes5.dex */
public class BallTwinkleProgressBar extends YYView {
    private static final int t = 0;
    private static final int u = 0;
    private static final int v = 0;
    private int f;
    private int g;
    private Paint h;
    private long i;
    private e j;
    private e k;
    private e l;
    private float m;
    private float n;
    private AnimatorSet o;
    private Context p;
    private ValueAnimator q;
    private ValueAnimator r;
    private ValueAnimator s;

    class a implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ BallTwinkleProgressBar a;

        a(BallTwinkleProgressBar r1) {
            this.a = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator r3) {
            float r4 = ((Float) r3.getAnimatedValue()).floatValue();
            BallTwinkleProgressBar.b(this.a).c((int) (r4 * 255.0f));
            this.a.invalidate();
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ BallTwinkleProgressBar a;

        b(BallTwinkleProgressBar r1) {
            this.a = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator r3) {
            float r4 = ((Float) r3.getAnimatedValue()).floatValue();
            BallTwinkleProgressBar.c(this.a).c((int) (r4 * 255.0f));
            this.a.invalidate();
        }
    }

    class c implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ BallTwinkleProgressBar a;

        c(BallTwinkleProgressBar r1) {
            this.a = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator r3) {
            float r4 = ((Float) r3.getAnimatedValue()).floatValue();
            BallTwinkleProgressBar.d(this.a).c((int) (r4 * 255.0f));
            this.a.invalidate();
        }
    }

    class d extends AnimatorListenerAdapter {
        final /* synthetic */ BallTwinkleProgressBar a;

        d(BallTwinkleProgressBar r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r1) {
            super.onAnimationEnd(r1);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
            super.onAnimationRepeat(r1);
        }
    }

    public class e {
        private float a;
        private float b;
        private int c;
        private int d;
        final /* synthetic */ BallTwinkleProgressBar e;

        public e(BallTwinkleProgressBar r1) {
            this.e = r1;
        }

        public int a() {
            return this.d;
        }

        public float b() {
            return this.b;
        }

        public void c(int r1) {
            this.d = r1;
        }

        public void d(float r1) {
            this.b = r1;
        }

        public void e(int r1) {
            this.c = r1;
        }

        public void f(float r1) {
            this.a = r1;
        }
    }

    static {
        t = w0.d(4.0f);
        u = w0.d(10.0f);
        v = x0.b(R.color.white);
    }

    public BallTwinkleProgressBar(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public BallTwinkleProgressBar(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.f = u;
        this.g = t;
        this.i = 800;
        g(r4, r5);
        f(r3, r4);
    }

    static /* synthetic */ e b(BallTwinkleProgressBar r0) {
        return r0.j;
    }

    static /* synthetic */ e c(BallTwinkleProgressBar r0) {
        return r0.k;
    }

    static /* synthetic */ e d(BallTwinkleProgressBar r0) {
        return r0.l;
    }

    private void e() {
        ValueAnimator r1 = com.yy.base.ani.h.ofFloat(new float[]{0.2f, 0.5f, 1.0f, 0.5f, 0.2f});
        this.q = r1;
        r1.setRepeatCount(-1);
        this.q.addUpdateListener(new a(this));
        com.yy.base.ani.a.c(this.q, this, "");
        ValueAnimator r2 = com.yy.base.ani.h.ofFloat(new float[]{0.5f, 1.0f, 0.5f, 0.2f, 0.5f});
        this.r = r2;
        r2.setRepeatCount(-1);
        this.r.addUpdateListener(new b(this));
        com.yy.base.ani.a.c(this.r, this, "");
        ValueAnimator r0 = com.yy.base.ani.h.ofFloat(new float[]{1.0f, 0.5f, 0.2f, 0.5f, 1.0f});
        this.s = r0;
        r0.setRepeatCount(-1);
        this.s.addUpdateListener(new c(this));
        com.yy.base.ani.a.c(this.s, this, "");
        AnimatorSet r3 = com.yy.base.ani.f.a();
        this.o = r3;
        com.yy.base.ani.a.c(r3, this, "");
        this.o.addListener(new d(this));
        this.o.setDuration(800);
        com.yy.base.ani.a.c(this.o, this, "");
        this.o.playTogether(new Animator[]{this.q, this.r, this.s});
    }

    private void f(Context r2, AttributeSet r3) {
        this.p = r2;
        this.j = new e(this);
        this.k = new e(this);
        this.l = new e(this);
        e r4 = this.j;
        int r5 = v;
        r4.e(r5);
        this.k.e(r5);
        this.l.e(r5);
        this.j.f(this.g);
        this.k.f(this.g);
        this.l.f(this.g);
        this.j.c(51);
        this.k.c(51);
        this.l.c(51);
        Paint r6 = new Paint(1);
        this.h = r6;
        r6.setColor(r5);
        e();
    }

    @Override // android.view.View
    public void addOnLayoutChangeListener(View.OnLayoutChangeListener r1) {
        super.addOnLayoutChangeListener(r1);
    }

    public void g(AttributeSet r4, int r5) {
        TypedArray r6 = getContext().obtainStyledAttributes(r4, new int[]{R.attr.twiklemarge, R.attr.twikleradius}, r5, 0);
        this.f = r6.getDimensionPixelSize(0, u);
        this.g = r6.getDimensionPixelSize(1, t);
        r6.recycle();
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void h() {
        if (getVisibility() == 0) goto L6;
        return;
    L6:
        if (this.o.isRunning() == false) goto L8;
        return;
    L8:
        AnimatorSet r0 = this.o;
        if (r0 == null) goto L12;
        r0.start();
        return;
    }

    public void i() {
        AnimatorSet r0 = this.o;
        if (r0 == null) goto L5;
        r0.removeAllListeners();
        this.o.end();
    L5:
        ValueAnimator r1 = this.q;
        if (r1 == null) goto L8;
        r1.removeAllUpdateListeners();
    L8:
        ValueAnimator r2 = this.r;
        if (r2 == null) goto L11;
        r2.removeAllUpdateListeners();
    L11:
        ValueAnimator r3 = this.s;
        if (r3 == null) goto L15;
        r3.removeAllUpdateListeners();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i();
    }

    @Override // android.view.View
    protected void onDraw(Canvas r5) {
        float r0 = this.g;
        this.h.setAlpha(this.j.a());
        r5.drawCircle(this.j.b(), this.n, r0, this.h);
        this.h.setAlpha(this.k.a());
        r5.drawCircle(this.k.b(), this.n, r0, this.h);
        this.h.setAlpha(this.l.a());
        r5.drawCircle(this.l.b(), this.n, r0, this.h);
    }

    @Override // android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
    }

    @Override // android.view.View
    protected void onMeasure(int r3, int r4) {
        super.onMeasure(r3, r4);
        this.m = getWidth() / 2;
        this.n = getHeight() / 2;
        this.k.d(this.m);
        this.j.d(this.m - (this.f + (this.g * 2)));
        this.l.d(this.m + (this.f + (this.g * 2)));
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        float r5 = r1 / 2;
        this.m = r5;
        this.n = r2 / 2;
        this.k.d(r5);
        this.j.d(this.m - (this.f + (this.g * 2)));
        this.l.d(this.m + (this.f + (this.g * 2)));
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View r1, int r2) {
        super.onVisibilityChanged(r1, r2);
    }

    public void setDuration(long r2) {
        this.i = r2;
        AnimatorSet r0 = this.o;
        if (r0 == null) goto L6;
        r0.setDuration(r2);
        return;
    }

    public void setOneBallColor(@ColorInt int r2) {
        this.j.e(r2);
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, android.view.View
    public void setVisibility(int r2) {
        if (getVisibility() == r2) goto L6;
        super.setVisibility(r2);
        return;
    }

    public void setmTwoBallColor(@ColorInt int r2) {
        this.k.e(r2);
    }
}
