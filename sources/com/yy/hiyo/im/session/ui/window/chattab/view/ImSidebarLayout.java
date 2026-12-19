package com.yy.hiyo.im.session.ui.window.chattab.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.g0;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ImSidebarLayout extends ViewGroup {
    public ImSidebarLayout(@Nullable Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public ImSidebarLayout(@Nullable Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    private final int a(View r3) {
        int r0 = r3.getMeasuredHeight();
        ViewGroup.LayoutParams r4 = r3.getLayoutParams();
        Intrinsics.f(r4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams r5 = (ViewGroup.MarginLayoutParams) r4;
        return r0 + (r5.topMargin + r5.bottomMargin);
    }

    private final int b(View r3) {
        int r0 = r3.getMeasuredWidth();
        ViewGroup.LayoutParams r4 = r3.getLayoutParams();
        Intrinsics.f(r4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams r5 = (ViewGroup.MarginLayoutParams) r4;
        return r0 + (r5.leftMargin + r5.rightMargin);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(@Nullable ViewGroup.LayoutParams r1) {
        return r1 instanceof ViewGroup.MarginLayoutParams;
    }

    @Override // android.view.ViewGroup
    @NotNull
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    @NotNull
    public ViewGroup.LayoutParams generateLayoutParams(@Nullable AttributeSet r3) {
        return new ViewGroup.MarginLayoutParams(getContext(), r3);
    }

    @Override // android.view.ViewGroup
    @NotNull
    protected ViewGroup.LayoutParams generateLayoutParams(@Nullable ViewGroup.LayoutParams r2) {
        return new ViewGroup.MarginLayoutParams(r2);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r5, int r6, int r7, int r8, int r9) {
        int r10 = 0;
        int r11 = 0;
    L4:
        if (r10 >= 3) goto L6;
        View r12 = getChildAt(r10);
        ViewGroup.LayoutParams r13 = r12.getLayoutParams();
        Intrinsics.f(r13, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams r14 = (ViewGroup.MarginLayoutParams) r13;
        int r0 = r14.leftMargin + 0;
        int r1 = r12.getMeasuredWidth() + r0;
        int r2 = r14.topMargin + r11;
        int r3 = r12.getMeasuredHeight() + r2;
        r12.layout(r0, r2, r1, r3);
        r11 = r11 + (((r3 - r2) + r14.topMargin) + r14.bottomMargin);
        r10 = r10 + 1;
        goto L4
    }

    @Override // android.view.View
    protected void onMeasure(int r12, int r13) {
        if (getChildCount() != 3) goto L11;
        measureChildWithMargins(getChildAt(0), r12, 0, r13, 0);
        measureChildWithMargins(getChildAt(2), r12, 0, r13, 0);
        View r2 = getChildAt(0);
        Intrinsics.checkNotNullExpressionValue(r2, "getChildAt(0)");
        int r3 = a(r2);
        View r4 = getChildAt(2);
        Intrinsics.checkNotNullExpressionValue(r4, "getChildAt(2)");
        int r5 = a(r4);
        measureChildWithMargins(getChildAt(1), r12, 0, r13, r3 + r5);
        View r6 = getChildAt(1);
        Intrinsics.checkNotNullExpressionValue(r6, "getChildAt(1)");
        int r7 = a(r6);
        IntRange r8 = new IntRange(0, 2);
        ArrayList r0 = new ArrayList(r.w(r8, 10));
        Iterator<Integer> r1 = r8.iterator();
    L6:
        if (r1.hasNext() == false) goto L8;
        View r9 = getChildAt(((g0) r1).nextInt());
        Intrinsics.checkNotNullExpressionValue(r9, "getChildAt(it)");
        r0.add(Integer.valueOf(b(r9)));
        goto L6
    L8:
        Object r10 = r.w0(r0);
        Intrinsics.e(r10);
        setMeasuredDimension(View.resolveSize(((Number) r10).intValue(), r12), View.resolveSize((r3 + r7) + r5, r13));
        return;
    L11:
        throw new RuntimeException("children count must be 3!");
    }
}
