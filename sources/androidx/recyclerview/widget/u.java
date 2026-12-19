package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public abstract class u {
    protected final RecyclerView.m a;
    private int b;
    final Rect c;

    class a extends u {
        a(RecyclerView.m r2) {
            super(r2, null);
        }

        @Override // androidx.recyclerview.widget.u
        public int d(View r3) {
            RecyclerView.LayoutParams r0 = (RecyclerView.LayoutParams) r3.getLayoutParams();
            return this.a.getDecoratedRight(r3) + ((ViewGroup.MarginLayoutParams) r0).rightMargin;
        }

        @Override // androidx.recyclerview.widget.u
        public int e(View r3) {
            RecyclerView.LayoutParams r0 = (RecyclerView.LayoutParams) r3.getLayoutParams();
            return (this.a.getDecoratedMeasuredWidth(r3) + ((ViewGroup.MarginLayoutParams) r0).leftMargin) + ((ViewGroup.MarginLayoutParams) r0).rightMargin;
        }

        @Override // androidx.recyclerview.widget.u
        public int f(View r3) {
            RecyclerView.LayoutParams r0 = (RecyclerView.LayoutParams) r3.getLayoutParams();
            return (this.a.getDecoratedMeasuredHeight(r3) + ((ViewGroup.MarginLayoutParams) r0).topMargin) + ((ViewGroup.MarginLayoutParams) r0).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.u
        public int g(View r3) {
            RecyclerView.LayoutParams r0 = (RecyclerView.LayoutParams) r3.getLayoutParams();
            return this.a.getDecoratedLeft(r3) - ((ViewGroup.MarginLayoutParams) r0).leftMargin;
        }

        @Override // androidx.recyclerview.widget.u
        public int h() {
            return this.a.getWidth();
        }

        @Override // androidx.recyclerview.widget.u
        public int i() {
            return this.a.getWidth() - this.a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.u
        public int j() {
            return this.a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.u
        public int l() {
            return this.a.getWidthMode();
        }

        @Override // androidx.recyclerview.widget.u
        public int m() {
            return this.a.getHeightMode();
        }

        @Override // androidx.recyclerview.widget.u
        public int n() {
            return this.a.getPaddingLeft();
        }

        @Override // androidx.recyclerview.widget.u
        public int o() {
            return (this.a.getWidth() - this.a.getPaddingLeft()) - this.a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.u
        public int q(View r4) {
            this.a.getTransformedBoundingBox(r4, true, this.c);
            return this.c.right;
        }

        @Override // androidx.recyclerview.widget.u
        public int r(View r4) {
            this.a.getTransformedBoundingBox(r4, true, this.c);
            return this.c.left;
        }

        @Override // androidx.recyclerview.widget.u
        public void s(int r2) {
            this.a.offsetChildrenHorizontal(r2);
        }
    }

    class b extends u {
        b(RecyclerView.m r2) {
            super(r2, null);
        }

        @Override // androidx.recyclerview.widget.u
        public int d(View r3) {
            RecyclerView.LayoutParams r0 = (RecyclerView.LayoutParams) r3.getLayoutParams();
            return this.a.getDecoratedBottom(r3) + ((ViewGroup.MarginLayoutParams) r0).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.u
        public int e(View r3) {
            RecyclerView.LayoutParams r0 = (RecyclerView.LayoutParams) r3.getLayoutParams();
            return (this.a.getDecoratedMeasuredHeight(r3) + ((ViewGroup.MarginLayoutParams) r0).topMargin) + ((ViewGroup.MarginLayoutParams) r0).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.u
        public int f(View r3) {
            RecyclerView.LayoutParams r0 = (RecyclerView.LayoutParams) r3.getLayoutParams();
            return (this.a.getDecoratedMeasuredWidth(r3) + ((ViewGroup.MarginLayoutParams) r0).leftMargin) + ((ViewGroup.MarginLayoutParams) r0).rightMargin;
        }

        @Override // androidx.recyclerview.widget.u
        public int g(View r3) {
            RecyclerView.LayoutParams r0 = (RecyclerView.LayoutParams) r3.getLayoutParams();
            return this.a.getDecoratedTop(r3) - ((ViewGroup.MarginLayoutParams) r0).topMargin;
        }

        @Override // androidx.recyclerview.widget.u
        public int h() {
            return this.a.getHeight();
        }

        @Override // androidx.recyclerview.widget.u
        public int i() {
            return this.a.getHeight() - this.a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.u
        public int j() {
            return this.a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.u
        public int l() {
            return this.a.getHeightMode();
        }

        @Override // androidx.recyclerview.widget.u
        public int m() {
            return this.a.getWidthMode();
        }

        @Override // androidx.recyclerview.widget.u
        public int n() {
            return this.a.getPaddingTop();
        }

        @Override // androidx.recyclerview.widget.u
        public int o() {
            return (this.a.getHeight() - this.a.getPaddingTop()) - this.a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.u
        public int q(View r4) {
            this.a.getTransformedBoundingBox(r4, true, this.c);
            return this.c.bottom;
        }

        @Override // androidx.recyclerview.widget.u
        public int r(View r4) {
            this.a.getTransformedBoundingBox(r4, true, this.c);
            return this.c.top;
        }

        @Override // androidx.recyclerview.widget.u
        public void s(int r2) {
            this.a.offsetChildrenVertical(r2);
        }
    }

    private u(RecyclerView.m r2) {
        this.b = Integer.MIN_VALUE;
        this.c = new Rect();
        this.a = r2;
    }

    /* synthetic */ u(RecyclerView.m r1, a r2) {
        this(r1);
    }

    public static u a(RecyclerView.m r1) {
        return new a(r1);
    }

    public static u b(RecyclerView.m r1, int r2) {
        if (r2 == 0) goto L10;
        if (r2 != 1) goto L8;
        return c(r1);
    L8:
        throw new IllegalArgumentException("invalid orientation");
    L10:
        return a(r1);
    }

    public static u c(RecyclerView.m r1) {
        return new b(r1);
    }

    public abstract int d(View r1);

    public abstract int e(View r1);

    public abstract int f(View r1);

    public abstract int g(View r1);

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public RecyclerView.m k() {
        return this.a;
    }

    public abstract int l();

    public abstract int m();

    public abstract int n();

    public abstract int o();

    public int p() {
        if (Integer.MIN_VALUE != this.b) goto L6;
        return 0;
    L6:
        return o() - this.b;
    }

    public abstract int q(View r1);

    public abstract int r(View r1);

    public abstract void s(int r1);

    public void t() {
        this.b = o();
    }
}
