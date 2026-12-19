package com.yy.hiyo.gamelist.home.adapter.module.horizon;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p;
import androidx.recyclerview.widget.u;
import androidx.recyclerview.widget.z;
import com.yy.base.utils.e0;

/* JADX INFO: loaded from: classes8.dex */
public class g extends z {
    private RecyclerView d;

    @Nullable
    private u e;

    @Nullable
    private u f;

    class a extends p {
        final /* synthetic */ g a;

        a(g r1, Context r2) {
            this.a = r1;
            super(r2);
        }

        @Override // androidx.recyclerview.widget.p
        protected float calculateSpeedPerPixel(DisplayMetrics r2) {
            return 100.0f / r2.densityDpi;
        }

        @Override // androidx.recyclerview.widget.p
        protected int calculateTimeForScrolling(int r2) {
            return Math.min(100, super.calculateTimeForScrolling(r2));
        }

        @Override // androidx.recyclerview.widget.p, androidx.recyclerview.widget.RecyclerView.w
        protected void onTargetFound(View r3, RecyclerView.x r4, RecyclerView.w.a r5) {
            g r6 = this.a;
            int[] r7 = r6.c(g.m(r6).getLayoutManager(), r3);
            int r8 = r7[0];
            int r9 = r7[1];
            int r0 = calculateTimeForDeceleration(Math.max(Math.abs(r8), Math.abs(r9)));
            if (r0 <= 0) goto L6;
            r5.d(r8, r9, r0, this.mDecelerateInterpolator);
            return;
        }
    }

    public g() {
    }

    static /* synthetic */ RecyclerView m(g r0) {
        return r0.d;
    }

    private int n(@NonNull RecyclerView.m r1, @NonNull View r2, u r3) {
        if (e0.i() == false) goto L5;
        int r4 = r3.d(r2);
        int r5 = r3.i();
    L7:
        return r4 - r5;
    L5:
        r4 = r3.g(r2);
        r5 = r3.n();
        goto L7
    }

    @Nullable
    private View o(RecyclerView.m r9, u r10) {
        int r0 = r9.getChildCount();
        View r1 = null;
        if (r0 != 0) goto L5;
        return null;
    L5:
        int r2 = r10.n() + (r10.o() / 2);
        int r3 = Integer.MAX_VALUE;
        int r4 = 0;
    L6:
        if (r4 >= r0) goto L11;
        View r5 = r9.getChildAt(r4);
        int r6 = Math.abs((r10.g(r5) + (r10.e(r5) / 2)) - r2);
        if (r6 >= r3) goto L10;
        r1 = r5;
        r3 = r6;
    L10:
        r4 = r4 + 1;
        goto L6
    L11:
        return r1;
    }

    @NonNull
    private u p(@NonNull RecyclerView.m r2) {
        u r0 = this.f;
        if (r0 != null) goto L5;
    L6:
        this.f = u.a(r2);
    L8:
        return this.f;
    L5:
        if (r0.k() == r2) goto L8;
        goto L6
    }

    @Nullable
    private u q(RecyclerView.m r2) {
        if (r2.canScrollVertically() == false) goto L7;
        return r(r2);
    L7:
        if (r2.canScrollHorizontally() == true) goto L9;
        return null;
    L9:
        return p(r2);
    }

    @NonNull
    private u r(@NonNull RecyclerView.m r2) {
        u r0 = this.e;
        if (r0 != null) goto L5;
    L6:
        this.e = u.c(r2);
    L8:
        return this.e;
    L5:
        if (r0.k() == r2) goto L8;
        goto L6
    }

    private boolean s(RecyclerView.m r3, int r4, int r5) {
        if (r3.canScrollHorizontally() == false) goto L8;
        if (r4 > 0) goto L12;
        return false;
    L12:
        return true;
    L8:
        if (r5 > 0) goto L13;
        return false;
    L13:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean t(RecyclerView.m r5) {
        int r0 = r5.getItemCount();
        if ((r5 instanceof RecyclerView.w.b) == false) goto L12;
        PointF r6 = ((RecyclerView.w.b) r5).computeScrollVectorForPosition(r0 - 1);
        if (r6 != null) goto L7;
        return false;
    L7:
        if (r6.x >= 0.0f) goto L9;
    L10:
        return true;
    L9:
        if (r6.y < 0.0f) goto L10;
        return false;
    L12:
        return false;
    }

    @Override // androidx.recyclerview.widget.z
    public void b(@Nullable RecyclerView r1) throws IllegalStateException {
        super.b(r1);
        this.d = r1;
    }

    @Override // androidx.recyclerview.widget.z
    @Nullable
    public int[] c(@NonNull RecyclerView.m r5, @NonNull View r6) {
        int[] r0 = new int[2];
        if (r5.canScrollHorizontally() == false) goto L5;
        r0[0] = n(r5, r6, p(r5));
    L7:
        if (r5.canScrollVertically() == false) goto L9;
        r0[1] = n(r5, r6, r(r5));
    L10:
        return r0;
    L9:
        r0[1] = 0;
        goto L10
    L5:
        r0[0] = 0;
        goto L7
    }

    @Override // androidx.recyclerview.widget.z
    protected p f(RecyclerView.m r2) {
        if ((r2 instanceof RecyclerView.w.b) == true) goto L7;
        return null;
    L7:
        return new a(this, this.d.getContext());
    }

    @Override // androidx.recyclerview.widget.z
    @Nullable
    public View h(RecyclerView.m r2) {
        if (r2.canScrollVertically() == false) goto L8;
        u r0 = r(r2);
    L6:
        return o(r2, r0);
    L8:
        if (r2.canScrollHorizontally() == false) goto L10;
        r0 = p(r2);
        goto L6
    L10:
        return null;
    }

    @Override // androidx.recyclerview.widget.z
    public int i(RecyclerView.m r12, int r13, int r14) {
        int r0 = r12.getItemCount();
        if (r0 != 0) goto L5;
        return -1;
    L5:
        u r2 = q(r12);
        if (r2 != null) goto L8;
        return -1;
    L8:
        int r3 = Integer.MIN_VALUE;
        int r4 = Integer.MAX_VALUE;
        int r5 = r12.getChildCount();
        int r6 = 0;
        View r7 = null;
        View r8 = null;
    L9:
        if (r6 >= r5) goto L21;
        View r9 = r12.getChildAt(r6);
        if (r9 == null) goto L20;
        int r10 = n(r12, r9, r2);
        if (r10 > 0) goto L17;
        if (r10 <= r3) goto L17;
        r8 = r9;
        r3 = r10;
    L17:
        if (r10 < 0) goto L20;
        if (r10 >= r4) goto L20;
        r7 = r9;
        r4 = r10;
    L20:
        r6 = r6 + 1;
        goto L9
    L21:
        boolean r15 = s(r12, r13, r14);
        if (r15 == false) goto L26;
        if (r7 == null) goto L26;
        return r12.getPosition(r7);
    L26:
        if (r15 == true) goto L30;
        if (r8 == null) goto L30;
        return r12.getPosition(r8);
    L30:
        if (r15 == false) goto L32;
        r7 = r8;
    L32:
        if (r7 != null) goto L34;
        return -1;
    L34:
        int r16 = r12.getPosition(r7);
        if (t(r12) != r15) goto L37;
        int r17 = -1;
    L38:
        int r18 = r16 + r17;
        if (r18 < 0) goto L43;
        if (r18 >= r0) goto L43;
        return r18;
    L43:
        return -1;
    L37:
        r17 = 1;
        goto L38
    }
}
