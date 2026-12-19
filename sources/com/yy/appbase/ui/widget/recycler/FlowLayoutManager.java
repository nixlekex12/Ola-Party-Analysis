package com.yy.appbase.ui.widget.recycler;

import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.logger.m;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class FlowLayoutManager extends RecyclerView.m {
    private static final String q = "FlowLayoutManager";
    final FlowLayoutManager a;
    protected int b;
    protected int c;
    private int d;
    private int f;
    private int g;
    private int h;
    private int i;
    private boolean j;
    protected int k;
    private c l;
    private List<c> m;
    private int n;
    b o;
    private SparseArray<Rect> p;

    public class a {
        int a;
        View b;
        Rect c;
        final /* synthetic */ FlowLayoutManager d;

        public a(FlowLayoutManager r1, int r2, View r3, Rect r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        public void a(Rect r1) {
            this.c = r1;
        }
    }

    interface b {
        void a(int r1);
    }

    public class c {
        float a;
        float b;
        List<a> c;
        final /* synthetic */ FlowLayoutManager d;

        public c(FlowLayoutManager r1) {
            this.d = r1;
            this.c = new ArrayList();
        }

        public void a(a r2) {
            this.c.add(r2);
        }

        public void b(float r1) {
            this.a = r1;
        }

        public void c(float r1) {
            this.b = r1;
        }
    }

    static {
    }

    public FlowLayoutManager() {
        this.a = this;
        this.j = true;
        this.l = new c(this);
        this.m = new ArrayList();
        this.n = 1;
        this.p = new SparseArray();
        setAutoMeasureEnabled(true);
    }

    private void a(RecyclerView.s r10, RecyclerView.x r11) {
        if (r11.f() == false) goto L5;
        return;
    L5:
        if (getItemCount() == 0) goto L18;
        new Rect(getPaddingLeft(), getPaddingTop() + this.i, getWidth() - getPaddingRight(), this.i + (getHeight() - getPaddingBottom()));
        int r12 = 0;
    L9:
        if (r12 >= this.m.size()) goto L19;
        c r0 = this.m.get(r12);
        float r1 = r0.a;
        List<a> r2 = r0.c;
        int r3 = 0;
    L12:
        if (r3 >= r2.size()) goto L14;
        View r4 = r2.get(r3).b;
        measureChildWithMargins(r4, 0, 0);
        addView(r4);
        Rect r5 = r2.get(r3).c;
        int r6 = r5.left;
        int r7 = r5.top;
        int r8 = this.i;
        layoutDecoratedWithMargins(r4, r6, r7 - r8, r5.right, r5.bottom - r8);
        r3 = r3 + 1;
        goto L12
    L14:
        r12 = r12 + 1;
        goto L9
    L19:
        return;
    }

    private void b() {
        List<a> r0 = this.l.c;
        int r1 = 0;
    L4:
        if (r1 >= r0.size()) goto L12;
        a r2 = r0.get(r1);
        View r3 = r2.b;
        int r4 = getPosition(r3);
        float r5 = this.p.get(r4).top;
        c r6 = this.l;
        if (r5 >= (r6.a + ((r6.b - r0.get(r1).a) / 2.0f))) goto L11;
        Rect r7 = this.p.get(r4);
        if (r7 != null) goto L10;
        r7 = new Rect();
    L10:
        int r8 = this.p.get(r4).left;
        c r9 = this.l;
        int r10 = (int) (r9.a + ((r9.b - r0.get(r1).a) / 2.0f));
        int r11 = this.p.get(r4).right;
        c r12 = this.l;
        r7.set(r8, r10, r11, (int) ((r12.a + ((r12.b - r0.get(r1).a) / 2.0f)) + getDecoratedMeasuredHeight(r3)));
        this.p.put(r4, r7);
        r2.a(r7);
        r0.set(r1, r2);
    L11:
        r1 = r1 + 1;
        goto L4
    L12:
        c r13 = this.l;
        r13.c = r0;
        this.m.add(r13);
        this.l = new c(this);
    }

    private int c() {
        return (this.a.getHeight() - this.a.getPaddingBottom()) - this.a.getPaddingTop();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean canScrollVertically() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onLayoutChildren(RecyclerView.s r12, RecyclerView.x r13) {
        m.l(q, "onLayoutChildren", new Object[0]);
        this.k = 0;
        int r0 = this.f;
        this.l = new c(this);
        this.m.clear();
        this.p.clear();
        removeAllViews();
        if (getItemCount() != 0) goto L7;
        detachAndScrapAttachedViews(r12);
        this.i = 0;
        return;
    L7:
        if (getChildCount() == 0) goto L9;
    L11:
        detachAndScrapAttachedViews(r12);
        if (getChildCount() != 0) goto L14;
        this.b = getWidth();
        this.c = getHeight();
        this.d = getPaddingLeft();
        this.g = getPaddingRight();
        this.f = getPaddingTop();
        this.h = (this.b - this.d) - this.g;
    L14:
        int r2 = 0;
        int r3 = 0;
        int r4 = 0;
    L16:
        if (r2 >= getItemCount()) goto L39;
        m.l(q, "index:" + r2, new Object[0]);
        View r5 = r12.o(r2);
        if (8 == r5.getVisibility()) goto L38;
        measureChildWithMargins(r5, 0, 0);
        int r6 = getDecoratedMeasuredWidth(r5);
        int r7 = getDecoratedMeasuredHeight(r5);
        if (this.n != 3) goto L25;
        b r8 = this.o;
        if (r8 == null) goto L25;
        r8.a(r2);
    L25:
        int r9 = r3 + r6;
        if (r9 > this.h) goto L31;
        int r10 = this.d + r3;
        Rect r11 = this.p.get(r2);
        if (r11 != null) goto L30;
        r11 = new Rect();
    L30:
        r11.set(r10, r0, r6 + r10, r0 + r7);
        this.p.put(r2, r11);
        r4 = Math.max(r4, r7);
        this.l.a(new a(this, r7, r5, r11));
        this.l.b(r0);
        this.l.c(r4);
        r3 = r9;
    L36:
        if (r2 != (getItemCount() - 1)) goto L38;
        b();
        this.k += r4;
        goto L38
    L31:
        b();
        r0 = r0 + r4;
        this.k += r4;
        int r14 = this.d;
        Rect r15 = this.p.get(r2);
        if (r15 != null) goto L34;
        r15 = new Rect();
    L34:
        r15.set(r14, r0, r14 + r6, r0 + r7);
        this.p.put(r2, r15);
        this.l.a(new a(this, r7, r5, r15));
        this.l.b(r0);
        this.l.c(r7);
        this.n++;
        r3 = r6;
        r4 = r7;
    L38:
        r2 = r2 + 1;
        goto L16
    L39:
        this.k = Math.max(this.k, c());
        m.l(q, "onLayoutChildren totalHeight:" + this.k, new Object[0]);
        a(r12, r13);
        return;
    L9:
        if (r13.f() == false) goto L11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int scrollVerticallyBy(int r4, RecyclerView.s r5, RecyclerView.x r6) {
        m.l("TAG", "totalHeight:" + this.k, new Object[0]);
        int r0 = this.i;
        if ((r0 + r4) >= 0) goto L6;
        r4 = -r0;
    L8:
        this.i += r4;
        offsetChildrenVertical(-r4);
        a(r5, r6);
        return r4;
    L6:
        if ((r0 + r4) <= (this.k - c())) goto L8;
        r4 = (this.k - c()) - this.i;
        goto L8
    }
}
