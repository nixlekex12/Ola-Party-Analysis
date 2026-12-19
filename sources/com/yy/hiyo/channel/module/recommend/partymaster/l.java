package com.yy.hiyo.channel.module.recommend.partymaster;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class l extends RecyclerView.l {
    private final int a;

    public l(int r1) {
        this.a = r1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(@NotNull Rect r4, @NotNull View r5, @NotNull RecyclerView r6, @NotNull RecyclerView.x r7) {
        Intrinsics.checkNotNullParameter(r4, "outRect");
        Intrinsics.checkNotNullParameter(r5, "view");
        Intrinsics.checkNotNullParameter(r6, "parent");
        Intrinsics.checkNotNullParameter(r7, "state");
        super.getItemOffsets(r4, r5, r6, r7);
        ViewGroup.LayoutParams r8 = r5.getLayoutParams();
        Intrinsics.f(r8, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        int r9 = ((StaggeredGridLayoutManager.LayoutParams) r8).c();
        int r0 = this.a;
        r4.bottom = r0;
        int r10 = r9 % 2;
        if (r10 != 0) goto L6;
        r4.left = r0;
        r4.right = r0 / 2;
    L6:
        if (r10 != 1) goto L8;
        r4.left = r0 / 2;
        r4.right = r0;
    L8:
        int r11 = r6.getChildAdapterPosition(r5);
        RecyclerView.Adapter r12 = r6.getAdapter();
        if (r12 == null) goto L11;
        int r13 = r12.getItemCount();
    L12:
        if (r13 <= 0) goto L16;
        if (r11 >= 2) goto L17;
        r4.top = this.a;
        return;
    L17:
        return;
    L16:
        return;
    L11:
        r13 = 0;
        goto L12
    }
}
