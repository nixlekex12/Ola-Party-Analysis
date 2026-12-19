package com.yy.hiyo.bbs.bussiness.post.postdetail.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Scroller;
import androidx.core.view.q0;
import androidx.core.view.r0;
import androidx.core.view.s0;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class SwipeOutLayout extends YYFrameLayout implements s0, q0, r0 {

    @NotNull
    public static final a m = null;

    @Nullable
    private b a;
    private boolean b;

    @Nullable
    private VelocityTracker c;
    private int d;
    private int f;
    private boolean g;

    @NotNull
    private final Scroller h;
    private float i;
    private float j;
    private boolean k;
    private int l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void a();
    }

    static {
        m = new a(null);
    }

    public SwipeOutLayout(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        this.h = new Scroller(getContext());
        ViewConfiguration r4 = ViewConfiguration.get(getContext());
        this.l = r4.getScaledTouchSlop();
        this.d = r4.getScaledMinimumFlingVelocity();
        this.f = r4.getScaledMaximumFlingVelocity();
    }

    public static /* synthetic */ void gc(SwipeOutLayout r0) {
        jc(r0);
    }

    private final void hc() {
        postDelayed(new g(this), this.h.getDuration());
    }

    private static final void jc(SwipeOutLayout r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.b == true) goto L9;
        b r0 = r1.a;
        if (r0 == null) goto L7;
        r0.a();
    L7:
        r1.b = true;
        return;
    }

    private final boolean lc(ViewGroup r7, float r8, float r9) {
        int r0 = r7.getChildCount();
        if (r0 < 0) goto L21;
        int r2 = 0;
    L5:
        View r3 = r7.getChildAt(r2);
        if (r3 != null) goto L9;
    L19:
        if (r2 == r0) goto L21;
        r2 = r2 + 1;
        goto L5
    L9:
        if (qc(r3, r8, r9) == false) goto L19;
        if (mc(r3) == true) goto L13;
        if ((r3 instanceof ViewGroup) == false) goto L19;
        if (lc((ViewGroup) r3, r8, r9) == false) goto L19;
        return true;
    L13:
        return true;
    L21:
        return false;
    }

    private final boolean mc(View r3) {
        if (r3.canScrollVertically(-1) == false) goto L5;
        return true;
    L5:
        if (r3.canScrollVertically(1) == true) goto L10;
        return false;
    L10:
        return true;
    }

    private final void pc() {
        if (this.c != null) goto L6;
        this.c = VelocityTracker.obtain();
        return;
    }

    private final boolean qc(View r6, float r7, float r8) {
        int[] r0 = new int[2];
        r6.getLocationOnScreen(r0);
        int r2 = r0[0];
        if (r2 <= r7) goto L5;
        return false;
    L5:
        if (r7 > (r2 + r6.getWidth())) goto L13;
        int r9 = r0[1];
        if (r9 <= r8) goto L9;
        return false;
    L9:
        if (r8 > (r9 + r6.getHeight())) goto L15;
        return true;
    L15:
        return false;
    L13:
        return false;
    }

    private final void uc() {
        VelocityTracker r0 = this.c;
        if (r0 == null) goto L5;
        r0.recycle();
    L5:
        this.c = null;
    }

    private final void wc(boolean r5) {
        if (r5 == false) goto L5;
        this.h.startScroll(0, getScrollY(), 0, Math.abs(getScrollY()));
        this.b = false;
    L6:
        invalidate();
        return;
    L5:
        this.h.startScroll(0, getScrollY(), 0, -(getHeight() - Math.abs(getScrollY())));
        hc();
        goto L6
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.h.computeScrollOffset() == false) goto L6;
        scrollTo(this.h.getCurrX(), this.h.getCurrY());
        invalidate();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(@Nullable MotionEvent r3) {
        if (r3 == null) goto L12;
        if (r3.getAction() != 0) goto L7;
        this.g = true;
    L7:
        if (r3.getAction() != 1) goto L9;
    L10:
        this.g = false;
        goto L12
    L9:
        if (r3.getAction() == 3) goto L10;
    L12:
        return super.dispatchTouchEvent(r3);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(@Nullable MotionEvent r6) {
        boolean r1 = true;
        if (this.b == false) goto L5;
        return true;
    L5:
        float r0 = 0.0f;
        if (r6 == null) goto L8;
        float r2 = r6.getRawX();
    L9:
        if (r6 == null) goto L12;
        r0 = r6.getRawY();
    L12:
        if (lc(this, r2, r0) == false) goto L14;
        return false;
    L14:
        if (r6 == null) goto L16;
        Integer r3 = Integer.valueOf(r6.getAction());
    L17:
        if (r3 == null) goto L25;
        if (r3.intValue() != 0) goto L25;
        this.k = false;
        this.i = r6.getY();
        VelocityTracker r4 = this.c;
        if (r4 == null) goto L57;
    L23:
        r4.addMovement(r6);
    L57:
        return this.k;
    L25:
        if (r3 != null) goto L28;
    L42:
        if (r3 == null) goto L48;
        if (r3.intValue() != 1) goto L48;
    L54:
        if (r1 == false) goto L57;
        this.k = false;
        uc();
    L48:
        if (r3 != null) goto L51;
    L53:
        r1 = false;
        goto L54
    L51:
        if (r3.intValue() != 3) goto L53;
    L28:
        if (r3.intValue() != 2) goto L42;
        float r5 = Math.abs(r6.getY() - this.i);
        int r7 = this.l;
        if (r5 <= r7) goto L57;
        if (this.k == true) goto L57;
        this.k = true;
        this.j = this.i + r7;
        ViewParent r8 = getParent();
        if (r8 == null) goto L36;
        r8.requestDisallowInterceptTouchEvent(true);
    L36:
        pc();
        VelocityTracker r9 = this.c;
        if (r9 == null) goto L39;
        r9.clear();
    L39:
        r4 = this.c;
        if (r4 == null) goto L57;
    L16:
        r3 = null;
        goto L17
    L8:
        r2 = 0.0f;
        goto L9
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(@NotNull View r2, float r3, float r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, "target");
        return super.onNestedFling(r2, r3, r4, r5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(@NotNull View r2, float r3, float r4) {
        Intrinsics.checkNotNullParameter(r2, "target");
        if (getScrollY() >= 0) goto L11;
        if (((int) r4) <= 0) goto L7;
        boolean r5 = true;
    L8:
        wc(r5);
        return true;
    L7:
        r5 = false;
        goto L8
    L11:
        return super.onNestedPreFling(r2, r3, r4);
    }

    @Override // androidx.core.view.q0
    public void onNestedPreScroll(@NotNull View r3, int r4, int r5, @NotNull int[] r6, int r7) {
        Intrinsics.checkNotNullParameter(r3, "target");
        Intrinsics.checkNotNullParameter(r6, "consumed");
        if (r5 > 0) goto L5;
    L7:
        boolean r0 = false;
    L8:
        if (r5 < 0) goto L10;
    L12:
        boolean r8 = false;
    L13:
        if (r0 == true) goto L15;
        if (r8 == true) goto L15;
        return;
    L15:
        scrollBy(0, r5);
        r6[1] = r5;
        return;
    L10:
        if (r3.canScrollVertically(-1) == true) goto L12;
        r8 = true;
        goto L13
    L5:
        if (getScrollY() >= 0) goto L7;
        r0 = true;
        goto L8
    }

    @Override // androidx.core.view.q0
    public void onNestedScroll(@NotNull View r1, int r2, int r3, int r4, int r5, int r6) {
        Intrinsics.checkNotNullParameter(r1, "target");
    }

    @Override // androidx.core.view.r0
    public void onNestedScroll(@NotNull View r1, int r2, int r3, int r4, int r5, int r6, @NotNull int[] r7) {
        Intrinsics.checkNotNullParameter(r1, "target");
        Intrinsics.checkNotNullParameter(r7, "consumed");
    }

    @Override // androidx.core.view.q0
    public void onNestedScrollAccepted(@NotNull View r1, @NotNull View r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r1, "child");
        Intrinsics.checkNotNullParameter(r2, "target");
    }

    @Override // androidx.core.view.q0
    public boolean onStartNestedScroll(@NotNull View r2, @NotNull View r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "child");
        Intrinsics.checkNotNullParameter(r3, "target");
        if ((r4 & 2) == 0) goto L6;
        if (r5 != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // androidx.core.view.q0
    public void onStopNestedScroll(@NotNull View r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "target");
        if (r3 == 0) goto L5;
        return;
    L5:
        if (this.g == false) goto L7;
        return;
    L7:
        if (this.h.isFinished() == true) goto L9;
        return;
    L9:
        if (getScrollY() < 0) goto L11;
    L13:
        boolean r4 = true;
    L14:
        wc(r4);
        return;
    L11:
        if (Math.abs(getScrollY()) <= (getHeight() / 2)) goto L13;
        r4 = false;
        goto L14
    }

    @Override // android.view.View
    public boolean onTouchEvent(@Nullable MotionEvent r8) {
        if (this.b == false) goto L5;
        return false;
    L5:
        if (r8 == null) goto L7;
        Integer r0 = Integer.valueOf(r8.getAction());
    L8:
        float r2 = 0.0f;
        if (r0 == null) goto L15;
        if (r0.intValue() != 0) goto L15;
        this.j = r8.getY();
    L60:
        if (r8 == null) goto L62;
        r2 = r8.getY();
    L62:
        this.j = r2;
        VelocityTracker r1 = this.c;
        if (r1 == null) goto L66;
        r1.addMovement(r8);
    L66:
        return this.k;
    L15:
        if (r0 == null) goto L23;
        if (r0.intValue() != 2) goto L23;
        if (this.k == false) goto L60;
        scrollBy(0, (int) (this.j - r8.getY()));
        invalidate();
    L23:
        if (r0 == null) goto L29;
        if (r0.intValue() != 1) goto L29;
    L27:
        boolean r3 = true;
    L35:
        if (r3 == false) goto L60;
        if (this.k == true) goto L39;
    L59:
        uc();
        this.k = false;
        goto L60
    L39:
        if (this.h.isFinished() == true) goto L41;
        this.h.abortAnimation();
    L41:
        VelocityTracker r4 = this.c;
        if (r4 == null) goto L44;
        r4.computeCurrentVelocity(1000, this.f);
    L44:
        VelocityTracker r5 = this.c;
        if (r5 == null) goto L47;
        float r6 = r5.getYVelocity();
    L49:
        if (Math.abs(r6) <= this.d) goto L54;
        if (r6 <= 0.0f) goto L58;
    L52:
        wc(false);
    L58:
        wc(true);
        goto L59
    L54:
        if (getScrollY() >= 0) goto L58;
        if (Math.abs(getScrollY()) <= (getHeight() / 2)) goto L58;
    L47:
        r6 = 0.0f;
    L29:
        if (r0 != null) goto L32;
    L34:
        r3 = false;
        goto L35
    L32:
        if (r0.intValue() != 3) goto L34;
    L7:
        r0 = null;
        goto L8
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean r1) {
        if (r1 == false) goto L4;
        uc();
    L4:
        super.requestDisallowInterceptTouchEvent(r1);
    }

    @Override // android.view.View
    public void scrollTo(int r1, int r2) {
        if (r2 <= 0) goto L4;
        r2 = 0;
    L4:
        super.scrollTo(r1, r2);
    }

    public final void setOnSwipeOutListener(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.a = r2;
    }
}
