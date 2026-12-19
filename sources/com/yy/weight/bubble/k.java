package com.yy.weight.bubble;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class k extends YYFrameLayout {

    @NotNull
    private final View a;

    @NotNull
    private final BubbleStyle b;

    @NotNull
    private final String c;
    private long d;
    private final int f;
    private final int g;

    @NotNull
    private final Runnable h;
    private boolean i;
    private boolean j;

    @Nullable
    private l k;
    private boolean l;

    public final class a {

        @Nullable
        private BubbleStyle.ArrowDirection a;

        @Nullable
        private BubbleStyle.ArrowPosPolicy b;
        private int c;
        private int d;
        private int e;
        private int f;
        private int g;
        private int h;
        final /* synthetic */ k i;

        public a(k r1) {
            this.i = r1;
        }

        @Nullable
        public final BubbleStyle.ArrowPosPolicy a() {
            return this.b;
        }

        public final int b() {
            return this.e;
        }

        @Nullable
        public final BubbleStyle.ArrowDirection c() {
            return this.a;
        }

        public final int d() {
            return this.d;
        }

        public final int e() {
            return this.f;
        }

        public final int f() {
            return this.c;
        }

        public final int g() {
            return this.g;
        }

        public final int h() {
            return this.h;
        }

        public final void i(@Nullable BubbleStyle.ArrowPosPolicy r1) {
            this.b = r1;
        }

        public final void j(int r1) {
            this.e = r1;
        }

        public final void k(@Nullable BubbleStyle.ArrowDirection r1) {
            this.a = r1;
        }

        public final void l(int r1) {
            this.d = r1;
        }

        public final void m(int r1) {
            this.f = r1;
        }

        public final void n(int r1) {
            this.c = r1;
        }

        public final void o(int r1) {
            this.g = r1;
        }

        public final void p(int r1) {
            this.h = r1;
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[BubbleStyle.ArrowDirection.values().length];
            r0[BubbleStyle.ArrowDirection.Up.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L13:
            r0[BubbleStyle.ArrowDirection.Down.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L19:
            r0[BubbleStyle.ArrowDirection.Left.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L15:
            r0[BubbleStyle.ArrowDirection.Right.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L7:
            a = r0;
        }
    }

    public k(@NotNull View r2, @NotNull BubbleStyle r3) {
        Intrinsics.checkNotNullParameter(r2, "contentView");
        Intrinsics.checkNotNullParameter(r3, "mBubbleView");
        super(r2.getContext());
        this.a = r2;
        this.b = r3;
        this.c = "BubbleView";
        this.f = w0.d(2.0f);
        this.h = new i(this);
        this.i = true;
        this.j = true;
        r2.setOnClickListener(new j(this));
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
    }

    public static /* synthetic */ void gc(k r0, View r1) {
        jc(r0, r1);
    }

    public static /* synthetic */ void hc(k r0) {
        xc(r0);
    }

    private static final void jc(k r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r0.j == false) goto L6;
        r0.lc();
        return;
    }

    private final void mc(int r10, int r11, Rect r12, int r13, int r14, RelativePos r15, int r16, int r17, int r18, a r19) {
        r19.k(r15.a());
        r19.l(0);
        qc(r10, r12, r13, r15, r16, r18, r19);
        pc(r10, r12, r15, r16, r18, r19);
        uc(r11, r12, r15, r17, r19, r14);
        BubbleStyle.ArrowDirection r0 = r19.c();
        if (r0 != null) goto L5;
        int r1 = -1;
    L7:
        if (r1 != 1) goto L9;
    L21:
        BubbleStyle.ArrowPosPolicy r2 = r15.b();
    L22:
        r19.i(r2);
        return;
    L9:
        if (r1 == 2) goto L21;
        if (r1 == 3) goto L14;
        if (r1 == 4) goto L14;
    L13:
        r2 = BubbleStyle.ArrowPosPolicy.TargetCenter;
    L14:
        int r3 = r15.d();
        if (r3 == 0) goto L13;
        if (r3 == 3) goto L20;
        if (r3 != 4) goto L13;
        r2 = BubbleStyle.ArrowPosPolicy.SelfEnd;
        goto L22
    L20:
        r2 = BubbleStyle.ArrowPosPolicy.SelfBegin;
        goto L22
    L5:
        r1 = b.a[r0.ordinal()];
        goto L7
    }

    private final void pc(int r3, Rect r4, RelativePos r5, int r6, int r7, a r8) {
        int r9 = r5.c();
        if (r9 != 0) goto L5;
        r7 = r7 * 2;
    L19:
        r8.n(r3 - r7);
        return;
    L5:
        if (r9 == 1) goto L16;
        if (r9 != 2) goto L8;
        int r10 = r4.right;
    L15:
        int r11 = r3 - r10;
    L17:
        r3 = r11 - r6;
        goto L19
    L8:
        if (r9 != 3) goto L10;
        r10 = r4.left;
        goto L15
    L10:
        if (r9 != 4) goto L21;
        r11 = r4.right;
        goto L17
    L21:
        return;
    L16:
        r11 = r4.left;
        goto L17
    }

    private final void qc(int r3, Rect r4, int r5, RelativePos r6, int r7, int r8, a r9) {
        int r10 = r6.c();
        if (r10 == 0) goto L9;
        if (r10 == 1) goto L8;
        if (r10 != 2) goto L21;
        r9.l(r9.d() | 3);
        r9.m(r4.right + r7);
        return;
    L21:
        return;
    L8:
        r9.l(r9.d() | 5);
        r9.o((r3 - r4.left) + r7);
        return;
    L9:
        int r11 = (r5 / 2) + r8;
        if (r4.centerX() >= r11) goto L13;
        r9.l(r9.d() | 3);
        r9.m(r8);
        return;
    L13:
        if ((r3 - r4.centerX()) >= r11) goto L15;
        r9.l(r9.d() | 5);
        r9.o(r8);
        return;
    L15:
        r9.l(1);
        r9.m(r4.centerX() - (r3 / 2));
    }

    private final void uc(int r2, Rect r3, RelativePos r4, int r5, a r6, int r7) {
        r6.p(0);
        r6.j(0);
        int r8 = r4.d();
        if (r8 != 0) goto L5;
        int r9 = r3.centerY() - (r7 / 2);
        int r10 = r2 - r7;
        if (r9 <= r10) goto L19;
    L18:
        r9 = r10;
    L19:
        r6.p(r9);
        return;
    L5:
        if (r8 != 1) goto L7;
        r6.l(r6.d() | 80);
        int r11 = (r2 - r3.top) + r5;
        int r12 = r2 - r7;
        if (r11 <= r12) goto L15;
        r11 = r12;
    L15:
        r6.j(r11);
        return;
    L7:
        if (r8 != 2) goto L22;
        r6.l(r6.d() | 48);
        r9 = r3.bottom + r5;
        r10 = r2 - r7;
        if (r9 <= r10) goto L19;
    }

    private final Rect wc(View r7) {
        int[] r0 = new int[2];
        r7.getLocationInWindow(r0);
        com.yy.weight.f.a.b(r0);
        int r2 = r0[0];
        return new Rect(r2, r0[1], r7.getWidth() + r2, r0[1] + r7.getHeight());
    }

    private static final void xc(k r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.lc();
    }

    public final void Ac(@NotNull View r2, @NotNull ViewGroup r3, @Nullable BubbleStyle.ArrowDirection r4) {
        Intrinsics.checkNotNullParameter(r2, "anchor");
        Intrinsics.checkNotNullParameter(r3, "parent");
        Bc(r2, r3, r4, 0);
    }

    public final void Bc(@NotNull View r10, @NotNull ViewGroup r11, @Nullable BubbleStyle.ArrowDirection r12, int r13) {
        Intrinsics.checkNotNullParameter(r10, "anchor");
        Intrinsics.checkNotNullParameter(r11, "parent");
        if (r12 != null) goto L5;
        int r14 = -1;
    L7:
        if (r14 == 1) goto L17;
        if (r14 != 2) goto L10;
        RelativePos r15 = new RelativePos(0, 1);
    L18:
        Cc(r10, r11, r15, r13, r13);
        return;
    L10:
        if (r14 != 3) goto L12;
        r15 = new RelativePos(2, 0);
        goto L18
    L12:
        if (r14 == 4) goto L14;
        r15 = new RelativePos(0, 0);
        goto L18
    L14:
        r15 = new RelativePos(1, 0);
        goto L18
    L17:
        r15 = new RelativePos(0, 2);
        goto L18
    L5:
        r14 = b.a[r12.ordinal()];
        goto L7
    }

    public final void Cc(@NotNull View r18, @NotNull ViewGroup r19, @NotNull RelativePos r20, int r21, int r22) {
        Intrinsics.checkNotNullParameter(r18, "anchor");
        Intrinsics.checkNotNullParameter(r19, "parent");
        Intrinsics.checkNotNullParameter(r20, "relativePos");
        boolean r14 = true;
        this.l = true;
        int r2 = Resources.getSystem().getDisplayMetrics().widthPixels;
        int r3 = r19.getHeight();
        Rect r4 = wc(r18);
        this.a.measure(View.MeasureSpec.makeMeasureSpec(r2 - (this.f * 2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(r3 - (this.f * 2), Integer.MIN_VALUE));
        int r15 = this.a.getMeasuredWidth();
        int r6 = this.a.getMeasuredHeight();
        a r11 = new a(this);
        mc(r2, r3, r4, r15, r6, r20, r21, r22, this.f, r11);
        this.b.setArrowDirection(r11.c());
        this.b.setArrowPosPolicy(r11.a());
        this.b.setArrowTo(r18);
        this.b.setArrowPosDelta(this.g);
        this.a.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        View r0 = this.a;
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        if (r1 == null) goto L29;
        FrameLayout.LayoutParams r5 = (FrameLayout.LayoutParams) r1;
        if (r15 <= r11.f()) goto L7;
        r5.width = r11.f();
    L7:
        r5.gravity = r11.d();
        r5.leftMargin = r11.e();
        r5.rightMargin = r11.g();
        r5.bottomMargin = r11.b();
        r5.topMargin = r11.h();
        r0.setLayoutParams(r5);
        if (indexOfChild(this.a) != (-1)) goto L11;
        r14 = false;
    L11:
        if (r14 == true) goto L14;
        addView(this.a);
    L14:
        if (getParent() != null) goto L16;
    L24:
        r19.addView(this);
        long r7 = this.d;
        if (r7 <= 0) goto L32;
        setCancelOnLater(r7);
        return;
    L32:
        return;
    L16:
        if ((getParent() instanceof ViewGroup) == false) goto L24;
        ViewParent r8 = getParent();     // Catch: Exception -> L19
        Intrinsics.f(r8, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L19
        ((ViewGroup) r8).removeView(this);     // Catch: Exception -> L19
    L19:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L24;
        throw e;
    L29:
        throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
    }

    @NotNull
    public final View getContentView() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final boolean isShowing() {
        return this.l;
    }

    public final void lc() {
        this.l = false;
        u.Z(this.h);
        if (getParent() != null) goto L5;
    L13:
        l r0 = this.k;
        if (r0 == null) goto L19;
        r0.onDismiss();
        return;
    L19:
        return;
    L5:
        if ((getParent() instanceof ViewGroup) == false) goto L13;
        ViewParent r1 = getParent();     // Catch: Exception -> L8
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r1).removeView(this);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L13;
        throw e;
    }

    @Override // android.view.View
    public boolean onTouchEvent(@Nullable MotionEvent r2) {
        if (this.i == false) goto L6;
        lc();
    L6:
        return super.onTouchEvent(r2);
    }

    public final void setCancelOnLater(long r4) {
        u.Z(this.h);
        this.d = r4;
        if (r4 <= 0) goto L6;
        u.X(this.h, r4);
        return;
    }

    public final void setCancelOnTouch(boolean r1) {
        this.j = r1;
    }

    public final void setCancelOnTouchOutside(boolean r1) {
        this.i = r1;
        setFocusable(r1);
    }

    public final void setOnDismissListener(@NotNull l r2) {
        Intrinsics.checkNotNullParameter(r2, "onDismissListener");
        this.k = r2;
    }

    public final void setShowing(boolean r1) {
        this.l = r1;
    }
}
