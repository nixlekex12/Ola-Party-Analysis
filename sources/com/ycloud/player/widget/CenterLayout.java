package com.ycloud.player.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RemoteViews;

/* JADX INFO: loaded from: classes4.dex */
@RemoteViews.RemoteView
public class CenterLayout extends ViewGroup {
    private int mHeight;
    private int mPaddingBottom;
    private int mPaddingLeft;
    private int mPaddingRight;
    private int mPaddingTop;
    private int mWidth;

    public static class LayoutParams extends ViewGroup.LayoutParams {
        public int x;
        public int y;

        public LayoutParams(int r1, int r2, int r3, int r4) {
            super(r1, r2);
            this.x = r3;
            this.y = r4;
        }

        public LayoutParams(ViewGroup.LayoutParams r1) {
            super(r1);
        }
    }

    public CenterLayout(Context r1) {
        super(r1);
    }

    public CenterLayout(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public CenterLayout(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams r1) {
        return r1 instanceof LayoutParams;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r2) {
        return new LayoutParams(r2);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r6, int r7, int r8, int r9, int r10) {
        int r11 = getChildCount();
        this.mWidth = getMeasuredWidth();
        this.mHeight = getMeasuredHeight();
        int r12 = 0;
    L3:
        if (r12 >= r11) goto L16;
        View r13 = getChildAt(r12);
        if (r13.getVisibility() == 8) goto L15;
        LayoutParams r14 = (LayoutParams) r13.getLayoutParams();
        int r15 = this.mPaddingLeft + r14.x;
        int r0 = ((ViewGroup.LayoutParams) r14).width;
        if (r0 <= 0) goto L9;
        double r3 = this.mWidth - r0;
    L10:
        int r16 = r15 + ((int) (r3 / 2.0d));
        int r1 = this.mPaddingTop + r14.y;
        int r17 = ((ViewGroup.LayoutParams) r14).height;
        if (r17 <= 0) goto L13;
        double r4 = this.mHeight - r17;
    L14:
        int r2 = r1 + ((int) (r4 / 2.0d));
        r13.layout(r16, r2, r13.getMeasuredWidth() + r16, r13.getMeasuredHeight() + r2);
        goto L15
    L13:
        r4 = this.mHeight - r13.getMeasuredHeight();
        goto L14
    L9:
        r3 = this.mWidth - r13.getMeasuredWidth();
    L15:
        r12 = r12 + 1;
        goto L3
    }

    @Override // android.view.View
    protected void onMeasure(int r9, int r10) {
        int r0 = getChildCount();
        measureChildren(r9, r10);
        int r1 = 0;
        int r2 = 0;
        int r3 = 0;
    L3:
        if (r1 >= r0) goto L8;
        View r4 = getChildAt(r1);
        if (r4.getVisibility() == 8) goto L7;
        LayoutParams r5 = (LayoutParams) r4.getLayoutParams();
        int r6 = r5.x + r4.getMeasuredWidth();
        int r7 = r5.y + r4.getMeasuredHeight();
        r2 = Math.max(r2, r6);
        r3 = Math.max(r3, r7);
    L7:
        r1 = r1 + 1;
        goto L3
    L8:
        int r8 = r2 + (this.mPaddingLeft + this.mPaddingRight);
        int r11 = Math.max(r3 + (this.mPaddingTop + this.mPaddingBottom), getSuggestedMinimumHeight());
        setMeasuredDimension(View.resolveSize(Math.max(r8, getSuggestedMinimumWidth()), r9), View.resolveSize(r11, r10));
    }
}
