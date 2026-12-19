package com.google.android.flexbox;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class FlexboxItemDecoration extends RecyclerView.l {
    private static final int[] LIST_DIVIDER_ATTRS = null;
    private Drawable mDrawable;
    private int mOrientation;

    static {
        LIST_DIVIDER_ATTRS = new int[]{R.attr.listDivider};
    }

    public FlexboxItemDecoration(Context r2) {
        TypedArray r3 = r2.obtainStyledAttributes(LIST_DIVIDER_ATTRS);
        this.mDrawable = r3.getDrawable(0);
        r3.recycle();
        setOrientation(3);
    }

    private void drawHorizontalDecorations(Canvas r14, RecyclerView r15) {
        if (needsHorizontalDecoration() == true) goto L5;
        return;
    L5:
        FlexboxLayoutManager r0 = (FlexboxLayoutManager) r15.getLayoutManager();
        int r1 = r0.getFlexDirection();
        int r2 = r15.getLeft() - r15.getPaddingLeft();
        int r3 = r15.getRight() + r15.getPaddingRight();
        int r4 = r15.getChildCount();
        int r5 = 0;
    L6:
        if (r5 >= r4) goto L20;
        View r6 = r15.getChildAt(r5);
        RecyclerView.LayoutParams r7 = (RecyclerView.LayoutParams) r6.getLayoutParams();
        if (r1 != 3) goto L10;
        int r8 = r6.getBottom() + ((ViewGroup.MarginLayoutParams) r7).bottomMargin;
        int r9 = this.mDrawable.getIntrinsicHeight() + r8;
    L12:
        if (r0.isMainAxisDirectionHorizontal() == true) goto L14;
        int r10 = r6.getLeft() - ((ViewGroup.MarginLayoutParams) r7).leftMargin;
    L18:
        int r12 = r10;
        int r11 = r6.getRight() + ((ViewGroup.MarginLayoutParams) r7).rightMargin;
        int r13 = r12;
    L19:
        this.mDrawable.setBounds(r13, r8, r11, r9);
        this.mDrawable.draw(r14);
        r5 = r5 + 1;
        goto L6
    L14:
        if (r0.isLayoutRtl() == false) goto L16;
        r11 = Math.min((r6.getRight() + ((ViewGroup.MarginLayoutParams) r7).rightMargin) + this.mDrawable.getIntrinsicWidth(), r3);
        r13 = r6.getLeft() - ((ViewGroup.MarginLayoutParams) r7).leftMargin;
        goto L19
    L16:
        r10 = Math.max((r6.getLeft() - ((ViewGroup.MarginLayoutParams) r7).leftMargin) - this.mDrawable.getIntrinsicWidth(), r2);
        goto L18
    L10:
        r9 = r6.getTop() - ((ViewGroup.MarginLayoutParams) r7).topMargin;
        r8 = r9 - this.mDrawable.getIntrinsicHeight();
        goto L12
    }

    private void drawVerticalDecorations(Canvas r14, RecyclerView r15) {
        if (needsVerticalDecoration() == true) goto L5;
        return;
    L5:
        FlexboxLayoutManager r0 = (FlexboxLayoutManager) r15.getLayoutManager();
        int r1 = r15.getTop() - r15.getPaddingTop();
        int r2 = r15.getBottom() + r15.getPaddingBottom();
        int r3 = r15.getChildCount();
        int r4 = r0.getFlexDirection();
        int r5 = 0;
    L6:
        if (r5 >= r3) goto L20;
        View r6 = r15.getChildAt(r5);
        RecyclerView.LayoutParams r7 = (RecyclerView.LayoutParams) r6.getLayoutParams();
        if (r0.isLayoutRtl() == false) goto L10;
        int r8 = r6.getRight() + ((ViewGroup.MarginLayoutParams) r7).rightMargin;
        int r9 = this.mDrawable.getIntrinsicWidth() + r8;
    L12:
        if (r0.isMainAxisDirectionHorizontal() == false) goto L16;
        int r10 = r6.getTop() - ((ViewGroup.MarginLayoutParams) r7).topMargin;
    L14:
        int r11 = r6.getBottom() + ((ViewGroup.MarginLayoutParams) r7).bottomMargin;
    L19:
        this.mDrawable.setBounds(r8, r10, r9, r11);
        this.mDrawable.draw(r14);
        r5 = r5 + 1;
        goto L6
    L16:
        if (r4 != 3) goto L18;
        int r12 = Math.min((r6.getBottom() + ((ViewGroup.MarginLayoutParams) r7).bottomMargin) + this.mDrawable.getIntrinsicHeight(), r2);
        r10 = r6.getTop() - ((ViewGroup.MarginLayoutParams) r7).topMargin;
        r11 = r12;
        goto L19
    L18:
        r10 = Math.max((r6.getTop() - ((ViewGroup.MarginLayoutParams) r7).topMargin) - this.mDrawable.getIntrinsicHeight(), r1);
        goto L14
    L10:
        r9 = r6.getLeft() - ((ViewGroup.MarginLayoutParams) r7).leftMargin;
        r8 = r9 - this.mDrawable.getIntrinsicWidth();
        goto L12
    }

    private boolean isFirstItemInLine(int r4, List<FlexLine> r5, FlexboxLayoutManager r6) {
        int r0 = r6.getPositionToFlexLineIndex(r4);
        if (r0 != (-1)) goto L5;
    L9:
        if (r4 != 0) goto L12;
        return true;
    L12:
        if (r5.size() != 0) goto L15;
        return false;
    L15:
        if (r5.get(r5.size() - 1).mLastIndex == (r4 - 1)) goto L19;
        return false;
    L19:
        return true;
    L5:
        if (r0 >= r6.getFlexLinesInternal().size()) goto L9;
        if (r6.getFlexLinesInternal().get(r0).mFirstIndex != r4) goto L9;
        return true;
    }

    private boolean needsHorizontalDecoration() {
        if ((this.mOrientation & 1) > 0) goto L7;
        return false;
    L7:
        return true;
    }

    private boolean needsVerticalDecoration() {
        if ((this.mOrientation & 2) <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    private void setOffsetAlongCrossAxis(Rect r1, int r2, FlexboxLayoutManager r3, List<FlexLine> r4) {
        if (r4.size() != 0) goto L6;
        return;
    L6:
        if (r3.getPositionToFlexLineIndex(r2) != 0) goto L9;
        return;
    L9:
        if (r3.isMainAxisDirectionHorizontal() == false) goto L16;
        if (needsHorizontalDecoration() == true) goto L14;
        r1.top = 0;
        r1.bottom = 0;
        return;
    L14:
        r1.top = this.mDrawable.getIntrinsicHeight();
        r1.bottom = 0;
        return;
    L16:
        if (needsVerticalDecoration() == true) goto L19;
        return;
    L19:
        if (r3.isLayoutRtl() == false) goto L21;
        r1.right = this.mDrawable.getIntrinsicWidth();
        r1.left = 0;
        return;
    L21:
        r1.left = this.mDrawable.getIntrinsicWidth();
        r1.right = 0;
    }

    private void setOffsetAlongMainAxis(Rect r1, int r2, FlexboxLayoutManager r3, List<FlexLine> r4, int r5) {
        if (isFirstItemInLine(r2, r4, r3) == false) goto L6;
        return;
    L6:
        if (r3.isMainAxisDirectionHorizontal() == false) goto L16;
        if (needsVerticalDecoration() == true) goto L12;
        r1.left = 0;
        r1.right = 0;
        return;
    L12:
        if (r3.isLayoutRtl() == false) goto L14;
        r1.right = this.mDrawable.getIntrinsicWidth();
        r1.left = 0;
        return;
    L14:
        r1.left = this.mDrawable.getIntrinsicWidth();
        r1.right = 0;
        return;
    L16:
        if (needsHorizontalDecoration() == true) goto L20;
        r1.top = 0;
        r1.bottom = 0;
        return;
    L20:
        if (r5 != 3) goto L22;
        r1.bottom = this.mDrawable.getIntrinsicHeight();
        r1.top = 0;
        return;
    L22:
        r1.top = this.mDrawable.getIntrinsicHeight();
        r1.bottom = 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(Rect r7, View r8, RecyclerView r9, RecyclerView.x r10) {
        int r11 = r9.getChildAdapterPosition(r8);
        if (r11 != 0) goto L6;
        return;
    L6:
        if (needsHorizontalDecoration() == false) goto L8;
    L11:
        FlexboxLayoutManager r12 = (FlexboxLayoutManager) r9.getLayoutManager();
        List<FlexLine> r13 = r12.getFlexLines();
        setOffsetAlongMainAxis(r7, r11, r12, r13, r12.getFlexDirection());
        setOffsetAlongCrossAxis(r7, r11, r12, r13);
        return;
    L8:
        if (needsVerticalDecoration() == true) goto L11;
        r7.set(0, 0, 0, 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void onDraw(Canvas r1, RecyclerView r2, RecyclerView.x r3) {
        drawHorizontalDecorations(r1, r2);
        drawVerticalDecorations(r1, r2);
    }

    public void setDrawable(Drawable r2) {
        if (r2 == null) goto L6;
        this.mDrawable = r2;
        return;
    L6:
        throw new IllegalArgumentException("Drawable cannot be null.");
    }

    public void setOrientation(int r1) {
        this.mOrientation = r1;
    }
}
