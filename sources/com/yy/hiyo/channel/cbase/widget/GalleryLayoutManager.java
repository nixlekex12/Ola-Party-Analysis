package com.yy.hiyo.channel.cbase.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.u;
import com.yy.base.logger.m;

/* JADX INFO: loaded from: classes6.dex */
public class GalleryLayoutManager extends RecyclerView.m implements RecyclerView.w.b {
    private int a;
    private int b;
    private int c;
    int d;
    View f;
    private f g;
    private q h;
    private c i;
    private boolean j;
    private int k;
    private u l;
    private u m;
    private d n;
    private e o;
    RecyclerView p;

    public static class LayoutParams extends RecyclerView.LayoutParams {
        public LayoutParams(int r1, int r2) {
            super(r1, r2);
        }

        public LayoutParams(Context r1, AttributeSet r2) {
            super(r1, r2);
        }

        public LayoutParams(ViewGroup.LayoutParams r1) {
            super(r1);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams r1) {
            super(r1);
        }
    }

    class a extends RecyclerView.o {
        final /* synthetic */ GalleryLayoutManager a;

        a(GalleryLayoutManager r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public boolean a(int r1, int r2) {
            return false;
        }
    }

    private class b extends p {
        final /* synthetic */ GalleryLayoutManager a;

        public b(GalleryLayoutManager r1, Context r2) {
            this.a = r1;
            super(r2);
        }

        public int a(View r5) {
            RecyclerView.m r0 = getLayoutManager();
            if (r0 != null) goto L5;
            return 0;
        L5:
            if (r0.canScrollHorizontally() == false) goto L11;
            RecyclerView.LayoutParams r1 = (RecyclerView.LayoutParams) r5.getLayoutParams();
            int r2 = r0.getDecoratedLeft(r5) - ((ViewGroup.MarginLayoutParams) r1).leftMargin;
            int r6 = r0.getDecoratedRight(r5) + ((ViewGroup.MarginLayoutParams) r1).rightMargin;
            return ((int) (((r0.getWidth() - r0.getPaddingRight()) - r0.getPaddingLeft()) / 2.0f)) - (r2 + ((int) ((r6 - r2) / 2.0f)));
        L11:
            return 0;
        }

        public int b(View r5) {
            RecyclerView.m r0 = getLayoutManager();
            if (r0 != null) goto L5;
            return 0;
        L5:
            if (r0.canScrollVertically() == false) goto L11;
            RecyclerView.LayoutParams r1 = (RecyclerView.LayoutParams) r5.getLayoutParams();
            int r2 = r0.getDecoratedTop(r5) - ((ViewGroup.MarginLayoutParams) r1).topMargin;
            int r6 = r0.getDecoratedBottom(r5) + ((ViewGroup.MarginLayoutParams) r1).bottomMargin;
            return ((int) (((r0.getHeight() - r0.getPaddingBottom()) - r0.getPaddingTop()) / 2.0f)) - (r2 + ((int) ((r6 - r2) / 2.0f)));
        L11:
            return 0;
        }

        @Override // androidx.recyclerview.widget.p, androidx.recyclerview.widget.RecyclerView.w
        protected void onTargetFound(View r3, RecyclerView.x r4, RecyclerView.w.a r5) {
            int r6 = a(r3);
            int r7 = b(r3);
            int r0 = calculateTimeForDeceleration((int) Math.sqrt((r6 * r6) + (r7 * r7)));
            if (r0 <= 0) goto L6;
            r5.d(-r6, -r7, r0, this.mDecelerateInterpolator);
            return;
        }
    }

    private class c extends RecyclerView.q {
        int a;
        boolean b;
        final /* synthetic */ GalleryLayoutManager c;

        private c(GalleryLayoutManager r1) {
            this.c = r1;
        }

