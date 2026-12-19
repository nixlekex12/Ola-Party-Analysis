package com.yy.hiyo.channel.module.recommend.base.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes7.dex */
public class d extends RecyclerView.l {
    private int a;

    public d(int r1) {
        this.a = r1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(Rect r1, View r2, RecyclerView r3, RecyclerView.x r4) {
        int r5 = this.a;
        r1.left = r5;
        r1.right = r5;
        r1.bottom = 0;
        r1.top = 0;
    }
}
