package com.yy.hiyo.gamelist.home.adapter.module.partygame;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends RecyclerView.l {
    public a() {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
        Intrinsics.checkNotNullParameter(r2, "outRect");
        Intrinsics.checkNotNullParameter(r3, "view");
        Intrinsics.checkNotNullParameter(r4, "parent");
        Intrinsics.checkNotNullParameter(r5, "state");
        super.getItemOffsets(r2, r3, r4, r5);
        if (r4.getChildAdapterPosition(r3) != 0) goto L5;
        return;
    L5:
        if (e0.i() == false) goto L7;
        r2.right = w0.d(-10.0f);
        return;
    L7:
        r2.left = w0.d(-10.0f);
    }
}