        /* synthetic */ c(GalleryLayoutManager r1, a r2) {
            this(r1);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(RecyclerView r5, int r6) {
            super.onScrollStateChanged(r5, r6);
            this.a = r6;
            if (r6 != 0) goto L23;
            View r7 = GalleryLayoutManager.a(this.c).h(r5.getLayoutManager());
            if (r7 == null) goto L21;
            int r1 = r5.getLayoutManager().getPosition(r7);
            GalleryLayoutManager r2 = this.c;
            if (r1 == r2.d) goto L15;
            View r3 = r2.f;
            if (r3 == null) goto L11;
            r3.setSelected(false);
        L11:
            this.c.f = r7;
            r7.setSelected(true);
            GalleryLayoutManager r0 = this.c;
            r0.d = r1;
            if (GalleryLayoutManager.c(r0) == null) goto L24;
        L13:
            GalleryLayoutManager.c(this.c).a(r5, r7, this.c.d);
            return;
        L24:
            return;
        L15:
            if (GalleryLayoutManager.b(r2) == false) goto L17;
            return;
        L17:
            if (GalleryLayoutManager.c(this.c) != null) goto L19;
            return;
        L19:
            if (this.b == false) goto L28;
            this.b = false;
            goto L13
        L28:
            return;
        L21:
            m.d("GalleryLayoutManager", "onScrollStateChanged: snap null", new Object[0]);
            return;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(RecyclerView r3, int r4, int r5) {
            super.onScrolled(r3, r4, r5);
            View r6 = GalleryLayoutManager.a(this.c).h(r3.getLayoutManager());
            if (r6 == null) goto L19;
            int r7 = r3.getLayoutManager().getPosition(r6);
            GalleryLayoutManager r0 = this.c;
            if (r7 == r0.d) goto L20;
            View r1 = r0.f;
            if (r1 == null) goto L9;
            r1.setSelected(false);
        L9:
            this.c.f = r6;
            r6.setSelected(true);
            GalleryLayoutManager r2 = this.c;
            r2.d = r7;
            if (GalleryLayoutManager.b(r2) == true) goto L16;
            if (this.a == 0) goto L16;
            this.b = true;
            return;
        L16:
            if (GalleryLayoutManager.c(this.c) == null) goto L21;
            GalleryLayoutManager.c(this.c).a(r3, r6, this.c.d);
            return;
        L21:
            return;
        L20:
            return;
        }
    }

    public interface d {
        void a(GalleryLayoutManager r1, View r2, float r3);
    }

    public interface e {
        void a(RecyclerView r1, View r2, int r3);
    }

    class f {
        SparseArray<Rect> a;
        int b;
        final /* synthetic */ GalleryLayoutManager c;

        public f(GalleryLayoutManager r1) {
            this.c = r1;
            this.a = new SparseArray();
            this.b = 0;
        }
    }

    public GalleryLayoutManager(int r3) {
        this.d = -1;
        this.h = new q();
        this.i = new c(this, null);
        this.j = false;
        this.k = r3;
    }

    static /* synthetic */ q a(GalleryLayoutManager r0) {
        return r0.h;
    }

    static /* synthetic */ boolean b(GalleryLayoutManager r0) {
        return r0.j;
    }

    static /* synthetic */ e c(GalleryLayoutManager r0) {
        return r0.o;
    }

    private int e(View r4, float r5) {
        u r0 = t();
        int r1 = ((r0.i() - r0.n()) / 2) + r0.n();
        if (this.k != 0) goto L7;
        float r2 = (r4.getWidth() / 2) - r5;
        int r6 = r4.getLeft();
    L6:
        return (int) ((r2 + r6) - r1);
    L7:
        r2 = (r4.getHeight() / 2) - r5;
        r6 = r4.getTop();
        goto L6
    }

    private int f(int r3) {
        if (getChildCount() != 0) goto L6;
        return -1;
    L6:
        if (r3 < this.a) goto L10;
        return 1;
    L10:
        return -1;
    }

    private float g(View r3, float r4) {
        int r5 = e(r3, r4);
        if (this.k != 0) goto L5;
        int r6 = r3.getWidth();
    L7:
        return Math.max(-1.0f, Math.min(1.0f, (r5 * 1.0f) / r6));
    L5:
        r6 = r3.getHeight();
        goto L7
    }

    private void h(RecyclerView.s r10, int r11, int r12, int r13) {
        Rect r0 = new Rect();
        int r1 = s();
    L4:
        if (r11 >= getItemCount()) goto L11;
        if (r12 >= r13) goto L16;
        View r4 = r10.o(r11);
        addView(r4);
        measureChildWithMargins(r4, 0, 0);
        int r2 = getDecoratedMeasuredWidth(r4);
        int r3 = getDecoratedMeasuredHeight(r4);
        int r5 = (int) (getPaddingLeft() + ((r1 - r2) / 2.0f));
        r0.set(r5, r12, r2 + r5, r3 + r12);
        layoutDecorated(r4, r0.left, r0.top, r0.right, r0.bottom);
        r12 = r0.bottom;
        this.b = r11;
        if (u().a.get(r11) != null) goto L9;
        u().a.put(r11, r0);
    L10:
        r11 = r11 + 1;
        goto L4
    L9:
        u().a.get(r11).set(r0);
        goto L10
    L16:
        return;
    }

    private void i(RecyclerView.s r3, RecyclerView.x r4, int r5) {
        if (getItemCount() != 0) goto L6;
        return;
    L6:
        if (this.k != 0) goto L8;
        m(r3, r4, r5);
    L10:
        if (this.n == null) goto L15;
        int r6 = 0;
    L13:
        if (r6 >= getChildCount()) goto L17;
        View r7 = getChildAt(r6);
        this.n.a(this, r7, g(r7, r5));
        r6 = r6 + 1;
        goto L13
    L17:
        return;
    L15:
        return;
    L8:
        n(r3, r4, r5);
        goto L10
    }

    private void j(RecyclerView.s r9, int r10, int r11, int r12) {
        Rect r0 = new Rect();
        int r1 = v();
    L3:
        if (r10 < 0) goto L10;
        if (r11 <= r12) goto L15;
        View r3 = r9.o(r10);
        addView(r3, 0);
        measureChildWithMargins(r3, 0, 0);
        int r2 = getDecoratedMeasuredWidth(r3);
        int r4 = getDecoratedMeasuredHeight(r3);
        int r5 = (int) (getPaddingTop() + ((r1 - r4) / 2.0f));
        r0.set(r11 - r2, r5, r11, r4 + r5);
        layoutDecorated(r3, r0.left, r0.top, r0.right, r0.bottom);
        r11 = r0.left;
        this.a = r10;
        if (u().a.get(r10) != null) goto L8;
        u().a.put(r10, r0);
    L9:
        r10 = r10 - 1;
        goto L3
    L8:
        u().a.get(r10).set(r0);
        goto L9
    L15:
        return;
    }

    private void k(RecyclerView.s r10, int r11, int r12, int r13) {
        Rect r0 = new Rect();
        int r1 = v();
    L4:
        if (r11 >= getItemCount()) goto L11;
        if (r12 >= r13) goto L16;
        View r4 = r10.o(r11);
        addView(r4);
        measureChildWithMargins(r4, 0, 0);
        int r2 = getDecoratedMeasuredWidth(r4);
        int r3 = getDecoratedMeasuredHeight(r4);
        int r5 = (int) (getPaddingTop() + ((r1 - r3) / 2.0f));
        r0.set(r12, r5, r2 + r12, r3 + r5);
        layoutDecorated(r4, r0.left, r0.top, r0.right, r0.bottom);
        r12 = r0.right;
        this.b = r11;
        if (u().a.get(r11) != null) goto L9;
        u().a.put(r11, r0);
    L10:
        r11 = r11 + 1;
        goto L4
    L9:
        u().a.get(r11).set(r0);
        goto L10
    L16:
        return;
    }

    private void l(RecyclerView.s r9, int r10, int r11, int r12) {
        Rect r0 = new Rect();
        int r1 = s();
    L3:
        if (r10 < 0) goto L10;
        if (r11 <= r12) goto L15;
        View r3 = r9.o(r10);
        addView(r3, 0);
        measureChildWithMargins(r3, 0, 0);
        int r2 = getDecoratedMeasuredWidth(r3);
        int r4 = getDecoratedMeasuredHeight(r3);
        int r5 = (int) (getPaddingLeft() + ((r1 - r2) / 2.0f));
        r0.set(r5, r11 - r4, r2 + r5, r11);
        layoutDecorated(r3, r0.left, r0.top, r0.right, r0.bottom);
        r11 = r0.top;
        this.a = r10;
        if (u().a.get(r10) != null) goto L8;
        u().a.put(r10, r0);
    L9:
        r10 = r10 - 1;
        goto L3
    L8:
        u().a.get(r10).set(r0);
        goto L9
    L15:
        return;
    }

    private void m(RecyclerView.s r18, RecyclerView.x r19, int r20) {
        int r8 = t().n();
        int r9 = t().i();
        if (getChildCount() <= 0) goto L17;
        if (r20 < 0) goto L11;
        int r0 = 0;
        int r1 = 0;
    L7:
        if (r0 >= getChildCount()) goto L17;
        View r2 = getChildAt(r0 + r1);
        if ((getDecoratedRight(r2) - r20) >= r8) goto L17;
        removeAndRecycleView(r2, r18);
        this.a++;
        r1 = r1 - 1;
        r0 = r0 + 1;
        goto L7
    L11:
        int r3 = getChildCount() - 1;
    L12:
        if (r3 < 0) goto L17;
        View r4 = getChildAt(r3);
        if ((getDecoratedLeft(r4) - r20) <= r9) goto L16;
        removeAndRecycleView(r4, r18);
        this.b--;
    L16:
        r3 = r3 - 1;
    L17:
        int r5 = this.a;
        int r11 = v();
        int r13 = -1;
        int r6 = getChildCount();
        if (r20 < 0) goto L35;
        if (r6 == 0) goto L21;
        View r7 = getChildAt(getChildCount() - 1);
        int r10 = getPosition(r7) + 1;
        int r12 = getDecoratedRight(r7);
        int r14 = r10;
    L22:
        int r15 = r14;
    L24:
        if (r15 >= getItemCount()) goto L45;
        if (r12 >= (r9 + r20)) goto L60;
        Rect r16 = u().a.get(r15);
        View r17 = r18.o(r15);
        addView(r17);
        if (r16 != null) goto L30;
        r16 = new Rect();
        u().a.put(r15, r16);
    L30:
        Rect r110 = r16;
        measureChildWithMargins(r17, 0, 0);
        int r21 = getDecoratedMeasuredWidth(r17);
        int r22 = getDecoratedMeasuredHeight(r17);
        int r23 = (int) (getPaddingTop() + ((r11 - r22) / 2.0f));
        if (r12 != (-1)) goto L34;
        if (r14 != 0) goto L34;
        r12 = (int) (getPaddingLeft() + ((s() - r21) / 2.0f));
    L34:
        r110.set(r12, r23, r21 + r12, r22 + r23);
        layoutDecorated(r17, r110.left, r110.top, r110.right, r110.bottom);
        r12 = r110.right;
        this.b = r15;
        r15 = r15 + 1;
        goto L24
    L60:
        return;
    L45:
        return;
    L21:
        r14 = r5;
        r12 = -1;
        goto L22
    L35:
        if (r6 <= 0) goto L37;
        View r24 = getChildAt(0);
        int r25 = getPosition(r24) - 1;
        r13 = getDecoratedLeft(r24);
        r5 = r25;
    L37:
        int r26 = r5;
    L38:
        if (r26 < 0) goto L61;
        if (r13 <= (r8 + r20)) goto L62;
        Rect r27 = u().a.get(r26);
        View r28 = r18.o(r26);
        addView(r28, 0);
        if (r27 != null) goto L44;
        r27 = new Rect();
        u().a.put(r26, r27);
    L44:
        Rect r111 = r27;
        measureChildWithMargins(r28, 0, 0);
        int r29 = getDecoratedMeasuredWidth(r28);
        int r30 = getDecoratedMeasuredHeight(r28);
        int r31 = (int) (getPaddingTop() + ((r11 - r30) / 2.0f));
        r111.set(r13 - r29, r31, r13, r30 + r31);
        layoutDecorated(r28, r111.left, r111.top, r111.right, r111.bottom);
        r13 = r111.left;
        this.a = r26;
        r26 = r26 - 1;
        goto L38
    L62:
        return;
    }

    private void n(RecyclerView.s r18, RecyclerView.x r19, int r20) {
        int r8 = t().n();
        int r9 = t().i();
        if (getChildCount() <= 0) goto L16;
        if (r20 < 0) goto L11;
        int r0 = 0;
        int r1 = 0;
    L7:
        if (r0 >= getChildCount()) goto L16;
        View r2 = getChildAt(r0 + r1);
        if ((getDecoratedBottom(r2) - r20) >= r8) goto L16;
        removeAndRecycleView(r2, r18);
        this.a++;
        r1 = r1 - 1;
        r0 = r0 + 1;
        goto L7
    L11:
        int r3 = getChildCount() - 1;
    L12:
        if (r3 < 0) goto L16;
        View r4 = getChildAt(r3);
        if ((getDecoratedTop(r4) - r20) <= r9) goto L16;
        removeAndRecycleView(r4, r18);
        this.b--;
        r3 = r3 - 1;
    L16:
        int r5 = this.a;
        int r11 = s();
        int r13 = -1;
        int r6 = getChildCount();
        if (r20 < 0) goto L34;
        if (r6 == 0) goto L20;
        View r7 = getChildAt(getChildCount() - 1);
        int r10 = getPosition(r7) + 1;
        int r12 = getDecoratedBottom(r7);
        int r14 = r10;
    L21:
        int r15 = r14;
    L23:
        if (r15 >= getItemCount()) goto L44;
        if (r12 >= (r9 + r20)) goto L58;
        Rect r16 = u().a.get(r15);
        View r17 = r18.o(r15);
        addView(r17);
        if (r16 != null) goto L29;
        r16 = new Rect();
        u().a.put(r15, r16);
    L29:
        Rect r110 = r16;
        measureChildWithMargins(r17, 0, 0);
        int r21 = getDecoratedMeasuredWidth(r17);
        int r22 = getDecoratedMeasuredHeight(r17);
        int r23 = (int) (getPaddingLeft() + ((r11 - r21) / 2.0f));
        if (r12 != (-1)) goto L33;
        if (r14 != 0) goto L33;
        r12 = (int) (getPaddingTop() + ((v() - r22) / 2.0f));
    L33:
        r110.set(r23, r12, r21 + r23, r22 + r12);
        layoutDecorated(r17, r110.left, r110.top, r110.right, r110.bottom);
        r12 = r110.bottom;
        this.b = r15;
        r15 = r15 + 1;
        goto L23
    L58:
        return;
    L44:
        return;
    L20:
        r14 = r5;
        r12 = -1;
        goto L21
    L34:
        if (r6 <= 0) goto L36;
        View r24 = getChildAt(0);
        int r25 = getPosition(r24) - 1;
        r13 = getDecoratedTop(r24);
        r5 = r25;
    L36:
        int r26 = r5;
    L37:
        if (r26 < 0) goto L59;
        if (r13 <= (r8 + r20)) goto L60;
        Rect r27 = u().a.get(r26);
        View r28 = r18.o(r26);
        addView(r28, 0);
        if (r27 != null) goto L43;
        r27 = new Rect();
        u().a.put(r26, r27);
    L43:
        Rect r111 = r27;
        measureChildWithMargins(r28, 0, 0);
        int r29 = getDecoratedMeasuredWidth(r28);
        int r30 = getDecoratedMeasuredHeight(r28);
        int r31 = (int) (getPaddingLeft() + ((r11 - r29) / 2.0f));
        r111.set(r31, r13 - r30, r29 + r31, r13);
        layoutDecorated(r28, r111.left, r111.top, r111.right, r111.bottom);
        r13 = r111.top;
        this.a = r26;
        r26 = r26 - 1;
        goto L37
    L60:
        return;
    }

    private void o(RecyclerView.s r4, RecyclerView.x r5, int r6) {
        if (this.k != 0) goto L5;
        p(r4, r5);
    L7:
        if (this.n == null) goto L12;
        int r7 = 0;
    L10:
        if (r7 >= getChildCount()) goto L12;
        View r0 = getChildAt(r7);
        this.n.a(this, r0, g(r0, r6));
        r7 = r7 + 1;
    L12:
        this.i.onScrolled(this.p, 0, 0);
        return;
    L5:
        q(r4, r5);
        goto L7
    }

    private void p(RecyclerView.s r12, RecyclerView.x r13) {
        detachAndScrapAttachedViews(r12);
        int r14 = t().n();
        int r0 = t().i();
        int r1 = this.c;
        Rect r2 = new Rect();
        int r3 = v();
        View r4 = r12.o(this.c);
        addView(r4, 0);
        measureChildWithMargins(r4, 0, 0);
        int r5 = getDecoratedMeasuredWidth(r4);
        int r6 = getDecoratedMeasuredHeight(r4);
        int r7 = (int) (getPaddingTop() + ((r3 - r6) / 2.0f));
        int r8 = (int) (getPaddingLeft() + ((s() - r5) / 2.0f));
        r2.set(r8, r7, r5 + r8, r6 + r7);
        layoutDecorated(r4, r2.left, r2.top, r2.right, r2.bottom);
        if (u().a.get(r1) != null) goto L5;
        u().a.put(r1, r2);
    L6:
        this.b = r1;
        this.a = r1;
        int r9 = getDecoratedLeft(r4);
        int r10 = getDecoratedRight(r4);
        j(r12, this.c - 1, r9, r14);
        k(r12, this.c + 1, r10, r0);
        return;
    L5:
        u().a.get(r1).set(r2);
        goto L6
    }

    private void q(RecyclerView.s r12, RecyclerView.x r13) {
        detachAndScrapAttachedViews(r12);
        int r14 = t().n();
        int r0 = t().i();
        int r1 = this.c;
        Rect r2 = new Rect();
        int r3 = s();
        View r4 = r12.o(this.c);
        addView(r4, 0);
        measureChildWithMargins(r4, 0, 0);
        int r5 = getDecoratedMeasuredWidth(r4);
        int r6 = getDecoratedMeasuredHeight(r4);
        int r7 = (int) (getPaddingLeft() + ((r3 - r5) / 2.0f));
        int r8 = (int) (getPaddingTop() + ((v() - r6) / 2.0f));
        r2.set(r7, r8, r5 + r7, r6 + r8);
        layoutDecorated(r4, r2.left, r2.top, r2.right, r2.bottom);
        if (u().a.get(r1) != null) goto L5;
        u().a.put(r1, r2);
    L6:
        this.b = r1;
        this.a = r1;
        int r9 = getDecoratedTop(r4);
        int r10 = getDecoratedBottom(r4);
        l(r12, this.c - 1, r9, r14);
        h(r12, this.c + 1, r10, r0);
        return;
    L5:
        u().a.get(r1).set(r2);
        goto L6
    }

    private int s() {
        return (getWidth() - getPaddingRight()) - getPaddingLeft();
    }

    private int v() {
        return (getHeight() - getPaddingBottom()) - getPaddingTop();
    }

    private void w() {
        f r0 = this.g;
        if (r0 == null) goto L5;
        r0.a.clear();
    L5:
        int r1 = this.d;
        if (r1 == (-1)) goto L8;
        this.c = r1;
    L8:
        int r2 = Math.min(Math.max(0, this.c), getItemCount() - 1);
        this.c = r2;
        this.a = r2;
        this.b = r2;
        this.d = -1;
        View r3 = this.f;
        if (r3 == null) goto L12;
        r3.setSelected(false);
        this.f = null;
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean canScrollHorizontally() {
        if (this.k != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean canScrollVertically() {
        if (this.k == 1) goto L7;
        return false;
    L7:
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean checkLayoutParams(RecyclerView.LayoutParams r1) {
        return r1 instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.w.b
    public PointF computeScrollVectorForPosition(int r4) {
        int r5 = f(r4);
        PointF r0 = new PointF();
        if (r5 != 0) goto L7;
        return null;
    L7:
        if (this.k != 0) goto L9;
        r0.x = r5;
        r0.y = 0.0f;
    L10:
        return r0;
    L9:
        r0.x = 0.0f;
        r0.y = r5;
        goto L10
    }

    public void d(RecyclerView r2, int r3) {
        if (r2 == null) goto L6;
        this.p = r2;
        this.c = Math.max(0, r3);
        r2.setLayoutManager(this);
        this.h.b(r2);
        r2.addOnScrollListener(this.i);
        r2.setOnFlingListener(new a(this));
        return;
    L6:
        throw new IllegalArgumentException("The attach RecycleView must not null!!");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        if (this.k != 1) goto L7;
        return new LayoutParams(-1, -2);
    L7:
        return new LayoutParams(-2, -1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public RecyclerView.LayoutParams generateLayoutParams(Context r2, AttributeSet r3) {
        return new LayoutParams(r2, r3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r2) {
        if ((r2 instanceof ViewGroup.MarginLayoutParams) == false) goto L7;
        return new LayoutParams((ViewGroup.MarginLayoutParams) r2);
    L7:
        return new LayoutParams(r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onItemsRemoved(RecyclerView r1, int r2, int r3) {
        super.onItemsRemoved(r1, r2, r3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onLayoutChildren(RecyclerView.s r4, RecyclerView.x r5) {
        if (getItemCount() != 0) goto L7;
        w();
        detachAndScrapAttachedViews(r4);
        return;
    L7:
        if (r5.f() == false) goto L10;
        return;
    L10:
        if (r5.c() == 0) goto L15;
        if (r5.b() == true) goto L15;
        return;
    L15:
        if (getChildCount() != 0) goto L17;
    L18:
        w();
    L19:
        this.c = Math.min(Math.max(0, this.c), getItemCount() - 1);
        detachAndScrapAttachedViews(r4);
        o(r4, r5, 0);
        return;
    L17:
        if (r5.b() == false) goto L19;
        goto L18
    }

    public int r() {
        return this.d;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int scrollHorizontallyBy(int r6, RecyclerView.s r7, RecyclerView.x r8) {
        if (getChildCount() == 0) goto L17;
        if (r6 == 0) goto L18;
        int r0 = -r6;
        int r2 = ((t().i() - t().n()) / 2) + t().n();
        if (r6 <= 0) goto L12;
        if (getPosition(getChildAt(getChildCount() - 1)) != (getItemCount() - 1)) goto L15;
        View r1 = getChildAt(getChildCount() - 1);
        int r9 = Math.max(0, Math.min(r6, (((r1.getRight() - r1.getLeft()) / 2) + r1.getLeft()) - r2));
    L14:
        r0 = -r9;
    L15:
        int r3 = -r0;
        u().b = r3;
        i(r7, r8, r3);
        offsetChildrenHorizontal(r0);
        return r3;
    L12:
        if (this.a != 0) goto L15;
        View r4 = getChildAt(0);
        r9 = Math.min(0, Math.max(r6, (((r4.getRight() - r4.getLeft()) / 2) + r4.getLeft()) - r2));
        goto L14
    L18:
        return 0;
    L17:
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int scrollVerticallyBy(int r6, RecyclerView.s r7, RecyclerView.x r8) {
        if (getChildCount() == 0) goto L17;
        if (r6 == 0) goto L18;
        int r0 = -r6;
        int r2 = ((t().i() - t().n()) / 2) + t().n();
        if (r6 <= 0) goto L12;
        if (getPosition(getChildAt(getChildCount() - 1)) != (getItemCount() - 1)) goto L15;
        View r1 = getChildAt(getChildCount() - 1);
        int r9 = Math.max(0, Math.min(r6, (((getDecoratedBottom(r1) - getDecoratedTop(r1)) / 2) + getDecoratedTop(r1)) - r2));
    L14:
        r0 = -r9;
    L15:
        int r3 = -r0;
        u().b = r3;
        i(r7, r8, r3);
        offsetChildrenVertical(r0);
        return r3;
    L12:
        if (this.a != 0) goto L15;
        View r4 = getChildAt(0);
        r9 = Math.min(0, Math.max(r6, (((getDecoratedBottom(r4) - getDecoratedTop(r4)) / 2) + getDecoratedTop(r4)) - r2));
        goto L14
    L18:
        return 0;
    L17:
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void smoothScrollToPosition(RecyclerView r1, RecyclerView.x r2, int r3) {
        b r4 = new b(this, r1.getContext());
        r4.setTargetPosition(r3);
        startSmoothScroll(r4);
    }

    public u t() {
        if (this.k != 0) goto L10;
        if (this.l != null) goto L8;
        this.l = u.a(this);
    L8:
        return this.l;
    L10:
        if (this.m != null) goto L13;
        this.m = u.c(this);
    L13:
        return this.m;
    }

    public f u() {
        if (this.g != null) goto L6;
        this.g = new f(this);
    L6:
        return this.g;
    }

    public void x(d r1) {
        this.n = r1;
    }
}
