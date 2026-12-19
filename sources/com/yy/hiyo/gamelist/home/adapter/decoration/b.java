package com.yy.hiyo.gamelist.home.adapter.decoration;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.utils.e0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends RecyclerView.l {
    private final int a;
    private final int b;

    public b(int r1, int r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
        Intrinsics.checkNotNullParameter(r2, "outRect");
        Intrinsics.checkNotNullParameter(r3, "view");
        Intrinsics.checkNotNullParameter(r4, "parent");
        Intrinsics.checkNotNullParameter(r5, "state");
        super.getItemOffsets(r2, r3, r4, r5);
        int r6 = r4.getChildAdapterPosition(r3);
        RecyclerView.Adapter r7 = r4.getAdapter();
        if (r7 == null) goto L5;
        int r8 = r7.getItemCount();
    L6:
        int r9 = this.b / 2;
        if (r6 != 0) goto L10;
        r2.left = this.a;
        r2.right = r9;
    L14:
        if (e0.i() == false) goto L17;
        int r10 = r2.left;
        r2.left = r2.right;
        r2.right = r10;
        return;
    L17:
        return;
    L10:
        if (r6 != (r8 - 1)) goto L12;
        r2.left = r9;
        r2.right = this.a;
        goto L14
    L12:
        r2.right = r9;
        r2.left = r9;
        goto L14
    L5:
        r8 = 0;
        goto L6
    }
}
