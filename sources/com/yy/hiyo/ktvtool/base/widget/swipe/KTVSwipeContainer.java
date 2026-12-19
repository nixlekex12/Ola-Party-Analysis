package com.yy.hiyo.ktvtool.base.widget.swipe;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class KTVSwipeContainer extends YYConstraintLayout {

    @NotNull
    public static final a C = null;
    private boolean A;
    private boolean B;
    private boolean d;
    private int f;
    private int g;
    private int h;

    @Nullable
    private com.yy.hiyo.ktvtool.base.widget.swipe.a i;
    private float j;
    private float k;

    @Nullable
    private VelocityTracker l;
    private int m;
    private int n;
    private int o;
    private boolean p;
    private boolean q;
    private int r;
    private int s;
    private int t;

    @Nullable
    private ValueAnimator u;

    @Nullable
    private ValueAnimator v;
    private boolean w;
    private int x;

    @Nullable
    private ValueAnimator y;
    private boolean z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements Animator.AnimatorListener {
        final /* synthetic */ KTVSwipeContainer a;
        final /* synthetic */ boolean b;
        final /* synthetic */ boolean c;

        b(KTVSwipeContainer r1, boolean r2, boolean r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animator");
            KTVSwipeContainer.w3(this.a, false);
            KTVSwipeContainer.v3(this.a, this.b, this.c);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animator");
            KTVSwipeContainer.w3(this.a, true);
        }
    }

    public static final class c implements Animator.AnimatorListener {
        final /* synthetic */ KTVSwipeContainer a;
        final /* synthetic */ boolean b;
        final /* synthetic */ boolean c;

        c(KTVSwipeContainer r1, boolean r2, boolean r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animator");
            KTVSwipeContainer.w3(this.a, false);
            KTVSwipeContainer.v3(this.a, this.b, this.c);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animator");
            KTVSwipeContainer.w3(this.a, true);
        }
    }

    static {
        C = new a(null);
    }

    public KTVSwipeContainer(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attr");
        super(r2, r3);
        this.d = true;
        this.s = w0.d(6.0f);
        ViewConfiguration r4 = ViewConfiguration.get(r2);
        this.h = r4.getScaledMinimumFlingVelocity();
        this.g = r4.getScaledMaximumFlingVelocity();
        this.r = w0.j(r2);
        m.l("KTVSwipeContainer", "mScreenWidth " + this.r, new Object[0]);
    }

    private final void B3(boolean r1, boolean r2) {
        if (r2 == false) goto L7;
        if (this.q == r1) goto L17;
        this.q = r1;
    L17:
        if (this.q == true) goto L19;
        return;
    L19:
        if (this.p == false) goto L23;
        this.A = true;
        return;
    L23:
        return;
    L7:
        if (this.p == r1) goto L17;
        this.p = r1;
        com.yy.hiyo.ktvtool.base.widget.swipe.a r3 = this.i;
        if (r3 == null) goto L11;
        r3.a(r1);
    L11:
        Q3(this.p);
        if (this.p == false) goto L17;
        com.yy.hiyo.ktvtool.base.widget.swipe.a r4 = this.i;
        if (r4 == null) goto L17;
        r4.d(8);
        goto L17
    }

    private final int D3(int r5) {
        if (((int) Math.sqrt(Math.pow(r5 - this.n, 2.0d))) >= this.s) goto L6;
        return 0;
    L6:
        return 1;
    }

    private final boolean H3(MotionEvent r3) {
        if (Math.abs(r3.getX() - this.k) <= Math.abs(r3.getY() - this.j)) goto L5;
        return true;
    L5:
        return false;
    }

    private final void J3(int r6, int r7, boolean r8, final boolean r9) {
        if (this.w == false) goto L5;
        return;
    L5:
        int[] r0 = new int[2];
        int r10 = Math.abs(r6);
        if (r8 == false) goto L8;
        r0[0] = r10;
        r0[1] = r7;
        ValueAnimator r11 = com.yy.base.ani.h.ofInt(r0);
    L9:
        this.v = r11;
        com.yy.base.ani.a.c(r11, this, "");
        ValueAnimator r12 = this.v;
        if (r12 == null) goto L13;
        r12.setDuration(300);
    L13:
        ValueAnimator r13 = this.v;
        if (r13 == null) goto L17;
        r13.setRepeatCount(0);
    L17:
        ValueAnimator r14 = this.v;
        if (r14 == null) goto L21;
        r14.setRepeatMode(1);
    L21:
        ValueAnimator r15 = this.v;
        if (r15 == null) goto L24;
        r15.addUpdateListener(new com.yy.hiyo.ktvtool.base.widget.swipe.b(r9, this));
    L24:
        ValueAnimator r16 = this.v;
        if (r16 == null) goto L27;
        r16.addListener(new b(this, r8, r9));
    L27:
        ValueAnimator r17 = this.v;
        if (r17 == null) goto L31;
        r17.start();
        return;
    L31:
        return;
    L8:
        r0[0] = r7 - r10;
        r0[1] = 0;
        r11 = com.yy.base.ani.h.ofInt(r0);
        goto L9
    }

    private static final void K3(boolean r1, KTVSwipeContainer r2, ValueAnimator r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "valueAnimator");
        Object r4 = r3.getAnimatedValue();
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.Int");
        int r5 = ((Integer) r4).intValue();
        if (r1 == false) goto L7;
        com.yy.hiyo.ktvtool.base.widget.swipe.a r6 = r2.i;
        if (r6 == null) goto L11;
        r6.b(r5);
        return;
    L11:
        return;
    L7:
        com.yy.hiyo.ktvtool.base.widget.swipe.a r7 = r2.i;
        if (r7 == null) goto L13;
        r7.e(r5);
        return;
    }

    private final void L3(int r6, boolean r7, final boolean r8) {
        if (this.w == false) goto L5;
        return;
    L5:
        int[] r0 = new int[2];
        if (r7 == false) goto L8;
        r0[0] = this.r - Math.abs(r6);
        r0[1] = this.r;
        ValueAnimator r9 = com.yy.base.ani.h.ofInt(r0);
    L9:
        this.u = r9;
        com.yy.base.ani.a.c(r9, this, "");
        ValueAnimator r10 = this.u;
        if (r10 == null) goto L13;
        r10.setDuration(150);
    L13:
        ValueAnimator r11 = this.u;
        if (r11 == null) goto L17;
        r11.setRepeatCount(0);
    L17:
        ValueAnimator r12 = this.u;
        if (r12 == null) goto L21;
        r12.setRepeatMode(1);
    L21:
        ValueAnimator r13 = this.u;
        if (r13 == null) goto L24;
        r13.addUpdateListener(new com.yy.hiyo.ktvtool.base.widget.swipe.c(r8, this));
    L24:
        ValueAnimator r14 = this.u;
        if (r14 == null) goto L27;
        r14.addListener(new c(this, r7, r8));
    L27:
        ValueAnimator r15 = this.u;
        if (r15 == null) goto L31;
        r15.start();
        return;
    L31:
        return;
    L8:
        r0[0] = Math.abs(r6);
        r0[1] = 0;
        r9 = com.yy.base.ani.h.ofInt(r0);
        goto L9
    }

    private static final void M3(boolean r1, KTVSwipeContainer r2, ValueAnimator r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "valueAnimator");
        Object r4 = r3.getAnimatedValue();
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.Int");
        int r5 = ((Integer) r4).intValue();
        if (r1 == false) goto L7;
        com.yy.hiyo.ktvtool.base.widget.swipe.a r6 = r2.i;
        if (r6 == null) goto L11;
        r6.b(r5);
        return;
    L11:
        return;
    L7:
        com.yy.hiyo.ktvtool.base.widget.swipe.a r7 = r2.i;
        if (r7 == null) goto L13;
        r7.e(r5);
        return;
    }

    private final boolean N3() {
        if (this.o >= (getMeasuredHeight() / 2)) goto L5;
        return true;
    L5:
        return false;
    }

    private final void O3() {
        ValueAnimator r0 = com.yy.base.ani.h.ofInt(new int[]{0, this.r / 2, 0});
        this.y = r0;
        com.yy.base.ani.a.c(r0, this, "");
        ValueAnimator r1 = this.y;
        if (r1 == null) goto L6;
        r1.setDuration(1000);
    L6:
        ValueAnimator r2 = this.y;
        if (r2 == null) goto L10;
        r2.setRepeatCount(0);
    L10:
        ValueAnimator r3 = this.y;
        if (r3 == null) goto L14;
        r3.setRepeatMode(1);
    L14:
        ValueAnimator r4 = this.y;
        if (r4 == null) goto L17;
        r4.addUpdateListener(new e(this));
    L17:
        ValueAnimator r5 = this.y;
        if (r5 == null) goto L21;
        r5.start();
        return;
    }

    private static final void P3(KTVSwipeContainer r1, ValueAnimator r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "valueAnimator");
        Object r3 = r2.getAnimatedValue();
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Int");
        int r4 = ((Integer) r3).intValue();
        com.yy.hiyo.ktvtool.base.widget.swipe.a r5 = r1.i;
        if (r5 == null) goto L6;
        r5.e(r4);
        return;
    }

    private final void Q3(boolean r1) {
        if (r1 == false) goto L4;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.i3();
        return;
    L4:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.q2();
    }

    private static final void S3(KTVSwipeContainer r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        m.l("KTVSwipeContainer", "startGuideAnim guide: " + r3.f + " isScrollScreen" + r3.z, new Object[0]);
        int r0 = r3.f;
        if (r0 == 2) goto L5;
        return;
    L5:
        if (r3.z == true) goto L9;
        d1.w("ktv_key_screen_guide", r0);
        r3.O3();
        return;
    }

    private final boolean V3() {
        if (this.B == true) goto L5;
    L7:
        return false;
    L5:
        if (N3() == false) goto L7;
        return true;
    }

    public static /* synthetic */ void r3(KTVSwipeContainer r0, ValueAnimator r1) {
        P3(r0, r1);
    }

    public static /* synthetic */ void s3(KTVSwipeContainer r0) {
        S3(r0);
    }

    public static /* synthetic */ void t3(boolean r0, KTVSwipeContainer r1, ValueAnimator r2) {
        K3(r0, r1, r2);
    }

    public static /* synthetic */ void u3(boolean r0, KTVSwipeContainer r1, ValueAnimator r2) {
        M3(r0, r1, r2);
    }

    public static final /* synthetic */ void v3(KTVSwipeContainer r0, boolean r1, boolean r2) {
        r0.B3(r1, r2);
    }

    public static final /* synthetic */ void w3(KTVSwipeContainer r0, boolean r1) {
        r0.w = r1;
    }

    private final boolean y3(int r5) {
        if (this.w == false) goto L6;
        return false;
    L6:
        if (V3() == false) goto L18;
        boolean r0 = this.q;
        if (r0 == false) goto L10;
    L11:
        if (r5 < 0) goto L16;
    L12:
        if (r0 == false) goto L14;
        return false;
    L14:
        if (this.p == true) goto L26;
        if (r5 > 0) goto L16;
        return false;
    L26:
        return false;
    L16:
        return true;
    L10:
        if (this.p == false) goto L12;
    L18:
        boolean r1 = this.p;
        if (r1 == false) goto L21;
        if (r5 >= 0) goto L21;
    L23:
        return true;
    L21:
        if (r1 == true) goto L28;
        if (r5 > 0) goto L23;
        return false;
    L28:
        return false;
    }

    private final int z3(boolean r2) {
        if (r2 == false) goto L5;
        return this.r + this.t;
    L5:
        return this.t;
    }

    public final boolean C3() {
        return this.p;
    }

    public final void R3() {
        int r1 = d1.l("ktv_key_screen_guide", 0) + 1;
        this.f = r1;
        if (r1 != 2) goto L5;
        u.X(new d(this), 2000);
        return;
    L5:
        if (r1 > 3) goto L10;
        d1.w("ktv_key_screen_guide", r1);
        return;
    }

    public final void T3(boolean r3, boolean r4) {
        if (r4 == true) goto L5;
        boolean r5 = this.p;
        if (r5 == false) goto L26;
        if (r3 == true) goto L26;
        com.yy.hiyo.ktvtool.base.widget.swipe.a r6 = this.i;
        if (r6 == null) goto L25;
        r6.e(0);
    L25:
        B3(false, false);
        return;
    L26:
        if (r5 == true) goto L38;
        if (r3 == false) goto L39;
        com.yy.hiyo.ktvtool.base.widget.swipe.a r7 = this.i;
        if (r7 == null) goto L31;
        r7.e(this.r);
    L31:
        B3(true, false);
        return;
    L39:
        return;
    L38:
        return;
    L5:
        if (this.w == false) goto L12;
        ValueAnimator r8 = this.u;
        if (r8 == null) goto L9;
        r8.end();
    L9:
        ValueAnimator r9 = this.v;
        if (r9 == null) goto L12;
        r9.end();
    L12:
        boolean r10 = this.p;
        if (r10 == false) goto L16;
        if (r3 == true) goto L16;
        J3(0, this.r, false, false);
        return;
    L16:
        if (r10 == true) goto L34;
        if (r3 == false) goto L35;
        J3(0, this.r, true, false);
        return;
    L35:
        return;
    }

    public final boolean getTopSwipeEnable() {
        return this.B;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator r0 = this.v;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L12;
        ValueAnimator r3 = this.v;
        if (r3 == null) goto L12;
        r3.end();
    L12:
        ValueAnimator r4 = this.u;
        if (r4 != null) goto L15;
    L17:
        boolean r5 = false;
    L18:
        if (r5 == false) goto L22;
        ValueAnimator r6 = this.u;
        if (r6 == null) goto L22;
        r6.end();
    L22:
        ValueAnimator r7 = this.y;
        if (r7 != null) goto L25;
    L27:
        r1 = false;
    L28:
        if (r1 == false) goto L33;
        ValueAnimator r8 = this.y;
        if (r8 == null) goto L34;
        r8.end();
        return;
    L34:
        return;
    L33:
        return;
    L25:
        if (r7.isStarted() != true) goto L27;
    L15:
        if (r4.isStarted() != true) goto L17;
        r5 = true;
        goto L18
    L5:
        if (r0.isStarted() != true) goto L7;
        r2 = true;
        goto L8
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(@NotNull MotionEvent r5) {
        Intrinsics.checkNotNullParameter(r5, "ev");
        if (this.d == false) goto L5;
        int r0 = r5.getAction();
        if (r0 != 0) goto L9;
        this.o = (int) r5.getRawY();
        this.n = (int) r5.getRawX();
        this.x = 0;
    L12:
        boolean r1 = false;
    L18:
        this.k = r5.getX();
        this.j = r5.getY();
        m.l("KTVSwipeContainer", "onInterceptTouchEvent " + r1 + " action= " + Integer.valueOf(r5.getAction()), new Object[0]);
        return r1;
    L9:
        if (r0 == 1) goto L12;
        if (r0 != 2) goto L12;
        if (this.x != 0) goto L16;
        this.x = D3((int) r5.getRawX());
        goto L12
    L16:
        r1 = H3(r5);
        goto L18
    L5:
        return super.onInterceptTouchEvent(r5);
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent r8) {
        Intrinsics.checkNotNullParameter(r8, "motionEvent");
        if (this.d == false) goto L5;
        ValueAnimator r0 = this.y;
        int r2 = 0;
        if (r0 != null) goto L9;
    L11:
        boolean r1 = false;
    L12:
        if (r1 == false) goto L17;
        ValueAnimator r3 = this.y;
        if (r3 == null) goto L17;
        r3.end();
    L17:
        if (this.l != null) goto L19;
        this.l = VelocityTracker.obtain();
    L19:
        VelocityTracker r4 = this.l;
        if (r4 == null) goto L22;
        r4.addMovement(r8);
    L22:
        int r5 = r8.getAction();
        if (r5 != 0) goto L25;
        this.o = (int) r8.getRawY();
        this.n = (int) r8.getRawX();
        this.t = 0;
        this.m = 0;
    L117:
        return true;
    L25:
        if (r5 != 1) goto L27;
        int r9 = this.t;
        if (r9 != 0) goto L64;
    L113:
        VelocityTracker r10 = this.l;
        if (r10 != null) goto L32;
    L33:
        this.l = null;
    L32:
        r10.recycle();
        goto L33
    L64:
        if (this.m == 0) goto L113;
        int r6 = this.r;
        if (y3(r9) == false) goto L98;
        VelocityTracker r11 = this.l;
        if (r11 == null) goto L70;
        r11.computeCurrentVelocity(1000, this.g);
    L70:
        VelocityTracker r12 = this.l;
        if (r12 == null) goto L73;
        Float r13 = Float.valueOf(r12.getXVelocity());
    L74:
        if (r13 == null) goto L80;
        r13.floatValue();
        if (Math.abs(r13.floatValue()) <= this.h) goto L80;
        if (Math.abs(r13.floatValue()) <= 1500.0f) goto L80;
        boolean r14 = true;
    L82:
        if (Math.abs(this.t) > (r6 / 2)) goto L92;
        if (r14 == true) goto L92;
        if (V3() == true) goto L88;
    L90:
        L3(this.t, this.p, false);
        goto L113
    L88:
        if (this.p == true) goto L90;
        L3(this.t, this.q, true);
    L92:
        if (V3() == true) goto L94;
    L96:
        J3(this.t, this.r, !this.p, false);
        RoomTrack.INSTANCE.onKtvSwipe(!this.p);
        goto L113
    L94:
        if (this.p == true) goto L96;
        J3(this.t, this.r, !this.q, true);
    L80:
        r14 = false;
        goto L82
    L73:
        r13 = null;
        goto L74
    L98:
        if (V3() == false) goto L108;
        if (this.p == true) goto L108;
        if (this.q == false) goto L104;
        r2 = this.r;
    L104:
        com.yy.hiyo.ktvtool.base.widget.swipe.a r15 = this.i;
        if (r15 == null) goto L113;
        r15.b(r2);
    L108:
        if (this.p == false) goto L110;
        r2 = this.r;
    L110:
        com.yy.hiyo.ktvtool.base.widget.swipe.a r16 = this.i;
        if (r16 == null) goto L113;
        r16.e(r2);
        goto L113
    L27:
        if (r5 == 2) goto L34;
        if (r5 != 3) goto L117;
        r10 = this.l;
        if (r10 == null) goto L33;
    L34:
        int r17 = (int) r8.getRawX();
        int r7 = r17 - this.n;
        this.t = r7;
        if (this.m != 0) goto L38;
        this.m = D3(r17);
        goto L117
    L38:
        if (y3(r7) == false) goto L117;
        this.z = true;
        if (this.f > 2) goto L42;
        this.f = 3;
        d1.w("ktv_key_screen_guide", 3);
    L42:
        com.yy.hiyo.ktvtool.base.widget.swipe.a r18 = this.i;
        if (r18 == null) goto L46;
        r18.d(0);
    L46:
        if (V3() == false) goto L53;
        if (this.p == true) goto L53;
        com.yy.hiyo.ktvtool.base.widget.swipe.a r19 = this.i;
        if (r19 == null) goto L117;
        r19.b(z3(this.q));
    L53:
        if (this.A == false) goto L58;
        com.yy.hiyo.ktvtool.base.widget.swipe.a r20 = this.i;
        if (r20 == null) goto L57;
        r20.c();
    L57:
        this.A = false;
        this.q = false;
    L58:
        com.yy.hiyo.ktvtool.base.widget.swipe.a r21 = this.i;
        if (r21 == null) goto L117;
        r21.e(z3(this.p));
        goto L117
    L9:
        if (r0.isStarted() != true) goto L11;
        r1 = true;
        goto L12
    L5:
        return super.onTouchEvent(r8);
    }

    public final void setCallBack(@NotNull com.yy.hiyo.ktvtool.base.widget.swipe.a r2) {
        Intrinsics.checkNotNullParameter(r2, "callBack");
        this.i = r2;
    }

    public final void setSwipeEnable(boolean r2) {
        this.d = r2;
        if (r2 == true) goto L17;
        com.yy.hiyo.ktvtool.base.widget.swipe.a r3 = this.i;
        if (r3 == null) goto L7;
        r3.e(0);
    L7:
        com.yy.hiyo.ktvtool.base.widget.swipe.a r4 = this.i;
        if (r4 == null) goto L10;
        r4.c();
    L10:
        com.yy.hiyo.ktvtool.base.widget.swipe.a r5 = this.i;
        if (r5 == null) goto L13;
        r5.d(0);
    L13:
        this.p = false;
        this.q = false;
        com.yy.hiyo.ktvtool.base.widget.swipe.a r6 = this.i;
        if (r6 == null) goto L18;
        r6.a(false);
        return;
    L18:
        return;
    }

    public final void setTopSwipeEnable(boolean r1) {
        this.B = r1;
    }
}
