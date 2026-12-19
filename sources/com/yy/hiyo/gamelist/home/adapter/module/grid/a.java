package com.yy.hiyo.gamelist.home.adapter.module.grid;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;

/* JADX INFO: loaded from: classes8.dex */
public class a extends RecyclerView.l {
    private int a;
    private int b;

    public a() {
        this.a = 3;
    }

    public void b(int r1) {
        this.b = r1;
    }

    public void d(int r1) {
        this.a = r1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(Rect r2, View r3, RecyclerView r4, RecyclerView.x r5) {
        super.getItemOffsets(r2, r3, r4, r5);
        int r6 = r4.getChildAdapterPosition(r3);
        int r7 = this.a;
        int r0 = r6 / r7;
        int r8 = r6 % r7;
        int r9 = AModuleData.DP_5;
        if (this.b > 0) goto L5;
    L7:
        int r10 = 0;
    L8:
        r2.set(r9, r9, r9, r10);
        return;
    L5:
        if (r0 != (r4.getAdapter().getItemCount() / this.a)) goto L7;
        r10 = this.b;
        goto L8
    }
}
