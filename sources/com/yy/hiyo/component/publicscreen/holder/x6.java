package com.yy.hiyo.component.publicscreen.holder;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes5.dex */
public class x6 extends RecyclerView.l {
    private int a;

    public x6(int r1) {
        this.a = r1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(Rect r1, View r2, RecyclerView r3, RecyclerView.x r4) {
        super.getItemOffsets(r1, r2, r3, r4);
        r1.set(0, this.a, 0, 0);
    }
}
