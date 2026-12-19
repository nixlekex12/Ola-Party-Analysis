package com.yy.hiyo.bbs.bussiness.post.postitem.view.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.utils.e0;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends RecyclerView.l {
    private int a;
    private final int b;

    public c(int r1) {
        this.a = r1;
        this.b = x0.d(R.dimen.post_grid_margin);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
        Intrinsics.checkNotNullParameter(r2, "outRect");
        Intrinsics.checkNotNullParameter(r3, "view");
        Intrinsics.checkNotNullParameter(r4, "parent");
        Intrinsics.checkNotNullParameter(r5, "state");
        if (e0.i() == false) goto L5;
        int r6 = this.b;
        r2.set(0, 0, r6, r6);
        return;
    L5:
        int r7 = this.b;
        r2.set(r7, 0, 0, r7);
    }
}
