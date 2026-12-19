package com.scwang.smartrefresh.layout;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.o0;
import androidx.core.view.p0;
import androidx.core.view.s0;
import androidx.core.view.t0;
import com.facebook.ads.AdError;
import com.live.party.R;
import com.scwang.smartrefresh.layout.constant.DimensionStatus;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.footer.BallPulseFooter;
import com.scwang.smartrefresh.layout.header.BezierRadarHeader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"RestrictedApi"})
public class SmartRefreshLayout extends ViewGroup implements com.scwang.smartrefresh.layout.api.i, s0, o0 {
    protected static boolean I0;
    protected static com.scwang.smartrefresh.layout.api.a J0;
    protected static com.scwang.smartrefresh.layout.api.b K0;
    protected boolean A;
    protected int A0;
    protected boolean B;
    protected boolean B0;
    protected boolean C;
    protected boolean C0;
    protected boolean D;
    protected boolean D0;
    protected boolean E;
    protected boolean E0;
    protected boolean F;
    protected MotionEvent F0;
    protected boolean G;
    protected Runnable G0;
    protected boolean H;
    protected ValueAnimator H0;
    protected boolean I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    protected boolean f850J;
    protected boolean K;
    protected boolean L;
    protected boolean M;
    protected boolean N;
    protected boolean O;
    protected boolean P;
    protected boolean Q;
    protected boolean R;
    protected boolean S;
    protected com.scwang.smartrefresh.layout.listener.d T;
    protected com.scwang.smartrefresh.layout.listener.b U;
    protected com.scwang.smartrefresh.layout.listener.c V;
    protected com.scwang.smartrefresh.layout.api.j W;
    protected int a;
    protected int a0;
    protected int b;
    protected boolean b0;
    protected int c;
    protected int[] c0;
    protected int d;
    protected p0 d0;
    protected t0 e0;
    protected int f;
    protected int f0;
    protected int g;
    protected DimensionStatus g0;
    protected int h;
    protected int h0;
    protected float i;
    protected DimensionStatus i0;
    protected float j;
    protected int j0;
    protected float k;
    protected int k0;
    protected float l;
    protected float l0;
    protected float m;
    protected float m0;
    protected char n;
    protected float n0;
    protected boolean o;
    protected float o0;
    protected boolean p;
    protected com.scwang.smartrefresh.layout.api.g p0;
    protected int q;
    protected com.scwang.smartrefresh.layout.api.g q0;
    protected int r;
    protected com.scwang.smartrefresh.layout.api.d r0;
    protected int s;
    protected Paint s0;
    protected int t;
    protected Handler t0;
    protected Scroller u;
    protected com.scwang.smartrefresh.layout.api.h u0;
    protected VelocityTracker v;
    protected List<com.scwang.smartrefresh.layout.util.a> v0;
    protected Interpolator w;
    protected RefreshState w0;
    protected int[] x;
    protected RefreshState x0;
    protected boolean y;
    protected long y0;
    protected boolean z;
    protected int z0;

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public int a;
        public SpinnerStyle b;

        public LayoutParams(int r1, int r2) {
            super(r1, r2);
        }

        public LayoutParams(Context r3, AttributeSet r4) {
            super(r3, r4);
            TypedArray r5 = r3.obtainStyledAttributes(r4, new int[]{R.attr.layout_srlBackgroundColor, R.attr.layout_srlSpinnerStyle});
            this.a = r5.getColor(0, this.a);
            if (r5.hasValue(1) == false) goto L5;
            this.b = SpinnerStyle.values()[r5.getInt(1, SpinnerStyle.Translate.ordinal())];
        L5:
            r5.recycle();
        }

