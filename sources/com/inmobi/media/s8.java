package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class s8 extends ViewGroup {

    public static final class a extends ViewGroup.LayoutParams {
        public int a;
        public int b;

        public a(int r1, int r2) {
            super(r1, r2);
        }

        public a(@Nullable ViewGroup.LayoutParams r1) {
            super(r1);
        }
    }

    public s8(@Nullable Context r1) {
        super(r1);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(@NotNull ViewGroup.LayoutParams r2) {
        Intrinsics.checkNotNullParameter(r2, "p");
        return r2 instanceof a;
    }

    @Override // android.view.ViewGroup
    @NotNull
    public ViewGroup.LayoutParams generateLayoutParams(@NotNull ViewGroup.LayoutParams r2) {
        Intrinsics.checkNotNullParameter(r2, "p");
        return new a(r2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean r4, int r5, int r6, int r7, int r8) {
        int r9 = getChildCount();
        if (r9 <= 0) goto L15;
        int r10 = 0;
    L5:
        int r11 = r10 + 1;
        View r12 = getChildAt(r10);
        if (r12.getVisibility() == 8) goto L12;
        ViewGroup.LayoutParams r13 = r12.getLayoutParams();
        if (r13 == null) goto L11;
        a r14 = (a) r13;
        int r15 = r14.a;
        r12.layout(r15, r14.b, r12.getMeasuredWidth() + r15, r14.b + r12.getMeasuredHeight());
        goto L12
    L11:
        throw new NullPointerException("null cannot be cast to non-null type com.inmobi.ads.viewsv2.NativeContainerLayout.LayoutParams");
    L12:
        if (r11 >= r9) goto L18;
        r10 = r11;
        goto L5
    L18:
        return;
    }

    @Override // android.view.View
    public void onMeasure(int r9, int r10) {
        measureChildren(r9, r10);
        int r0 = getChildCount();
        int r1 = 0;
        if (r0 <= 0) goto L15;
        int r2 = 0;
        int r3 = 0;
    L5:
        int r4 = r1 + 1;
        View r5 = getChildAt(r1);
        if (r5.getVisibility() == 8) goto L12;
        ViewGroup.LayoutParams r6 = r5.getLayoutParams();
        if (r6 == null) goto L11;
        a r7 = (a) r6;
        int r8 = r7.a + r5.getMeasuredWidth();
        int r11 = r7.b + r5.getMeasuredHeight();
        int r12 = Math.max(r3, r8);
        r2 = Math.max(r2, r11);
        r3 = r12;
        goto L12
    L11:
        throw new NullPointerException("null cannot be cast to non-null type com.inmobi.ads.viewsv2.NativeContainerLayout.LayoutParams");
    L12:
        if (r4 >= r0) goto L13;
        r1 = r4;
        goto L5
    L13:
        r1 = r2;
    L16:
        int r13 = Math.max(r1, getSuggestedMinimumHeight());
        setMeasuredDimension(View.resolveSize(Math.max(r3, getSuggestedMinimumWidth()), r9), View.resolveSize(r13, r10));
        return;
    L15:
        r3 = 0;
        goto L16
    }
}
