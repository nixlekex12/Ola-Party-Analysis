package com.yy.hiyo.game.base.widget.label;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.yy.base.utils.e0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class GameFlowLayout extends ViewGroup {
    private List<List<View>> mAllViews;
    private List<Integer> mLineHeight;

    public GameFlowLayout(Context r2) {
        this(r2, null);
    }

    public GameFlowLayout(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public GameFlowLayout(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.mAllViews = new ArrayList();
        this.mLineHeight = new ArrayList();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet r3) {
        return new ViewGroup.MarginLayoutParams(getContext(), r3);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r2) {
        return new ViewGroup.MarginLayoutParams(r2);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        this.mAllViews.clear();
        this.mLineHeight.clear();
        int r16 = getWidth();
        ArrayList r17 = new ArrayList();
        int r18 = getChildCount();
        int r19 = 0;
        int r0 = 0;
        int r1 = 0;
    L3:
        if (r19 >= r18) goto L8;
        View r2 = getChildAt(r19);
        ViewGroup.MarginLayoutParams r3 = (ViewGroup.MarginLayoutParams) r2.getLayoutParams();
        int r4 = r2.getMeasuredWidth();
        int r5 = r2.getMeasuredHeight();
        if ((((r3.leftMargin + r4) + r3.rightMargin) + r1) <= ((r16 - getPaddingLeft()) - getPaddingRight())) goto L7;
        this.mLineHeight.add(Integer.valueOf(r0));
        this.mAllViews.add(r17);
        r17 = new ArrayList();
        r0 = 0;
        r1 = 0;
    L7:
        r1 = r1 + ((r4 + r3.leftMargin) + r3.rightMargin);
        r0 = Math.max(r0, (r5 + r3.topMargin) + r3.bottomMargin);
        r17.add(r2);
        r19 = r19 + 1;
        goto L3
    L8:
        this.mLineHeight.add(Integer.valueOf(r0));
        this.mAllViews.add(r17);
        int r110 = getPaddingLeft();
        int r111 = getPaddingTop();
        int r112 = getMeasuredWidth() - getPaddingRight();
        int r113 = this.mAllViews.size();
        int r6 = 0;
    L9:
        if (r6 >= r113) goto L22;
        List<View> r7 = this.mAllViews.get(r6);
        int r8 = this.mLineHeight.get(r6).intValue();
        int r9 = 0;
    L12:
        if (r9 >= r7.size()) goto L21;
        View r10 = r7.get(r9);
        if (r10.getVisibility() == 8) goto L20;
        ViewGroup.MarginLayoutParams r20 = (ViewGroup.MarginLayoutParams) r10.getLayoutParams();
        if (e0.f() == false) goto L19;
        int r21 = r20.leftMargin + r110;
        int r22 = r20.topMargin + r111;
        r10.layout(r21, r22, r10.getMeasuredWidth() + r21, r10.getMeasuredHeight() + r22);
        r110 = r110 + ((r10.getMeasuredWidth() + r20.rightMargin) + r20.leftMargin);
        goto L20
    L19:
        int r114 = r112 - r20.rightMargin;
        int r23 = r114 - r10.getMeasuredWidth();
        int r24 = r20.topMargin + r111;
        r10.layout(r23, r24, r114, r10.getMeasuredHeight() + r24);
        r112 = r23 - r20.leftMargin;
    L20:
        r9 = r9 + 1;
        goto L12
    L21:
        r110 = getPaddingLeft();
        r111 = r111 + r8;
        r112 = getMeasuredWidth() - getPaddingRight();
        r6 = r6 + 1;
        goto L9
    }

    @Override // android.view.View
    protected void onMeasure(int r18, int r19) {
        int r1 = View.MeasureSpec.getSize(r18);
        int r2 = View.MeasureSpec.getSize(r19);
        int r3 = View.MeasureSpec.getMode(r18);
        int r4 = View.MeasureSpec.getMode(r19);
        int r5 = getChildCount();
        int r6 = 0;
        int r7 = 0;
        int r8 = 0;
        int r9 = 0;
        int r10 = 0;
    L3:
        if (r6 >= r5) goto L12;
        View r11 = getChildAt(r6);
        measureChild(r11, r18, r19);
        ViewGroup.MarginLayoutParams r14 = (ViewGroup.MarginLayoutParams) r11.getLayoutParams();
        int r16 = r2;
        int r15 = (r11.getMeasuredWidth() + r14.leftMargin) + r14.rightMargin;
        int r12 = (r11.getMeasuredHeight() + r14.topMargin) + r14.bottomMargin;
        r7 = r7 + r15;
        if (r7 <= ((r1 - getPaddingLeft()) - getPaddingRight())) goto L7;
        r8 = Math.max(r8, r15);
        r10 = r10 + r9;
        r9 = r12;
        r7 = r15;
    L9:
        if (r6 != (r5 - 1)) goto L11;
        r10 = r10 + r9;
        r8 = Math.max(r8, r7);
    L11:
        r6 = r6 + 1;
        r2 = r16;
        goto L3
    L7:
        r9 = Math.max(r9, r12);
        goto L9
    L12:
        int r17 = r2;
        if (r3 == 1073741824) goto L16;
        r1 = getPaddingRight() + (r8 + getPaddingLeft());
    L16:
        if (r4 != 1073741824) goto L18;
        int r13 = r17;
    L19:
        setMeasuredDimension(r1, r13);
        return;
    L18:
        r13 = getPaddingBottom() + (r10 + getPaddingTop());
        goto L19
    }
}