        public LayoutParams(ViewGroup.LayoutParams r1) {
            super(r1);
        }
    }

    class a implements Runnable {
        final /* synthetic */ float a;
        final /* synthetic */ int b;
        final /* synthetic */ SmartRefreshLayout c;

        /* JADX INFO: renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$a$a, reason: collision with other inner class name */
        class C0606a implements ValueAnimator.AnimatorUpdateListener {
            final /* synthetic */ a a;

            C0606a(a r1) {
                this.a = r1;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator r3) {
                this.a.c.u0.h(((Integer) r3.getAnimatedValue()).intValue(), true);
            }
        }

        class b extends AnimatorListenerAdapter {
            final /* synthetic */ a a;

            b(a r1) {
                this.a = r1;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator r3) {
                SmartRefreshLayout r4 = this.a.c;
                r4.H0 = null;
                RefreshState r0 = r4.w0;
                RefreshState r1 = RefreshState.ReleaseToRefresh;
                if (r0 == r1) goto L5;
                r4.u0.d(r1);
            L5:
                this.a.c.H();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator r2) {
                SmartRefreshLayout r3 = this.a.c;
                r3.k = r3.getMeasuredWidth() / 2;
                this.a.c.u0.d(RefreshState.PullDownToRefresh);
            }
        }

        a(SmartRefreshLayout r1, float r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout r0 = this.c;
            r0.H0 = ValueAnimator.ofInt(new int[]{r0.b, (int) (r0.f0 * this.a)});
            this.c.H0.setDuration(this.b);
            this.c.H0.setInterpolator(new DecelerateInterpolator());
            this.c.H0.addUpdateListener(new C0606a(this));
            this.c.H0.addListener(new b(this));
            this.c.H0.start();
        }
    }

    class b implements Runnable {
        final /* synthetic */ float a;
        final /* synthetic */ int b;
        final /* synthetic */ SmartRefreshLayout c;

        class a implements ValueAnimator.AnimatorUpdateListener {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator r3) {
                this.a.c.u0.h(((Integer) r3.getAnimatedValue()).intValue(), true);
            }
        }

        /* JADX INFO: renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$b$b, reason: collision with other inner class name */
        class C0607b extends AnimatorListenerAdapter {
            final /* synthetic */ b a;

            C0607b(b r1) {
                this.a = r1;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator r3) {
                SmartRefreshLayout r4 = this.a.c;
                r4.H0 = null;
                RefreshState r0 = r4.w0;
                RefreshState r1 = RefreshState.ReleaseToLoad;
                if (r0 == r1) goto L5;
                r4.u0.d(r1);
            L5:
                SmartRefreshLayout r5 = this.a.c;
                if (r5.I == false) goto L8;
                r5.I = false;
                r5.H();
                this.a.c.I = true;
                return;
            L8:
                r5.H();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator r2) {
                SmartRefreshLayout r3 = this.a.c;
                r3.k = r3.getMeasuredWidth() / 2;
                this.a.c.u0.d(RefreshState.PullUpToLoad);
            }
        }

        b(SmartRefreshLayout r1, float r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout r0 = this.c;
            r0.H0 = ValueAnimator.ofInt(new int[]{r0.b, -((int) (r0.h0 * this.a))});
            this.c.H0.setDuration(this.b);
            this.c.H0.setInterpolator(new DecelerateInterpolator());
            this.c.H0.addUpdateListener(new a(this));
            this.c.H0.addListener(new C0607b(this));
            this.c.H0.start();
        }
    }

    static /* synthetic */ class c {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[RefreshState.values().length];
            a = r0;
            r0[RefreshState.None.ordinal()] = 1;     // Catch: NoSuchFieldError -> L21
        L60:
            a[RefreshState.PullDownToRefresh.ordinal()] = 2;     // Catch: NoSuchFieldError -> L22
        L44:
            a[RefreshState.PullUpToLoad.ordinal()] = 3;     // Catch: NoSuchFieldError -> L23
        L56:
            a[RefreshState.PullDownCanceled.ordinal()] = 4;     // Catch: NoSuchFieldError -> L24
        L62:
            a[RefreshState.PullUpCanceled.ordinal()] = 5;     // Catch: NoSuchFieldError -> L25
        L46:
            a[RefreshState.ReleaseToRefresh.ordinal()] = 6;     // Catch: NoSuchFieldError -> L26
        L50:
            a[RefreshState.ReleaseToLoad.ordinal()] = 7;     // Catch: NoSuchFieldError -> L27
        L70:
            a[RefreshState.ReleaseToTwoLevel.ordinal()] = 8;     // Catch: NoSuchFieldError -> L28
        L40:
            a[RefreshState.RefreshReleased.ordinal()] = 9;     // Catch: NoSuchFieldError -> L29
        L64:
            a[RefreshState.LoadReleased.ordinal()] = 10;     // Catch: NoSuchFieldError -> L30
        L66:
            a[RefreshState.Refreshing.ordinal()] = 11;     // Catch: NoSuchFieldError -> L31
        L52:
            a[RefreshState.Loading.ordinal()] = 12;     // Catch: NoSuchFieldError -> L32
        L58:
            a[RefreshState.RefreshFinish.ordinal()] = 13;     // Catch: NoSuchFieldError -> L33
        L42:
            a[RefreshState.LoadFinish.ordinal()] = 14;     // Catch: NoSuchFieldError -> L34
        L48:
            a[RefreshState.TwoLevelReleased.ordinal()] = 15;     // Catch: NoSuchFieldError -> L35
        L68:
            a[RefreshState.TwoLevelFinish.ordinal()] = 16;     // Catch: NoSuchFieldError -> L36
        L38:
            a[RefreshState.TwoLevel.ordinal()] = 17;     // Catch: NoSuchFieldError -> L37
            return;
        }
    }

    static class d implements com.scwang.smartrefresh.layout.api.a {
        d() {
        }

        @Override // com.scwang.smartrefresh.layout.api.a
        @NonNull
        public com.scwang.smartrefresh.layout.api.e a(@NonNull Context r1, @NonNull com.scwang.smartrefresh.layout.api.i r2) {
            return new BallPulseFooter(r1);
        }
    }

    static class e implements com.scwang.smartrefresh.layout.api.b {
        e() {
        }

        @Override // com.scwang.smartrefresh.layout.api.b
        @NonNull
        public com.scwang.smartrefresh.layout.api.f a(@NonNull Context r1, @NonNull com.scwang.smartrefresh.layout.api.i r2) {
            return new BezierRadarHeader(r1);
        }
    }

    class f implements Runnable {
        final /* synthetic */ SmartRefreshLayout a;

        f(SmartRefreshLayout r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            View r0 = this.a;
        L3:
            Object r1 = r0.getParent();
            if (r1 == null) goto L17;
            if ((r1 instanceof s0) == false) goto L11;
            SmartRefreshLayout r2 = this.a;
            if (((s0) r1).onStartNestedScroll(r2, r2, 2) == false) goto L11;
            this.a.setNestedScrollingEnabled(true);
            this.a.R = false;
            return;
        L11:
            if ((r1 instanceof View) == false) goto L18;
            r0 = (View) r1;
            goto L3
        L18:
            return;
        }
    }

    class g extends AnimatorListenerAdapter {
        final /* synthetic */ SmartRefreshLayout a;

        g(SmartRefreshLayout r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r1) {
            this.a.a0();
        }
    }

    class h extends AnimatorListenerAdapter {
        final /* synthetic */ SmartRefreshLayout a;

        h(SmartRefreshLayout r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r5) {
            this.a.y0 = System.currentTimeMillis();
            this.a.G(RefreshState.Refreshing);
            SmartRefreshLayout r6 = this.a;
            com.scwang.smartrefresh.layout.listener.d r0 = r6.T;
            if (r0 == null) goto L6;
            r0.v0(r6);
        L8:
            SmartRefreshLayout r7 = this.a;
            com.scwang.smartrefresh.layout.api.g r1 = r7.p0;
            if (r1 == null) goto L11;
            int r2 = r7.f0;
            r1.g(r7, r2, (int) (r7.l0 * r2));
        L11:
            SmartRefreshLayout r8 = this.a;
            com.scwang.smartrefresh.layout.listener.c r3 = r8.V;
            if (r3 != null) goto L14;
            return;
        L14:
            if ((r8.p0 instanceof com.scwang.smartrefresh.layout.api.f) == false) goto L18;
            r3.v0(r8);
            SmartRefreshLayout r9 = this.a;
            com.scwang.smartrefresh.layout.listener.c r4 = r9.V;
            com.scwang.smartrefresh.layout.api.f r10 = (com.scwang.smartrefresh.layout.api.f) r9.p0;
            int r11 = r9.f0;
            r4.x2(r10, r11, (int) (r9.l0 * r11));
            return;
        L18:
            return;
        L6:
            if (r6.V != null) goto L8;
            r6.x(3000);
            goto L8
        }
    }

    class i extends AnimatorListenerAdapter {
        final /* synthetic */ SmartRefreshLayout a;

        i(SmartRefreshLayout r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r1) {
            super.onAnimationEnd(r1);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r3) {
            SmartRefreshLayout r4 = this.a;
            r4.H0 = null;
            if (r4.b != 0) goto L9;
            RefreshState r0 = r4.w0;
            RefreshState r1 = RefreshState.None;
            if (r0 != r1) goto L7;
            return;
        L7:
            if (r0.isOpening == true) goto L14;
            r4.G(r1);
            return;
        L14:
            return;
        L9:
            RefreshState r2 = r4.w0;
            if (r2 == r4.x0) goto L16;
            r4.setViceState(r2);
            return;
        }
    }

    class j implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ SmartRefreshLayout a;

        j(SmartRefreshLayout r1) {
            this.a = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator r3) {
            this.a.u0.h(((Integer) r3.getAnimatedValue()).intValue(), false);
        }
    }

    class k implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ SmartRefreshLayout b;

        k(SmartRefreshLayout r1, boolean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout r0 = this.b;
            if (r0.w0 == RefreshState.Refreshing) goto L5;
            return;
        L5:
            if (r0.p0 != null) goto L7;
            return;
        L7:
            if (r0.r0 == null) goto L32;
            r0.G(RefreshState.RefreshFinish);
            SmartRefreshLayout r1 = this.b;
            int r2 = r1.p0.h(r1, this.a);
            SmartRefreshLayout r3 = this.b;
            com.scwang.smartrefresh.layout.listener.c r4 = r3.V;
            if (r4 == null) goto L14;
            com.scwang.smartrefresh.layout.api.g r5 = r3.p0;
            if ((r5 instanceof com.scwang.smartrefresh.layout.api.f) == false) goto L14;
            r4.g2((com.scwang.smartrefresh.layout.api.f) r5, this.a);
        L14:
            if (r2 >= Integer.MAX_VALUE) goto L33;
            SmartRefreshLayout r6 = this.b;
            if (r6.o == false) goto L18;
            r6.d = 0;
            r6.j = r6.l;
            r6.o = false;
            long r7 = System.currentTimeMillis();
            SmartRefreshLayout r12 = this.b;
            SmartRefreshLayout.g(r12, MotionEvent.obtain(r7, r7, 0, r12.k, (r12.j + r12.b) - (r12.a * 2), 0));
            SmartRefreshLayout r13 = this.b;
            SmartRefreshLayout.h(r13, MotionEvent.obtain(r7, r7, 2, r13.k, r13.j + r13.b, 0));
        L18:
            SmartRefreshLayout r8 = this.b;
            int r9 = r8.b;
            if (r9 <= 0) goto L26;
            ValueAnimator.AnimatorUpdateListener r10 = null;
            ValueAnimator r11 = r8.l(0, r2, r8.w, r8.g);
            SmartRefreshLayout r14 = this.b;
            if (r14.L == false) goto L23;
            r10 = r14.r0.d(r14.b);
        L23:
            if (r11 == null) goto L34;
            if (r10 == null) goto L35;
            r11.addUpdateListener(r10);
            return;
        L35:
            return;
        L34:
            return;
        L26:
            if (r9 >= 0) goto L28;
            r8.l(0, r2, r8.w, r8.g);
            return;
        L28:
            r8.u0.h(0, false);
            this.b.I();
            return;
        L33:
            return;
        }
    }

    class l implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ boolean b;
        final /* synthetic */ SmartRefreshLayout c;

        class a implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ l b;

            /* JADX INFO: renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$l$a$a, reason: collision with other inner class name */
            class C0608a extends AnimatorListenerAdapter {
                final /* synthetic */ a a;

                C0608a(a r1) {
                    this.a = r1;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator r1) {
                    super.onAnimationEnd(r1);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator r3) {
                    l r4 = this.a.b;
                    SmartRefreshLayout r0 = r4.c;
                    r0.D0 = false;
                    if (r4.b == false) goto L5;
                    r0.Q(true);
                L5:
                    SmartRefreshLayout r5 = this.a.b.c;
                    if (r5.w0 != RefreshState.LoadFinish) goto L9;
                    r5.G(RefreshState.None);
                    return;
                }
            }

            a(l r1, int r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                SmartRefreshLayout r0 = this.b.c;
                if (r0.K == true) goto L5;
            L7:
                ValueAnimator.AnimatorUpdateListener r1 = null;
            L8:
                if (r1 == null) goto L10;
                r1.onAnimationUpdate(ValueAnimator.ofInt(new int[]{0, 0}));
            L10:
                C0608a r2 = new C0608a(this);
                l r3 = this.b;
                SmartRefreshLayout r4 = r3.c;
                int r5 = r4.b;
                if (r5 <= 0) goto L13;
            L12:
                ValueAnimator r6 = r4.u0.a(0);
            L29:
                if (r6 == null) goto L31;
                r6.addListener(r2);
                return;
            L31:
                r2.onAnimationEnd(null);
                return;
            L13:
                if (r1 != null) goto L24;
                if (r5 == 0) goto L24;
                if (r3.b == false) goto L12;
                if (r4.E == false) goto L12;
                int r7 = r4.h0;
                if (r5 < (-r7)) goto L23;
                r4.G(RefreshState.None);
            L28:
                r6 = null;
                goto L29
            L23:
                r6 = r4.u0.a(-r7);
            L24:
                ValueAnimator r8 = r4.H0;
                if (r8 == null) goto L27;
                r8.cancel();
                this.b.c.H0 = null;
            L27:
                this.b.c.u0.h(0, false);
                this.b.c.I();
                goto L28
            L5:
                if (this.a >= 0) goto L7;
                r1 = r0.r0.d(r0.b);
                goto L8
            }
        }

        l(SmartRefreshLayout r1, boolean r2, boolean r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout r0 = this.c;
            boolean r3 = true;
            if (r0.w0 != RefreshState.Loading) goto L41;
            if (r0.q0 == null) goto L41;
            if (r0.r0 == null) goto L41;
            r0.G(RefreshState.LoadFinish);
            SmartRefreshLayout r1 = this.c;
            int r2 = r1.q0.h(r1, this.a);
            SmartRefreshLayout r4 = this.c;
            com.scwang.smartrefresh.layout.listener.c r5 = r4.V;
            if (r5 == null) goto L14;
            com.scwang.smartrefresh.layout.api.g r6 = r4.q0;
            if ((r6 instanceof com.scwang.smartrefresh.layout.api.e) == false) goto L14;
            r5.B((com.scwang.smartrefresh.layout.api.e) r6, this.a);
        L14:
            if (r2 < Integer.MAX_VALUE) goto L16;
            return;
        L16:
            if (this.b == false) goto L24;
            SmartRefreshLayout r7 = this.c;
            if (r7.E == false) goto L24;
            if (r7.b >= 0) goto L24;
            if (r7.r0.f() == false) goto L24;
        L25:
            SmartRefreshLayout r8 = this.c;
            int r9 = r8.b;
            if (r3 == false) goto L28;
            int r10 = Math.max(r9, -r8.h0);
        L29:
            int r11 = r9 - r10;
            SmartRefreshLayout r12 = this.c;
            if (r12.o == false) goto L33;
            r12.d = r12.b - r11;
            r12.j = r12.l;
            r12.o = false;
            long r13 = System.currentTimeMillis();
            SmartRefreshLayout r14 = this.c;
            float r15 = r11;
            SmartRefreshLayout.i(r14, MotionEvent.obtain(r13, r13, 0, r14.k, (r14.j + r15) + (r14.a * 2), 0));
            SmartRefreshLayout r16 = this.c;
            SmartRefreshLayout.j(r16, MotionEvent.obtain(r13, r13, 2, r16.k, r16.j + r15, 0));
        L35:
            SmartRefreshLayout r17 = this.c;
            a r18 = new a(this, r11);
            if (this.c.b >= 0) goto L38;
            long r19 = r2;
        L39:
            r17.postDelayed(r18, r19);
            return;
        L38:
            r19 = 0;
            goto L39
        L33:
            if (r12.a0 == 0) goto L35;
            r12.n = 'h';
            r12.a0 = 0;
            long r20 = System.currentTimeMillis();
            SmartRefreshLayout r21 = this.c;
            SmartRefreshLayout.k(r21, MotionEvent.obtain(r20, r20, 3, r21.k, r21.j + r11, 0));
            goto L35
        L28:
            r10 = 0;
        L24:
            r3 = false;
        L41:
            if (this.b == false) goto L46;
            r0.Q(true);
            return;
        }
    }

    protected class m implements Runnable {
        int a;
        int b;
        int c;
        long d;
        float f;
        float g;
        final /* synthetic */ SmartRefreshLayout h;

        m(SmartRefreshLayout r2, float r3, int r4) {
            this.h = r2;
            this.b = 10;
            this.g = r3;
            this.c = r4;
            this.d = AnimationUtils.currentAnimationTimeMillis();
            r2.postDelayed(this, this.b);
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout r0 = this.h;
            if (r0.G0 == this) goto L5;
            return;
        L5:
            if (r0.w0.isFinishing == false) goto L7;
            return;
        L7:
            if (Math.abs(r0.b) >= Math.abs(this.c)) goto L9;
            double r1 = this.g;
            double r2 = 0.949999988079071d;
        L13:
            int r4 = this.a + 1;
            this.a = r4;
            this.g = (float) (r1 * Math.pow(r2, r4));
            long r3 = AnimationUtils.currentAnimationTimeMillis();
            float r5 = this.g * (((r3 - this.d) * 1.0f) / 1000.0f);
            if (Math.abs(r5) < 1.0f) goto L16;
            this.d = r3;
            float r6 = this.f + r5;
            this.f = r6;
            this.h.F(r6);
            this.h.postDelayed(this, this.b);
            return;
        L16:
            SmartRefreshLayout r7 = this.h;
            r7.G0 = null;
            if (Math.abs(r7.b) < Math.abs(this.c)) goto L23;
            int r8 = Math.min(Math.max((int) com.scwang.smartrefresh.layout.util.b.c(Math.abs(this.h.b - this.c)), 30), 100) * 10;
            SmartRefreshLayout r9 = this.h;
            r9.l(this.c, 0, r9.w, r8);
            return;
        L23:
            return;
        L9:
            if (this.c == 0) goto L11;
            r1 = this.g;
            r2 = 0.44999998807907104d;
            goto L13
        L11:
            r1 = this.g;
            r2 = 0.8500000238418579d;
            goto L13
        }
    }

    protected class n implements Runnable {
        int a;
        int b;
        int c;
        float d;
        float f;
        long g;
        final /* synthetic */ SmartRefreshLayout h;

        n(SmartRefreshLayout r3, float r4) {
            this.h = r3;
            this.c = 10;
            this.f = 0.95f;
            this.g = AnimationUtils.currentAnimationTimeMillis();
            this.d = r4;
            this.a = r3.b;
        }

        public Runnable a() {
            SmartRefreshLayout r0 = this.h;
            RefreshState r1 = r0.w0;
            if (r1.isFinishing == false) goto L6;
            return null;
        L6:
            if (r0.b != 0) goto L8;
        L45:
            this.h.postDelayed(this, this.c);
            return this;
        L8:
            if (r1.isOpening == false) goto L10;
        L15:
            SmartRefreshLayout r2 = this.h;
            if (r2.w0 != RefreshState.Loading) goto L18;
        L23:
            SmartRefreshLayout r3 = this.h;
            if (r3.b < (-r3.h0)) goto L29;
        L25:
            SmartRefreshLayout r4 = this.h;
            if (r4.w0 != RefreshState.Refreshing) goto L45;
            if (r4.b <= r4.f0) goto L45;
        L29:
            int r5 = 0;
            int r6 = this.h.b;
            float r7 = this.d;
            int r8 = r6;
        L31:
            if ((r6 * r8) <= 0) goto L45;
            r5 = r5 + 1;
            r7 = (float) (((double) r7) * Math.pow(this.f, r5));
            float r9 = ((this.c * 1.0f) / 1000.0f) * r7;
            if (Math.abs(r9) < 1.0f) goto L34;
            r8 = (int) (r8 + r9);
            goto L31
        L34:
            SmartRefreshLayout r10 = this.h;
            RefreshState r11 = r10.w0;
            if (r11.isOpening == false) goto L43;
            RefreshState r12 = RefreshState.Refreshing;
            if (r11 == r12) goto L39;
        L40:
            if (r11 == r12) goto L45;
            if (r8 >= (-r10.h0)) goto L45;
        L39:
            if (r8 <= r10.f0) goto L40;
        L43:
            return null;
        L18:
            if (r2.P == false) goto L25;
            if (r2.E == false) goto L25;
            if (r2.f() == false) goto L25;
        L10:
            if (r0.P == false) goto L29;
            if (r0.E == false) goto L29;
            if (r0.f() == false) goto L29;
            goto L15
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout r0 = this.h;
            if (r0.G0 == this) goto L5;
            return;
        L5:
            if (r0.w0.isFinishing == true) goto L19;
            double r1 = this.d;
            double r2 = this.f;
            int r4 = this.b + 1;
            this.b = r4;
            this.d = (float) (r1 * Math.pow(r2, r4));
            long r3 = AnimationUtils.currentAnimationTimeMillis();
            float r5 = this.d * (((r3 - this.g) * 1.0f) / 1000.0f);
            if (Math.abs(r5) <= 1.0f) goto L16;
            this.g = r3;
            int r6 = (int) (this.a + r5);
            this.a = r6;
            SmartRefreshLayout r7 = this.h;
            if ((r7.b * r6) <= 0) goto L11;
            r7.u0.h(r6, true);
            this.h.postDelayed(this, this.c);
            return;
        L11:
            r7.G0 = null;
            r7.u0.h(0, true);
            com.scwang.smartrefresh.layout.util.e.a(this.h.r0.h(), (int) (-this.d));
            SmartRefreshLayout r8 = this.h;
            if (r8.D0 == true) goto L14;
            return;
        L14:
            if (r5 <= 0.0f) goto L22;
            r8.D0 = false;
            return;
        L22:
            return;
        L16:
            this.h.G0 = null;
            return;
        }
    }

    public class o implements com.scwang.smartrefresh.layout.api.h {
        final /* synthetic */ SmartRefreshLayout a;

        class a extends AnimatorListenerAdapter {
            final /* synthetic */ o a;

            a(o r1) {
                this.a = r1;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator r2) {
                this.a.a.u0.d(RefreshState.TwoLevel);
            }
        }

        public o(SmartRefreshLayout r1) {
            this.a = r1;
        }

        @Override // com.scwang.smartrefresh.layout.api.h
        public ValueAnimator a(int r5) {
            SmartRefreshLayout r0 = this.a;
            return r0.l(r5, 0, r0.w, r0.g);
        }

        @Override // com.scwang.smartrefresh.layout.api.h
        @NonNull
        public com.scwang.smartrefresh.layout.api.i b() {
            return this.a;
        }

        @Override // com.scwang.smartrefresh.layout.api.h
        public com.scwang.smartrefresh.layout.api.h c(com.scwang.smartrefresh.layout.api.g r3, int r4) {
            SmartRefreshLayout r0 = this.a;
            if (r0.s0 != null) goto L6;
            if (r4 == 0) goto L6;
            r0.s0 = new Paint();
        L6:
            com.scwang.smartrefresh.layout.api.g r1 = this.a.p0;
            if (r1 != null) goto L9;
        L11:
            com.scwang.smartrefresh.layout.api.g r2 = this.a.q0;
            if (r2 != null) goto L14;
        L16:
            return this;
        L14:
            if (r2.getView() != r3.getView()) goto L16;
            this.a.A0 = r4;
            goto L16
        L9:
            if (r1.getView() != r3.getView()) goto L11;
            this.a.z0 = r4;
            goto L16
        }

        @Override // com.scwang.smartrefresh.layout.api.h
        public com.scwang.smartrefresh.layout.api.h d(@NonNull RefreshState r3) {
            switch(c.a[r3.ordinal()]) {
                case 1: goto L89;
                case 2: goto L82;
                case 3: goto L71;
                case 4: goto L63;
                case 5: goto L54;
                case 6: goto L47;
                case 7: goto L36;
                case 8: goto L29;
                case 9: goto L23;
                case 10: goto L17;
                case 11: goto L16;
                case 12: goto L15;
                case 13: goto L12;
                case 14: goto L9;
                case 15: goto L7;
                case 16: goto L6;
                case 17: goto L5;
                default: goto L98;
            };
        L5:
            SmartRefreshLayout r4 = this.a;
            RefreshState r0 = RefreshState.TwoLevel;
        L8:
            r4.G(r0);
            return null;
        L6:
            r4 = this.a;
            r0 = RefreshState.TwoLevelFinish;
            goto L8
        L7:
            r4 = this.a;
            r0 = RefreshState.TwoLevelReleased;
            goto L8
        L9:
            r4 = this.a;
            if (r4.w0 != RefreshState.Loading) goto L93;
            r0 = RefreshState.LoadFinish;
            goto L8
        L93:
            return null;
        L12:
            r4 = this.a;
            if (r4.w0 != RefreshState.Refreshing) goto L94;
            r0 = RefreshState.RefreshFinish;
            goto L8
        L94:
            return null;
        L15:
            this.a.b0();
            return null;
        L16:
            this.a.c0();
            return null;
        L17:
            SmartRefreshLayout r5 = this.a;
            if (r5.w0.isOpening == false) goto L20;
        L22:
            SmartRefreshLayout r6 = this.a;
            RefreshState r1 = RefreshState.LoadReleased;
        L88:
            r6.setViceState(r1);
            return null;
        L20:
            if (r5.f() == false) goto L22;
            r4 = this.a;
            r0 = RefreshState.LoadReleased;
            goto L8
        L23:
            SmartRefreshLayout r7 = this.a;
            if (r7.w0.isOpening == false) goto L26;
        L28:
            r6 = this.a;
            r1 = RefreshState.RefreshReleased;
            goto L88
        L26:
            if (r7.E() == false) goto L28;
            r4 = this.a;
            r0 = RefreshState.RefreshReleased;
            goto L8
        L29:
            SmartRefreshLayout r8 = this.a;
            if (r8.w0.isOpening == false) goto L32;
        L34:
            r6 = this.a;
            r1 = RefreshState.ReleaseToTwoLevel;
            goto L88
        L32:
            if (r8.E() == false) goto L34;
            r4 = this.a;
            r0 = RefreshState.ReleaseToTwoLevel;
            goto L8
        L47:
            SmartRefreshLayout r9 = this.a;
            if (r9.w0.isOpening == false) goto L50;
        L52:
            r6 = this.a;
            r1 = RefreshState.ReleaseToRefresh;
            goto L88
        L50:
            if (r9.E() == false) goto L52;
            r4 = this.a;
            r0 = RefreshState.ReleaseToRefresh;
            goto L8
        L63:
            SmartRefreshLayout r10 = this.a;
            if (r10.w0.isOpening == false) goto L66;
        L69:
            r6 = this.a;
            r1 = RefreshState.PullDownCanceled;
            goto L88
        L66:
            if (r10.E() == false) goto L69;
            SmartRefreshLayout r11 = this.a;
            RefreshState r2 = RefreshState.PullDownCanceled;
        L68:
            r11.G(r2);
            goto L89
        L82:
            SmartRefreshLayout r12 = this.a;
            if (r12.w0.isOpening == false) goto L85;
        L87:
            r6 = this.a;
            r1 = RefreshState.PullDownToRefresh;
            goto L88
        L85:
            if (r12.E() == false) goto L87;
            r4 = this.a;
            r0 = RefreshState.PullDownToRefresh;
        L89:
            this.a.I();
            return null;
        L98:
            return null;
        L36:
            if (this.a.f() == false) goto L46;
            r4 = this.a;
            RefreshState r13 = r4.w0;
            if (r13.isOpening == true) goto L46;
            if (r13.isFinishing == true) goto L46;
            if (r4.P == true) goto L44;
        L45:
            r0 = RefreshState.ReleaseToLoad;
            goto L8
        L44:
            if (r4.E == false) goto L45;
        L46:
            r6 = this.a;
            r1 = RefreshState.ReleaseToLoad;
            goto L88
        L54:
            if (this.a.f() == false) goto L62;
            r11 = this.a;
            if (r11.w0.isOpening == true) goto L62;
            if (r11.P == true) goto L60;
        L61:
            r2 = RefreshState.PullUpCanceled;
            goto L68
        L60:
            if (r11.E == false) goto L61;
        L62:
            r6 = this.a;
            r1 = RefreshState.PullUpCanceled;
            goto L88
        L71:
            if (this.a.f() == false) goto L81;
            r4 = this.a;
            RefreshState r14 = r4.w0;
            if (r14.isOpening == true) goto L81;
            if (r14.isFinishing == true) goto L81;
            if (r4.P == true) goto L79;
        L80:
            r0 = RefreshState.PullUpToLoad;
            goto L8
        L79:
            if (r4.E == false) goto L80;
        L81:
            r6 = this.a;
            r1 = RefreshState.PullUpToLoad;
            goto L88
        }

        @Override // com.scwang.smartrefresh.layout.api.h
        public com.scwang.smartrefresh.layout.api.h e() {
            SmartRefreshLayout r0 = this.a;
            if (r0.w0 != RefreshState.TwoLevel) goto L8;
            r0.u0.d(RefreshState.TwoLevelFinish);
            if (this.a.b != 0) goto L7;
            h(0, false);
            this.a.G(RefreshState.None);
            goto L8
        L7:
            a(0).setDuration(this.a.f);
        L8:
            return this;
        }

        @Override // com.scwang.smartrefresh.layout.api.h
        public com.scwang.smartrefresh.layout.api.h f(int r2) {
            this.a.f = r2;
            return this;
        }

        @Override // com.scwang.smartrefresh.layout.api.h
        public com.scwang.smartrefresh.layout.api.h g(boolean r4) {
            if (r4 == false) goto L10;
            a r5 = new a(this);
            ValueAnimator r0 = a(this.a.getMeasuredHeight());
            if (r0 == null) goto L8;
            SmartRefreshLayout r1 = this.a;
            if (r0 != r1.H0) goto L8;
            r0.setDuration(r1.f);
            r0.addListener(r5);
        L12:
            return this;
        L8:
            r5.onAnimationEnd(null);
            goto L12
        L10:
            if (a(0) != null) goto L12;
            this.a.G(RefreshState.None);
            goto L12
        }

        @Override // com.scwang.smartrefresh.layout.api.h
        public com.scwang.smartrefresh.layout.api.h h(int r19, boolean r20) {
            SmartRefreshLayout r2 = this.a;
            if (r2.b != r19) goto L13;
            com.scwang.smartrefresh.layout.api.g r3 = r2.p0;
            if (r3 != null) goto L7;
        L8:
            com.scwang.smartrefresh.layout.api.g r4 = this.a.q0;
            if (r4 != null) goto L11;
        L12:
            return this;
        L11:
            if (r4.e() == true) goto L13;
        L7:
            if (r3.e() == false) goto L8;
        L13:
            SmartRefreshLayout r9 = this.a;
            int r10 = r9.b;
            r9.b = r19;
            if (r20 == true) goto L16;
        L34:
            SmartRefreshLayout r5 = this.a;
            int r11 = 1;
            if (r5.r0 == null) goto L94;
            Integer r6 = null;
            if (r19 < 0) goto L48;
            com.scwang.smartrefresh.layout.api.g r7 = r5.p0;
            if (r7 == null) goto L48;
            if (r5.C == false) goto L43;
        L47:
            r6 = Integer.valueOf(r19);
            goto L48
        L43:
            if (r7.getSpinnerStyle() == SpinnerStyle.FixedBehind) goto L47;
            if (r10 >= 0) goto L48;
            r6 = 0;
        L48:
            if (r19 > 0) goto L59;
            SmartRefreshLayout r8 = this.a;
            com.scwang.smartrefresh.layout.api.g r12 = r8.q0;
            if (r12 == null) goto L59;
            if (r8.D == false) goto L54;
        L58:
            r6 = Integer.valueOf(r19);
            goto L59
        L54:
            if (r12.getSpinnerStyle() == SpinnerStyle.FixedBehind) goto L58;
            if (r10 <= 0) goto L59;
            r6 = 0;
        L59:
            if (r6 == null) goto L94;
            this.a.r0.g(r6.intValue());
            SmartRefreshLayout r13 = this.a;
            if (r13.A == true) goto L63;
        L65:
            boolean r14 = false;
        L66:
            if (r14 == false) goto L68;
        L71:
            boolean r15 = true;
        L72:
            SmartRefreshLayout r16 = this.a;
            if (r16.B == true) goto L75;
        L77:
            boolean r17 = false;
        L78:
            if (r17 == false) goto L80;
        L83:
            boolean r18 = true;
        L84:
            if (r15 == true) goto L86;
        L88:
            if (r18 == false) goto L94;
            if (r6.intValue() <= 0) goto L92;
            if (r10 >= 0) goto L94;
        L92:
            r9.invalidate();
            goto L94
        L86:
            if (r6.intValue() >= 0) goto L92;
            if (r10 > 0) goto L92;
        L80:
            if (this.a.A0 != 0) goto L83;
            r18 = false;
            goto L84
        L75:
            if (r16.q0.getSpinnerStyle() != SpinnerStyle.FixedBehind) goto L77;
            r17 = true;
            goto L78
        L68:
            if (this.a.z0 != 0) goto L71;
            r15 = false;
            goto L72
        L63:
            if (r13.p0.getSpinnerStyle() != SpinnerStyle.FixedBehind) goto L65;
            r14 = true;
        L94:
            if (r19 >= 0) goto L97;
            if (r10 > 0) goto L97;
        L138:
            if (r19 <= 0) goto L141;
            if (r10 < 0) goto L141;
        L179:
            return this;
        L141:
            if (this.a.q0 == null) goto L179;
            int r21 = -Math.min(r19, 0);
            SmartRefreshLayout r1 = this.a;
            int r110 = r1.h0;
            int r111 = (int) (r110 * r1.m0);
            float r22 = r21 * 1.0f;
            if (r110 != 0) goto L145;
            int r23 = 1;
        L146:
            float r112 = r22 / r23;
            if (r1.f() == false) goto L149;
        L151:
            SmartRefreshLayout r24 = this.a;
            if (r10 != r24.b) goto L154;
        L161:
            if (r20 == true) goto L163;
        L172:
            SmartRefreshLayout r25 = this.a;
            if (r10 == r25.b) goto L179;
            com.scwang.smartrefresh.layout.listener.c r26 = r25.V;
            if (r26 == null) goto L179;
            com.scwang.smartrefresh.layout.api.g r27 = r25.q0;
            if ((r27 instanceof com.scwang.smartrefresh.layout.api.e) == false) goto L179;
            r26.O2((com.scwang.smartrefresh.layout.api.e) r27, r20, r112, r21, r110, r111);
            goto L179
        L163:
            if (this.a.q0.e() == false) goto L169;
            int r28 = (int) this.a.k;
            int r29 = r9.getWidth();
            SmartRefreshLayout r30 = this.a;
            float r31 = r30.k;
            if (r29 == 0) goto L168;
            r11 = r29;
        L168:
            r30.q0.c(r31 / r11, r28, r29);
            SmartRefreshLayout r32 = this.a;
        L171:
            r32.q0.k(true, r112, r21, r110, r111);
            goto L172
        L169:
            r32 = this.a;
            if (r10 == r32.b) goto L172;
        L154:
            if (r24.q0.getSpinnerStyle() != SpinnerStyle.Translate) goto L157;
            this.a.q0.getView().setTranslationY(this.a.b);
        L159:
            if (r20 == true) goto L161;
            this.a.q0.k(false, r112, r21, r110, r111);
            goto L161
        L157:
            if (this.a.q0.getSpinnerStyle() != SpinnerStyle.Scale) goto L159;
            this.a.q0.getView().requestLayout();
            goto L159
        L149:
            if (this.a.w0 != RefreshState.LoadFinish) goto L172;
            if (r20 == true) goto L172;
        L145:
            r23 = r110;
        L97:
            if (this.a.p0 == null) goto L138;
            int r113 = Math.max(r19, 0);
            SmartRefreshLayout r33 = this.a;
            int r114 = r33.f0;
            int r34 = (int) (r114 * r33.l0);
            float r35 = r113 * 1.0f;
            if (r114 != 0) goto L101;
            int r36 = 1;
        L102:
            float r115 = r35 / r36;
            if (r33.E() == false) goto L105;
        L109:
            SmartRefreshLayout r37 = this.a;
            if (r10 == r37.b) goto L120;
            if (r37.p0.getSpinnerStyle() != SpinnerStyle.Translate) goto L115;
            this.a.p0.getView().setTranslationY(this.a.b);
        L117:
            if (r20 == true) goto L120;
            this.a.p0.k(false, r115, r113, r114, r34);
            goto L120
        L115:
            if (this.a.p0.getSpinnerStyle() != SpinnerStyle.Scale) goto L117;
            this.a.p0.getView().requestLayout();
        L120:
            if (r20 == true) goto L122;
        L131:
            SmartRefreshLayout r38 = this.a;
            if (r10 == r38.b) goto L138;
            com.scwang.smartrefresh.layout.listener.c r39 = r38.V;
            if (r39 == null) goto L138;
            com.scwang.smartrefresh.layout.api.g r40 = r38.p0;
            if ((r40 instanceof com.scwang.smartrefresh.layout.api.f) == false) goto L138;
            r39.V((com.scwang.smartrefresh.layout.api.f) r40, r20, r115, r113, r114, r34);
            goto L138
        L122:
            if (this.a.p0.e() == false) goto L128;
            int r41 = (int) this.a.k;
            int r42 = r9.getWidth();
            SmartRefreshLayout r43 = this.a;
            float r44 = r43.k;
            if (r42 != 0) goto L126;
            int r45 = 1;
        L127:
            r43.p0.c(r44 / r45, r41, r42);
            SmartRefreshLayout r46 = this.a;
        L130:
            r46.p0.k(true, r115, r113, r114, r34);
            goto L131
        L126:
            r45 = r42;
            goto L127
        L128:
            r46 = this.a;
            if (r10 == r46.b) goto L131;
        L105:
            if (this.a.w0 != RefreshState.RefreshFinish) goto L108;
            if (r20 == false) goto L109;
        L108:
            r34 = r34;
            goto L131
        L101:
            r36 = r114;
            goto L102
        L16:
            if (r9.x0.isDragging == false) goto L34;
            if (r19 <= (r9.f0 * r9.n0)) goto L24;
            if (r9.w0 == RefreshState.ReleaseToTwoLevel) goto L34;
            com.scwang.smartrefresh.layout.api.h r47 = r9.u0;
            RefreshState r48 = RefreshState.ReleaseToRefresh;
        L22:
            r47.d(r48);
            goto L34
        L24:
            if ((-r19) > (r9.h0 * r9.o0)) goto L26;
        L28:
            if (r19 < 0) goto L30;
        L32:
            if (r19 <= 0) goto L34;
            r47 = r9.u0;
            r48 = RefreshState.PullDownToRefresh;
            goto L22
        L30:
            if (r9.P == true) goto L32;
            r47 = r9.u0;
            r48 = RefreshState.PullUpToLoad;
            goto L22
        L26:
            if (r9.P == true) goto L28;
            r47 = r9.u0;
            r48 = RefreshState.ReleaseToLoad;
            goto L22
        }

        @Override // com.scwang.smartrefresh.layout.api.h
        public com.scwang.smartrefresh.layout.api.h i(@NonNull com.scwang.smartrefresh.layout.api.g r3, boolean r4) {
            com.scwang.smartrefresh.layout.api.g r0 = this.a.p0;
            if (r0 != null) goto L5;
        L7:
            com.scwang.smartrefresh.layout.api.g r1 = this.a.q0;
            if (r1 != null) goto L10;
        L12:
            return this;
        L10:
            if (r1.getView() != r3.getView()) goto L12;
            this.a.C0 = r4;
            goto L12
        L5:
            if (r0.getView() != r3.getView()) goto L7;
            this.a.B0 = r4;
            goto L12
        }
    }

    static {
        J0 = new d();
        K0 = new e();
    }

    public SmartRefreshLayout(Context r2) {
        this(r2, null);
    }

    public SmartRefreshLayout(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public SmartRefreshLayout(Context r10, AttributeSet r11, int r12) {
        super(r10, r11, r12);
        this.f = 250;
        this.g = 250;
        this.m = 0.5f;
        this.n = 'n';
        this.y = true;
        this.A = true;
        this.B = true;
        this.C = true;
        this.D = true;
        this.F = true;
        this.G = true;
        this.I = true;
        this.K = true;
        this.L = true;
        this.M = true;
        this.c0 = new int[2];
        this.d0 = new p0(this);
        this.e0 = new t0(this);
        DimensionStatus r1 = DimensionStatus.DefaultUnNotify;
        this.g0 = r1;
        this.i0 = r1;
        this.l0 = 2.5f;
        this.m0 = 2.5f;
        this.n0 = 1.0f;
        this.o0 = 1.0f;
        this.u0 = new o(this);
        RefreshState r2 = RefreshState.None;
        this.w0 = r2;
        this.x0 = r2;
        this.y0 = 0;
        this.z0 = 0;
        this.A0 = 0;
        this.D0 = false;
        this.E0 = false;
        this.F0 = null;
        super.setClipToPadding(false);
        com.scwang.smartrefresh.layout.util.b r3 = new com.scwang.smartrefresh.layout.util.b();
        ViewConfiguration r4 = ViewConfiguration.get(r10);
        this.u = new Scroller(r10);
        this.v = VelocityTracker.obtain();
        this.h = r10.getResources().getDisplayMetrics().heightPixels;
        this.w = new com.scwang.smartrefresh.layout.util.f();
        this.a = r4.getScaledTouchSlop();
        this.s = r4.getScaledMinimumFlingVelocity();
        this.t = r4.getScaledMaximumFlingVelocity();
        TypedArray r13 = r10.obtainStyledAttributes(r11, new int[]{R.attr.srlAccentColor, R.attr.srlDisableContentWhenLoading, R.attr.srlDisableContentWhenRefresh, R.attr.srlDragRate, R.attr.srlEnableAutoLoadMore, R.attr.srlEnableClipFooterWhenFixedBehind, R.attr.srlEnableClipHeaderWhenFixedBehind, R.attr.srlEnableFooterFollowWhenLoadFinished, R.attr.srlEnableFooterTranslationContent, R.attr.srlEnableHeaderTranslationContent, R.attr.srlEnableLoadMore, R.attr.srlEnableLoadMoreWhenContentNotFull, R.attr.srlEnableNestedScrolling, R.attr.srlEnableOverScrollBounce, R.attr.srlEnableOverScrollDrag, R.attr.srlEnablePreviewInEditMode, R.attr.srlEnablePureScrollMode, R.attr.srlEnableRefresh, R.attr.srlEnableScrollContentWhenLoaded, R.attr.srlEnableScrollContentWhenRefreshed, R.attr.srlFixedFooterViewId, R.attr.srlFixedHeaderViewId, R.attr.srlFooterHeight, R.attr.srlFooterInsetStart, R.attr.srlFooterMaxDragRate, R.attr.srlFooterTriggerRate, R.attr.srlHeaderHeight, R.attr.srlHeaderInsetStart, R.attr.srlHeaderMaxDragRate, R.attr.srlHeaderTriggerRate, R.attr.srlPrimaryColor, R.attr.srlReboundDuration});
        setNestedScrollingEnabled(r13.getBoolean(12, false));
        this.m = r13.getFloat(3, this.m);
        this.l0 = r13.getFloat(28, this.l0);
        this.m0 = r13.getFloat(24, this.m0);
        this.n0 = r13.getFloat(29, this.n0);
        this.o0 = r13.getFloat(25, this.o0);
        this.y = r13.getBoolean(17, this.y);
        this.g = r13.getInt(31, this.g);
        this.z = r13.getBoolean(10, this.z);
        this.f0 = r13.getDimensionPixelOffset(26, r3.a(100.0f));
        this.h0 = r13.getDimensionPixelOffset(22, r3.a(60.0f));
        this.j0 = r13.getDimensionPixelOffset(27, 0);
        this.k0 = r13.getDimensionPixelOffset(23, 0);
        this.N = r13.getBoolean(2, this.N);
        this.O = r13.getBoolean(1, this.O);
        this.C = r13.getBoolean(9, this.C);
        this.D = r13.getBoolean(8, this.D);
        this.F = r13.getBoolean(15, this.F);
        this.I = r13.getBoolean(4, this.I);
        this.G = r13.getBoolean(13, this.G);
        this.f850J = r13.getBoolean(16, this.f850J);
        this.K = r13.getBoolean(18, this.K);
        this.L = r13.getBoolean(19, this.L);
        this.M = r13.getBoolean(11, this.M);
        this.E = r13.getBoolean(7, this.E);
        this.A = r13.getBoolean(6, this.A);
        this.B = r13.getBoolean(5, this.B);
        this.H = r13.getBoolean(14, this.H);
        this.q = r13.getResourceId(21, -1);
        this.r = r13.getResourceId(20, -1);
        if (this.f850J == true) goto L5;
    L7:
        this.Q = r13.hasValue(10);
        this.R = r13.hasValue(12);
        this.S = r13.hasValue(9);
        if (r13.hasValue(26) == false) goto L10;
        DimensionStatus r14 = DimensionStatus.XmlLayoutUnNotify;
    L11:
        this.g0 = r14;
        if (r13.hasValue(22) == false) goto L14;
        DimensionStatus r15 = DimensionStatus.XmlLayoutUnNotify;
    L15:
        this.i0 = r15;
        int r16 = r13.getColor(0, 0);
        int r5 = r13.getColor(30, 0);
        if (r5 == 0) goto L20;
        if (r16 == 0) goto L19;
        this.x = new int[]{r5, r16};
    L22:
        r13.recycle();
        return;
    L19:
        this.x = new int[]{r5};
        goto L22
    L20:
        if (r16 == 0) goto L22;
        this.x = new int[]{0, r16};
        goto L22
    L14:
        r15 = this.i0;
        goto L15
    L10:
        r14 = this.g0;
        goto L11
    L5:
        if (r13.hasValue(14) == true) goto L7;
        this.H = true;
        goto L7
    }

    static /* synthetic */ boolean g(SmartRefreshLayout r0, MotionEvent r1) {
        return super.dispatchTouchEvent(r1);
    }

    static /* synthetic */ boolean h(SmartRefreshLayout r0, MotionEvent r1) {
        return super.dispatchTouchEvent(r1);
    }

    static /* synthetic */ boolean i(SmartRefreshLayout r0, MotionEvent r1) {
        return super.dispatchTouchEvent(r1);
    }

    static /* synthetic */ boolean j(SmartRefreshLayout r0, MotionEvent r1) {
        return super.dispatchTouchEvent(r1);
    }

    static /* synthetic */ boolean k(SmartRefreshLayout r0, MotionEvent r1) {
        return super.dispatchTouchEvent(r1);
    }

    public static void setDefaultRefreshFooterCreator(@NonNull com.scwang.smartrefresh.layout.api.a r0) {
        J0 = r0;
        I0 = true;
    }

    public static void setDefaultRefreshHeaderCreator(@NonNull com.scwang.smartrefresh.layout.api.b r0) {
        K0 = r0;
    }

    protected LayoutParams A() {
        return new LayoutParams(-1, -1);
    }

    public LayoutParams B(AttributeSet r3) {
        return new LayoutParams(getContext(), r3);
    }

    protected LayoutParams C(ViewGroup.LayoutParams r2) {
        return new LayoutParams(r2);
    }

    protected boolean D(int r4) {
        if (r4 != 0) goto L18;
        this.G0 = null;
        if (this.H0 == null) goto L18;
        RefreshState r1 = this.w0;
        if (r1.isFinishing == false) goto L10;
        return true;
    L10:
        if (r1 != RefreshState.PullDownCanceled) goto L14;
        com.scwang.smartrefresh.layout.api.h r2 = this.u0;
        RefreshState r3 = RefreshState.PullDownToRefresh;
    L12:
        r2.d(r3);
    L16:
        this.H0.cancel();
        this.H0 = null;
        goto L18
    L14:
        if (r1 != RefreshState.PullUpCanceled) goto L16;
        r2 = this.u0;
        r3 = RefreshState.PullUpToLoad;
    L18:
        if (this.H0 != null) goto L22;
        return false;
    L22:
        return true;
    }

    public boolean E() {
        if (this.y == true) goto L5;
    L7:
        return false;
    L5:
        if (this.f850J == true) goto L7;
        return true;
    }

    protected void F(float r18) {
        RefreshState r2 = this.w0;
        if (r2 != RefreshState.TwoLevel) goto L9;
        if (r18 <= 0.0f) goto L9;
        com.scwang.smartrefresh.layout.api.h r3 = this.u0;
        int r4 = Math.min((int) r18, getMeasuredHeight());
    L7:
        r3.h(r4, true);
    L55:
        if (this.I == true) goto L57;
        return;
    L57:
        if (this.P == false) goto L59;
        return;
    L59:
        if (f() == true) goto L61;
        return;
    L61:
        if (r18 >= 0.0f) goto L75;
        RefreshState r1 = this.w0;
        if (r1 != RefreshState.Refreshing) goto L65;
        return;
    L65:
        if (r1 != RefreshState.Loading) goto L67;
        return;
    L67:
        if (r1 == RefreshState.LoadFinish) goto L78;
        a0();
        if (this.O == false) goto L79;
        this.G0 = null;
        this.u0.a(-this.h0);
        return;
    L79:
        return;
    L78:
        return;
    L75:
        return;
    L9:
        if (r2 != RefreshState.Refreshing) goto L20;
        if (r18 < 0.0f) goto L20;
        int r5 = this.f0;
        if (r18 >= r5) goto L15;
    L14:
        r3 = this.u0;
        r4 = (int) r18;
        goto L7
    L15:
        double r6 = (this.l0 - 1.0f) * r5;
        int r7 = Math.max((this.h * 4) / 3, getHeight());
        int r13 = this.f0;
        double r14 = r7 - r13;
        double r8 = Math.max(0.0f, (r18 - r13) * this.m);
        double r11 = -r8;
        if (r14 != 0.0d) goto L18;
        r14 = 1.0d;
    L18:
        double r9 = Math.min(r6 * (1.0d - Math.pow(100.0d, r11 / r14)), r8);
        com.scwang.smartrefresh.layout.api.h r10 = this.u0;
        int r12 = ((int) r9) + this.f0;
    L53:
        r10.h(r12, true);
    L20:
        if (r18 >= 0.0f) goto L43;
        if (r2 != RefreshState.Loading) goto L24;
    L35:
        int r15 = this.h0;
        if (r18 > (-r15)) goto L14;
        double r16 = (this.m0 - 1.0f) * r15;
        int r17 = Math.max((this.h * 4) / 3, getHeight());
        int r19 = this.h0;
        double r110 = r17 - r19;
        double r20 = -Math.min(0.0f, (r19 + r18) * this.m);
        double r111 = -r20;
        if (r110 != 0.0d) goto L41;
        r110 = 1.0d;
    L41:
        double r21 = -Math.min(r16 * (1.0d - Math.pow(100.0d, r111 / r110)), r20);
        r10 = this.u0;
        r12 = ((int) r21) - this.h0;
        goto L53
    L24:
        if (this.E == false) goto L30;
        if (this.P == false) goto L30;
        if (f() == true) goto L35;
    L30:
        if (this.I == false) goto L43;
        if (this.P == true) goto L43;
        if (f() == true) goto L35;
    L43:
        if (r18 < 0.0f) goto L48;
        double r22 = this.l0 * this.f0;
        double r23 = Math.max(this.h / 2, getHeight());
        double r112 = Math.max(0.0f, this.m * r18);
        double r113 = -r112;
        if (r23 != 0.0d) goto L47;
        r23 = 1.0d;
    L47:
        double r24 = Math.min(r22 * (1.0d - Math.pow(100.0d, r113 / r23)), r112);
    L52:
        r10 = this.u0;
        r12 = (int) r24;
        goto L53
    L48:
        double r25 = this.m0 * this.h0;
        double r26 = Math.max(this.h / 2, getHeight());
        double r114 = -Math.min(0.0f, this.m * r18);
        double r115 = -r114;
        if (r26 != 0.0d) goto L51;
        r26 = 1.0d;
    L51:
        r24 = -Math.min(r25 * (1.0d - Math.pow(100.0d, r115 / r26)), r114);
        goto L52
    }

    protected void G(RefreshState r5) {
        RefreshState r0 = this.w0;
        if (r0 == r5) goto L12;
        this.w0 = r5;
        this.x0 = r5;
        com.scwang.smartrefresh.layout.api.g r1 = this.p0;
        com.scwang.smartrefresh.layout.api.g r2 = this.q0;
        com.scwang.smartrefresh.layout.listener.c r3 = this.V;
        if (r1 == null) goto L7;
        r1.i(this, r0, r5);
    L7:
        if (r2 == null) goto L9;
        r2.i(this, r0, r5);
    L9:
        if (r3 == null) goto L13;
        r3.i(this, r0, r5);
        return;
    L13:
        return;
    }

    protected void H() {
        RefreshState r0 = this.w0;
        if (r0 != RefreshState.TwoLevel) goto L15;
        if (this.v.getYVelocity() <= (-1000.0f)) goto L12;
        if (this.b <= (getMeasuredHeight() / 2)) goto L12;
        ValueAnimator r1 = this.u0.a(getMeasuredHeight());
        if (r1 == null) goto L58;
        r1.setDuration(this.f);
        return;
    L58:
        return;
    L12:
        if (this.o == false) goto L60;
        this.u0.e();
        return;
    L60:
        return;
    L15:
        if (r0 != RefreshState.Loading) goto L17;
    L51:
        int r2 = this.b;
        int r3 = this.h0;
        if (r2 >= (-r3)) goto L55;
        com.scwang.smartrefresh.layout.api.h r4 = this.u0;
        int r5 = -r3;
    L54:
        r4.a(r5);
        return;
    L55:
        if (r2 <= 0) goto L68;
    L56:
        this.u0.a(0);
        return;
    L68:
        return;
    L17:
        if (this.E == true) goto L19;
    L25:
        RefreshState r6 = this.w0;
        if (r6 != RefreshState.Refreshing) goto L33;
        int r7 = this.b;
        r5 = this.f0;
        if (r7 <= r5) goto L30;
        r4 = this.u0;
        goto L54
    L30:
        if (r7 < 0) goto L56;
        return;
    L33:
        if (r6 != RefreshState.PullDownToRefresh) goto L37;
        com.scwang.smartrefresh.layout.api.h r8 = this.u0;
        RefreshState r9 = RefreshState.PullDownCanceled;
    L35:
        r8.d(r9);
        return;
    L37:
        if (r6 != RefreshState.PullUpToLoad) goto L40;
        r8 = this.u0;
        r9 = RefreshState.PullUpCanceled;
        goto L35
    L40:
        if (r6 != RefreshState.ReleaseToRefresh) goto L43;
        c0();
        return;
    L43:
        if (r6 != RefreshState.ReleaseToLoad) goto L46;
        b0();
        return;
    L46:
        if (r6 != RefreshState.ReleaseToTwoLevel) goto L49;
        r8 = this.u0;
        r9 = RefreshState.TwoLevelReleased;
        goto L35
    L49:
        if (this.b != 0) goto L56;
        return;
    L19:
        if (this.P == false) goto L25;
        if (this.b >= 0) goto L25;
        if (f() == false) goto L25;
        goto L25
    }

    protected void I() {
        RefreshState r0 = this.w0;
        RefreshState r1 = RefreshState.None;
        if (r0 == r1) goto L8;
        if (this.b != 0) goto L8;
        G(r1);
    L8:
        if (this.b == 0) goto L11;
        this.u0.a(0);
        return;
    }

    public SmartRefreshLayout J(boolean r1) {
        this.I = r1;
        return this;
    }

    public SmartRefreshLayout K(boolean r2) {
        this.Q = true;
        this.z = r2;
        return this;
    }

    public SmartRefreshLayout L(boolean r1) {
        this.y = r1;
        return this;
    }

    public SmartRefreshLayout M(float r1) {
        this.o0 = r1;
        return this;
    }

    public SmartRefreshLayout N(float r3) {
        if (this.g0.canReplaceWith(DimensionStatus.CodeExact) == false) goto L7;
        this.f0 = com.scwang.smartrefresh.layout.util.b.b(r3);
        this.g0 = DimensionStatus.CodeExactUnNotify;
        com.scwang.smartrefresh.layout.api.g r4 = this.p0;
        if (r4 == null) goto L7;
        r4.getView().requestLayout();
    L7:
        return this;
    }

    public SmartRefreshLayout O(float r5) {
        this.l0 = r5;
        com.scwang.smartrefresh.layout.api.g r0 = this.p0;
        if (r0 != null) goto L5;
    L7:
        this.g0 = this.g0.unNotify();
    L8:
        return this;
    L5:
        if (this.t0 == null) goto L7;
        com.scwang.smartrefresh.layout.api.h r1 = this.u0;
        int r2 = this.f0;
        r0.b(r1, r2, (int) (r5 * r2));
        goto L8
    }

    public SmartRefreshLayout P(float r1) {
        this.n0 = r1;
        return this;
    }

    public SmartRefreshLayout Q(boolean r3) {
        this.P = r3;
        com.scwang.smartrefresh.layout.api.g r0 = this.q0;
        if ((r0 instanceof com.scwang.smartrefresh.layout.api.e) == true) goto L5;
    L7:
        return this;
    L5:
        if (((com.scwang.smartrefresh.layout.api.e) r0).a(r3) == true) goto L7;
        System.out.println("Footer:" + this.q0 + " Prompt completion is not supported.(不支持提示完成)");
        goto L7
    }

    public SmartRefreshLayout R(com.scwang.smartrefresh.layout.listener.b r2) {
        this.U = r2;
        if (this.z == false) goto L5;
    L9:
        boolean r3 = true;
    L10:
        this.z = r3;
        return this;
    L5:
        if (this.Q == true) goto L8;
        if (r2 != null) goto L9;
    L8:
        r3 = false;
        goto L10
    }

    public SmartRefreshLayout S(com.scwang.smartrefresh.layout.listener.c r1) {
        this.V = r1;
        return this;
    }

    public SmartRefreshLayout T(com.scwang.smartrefresh.layout.listener.d r1) {
        this.T = r1;
        return this;
    }

    public SmartRefreshLayout U(com.scwang.smartrefresh.layout.listener.e r2) {
        this.T = r2;
        this.U = r2;
        if (this.z == false) goto L5;
    L9:
        boolean r3 = true;
    L10:
        this.z = r3;
        return this;
    L5:
        if (this.Q == true) goto L8;
        if (r2 != null) goto L9;
    L8:
        r3 = false;
        goto L10
    }

    public SmartRefreshLayout V(@NonNull com.scwang.smartrefresh.layout.api.e r3) {
        return W(r3, -1, -2);
    }

    public SmartRefreshLayout W(@NonNull com.scwang.smartrefresh.layout.api.e r3, int r4, int r5) {
        com.scwang.smartrefresh.layout.api.g r0 = this.q0;
        if (r0 == null) goto L5;
        super.removeView(r0.getView());
    L5:
        this.q0 = r3;
        this.A0 = 0;
        this.C0 = false;
        this.i0 = this.i0.unNotify();
        if (this.Q == true) goto L8;
    L11:
        boolean r1 = true;
    L12:
        this.z = r1;
        if (this.q0.getSpinnerStyle() != SpinnerStyle.FixedBehind) goto L15;
        super.addView(this.q0.getView(), 0, new LayoutParams(r4, r5));
    L16:
        return this;
    L15:
        super.addView(this.q0.getView(), r4, r5);
        goto L16
    L8:
        if (this.z == true) goto L11;
        r1 = false;
        goto L12
    }

    public SmartRefreshLayout X(@NonNull com.scwang.smartrefresh.layout.api.f r3) {
        return Y(r3, -1, -2);
    }

    public SmartRefreshLayout Y(@NonNull com.scwang.smartrefresh.layout.api.f r3, int r4, int r5) {
        com.scwang.smartrefresh.layout.api.g r0 = this.p0;
        if (r0 == null) goto L5;
        super.removeView(r0.getView());
    L5:
        this.p0 = r3;
        this.z0 = 0;
        this.B0 = false;
        this.g0 = this.g0.unNotify();
        if (r3.getSpinnerStyle() != SpinnerStyle.FixedBehind) goto L8;
        super.addView(this.p0.getView(), 0, new LayoutParams(r4, r5));
    L9:
        return this;
    L8:
        super.addView(this.p0.getView(), r4, r5);
        goto L9
    }

    public SmartRefreshLayout Z(com.scwang.smartrefresh.layout.api.j r2) {
        this.W = r2;
        com.scwang.smartrefresh.layout.api.d r0 = this.r0;
        if (r0 == null) goto L5;
        r0.b(r2);
    L5:
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.api.i
    public com.scwang.smartrefresh.layout.api.i a(boolean r1) {
        setNestedScrollingEnabled(r1);
        return this;
    }

    protected void a0() {
        RefreshState r0 = this.w0;
        RefreshState r1 = RefreshState.Loading;
        if (r0 == r1) goto L19;
        this.y0 = System.currentTimeMillis();
        this.D0 = true;
        G(r1);
        com.scwang.smartrefresh.layout.listener.b r2 = this.U;
        if (r2 == null) goto L8;
        r2.d(this);
    L10:
        com.scwang.smartrefresh.layout.api.g r3 = this.q0;
        if (r3 == null) goto L13;
        int r4 = this.h0;
        r3.g(this, r4, (int) (this.m0 * r4));
    L13:
        com.scwang.smartrefresh.layout.listener.c r5 = this.V;
        if (r5 != null) goto L16;
        return;
    L16:
        if ((this.q0 instanceof com.scwang.smartrefresh.layout.api.e) == false) goto L21;
        r5.d(this);
        com.scwang.smartrefresh.layout.listener.c r6 = this.V;
        com.scwang.smartrefresh.layout.api.e r7 = (com.scwang.smartrefresh.layout.api.e) this.q0;
        int r8 = this.h0;
        r6.r(r7, r8, (int) (this.m0 * r8));
        return;
    L21:
        return;
    L8:
        if (this.V != null) goto L10;
        s(AdError.SERVER_ERROR_CODE);
        goto L10
    }

    @Override // com.scwang.smartrefresh.layout.api.i
    public /* bridge */ /* synthetic */ com.scwang.smartrefresh.layout.api.i b() {
        return r();
    }

    protected void b0() {
        g r0 = new g(this);
        G(RefreshState.LoadReleased);
        ValueAnimator r1 = this.u0.a(-this.h0);
        if (r1 == null) goto L5;
        r1.addListener(r0);
    L5:
        com.scwang.smartrefresh.layout.api.g r2 = this.q0;
        if (r2 == null) goto L8;
        int r3 = this.h0;
        r2.j(this, r3, (int) (this.m0 * r3));
    L8:
        com.scwang.smartrefresh.layout.listener.c r4 = this.V;
        if (r4 == null) goto L13;
        com.scwang.smartrefresh.layout.api.g r5 = this.q0;
        if ((r5 instanceof com.scwang.smartrefresh.layout.api.e) == false) goto L13;
        int r6 = this.h0;
        r4.d3((com.scwang.smartrefresh.layout.api.e) r5, r6, (int) (this.m0 * r6));
    L13:
        if (r1 != null) goto L16;
        r0.onAnimationEnd(null);
        return;
    }

    @Override // com.scwang.smartrefresh.layout.api.i
    public /* bridge */ /* synthetic */ com.scwang.smartrefresh.layout.api.i c(float r1) {
        return O(r1);
    }

    protected void c0() {
        h r0 = new h(this);
        G(RefreshState.RefreshReleased);
        ValueAnimator r1 = this.u0.a(this.f0);
        if (r1 == null) goto L5;
        r1.addListener(r0);
    L5:
        com.scwang.smartrefresh.layout.api.g r2 = this.p0;
        if (r2 == null) goto L8;
        int r3 = this.f0;
        r2.j(this, r3, (int) (this.l0 * r3));
    L8:
        com.scwang.smartrefresh.layout.listener.c r4 = this.V;
        if (r4 == null) goto L13;
        com.scwang.smartrefresh.layout.api.g r5 = this.p0;
        if ((r5 instanceof com.scwang.smartrefresh.layout.api.f) == false) goto L13;
        int r6 = this.f0;
        r4.f((com.scwang.smartrefresh.layout.api.f) r5, r6, (int) (this.l0 * r6));
    L13:
        if (r1 != null) goto L16;
        r0.onAnimationEnd(null);
        return;
    }

    @Override // android.view.View
    public boolean canScrollVertically(int r4) {
        View r0 = this.r0.h();
        if (r4 < 0) goto L5;
        if (r4 > 0) goto L14;
        return true;
    L14:
        if (this.H == false) goto L16;
    L19:
        return true;
    L16:
        if (f() == true) goto L19;
        if (com.scwang.smartrefresh.layout.util.d.c(r0) == true) goto L19;
        return false;
    L5:
        if (this.H == false) goto L7;
    L10:
        return true;
    L7:
        if (E() == true) goto L10;
        if (com.scwang.smartrefresh.layout.util.d.d(r0) == true) goto L10;
        return false;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams r1) {
        return r1 instanceof LayoutParams;
    }

    @Override // android.view.View
    public void computeScroll() {
        this.u.getCurrY();
        if (this.u.computeScrollOffset() == false) goto L28;
        int r0 = this.u.getFinalY();
        if (r0 < 0) goto L7;
    L12:
        if (r0 > 0) goto L14;
    L26:
        this.E0 = true;
        invalidate();
        return;
    L14:
        if (this.H == true) goto L18;
        if (f() == false) goto L26;
    L18:
        if (this.r0.f() == false) goto L26;
    L20:
        if (this.E0 == false) goto L25;
        if (r0 <= 0) goto L23;
        float r1 = -this.u.getCurrVelocity();
    L24:
        m(r1);
        goto L25
    L23:
        r1 = this.u.getCurrVelocity();
    L25:
        this.u.forceFinished(true);
        return;
    L7:
        if (this.H == true) goto L11;
        if (E() == false) goto L12;
    L11:
        if (this.r0.i() == true) goto L20;
    }

    @Override // com.scwang.smartrefresh.layout.api.i
    public /* bridge */ /* synthetic */ com.scwang.smartrefresh.layout.api.i d(boolean r1) {
        return J(r1);
    }

    protected boolean d0(Float r13) {
        if (r13 != null) goto L4;
        float r14 = this.v.getYVelocity();
    L6:
        if (Math.abs(r14) > this.s) goto L8;
    L44:
        return false;
    L8:
        if (r14 >= 0.0f) goto L24;
        if (this.G == false) goto L16;
        if (this.H == false) goto L14;
    L35:
        this.E0 = false;
        this.u.fling(0, 0, 0, (int) (-r14), 0, 0, -2147483647, Integer.MAX_VALUE);
        this.u.computeScrollOffset();
        invalidate();
    L37:
        if ((this.b * r14) >= 0.0f) goto L44;
        RefreshState r0 = this.w0;
        if (r0 == RefreshState.TwoLevel) goto L44;
        if (r0 == this.x0) goto L44;
        this.G0 = new n(this, r14).a();
        return true;
    L14:
        if (f() == true) goto L35;
    L16:
        if (this.w0 != RefreshState.Loading) goto L20;
        if (this.b >= 0) goto L35;
    L20:
        if (this.I == false) goto L24;
        if (f() == true) goto L35;
    L24:
        if (r14 <= 0.0f) goto L37;
        if (this.G == false) goto L32;
        if (this.H == true) goto L35;
        if (E() == true) goto L35;
    L32:
        if (this.w0 != RefreshState.Refreshing) goto L37;
        if (this.b > 0) goto L37;
    L4:
        r14 = r13.floatValue();
        goto L6
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent r23) {
        int r6 = r23.getActionMasked();
        int r10 = 0;
        int r11 = 1;
        if (r6 != 6) goto L5;
        boolean r3 = true;
    L6:
        if (r3 == false) goto L8;
        int r4 = r23.getActionIndex();
    L9:
        int r5 = r23.getPointerCount();
        int r8 = 0;
        float r9 = 0.0f;
        float r12 = 0.0f;
    L10:
        if (r8 >= r5) goto L15;
        if (r4 == r8) goto L14;
        r9 = r9 + r23.getX(r8);
        r12 = r12 + r23.getY(r8);
    L14:
        r8 = r8 + 1;
        goto L10
    L15:
        if (r3 == false) goto L17;
        r5 = r5 - 1;
    L17:
        float r7 = r5;
        float r13 = r9 / r7;
        float r14 = r12 / r7;
        if (r6 == 6) goto L21;
        if (r6 == 5) goto L21;
    L23:
        this.k = r13;
        this.l = r14;
        if (this.b0 == false) goto L54;
        int r2 = this.a0;
        boolean r1 = super.dispatchTouchEvent(r23);
        if (r6 == 2) goto L28;
    L52:
        return r1;
    L28:
        if (r2 != this.a0) goto L52;
        int r15 = (int) this.k;
        int r16 = getWidth();
        float r17 = this.k;
        if (r16 == 0) goto L33;
        r11 = r16;
    L33:
        float r18 = r17 / r11;
        if (E() == false) goto L44;
        if (this.b <= 0) goto L44;
        com.scwang.smartrefresh.layout.api.g r19 = this.p0;
        if (r19 == null) goto L44;
        if (r19.e() == false) goto L44;
        com.scwang.smartrefresh.layout.api.g r20 = this.p0;
    L42:
        r20.c(r18, r15, r16);
    L44:
        if (f() == false) goto L52;
        if (this.b >= 0) goto L52;
        com.scwang.smartrefresh.layout.api.g r21 = this.q0;
        if (r21 == null) goto L52;
        if (r21.e() == false) goto L52;
        r20 = this.q0;
        goto L42
    L54:
        if (isEnabled() == false) goto L255;
        if (E() == true) goto L62;
        if (f() == true) goto L62;
        if (this.H == false) goto L255;
    L62:
        if (this.B0 == false) goto L70;
        RefreshState r22 = this.w0;
        if (r22.isOpening == true) goto L68;
        if (r22.isFinishing == false) goto L70;
    L68:
        if (r22.isHeader == true) goto L255;
    L70:
        if (this.C0 == false) goto L79;
        RefreshState r24 = this.w0;
        if (r24.isOpening == true) goto L76;
        if (r24.isFinishing == false) goto L79;
    L76:
        if (r24.isFooter == true) goto L255;
    L79:
        if (D(r6) == true) goto L253;
        RefreshState r25 = this.w0;
        if (r25.isFinishing == true) goto L253;
        RefreshState r110 = RefreshState.Loading;
        if (r25 != r110) goto L87;
        if (this.O == true) goto L253;
    L87:
        if (r25 != RefreshState.Refreshing) goto L92;
        if (this.N == true) goto L253;
    L92:
        if (this.r0 == null) goto L105;
        if (r6 == 0) goto L103;
        if (r6 == 1) goto L101;
        if (r6 != 2) goto L105;
        if (this.b0 == true) goto L105;
        this.v.addMovement(r23);
        goto L105
    L101:
        if (this.b0 == true) goto L105;
        this.v.addMovement(r23);
        this.v.computeCurrentVelocity(1000, this.t);
        goto L105
    L103:
        this.v.clear();
        this.v.addMovement(r23);
        this.r0.a(r23);
        this.u.forceFinished(true);
    L105:
        if (r6 != 0) goto L107;
        this.i = r13;
        this.j = r14;
        this.c = 0;
        this.d = this.b;
        this.o = false;
        this.p = super.dispatchTouchEvent(r23);
        if (this.w0 == RefreshState.TwoLevel) goto L249;
    L252:
        return true;
    L249:
        if (this.j >= ((getMeasuredHeight() * 5) / 6)) goto L252;
        this.n = 'h';
        return this.p;
    L107:
        if (r6 != 1) goto L109;
        d0(null);
    L237:
        this.n = 'n';
        MotionEvent r26 = this.F0;
        if (r26 == null) goto L240;
        r26.recycle();
        this.F0 = null;
        long r27 = r23.getEventTime();
        MotionEvent r28 = MotionEvent.obtain(r27, r27, r6, this.i, r14, 0);
        super.dispatchTouchEvent(r28);
        r28.recycle();
    L240:
        H();
        if (this.o == false) goto L245;
        this.o = false;
        return true;
    L245:
        return super.dispatchTouchEvent(r23);
    L109:
        if (r6 == 2) goto L112;
        if (r6 == 3) goto L237;
    L112:
        float r29 = r13 - this.i;
        float r30 = r14 - this.j;
        if (this.o == true) goto L174;
        char r31 = this.n;
        if (r31 == 'h') goto L174;
        if (this.r0 == null) goto L174;
        if (r31 != 'v') goto L121;
    L132:
        this.n = 'v';
        if (r30 <= 0.0f) goto L145;
        if (this.b >= 0) goto L137;
    L142:
        this.o = true;
        float r32 = r14 - this.a;
    L143:
        this.j = r32;
    L160:
        if (this.o == false) goto L174;
        r30 = r14 - this.j;
        if (this.p == false) goto L164;
        r23.setAction(3);
        super.dispatchTouchEvent(r23);
    L164:
        int r33 = this.b;
        if (r33 > 0) goto L171;
        if (r33 == 0) goto L168;
    L170:
        com.scwang.smartrefresh.layout.api.h r34 = this.u0;
        RefreshState r35 = RefreshState.PullUpToLoad;
    L172:
        r34.d(r35);
        getParent().requestDisallowInterceptTouchEvent(true);
        goto L174
    L168:
        if (r30 <= 0.0f) goto L170;
    L171:
        r34 = this.u0;
        r35 = RefreshState.PullDownToRefresh;
        goto L172
    L137:
        if (this.H == true) goto L141;
        if (E() == false) goto L145;
    L141:
        if (this.r0.i() == true) goto L142;
    L145:
        if (r30 >= 0.0f) goto L160;
        if (this.b <= 0) goto L149;
    L158:
        this.o = true;
        r32 = this.a + r14;
        goto L143
    L149:
        if (this.H == true) goto L153;
        if (f() == false) goto L160;
    L153:
        if (this.w0 != r110) goto L157;
        if (this.D0 == true) goto L158;
    L157:
        if (this.r0.f() == false) goto L160;
    L121:
        if (Math.abs(r30) < this.a) goto L126;
        if (Math.abs(r29) < Math.abs(r30)) goto L132;
    L126:
        if (Math.abs(r29) < this.a) goto L174;
        if (Math.abs(r29) <= Math.abs(r30)) goto L174;
        if (this.n == 'v') goto L174;
        this.n = 'h';
    L174:
        if (this.o == false) goto L230;
        int r36 = ((int) r30) + this.d;
        RefreshState r37 = this.x0;
        if (r37.isHeader == false) goto L181;
        if (r36 >= 0) goto L179;
    L185:
        this.c = r36;
        long r210 = r23.getEventTime();
        if (this.F0 != null) goto L188;
        MotionEvent r38 = MotionEvent.obtain(r210, r210, 0, this.i + r29, this.j, 0);
        this.F0 = r38;
        super.dispatchTouchEvent(r38);
    L188:
        MotionEvent r39 = MotionEvent.obtain(r210, r210, 2, this.i + r29, this.j + r36, 0);
        super.dispatchTouchEvent(r39);
        if (this.D0 == true) goto L191;
    L195:
        if (r36 > 0) goto L197;
    L204:
        if (r36 < 0) goto L206;
    L212:
        r10 = r36;
    L213:
        RefreshState r40 = this.x0;
        if (r40.isHeader == false) goto L217;
        if (r10 >= 0) goto L217;
    L220:
        if (this.b == 0) goto L222;
        F(0.0f);
    L222:
        return true;
    L217:
        if (r40.isFooter == false) goto L224;
        if (r10 > 0) goto L220;
    L224:
        if (this.F0 == null) goto L226;
        this.F0 = null;
        r39.setAction(3);
        super.dispatchTouchEvent(r39);
    L226:
        r39.recycle();
        r36 = r10;
    L227:
        F(r36);
        return true;
    L206:
        if (this.H == true) goto L210;
        if (f() == false) goto L212;
    L210:
        if (this.r0.f() == false) goto L212;
        this.l = r14;
        this.j = r14;
        this.d = 0;
        com.scwang.smartrefresh.layout.api.h r41 = this.u0;
        RefreshState r42 = RefreshState.PullUpToLoad;
    L203:
        r41.d(r42);
        goto L213
    L197:
        if (this.H == true) goto L201;
        if (E() == false) goto L204;
    L201:
        if (this.r0.i() == false) goto L204;
        this.l = r14;
        this.j = r14;
        this.d = 0;
        r41 = this.u0;
        r42 = RefreshState.PullDownToRefresh;
        goto L203
    L191:
        if (r30 <= this.a) goto L195;
        if (this.b >= 0) goto L195;
        this.D0 = false;
        goto L195
    L179:
        if (this.c < 0) goto L185;
    L181:
        if (r37.isFooter == false) goto L227;
        if (r36 > 0) goto L185;
        if (this.c <= 0) goto L227;
    L230:
        if (this.D0 == false) goto L245;
        if (r30 <= this.a) goto L245;
        if (this.b >= 0) goto L245;
        this.D0 = false;
    L253:
        return false;
    L255:
        return super.dispatchTouchEvent(r23);
    L21:
        if (this.o == false) goto L23;
        this.j += r14 - this.l;
        goto L23
    L8:
        r4 = -1;
        goto L9
    L5:
        r3 = false;
        goto L6
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas r11, View r12, long r13) {
        com.scwang.smartrefresh.layout.api.d r0 = this.r0;
        if (r0 == null) goto L5;
        View r1 = r0.getView();
    L6:
        com.scwang.smartrefresh.layout.api.g r2 = this.p0;
        if (r2 != null) goto L9;
    L37:
        com.scwang.smartrefresh.layout.api.g r3 = this.q0;
        if (r3 == null) goto L67;
        if (r3.getView() != r12) goto L67;
        if (f() == true) goto L44;
    L65:
        return true;
    L44:
        if (this.F == false) goto L46;
    L48:
        if (r1 == null) goto L67;
        int r4 = Math.min((r1.getBottom() - r1.getPaddingBottom()) + this.b, r12.getBottom());
        int r5 = this.A0;
        if (r5 == 0) goto L61;
        Paint r6 = this.s0;
        if (r6 == null) goto L61;
        r6.setColor(r5);
        if (this.q0.getSpinnerStyle() != SpinnerStyle.Scale) goto L57;
        r4 = r12.getTop();
    L59:
        r11.drawRect(r12.getLeft(), r4, r12.getRight(), r12.getBottom(), this.s0);
        goto L61
    L57:
        if (this.q0.getSpinnerStyle() != SpinnerStyle.Translate) goto L59;
        r4 = r12.getTop() + this.b;
    L61:
        if (this.B == false) goto L67;
        if (this.q0.getSpinnerStyle() != SpinnerStyle.FixedBehind) goto L67;
        r11.save();
        r11.clipRect(r12.getLeft(), r4, r12.getRight(), r12.getBottom());
    L34:
        boolean r14 = super.drawChild(r11, r12, r13);
        r11.restore();
        return r14;
    L46:
        if (isInEditMode() == false) goto L48;
    L67:
        return super.drawChild(r11, r12, r13);
    L9:
        if (r2.getView() != r12) goto L37;
        if (E() == true) goto L13;
    L36:
        return true;
    L13:
        if (this.F == false) goto L15;
    L17:
        if (r1 == null) goto L37;
        int r7 = Math.max((r1.getTop() + r1.getPaddingTop()) + this.b, r12.getTop());
        int r8 = this.z0;
        if (r8 == 0) goto L30;
        Paint r9 = this.s0;
        if (r9 == null) goto L30;
        r9.setColor(r8);
        if (this.p0.getSpinnerStyle() != SpinnerStyle.Scale) goto L26;
        r7 = r12.getBottom();
    L28:
        r11.drawRect(r12.getLeft(), r12.getTop(), r12.getRight(), r7, this.s0);
        goto L30
    L26:
        if (this.p0.getSpinnerStyle() != SpinnerStyle.Translate) goto L28;
        r7 = r12.getBottom() + this.b;
    L30:
        if (this.A == false) goto L37;
        if (this.p0.getSpinnerStyle() != SpinnerStyle.FixedBehind) goto L37;
        r11.save();
        r11.clipRect(r12.getLeft(), r12.getTop(), r12.getRight(), r7);
        goto L34
    L15:
        if (isInEditMode() == false) goto L17;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.scwang.smartrefresh.layout.api.i
    public /* bridge */ /* synthetic */ com.scwang.smartrefresh.layout.api.i e(boolean r1) {
        return K(r1);
    }

    @Override // com.scwang.smartrefresh.layout.api.i
    public boolean f() {
        if (this.z == true) goto L5;
    L7:
        return false;
    L5:
        if (this.f850J == true) goto L7;
        return true;
    }

    @Override // android.view.ViewGroup
    protected /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return A();
    }

    @Override // android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet r1) {
        return B(r1);
    }

    @Override // android.view.ViewGroup
    protected /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r1) {
        return C(r1);
    }

    @Override // com.scwang.smartrefresh.layout.api.i
    public /* bridge */ /* synthetic */ ViewGroup getLayout() {
        return getLayout();
    }

    @Override // com.scwang.smartrefresh.layout.api.i
    public SmartRefreshLayout getLayout() {
        return this;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.e0.a();
    }

    @Nullable
    public com.scwang.smartrefresh.layout.api.e getRefreshFooter() {
        com.scwang.smartrefresh.layout.api.g r0 = this.q0;
        if ((r0 instanceof com.scwang.smartrefresh.layout.api.e) == true) goto L7;
        return null;
    L7:
        return (com.scwang.smartrefresh.layout.api.e) r0;
    }

    @Nullable
    public com.scwang.smartrefresh.layout.api.f getRefreshHeader() {
        com.scwang.smartrefresh.layout.api.g r0 = this.p0;
        if ((r0 instanceof com.scwang.smartrefresh.layout.api.f) == true) goto L7;
        return null;
    L7:
        return (com.scwang.smartrefresh.layout.api.f) r0;
    }

    public RefreshState getState() {
        return this.w0;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.d0.m();
    }

    protected ValueAnimator l(int r4, int r5, Interpolator r6, int r7) {
        if (this.b == r4) goto L9;
        ValueAnimator r0 = this.H0;
        if (r0 == null) goto L7;
        r0.cancel();
    L7:
        this.G0 = null;
        ValueAnimator r8 = ValueAnimator.ofInt(new int[]{this.b, r4});
        this.H0 = r8;
        r8.setDuration(r7);
        this.H0.setInterpolator(r6);
        this.H0.addListener(new i(this));
        this.H0.addUpdateListener(new j(this));
        this.H0.setStartDelay(r5);
        this.H0.start();
        return this.H0;
    L9:
        return null;
    }

    protected void m(float r4) {
        if (this.H0 == null) goto L5;
        return;
    L5:
        if (r4 <= 0.0f) goto L13;
        RefreshState r1 = this.w0;
        if (r1 != RefreshState.Refreshing) goto L9;
    L10:
        m r0 = new m(this, r4, this.f0);
    L11:
        this.G0 = r0;
        return;
    L9:
        if (r1 == RefreshState.TwoLevel) goto L10;
    L13:
        if (r4 >= 0.0f) goto L32;
        if (this.w0 != RefreshState.Loading) goto L17;
    L30:
        r0 = new m(this, r4, -this.h0);
        goto L11
    L17:
        if (this.E == false) goto L23;
        if (this.P == false) goto L23;
        if (f() == true) goto L30;
    L23:
        if (this.I == false) goto L32;
        if (this.P == true) goto L32;
        if (f() == false) goto L32;
        if (this.w0 != RefreshState.Refreshing) goto L30;
    L32:
        if (this.b == 0) goto L34;
        return;
    L34:
        if (this.G == false) goto L39;
        r0 = new m(this, r4, 0);
        goto L11
    }

    public boolean n() {
        int r0 = this.g;
        int r1 = this.h0;
        float r2 = (r1 * ((this.m0 / 2.0f) + 0.5f)) * 1.0f;
        if (r1 != 0) goto L6;
        r1 = 1;
    L6:
        return o(0, r0, r2 / r1);
    }

    public boolean o(int r3, int r4, float r5) {
        if (this.w0 == RefreshState.None) goto L5;
        return false;
    L5:
        if (f() == true) goto L7;
        return false;
    L7:
        if (this.P == true) goto L21;
        ValueAnimator r0 = this.H0;
        if (r0 == null) goto L11;
        r0.cancel();
    L11:
        b r1 = new b(this, r5, r4);
        if (r3 <= 0) goto L14;
        this.H0 = new ValueAnimator();
        postDelayed(r1, r3);
        return true;
    L14:
        r1.run();
        return true;
    L21:
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() == false) goto L5;
    L60:
        int[] r0 = this.x;
        if (r0 == null) goto L68;
        com.scwang.smartrefresh.layout.api.g r1 = this.p0;
        if (r1 == null) goto L65;
        r1.setPrimaryColors(r0);
    L65:
        com.scwang.smartrefresh.layout.api.g r2 = this.q0;
        if (r2 == null) goto L68;
        r2.setPrimaryColors(this.x);
    L68:
        com.scwang.smartrefresh.layout.api.d r3 = this.r0;
        if (r3 == null) goto L71;
        super.bringChildToFront(r3.getView());
    L71:
        com.scwang.smartrefresh.layout.api.g r4 = this.p0;
        if (r4 != null) goto L74;
    L76:
        com.scwang.smartrefresh.layout.api.g r5 = this.q0;
        if (r5 != null) goto L79;
        return;
    L79:
        if (r5.getSpinnerStyle() == SpinnerStyle.FixedBehind) goto L88;
        super.bringChildToFront(this.q0.getView());
        return;
    L88:
        return;
    L74:
        if (r4.getSpinnerStyle() == SpinnerStyle.FixedBehind) goto L76;
        super.bringChildToFront(this.p0.getView());
        goto L76
    L5:
        if (this.t0 != null) goto L7;
        this.t0 = new Handler();
    L7:
        List<com.scwang.smartrefresh.layout.util.a> r6 = this.v0;
        View r7 = null;
        if (r6 == null) goto L15;
        Iterator<com.scwang.smartrefresh.layout.util.a> r8 = r6.iterator();
    L11:
        if (r8.hasNext() == false) goto L13;
        com.scwang.smartrefresh.layout.util.a r9 = r8.next();
        this.t0.postDelayed(r9, r9.a);
        goto L11
    L13:
        this.v0.clear();
        this.v0 = null;
    L15:
        if (this.p0 != null) goto L18;
        X(K0.a(getContext(), this));
    L18:
        if (this.q0 != null) goto L21;
        V(J0.a(getContext(), this));
    L29:
        if (this.r0 != null) goto L43;
        int r10 = getChildCount();
        int r11 = 0;
    L31:
        if (r11 >= r10) goto L43;
        View r12 = getChildAt(r11);
        com.scwang.smartrefresh.layout.api.g r13 = this.p0;
        if (r13 != null) goto L35;
    L36:
        com.scwang.smartrefresh.layout.api.g r14 = this.q0;
        if (r14 != null) goto L39;
    L40:
        this.r0 = new com.scwang.smartrefresh.layout.impl.a(r12);
    L41:
        r11 = r11 + 1;
        goto L31
    L39:
        if (r12 == r14.getView()) goto L41;
    L35:
        if (r12 == r13.getView()) goto L41;
    L43:
        if (this.r0 != null) goto L45;
        int r15 = com.scwang.smartrefresh.layout.util.b.b(20.0f);
        TextView r16 = new TextView(getContext());
        r16.setTextColor(-39424);
        r16.setGravity(17);
        r16.setTextSize(20.0f);
        r16.setText(R.string.srl_content_empty);
        super.addView(r16, -1, -1);
        com.scwang.smartrefresh.layout.impl.a r17 = new com.scwang.smartrefresh.layout.impl.a(r16);
        this.r0 = r17;
        r17.getView().setPadding(r15, r15, r15, r15);
    L45:
        int r18 = this.q;
        if (r18 <= 0) goto L48;
        View r19 = findViewById(r18);
    L49:
        int r20 = this.r;
        if (r20 <= 0) goto L52;
        r7 = findViewById(r20);
    L52:
        this.r0.b(this.W);
        this.r0.c(this.M);
        this.r0.e(this.u0, r19, r7);
        if (this.b == 0) goto L56;
        G(RefreshState.None);
        com.scwang.smartrefresh.layout.api.d r21 = this.r0;
        this.b = 0;
        r21.g(0);
    L56:
        if (this.R == true) goto L60;
        if (isNestedScrollingEnabled() == true) goto L60;
        post(new f(this));
        goto L60
    L48:
        r19 = null;
        goto L49
    L21:
        if (this.z == false) goto L23;
    L26:
        boolean r22 = true;
    L27:
        this.z = r22;
        goto L29
    L23:
        if (this.Q == false) goto L26;
        r22 = false;
        goto L27
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.u0.h(0, true);
        G(RefreshState.None);
        this.t0.removeCallbacksAndMessages(null);
        this.t0 = null;
        this.Q = true;
        this.R = true;
        this.G0 = null;
        ValueAnimator r0 = this.H0;
        if (r0 == null) goto L6;
        r0.removeAllListeners();
        this.H0.removeAllUpdateListeners();
        this.H0.cancel();
        this.H0 = null;
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int r0 = super.getChildCount();
        if (r0 > 3) goto L65;
        int r4 = 0;
        int r5 = -1;
        char r6 = 0;
    L5:
        int r7 = 2;
        if (r4 >= r0) goto L20;
        View r9 = super.getChildAt(r4);
        if (com.scwang.smartrefresh.layout.util.e.b(r9) == false) goto L13;
        if (r6 < 2) goto L11;
        if (r4 != 1) goto L13;
    L11:
        r5 = r4;
        r6 = 2;
    L19:
        r4 = r4 + 1;
    L13:
        if ((r9 instanceof com.scwang.smartrefresh.layout.api.g) == true) goto L19;
        if (r6 >= 1) goto L19;
        if (r4 <= 0) goto L17;
        r6 = 1;
    L18:
        r5 = r4;
        goto L19
    L17:
        r6 = 0;
        goto L18
    L20:
        if (r5 < 0) goto L28;
        this.r0 = new com.scwang.smartrefresh.layout.impl.a(super.getChildAt(r5));
        if (r5 != 1) goto L26;
        if (r0 != 3) goto L25;
        int r1 = 0;
    L30:
        int r8 = 0;
    L31:
        if (r8 >= r0) goto L63;
        View r10 = super.getChildAt(r8);
        if (r8 == r1) goto L58;
        if (r8 == r7) goto L41;
        if (r1 != (-1)) goto L41;
        if (this.p0 != null) goto L41;
        if ((r10 instanceof com.scwang.smartrefresh.layout.api.f) == true) goto L58;
    L41:
        if (r8 == r7) goto L46;
        if (r7 != (-1)) goto L62;
        if ((r10 instanceof com.scwang.smartrefresh.layout.api.e) == true) goto L46;
    L62:
        r8 = r8 + 1;
    L46:
        if (this.z == false) goto L48;
    L51:
        boolean r11 = true;
    L52:
        this.z = r11;
        if ((r10 instanceof com.scwang.smartrefresh.layout.api.e) == false) goto L55;
        com.scwang.smartrefresh.layout.api.e r12 = (com.scwang.smartrefresh.layout.api.e) r10;
    L56:
        this.q0 = r12;
        goto L62
    L55:
        r12 = new com.scwang.smartrefresh.layout.impl.b(r10);
        goto L56
    L48:
        if (this.Q == false) goto L51;
        r11 = false;
    L58:
        if ((r10 instanceof com.scwang.smartrefresh.layout.api.f) == false) goto L60;
        com.scwang.smartrefresh.layout.api.f r13 = (com.scwang.smartrefresh.layout.api.f) r10;
    L61:
        this.p0 = r13;
        goto L62
    L60:
        r13 = new com.scwang.smartrefresh.layout.impl.c(r10);
        goto L61
    L63:
        return;
    L25:
        r1 = 0;
    L29:
        r7 = -1;
        goto L30
    L26:
        if (r0 != 2) goto L28;
        r1 = -1;
        r7 = 1;
    L28:
        r1 = -1;
        goto L29
    L65:
        throw new RuntimeException("最多只支持3个子View，Most only support three sub view");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r10, int r11, int r12, int r13, int r14) {
        int r15 = getPaddingLeft();
        int r16 = getPaddingTop();
        getPaddingBottom();
        int r17 = super.getChildCount();
        int r18 = 0;
    L3:
        if (r18 >= r17) goto L76;
        View r0 = super.getChildAt(r18);
        com.scwang.smartrefresh.layout.api.d r1 = this.r0;
        boolean r2 = true;
        if (r1 != null) goto L7;
    L26:
        com.scwang.smartrefresh.layout.api.g r3 = this.p0;
        if (r3 != null) goto L29;
    L44:
        com.scwang.smartrefresh.layout.api.g r4 = this.q0;
        if (r4 == null) goto L75;
        if (r4.getView() != r0) goto L75;
        if (isInEditMode() == true) goto L51;
    L55:
        r2 = false;
    L56:
        View r5 = this.q0.getView();
        LayoutParams r6 = (LayoutParams) r5.getLayoutParams();
        SpinnerStyle r7 = this.q0.getSpinnerStyle();
        int r8 = ((ViewGroup.MarginLayoutParams) r6).leftMargin;
        int r9 = (((ViewGroup.MarginLayoutParams) r6).topMargin + getMeasuredHeight()) - this.k0;
        if (r2 == false) goto L59;
    L72:
        int r19 = this.h0;
    L73:
        r9 = r9 - r19;
    L74:
        r5.layout(r8, r9, r5.getMeasuredWidth() + r8, r5.getMeasuredHeight() + r9);
        goto L75
    L59:
        if (r7 == SpinnerStyle.FixedFront) goto L72;
        if (r7 == SpinnerStyle.FixedBehind) goto L72;
        if (r7 != SpinnerStyle.Scale) goto L74;
        if (this.b >= 0) goto L74;
        if (f() == false) goto L70;
        int r20 = -this.b;
    L71:
        r19 = Math.max(r20, 0);
        goto L73
    L70:
        r20 = 0;
        goto L71
    L51:
        if (this.F == false) goto L55;
        if (f() == false) goto L55;
    L75:
        r18 = r18 + 1;
        goto L3
    L29:
        if (r3.getView() != r0) goto L44;
        if (isInEditMode() == true) goto L33;
    L37:
        boolean r21 = false;
    L38:
        View r22 = this.p0.getView();
        LayoutParams r23 = (LayoutParams) r22.getLayoutParams();
        int r24 = ((ViewGroup.MarginLayoutParams) r23).leftMargin;
        int r25 = ((ViewGroup.MarginLayoutParams) r23).topMargin + this.j0;
        int r26 = r22.getMeasuredWidth() + r24;
        int r27 = r22.getMeasuredHeight() + r25;
        if (r21 == false) goto L41;
    L43:
        r22.layout(r24, r25, r26, r27);
        goto L44
    L41:
        if (this.p0.getSpinnerStyle() != SpinnerStyle.Translate) goto L43;
        int r28 = this.f0;
        r25 = r25 - r28;
        r27 = r27 - r28;
        goto L43
    L33:
        if (this.F == false) goto L37;
        if (E() == false) goto L37;
        r21 = true;
        goto L38
    L7:
        if (r1.getView() != r0) goto L26;
        if (isInEditMode() == true) goto L11;
    L17:
        boolean r29 = false;
    L18:
        View r30 = this.r0.getView();
        LayoutParams r31 = (LayoutParams) r30.getLayoutParams();
        int r32 = ((ViewGroup.MarginLayoutParams) r31).leftMargin + r15;
        int r33 = ((ViewGroup.MarginLayoutParams) r31).topMargin + r16;
        int r34 = r30.getMeasuredWidth() + r32;
        int r35 = r30.getMeasuredHeight() + r33;
        if (r29 == true) goto L21;
    L25:
        r30.layout(r32, r33, r34, r35);
        goto L26
    L21:
        if (this.C == false) goto L23;
    L24:
        int r36 = this.f0;
        r33 = r33 + r36;
        r35 = r35 + r36;
        goto L25
    L23:
        if (this.p0.getSpinnerStyle() != SpinnerStyle.FixedBehind) goto L25;
    L11:
        if (this.F == false) goto L17;
        if (E() == false) goto L17;
        if (this.p0 == null) goto L17;
        r29 = true;
        goto L18
    }

    @Override // android.view.View
    protected void onMeasure(int r17, int r18) {
        if (isInEditMode() == true) goto L5;
    L7:
        boolean r3 = false;
    L8:
        int r5 = super.getChildCount();
        int r6 = 0;
        int r7 = 0;
    L9:
        if (r6 >= r5) goto L147;
        View r8 = super.getChildAt(r6);
        com.scwang.smartrefresh.layout.api.g r9 = this.p0;
        if (r9 != null) goto L13;
    L64:
        com.scwang.smartrefresh.layout.api.g r10 = this.q0;
        if (r10 != null) goto L67;
    L117:
        com.scwang.smartrefresh.layout.api.d r11 = this.r0;
        if (r11 == null) goto L146;
        if (r11.getView() != r8) goto L146;
        View r12 = this.r0.getView();
        LayoutParams r13 = (LayoutParams) r12.getLayoutParams();
        int r14 = ViewGroup.getChildMeasureSpec(r17, ((getPaddingLeft() + getPaddingRight()) + ((ViewGroup.MarginLayoutParams) r13).leftMargin) + ((ViewGroup.MarginLayoutParams) r13).rightMargin, ((ViewGroup.MarginLayoutParams) r13).width);
        int r15 = ((getPaddingTop() + getPaddingBottom()) + ((ViewGroup.MarginLayoutParams) r13).topMargin) + ((ViewGroup.MarginLayoutParams) r13).bottomMargin;
        if (r3 == true) goto L124;
    L132:
        int r16 = 0;
    L133:
        int r19 = r15 + r16;
        if (r3 == true) goto L136;
    L144:
        int r110 = 0;
    L145:
        r12.measure(r14, ViewGroup.getChildMeasureSpec(r18, r19 + r110, ((ViewGroup.MarginLayoutParams) r13).height));
        r7 = r7 + r12.getMeasuredHeight();
        goto L146
    L136:
        if (f() == false) goto L144;
        com.scwang.smartrefresh.layout.api.g r111 = this.q0;
        if (r111 == null) goto L144;
        if (this.D == false) goto L142;
    L143:
        r110 = this.h0;
        goto L145
    L142:
        if (r111.getSpinnerStyle() != SpinnerStyle.FixedBehind) goto L144;
    L124:
        if (E() == false) goto L132;
        com.scwang.smartrefresh.layout.api.g r112 = this.p0;
        if (r112 == null) goto L132;
        if (this.C == false) goto L130;
    L131:
        r16 = this.f0;
        goto L133
    L130:
        if (r112.getSpinnerStyle() != SpinnerStyle.FixedBehind) goto L132;
    L146:
        r6 = r6 + 1;
        goto L9
    L67:
        if (r10.getView() != r8) goto L117;
        View r20 = this.q0.getView();
        LayoutParams r113 = (LayoutParams) r20.getLayoutParams();
        int r114 = ViewGroup.getChildMeasureSpec(r17, ((ViewGroup.MarginLayoutParams) r113).leftMargin + ((ViewGroup.MarginLayoutParams) r113).rightMargin, ((ViewGroup.MarginLayoutParams) r113).width);
        if (this.i0.gteReplaceWith(DimensionStatus.XmlLayoutUnNotify) == false) goto L73;
    L70:
        int r115 = Math.max((this.h0 - ((ViewGroup.MarginLayoutParams) r113).topMargin) - ((ViewGroup.MarginLayoutParams) r113).bottomMargin, 0);
    L71:
        r20.measure(r114, View.MeasureSpec.makeMeasureSpec(r115, 1073741824));
    L103:
        if (this.q0.getSpinnerStyle() != SpinnerStyle.Scale) goto L110;
        if (r3 == true) goto L110;
        if (this.z == false) goto L108;
        int r116 = -this.b;
    L109:
        r20.measure(r114, View.MeasureSpec.makeMeasureSpec(Math.max((Math.max(0, r116) - ((ViewGroup.MarginLayoutParams) r113).topMargin) - ((ViewGroup.MarginLayoutParams) r113).bottomMargin, 0), 1073741824));
        goto L110
    L108:
        r116 = 0;
    L110:
        DimensionStatus r117 = this.i0;
        if (r117.notified == true) goto L113;
        this.i0 = r117.notified();
        com.scwang.smartrefresh.layout.api.g r118 = this.q0;
        com.scwang.smartrefresh.layout.api.h r119 = this.u0;
        int r120 = this.h0;
        r118.b(r119, r120, (int) (this.m0 * r120));
    L113:
        if (r3 == false) goto L117;
        if (f() == false) goto L117;
        r7 = r7 + r20.getMeasuredHeight();
        goto L117
    L73:
        if (this.q0.getSpinnerStyle() == SpinnerStyle.MatchLayout) goto L75;
        int r121 = ((ViewGroup.MarginLayoutParams) r113).height;
        if (r121 <= 0) goto L90;
        DimensionStatus r122 = this.i0;
        DimensionStatus r123 = DimensionStatus.XmlExactUnNotify;
        if (r122.canReplaceWith(r123) == false) goto L88;
        this.h0 = (((ViewGroup.MarginLayoutParams) r113).height + ((ViewGroup.MarginLayoutParams) r113).topMargin) + ((ViewGroup.MarginLayoutParams) r113).bottomMargin;
        this.i0 = r123;
    L88:
        r115 = ((ViewGroup.MarginLayoutParams) r113).height;
        goto L71
    L90:
        if (r121 != (-2)) goto L99;
        r20.measure(r114, View.MeasureSpec.makeMeasureSpec(Math.max((View.MeasureSpec.getSize(r18) - ((ViewGroup.MarginLayoutParams) r113).topMargin) - ((ViewGroup.MarginLayoutParams) r113).bottomMargin, 0), Integer.MIN_VALUE));
        int r124 = r20.getMeasuredHeight();
        if (r124 <= 0) goto L96;
        DimensionStatus r125 = this.i0;
        DimensionStatus r126 = DimensionStatus.XmlWrapUnNotify;
        if (r125.canReplaceWith(r126) == false) goto L96;
        this.i0 = r126;
        this.h0 = (r20.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r113).topMargin) + ((ViewGroup.MarginLayoutParams) r113).bottomMargin;
    L96:
        if (r124 > 0) goto L103;
    L99:
        if (r121 == (-1)) goto L70;
        r20.measure(r114, r18);
        goto L103
    L75:
        if (this.i0.notified == true) goto L77;
        super.measureChild(r20, r114, View.MeasureSpec.makeMeasureSpec((View.MeasureSpec.getSize(r18) - ((ViewGroup.MarginLayoutParams) r113).topMargin) - ((ViewGroup.MarginLayoutParams) r113).bottomMargin, Integer.MIN_VALUE));
        int r127 = r20.getMeasuredHeight();
    L78:
        r20.measure(r114, View.MeasureSpec.makeMeasureSpec((View.MeasureSpec.getSize(r18) - ((ViewGroup.MarginLayoutParams) r113).topMargin) - ((ViewGroup.MarginLayoutParams) r113).bottomMargin, 1073741824));
        if (r127 <= 0) goto L103;
        if (r127 == r20.getMeasuredHeight()) goto L103;
        this.f0 = (r127 + ((ViewGroup.MarginLayoutParams) r113).topMargin) + ((ViewGroup.MarginLayoutParams) r113).bottomMargin;
        goto L103
    L77:
        r127 = 0;
        goto L78
    L13:
        if (r9.getView() != r8) goto L64;
        View r21 = this.p0.getView();
        LayoutParams r128 = (LayoutParams) r21.getLayoutParams();
        int r129 = ViewGroup.getChildMeasureSpec(r17, ((ViewGroup.MarginLayoutParams) r128).leftMargin + ((ViewGroup.MarginLayoutParams) r128).rightMargin, ((ViewGroup.MarginLayoutParams) r128).width);
        if (this.g0.gteReplaceWith(DimensionStatus.XmlLayoutUnNotify) == false) goto L20;
        int r130 = (this.f0 - ((ViewGroup.MarginLayoutParams) r128).bottomMargin) - ((ViewGroup.MarginLayoutParams) r128).topMargin;
    L17:
        int r131 = Math.max(r130, 0);
    L18:
        r21.measure(r129, View.MeasureSpec.makeMeasureSpec(r131, 1073741824));
    L50:
        if (this.p0.getSpinnerStyle() != SpinnerStyle.Scale) goto L57;
        if (r3 == true) goto L57;
        if (E() == false) goto L55;
        int r132 = this.b;
    L56:
        r21.measure(r129, View.MeasureSpec.makeMeasureSpec(Math.max((Math.max(0, r132) - ((ViewGroup.MarginLayoutParams) r128).bottomMargin) - ((ViewGroup.MarginLayoutParams) r128).topMargin, 0), 1073741824));
        goto L57
    L55:
        r132 = 0;
    L57:
        DimensionStatus r133 = this.g0;
        if (r133.notified == true) goto L60;
        this.g0 = r133.notified();
        com.scwang.smartrefresh.layout.api.g r134 = this.p0;
        com.scwang.smartrefresh.layout.api.h r135 = this.u0;
        int r136 = this.f0;
        r134.b(r135, r136, (int) (this.l0 * r136));
    L60:
        if (r3 == false) goto L64;
        if (E() == false) goto L64;
        r7 = r7 + r21.getMeasuredHeight();
        goto L64
    L20:
        if (this.p0.getSpinnerStyle() == SpinnerStyle.MatchLayout) goto L22;
        int r137 = ((ViewGroup.MarginLayoutParams) r128).height;
        if (r137 <= 0) goto L37;
        DimensionStatus r138 = this.g0;
        DimensionStatus r139 = DimensionStatus.XmlExactUnNotify;
        if (r138.canReplaceWith(r139) == false) goto L35;
        this.f0 = (((ViewGroup.MarginLayoutParams) r128).height + ((ViewGroup.MarginLayoutParams) r128).bottomMargin) + ((ViewGroup.MarginLayoutParams) r128).topMargin;
        this.g0 = r139;
    L35:
        r131 = ((ViewGroup.MarginLayoutParams) r128).height;
        goto L18
    L37:
        if (r137 != (-2)) goto L46;
        r21.measure(r129, View.MeasureSpec.makeMeasureSpec(Math.max((View.MeasureSpec.getSize(r18) - ((ViewGroup.MarginLayoutParams) r128).bottomMargin) - ((ViewGroup.MarginLayoutParams) r128).topMargin, 0), Integer.MIN_VALUE));
        int r140 = r21.getMeasuredHeight();
        if (r140 <= 0) goto L43;
        DimensionStatus r141 = this.g0;
        DimensionStatus r142 = DimensionStatus.XmlWrapUnNotify;
        if (r141.canReplaceWith(r142) == false) goto L43;
        this.g0 = r142;
        int r143 = r21.getMeasuredHeight();
    L29:
        this.f0 = (r143 + ((ViewGroup.MarginLayoutParams) r128).bottomMargin) + ((ViewGroup.MarginLayoutParams) r128).topMargin;
    L43:
        if (r140 > 0) goto L50;
    L47:
        r130 = (this.f0 - ((ViewGroup.MarginLayoutParams) r128).bottomMargin) - ((ViewGroup.MarginLayoutParams) r128).topMargin;
        goto L17
    L46:
        if (r137 == (-1)) goto L47;
        r21.measure(r129, r18);
        goto L50
    L22:
        if (this.g0.notified == true) goto L24;
        super.measureChild(r21, r129, View.MeasureSpec.makeMeasureSpec(Math.max((View.MeasureSpec.getSize(r18) - ((ViewGroup.MarginLayoutParams) r128).bottomMargin) - ((ViewGroup.MarginLayoutParams) r128).topMargin, 0), Integer.MIN_VALUE));
        r143 = r21.getMeasuredHeight();
    L25:
        r21.measure(r129, View.MeasureSpec.makeMeasureSpec(Math.max((View.MeasureSpec.getSize(r18) - ((ViewGroup.MarginLayoutParams) r128).bottomMargin) - ((ViewGroup.MarginLayoutParams) r128).topMargin, 0), 1073741824));
        if (r143 <= 0) goto L50;
        if (r143 == r21.getMeasuredHeight()) goto L50;
    L24:
        r143 = 0;
        goto L25
    L147:
        super.setMeasuredDimension(View.resolveSize(super.getSuggestedMinimumWidth(), r17), View.resolveSize(r7, r18));
        this.k = getMeasuredWidth() / 2;
        return;
    L5:
        if (this.F == false) goto L7;
        r3 = true;
        goto L8
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(@NonNull View r1, float r2, float r3, boolean r4) {
        return this.d0.a(r2, r3, r4);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(@NonNull View r1, float r2, float r3) {
        if (this.D0 == false) goto L7;
        if (r3 <= 0.0f) goto L7;
    L12:
        return true;
    L7:
        if (d0(Float.valueOf(-r3)) == true) goto L12;
        if (this.d0.b(r2, r3) == true) goto L12;
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(@NonNull View r3, int r4, int r5, @NonNull int[] r6) {
        int r7 = this.a0;
        int r1 = 0;
        if ((r5 * r7) > 0) goto L5;
        if (r5 > 0) goto L19;
    L21:
        this.d0.c(r4, r5 - r1, r6, null);
        r6[1] = r6[1] + r1;
        return;
    L19:
        if (this.D0 == false) goto L21;
        int r8 = r7 - r5;
        this.a0 = r8;
        F(r8);
        r1 = r5;
        goto L21
    L5:
        if (Math.abs(r5) <= Math.abs(this.a0)) goto L7;
        int r9 = this.a0;
        this.a0 = 0;
        r1 = r9;
    L8:
        F(this.a0);
        RefreshState r10 = this.x0;
        if (r10.isOpening == true) goto L13;
        if (r10 != RefreshState.None) goto L21;
    L13:
        if (this.b <= 0) goto L15;
        com.scwang.smartrefresh.layout.api.h r11 = this.u0;
        RefreshState r0 = RefreshState.PullDownToRefresh;
    L16:
        r11.d(r0);
        goto L21
    L15:
        r11 = this.u0;
        r0 = RefreshState.PullUpToLoad;
        goto L16
    L7:
        this.a0 -= r5;
        r1 = r5;
        goto L8
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(@NonNull View r7, int r8, int r9, int r10, int r11) {
        this.d0.f(r8, r9, r10, r11, this.c0);
        int r12 = r11 + this.c0[1];
        if (r12 != 0) goto L5;
        return;
    L5:
        if (this.H == true) goto L13;
        if (r12 < 0) goto L8;
    L9:
        if (r12 > 0) goto L11;
        return;
    L11:
        if (f() == true) goto L13;
        return;
    L8:
        if (E() == false) goto L9;
    L13:
        if (this.x0 != RefreshState.None) goto L19;
        com.scwang.smartrefresh.layout.api.h r13 = this.u0;
        if (r12 <= 0) goto L17;
        RefreshState r14 = RefreshState.PullUpToLoad;
    L18:
        r13.d(r14);
        goto L19
    L17:
        r14 = RefreshState.PullDownToRefresh;
    L19:
        int r15 = this.a0 - r12;
        this.a0 = r15;
        F(r15);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(@NonNull View r2, @NonNull View r3, int r4) {
        this.e0.b(r2, r3, r4);
        this.d0.p(r4 & 2);
        this.a0 = this.b;
        this.b0 = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.s0
    public boolean onStartNestedScroll(@NonNull View r2, @NonNull View r3, int r4) {
        if (isEnabled() == true) goto L5;
    L9:
        boolean r5 = false;
    L10:
        if (r5 == true) goto L12;
    L18:
        return false;
    L12:
        if (this.H == false) goto L14;
        return true;
    L14:
        if (E() == false) goto L16;
        return true;
    L16:
        if (f() == false) goto L18;
        return true;
    L5:
        if (isNestedScrollingEnabled() == false) goto L9;
        if ((r4 & 2) == 0) goto L9;
        r5 = true;
        goto L10
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(@NonNull View r2) {
        this.e0.d(r2);
        this.b0 = false;
        this.a0 = 0;
        H();
        this.d0.r();
    }

    public boolean p() {
        if (this.t0 != null) goto L5;
        int r0 = 400;
    L6:
        int r1 = this.g;
        float r3 = (this.l0 / 2.0f) + 0.5f;
        int r4 = this.f0;
        float r5 = (r3 * r4) * 1.0f;
        if (r4 != 0) goto L10;
        r4 = 1;
    L10:
        return q(r0, r1, r5 / r4);
    L5:
        r0 = 0;
        goto L6
    }

    @Override // android.view.View
    public boolean post(@NonNull Runnable r5) {
        Handler r0 = this.t0;
        if (r0 != null) goto L10;
        List<com.scwang.smartrefresh.layout.util.a> r1 = this.v0;
        if (r1 != null) goto L7;
        r1 = new ArrayList();
    L7:
        this.v0 = r1;
        r1.add(new com.scwang.smartrefresh.layout.util.a(r5, 0));
        return false;
    L10:
        return r0.post(new com.scwang.smartrefresh.layout.util.a(r5, 0));
    }

    @Override // android.view.View
    public boolean postDelayed(@NonNull Runnable r5, long r6) {
        if (r6 != 0) goto L6;
        new com.scwang.smartrefresh.layout.util.a(r5, 0).run();
        return true;
    L6:
        Handler r2 = this.t0;
        if (r2 != null) goto L14;
        List<com.scwang.smartrefresh.layout.util.a> r0 = this.v0;
        if (r0 != null) goto L11;
        r0 = new ArrayList();
    L11:
        this.v0 = r0;
        r0.add(new com.scwang.smartrefresh.layout.util.a(r5, r6));
        return false;
    L14:
        return r2.postDelayed(new com.scwang.smartrefresh.layout.util.a(r5, 0), r6);
    }

    public boolean q(int r3, int r4, float r5) {
        if (this.w0 == RefreshState.None) goto L5;
        return false;
    L5:
        if (E() == false) goto L18;
        ValueAnimator r0 = this.H0;
        if (r0 == null) goto L9;
        r0.cancel();
    L9:
        a r1 = new a(this, r5, r4);
        if (r3 <= 0) goto L12;
        this.H0 = new ValueAnimator();
        postDelayed(r1, r3);
        return true;
    L12:
        r1.run();
        return true;
    L18:
        return false;
    }

    public SmartRefreshLayout r() {
        return s(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.y0))));
    }

    public SmartRefreshLayout s(int r3) {
        return t(r3, true, false);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean r2) {
        this.R = true;
        this.d0.n(r2);
    }

    protected void setViceState(RefreshState r3) {
        RefreshState r0 = this.w0;
        if (r0.isDragging == false) goto L8;
        if (r0.isHeader == r3.isHeader) goto L8;
        G(RefreshState.None);
    L8:
        if (this.x0 == r3) goto L11;
        this.x0 = r3;
        return;
    }

    public SmartRefreshLayout t(int r2, boolean r3, boolean r4) {
        l r0 = new l(this, r3, r4);
        if (r2 > 0) goto L5;
        long r5 = 1;
    L6:
        postDelayed(r0, r5);
        return this;
    L5:
        r5 = r2;
        goto L6
    }

    public SmartRefreshLayout u(boolean r5) {
        long r0 = System.currentTimeMillis() - this.y0;
        if (r5 == false) goto L5;
        int r1 = Math.max(0, 300 - ((int) r0));
    L7:
        return t(r1, r5, false);
    L5:
        r1 = 0;
        goto L7
    }

    public SmartRefreshLayout v() {
        return t(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.y0))), true, true);
    }

    public SmartRefreshLayout w() {
        return x(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.y0))));
    }

    public SmartRefreshLayout x(int r2) {
        return y(r2, true);
    }

    public SmartRefreshLayout y(int r2, boolean r3) {
        k r0 = new k(this, r3);
        if (r2 > 0) goto L5;
        long r4 = 1;
    L6:
        postDelayed(r0, r4);
        return this;
    L5:
        r4 = r2;
        goto L6
    }

    public SmartRefreshLayout z(boolean r5) {
        long r0 = System.currentTimeMillis() - this.y0;
        int r2 = 0;
        if (r5 == false) goto L6;
        r2 = Math.max(0, 300 - ((int) r0));
    L6:
        return y(r2, r5);
    }
}
