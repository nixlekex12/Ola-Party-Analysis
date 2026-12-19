package com.yy.hiyo.user.profile.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.w0;

/* JADX INFO: loaded from: classes9.dex */
public class j implements AppBarLayout.OnOffsetChangedListener {
    private static final float u = 0.0f;
    private AppBarLayout a;
    private YYImageView b;
    private Context c;
    private boolean d;
    private int e;
    private float f;
    private float g;
    private float h;
    private float i;
    private ViewGroup j;
    private int k;
    private float l;
    private float m;
    private float n;
    private d o;
    private boolean p;
    private boolean q;
    private Animation r;
    private int s;
    private float t;

    class a extends c {
        final /* synthetic */ j b;

        a(j r2) {
            this.b = r2;
            super(r2, null);
        }

        @Override // com.yy.hiyo.user.profile.widget.j.c, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            super.onAnimationEnd(r2);
            j.e(this.b, 0.0f);
            j.f(this.b, false);
        }
    }

    class b extends c {
        final /* synthetic */ j b;

        b(j r2) {
            this.b = r2;
            super(r2, null);
        }

        @Override // com.yy.hiyo.user.profile.widget.j.c, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            super.onAnimationEnd(r2);
            j.g(this.b, false);
        }
    }

    private class c implements Animator.AnimatorListener {
        final /* synthetic */ j a;

        private c(j r1) {
            this.a = r1;
        }

        /* synthetic */ c(j r1, a r2) {
            this(r1);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r1) {
        }
    }

    public interface d {
        void refresh();
    }

    static {
        u = w0.d(40.0f);
    }

    public j(AppBarLayout r1, YYImageView r2, Context r3, ViewGroup r4) {
        this.a = r1;
        this.b = r2;
        this.j = r4;
        this.c = r3;
        k();
    }

    public static /* synthetic */ void a(j r0) {
        r0.o();
    }

    public static /* synthetic */ void b(j r0, ValueAnimator r1) {
        r0.n(r1);
    }

    public static /* synthetic */ void c(j r0) {
        r0.l();
    }

    public static /* synthetic */ void d(j r0, ValueAnimator r1) {
        r0.m(r1);
    }

    static /* synthetic */ float e(j r0, float r1) {
        r0.m = r1;
        return r1;
    }

    static /* synthetic */ boolean f(j r0, boolean r1) {
        r0.q = r1;
        return r1;
    }

    static /* synthetic */ boolean g(j r0, boolean r1) {
        r0.p = r1;
        return r1;
    }

    private void j() {
        YYImageView r0 = this.b;
        float r1 = this.n;
        float r4 = 0.0f;
        if (r1 >= 0.2d) goto L5;
        r1 = 0.0f;
    L5:
        r0.setScaleX(r1);
        YYImageView r2 = this.b;
        float r3 = this.n;
        if (r3 < 0.2d) goto L9;
        r4 = r3;
    L9:
        r2.setScaleY(r4);
        this.b.setRotation(this.t + (this.n * 180.0f));
        ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.d) this.b.getLayoutParams())).topMargin = (int) ((this.s - 30) + (this.n * 30.0f));
    }

    private void k() {
        this.e = ViewConfiguration.get(this.c).getScaledTouchSlop();
        this.a.addOnOffsetChangedListener(this);
        Animation r0 = AnimationUtils.loadAnimation(this.c, R.anim.rotate_anim);
        this.r = r0;
        r0.setInterpolator(new LinearInterpolator());
        this.b.post(new h(this));
        t();
    }

    private /* synthetic */ void l() {
        this.s = this.b.getTop();
        this.t = this.b.getRotation();
    }

    private /* synthetic */ void m(ValueAnimator r4) {
        float r5 = ((Float) r4.getAnimatedValue()).floatValue();
        if (this.q == false) goto L8;
        ViewGroup.LayoutParams r0 = this.j.getLayoutParams();
        float r1 = this.k;
        float r2 = this.m;
        r0.height = (int) ((r1 + r2) - (r2 * r5));
        this.j.requestLayout();
        if (this.p == true) goto L9;
        this.n *= 1.0f - r5;
        j();
        return;
    L9:
        return;
    }

    private /* synthetic */ void n(ValueAnimator r3) {
        this.n *= 1.0f - ((Float) r3.getAnimatedValue()).floatValue();
        this.t = this.b.getRotation();
        j();
    }

    private /* synthetic */ void o() {
        this.k = this.j.getHeight();
    }

    private void p() {
        ValueAnimator r0 = com.yy.base.ani.h.ofFloat(new float[]{0.0f, 1.0f});
        r0.setDuration(200);
        r0.addUpdateListener(new g(this));
        r0.addListener(new a(this));
        com.yy.base.ani.a.c(r0, this.j, "");
        r0.start();
    }

    private void q() {
        this.b.startAnimation(this.r);
    }

    private void r() {
        ValueAnimator r0 = com.yy.base.ani.h.ofFloat(new float[]{0.0f, 1.0f});
        r0.setDuration(200);
        r0.addUpdateListener(new i(this));
        r0.addListener(new b(this));
        com.yy.base.ani.a.c(r0, this.b, "");
        r0.start();
    }

    public boolean h(MotionEvent r8) {
        if (this.q == false) goto L5;
        return false;
    L5:
        if (this.p == true) goto L51;
        float r0 = r8.getRawX();
        float r1 = r8.getRawY();
        int r2 = r8.getAction();
        if (r2 == 0) goto L45;
        if (r2 != 1) goto L11;
        float r9 = this.m;
        if (r9 > 0.0f) goto L35;
    L47:
        this.h = r0;
        this.i = r1;
        return false;
    L35:
        if (this.q == true) goto L47;
        boolean r3 = this.p;
        if (r3 == true) goto L47;
        this.q = true;
        if (r9 < u) goto L42;
        if (r3 == true) goto L42;
        this.o.refresh();
        this.p = true;
        q();
    L42:
        p();
        return true;
    L11:
        if (r2 != 2) goto L47;
        if (this.d == false) goto L31;
        this.h = r0;
        this.i = r1;
        if ((Math.abs(this.i - this.g) - Math.abs(r0 - this.f)) > 0.0f) goto L18;
    L30:
        this.f = this.h;
        this.g = this.i;
        goto L47
    L18:
        if (this.l != 0.0f) goto L20;
        this.l = r8.getRawY();
    L20:
        float r10 = r8.getRawY() - this.l;
        if (r10 <= this.e) goto L30;
        this.m = r10 * 0.2f;
        this.j.getLayoutParams().height = (int) (this.k + this.m);
        this.j.requestLayout();
        float r11 = this.m;
        float r4 = u;
        if ((r11 / r4) <= 1.0d) goto L25;
        float r12 = 1.0f;
    L26:
        this.n = r12;
        if (this.p == true) goto L29;
        j();
    L29:
        return true;
    L25:
        r12 = r11 / r4;
        goto L26
    L31:
        this.l = 0.0f;
        goto L47
    L45:
        if (this.d == false) goto L47;
        this.f = r8.getRawX();
        this.g = r8.getRawY();
        this.l = r8.getRawY();
        goto L47
    L51:
        return false;
    }

    public void i() {
        if (this.p == false) goto L6;
        this.b.clearAnimation();
        r();
        return;
    }

    @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
    public void onOffsetChanged(AppBarLayout r1, int r2) {
        if (r2 < 0) goto L4;
        boolean r3 = true;
    L5:
        this.d = r3;
        return;
    L4:
        r3 = false;
        goto L5
    }

    public void s(d r1) {
        this.o = r1;
    }

    public void t() {
        this.j.post(new f(this));
    }
}
