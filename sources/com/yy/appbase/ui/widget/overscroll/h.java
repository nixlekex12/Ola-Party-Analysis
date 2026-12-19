package com.yy.appbase.ui.widget.overscroll;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import com.inmobi.commons.core.configs.CrashConfig;

/* JADX INFO: loaded from: classes5.dex */
public abstract class h implements com.yy.appbase.ui.widget.overscroll.b, View.OnTouchListener {
    protected final f a;
    protected final com.yy.appbase.ui.widget.overscroll.c b;
    protected final d c;
    protected final g d;
    protected final b f;
    protected c g;
    protected com.yy.appbase.ui.widget.overscroll.d h;
    protected com.yy.appbase.ui.widget.overscroll.e i;
    protected int j;
    protected float k;

    protected static abstract class a {
        public Property<View, Float> a;
        public float b;
        public float c;

        protected a() {
        }

        protected abstract void a(View r1);
    }

    protected class b implements c, Animator.AnimatorListener, ValueAnimator.AnimatorUpdateListener {
        protected final Interpolator a;
        protected final float b;
        protected final float c;
        protected final a d;
        final /* synthetic */ h f;

        public b(h r2, float r3) {
            this.f = r2;
            this.a = new DecelerateInterpolator();
            this.b = r3;
            this.c = r3 * 2.0f;
            this.d = r2.b();
        }

        @Override // com.yy.appbase.ui.widget.overscroll.h.c
        public boolean a(MotionEvent r1) {
            return true;
        }

        @Override // com.yy.appbase.ui.widget.overscroll.h.c
        public void b(c r4) {
            h r0 = this.f;
            r0.h.a(r0, r4.c(), c());
            Animator r5 = e();
            r5.addListener(this);
            r5.start();
        }

        @Override // com.yy.appbase.ui.widget.overscroll.h.c
        public int c() {
            return 3;
        }

        @Override // com.yy.appbase.ui.widget.overscroll.h.c
        public boolean d(MotionEvent r1) {
            return true;
        }

        protected Animator e() {
            View r0 = this.f.b.getView();
            this.d.a(r0);
            h r1 = this.f;
            float r2 = r1.k;
            float r3 = 0.0f;
            if (r2 == 0.0f) goto L20;
            if (r2 >= 0.0f) goto L9;
            if (r1.a.c == true) goto L20;
        L9:
            if (r2 > 0.0f) goto L11;
        L13:
            float r4 = (-r2) / this.b;
            if (r4 < 0.0f) goto L17;
            r3 = r4;
        L17:
            float r5 = this.d.b + (((-r2) * r2) / this.c);
            ObjectAnimator r6 = g(r0, (int) r3, r5);
            ObjectAnimator r7 = f(r5);
            AnimatorSet r8 = com.yy.base.ani.f.a();
            com.yy.base.ani.a.c(r8, r0, "");
            r8.playSequentially(new Animator[]{r6, r7});
            return r8;
        L11:
            if (r1.a.c == true) goto L13;
        L20:
            return f(this.d.b);
        }

        protected ObjectAnimator f(float r6) {
            View r0 = this.f.b.getView();
            float r7 = Math.abs(r6);
            a r1 = this.d;
            float r8 = (r7 / r1.c) * 800.0f;
            ObjectAnimator r2 = com.yy.base.ani.g.a(r0, r1.a, new float[]{this.f.a.b});
            r2.setDuration(Math.max((int) r8, CrashConfig.DEFAULT_MAX_NO_OF_LINES));
            r2.setInterpolator(this.a);
            r2.addUpdateListener(this);
            return r2;
        }

        protected ObjectAnimator g(View r4, int r5, float r6) {
            ObjectAnimator r7 = com.yy.base.ani.g.a(r4, this.d.a, new float[]{r6});
            r7.setDuration(r5);
            r7.setInterpolator(this.a);
            r7.addUpdateListener(this);
            return r7;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            h r3 = this.f;
            r3.e(r3.c);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r1) {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator r4) {
            h r0 = this.f;
            r0.i.a(r0, 3, ((Float) r4.getAnimatedValue()).floatValue());
        }
    }

    protected interface c {
        boolean a(MotionEvent r1);

        void b(c r1);

        int c();

        boolean d(MotionEvent r1);
    }

    protected class d implements c {
        final e a;
        final /* synthetic */ h b;

        public d(h r1) {
            this.b = r1;
            this.a = r1.c();
        }

        @Override // com.yy.appbase.ui.widget.overscroll.h.c
        public boolean a(MotionEvent r1) {
            return false;
        }

        @Override // com.yy.appbase.ui.widget.overscroll.h.c
        public void b(c r4) {
            h r0 = this.b;
            r0.h.a(r0, r4.c(), c());
        }

        @Override // com.yy.appbase.ui.widget.overscroll.h.c
        public int c() {
            return 0;
        }

