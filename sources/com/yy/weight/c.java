package com.yy.weight;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class c extends RecyclerView.l {

    @NotNull
    private final Context a;
    private final int b;
    private final int c;
    private final int d;
    private final int f;

    @NotNull
    private final String g;

    @NotNull
    private final int[] h;

    @Nullable
    private Drawable i;
    private int j;

    @NotNull
    private final Rect k;

    public c(@NotNull Context r4, int r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        this.a = r4;
        this.b = r5;
        this.c = r6;
        this.f = 1;
        this.g = "DividerItem";
        int[] r7 = {R.attr.listDivider};
        this.h = r7;
        this.k = new Rect();
        TypedArray r8 = r4.obtainStyledAttributes(r7);
        Intrinsics.checkNotNullExpressionValue(r8, "context.obtainStyledAttributes(ATTRS)");
        Drawable r9 = r8.getDrawable(0);
        this.i = r9;
        if (r9 != null) goto L5;
        Log.w("DividerItem", "@android:attr/listDivider was not set in the theme used for this DividerItemDecoration. Please set that attribute all call setDrawable()");
    L5:
        r8.recycle();
        setOrientation(r5);
    }

    private final void b(Canvas r9, RecyclerView r10) {
        r9.save();
        int r1 = 0;
        if (r10.getClipToPadding() == false) goto L5;
        int r0 = r10.getPaddingTop() + this.c;
        int r2 = (r10.getHeight() - r10.getPaddingBottom()) - this.c;
        r9.clipRect(r10.getPaddingLeft(), r0, r10.getWidth() - r10.getPaddingRight(), r2);
    L6:
        RecyclerView.Adapter r3 = r10.getAdapter();
        if (r3 == null) goto L9;
        int r4 = r3.getItemCount() - 1;
    L10:
        int r5 = r10.getChildCount();
    L11:
        if (r1 >= r5) goto L16;
        View r6 = r10.getChildAt(r1);
        if (r10.getChildAdapterPosition(r6) == r4) goto L15;
        RecyclerView.m r7 = r10.getLayoutManager();
        Intrinsics.e(r7);
        r7.getDecoratedBoundsWithMargins(r6, this.k);
        int r8 = this.k.right + Math.round(r6.getTranslationX());
        Drawable r11 = this.i;
        Intrinsics.e(r11);
        int r12 = r8 - r11.getIntrinsicWidth();
        Drawable r13 = this.i;
        Intrinsics.e(r13);
        r13.setBounds(r12, r0, r8, r2);
        Drawable r14 = this.i;
        Intrinsics.e(r14);
        r14.draw(r9);
    L15:
        r1 = r1 + 1;
        goto L11
    L16:
        r9.restore();
        return;
    L9:
        r4 = 0;
        goto L10
    L5:
        r2 = r10.getHeight();
        r0 = 0;
        goto L6
    }

    private final void d(Canvas r9, RecyclerView r10) {
        r9.save();
        int r1 = 0;
        if (r10.getClipToPadding() == false) goto L5;
        int r0 = r10.getPaddingLeft() + this.c;
        int r2 = (r10.getWidth() - r10.getPaddingRight()) - this.c;
        r9.clipRect(r0, r10.getPaddingTop(), r2, r10.getHeight() - r10.getPaddingBottom());
    L6:
        RecyclerView.Adapter r3 = r10.getAdapter();
        if (r3 == null) goto L9;
        int r4 = r3.getItemCount() - 1;
    L10:
        int r5 = r10.getChildCount();
    L11:
        if (r1 >= r5) goto L16;
        View r6 = r10.getChildAt(r1);
        if (r10.getChildAdapterPosition(r6) == r4) goto L15;
        r10.getDecoratedBoundsWithMargins(r6, this.k);
        int r7 = this.k.bottom + Math.round(r6.getTranslationY());
        Drawable r8 = this.i;
        Intrinsics.e(r8);
        int r11 = r7 - r8.getIntrinsicHeight();
        Drawable r12 = this.i;
        Intrinsics.e(r12);
        r12.setBounds(r0, r11, r2, r7);
        Drawable r13 = this.i;
        Intrinsics.e(r13);
        r13.draw(r9);
    L15:
        r1 = r1 + 1;
        goto L11
    L16:
        r9.restore();
        return;
    L9:
        r4 = 0;
        goto L10
    L5:
        r2 = r10.getWidth();
        r0 = 0;
        goto L6
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void onDraw(@NotNull Canvas r2, @NotNull RecyclerView r3, @NotNull RecyclerView.x r4) {
        Intrinsics.checkNotNullParameter(r2, "c");
        Intrinsics.checkNotNullParameter(r3, "parent");
        Intrinsics.checkNotNullParameter(r4, "state");
        if (r3.getLayoutManager() != null) goto L5;
        return;
    L5:
        if (this.i != null) goto L8;
        return;
    L8:
        if (this.j != this.f) goto L10;
        d(r2, r3);
        return;
    L10:
        b(r2, r3);
    }

    public final void setDrawable(@NotNull Drawable r2) {
        Intrinsics.checkNotNullParameter(r2, "drawable");
        this.i = r2;
    }

    public final void setOrientation(int r2) {
        if (r2 != this.d) goto L5;
    L8:
        boolean r0 = true;
    L9:
        if (r0 == false) goto L13;
        this.j = r2;
        return;
    L13:
        throw new IllegalArgumentException("Invalid orientation. It should be either HORIZONTAL or VERTICAL".toString());
    L5:
        if (r2 == this.f) goto L8;
        r0 = false;
        goto L9
    }
}
