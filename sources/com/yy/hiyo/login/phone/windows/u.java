package com.yy.hiyo.login.phone.windows;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes8.dex */
public class u {
    private Runnable a;
    private Runnable b;
    private WeakReference<View> c;
    private long d;
    private Animator e;
    private float[] f;
    private int g;
    private int h;

    class a implements Runnable {
        final /* synthetic */ u a;

        a(u r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            u.a(this.a);
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ u a;

        b(u r1) {
            this.a = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator r3) {
            float r4 = ((Float) r3.getAnimatedValue()).floatValue();
            View r0 = (View) u.b(this.a).get();
            if (r0 != null) goto L5;
            return;
        L5:
            if (Float.isNaN(r4) == false) goto L7;
            return;
        L7:
            if (Float.isInfinite(r4) == true) goto L12;
            r0.setScaleX(r4);
            r0.setScaleY(r4);
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ u a;

        c(u r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u.c(this.a) <= 0) goto L6;
            u.e(this.a);
        L6:
            if (u.c(this.a) != (-1)) goto L8;
        L9:
            u.f(this.a);
            com.yy.base.taskexecutor.u.X(this, 2000);
            return;
        L8:
            if (u.d(this.a) <= u.c(this.a)) goto L9;
        }
    }

    class d implements Runnable {
        final /* synthetic */ u a;

        d(u r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            View r0 = (View) u.b(this.a).get();
            if (r0 == null) goto L6;
            r0.setScaleY(1.0f);
            r0.setScaleY(1.0f);
            return;
        }
    }

    private u(View r2, long r3) {
        this.f = new float[]{1.0f, 1.2f, 0.8f, 1.0f};
        this.g = -1;
        this.c = new WeakReference(r2);
        this.d = r3;
    }

    static /* synthetic */ void a(u r0) {
        r0.k();
    }

    static /* synthetic */ WeakReference b(u r0) {
        return r0.c;
    }

    static /* synthetic */ int c(u r0) {
        return r0.g;
    }

    static /* synthetic */ int d(u r0) {
        return r0.h;
    }

    static /* synthetic */ int e(u r2) {
        int r0 = r2.h;
        r2.h = r0 + 1;
        return r0;
    }

    static /* synthetic */ void f(u r0) {
        r0.m();
    }

    public static u g(View r3) {
        return new u(r3, 3000);
    }

    public static u h(View r1, long r2) {
        return new u(r1, r2);
    }

    private void k() {
        if (this.b != null) goto L5;
        this.b = new c(this);
    L5:
        com.yy.base.taskexecutor.u.Z(this.b);
        com.yy.base.taskexecutor.u.W(this.b);
    }

    private void m() {
        ValueAnimator r0 = com.yy.base.ani.h.ofFloat(this.f);
        com.yy.base.ani.a.c(r0, this.c.get(), "");
        r0.setInterpolator(new DecelerateInterpolator());
        r0.addUpdateListener(new b(this));
        r0.setDuration(800);
        r0.start();
        this.e = r0;
    }

    public u i(int r1) {
        if (r1 > 0) goto L4;
        r1 = -1;
    L4:
        this.g = r1;
        return this;
    }

    public u j(float... r1) {
        this.f = r1;
        return this;
    }

    public void l() {
        if (this.a != null) goto L5;
        this.a = new a(this);
    L5:
        n(true);
        com.yy.base.taskexecutor.u.X(this.a, this.d);
    }

    public void n(boolean r2) {
        com.yy.base.taskexecutor.u.Z(this.a);
        com.yy.base.taskexecutor.u.Z(this.b);
        View r0 = this.c.get();
        if (r0 == null) goto L5;
        r0.clearAnimation();
    L5:
        Animator r1 = this.e;
        if (r1 == null) goto L8;
        r1.cancel();
        this.e = null;
    L8:
        this.h = 0;
        if (r2 == false) goto L12;
        com.yy.base.taskexecutor.u.W(new d(this));
        return;
    }
}
