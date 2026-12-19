package com.yy.hiyo.camera.album.gestures;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.widget.OverScroller;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class c implements View.OnTouchListener {

    @NotNull
    public static final b I = null;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @NotNull
    private static final PointF f919J = null;

    @NotNull
    private static final RectF K = null;

    @NotNull
    private static final float[] L = null;

    @NotNull
    private final f A;

    @NotNull
    private final j B;

    @NotNull
    private final j C;

    @NotNull
    private final j D;

    @NotNull
    private final Handler E;

    @NotNull
    private final i F;

    @NotNull
    private final j G;

    @NotNull
    private final k H;

    @NotNull
    private final View a;
    private final int b;
    private final int c;
    private final int d;

    @Nullable
    private d f;

    @NotNull
    private final ArrayList<e> g;

    @NotNull
    private final a h;

    @NotNull
    private final GestureDetector i;

    @NotNull
    private final ScaleGestureDetector j;

    @NotNull
    private final g k;
    private boolean l;
    private boolean m;
    private boolean n;
    private boolean o;
    private boolean p;
    private float q;
    private float r;
    private float s;
    private float t;
    private boolean u;
    private boolean v;
    private boolean w;
    private boolean x;

    @NotNull
    private final OverScroller y;

    @NotNull
    private final com.yy.hiyo.camera.album.gestures.a z;

    private final class a implements Runnable {

        @NotNull
        private final View a;
        private final long b;
        final /* synthetic */ c c;

        public a(@NotNull c r2, View r3) {
            Intrinsics.checkNotNullParameter(r3, "view");
            this.c = r2;
            this.a = r3;
            this.b = 10;
        }

        private final void b() {
            this.a.removeCallbacks(this);
            this.a.postOnAnimationDelayed(this, this.b);
        }

        public final boolean a() {
            boolean r1 = true;
            boolean r2 = false;
            if (c.d(this.c).isFinished() == true) goto L16;
            int r0 = c.d(this.c).getCurrX();
            int r3 = c.d(this.c).getCurrY();
            if (c.d(this.c).computeScrollOffset() == false) goto L10;
            int r4 = c.d(this.c).getCurrX() - r0;
            int r5 = c.d(this.c).getCurrY() - r3;
            if (c.o(this.c, r4, r5) == true) goto L9;
            c.A(this.c);
        L9:
            boolean r6 = true;
        L12:
            if (c.d(this.c).isFinished() == false) goto L14;
            c.n(this.c, false);
        L14:
            r2 = r6;
            goto L16
        L10:
            r6 = false;
        L16:
            if (c.h(this.c).e() == true) goto L31;
            c.h(this.c).a();
            float r10 = c.h(this.c).c();
            if (Float.isNaN(c.e(this.c)) == false) goto L20;
        L27:
            com.yy.hiyo.camera.album.gestures.e.a.d(this.c.G(), c.i(this.c), c.g(this.c), r10);
        L29:
            if (c.h(this.c).e() == false) goto L32;
            c.z(this.c);
        L32:
            if (r1 == false) goto L34;
            c.j(this.c);
        L34:
            return r1;
        L20:
            if (Float.isNaN(c.f(this.c)) == true) goto L27;
            if (Float.isNaN(c.b(this.c)) == true) goto L27;
            if (Float.isNaN(c.c(this.c)) == true) goto L27;
            com.yy.hiyo.camera.album.gestures.e.a.c(this.c.G(), c.i(this.c), c.e(this.c), c.f(this.c), c.g(this.c), c.b(this.c), c.c(this.c), r10);
            goto L29
        L31:
            r1 = r2;
            goto L32
        }

        public final void c() {
            b();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a() == false) goto L6;
            b();
            return;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.camera.album.gestures.c$c, reason: collision with other inner class name */
    private final class GestureDetectorOnGestureListenerC1189c implements GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener, ScaleGestureDetector.OnScaleGestureListener, g.b {
        final /* synthetic */ c a;

        public GestureDetectorOnGestureListenerC1189c(c r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.camera.album.gestures.g.b
        public void a(@NotNull g r2) {
            Intrinsics.checkNotNullParameter(r2, "detector");
            c.s(this.a);
        }

        @Override // com.yy.hiyo.camera.album.gestures.g.b
        public boolean b(@NotNull g r2) {
            Intrinsics.checkNotNullParameter(r2, "detector");
            return c.r(this.a);
        }

        @Override // com.yy.hiyo.camera.album.gestures.g.b
        public boolean c(@NotNull g r2) {
            Intrinsics.checkNotNullParameter(r2, "detector");
            return c.q(this.a, r2);
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(@NotNull MotionEvent r2) {
            Intrinsics.checkNotNullParameter(r2, "event");
            return false;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(@NotNull MotionEvent r2) {
            Intrinsics.checkNotNullParameter(r2, "event");
            return c.k(this.a, r2);
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onDown(@NotNull MotionEvent r2) {
            Intrinsics.checkNotNullParameter(r2, "event");
            return c.l(this.a, r2);
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onFling(@Nullable MotionEvent r1, @NotNull MotionEvent r2, float r3, float r4) {
            Intrinsics.checkNotNullParameter(r2, "e2");
            return c.m(this.a, r3, r4);
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onLongPress(@NotNull MotionEvent r2) {
            Intrinsics.checkNotNullParameter(r2, "event");
            c.p(this.a, r2);
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(@NotNull ScaleGestureDetector r2) {
            Intrinsics.checkNotNullParameter(r2, "detector");
            return c.t(this.a, r2);
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(@NotNull ScaleGestureDetector r2) {
            Intrinsics.checkNotNullParameter(r2, "detector");
            return c.u(this.a);
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(@NotNull ScaleGestureDetector r2) {
            Intrinsics.checkNotNullParameter(r2, "detector");
            c.v(this.a);
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onScroll(@Nullable MotionEvent r2, @NotNull MotionEvent r3, float r4, float r5) {
            Intrinsics.checkNotNullParameter(r3, "e2");
            return c.w(this.a, r2, r3, r4, r5);
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onShowPress(@NotNull MotionEvent r2) {
            Intrinsics.checkNotNullParameter(r2, "event");
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(@NotNull MotionEvent r2) {
            Intrinsics.checkNotNullParameter(r2, "event");
            return c.x(this.a, r2);
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(@NotNull MotionEvent r2) {
            Intrinsics.checkNotNullParameter(r2, "event");
            return c.y(this.a, r2);
        }
    }

    public interface d {
        void a(@NotNull MotionEvent r1);

        boolean onDoubleTap(@NotNull MotionEvent r1);

        void onDown(@NotNull MotionEvent r1);

        void onLongPress(@NotNull MotionEvent r1);

        boolean onSingleTapConfirmed(@NotNull MotionEvent r1);

        boolean onSingleTapUp(@NotNull MotionEvent r1);
    }

    public interface e {
        void a(@NotNull j r1);
    }

    static {
        I = new b(null);
        f919J = new PointF();
        K = new RectF();
        L = new float[2];
    }

    public c(@NotNull View r5) {
        Intrinsics.checkNotNullParameter(r5, "targetView");
        this.a = r5;
        this.g = new ArrayList();
        this.q = Float.NaN;
        this.r = Float.NaN;
        this.s = Float.NaN;
        this.t = Float.NaN;
        this.B = new j();
        this.C = new j();
        this.D = new j();
        this.E = new Handler(Looper.getMainLooper());
        this.G = new j();
        Context r0 = r5.getContext();
        i r1 = new i();
        this.F = r1;
        this.H = new k(r1);
        this.h = new a(this, r5);
        GestureDetectorOnGestureListenerC1189c r6 = new GestureDetectorOnGestureListenerC1189c(this);
        this.i = new GestureDetector(r0, r6);
        Intrinsics.checkNotNullExpressionValue(r0, "context");
        this.j = new h(r0, r6);
        this.k = new g(r6);
        this.y = new OverScroller(r0);
        this.z = new com.yy.hiyo.camera.album.gestures.a();
        this.A = new f(r1);
        ViewConfiguration r7 = ViewConfiguration.get(r0);
        this.b = r7.getScaledTouchSlop();
        this.c = r7.getScaledMinimumFlingVelocity();
        this.d = r7.getScaledMaximumFlingVelocity();
    }

    public static final /* synthetic */ void A(c r0) {
        r0.j0();
    }

    private final void C() {
        D(this.G, true);
    }

    private final void D(j r5, boolean r6) {
        if (r5 != null) goto L4;
        return;
    L4:
        j r0 = null;
        if (r6 == false) goto L7;
        r0 = this.H.g(r5, this.D, this.q, this.r);
    L7:
        if (r0 == null) goto L11;
        r5 = r0;
    L11:
        if (Intrinsics.c(r5, this.G) == false) goto L13;
        return;
    L13:
        i0();
        this.x = r6;
        this.B.j(this.G);
        this.C.j(r5);
        if (Float.isNaN(this.q) == false) goto L16;
    L18:
        this.z.f(0.0f, 1.0f);
        this.h.c();
        return;
    L16:
        if (Float.isNaN(this.r) == true) goto L18;
        float[] r7 = L;
        r7[0] = this.q;
        r7[1] = this.r;
        com.yy.hiyo.camera.album.gestures.e.a.a(r7, this.B, this.C);
        this.s = r7[0];
        this.t = r7[1];
        goto L18
    }

    static /* synthetic */ void E(c r0, j r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = true;
    L5:
        r0.D(r1, r2);
    }

    private final int I(float r3) {
        if (Math.abs(r3) >= this.c) goto L6;
        return 0;
    L6:
        if (Math.abs(r3) < this.d) goto L9;
        return ((int) Math.signum(r3)) * this.d;
    L9:
        return Math.round(r3);
    }

    private final void J() {
        Iterator<T> r0 = this.g.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((e) r0.next()).a(this.G);
        goto L4
    L6:
        K();
    }

    private final void K() {
        this.D.j(this.G);
        Iterator<T> r0 = this.g.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((e) r0.next()).a(this.G);
        goto L4
    }

    private final boolean L(MotionEvent r6) {
        if (this.F.j() == true) goto L6;
        return false;
    L6:
        if (r6.getActionMasked() == 1) goto L9;
        return false;
    L9:
        if (this.o == false) goto L11;
        return false;
    L11:
        d r0 = this.f;
        if (r0 != null) goto L14;
    L16:
        boolean r1 = false;
    L17:
        if (r1 == false) goto L19;
        return true;
    L19:
        E(this, this.H.i(this.G, r6.getX(), r6.getY()), false, 2, null);
        return true;
    L14:
        if (r0.onDoubleTap(r6) != true) goto L16;
        r1 = true;
        goto L17
    }

    private final boolean M(MotionEvent r3) {
        this.m = false;
        j0();
        d r1 = this.f;
        if (r1 == null) goto L5;
        r1.onDown(r3);
    L5:
        return false;
    }

    private final boolean N(float r13, float r14) {
        if (this.z.e() == true) goto L6;
        return false;
    L6:
        j0();
        this.A.f(this.G).b(this.G.d(), this.G.e());
        this.y.fling(Math.round(this.G.d()), Math.round(this.G.e()), I(r13 * 0.9f), I(r14 * 0.9f), Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        this.h.c();
        return true;
    }

    private final void O(boolean r1) {
        if (r1 == true) goto L4;
        C();
    L4:
        h0();
    }

    private final boolean P(int r5, int r6) {
        float r0 = this.G.d();
        float r1 = this.G.e();
        f r2 = this.A;
        PointF r3 = f919J;
        r2.e(r5 + r0, r6 + r1, r3);
        float r7 = r3.x;
        float r8 = r3.y;
        this.G.l(r7, r8);
        j.a r4 = j.g;
        if (r4.b(r0, r7) == true) goto L5;
    L8:
        return true;
    L5:
        if (r4.b(r1, r8) == false) goto L8;
        return false;
    }

    private final void R(MotionEvent r2) {
        if (this.F.d() == false) goto L8;
        this.a.performLongClick();
        d r0 = this.f;
        if (r0 == null) goto L9;
        r0.onLongPress(r2);
        return;
    L9:
        return;
    }

    private final boolean S(g r4) {
        if (this.F.k() == true) goto L5;
        return false;
    L5:
        if (this.z.e() == false) goto L11;
        this.q = r4.c();
        this.r = r4.d();
        this.G.g(r4.e(), this.q, this.r);
        this.u = true;
        return true;
    L11:
        return false;
    }

    private final boolean T() {
        boolean r0 = this.F.k();
        this.p = r0;
        return r0;
    }

    private final void U() {
        this.p = false;
        this.w = true;
    }

    private final boolean V(ScaleGestureDetector r4) {
        if (this.F.l() == true) goto L5;
        return false;
    L5:
        if (this.z.e() == false) goto L11;
        float r0 = r4.getScaleFactor();
        this.q = r4.getFocusX();
        float r5 = r4.getFocusY();
        this.r = r5;
        this.G.n(r0, this.q, r5);
        this.u = true;
        return true;
    L11:
        return false;
    }

    private final boolean W() {
        boolean r0 = this.F.l();
        this.o = r0;
        return r0;
    }

    private final void X() {
        this.o = false;
        this.v = true;
    }

    private final boolean Y(MotionEvent r5, MotionEvent r6, float r7, float r8) {
        if (this.z.e() == false) goto L23;
        if (r5 == null) goto L23;
        if (this.n == true) goto L19;
        if (Math.abs(r6.getX() - r5.getX()) <= this.b) goto L11;
    L14:
        boolean r9 = true;
    L15:
        this.n = r9;
        if (r9 == false) goto L19;
        return false;
    L11:
        if (Math.abs(r6.getY() - r5.getY()) > this.b) goto L14;
        r9 = false;
    L19:
        if (this.n == false) goto L22;
        this.G.k(-r7, -r8);
        this.u = true;
    L22:
        return this.n;
    L23:
        return false;
    }

    private final boolean Z(MotionEvent r2) {
        if (this.F.j() == false) goto L5;
        this.a.performClick();
    L5:
        d r0 = this.f;
        if (r0 != null) goto L10;
        return false;
    L10:
        return r0.onSingleTapConfirmed(r2);
    }

    public static /* synthetic */ void a(c r0) {
        d0(r0);
    }

    private final boolean a0(MotionEvent r2) {
        if (this.F.j() == true) goto L5;
        this.a.performClick();
    L5:
        d r0 = this.f;
        if (r0 != null) goto L10;
        return false;
    L10:
        return r0.onSingleTapUp(r2);
    }

    public static final /* synthetic */ float b(c r0) {
        return r0.s;
    }

    private final void b0() {
        this.x = false;
        this.q = Float.NaN;
        this.r = Float.NaN;
    }

    public static final /* synthetic */ float c(c r0) {
        return r0.t;
    }

    private final boolean c0(View r12, MotionEvent r13) {
        MotionEvent r14 = MotionEvent.obtain(r13);
        r14.offsetLocation(-r12.getPaddingLeft(), -r12.getPaddingTop());
        this.i.setIsLongpressEnabled(r12.isLongClickable());
        boolean r0 = this.i.onTouchEvent(r14);
        this.j.onTouchEvent(r14);
        g r1 = this.k;
        Intrinsics.checkNotNullExpressionValue(r14, "viewportEvent");
        r1.f(r14);
        if (r0 == false) goto L5;
    L10:
        boolean r2 = true;
    L11:
        this.E.removeCallbacksAndMessages(null);
        this.E.postDelayed(new com.yy.hiyo.camera.album.gestures.b(this), 200);
        if (this.u == false) goto L17;
        this.u = false;
        this.H.f(this.G, this.D, this.q, this.r, true, false);
        if (Intrinsics.c(this.G, this.D) == true) goto L17;
        K();
    L17:
        if (this.v == false) goto L19;
    L20:
        this.v = false;
        this.w = false;
        D(this.H.g(this.G, this.D, this.q, this.r), false);
    L22:
        if (r14.getActionMasked() != 1) goto L24;
    L25:
        e0(r14);
        if (this.y.isFinished() == false) goto L29;
        h0();
    L29:
        if (this.m == false) goto L31;
    L35:
        r14.recycle();
        return r2;
    L31:
        if (g0(r14) == false) goto L35;
        this.m = true;
        ViewParent r15 = r12.getParent();
        if (r15 == null) goto L35;
        r15.requestDisallowInterceptTouchEvent(true);
        goto L35
    L24:
        if (r14.getActionMasked() != 3) goto L29;
    L19:
        if (this.w == false) goto L22;
    L5:
        if (this.o == true) goto L10;
        if (this.p == true) goto L10;
        r2 = false;
        goto L11
    }

    public static final /* synthetic */ OverScroller d(c r0) {
        return r0.y;
    }

    private static final void d0(c r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.y.isFinished() == false) goto L6;
        r1.h0();
        return;
    }

    public static final /* synthetic */ float e(c r0) {
        return r0.q;
    }

    private final void e0(MotionEvent r2) {
        this.n = false;
        this.o = false;
        this.p = false;
        if (this.y.isFinished() == true) goto L5;
    L7:
        d r0 = this.f;
        if (r0 == null) goto L11;
        r0.a(r2);
        return;
    L11:
        return;
    L5:
        if (this.x == true) goto L7;
        C();
        goto L7
    }

    public static final /* synthetic */ float f(c r0) {
        return r0.r;
    }

    public static final /* synthetic */ j g(c r0) {
        return r0.C;
    }

    private final boolean g0(MotionEvent r5) {
        int r6 = r5.getActionMasked();
        if (r6 != 0) goto L5;
    L16:
        k r7 = this.H;
        j r2 = this.G;
        RectF r3 = K;
        r7.d(r2, r3);
        j.a r8 = j.g;
        if (r8.a(r3.width()) <= 0) goto L19;
    L22:
        boolean r9 = true;
    L23:
        if (r9 == false) goto L25;
        return true;
    L25:
        return false;
    L19:
        if (r8.a(r3.height()) > 0) goto L22;
        r9 = false;
        goto L23
    L5:
        if (r6 == 2) goto L16;
        if (r6 != 5) goto L25;
        if (this.F.l() == false) goto L12;
        return true;
    L12:
        if (this.F.k() == true) goto L27;
        return false;
    L27:
        return true;
    }

    public static final /* synthetic */ com.yy.hiyo.camera.album.gestures.a h(c r0) {
        return r0.z;
    }

    private final void h0() {
        this.E.removeCallbacksAndMessages(null);
    }

    public static final /* synthetic */ j i(c r0) {
        return r0.B;
    }

    private final void i0() {
        k0();
        j0();
    }

    public static final /* synthetic */ void j(c r0) {
        r0.K();
    }

    private final void j0() {
        if (this.y.isFinished() == true) goto L6;
        this.y.forceFinished(true);
        O(true);
        return;
    }

    public static final /* synthetic */ boolean k(c r0, MotionEvent r1) {
        return r0.L(r1);
    }

    private final void k0() {
        if (this.z.e() == true) goto L6;
        this.z.b();
        b0();
        return;
    }

    public static final /* synthetic */ boolean l(c r0, MotionEvent r1) {
        return r0.M(r1);
    }

    public static final /* synthetic */ boolean m(c r0, float r1, float r2) {
        return r0.N(r1, r2);
    }

    public static final /* synthetic */ void n(c r0, boolean r1) {
        r0.O(r1);
    }

    public static final /* synthetic */ boolean o(c r0, int r1, int r2) {
        return r0.P(r1, r2);
    }

    public static final /* synthetic */ void p(c r0, MotionEvent r1) {
        r0.R(r1);
    }

    public static final /* synthetic */ boolean q(c r0, g r1) {
        return r0.S(r1);
    }

    public static final /* synthetic */ boolean r(c r0) {
        return r0.T();
    }

    public static final /* synthetic */ void s(c r0) {
        r0.U();
    }

    public static final /* synthetic */ boolean t(c r0, ScaleGestureDetector r1) {
        return r0.V(r1);
    }

    public static final /* synthetic */ boolean u(c r0) {
        return r0.W();
    }

    public static final /* synthetic */ void v(c r0) {
        r0.X();
    }

    public static final /* synthetic */ boolean w(c r0, MotionEvent r1, MotionEvent r2, float r3, float r4) {
        return r0.Y(r1, r2, r3, r4);
    }

    public static final /* synthetic */ boolean x(c r0, MotionEvent r1) {
        return r0.Z(r1);
    }

    public static final /* synthetic */ boolean y(c r0, MotionEvent r1) {
        return r0.a0(r1);
    }

    public static final /* synthetic */ void z(c r0) {
        r0.b0();
    }

    public final void B(@NotNull e r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.g.add(r2);
    }

    @NotNull
    public final i F() {
        return this.F;
    }

    @NotNull
    public final j G() {
        return this.G;
    }

    @NotNull
    public final k H() {
        return this.H;
    }

    public final boolean Q(@NotNull View r2, @NotNull MotionEvent r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        Intrinsics.checkNotNullParameter(r3, "event");
        this.l = true;
        return c0(r2, r3);
    }

    public final void f0() {
        i0();
        if (this.H.e(this.G) == false) goto L5;
        J();
        return;
    L5:
        K();
    }

    public final void l0() {
        this.H.b(this.G);
        this.H.b(this.D);
        this.H.b(this.B);
        this.H.b(this.C);
        if (this.H.j(this.G) == false) goto L5;
        J();
        return;
    L5:
        K();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(@NotNull View r2, @NotNull MotionEvent r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        Intrinsics.checkNotNullParameter(r3, "event");
        if (this.l == true) goto L5;
        c0(r2, r3);
    L5:
        this.l = false;
        return this.F.d();
    }
}
