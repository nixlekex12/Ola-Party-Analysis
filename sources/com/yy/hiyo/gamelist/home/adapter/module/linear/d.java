package com.yy.hiyo.gamelist.home.adapter.module.linear;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes8.dex */
public class d extends RecyclerView.l {
    private RecyclerView.l a;
    private int b;

    public d() {
    }

    public void b(RecyclerView.l r1) {
        this.a = r1;
    }

    public void d(int r1) {
        this.b = r1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(Rect r2, View r3, RecyclerView r4, RecyclerView.x r5) {
        RecyclerView.l r0 = this.a;
        if (r0 == null) goto L5;
        r0.getItemOffsets(r2, r3, r4, r5);
        return;
    L5:
        super.getItemOffsets(r2, r3, r4, r5);
        if (this.b > 0) goto L8;
        return;
    L8:
        if (r4.getChildAdapterPosition(r3) != (r4.getAdapter().getItemCount() - 1)) goto L13;
        r2.set(0, 0, this.b, 0);
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void onDraw(@NonNull Canvas r2, @NonNull RecyclerView r3, @NonNull RecyclerView.x r4) {
        RecyclerView.l r0 = this.a;
        if (r0 == null) goto L5;
        r0.onDraw(r2, r3, r4);
        return;
    L5:
        super.onDraw(r2, r3, r4);
    }
}
