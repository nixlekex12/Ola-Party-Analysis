package com.yy.hiyo.mixmodule.minilist.ui;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.live.party.R;
import com.yy.appbase.f;
import com.yy.base.ani.h;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class MiniEntranceView extends YYLinearLayout implements com.yy.hiyo.mixmodule.minilist.a {

    @NotNull
    public static final a w = null;

    @NotNull
    private final com.yy.hiyo.mixmodule.minilist.b a;
    private final int b;
    private final int c;
    private int d;
    private int f;
    private int g;
    private boolean h;

    @Nullable
    private ValueAnimator i;
    private final int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private boolean p;
    private int q;
    private int r;
    private boolean s;
    private boolean t;

    @NotNull
    private final j u;

    @NotNull
    private final View.OnTouchListener v;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements Animator.AnimatorListener {
        final /* synthetic */ MiniEntranceView a;

        b(MiniEntranceView r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            MiniEntranceView.B(this.a, false);
            MiniEntranceView.u(this.a);
            MiniEntranceView.A(this.a, false);
            MiniEntranceView.z(this.a).LC(this.a.getScrollX(), this.a.getScrollY());
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            MiniEntranceView.B(this.a, true);
        }
    }

    static {
        w = new a(null);
    }

    public MiniEntranceView(@NotNull Context r2, @NotNull com.yy.hiyo.mixmodule.minilist.b r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "callBack");
        super(r2);
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.u = k.b(new MiniEntranceView$rootView$2(this));
        View.inflate(getContext(), R.layout.layout_mini_container, this);
        int r6 = w0.j(r2);
        this.j = r6;
        int r7 = w0.g(r2);
        this.k = r7;
        this.r = r7 - f.i;
        this.q = r6 - f.e;
        this.g = ViewConfiguration.get(r2).getScaledTouchSlop();
        this.d = w0.d(37.0f);
        this.f = w0.d(27.0f);
        this.v = new com.yy.hiyo.mixmodule.minilist.ui.a(this);
    }

    public static final /* synthetic */ void A(MiniEntranceView r0, boolean r1) {
        r0.t = r1;
    }

    public static final /* synthetic */ void B(MiniEntranceView r0, boolean r1) {
        r0.s = r1;
    }

    private final void C() {
        if (e0.f() == false) goto L7;
        if (Math.abs(getScrollX()) >= Math.abs(this.q / 2)) goto L7;
    L10:
        getRootView().setGravity(8388629);
        setPadding(e0.f());
        YYLinearLayout r0 = getRootView();
        int r1 = R.drawable.bg_left;
    L12:
        r0.setBackgroundResource(r1);
        return;
    L7:
        if (e0.i() == true) goto L9;
    L11:
        setPadding(e0.i());
        getRootView().setGravity(8388627);
        r0 = getRootView();
        r1 = R.drawable.bg_right;
        goto L12
    L9:
        if (Math.abs(getScrollX()) < Math.abs(this.q / 2)) goto L11;
        goto L10
    }

    private final void D() {
        if (this.t == true) goto L6;
        getRootView().setBackgroundResource(R.drawable.bg_move);
        YYLinearLayout r0 = getRootView();
        int r1 = f.c;
        r0.setPaddingRelative(r1, 0, r1, 0);
        this.t = true;
        return;
    }

    private final void E() {
        m.l("MiniEntranceView", "onClickView", new Object[0]);
        this.a.p4();
    }

    private final boolean F(MotionEvent r9) {
        if (r9 == null) goto L4;
        Integer r0 = Integer.valueOf(r9.getAction());
    L5:
        boolean r1 = false;
        if (r0 == null) goto L12;
        if (r0.intValue() != 0) goto L12;
        this.m = (int) r9.getRawY();
        int r10 = (int) r9.getRawX();
        this.l = r10;
        this.n = r10;
        this.o = this.m;
        this.h = false;
    L44:
        return true;
    L12:
        if (r0 != null) goto L15;
    L36:
        if (r0 == null) goto L44;
        if (r0.intValue() != 1) goto L44;
        if (this.h == true) goto L43;
        E();
        goto L44
    L43:
        J();
        goto L44
    L15:
        if (r0.intValue() != 2) goto L36;
        int r2 = (int) r9.getRawX();
        int r11 = (int) r9.getRawY();
        int r3 = r2 - this.l;
        int r4 = r11 - this.m;
        if (this.h == false) goto L31;
        D();
        int r5 = getScrollX() - r3;
        int r6 = getScrollY() - r4;
        int r7 = this.q;
        int r8 = Math.abs(r5);
        if (r8 < 0) goto L22;
        if (r8 > r7) goto L22;
        boolean r12 = true;
    L23:
        if (r12 == true) goto L25;
    L35:
        this.l = r2;
        this.m = r11;
        goto L44
    L25:
        if ((-this.r) > r6) goto L28;
        if (r6 >= 1) goto L28;
        r1 = true;
    L28:
        if (r1 == false) goto L35;
        scrollBy(-r3, -r4);
    L22:
        r12 = false;
        goto L23
    L31:
        if (Math.abs(r2 - this.n) <= this.g) goto L33;
    L34:
        this.h = true;
        goto L35
    L33:
        if (Math.abs(r11 - this.o) <= this.g) goto L35;
    L4:
        r0 = null;
        goto L5
    }

    private static final boolean H(MiniEntranceView r0, View r1, MotionEvent r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        return r0.F(r2);
    }

    private final void J() {
        if (this.s == false) goto L5;
        return;
    L5:
        int r0 = getScrollX();
        int r1 = getEndX();
        ValueAnimator r2 = h.ofInt(new int[]{r0, r1});
        this.i = r2;
        if (r2 == null) goto L9;
        r2.setDuration(Math.abs(r1 - r0) / 5);
    L9:
        ValueAnimator r3 = this.i;
        if (r3 == null) goto L12;
        r3.addUpdateListener(new com.yy.hiyo.mixmodule.minilist.ui.b(this));
    L12:
        ValueAnimator r4 = this.i;
        if (r4 == null) goto L15;
        r4.addListener(new b(this));
    L15:
        com.yy.base.ani.a.c(this.i, this, "MiniEntranceView");
        ValueAnimator r5 = this.i;
        if (r5 == null) goto L19;
        r5.start();
        return;
    }

    private static final void K(MiniEntranceView r1, ValueAnimator r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "valueAnimator");
        Object r3 = r2.getAnimatedValue();
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Int");
        r1.setScrollX(((Integer) r3).intValue());
    }

    private final int getEndX() {
        if (e0.f() == false) goto L5;
        int r0 = -this.q;
    L7:
        if (Math.abs(getScrollX()) >= (this.q / 2)) goto L10;
        return 0;
    L10:
        return r0;
    L5:
        r0 = this.q;
        goto L7
    }

    private final YYLinearLayout getRootView() {
        Object r0 = this.u.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-rootView>(...)");
        return (YYLinearLayout) r0;
    }

    public static /* synthetic */ void r(MiniEntranceView r0, ValueAnimator r1) {
        K(r0, r1);
    }

    public static /* synthetic */ boolean s(MiniEntranceView r0, View r1, MotionEvent r2) {
        return H(r0, r1, r2);
    }

    private final void setPadding(boolean r4) {
        if (r4 == false) goto L5;
        YYLinearLayout r5 = getRootView();
        int r1 = f.a;
        int r2 = f.c;
    L6:
        r5.setPaddingRelative(r1, 0, r2, 0);
        return;
    L5:
        r5 = getRootView();
        r1 = f.c;
        r2 = f.a;
        goto L6
    }

    public static final /* synthetic */ void u(MiniEntranceView r0) {
        r0.C();
    }

    public static final /* synthetic */ com.yy.hiyo.mixmodule.minilist.b z(MiniEntranceView r0) {
        return r0.a;
    }

    @Override // com.yy.hiyo.mixmodule.minilist.a
    public void Q(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "view");
        getRootView().removeView(r2);
        this.q += this.f;
        scrollTo(getEndX(), getScrollY());
    }

    @Override // com.yy.hiyo.mixmodule.minilist.a
    public void b(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "view");
        int r1 = this.d;
        LinearLayout.LayoutParams r0 = new LinearLayout.LayoutParams(r1, r1);
        r0.setMarginStart(-f.a);
        r3.setLayoutParams(r0);
        getRootView().addView(r3);
        this.q -= this.f;
        scrollTo(getEndX(), getScrollY());
    }

    @Override // com.yy.hiyo.mixmodule.minilist.a
    @NotNull
    /* JADX INFO: renamed from: getContainer */
    public ViewGroup mo788getContainer() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.p == true) goto L5;
        this.p = true;
        getRootView().setOnTouchListener(this.v);
    L5:
        scrollTo(this.b, this.c);
        C();
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        getRootView().removeAllViews();
        super.onDetachedFromWindow();
    }
}