        @Override // com.yy.appbase.ui.widget.overscroll.h.c
        public boolean d(MotionEvent r5) {
            View r0 = this.b.b.getView();
            if (this.a.a(r0, r5) == true) goto L6;
            return false;
        L6:
            if (this.b.b.b() == false) goto L10;
            if (this.a.c == false) goto L10;
        L13:
            f r1 = this.b.a;
            r1.a = r5.getPointerId(0);
            h r2 = this.b;
            f r3 = r2.a;
            e r4 = this.a;
            r3.b = r4.a;
            r3.c = r4.c;
            r2.e(r2.d);
            return this.b.d.d(r5);
        L10:
            if (this.b.b.a() == true) goto L12;
        L15:
            return false;
        L12:
            if (this.a.c == true) goto L15;
            goto L13
        }
    }

    protected static abstract class e {
        public float a;
        public float b;
        public boolean c;

        protected e() {
        }

        protected abstract boolean a(View r1, MotionEvent r2);
    }

    protected static class f {
        protected int a;
        protected float b;
        protected boolean c;

        protected f() {
        }
    }

    protected class g implements c {
        protected final float a;
        protected final float b;
        final e c;
        int d;
        final /* synthetic */ h f;

        public g(h r1, float r2, float r3) {
            this.f = r1;
            this.c = r1.c();
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.ui.widget.overscroll.h.c
        public boolean a(MotionEvent r2) {
            h r3 = this.f;
            r3.e(r3.f);
            return false;
        }

        @Override // com.yy.appbase.ui.widget.overscroll.h.c
        public void b(c r4) {
            h r0 = this.f;
            if (r0.a.c == false) goto L5;
            int r1 = 1;
        L6:
            this.d = r1;
            r0.h.a(r0, r4.c(), c());
            return;
        L5:
            r1 = 2;
            goto L6
        }

        @Override // com.yy.appbase.ui.widget.overscroll.h.c
        public int c() {
            return this.d;
        }

        @Override // com.yy.appbase.ui.widget.overscroll.h.c
        public boolean d(MotionEvent r10) {
            if (this.f.a.a == r10.getPointerId(0)) goto L6;
            h r11 = this.f;
            r11.e(r11.f);
            return true;
        L6:
            View r0 = this.f.b.getView();
            if (this.c.a(r0, r10) == true) goto L9;
            return true;
        L9:
            e r2 = this.c;
            float r4 = r2.b;
            boolean r5 = r2.c;
            h r6 = this.f;
            if (r5 != r6.a.c) goto L12;
            float r7 = this.a;
        L13:
            float r8 = r4 / r7;
            float r3 = r2.a + r8;
            if (r6.j != (-1)) goto L16;
        L18:
            h r9 = this.f;
            f r12 = r9.a;
            boolean r13 = r12.c;
            if (r13 == true) goto L21;
        L24:
            if (r13 == true) goto L32;
            if (this.c.c == false) goto L32;
            if (r3 < r12.b) goto L32;
        L29:
            r9.g(r0, r12.b, r10);
            h r14 = this.f;
            r14.i.a(r14, this.d, 0.0f);
            h r15 = this.f;
            r15.e(r15.c);
            return true;
        L32:
            if (r0.getParent() == null) goto L34;
            r0.getParent().requestDisallowInterceptTouchEvent(true);
        L34:
            long r16 = r10.getEventTime() - r10.getHistoricalEventTime(0);
            if (r16 <= 0) goto L37;
            this.f.k = r8 / r16;
        L37:
            this.f.f(r0, r3);
            h r17 = this.f;
            r17.i.a(r17, this.d, r3);
            return true;
        L21:
            if (this.c.c == true) goto L24;
            if (r3 <= r12.b) goto L29;
        L16:
            if (Math.abs(r3) < (this.f.j + 10)) goto L18;
            return true;
        L12:
            r7 = this.b;
            goto L13
        }
    }

    public h(com.yy.appbase.ui.widget.overscroll.c r2, float r3, float r4, float r5) {
        this.a = new f();
        this.h = new com.yy.appbase.ui.widget.overscroll.f();
        this.i = new com.yy.appbase.ui.widget.overscroll.g();
        this.j = -1;
        this.b = r2;
        this.f = new b(this, r3);
        this.d = new g(this, r4, r5);
        d r6 = new d(this);
        this.c = r6;
        this.g = r6;
        a();
    }

    protected void a() {
        d().setOnTouchListener(this);
        d().setOverScrollMode(2);
    }

    protected abstract a b();

    protected abstract e c();

    public View d() {
        return this.b.getView();
    }

    protected void e(c r2) {
        c r0 = this.g;
        this.g = r2;
        r2.b(r0);
    }

    protected abstract void f(View r1, float r2);

    protected abstract void g(View r1, float r2, MotionEvent r3);

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View r2, MotionEvent r3) {
        int r4 = r3.getAction();
        if (r4 == 1) goto L13;
        if (r4 == 2) goto L11;
        if (r4 == 3) goto L13;
        return false;
    L11:
        return this.g.d(r3);
    L13:
        return this.g.a(r3);
    }
}
