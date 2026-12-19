package com.yy.hiyo.channel.module.recommend.v3.ui.follow;

import android.animation.ValueAnimator;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class StackLayoutManager extends RecyclerView.m {
    private boolean a;
    private int b;
    private int c;
    private int d;
    private int f;

    @Nullable
    private ValueAnimator g;

    public StackLayoutManager() {
        this(false, 1, null);
    }

    public StackLayoutManager(boolean r1) {
        this.a = r1;
        this.c = -1;
    }

    public /* synthetic */ StackLayoutManager(boolean r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = false;
    L5:
        this(r1);
    }

    public static /* synthetic */ void a(StackLayoutManager r0, ValueAnimator r1) {
        h(r0, r1);
    }

    private final void b() {
        ValueAnimator r0 = this.g;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isStarted() == false) goto L7;
    L8:
        r0.cancel();
        return;
    L7:
        if (r0.isRunning() == true) goto L8;
    }

    private final int c(RecyclerView.s r1, RecyclerView.x r2, int r3) {
        int r4 = f(r1, r2, r3);
        g(r1);
        return r4;
    }

    private final int d(View r3) {
        ViewGroup.LayoutParams r0 = r3.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        RecyclerView.LayoutParams r1 = (RecyclerView.LayoutParams) r0;
        return (getDecoratedMeasuredWidth(r3) + ((ViewGroup.MarginLayoutParams) r1).leftMargin) + ((ViewGroup.MarginLayoutParams) r1).rightMargin;
    }

    private final int e(View r3) {
        ViewGroup.LayoutParams r0 = r3.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        RecyclerView.LayoutParams r1 = (RecyclerView.LayoutParams) r0;
        return (getDecoratedMeasuredHeight(r3) + ((ViewGroup.MarginLayoutParams) r1).topMargin) + ((ViewGroup.MarginLayoutParams) r1).bottomMargin;
    }

    private final int f(RecyclerView.s r17, RecyclerView.x r18, int r19) {
        detachAndScrapAttachedViews(r17);
        if (this.c != (-1)) goto L5;
        View r0 = r17.o(0);
        measureChildWithMargins(r0, 0, 0);
        this.d = d(r0);
        this.f = e(r0);
    L6:
        View r9 = r0;
        if (this.a == true) goto L15;
        int r1 = this.b;
        if (r1 >= 0) goto L13;
        this.b = 0;
    L11:
        int r10 = 0;
    L16:
        int r2 = this.b;
        if (r2 >= 0) goto L19;
        boolean r11 = true;
    L20:
        if (r11 == false) goto L22;
        int r3 = (getItemCount() - 1) - ((Math.abs(this.b) / this.d) % getItemCount());
    L23:
        this.c = r3;
        int r4 = this.b;
        int r5 = this.d;
        float r12 = (r4 % r5) / r5;
        if (this.c != (getItemCount() - 1)) goto L26;
        int r6 = 0;
    L28:
        if (this.a == false) goto L30;
    L33:
        int r13 = r6;
        if (this.a == false) goto L39;
        Integer[] r7 = new Integer[2];
        if (r11 == false) goto L38;
        r7[0] = Integer.valueOf(this.c);
        r7[1] = Integer.valueOf(r13);
        List r8 = r.p(r7);
    L43:
        Iterator r14 = r8.iterator();
    L45:
        if (r14.hasNext() == false) goto L60;
        int r15 = ((Number) r14.next()).intValue();
        if (r15 != 0) goto L50;
        if (r9 == null) goto L50;
        View r16 = r9;
    L51:
        addView(r16);
        measureChildWithMargins(r16, 0, 0);
        int r20 = getPaddingTop();
        int r21 = this.d;
        int r22 = this.f + getPaddingTop();
        if (r11 == false) goto L56;
        if (r15 == r13) goto L57;
    L58:
        int r23 = r21;
        int r24 = 0;
    L59:
        layoutDecoratedWithMargins(r16, r24, r20, r23, r22);
    L57:
        int r25 = this.d;
        r24 = -((int) (r25 * r12));
        r23 = (int) ((1.0f - r12) * r25);
        goto L59
    L56:
        if (r15 != this.c) goto L58;
    L50:
        r16 = r17.o(r15);
        Intrinsics.checkNotNullExpressionValue(r16, "{\n                recycl…Position(i)\n            }");
        goto L51
    L60:
        return r10;
    L38:
        r7[0] = Integer.valueOf(r13);
        r7[1] = Integer.valueOf(this.c);
        r8 = r.p(r7);
        goto L43
    L39:
        int r26 = this.c;
        if (r13 != r26) goto L42;
        r8 = r.e(Integer.valueOf(r26));
        goto L43
    L42:
        r8 = r.p(new Integer[]{Integer.valueOf(r13), Integer.valueOf(this.c)});
        goto L43
    L30:
        if (this.c != (getItemCount() - 1)) goto L33;
        if (r6 != 0) goto L33;
        r6 = this.c;
        goto L33
    L26:
        r6 = this.c + 1;
        goto L28
    L22:
        int r27 = r2 / this.d;
        this.c = r27;
        r3 = r27 % getItemCount();
        goto L23
    L19:
        r11 = false;
        goto L20
    L13:
        if (r1 <= ((getItemCount() - 1) * this.d)) goto L15;
        this.b = (getItemCount() - 1) * this.d;
    L15:
        r10 = r19;
        goto L16
    L5:
        r0 = null;
        goto L6
    }

    private final void g(RecyclerView.s r7) {
        List<RecyclerView.a0> r0 = r7.k();
        Intrinsics.checkNotNullExpressionValue(r0, "recycler.scrapList");
        int r1 = r0.size();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L9;
        removeAndRecycleView(r0.get(r2).itemView, r7);     // Catch: Exception -> L6
    L8:
        r2 = r2 + 1;
    L6:
        e = move-exception;
        Log.e("cpt", "recycleChildren: " + e.getMessage());
        goto L8
    }

    private static final void h(StackLayoutManager r1, ValueAnimator r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        Object r3 = r2.getAnimatedValue();
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Float");
        r1.b = (int) ((Float) r3).floatValue();
        r1.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean canScrollHorizontally() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean canScrollVertically() {
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    @NotNull
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onLayoutChildren(@NotNull RecyclerView.s r2, @NotNull RecyclerView.x r3) {
        Intrinsics.checkNotNullParameter(r2, "recycler");
        Intrinsics.checkNotNullParameter(r3, "state");
        super.onLayoutChildren(r2, r3);
        if (r3.c() != 0) goto L6;
        removeAndRecycleAllViews(r2);
        return;
    L6:
        c(r2, r3, 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int scrollHorizontallyBy(int r2, @NotNull RecyclerView.s r3, @NotNull RecyclerView.x r4) {
        Intrinsics.checkNotNullParameter(r3, "recycler");
        Intrinsics.checkNotNullParameter(r4, "state");
        if (r2 != 0) goto L5;
        return 0;
    L5:
        if (getChildCount() == 0) goto L11;
        this.b += r2;
        return c(r3, r4, r2);
    L11:
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void scrollToPosition(int r2) {
        if (getItemCount() != 0) goto L5;
        return;
    L5:
        this.b = r2 * this.d;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void smoothScrollToPosition(@Nullable RecyclerView r4, @Nullable RecyclerView.x r5, int r6) {
        b();
        if (this.g != null) goto L14;
        ValueAnimator r7 = com.yy.base.ani.h.ofFloat(new float[0]);
        this.g = r7;
        if (r7 == null) goto L8;
        r7.setDuration(300);
    L8:
        ValueAnimator r8 = this.g;
        if (r8 == null) goto L12;
        r8.addUpdateListener(new p(this));
    L12:
        if ((r4 instanceof com.yy.base.memoryrecycle.views.g) == false) goto L14;
        com.yy.base.ani.a.c(this.g, r4, "ChannelRecommendMultiVideo");
    L14:
        ValueAnimator r9 = this.g;
        if (r9 == null) goto L17;
        r9.setFloatValues(new float[]{this.b, r6 * this.d});
    L17:
        ValueAnimator r10 = this.g;
        if (r10 == null) goto L21;
        r10.start();
        return;
    }
}
