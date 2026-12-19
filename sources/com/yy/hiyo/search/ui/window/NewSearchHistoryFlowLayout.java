package com.yy.hiyo.search.ui.window;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.yy.base.utils.e0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class NewSearchHistoryFlowLayout extends ViewGroup {
    private List<List<View>> a;
    private List<Integer> b;

    public NewSearchHistoryFlowLayout(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public NewSearchHistoryFlowLayout(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.a = new ArrayList();
        this.b = new ArrayList();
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
        this.a.clear();
        this.b.clear();
        int r16 = getWidth();
        ArrayList r17 = new ArrayList();
        int r18 = getChildCount();
        int r19 = 1;
        int r0 = 0;
        int r1 = 0;
        int r2 = 0;
    L3:
        if (r0 >= r18) goto L11;
        View r3 = getChildAt(r0);
        ViewGroup.MarginLayoutParams r4 = (ViewGroup.MarginLayoutParams) r3.getLayoutParams();
        int r5 = r3.getMeasuredWidth();
        int r6 = r3.getMeasuredHeight();
        if ((((r4.leftMargin + r5) + r4.rightMargin) + r1) <= ((r16 - getPaddingLeft()) - getPaddingRight())) goto L10;
        r19 = r19 + 1;
        if (r19 > 2) goto L8;
        this.b.add(Integer.valueOf(r2));
        this.a.add(r17);
        r17 = new ArrayList();
        r1 = 0;
        r2 = 0;
        goto L10
    L8:
        r2 = Math.max(r2, (r6 + r4.topMargin) + r4.bottomMargin);
    L10:
        r1 = r1 + ((r5 + r4.leftMargin) + r4.rightMargin);
        r2 = Math.max(r2, (r6 + r4.topMargin) + r4.bottomMargin);
        r17.add(r3);
        r0 = r0 + 1;
    L11:
        this.b.add(Integer.valueOf(r2));
        this.a.add(r17);
        int r110 = getPaddingLeft();
        int r111 = getPaddingTop();
        int r112 = getMeasuredWidth() - getPaddingRight();
        int r113 = this.a.size();
        int r7 = 0;
    L12:
        if (r7 >= r113) goto L25;
        List<View> r8 = this.a.get(r7);
        int r9 = this.b.get(r7).intValue();
        int r10 = 0;
    L15:
        if (r10 >= r8.size()) goto L24;
        View r20 = r8.get(r10);
        if (r20.getVisibility() == 8) goto L23;
        ViewGroup.MarginLayoutParams r21 = (ViewGroup.MarginLayoutParams) r20.getLayoutParams();
        if (e0.f() == false) goto L22;
        int r22 = r21.leftMargin + r110;
        int r23 = r21.topMargin + r111;
        r20.layout(r22, r23, r20.getMeasuredWidth() + r22, r20.getMeasuredHeight() + r23);
        r110 = r110 + ((r20.getMeasuredWidth() + r21.rightMargin) + r21.leftMargin);
        goto L23
    L22:
        int r114 = r112 - r21.rightMargin;
        int r24 = r114 - r20.getMeasuredWidth();
        int r25 = r21.topMargin + r111;
        r20.layout(r24, r25, r114, r20.getMeasuredHeight() + r25);
        r112 = r24 - r21.leftMargin;
    L23:
        r10 = r10 + 1;
        goto L15
    L24:
        r110 = getPaddingLeft();
        r111 = r111 + r9;
        r112 = getMeasuredWidth() - getPaddingRight();
        r7 = r7 + 1;
        goto L12
    }

    @Override // android.view.View
    protected void onMeasure(int r19, int r20) {
        int r1 = View.MeasureSpec.getSize(r19);
        int r2 = View.MeasureSpec.getSize(r20);
        int r3 = View.MeasureSpec.getMode(r19);
        int r4 = View.MeasureSpec.getMode(r20);
        int r5 = getChildCount();
        int r6 = 1;
        int r7 = 0;
        int r8 = 0;
        int r9 = 0;
        int r10 = 0;
        int r11 = 0;
    L3:
        if (r7 >= r5) goto L15;
        View r12 = getChildAt(r7);
        measureChild(r12, r19, r20);
        ViewGroup.MarginLayoutParams r15 = (ViewGroup.MarginLayoutParams) r12.getLayoutParams();
        int r17 = r2;
        int r13 = (r12.getMeasuredWidth() + r15.leftMargin) + r15.rightMargin;
        int r14 = (r12.getMeasuredHeight() + r15.topMargin) + r15.bottomMargin;
        r8 = r8 + r13;
        if (r8 <= ((r1 - getPaddingLeft()) - getPaddingRight())) goto L10;
        r6 = r6 + 1;
        if (r6 > 2) goto L8;
        r10 = Math.max(r10, r13);
        r11 = r11 + r9;
        r8 = r13;
        r9 = r14;
    L12:
        if (r7 != (r5 - 1)) goto L14;
        r11 = r11 + r9;
        r10 = Math.max(r10, r8);
    L14:
        r7 = r7 + 1;
        r2 = r17;
        goto L3
    L8:
        r11 = r11 + r9;
    L17:
        if (r3 == 1073741824) goto L20;
        r1 = getPaddingRight() + (r10 + getPaddingLeft());
    L20:
        if (r4 != 1073741824) goto L22;
        int r16 = r17;
    L23:
        setMeasuredDimension(r1, r16);
        return;
    L22:
        r16 = getPaddingBottom() + (r11 + getPaddingTop());
        goto L23
    L10:
        r9 = Math.max(r9, r14);
        goto L12
    L15:
        r17 = r2;
        goto L17
    }
}
