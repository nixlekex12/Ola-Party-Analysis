package com.yy.im.ui.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes9.dex */
public class d extends RecyclerView.l {
    private int a;

    public d(int r1) {
        this.a = r1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(Rect r1, View r2, RecyclerView r3, RecyclerView.x r4) {
        r1.bottom = this.a;
        if (r3.getChildLayoutPosition(r2) != 0) goto L6;
        r1.top = this.a;
        return;
    }
}
