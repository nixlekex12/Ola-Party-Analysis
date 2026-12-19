package com.yy.hiyo.mixmodule.discover;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.yy.base.logger.m;
import com.yy.base.utils.w0;

/* JADX INFO: loaded from: classes8.dex */
public class g extends RecyclerView.l {
    private static String i = "StaggeredItemDecoration";
    private int a;
    private int b;
    private int c;
    private int d;
    private int f;
    private int g;
    private com.yy.hiyo.mixmodule.discover.ui.d h;

    class a extends RecyclerView.i {
        final /* synthetic */ g b;

        a(g r1) {
            this.b = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void onChanged() {
            super.onChanged();
            g.b(this.b, 0);
        }
    }

    static {
    }

    public g(com.yy.hiyo.mixmodule.discover.ui.d r2) {
        this.d = -1;
        this.f = -1;
        this.g = -1;
        this.h = r2;
    }

    static /* synthetic */ int b(g r0, int r1) {
        r0.c = r1;
        return r1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(Rect r5, View r6, RecyclerView r7, RecyclerView.x r8) {
        super.getItemOffsets(r5, r6, r7, r8);
        if (this.h.getItemViewType(r7.getChildAdapterPosition(r6)) != 1003) goto L29;
        StaggeredGridLayoutManager.LayoutParams r9 = (StaggeredGridLayoutManager.LayoutParams) r6.getLayoutParams();
        int r10 = r7.getChildAdapterPosition(r6);
        if (r9 != null) goto L7;
        return;
    L7:
        if (this.a != 0) goto L10;
        this.a = w0.d(50.0f);
    L10:
        if (this.b != 0) goto L12;
        this.b = w0.d(20.0f);
        this.h.registerAdapterDataObserver(new a(this));
    L12:
        int r11 = r9.c();
        if (r10 != this.d) goto L15;
    L16:
        r5.top = this.b + this.a;
    L18:
        if (r10 != this.g) goto L20;
        r5.top = this.b;
    L20:
        m.l(i, "getItemOffsets pos = %d , position = %d", new Object[]{Integer.valueOf(r11), Integer.valueOf(r10)});
        int r12 = this.c;
        if (r12 >= 3) goto L31;
        if (r11 != 0) goto L24;
        r5.top = this.b + this.a;
        this.d = r10;
    L27:
        this.c = r12 + 1;
        return;
    L24:
        if (r11 != 2) goto L26;
        r5.top = this.b + this.a;
        this.f = r10;
        goto L27
    L26:
        r5.top = this.b;
        this.g = r10;
        goto L27
    L31:
        return;
    L15:
        if (r10 != this.f) goto L18;
    }
}
