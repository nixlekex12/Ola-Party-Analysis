package com.yy.hiyo.bbs.bussiness.post.postdetail.v2.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.q0;
import androidx.core.view.t0;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.a1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class BbsDetailRecyclerView extends YYRecyclerView implements q0 {

    @NotNull
    private final t0 f;
    private boolean g;
    private final int h;
    private float i;
    private float j;
    private float k;
    private float l;

    @Nullable
    private BbsDetailScrollView m;

    @NotNull
    private a n;

    @Nullable
    private Function1<? super Integer, Unit> o;

    public static final class a extends v {
        final /* synthetic */ BbsDetailRecyclerView f;

        a(BbsDetailRecyclerView r1) {
            this.f = r1;
        }

        @Override // androidx.recyclerview.widget.v, androidx.recyclerview.widget.z
        @Nullable
        public int[] c(@NotNull RecyclerView.m r3, @NotNull View r4) {
            Intrinsics.checkNotNullParameter(r3, "layoutManager");
            Intrinsics.checkNotNullParameter(r4, "targetView");
            Function1 r0 = BbsDetailRecyclerView.b(this.f);
            if (r0 == null) goto L6;
            r0.invoke(Integer.valueOf(r3.getPosition(r4)));
        L6:
            return super.c(r3, r4);
        }
    }

    public BbsDetailRecyclerView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public BbsDetailRecyclerView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.f = new t0(this);
        this.h = a1.f().b(2);
        a r5 = new a(this);
        this.n = r5;
        r5.b(this);
    }

    public static final /* synthetic */ Function1 b(BbsDetailRecyclerView r0) {
        return r0.o;
    }

    private final void c() {
        View r0 = this.n.h(getLayoutManager());
        if ((r0 instanceof BbsDetailScrollView) == false) goto L6;
        this.m = (BbsDetailScrollView) r0;
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean dispatchNestedFling(float r1, float r2, boolean r3) {
        return super.dispatchNestedFling(r1, r2, r3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean dispatchNestedPreScroll(int r1, int r2, @Nullable int[] r3, @Nullable int[] r4) {
        return super.dispatchNestedPreScroll(r1, r2, r3, r4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public boolean dispatchNestedScroll(int r1, int r2, int r3, int r4, @Nullable int[] r5, int r6) {
        return super.dispatchNestedScroll(r1, r2, r3, r4, r5, r6);
    }

    public final boolean getAllowStopScrollWhenTouch() {
        return this.g;
    }

    @Nullable
    public final NestedScrollView getCurScrollView() {
        View r0 = this.n.h(getLayoutManager());
        if ((r0 instanceof BbsDetailScrollView) == true) goto L7;
        return null;
    L7:
        return (BbsDetailScrollView) r0;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRecyclerView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(@NotNull MotionEvent r10) {
        Intrinsics.checkNotNullParameter(r10, "ev");
        boolean r1 = false;
        if (getScrollState() != 0) goto L5;
    L7:
        float r0 = r10.getX();
        float r2 = r10.getY();
        int r3 = r10.getAction() & 255;
        boolean r4 = true;
        if (r3 == 0) goto L37;
        if (r3 != 1) goto L11;
    L13:
        float r5 = r0 - this.i;
        float r6 = r2 - this.j;
        float r7 = Math.abs(r6) / Math.abs(r5);
        if (r7 <= 1.3f) goto L18;
        if (Math.abs(r6) <= this.h) goto L18;
    L19:
        BbsDetailScrollView r8 = this.m;
        if (r8 == null) goto L24;
        Intrinsics.e(r8);
        if (r8.canScrollVertically(-((int) r6)) == false) goto L24;
        r1 = true;
    L24:
        requestDisallowInterceptTouchEvent(r1);
        r4 = r1;
    L40:
        this.i = r0;
        this.j = r2;
        boolean r9 = !r4;
        if (r4 == false) goto L44;
        super.onInterceptTouchEvent(r10);
        return r9;
    L44:
        return super.onInterceptTouchEvent(r10);
    L18:
        if (r7 > 3.0f) goto L19;
        if (Math.abs(r2 - this.l) > this.h) goto L35;
        float r11 = Math.abs(r0 - this.k);
        int r12 = this.h;
        if (r11 > r12) goto L35;
        if (r5 > r12) goto L35;
        if (r6 > r12) goto L35;
        r4 = false;
    L35:
        requestDisallowInterceptTouchEvent(false);
        goto L40
    L11:
        if (r3 == 2) goto L13;
    L37:
        if (getScrollState() == 0) goto L39;
        stopScroll();
    L39:
        c();
        this.l = r2;
        this.k = r0;
        goto L40
    L5:
        if (this.g == false) goto L7;
        this.g = false;
        stopScroll();
        goto L7
    }

    @Override // androidx.core.view.q0
    public void onNestedPreScroll(@NotNull View r1, int r2, int r3, @NotNull int[] r4, int r5) {
        Intrinsics.checkNotNullParameter(r1, "target");
        Intrinsics.checkNotNullParameter(r4, "consumed");
    }

    @Override // androidx.core.view.q0
    public void onNestedScroll(@NotNull View r1, int r2, int r3, int r4, int r5, int r6) {
        Intrinsics.checkNotNullParameter(r1, "target");
    }

    @Override // androidx.core.view.q0
    public void onNestedScrollAccepted(@NotNull View r2, @NotNull View r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "child");
        Intrinsics.checkNotNullParameter(r3, "target");
        this.f.c(r2, r3, r4, r5);
    }

    @Override // androidx.core.view.q0
    public boolean onStartNestedScroll(@NotNull View r1, @NotNull View r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r1, "child");
        Intrinsics.checkNotNullParameter(r2, "target");
        if ((r1 instanceof BbsDetailScrollView) == false) goto L7;
        this.m = (BbsDetailScrollView) r1;
        m.l("BbsDetailRecyclerView", "onStartNestedScroll update curNestedScrollView " + r1, new Object[0]);
        return true;
    L7:
        return true;
    }

    @Override // androidx.core.view.q0
    public void onStopNestedScroll(@NotNull View r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "target");
        this.f.e(r2, r3);
    }

    public final void setAllowStopScrollWhenTouch(boolean r1) {
        this.g = r1;
    }

    public final void setOnFindSnapPositionListener(@Nullable Function1<? super Integer, Unit> r1) {
        this.o = r1;
    }
}
