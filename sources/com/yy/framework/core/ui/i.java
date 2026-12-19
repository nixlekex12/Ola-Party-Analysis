package com.yy.framework.core.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class i extends ViewGroup {
    private List<View> a;
    private List<View> b;
    private List<View> c;
    private List<View> d;
    private int f;
    private int g;

    public static class a extends ViewGroup.MarginLayoutParams {
        public int a;

        public a(int r1, int r2) {
            super(r1, r2);
        }

        public a(ViewGroup.LayoutParams r1) {
            super(r1);
        }
    }

    public i(Context r1) {
        super(r1);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.f = 0;
        this.g = 0;
    }

    private void a(View r2, a r3) {
        int r4 = r3.a;
        if (r4 != 1) goto L5;
        List<View> r5 = this.c;
    L9:
        r5.add(r2);
        return;
    L5:
        if (r4 != 2) goto L7;
        r5 = this.a;
        goto L9
    L7:
        if (r4 == 3) goto L10;
        r5 = this.d;
        goto L9
    L10:
        r5 = this.b;
        goto L9
    }

    protected a b() {
        return new a(-1, -1);
    }

    protected a c(ViewGroup.LayoutParams r2) {
        return new a(r2);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams r1) {
        return r1 instanceof a;
    }

    @Override // android.view.ViewGroup
    protected /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return b();
    }

    @Override // android.view.ViewGroup
    protected /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r1) {
        return c(r1);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r9, int r10, int r11, int r12, int r13) {
        int r14 = getPaddingLeft();
        int r15 = getPaddingTop();
        int r16 = getPaddingBottom();
        int r0 = this.f + r15;
        int r17 = (r13 - r11) - r16;
        int r18 = r17 - this.g;
        int r19 = this.a.size();
        int r1 = 0;
        int r2 = 0;
    L3:
        if (r2 >= r19) goto L5;
        View r3 = this.a.get(r2);
        a r4 = (a) r3.getLayoutParams();
        int r5 = ((ViewGroup.MarginLayoutParams) r4).leftMargin + r14;
        int r6 = r3.getMeasuredWidth() + r5;
        int r7 = ((ViewGroup.MarginLayoutParams) r4).topMargin + r15;
        r3.layout(r5, r7, r6, r3.getMeasuredHeight() + r7);
        r2 = r2 + 1;
        goto L3
    L5:
        int r110 = this.b.size();
        int r8 = 0;
    L6:
        if (r8 >= r110) goto L8;
        View r20 = this.b.get(r8);
        a r21 = (a) r20.getLayoutParams();
        int r22 = r17 - ((ViewGroup.MarginLayoutParams) r21).bottomMargin;
        int r23 = r22 - r20.getMeasuredHeight();
        int r24 = ((ViewGroup.MarginLayoutParams) r21).leftMargin + r14;
        r20.layout(r24, r23, r20.getMeasuredWidth() + r24, r22);
        r8 = r8 + 1;
        goto L6
    L8:
        int r111 = this.c.size();
        int r25 = 0;
    L9:
        if (r25 >= r111) goto L11;
        View r26 = this.c.get(r25);
        a r27 = (a) r26.getLayoutParams();
        int r28 = ((ViewGroup.MarginLayoutParams) r27).leftMargin + r14;
        int r29 = r26.getMeasuredWidth() + r28;
        r26.layout(r28, ((ViewGroup.MarginLayoutParams) r27).topMargin + r0, r29, r18 - ((ViewGroup.MarginLayoutParams) r27).bottomMargin);
        r25 = r25 + 1;
        goto L9
    L11:
        int r112 = this.d.size();
    L12:
        if (r1 >= r112) goto L14;
        View r113 = this.d.get(r1);
        a r30 = (a) r113.getLayoutParams();
        int r31 = ((ViewGroup.MarginLayoutParams) r30).leftMargin + r14;
        r113.layout(r31, ((ViewGroup.MarginLayoutParams) r30).topMargin + r15, r113.getMeasuredWidth() + r31, r17 - ((ViewGroup.MarginLayoutParams) r30).bottomMargin);
        r1 = r1 + 1;
        goto L12
    }

    @Override // android.view.View
    protected void onMeasure(int r12, int r13) {
        this.a.clear();
        this.b.clear();
        this.c.clear();
        this.d.clear();
        int r0 = 0;
        this.f = 0;
        this.g = 0;
        int r1 = getChildCount();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L8;
        View r3 = getChildAt(r2);
        if (r3.getVisibility() == 8) goto L7;
        a(r3, (a) r3.getLayoutParams());
    L7:
        r2 = r2 + 1;
        goto L3
    L8:
        int r4 = getPaddingTop() + getPaddingBottom();
        int r5 = getPaddingLeft() + getPaddingRight();
        int r6 = View.MeasureSpec.getSize(r12) - r5;
        int r7 = View.MeasureSpec.getSize(r13) - r4;
        int r8 = this.a.size();
        int r9 = 0;
    L10:
        if (r9 >= r8) goto L15;
        View r10 = this.a.get(r9);
        a r11 = (a) r10.getLayoutParams();
        r10.measure(View.MeasureSpec.makeMeasureSpec(r6 - (((ViewGroup.MarginLayoutParams) r11).leftMargin + ((ViewGroup.MarginLayoutParams) r11).rightMargin), 1073741824), View.MeasureSpec.makeMeasureSpec(((ViewGroup.MarginLayoutParams) r11).height, 1073741824));
        int r14 = ((ViewGroup.MarginLayoutParams) r11).topMargin + ((ViewGroup.MarginLayoutParams) r11).bottomMargin;
        int r15 = r10.getMeasuredHeight() + r14;
        if (this.f >= r15) goto L14;
        this.f = r15;
    L14:
        r9 = r9 + 1;
        goto L10
    L15:
        int r16 = this.b.size();
        if (r16 != 0) goto L18;
        this.g = 0;
    L24:
        int r17 = this.c.size();
        int r18 = 0;
    L25:
        if (r18 >= r17) goto L27;
        View r19 = this.c.get(r18);
        a r20 = (a) r19.getLayoutParams();
        int r21 = ((ViewGroup.MarginLayoutParams) r20).leftMargin + ((ViewGroup.MarginLayoutParams) r20).rightMargin;
        int r22 = ((ViewGroup.MarginLayoutParams) r20).topMargin + ((ViewGroup.MarginLayoutParams) r20).bottomMargin;
        int r23 = r6 - r21;
        int r24 = ((r7 - this.f) - this.g) - r22;
        r19.measure(View.MeasureSpec.makeMeasureSpec(r23, 1073741824), View.MeasureSpec.makeMeasureSpec(r24, 1073741824));
        r18 = r18 + 1;
        goto L25
    L27:
        int r25 = this.d.size();
    L28:
        if (r0 >= r25) goto L33;
        View r26 = this.d.get(r0);     // Catch: Exception -> L31
        a r27 = (a) r26.getLayoutParams();     // Catch: Exception -> L31
        int r28 = ((ViewGroup.MarginLayoutParams) r27).leftMargin + ((ViewGroup.MarginLayoutParams) r27).rightMargin;     // Catch: Exception -> L31
        int r29 = ((ViewGroup.MarginLayoutParams) r27).topMargin + ((ViewGroup.MarginLayoutParams) r27).bottomMargin;     // Catch: Exception -> L31
        int r30 = r6 - r28;     // Catch: Exception -> L31
        r26.measure(View.MeasureSpec.makeMeasureSpec(r30, 1073741824), View.MeasureSpec.makeMeasureSpec(r7 - r29, 1073741824));     // Catch: Exception -> L31
        r0 = r0 + 1;
    L31:
        e = move-exception;
        com.yy.base.a.i(e);
    L33:
        setMeasuredDimension(View.getDefaultSize(getSuggestedMinimumWidth(), r12), View.getDefaultSize(getSuggestedMinimumHeight(), r13));
        return;
    L18:
        int r31 = 0;
    L19:
        if (r31 >= r16) goto L24;
        View r32 = this.b.get(r31);
        a r33 = (a) r32.getLayoutParams();
        r32.measure(View.MeasureSpec.makeMeasureSpec(r6 - (((ViewGroup.MarginLayoutParams) r33).leftMargin + ((ViewGroup.MarginLayoutParams) r33).rightMargin), 1073741824), View.MeasureSpec.makeMeasureSpec(((ViewGroup.MarginLayoutParams) r33).height, 1073741824));
        int r34 = ((ViewGroup.MarginLayoutParams) r33).topMargin + ((ViewGroup.MarginLayoutParams) r33).bottomMargin;
        int r35 = r32.getMeasuredHeight() + r34;
        if (this.g >= r35) goto L23;
        this.g = r35;
    L23:
        r31 = r31 + 1;
        goto L19
    }
}
