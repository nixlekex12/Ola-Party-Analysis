package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class q extends z {

    @Nullable
    private u d;

    @Nullable
    private u e;

    public q() {
    }

    private float m(RecyclerView.m r11, u r12) {
        int r0 = r11.getChildCount();
        if (r0 != 0) goto L5;
        return 1.0f;
    L5:
        int r2 = 0;
        View r3 = null;
        View r4 = null;
        int r5 = Integer.MAX_VALUE;
        int r6 = Integer.MIN_VALUE;
    L6:
        if (r2 >= r0) goto L15;
        View r7 = r11.getChildAt(r2);
        int r8 = r11.getPosition(r7);
        if (r8 == (-1)) goto L14;
        if (r8 >= r5) goto L12;
        r3 = r7;
        r5 = r8;
    L12:
        if (r8 <= r6) goto L14;
        r4 = r7;
        r6 = r8;
    L14:
        r2 = r2 + 1;
        goto L6
    L15:
        if (r3 == null) goto L23;
        if (r4 == null) goto L23;
        int r13 = Math.max(r12.d(r3), r12.d(r4)) - Math.min(r12.g(r3), r12.g(r4));
        if (r13 != 0) goto L22;
        return 1.0f;
    L22:
        return (r13 * 1.0f) / ((r6 - r5) + 1);
    L23:
        return 1.0f;
    }

    private int n(@NonNull View r2, u r3) {
        return (r3.g(r2) + (r3.e(r2) / 2)) - (r3.n() + (r3.o() / 2));
    }

    private int o(RecyclerView.m r3, u r4, int r5, int r6) {
        int[] r7 = d(r5, r6);
        float r8 = m(r3, r4);
        if (r8 > 0.0f) goto L6;
        return 0;
    L6:
        if (Math.abs(r7[0]) <= Math.abs(r7[1])) goto L8;
        int r9 = r7[0];
    L10:
        return Math.round(r9 / r8);
    L8:
        r9 = r7[1];
        goto L10
    }

    @Nullable
    private View p(RecyclerView.m r9, u r10) {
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
    private u q(@NonNull RecyclerView.m r2) {
        u r0 = this.e;
        if (r0 != null) goto L5;
    L6:
        this.e = u.a(r2);
    L8:
        return this.e;
    L5:
        if (r0.a == r2) goto L8;
        goto L6
    }

    @NonNull
    private u r(@NonNull RecyclerView.m r2) {
        u r0 = this.d;
        if (r0 != null) goto L5;
    L6:
        this.d = u.c(r2);
    L8:
        return this.d;
    L5:
        if (r0.a == r2) goto L8;
        goto L6
    }

    @Override // androidx.recyclerview.widget.z
    public int[] c(@NonNull RecyclerView.m r5, @NonNull View r6) {
        int[] r0 = new int[2];
        if (r5.canScrollHorizontally() == false) goto L5;
        r0[0] = n(r6, q(r5));
    L7:
        if (r5.canScrollVertically() == false) goto L9;
        r0[1] = n(r6, r(r5));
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
    public View h(RecyclerView.m r2) {
        if (r2.canScrollVertically() == false) goto L8;
        u r0 = r(r2);
    L6:
        return p(r2, r0);
    L8:
        if (r2.canScrollHorizontally() == false) goto L10;
        r0 = q(r2);
        goto L6
    L10:
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.z
    public int i(RecyclerView.m r9, int r10, int r11) {
        if ((r9 instanceof RecyclerView.w.b) == true) goto L5;
        return -1;
    L5:
        int r0 = r9.getItemCount();
        if (r0 != 0) goto L8;
        return -1;
    L8:
        View r2 = h(r9);
        if (r2 != null) goto L11;
        return -1;
    L11:
        int r3 = r9.getPosition(r2);
        if (r3 != (-1)) goto L14;
        return -1;
    L14:
        int r4 = r0 - 1;
        PointF r5 = ((RecyclerView.w.b) r9).computeScrollVectorForPosition(r4);
        if (r5 != null) goto L17;
        return -1;
    L17:
        int r7 = 0;
        if (r9.canScrollHorizontally() == false) goto L22;
        int r12 = o(r9, q(r9), r10, 0);
        if (r5.x >= 0.0f) goto L24;
        r12 = -r12;
    L24:
        if (r9.canScrollVertically() == false) goto L28;
        int r13 = o(r9, r(r9), 0, r11);
        if (r5.y >= 0.0f) goto L30;
        r13 = -r13;
    L30:
        if (r9.canScrollVertically() == false) goto L32;
        r12 = r13;
    L32:
        if (r12 != 0) goto L34;
        return -1;
    L34:
        int r6 = r3 + r12;
        if (r6 < 0) goto L38;
        r7 = r6;
    L38:
        if (r7 < r0) goto L41;
        return r4;
    L41:
        return r7;
    L28:
        r13 = 0;
        goto L30
    L22:
        r12 = 0;
        goto L24
    }
}
