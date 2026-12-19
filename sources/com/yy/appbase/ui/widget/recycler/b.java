package com.yy.appbase.ui.widget.recycler;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes5.dex */
public class b extends RecyclerView.l {
    private final int a;
    private int b;
    private int c;

    public b(int r2) {
        this(r2, 0, 0);
    }

    public b(int r1, int r2, int r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    private int b(RecyclerView r2) {
        if ((r2.getLayoutManager() instanceof LinearLayoutManager) == false) goto L7;
        return ((LinearLayoutManager) r2.getLayoutManager()).getOrientation();
    L7:
        throw new IllegalStateException("SpaceItemDecoration can only be used with a LinearLayoutManager.");
    }

    private int d(RecyclerView r1) {
        RecyclerView.Adapter r2 = r1.getAdapter();
        if (r2 != null) goto L7;
        return 0;
    L7:
        return r2.getItemCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(Rect r2, View r3, RecyclerView r4, RecyclerView.x r5) {
        super.getItemOffsets(r2, r3, r4, r5);
        if (this.a > 0) goto L10;
        if (this.b > 0) goto L10;
        if (this.c > 0) goto L10;
        return;
    L10:
        if (this.b <= 0) goto L18;
        if (r4.getChildLayoutPosition(r3) >= 1) goto L18;
        if (b(r4) != 1) goto L16;
        r2.top = this.b;
        goto L18
    L16:
        r2.left = this.b;
    L18:
        if (this.a <= 0) goto L26;
        if (r4.getChildLayoutPosition(r3) < 1) goto L26;
        if (b(r4) != 1) goto L24;
        r2.top = this.a;
        goto L26
    L24:
        r2.left = this.a;
    L26:
        if (this.c > 0) goto L28;
        return;
    L28:
        if (r4.getChildAdapterPosition(r3) == (d(r4) - 1)) goto L30;
        return;
    L30:
        if (b(r4) != 1) goto L32;
        r2.bottom = this.c;
        return;
    L32:
        r2.right = this.c;
    }
}
