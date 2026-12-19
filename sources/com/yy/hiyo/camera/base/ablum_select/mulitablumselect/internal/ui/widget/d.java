package com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public class d extends RecyclerView.l {
    private int a;
    private int b;
    private boolean c;

    public d(int r1, int r2, boolean r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(Rect r3, View r4, RecyclerView r5, RecyclerView.x r6) {
        int r7 = r5.getChildAdapterPosition(r4);
        int r8 = this.a;
        int r9 = r7 % r8;
        if (this.c == false) goto L8;
        int r0 = this.b;
        r3.left = r0 - ((r9 * r0) / r8);
        r3.right = ((r9 + 1) * r0) / r8;
        if (r7 >= r8) goto L7;
        r3.top = r0;
    L7:
        r3.bottom = r0;
        return;
    L8:
        int r1 = this.b;
        r3.left = (r9 * r1) / r8;
        r3.right = r1 - (((r9 + 1) * r1) / r8);
        if (r7 < r8) goto L13;
        r3.top = r1;
        return;
    }
}
