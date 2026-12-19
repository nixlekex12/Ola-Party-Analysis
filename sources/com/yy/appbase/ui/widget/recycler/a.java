package com.yy.appbase.ui.widget.recycler;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

/* JADX INFO: loaded from: classes5.dex */
public class a extends RecyclerView.l {
    private int a;
    private int b;
    private int c;
    private int d;

    public a(int r2) {
        this.a = -1;
        this.b = -1;
        this.c = r2;
        this.d = r2 / 2;
    }

    protected int b(RecyclerView r2, int r3) {
        RecyclerView.m r4 = r2.getLayoutManager();
        if ((r4 instanceof GridLayoutManager) == false) goto L7;
        return ((GridLayoutManager) r4).o().getSpanIndex(r3, this.b);
    L7:
        if ((r4 instanceof StaggeredGridLayoutManager) == false) goto L11;
        return r3 % this.b;
    L11:
        if ((r4 instanceof LinearLayoutManager) == false) goto L14;
        return 0;
    L14:
        return -1;
    }

    protected int d(RecyclerView r2, int r3) {
        RecyclerView.m r4 = r2.getLayoutManager();
        if ((r4 instanceof GridLayoutManager) == false) goto L7;
        return ((GridLayoutManager) r4).o().getSpanSize(r3);
    L7:
        if ((r4 instanceof StaggeredGridLayoutManager) == false) goto L10;
        return 1;
    L10:
        if ((r4 instanceof LinearLayoutManager) == false) goto L12;
        return 1;
    L12:
        return -1;
    }

    protected int e(RecyclerView r2) {
        RecyclerView.m r3 = r2.getLayoutManager();
        if ((r3 instanceof LinearLayoutManager) == false) goto L7;
        return ((LinearLayoutManager) r3).getOrientation();
    L7:
        if ((r3 instanceof GridLayoutManager) == false) goto L11;
        return ((GridLayoutManager) r3).getOrientation();
    L11:
        if ((r3 instanceof StaggeredGridLayoutManager) == true) goto L13;
        return 1;
    L13:
        return ((StaggeredGridLayoutManager) r3).getOrientation();
    }

    protected int f(RecyclerView r2) {
        RecyclerView.m r3 = r2.getLayoutManager();
        if ((r3 instanceof GridLayoutManager) == false) goto L7;
        return ((GridLayoutManager) r3).k();
    L7:
        if ((r3 instanceof StaggeredGridLayoutManager) == false) goto L11;
        return ((StaggeredGridLayoutManager) r3).E();
    L11:
        if ((r3 instanceof LinearLayoutManager) == false) goto L14;
        return 1;
    L14:
        return -1;
    }

    protected boolean g(RecyclerView r10, int r11, int r12, int r13, int r14) {
        if (this.a != 1) goto L11;
        if (r12 < (r11 - this.b)) goto L7;
        boolean r4 = true;
    L9:
        return i(r4, r10, r11, r12, r14);
    L7:
        r4 = false;
        goto L9
    L11:
        if ((r14 + r13) != this.b) goto L14;
        return true;
    L14:
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(Rect r8, View r9, RecyclerView r10, RecyclerView.x r11) {
        super.getItemOffsets(r8, r9, r10, r11);
        if (this.a != (-1)) goto L6;
        this.a = e(r10);
    L6:
        if (this.b != (-1)) goto L8;
        this.b = f(r10);
    L8:
        int r3 = r10.getLayoutManager().getItemCount();
        int r4 = r10.getChildAdapterPosition(r9);
        int r5 = d(r10, r4);
        int r6 = b(r10, r4);
        int r12 = this.b;
        if (r12 >= 1) goto L11;
        return;
    L11:
        if (r5 != r12) goto L13;
        return;
    L13:
        m(r8, r10, r3, r4, r5, r6);
    }

    protected boolean h(boolean r4, RecyclerView r5, int r6) {
        int r1 = 0;
        if (r4 == false) goto L6;
    L4:
        if (r6 < 0) goto L6;
        r1 = r1 + d(r5, r6);
        r6 = r6 - 1;
    L6:
        if (r4 == true) goto L8;
        return false;
    L8:
        if (r1 > this.b) goto L13;
        return true;
    L13:
        return false;
    }

    protected boolean i(boolean r4, RecyclerView r5, int r6, int r7, int r8) {
        int r1 = 0;
        if (r4 == false) goto L6;
    L4:
        if (r7 >= r6) goto L6;
        r1 = r1 + d(r5, r7);
        r7 = r7 + 1;
    L6:
        if (r4 == true) goto L8;
        return false;
    L8:
        if (r1 > (this.b - r8)) goto L13;
        return true;
    L13:
        return false;
    }

    protected boolean j(RecyclerView r2, int r3, int r4, int r5, int r6) {
        if (this.a != 1) goto L7;
        if (r6 != 0) goto L16;
        return true;
    L16:
        return false;
    L7:
        if (r4 != 0) goto L9;
    L14:
        return true;
    L9:
        if (r4 >= this.b) goto L11;
        boolean r7 = true;
    L13:
        if (h(r7, r2, r4) == true) goto L14;
        return false;
    L11:
        r7 = false;
        goto L13
    }

    protected boolean k(RecyclerView r10, int r11, int r12, int r13, int r14) {
        if (this.a != 1) goto L9;
        if ((r14 + r13) != this.b) goto L14;
        return true;
    L14:
        return false;
    L9:
        if (r12 < (r11 - this.b)) goto L11;
        boolean r4 = true;
    L13:
        return i(r4, r10, r11, r12, r14);
    L11:
        r4 = false;
        goto L13
    }

    protected boolean l(RecyclerView r2, int r3, int r4, int r5, int r6) {
        if (this.a != 1) goto L13;
        if (r4 != 0) goto L6;
    L11:
        return true;
    L6:
        if (r4 >= this.b) goto L8;
        boolean r7 = true;
    L10:
        if (h(r7, r2, r4) == true) goto L11;
        return false;
    L8:
        r7 = false;
        goto L10
    L13:
        if (r6 != 0) goto L17;
        return true;
    L17:
        return false;
    }

    protected void m(Rect r7, RecyclerView r8, int r9, int r10, int r11, int r12) {
        int r0 = this.d;
        r7.top = r0;
        r7.bottom = r0;
        r7.left = r0;
        r7.right = r0;
        if (l(r8, r9, r10, r11, r12) == false) goto L6;
        r7.top = this.d;
    L6:
        if (j(r8, r9, r10, r11, r12) == false) goto L9;
        r7.left = this.c;
    L9:
        if (k(r8, r9, r10, r11, r12) == false) goto L12;
        r7.right = this.d;
    L12:
        if (g(r8, r9, r10, r11, r12) == false) goto L15;
        r7.bottom = this.c;
        return;
    }
}
