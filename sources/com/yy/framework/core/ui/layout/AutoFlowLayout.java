package com.yy.framework.core.ui.layout;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class AutoFlowLayout<T> extends ViewGroup {
    private List<List<View>> a;
    private List<Integer> b;
    private boolean c;
    private List<Integer> d;
    private int f;
    private int g;
    private boolean h;
    private c i;
    private int j;
    private boolean k;
    private View l;
    private List<View> m;
    private float n;
    private float o;
    private int p;
    private int q;
    private boolean r;
    private boolean s;
    private float t;
    private int u;
    private boolean v;
    private d w;
    private int x;

    class a implements View.OnLongClickListener {
        final /* synthetic */ Integer a;
        final /* synthetic */ AutoFlowLayout b;

        a(AutoFlowLayout r1, Integer r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View r4) {
            if (AutoFlowLayout.d(this.b) == null) goto L10;
            d r0 = AutoFlowLayout.d(this.b);
            if (this.a.intValue() != (-1)) goto L7;
            Object r1 = r4.getTag();
        L8:
            r0.a(((Integer) r1).intValue(), r4);
            return true;
        L7:
            r1 = this.a;
            goto L8
        L10:
            return false;
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ Integer a;
        final /* synthetic */ AutoFlowLayout b;

        b(AutoFlowLayout r1, Integer r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r4) {
            if (AutoFlowLayout.b(this.b) == false) goto L10;
            if (AutoFlowLayout.a(this.b).contains(r4) == false) goto L7;
            AutoFlowLayout.a(this.b).remove(r4);
        L11:
            r4.setSelected(false);
        L17:
            if (AutoFlowLayout.c(this.b) == null) goto L24;
            c r0 = AutoFlowLayout.c(this.b);
            if (this.a.intValue() != (-1)) goto L21;
            Object r1 = r4.getTag();
        L22:
            r0.a(((Integer) r1).intValue(), r4);
            return;
        L21:
            r1 = this.a;
            goto L22
        L24:
            return;
        L7:
            r4.setSelected(true);
            AutoFlowLayout.a(this.b).add(r4);
        L8:
            AutoFlowLayout.f(this.b, r4);
            goto L17
        L10:
            if (r4.isSelected() == true) goto L11;
            if (AutoFlowLayout.e(this.b) == null) goto L15;
            AutoFlowLayout.e(this.b).setSelected(false);
        L15:
            r4.setSelected(true);
            goto L8
        }
    }

    public interface c {
        void a(int r1, View r2);
    }

    public interface d {
        void a(int r1, View r2);
    }

    public AutoFlowLayout(Context r2, AttributeSet r3) {
        super(r2, r3);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.d = new ArrayList();
        this.j = -1;
        this.m = new ArrayList();
        g(r2, r3);
    }

    public AutoFlowLayout(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.d = new ArrayList();
        this.j = -1;
        this.m = new ArrayList();
        g(r1, r2);
    }

    static /* bridge */ /* synthetic */ List a(AutoFlowLayout r0) {
        return r0.m;
    }

    static /* bridge */ /* synthetic */ boolean b(AutoFlowLayout r0) {
        return r0.k;
    }

    static /* bridge */ /* synthetic */ c c(AutoFlowLayout r0) {
        return r0.i;
    }

    static /* bridge */ /* synthetic */ d d(AutoFlowLayout r0) {
        return r0.w;
    }

    static /* bridge */ /* synthetic */ View e(AutoFlowLayout r0) {
        return r0.l;
    }

    static /* bridge */ /* synthetic */ void f(AutoFlowLayout r0, View r1) {
        r0.l = r1;
    }

    private void g(Context r3, AttributeSet r4) {
        TypedArray r5 = r3.obtainStyledAttributes(r4, new int[]{R.attr.columnNumbers, R.attr.cutLine, R.attr.cutLineColor, R.attr.cutLineWidth, R.attr.horizontalSpace, R.attr.lineCenter, R.attr.maxLines, R.attr.multiChecked, R.attr.rowNumbers, R.attr.singleLine, R.attr.verticalSpace});
        this.c = r5.getBoolean(9, false);
        this.f = r5.getInteger(6, Integer.MAX_VALUE);
        this.k = r5.getBoolean(7, false);
        this.n = r5.getDimension(4, 0.0f);
        this.o = r5.getDimension(10, 0.0f);
        this.p = r5.getInteger(0, 0);
        this.q = r5.getInteger(8, 0);
        this.u = r5.getColor(2, getResources().getColor(android.R.color.darker_gray));
        this.t = r5.getDimension(3, 1.0f);
        this.s = r5.getBoolean(1, false);
        this.v = r5.getBoolean(5, false);
        if (this.p == 0) goto L5;
        this.r = true;
    L5:
        r5.recycle();
    }

    private void h(View r2, Integer r3) {
        if (r2.getTag() != null) goto L5;
        r2.setTag(Integer.valueOf(this.j));
    L5:
        r2.setOnLongClickListener(new a(this, r3));
        r2.setOnClickListener(new b(this, r3));
    }

    private void i() {
        this.j = -1;
        this.g = 0;
        this.a.clear();
        this.d.clear();
        this.b.clear();
        this.m.clear();
        int r2 = getWidth();
        int r3 = getPaddingLeft();
        int r4 = getPaddingTop();
        ArrayList r5 = new ArrayList();
        int r6 = getChildCount();
        int r7 = 0;
    L3:
        if (r7 >= r6) goto L15;
        View r8 = getChildAt(r7);
        ViewGroup.MarginLayoutParams r9 = (ViewGroup.MarginLayoutParams) r8.getLayoutParams();
        int r10 = r8.getMeasuredWidth();
        int r11 = r8.getMeasuredHeight();
        if (((((r9.leftMargin + r10) + r9.rightMargin) + getPaddingRight()) + r3) <= r2) goto L14;
        this.d.add(Integer.valueOf(r4));
        this.a.add(r5);
        this.b.add(Integer.valueOf(((r9.leftMargin + r9.rightMargin) + getPaddingRight()) + r3));
        r5 = new ArrayList();
        int r12 = this.g + 1;
        this.g = r12;
        if (r12 >= this.f) goto L8;
        if (this.c == true) goto L8;
        r3 = 0;
    L8:
        m(r7 + 1, r6);
        r3 = 0;
    L14:
        r3 = r3 + ((r10 + r9.leftMargin) + r9.rightMargin);
        r4 = Math.max(r4, (r11 + r9.topMargin) + r9.bottomMargin);
        r5.add(r8);
        r7 = r7 + 1;
    L15:
        this.d.add(Integer.valueOf(r4));
        this.a.add(r5);
        this.b.add(Integer.valueOf(r3));
        int r13 = getPaddingLeft();
        int r14 = getPaddingTop();
        int r15 = this.a.size();
        List<List<View>> r16 = this.a;
        if (r16.get(r16.size() - 1).size() != 0) goto L18;
        r15 = this.a.size() - 1;
    L18:
        int r17 = 0;
    L19:
        if (r17 >= r15) goto L34;
        List<View> r18 = this.a.get(r17);
        int r19 = this.d.get(r17).intValue();
        if (this.v == true) goto L23;
    L25:
        int r20 = 0;
    L27:
        if (r20 >= r18.size()) goto L33;
        View r21 = r18.get(r20);
        this.j++;
        if (r21.getVisibility() == 8) goto L32;
        h(r21, -1);
        ViewGroup.MarginLayoutParams r110 = (ViewGroup.MarginLayoutParams) r21.getLayoutParams();
        int r111 = r110.leftMargin + r13;
        int r112 = r110.topMargin + r14;
        r21.layout(r111, r112, r21.getMeasuredWidth() + r111, r21.getMeasuredHeight() + r112);
        r13 = r13 + ((r21.getMeasuredWidth() + r110.rightMargin) + r110.leftMargin);
    L32:
        r20 = r20 + 1;
        goto L27
    L33:
        ViewGroup.MarginLayoutParams r22 = (ViewGroup.MarginLayoutParams) getChildAt(0).getLayoutParams();
        int r23 = getPaddingLeft();
        r14 = r14 + ((r19 + r22.topMargin) + r22.bottomMargin);
        r17 = r17 + 1;
        r13 = r23;
        goto L19
    L23:
        if (this.b.get(r17).intValue() >= getWidth()) goto L25;
        r13 = r13 + ((getWidth() - this.b.get(r17).intValue()) / 2);
        goto L25
    }

    private void j(int r18, int r19) {
        int r1 = 0;
        this.g = 0;
        int r2 = View.MeasureSpec.getSize(r18);
        int r3 = View.MeasureSpec.getSize(r19);
        int r4 = View.MeasureSpec.getMode(r18);
        int r5 = View.MeasureSpec.getMode(r19);
        int r6 = getPaddingTop() + getPaddingBottom();
        int r7 = getPaddingLeft() + getPaddingRight();
        int r8 = getChildCount();
        int r9 = r6;
        int r10 = r7;
        int r11 = 0;
        int r12 = 0;
    L3:
        if (r1 >= r8) goto L18;
        View r13 = getChildAt(r1);
        measureChild(r13, r18, r19);
        ViewGroup.MarginLayoutParams r14 = (ViewGroup.MarginLayoutParams) r13.getLayoutParams();
        int r16 = r3;
        int r15 = (r13.getMeasuredWidth() + r14.leftMargin) + r14.rightMargin;
        int r17 = (r13.getMeasuredHeight() + r14.topMargin) + r14.bottomMargin;
        int r110 = r10 + r15;
        if (r110 <= r2) goto L13;
        r12 = Math.max(r10, r15);
        r9 = r9 + r11;
        int r20 = this.g + 1;
        this.g = r20;
        if (r20 >= this.f) goto L8;
        if (this.c == true) goto L8;
        r11 = r17;
        r10 = r15;
    L15:
        if (r1 != (r8 - 1)) goto L17;
        r9 = r9 + r11;
        r12 = Math.max(r12, r10);
    L17:
        r1 = r1 + 1;
        r3 = r16;
    L8:
        m(r1 + 1, r8);
    L20:
        if (r4 == 1073741824) goto L23;
        r2 = r12;
    L23:
        if (r5 != 1073741824) goto L25;
        int r21 = r16;
    L26:
        setMeasuredDimension(r2, r21);
        return;
    L25:
        r21 = r9;
        goto L26
    L13:
        r11 = Math.max(r11, r17);
        r10 = r110;
        goto L15
    L18:
        r16 = r3;
        goto L20
    }

    private void k() {
        this.m.clear();
        this.j = -1;
        int r1 = getWidth();
        int r2 = getHeight();
        View r4 = getChildAt(0);
        if (r4 != null) goto L5;
        return;
    L5:
        ViewGroup.MarginLayoutParams r5 = (ViewGroup.MarginLayoutParams) r4.getLayoutParams();
        float r3 = (r1 - getPaddingLeft()) - getPaddingRight();
        float r6 = this.n;
        int r7 = this.p;
        int r8 = (((int) ((r3 - (r6 * (r7 - 1))) / r7)) - r5.leftMargin) - r5.rightMargin;
        float r9 = (r2 - getPaddingTop()) - getPaddingBottom();
        float r10 = this.o;
        int r11 = this.q;
        int r12 = (((int) ((r9 - (r10 * (r11 - 1))) / r11)) - r5.topMargin) - r5.bottomMargin;
        int r13 = this.x;
        if (r12 >= r13) goto L8;
        r12 = r13;
    L8:
        int r14 = 0;
    L10:
        if (r14 >= this.q) goto L21;
        int r15 = 0;
    L12:
        int r16 = this.p;
        if (r15 >= r16) goto L20;
        View r17 = getChildAt((r16 * r14) + r15);
        if (r17 == null) goto L19;
        this.j++;
        if (r17.getVisibility() == 8) goto L19;
        h(r17, -1);
        int r18 = (int) (getPaddingLeft() + (r15 * (r8 + this.n)));
        int r19 = r5.leftMargin;
        int r20 = (r18 + ((r5.rightMargin + r19) * r15)) + r19;
        int r21 = (int) (getPaddingTop() + (r14 * (r12 + this.o)));
        int r110 = r5.topMargin;
        int r22 = (r21 + ((r5.bottomMargin + r110) * r14)) + r110;
        r17.layout(r20, r22, r20 + r8, r12 + r22);
    L19:
        r15 = r15 + 1;
        goto L12
    L20:
        r14 = r14 + 1;
        goto L10
    }

    private void l(int r18, int r19) {
        int r1 = View.MeasureSpec.getSize(r18);
        int r2 = View.MeasureSpec.getSize(r19);
        View.MeasureSpec.getMode(r18);
        View.MeasureSpec.getMode(r19);
        int r3 = getPaddingLeft();
        int r4 = getPaddingRight();
        int r5 = getPaddingTop();
        int r6 = getPaddingBottom();
        if (this.q == 0) goto L5;
    L9:
        int r8 = 0;
        int r9 = 0;
        int r10 = 0;
    L10:
        int r11 = this.q;
        if (r8 >= r11) goto L22;
        int r12 = 0;
        int r13 = 0;
        int r14 = 0;
    L13:
        int r15 = this.p;
        if (r12 >= r15) goto L21;
        View r16 = getChildAt((r15 * r8) + r12);
        if (r16 == null) goto L20;
        if (r16.getVisibility() == 8) goto L20;
        measureChild(r16, r18, r19);
        ViewGroup.MarginLayoutParams r7 = (ViewGroup.MarginLayoutParams) r16.getLayoutParams();
        r13 = r13 + ((r16.getMeasuredWidth() + r7.leftMargin) + r7.rightMargin);
        r14 = Math.max(r14, (r16.getMeasuredHeight() + r7.topMargin) + r7.bottomMargin);
    L20:
        r12 = r12 + 1;
        goto L13
    L21:
        r9 = Math.max(r13, r9);
        r10 = r10 + r14;
        r8 = r8 + 1;
        goto L10
    L22:
        int r17 = (int) (((r9 + (this.n * (this.p - 1))) + r3) + r4);
        int r20 = (int) (((r10 + (this.o * (r11 - 1))) + r6) + r5);
        if (r17 > r1) goto L26;
        r1 = r17;
    L26:
        if (r20 <= r2) goto L28;
        if (r2 == 0) goto L28;
    L29:
        setMeasuredDimension(r1, r2);
        return;
    L28:
        r2 = r20;
        goto L29
    L5:
        if ((getChildCount() % this.p) != 0) goto L7;
        int r21 = getChildCount() / this.p;
    L8:
        this.q = r21;
        goto L9
    L7:
        r21 = (getChildCount() / this.p) + 1;
        goto L8
    }

    private void m(int r1, int r2) {
        if (r1 >= r2) goto L5;
        this.h = true;
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas r13) {
        super.dispatchDraw(r13);
        if (this.r == true) goto L5;
        return;
    L5:
        if (this.s == false) goto L38;
        Paint r0 = new Paint();
        r0.setStyle(Paint.Style.STROKE);
        r0.setStrokeWidth(this.t);
        r0.setColor(this.u);
        int r8 = 0;
    L8:
        if (r8 >= this.q) goto L39;
        int r9 = 0;
    L10:
        int r1 = this.p;
        if (r9 >= r1) goto L32;
        View r10 = getChildAt((r1 * r8) + r9);
        if (r9 != (this.p - 1)) goto L19;
        if (r8 == (this.q - 1)) goto L31;
        float r2 = r10.getLeft() - (this.n / 2.0f);
        float r3 = (this.o / 2.0f) + r10.getBottom();
        float r4 = r10.getRight();
    L17:
        float r5 = (this.o / 2.0f) + r10.getBottom();
    L21:
        r13.drawLine(r2, r3, r4, r5, r0);
    L31:
        r9 = r9 + 1;
        goto L10
    L19:
        if (r8 != (this.q - 1)) goto L22;
        r2 = (this.n / 2.0f) + r10.getRight();
        r3 = r10.getTop() - (this.o / 2.0f);
        r4 = (this.n / 2.0f) + r10.getRight();
        r5 = r10.getBottom();
        goto L21
    L22:
        int r6 = r10.getLeft();
        if (r9 != 0) goto L25;
        float r7 = r6;
    L26:
        r13.drawLine(r7, (this.o / 2.0f) + r10.getBottom(), (this.n / 2.0f) + r10.getRight(), (this.o / 2.0f) + r10.getBottom(), r0);
        r2 = (this.n / 2.0f) + r10.getRight();
        int r11 = r10.getTop();
        if (r8 != 0) goto L29;
        r3 = r11;
    L30:
        r4 = (this.n / 2.0f) + r10.getRight();
        goto L17
    L29:
        r3 = r11 - (this.o / 2.0f);
        goto L30
    L25:
        r7 = r6 - (this.n / 2.0f);
        goto L26
    L32:
        r8 = r8 + 1;
        goto L8
    L39:
        return;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(super.generateDefaultLayoutParams());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet r3) {
        return new ViewGroup.MarginLayoutParams(getContext(), r3);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r2) {
        return new ViewGroup.MarginLayoutParams(r2);
    }

    public com.yy.framework.core.ui.layout.a<T> getAdapter() {
        return null;
    }

    public List<View> getCheckedViews() {
        if (this.k == true) goto L5;
        this.m.add(this.l);
        return this.m;
    L5:
        return this.m;
    }

    public int getColumnNumbers() {
        return this.p;
    }

    public int getCutLineColor() {
        return this.u;
    }

    public float getCutLineWidth() {
        return this.t;
    }

    public float getHorizontalSpace() {
        return this.n;
    }

    public int getMaxLineNumbers() {
        return this.f;
    }

    public int getRowNumbers() {
        return this.q;
    }

    public View getSelectedView() {
        return this.l;
    }

    public float getVerticalSpace() {
        return this.o;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        if (this.r == false) goto L5;
        k();
        return;
    L5:
        i();
    }

    @Override // android.view.View
    protected void onMeasure(int r2, int r3) {
        if (this.r == false) goto L5;
        l(r2, r3);
        return;
    L5:
        j(r2, r3);
    }

    public void setAdapter(com.yy.framework.core.ui.layout.a<T> r1) {
        throw null;
    }

    public void setAllViews(List<View> r3) {
        removeAllViews();
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.size() == 0) goto L15;
        int r0 = 0;
    L9:
        if (r0 >= r3.size()) goto L11;
        addView(r3.get(r0));
        r0 = r0 + 1;
        goto L9
    L11:
        requestLayout();
        return;
    }

    public void setColumnNumbers(int r1) {
        this.p = r1;
        requestLayout();
    }

    public void setCutLine(boolean r1) {
        this.s = r1;
        invalidate();
    }

    public void setCutLineColor(int r1) {
        this.u = r1;
        invalidate();
    }

    public void setCutLineWidth(float r1) {
        this.t = r1;
        invalidate();
    }

    public void setHorizontalSpace(int r1) {
        this.n = r1;
        requestLayout();
    }

    public void setLineCenter(boolean r1) {
        this.v = r1;
        requestLayout();
    }

    public void setMaxLines(int r1) {
        this.f = r1;
        requestLayout();
    }

    public void setMinHeight(int r1) {
        this.x = r1;
    }

    public void setMultiChecked(boolean r1) {
        this.k = r1;
    }

    public void setOnItemClickListener(c r1) {
        this.i = r1;
    }

    public void setOnLongItemClickListener(d r1) {
        this.w = r1;
    }

    public void setRowNumbers(int r1) {
        this.q = r1;
        requestLayout();
    }

    public void setSingleLine(boolean r1) {
        this.c = r1;
        requestLayout();
    }

    public void setVerticalSpace(int r1) {
        this.o = r1;
        requestLayout();
    }
}
