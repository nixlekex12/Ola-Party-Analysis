package com.yy.hiyo.wallet.prop.common.pannel.bean;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.utils.e0;

/* JADX INFO: loaded from: classes9.dex */
public class d extends RecyclerView.l {
    private int a;
    private int b;

    public d(int r1, int r2) {
        this.a = r1;
        this.b = r2;
    }

    private boolean b(int r2) {
        if (r2 >= this.b) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(Rect r1, View r2, RecyclerView r3, RecyclerView.x r4) {
        super.getItemOffsets(r1, r2, r3, r4);
        int r5 = r3.getChildLayoutPosition(r2);
        if (b(r5) == false) goto L6;
        r1.bottom = this.a;
    L6:
        if (e0.f() == false) goto L10;
        int r6 = this.a;
        r1.left = r6;
        if (((r5 + 1) % this.b) != 0) goto L14;
        r1.right = r6;
        return;
    L14:
        return;
    L10:
        int r7 = this.a;
        r1.right = r7;
        if (((r5 + 1) % this.b) != 0) goto L16;
        r1.left = r7;
        return;
    }
}
