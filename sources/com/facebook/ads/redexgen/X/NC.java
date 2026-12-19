package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class NC extends ViewGroup {
    public static final int A01 = 0;
    public int A00;

    static {
        A01 = (int) (LD.A02 * 8.0f);
    }

    public NC(C3780Yn r2) {
        super(r2);
        setMotionEventSplittingEnabled(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r9, int r10, int r11, int r12, int r13) {
        int r14 = r12 - r10;
        int r7 = getPaddingLeft();
        int childHeight = getPaddingTop();
        int childWidth = 0;
    L3:
        int width = getChildCount();
        if (childWidth >= width) goto L9;
        View child = getChildAt(childWidth);
        int i = child.getMeasuredWidth();
        int yPos = child.getMeasuredHeight();
        int width2 = r7 + i;
        if (width2 <= r14) goto L8;
        r7 = getPaddingLeft();
        int width3 = this.A00;
        childHeight = childHeight + width3;
    L8:
        int xPos = r7 + i;
        int width4 = childHeight + yPos;
        child.layout(r7, childHeight, xPos, width4);
        int width5 = A01;
        r7 = r7 + (width5 + i);
        childWidth = childWidth + 1;
        goto L3
    }

    @Override // android.view.View
    public final void onMeasure(int r11, int r12) {
        int r8 = (View.MeasureSpec.getSize(r11) - getPaddingLeft()) - getPaddingRight();
        int r1 = View.MeasureSpec.getSize(r12);
        int width = getPaddingTop();
        int r2 = r1 - width;
        int width2 = getPaddingBottom();
        int childWidth = getPaddingLeft();
        int i = 0;
        int childHeightMeasureSpec = View.MeasureSpec.makeMeasureSpec(r2 - width2, Integer.MIN_VALUE);
        int width3 = getChildCount();
        if (width3 <= 0) goto L12;
        int r4 = 1;
    L5:
        int lineHeight = 0;
    L6:
        int width4 = getChildCount();
        if (lineHeight >= width4) goto L13;
        View r3 = getChildAt(lineHeight);
        int width5 = View.MeasureSpec.makeMeasureSpec(r8, Integer.MIN_VALUE);
        r3.measure(width5, childHeightMeasureSpec);
        int xPos = r3.getMeasuredWidth();
        int width6 = r3.getMeasuredHeight();
        int height = A01;
        i = Math.max(i, width6 + height);
        int width7 = childWidth + xPos;
        if (width7 <= r8) goto L11;
        r4 = r4 + 1;
        childWidth = getPaddingLeft();
    L11:
        childWidth = childWidth + (height + xPos);
        lineHeight = lineHeight + 1;
        goto L6
    L13:
        this.A00 = i;
        int width8 = A01;
        setMeasuredDimension(r8, (r4 * i) + width8);
        return;
    L12:
        r4 = 0;
        goto L5
    }
}
