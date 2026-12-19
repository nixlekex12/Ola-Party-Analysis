package com.yy.weight;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.yy.base.utils.e0;
import com.yy.base.utils.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class FlowLayout extends ViewGroup {
    private static final String s = null;
    private final boolean a;
    private boolean b;
    private int c;
    private int d;
    private int f;
    private float g;
    private float h;
    private boolean i;
    private int j;
    private int k;
    private int l;
    private int m;
    private List<Float> n;
    private List<Integer> o;
    private List<Integer> p;
    private List<Integer> q;
    private List<Integer> r;

    static {
        s = FlowLayout.class.getSimpleName();
    }

    public FlowLayout(Context r2) {
        this(r2, null);
    }

    public FlowLayout(Context r9, AttributeSet r10) {
        super(r9, r10);
        boolean r0 = e0.i();
        this.a = r0;
        this.b = true;
        this.c = 0;
        this.d = 0;
        this.f = -65538;
        this.g = 0.0f;
        this.h = 0.0f;
        this.i = r0;
        this.j = Integer.MAX_VALUE;
        this.k = -1;
        this.l = -65536;
        this.n = new ArrayList();
        this.o = new ArrayList();
        this.p = new ArrayList();
        this.q = new ArrayList();
        this.r = new ArrayList();
        if (isInEditMode() == false) goto L5;
        return;
    L5:
        TypedArray r11 = r9.getTheme().obtainStyledAttributes(r10, new int[]{R.attr.gravity, com.live.party.R.attr.flChildSpacing, com.live.party.R.attr.flChildSpacingForLastRow, com.live.party.R.attr.flFlow, com.live.party.R.attr.flMaxRows, com.live.party.R.attr.flMinChildSpacing, com.live.party.R.attr.flRowSpacing, com.live.party.R.attr.flRowVerticalGravity, com.live.party.R.attr.flRtl, com.live.party.R.attr.itemSpacing, com.live.party.R.attr.lineSpacing}, 0, 0);
        this.b = r11.getBoolean(3, true);     // Catch: Throwable -> L25
        this.c = r11.getInt(1, 0);     // Catch: NumberFormatException -> L9 Throwable -> L25
    L30:
        this.d = r11.getInt(5, 0);     // Catch: NumberFormatException -> L13 Throwable -> L25
    L28:
        this.f = r11.getInt(2, -65538);     // Catch: NumberFormatException -> L17 Throwable -> L25
    L36:
        this.g = r11.getInt(6, 0);     // Catch: NumberFormatException -> L21 Throwable -> L25
    L22:
        this.j = r11.getInt(4, Integer.MAX_VALUE);     // Catch: Throwable -> L25
        this.i = r11.getBoolean(8, this.a);     // Catch: Throwable -> L25
        this.k = r11.getInt(0, -1);     // Catch: Throwable -> L25
        this.l = r11.getInt(7, -65536);     // Catch: Throwable -> L25
        r11.recycle();
        return;
    L21:
        this.g = r11.getDimension(6, a(0.0f));     // Catch: Throwable -> L25
    L17:
        this.f = r11.getDimensionPixelSize(2, (int) a(0.0f));     // Catch: Throwable -> L25
    L13:
        this.d = r11.getDimensionPixelSize(5, (int) a(0.0f));     // Catch: Throwable -> L25
    L9:
        this.c = r11.getDimensionPixelSize(1, (int) a(0.0f));     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        r11.recycle();
        throw th;
    }

    private float a(float r3) {
        return TypedValue.applyDimension(1, r3, getResources().getDisplayMetrics());
    }

    private int c(int r4, int r5, int r6, int r7) {
        if (this.c != (-65536)) goto L5;
        return 0;
    L5:
        if (r7 < this.p.size()) goto L7;
        return 0;
    L7:
        if (r7 < this.q.size()) goto L9;
        return 0;
    L9:
        if (this.q.get(r7).intValue() > 0) goto L12;
        return 0;
    L12:
        if (r4 == 1) goto L18;
        if (r4 == 5) goto L22;
        return 0;
    L22:
        return (r5 - r6) - this.p.get(r7).intValue();
    L18:
        return ((r5 - r6) - this.p.get(r7).intValue()) / 2;
    }

    private float d(int r2, int r3, int r4, int r5) {
        if (r2 != (-65536)) goto L9;
        if (r5 > 1) goto L10;
        return 0.0f;
    L10:
        return (r3 - r4) / (r5 - 1);
    L9:
        return r2;
    }

    public int b(int r2) {
        if (r2 >= 0) goto L4;
        return 0;
    L4:
        if (r2 < this.o.size()) goto L6;
        return 0;
    L6:
        return this.o.get(r2).intValue();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet r3) {
        return new ViewGroup.MarginLayoutParams(getContext(), r3);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r2) {
        return new ViewGroup.MarginLayoutParams(r2);
    }

    public List<Integer> getChildNumForRow() {
        return this.q;
    }

    public int getChildSpacing() {
        return this.c;
    }

    public int getChildSpacingForLastRow() {
        return this.f;
    }

    public int getContentWidth() {
        Iterator<Integer> r0 = this.r.iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L6;
        r1 = r1 + r0.next().intValue();
        goto L4
    L6:
        return r1;
    }

    public int getLastRowWidth() {
        if (r.f(this.r) == true) goto L6;
        List<Integer> r0 = this.r;
        return r0.get(r0.size() - 1).intValue();
    L6:
        return 0;
    }

    public int getMaxRows() {
        return this.j;
    }

    public int getMinChildSpacing() {
        return this.d;
    }

    public float getRowSpacing() {
        return this.g;
    }

    public int getRowsCount() {
        return this.q.size();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r23, int r24, int r25, int r26, int r27) {
        int r1 = getPaddingLeft();
        int r2 = getPaddingRight();
        int r3 = getPaddingTop();
        int r4 = getPaddingBottom();
        if (this.i == false) goto L5;
        int r5 = getWidth() - r2;
    L6:
        int r6 = this.k;
        int r7 = r6 & 112;
        int r8 = r6 & 7;
        if (r7 == 16) goto L11;
        if (r7 != 80) goto L13;
        int r9 = (((r27 - r25) - r3) - r4) - this.m;
    L12:
        r3 = r3 + r9;
    L13:
        int r10 = r1 + r2;
        int r11 = r26 - r24;
        int r12 = r5 + c(r8, r11, r10, 0);
        int r13 = this.l & 112;
        int r14 = this.q.size();
        int r15 = 0;
        int r16 = 0;
    L14:
        if (r15 >= r14) goto L44;
        int r17 = this.q.get(r15).intValue();
        int r18 = this.o.get(r15).intValue();
        float r19 = this.n.get(r15).floatValue();
        int r20 = 0;
    L16:
        r1 = r1;
        if (r20 >= r17) goto L39;
        if (r16 >= getChildCount()) goto L39;
        int r21 = r16 + 1;
        View r110 = getChildAt(r16);
        r16 = r21;
        r14 = r14;
        if (r110.getVisibility() == 8) goto L16;
        int r22 = r20 + 1;
        ViewGroup.LayoutParams r28 = r110.getLayoutParams();
        if ((r28 instanceof ViewGroup.MarginLayoutParams) == false) goto L26;
        ViewGroup.MarginLayoutParams r29 = (ViewGroup.MarginLayoutParams) r28;
        int r111 = r29.leftMargin;
        int r30 = r29.rightMargin;
        int r31 = r29.topMargin;
        int r32 = r29.bottomMargin;
        int r112 = r30;
        int r113 = r111;
    L27:
        int r33 = r110.getMeasuredWidth();
        int r114 = r110.getMeasuredHeight();
        int r115 = r3 + r31;
        int r210 = r8;
        if (r13 != 80) goto L31;
        int r34 = ((r3 + r18) - r32) - r114;
    L34:
        int r35 = r34 + r114;
        if (this.i == false) goto L37;
        int r36 = r12 - r112;
        r110.layout(r36 - r33, r34, r36, r35);
        float r37 = r12 - (((r33 + r19) + r113) + r112);
    L38:
        r12 = (int) r37;
        r20 = r22;
        r17 = r17;
        r10 = r10;
        r13 = r13;
        r8 = r210;
        goto L16
    L37:
        int r38 = r12 + r113;
        r110.layout(r38, r34, r38 + r33, r35);
        r37 = r12 + (((r33 + r19) + r113) + r112);
        goto L38
    L31:
        if (r13 != 16) goto L33;
        r115 = r115 + ((((r18 - r31) - r32) - r114) / 2);
    L33:
        r34 = r115;
        goto L34
    L26:
        r32 = 0;
        r31 = 0;
        r112 = 0;
        r113 = 0;
    L39:
        int r116 = r10;
        int r211 = r8;
        int r117 = r13;
        int r212 = r14;
        if (this.i == false) goto L42;
        int r39 = getWidth() - r2;
    L43:
        r15 = r15 + 1;
        int r40 = r39 + c(r211, r11, r116, r15);
        r3 = (int) (r3 + (r18 + this.h));
        r14 = r212;
        r8 = r211;
        r10 = r116;
        r13 = r117;
        r12 = r40;
        r1 = r1;
        goto L14
    L42:
        r39 = r1;
        goto L43
    L44:
        return;
    L11:
        r9 = ((((r27 - r25) - r3) - r4) - this.m) / 2;
        goto L12
    L5:
        r5 = r1;
        goto L6
    }

    @Override // android.view.View
    protected void onMeasure(int r27, int r28) {
        super.onMeasure(r27, r28);
        int r7 = View.MeasureSpec.getSize(r27);
        int r8 = View.MeasureSpec.getMode(r27);
        int r9 = View.MeasureSpec.getSize(r28);
        int r10 = View.MeasureSpec.getMode(r28);
        this.n.clear();
        this.o.clear();
        this.p.clear();
        this.q.clear();
        this.r.clear();
        int r11 = getChildCount();
        int r12 = (r7 - getPaddingLeft()) - getPaddingRight();
        if (r8 != 0) goto L5;
    L7:
        boolean r15 = false;
    L8:
        int r0 = this.c;
        if (r0 != (-65536)) goto L12;
        if (r8 != 0) goto L12;
        int r4 = 0;
    L13:
        if (r4 != (-65536)) goto L15;
        float r1 = this.d;
    L16:
        float r3 = r1;
        int r2 = 0;
        int r5 = 0;
        int r6 = 0;
        int r13 = 0;
        int r14 = 0;
        int r16 = 0;
        int r17 = 0;
    L17:
        if (r6 >= r11) goto L35;
        float r18 = r3;
        View r19 = getChildAt(r6);
        int r20 = r2;
        if (r19.getVisibility() != 8) goto L21;
        r6 = r6;
        int r21 = r4;
        r8 = r8;
        r10 = r10;
        r11 = r11;
        r18 = r18;
        int r22 = r5;
        r7 = r7;
        int r23 = r20;
        r9 = r9;
    L34:
        r5 = r22;
        r6 = r6 + 1;
        r4 = r21;
        r2 = r23;
        r3 = r18;
        r7 = r7;
        r9 = r9;
        r8 = r8;
        r11 = r11;
        r10 = r10;
        goto L17
    L21:
        ViewGroup.LayoutParams r24 = r19.getLayoutParams();
        if ((r24 instanceof ViewGroup.MarginLayoutParams) == false) goto L24;
        View r25 = r19;
        measureChildWithMargins(r19, r27, 0, r28, r16);
        ViewGroup.MarginLayoutParams r26 = (ViewGroup.MarginLayoutParams) r24;
        int r29 = r26.leftMargin + r26.rightMargin;
        int r30 = r29;
        int r31 = r26.topMargin + r26.bottomMargin;
    L25:
        r22 = r30 + r25.getMeasuredWidth();
        int r32 = r25.getMeasuredHeight() + r31;
        if (r15 == true) goto L28;
    L33:
        r21 = r4;
        r23 = r20 + 1;
        r14 = (int) (r14 + (r22 + r18));
        r22 = r22 + r5;
        r17 = Math.max(r17, r32);
        goto L34
    L28:
        if ((r14 + r22) <= r12) goto L33;
        r21 = r4;
        this.n.add(Float.valueOf(d(r21, r12, r5, r20)));
        this.q.add(Integer.valueOf(r20));
        this.o.add(Integer.valueOf(r17));
        int r33 = (int) r18;
        this.p.add(Integer.valueOf(r14 - r33));
        this.r.add(Integer.valueOf(r14));
        if (this.n.size() > this.j) goto L32;
        r16 = r16 + r17;
    L32:
        r13 = Math.max(r13, r14);
        r14 = r22 + r33;
        r17 = r32;
        r23 = 1;
        goto L34
    L24:
        r25 = r19;
        measureChild(r25, r27, r28);
        r30 = 0;
        r31 = 0;
        goto L25
    L35:
        int r110 = r2;
        int r34 = r4;
        int r111 = r7;
        int r210 = r8;
        int r211 = r9;
        int r212 = r10;
        int r35 = r5;
        float r112 = r3;
        int r36 = r17;
        int r37 = this.f;
        if (r37 != (-65537)) goto L41;
        if (this.n.size() < 1) goto L43;
        List<Float> r38 = this.n;
        Float r39 = r38.get(r38.size() - 1);
    L44:
        r38.add(r39);
    L45:
        this.q.add(Integer.valueOf(r110));
        this.o.add(Integer.valueOf(r36));
        this.p.add(Integer.valueOf(r14 - ((int) r112)));
        this.r.add(Integer.valueOf(r14));
        if (this.n.size() > this.j) goto L48;
        r16 = r16 + r36;
    L48:
        int r40 = Math.max(r13, r14);
        if (r34 != (-65536)) goto L51;
        int r41 = r111;
        int r42 = r41;
    L55:
        int r43 = r16 + (getPaddingTop() + getPaddingBottom());
        int r44 = Math.min(this.n.size(), this.j);
        float r45 = this.g;
        if (r45 != (-65536.0f)) goto L60;
        if (r212 != 0) goto L60;
        r45 = 0.0f;
    L60:
        if (r45 == (-65536.0f)) goto L62;
        this.h = r45;
        if (r44 <= 1) goto L72;
        r43 = (int) (r43 + (r45 * (r44 - 1)));
        int r46 = r211;
        if (r212 == 0) goto L73;
        r43 = Math.min(r43, r46);
    L73:
        this.m = r43;
        if (r210 != 1073741824) goto L76;
        int r47 = r42;
    L78:
        if (r212 != 1073741824) goto L80;
        int r48 = r46;
    L81:
        setMeasuredDimension(r47, r48);
        return;
    L80:
        r48 = r43;
        goto L81
    L76:
        r47 = r41;
        goto L78
    L72:
        r46 = r211;
        goto L73
    L62:
        if (r44 <= 1) goto L64;
        this.h = (r211 - r43) / (r44 - 1);
    L65:
        r43 = r211;
        r46 = r43;
        goto L73
    L64:
        this.h = 0.0f;
        goto L65
    L51:
        r41 = (r40 + getPaddingLeft()) + getPaddingRight();
        r42 = r111;
        if (r210 == 0) goto L55;
        r41 = Math.min(r41, r42);
    L43:
        r38 = this.n;
        r39 = Float.valueOf(d(r34, r12, r35, r110));
        goto L44
    L41:
        if (r37 == (-65538)) goto L43;
        this.n.add(Float.valueOf(d(r37, r12, r35, r110)));
        goto L45
    L15:
        r1 = r4;
    L12:
        r4 = r0;
        goto L13
    L5:
        if (this.b == false) goto L7;
        r15 = true;
        goto L8
    }

    public void setChildSpacing(int r1) {
        this.c = r1;
        requestLayout();
    }

    public void setChildSpacingForLastRow(int r1) {
        this.f = r1;
        requestLayout();
    }

    public void setFlow(boolean r1) {
        this.b = r1;
        requestLayout();
    }

    public void setGravity(int r2) {
        if (this.k == r2) goto L6;
        this.k = r2;
        requestLayout();
        return;
    }

    public void setMaxRows(int r1) {
        this.j = r1;
        requestLayout();
    }

    public void setMinChildSpacing(int r1) {
        this.d = r1;
        requestLayout();
    }

    public void setRowSpacing(float r1) {
        this.g = r1;
        requestLayout();
    }

    public void setRowVerticalGravity(int r2) {
        if (this.l == r2) goto L6;
        this.l = r2;
        requestLayout();
        return;
    }

    public void setRtl(boolean r1) {
        this.i = r1;
        requestLayout();
    }
}
