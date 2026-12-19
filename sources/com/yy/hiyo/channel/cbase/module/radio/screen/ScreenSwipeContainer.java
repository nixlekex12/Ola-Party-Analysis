package com.yy.hiyo.channel.cbase.module.radio.screen;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ScreenSwipeContainer extends YYConstraintLayout {

    @NotNull
    private static final a C = null;
    private boolean A;
    private boolean B;
    private int d;
    private int f;
    private int g;

    @Nullable
    private com.yy.hiyo.channel.cbase.module.radio.screen.a h;
    private float i;
    private float j;

    @Nullable
    private VelocityTracker k;
    private int l;
    private int m;
    private int n;
    private boolean o;
    private boolean p;
    private final int q;
    private int r;
    private int s;
    private boolean t;

    @Nullable
    private ValueAnimator u;

    @Nullable
    private ValueAnimator v;
    private boolean w;
    private int x;

    @Nullable
    private ValueAnimator y;
    private boolean z;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements Animator.AnimatorListener {
        final /* synthetic */ ScreenSwipeContainer a;
        final /* synthetic */ boolean b;
        final /* synthetic */ boolean c;

        b(ScreenSwipeContainer r1, boolean r2, boolean r3) {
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
            ScreenSwipeContainer.w3(this.a, false);
            ScreenSwipeContainer.v3(this.a, this.b, this.c);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animator");
            ScreenSwipeContainer.w3(this.a, true);
        }
    }

    public static final class c implements Animator.AnimatorListener {
        final /* synthetic */ ScreenSwipeContainer a;
        final /* synthetic */ boolean b;
        final /* synthetic */ boolean c;

        c(ScreenSwipeContainer r1, boolean r2, boolean r3) {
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
            ScreenSwipeContainer.w3(this.a, false);
            ScreenSwipeContainer.v3(this.a, this.b, this.c);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animator");
            ScreenSwipeContainer.w3(this.a, true);
        }
    }

    static {
        C = new a(null);
    }

    public ScreenSwipeContainer(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attr");
        super(r2, r3);
        int r4 = w0.i();
        this.q = r4;
        this.r = w0.d(6.0f);
        ViewConfiguration r5 = ViewConfiguration.get(r2);
        this.g = r5.getScaledMinimumFlingVelocity();
        this.f = r5.getScaledMaximumFlingVelocity();
        m.l("ScreenSwipeContainer", "mScreenWidth " + r4, new Object[0]);
    }

    private final void B3(boolean r1, boolean r2) {
        if (r2 == false) goto L7;
        if (this.p == r1) goto L17;
        this.p = r1;
    L17:
        if (this.p == true) goto L19;
        return;
    L19:
        if (this.o == false) goto L23;
        this.A = true;
        return;
    L23:
        return;
    L7:
        if (this.o == r1) goto L17;
        this.o = r1;
        com.yy.hiyo.channel.cbase.module.radio.screen.a r3 = this.h;
        if (r3 == null) goto L11;
        r3.a(r1);
    L11:
        Q3(this.o);
        if (this.o == false) goto L17;
        com.yy.hiyo.channel.cbase.module.radio.screen.a r4 = this.h;
        if (r4 == null) goto L17;
        r4.d(8);
        goto L17
    }

    private final int H3(int r5) {
        if (((int) Math.sqrt(Math.pow(r5 - this.m, 2.0d))) >= this.r) goto L6;
        return 0;
    L6:
        return 1;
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
        r15.addUpdateListener(new f(r9, this));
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

    private static final void K3(boolean r1, ScreenSwipeContainer r2, ValueAnimator r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "valueAnimator");
        Object r4 = r3.getAnimatedValue();
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.Int");
        int r5 = -((Integer) r4).intValue();
        if (r1 == false) goto L7;
        com.yy.hiyo.channel.cbase.module.radio.screen.a r6 = r2.h;
        if (r6 == null) goto L11;
        r6.b(r5);
        return;
    L11:
        return;
    L7:
        com.yy.hiyo.channel.cbase.module.radio.screen.a r7 = r2.h;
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
        r0[0] = this.q - Math.abs(r6);
        r0[1] = this.q;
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
        r13.addUpdateListener(new e(r8, this));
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

    private static final void M3(boolean r1, ScreenSwipeContainer r2, ValueAnimator r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "valueAnimator");
        Object r4 = r3.getAnimatedValue();
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.Int");
        int r5 = -((Integer) r4).intValue();
        if (r1 == false) goto L7;
        com.yy.hiyo.channel.cbase.module.radio.screen.a r6 = r2.h;
        if (r6 == null) goto L11;
        r6.b(r5);
        return;
    L11:
        return;
    L7:
        com.yy.hiyo.channel.cbase.module.radio.screen.a r7 = r2.h;
        if (r7 == null) goto L13;
        r7.e(r5);
        return;
    }

    private final boolean N3() {
        if (this.n >= (getMeasuredHeight() / 3)) goto L5;
        return true;
    L5:
        return false;
    }

    private final void O3() {
        ValueAnimator r0 = com.yy.base.ani.h.ofInt(new int[]{0, this.q / 2, 0});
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
        r4.addUpdateListener(new g(this));
    L17:
        ValueAnimator r5 = this.y;
        if (r5 == null) goto L21;
        r5.start();
        return;
    }

    private static final void P3(ScreenSwipeContainer r1, ValueAnimator r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "valueAnimator");
        Object r3 = r2.getAnimatedValue();
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Int");
        int r4 = -((Integer) r3).intValue();
        com.yy.hiyo.channel.cbase.module.radio.screen.a r5 = r1.h;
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

    private final void R3(boolean r4) {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("perftype", "swipe_screen_test");
        if (r4 == false) goto L5;
        String r5 = "slideOut";
    L6:
        r0.h("sfield", r5);
        if (N3() == false) goto L9;
        String r6 = "top";
    L10:
        r0.h("sfieldtwo", r6);
        r0.h("sfieldthree", "false");
        i.M(r0);
        return;
    L9:
        r6 = "bottom";
        goto L10
    L5:
        r5 = "slideIn";
        goto L6
    }

    private final void S3() {
        int r1 = d1.l("key_screen_guide", 0) + 1;
        this.d = r1;
        if (r1 != 2) goto L5;
        u.X(new d(this), 2000);
        return;
    L5:
        if (r1 > 3) goto L10;
        d1.w("key_screen_guide", r1);
        return;
    }

    private static final void T3(ScreenSwipeContainer r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        m.l("ScreenSwipeContainer", "startGuideAnim guide: " + r3.d + " isScrollScreen" + r3.z, new Object[0]);
        int r0 = r3.d;
        if (r0 == 2) goto L5;
        return;
    L5:
        if (r3.z == true) goto L9;
        d1.w("key_screen_guide", r0);
        r3.O3();
        return;
    }

    public static /* synthetic */ void W3(ScreenSwipeContainer r0, boolean r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        r0.V3(r1, r2);
    }

    public static /* synthetic */ void r3(ScreenSwipeContainer r0) {
        T3(r0);
    }

    public static /* synthetic */ void s3(ScreenSwipeContainer r0, ValueAnimator r1) {
        P3(r0, r1);
    }

    public static /* synthetic */ void t3(boolean r0, ScreenSwipeContainer r1, ValueAnimator r2) {
        K3(r0, r1, r2);
    }

    public static /* synthetic */ void u3(boolean r0, ScreenSwipeContainer r1, ValueAnimator r2) {
        M3(r0, r1, r2);
    }

    public static final /* synthetic */ void v3(ScreenSwipeContainer r0, boolean r1, boolean r2) {
        r0.B3(r1, r2);
    }

    public static final /* synthetic */ void w3(ScreenSwipeContainer r0, boolean r1) {
        r0.w = r1;
    }

    private final boolean y3(int r3) {
        if (this.w == false) goto L5;
        return false;
    L5:
        boolean r0 = this.o;
        if (r0 == false) goto L8;
        if (r3 >= 0) goto L8;
    L10:
        return true;
    L8:
        if (r0 == true) goto L12;
        if (r3 > 0) goto L10;
        return false;
    L12:
        return false;
    }

    private final int z3(boolean r2) {
        if (r2 == false) goto L5;
        return (-this.q) - this.s;
    L5:
        return -this.s;
    }

    public final boolean C3() {
        return this.o;
    }

    public final boolean D3() {
        return this.p;
    }

    public final void V3(boolean r5, boolean r6) {
        m.l("ScreenSwipeContainer", "swipe toEnd: " + r5 + ", animate: " + r6 + ", isFullClose: " + this.o, new Object[0]);
        if (r6 == false) goto L19;
        m.l("ScreenSwipeContainer", "swipe mIsPlayAnim: " + this.w, new Object[0]);
        if (this.w == false) goto L12;
        ValueAnimator r7 = this.u;
        if (r7 == null) goto L9;
        r7.end();
    L9:
        ValueAnimator r8 = this.v;
        if (r8 == null) goto L12;
        r8.end();
    L12:
        boolean r9 = this.o;
        if (r9 == false) goto L16;
        if (r5 == true) goto L16;
        J3(0, this.q, false, false);
        return;
    L16:
        if (r9 == true) goto L34;
        if (r5 == false) goto L35;
        J3(0, this.q, true, false);
        return;
    L35:
        return;
    L34:
        return;
    L19:
        boolean r10 = this.o;
        if (r10 == false) goto L26;
        if (r5 == true) goto L26;
        com.yy.hiyo.channel.cbase.module.radio.screen.a r11 = this.h;
        if (r11 == null) goto L25;
        r11.e(0);
    L25:
        B3(false, false);
        return;
    L26:
        if (r10 == true) goto L38;
        if (r5 == false) goto L39;
        com.yy.hiyo.channel.cbase.module.radio.screen.a r12 = this.h;
        if (r12 == null) goto L31;
        r12.e(-this.q);
    L31:
        B3(true, false);
        return;
    L39:
        return;
    }

    public final void X3(boolean r2) {
        this.t = r2;
        if (r2 == true) goto L16;
        com.yy.hiyo.channel.cbase.module.radio.screen.a r3 = this.h;
        if (r3 == null) goto L7;
        r3.e(0);
    L7:
        com.yy.hiyo.channel.cbase.module.radio.screen.a r4 = this.h;
        if (r4 == null) goto L10;
        r4.c();
    L10:
        com.yy.hiyo.channel.cbase.module.radio.screen.a r5 = this.h;
        if (r5 == null) goto L13;
        r5.d(0);
    L13:
        this.o = false;
        this.p = false;
        com.yy.hiyo.channel.cbase.module.radio.screen.a r6 = this.h;
        if (r6 == null) goto L18;
        r6.a(false);
        return;
    L18:
        return;
    L16:
        S3();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void addView(@Nullable View r5, int r6, @Nullable ViewGroup.LayoutParams r7) {
        boolean r1 = false;
        if (com.yy.base.g.f == false) goto L9;
        StringBuilder r0 = new StringBuilder();
        r0.append("child: ");
        r0.append(r5);
        r0.append(" , childId: ");
        if (r5 == null) goto L7;
        Integer r2 = Integer.valueOf(r5.getId());
    L8:
        r0.append(r2);
        r0.append(" , index: ");
        r0.append(r6);
        m.l("CustomConstraintLayout", r0.toString(), new Object[0]);
        goto L9
    L7:
        r2 = null;
    L9:
        if (r5 != null) goto L11;
    L13:
        if (r1 == false) goto L15;
        r5.setId(ViewCompat.n());
    L15:
        super.addView(r5, r6, r7);
        return;
    L11:
        if (r5.getId() != (-1)) goto L13;
        r1 = true;
        goto L13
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
    public boolean onInterceptTouchEvent(@Nullable MotionEvent r7) {
        if (this.t == true) goto L7;
        return super.onInterceptTouchEvent(r7);
    L7:
        if (this.B == false) goto L9;
        return false;
    L9:
        Integer r0 = null;
        if (r7 == null) goto L12;
        Integer r2 = Integer.valueOf(r7.getAction());
    L13:
        if (r2 != null) goto L16;
    L19:
        boolean r4 = true;
        if (r2 != null) goto L23;
    L30:
        if (r2 == null) goto L18;
        r2.intValue();
    L18:
        r4 = false;
    L33:
        if (r7 == null) goto L35;
        this.j = r7.getX();
    L35:
        if (r7 == null) goto L37;
        this.i = r7.getY();
    L37:
        StringBuilder r3 = new StringBuilder();
        r3.append("onInterceptTouchEvent ");
        r3.append(r4);
        r3.append(" action= ");
        if (r7 == null) goto L40;
        r0 = Integer.valueOf(r7.getAction());
    L40:
        r3.append(r0);
        m.l("ScreenSwipeContainer", r3.toString(), new Object[0]);
        return r4;
    L23:
        if (r2.intValue() != 2) goto L30;
        if (this.x != 0) goto L28;
        this.x = H3((int) r7.getRawX());
        goto L18
    L28:
        if (Math.abs(r7.getX() - this.j) <= Math.abs(r7.getY() - this.i)) goto L18;
    L16:
        if (r2.intValue() != 0) goto L19;
        this.n = (int) r7.getRawY();
        this.m = (int) r7.getRawX();
        this.x = 0;
        goto L18
    L12:
        r2 = null;
        goto L13
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@Nullable MotionEvent r8) {
        StringBuilder r0 = new StringBuilder();
        r0.append("onTouchEvent action= ");
        if (r8 == null) goto L5;
        Integer r2 = Integer.valueOf(r8.getAction());
    L6:
        r0.append(r2);
        r0.append(", isChildIntercept= ");
        r0.append(this.B);
        r0.append(", videoMode= ");
        r0.append(this.t);
        r0.append(',');
        int r3 = 0;
        m.l("ScreenSwipeContainer", r0.toString(), new Object[0]);
        if (this.t == false) goto L9;
        ValueAnimator r1 = this.y;
        if (r1 != null) goto L13;
    L15:
        boolean r4 = false;
    L16:
        if (r4 == false) goto L21;
        ValueAnimator r5 = this.y;
        if (r5 == null) goto L21;
        r5.end();
    L21:
        if (this.k != null) goto L23;
        this.k = VelocityTracker.obtain();
    L23:
        VelocityTracker r6 = this.k;
        if (r6 == null) goto L26;
        r6.addMovement(r8);
    L26:
        if (r8 == null) goto L28;
        Integer r7 = Integer.valueOf(r8.getAction());
    L29:
        if (r7 == null) goto L35;
        if (r7.intValue() != 0) goto L35;
        this.n = (int) r8.getRawY();
        this.m = (int) r8.getRawX();
        this.s = 0;
        this.l = 0;
    L106:
        return true;
    L35:
        if (r7 != null) goto L38;
    L59:
        if (r7 != null) goto L62;
    L99:
        if (r7 == null) goto L106;
        if (r7.intValue() != 3) goto L106;
        VelocityTracker r9 = this.k;
        if (r9 != null) goto L97;
    L98:
        this.k = null;
    L97:
        r9.recycle();
        goto L98
    L62:
        if (r7.intValue() != 1) goto L99;
        int r10 = this.s;
        if (r10 != 0) goto L66;
    L95:
        r9 = this.k;
        if (r9 == null) goto L98;
    L66:
        if (this.l == 0) goto L95;
        if (y3(r10) == false) goto L89;
        VelocityTracker r11 = this.k;
        if (r11 == null) goto L72;
        r11.computeCurrentVelocity(1000, this.f);
    L72:
        VelocityTracker r12 = this.k;
        if (r12 == null) goto L75;
        Float r13 = Float.valueOf(r12.getXVelocity());
    L76:
        if (r13 == null) goto L82;
        r13.floatValue();
        if (Math.abs(r13.floatValue()) <= this.g) goto L82;
        if (Math.abs(r13.floatValue()) <= 1500.0f) goto L82;
        boolean r14 = true;
    L83:
        int r15 = Math.abs(this.s);
        int r16 = this.q;
        if (r15 > (r16 / 2)) goto L88;
        if (r14 == true) goto L88;
        L3(this.s, this.o, false);
    L88:
        J3(this.s, r16, !this.o, false);
        R3(!this.o);
    L82:
        r14 = false;
        goto L83
    L75:
        r13 = null;
        goto L76
    L89:
        com.yy.hiyo.channel.cbase.module.radio.screen.a r17 = this.h;
        if (r17 == null) goto L95;
        if (this.o == false) goto L94;
        r3 = this.q;
    L94:
        r17.e(r3);
        goto L95
    L38:
        if (r7.intValue() != 2) goto L59;
        int r18 = (int) r8.getRawX();
        int r19 = r18 - this.m;
        this.s = r19;
        if (this.l != 0) goto L43;
        this.l = H3(r18);
        goto L106
    L43:
        if (y3(r19) == false) goto L106;
        this.z = true;
        if (this.d > 2) goto L47;
        this.d = 3;
        d1.w("key_screen_guide", 3);
    L47:
        com.yy.hiyo.channel.cbase.module.radio.screen.a r20 = this.h;
        if (r20 == null) goto L51;
        r20.d(0);
    L51:
        if (this.A == false) goto L56;
        com.yy.hiyo.channel.cbase.module.radio.screen.a r21 = this.h;
        if (r21 == null) goto L55;
        r21.c();
    L55:
        this.A = false;
        this.p = false;
    L56:
        com.yy.hiyo.channel.cbase.module.radio.screen.a r22 = this.h;
        if (r22 == null) goto L106;
        r22.e(z3(this.o));
        goto L106
    L28:
        r7 = null;
        goto L29
    L13:
        if (r1.isStarted() != true) goto L15;
        r4 = true;
        goto L16
    L9:
        return super.onTouchEvent(r8);
    L5:
        r2 = null;
        goto L6
    }

    @Override // android.view.View
    protected void onVisibilityChanged(@NotNull View r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "changedView");
        super.onVisibilityChanged(r2, r3);
        m.l("ScreenSwipeContainer", "onVisibilityChanged visibility: " + r3, new Object[0]);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int r3) {
        super.onWindowVisibilityChanged(r3);
        m.l("ScreenSwipeContainer", "onWindowVisibilityChanged visibility: " + r3, new Object[0]);
    }

    public final void setCallBack(@Nullable com.yy.hiyo.channel.cbase.module.radio.screen.a r1) {
        this.h = r1;
    }

    public final void setChildIntercept(boolean r3) {
        this.B = r3;
        m.l("ScreenSwipeContainer", "isChildIntercept " + r3, new Object[0]);
    }

    public final void setHalfClose(boolean r1) {
        this.p = r1;
    }
}
