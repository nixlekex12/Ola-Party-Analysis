package com.duowan.hiyo.dress.innner.business.send.dialog;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
final class b extends RecyclerView.l {
    public b() {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
        Intrinsics.checkNotNullParameter(r2, "outRect");
        Intrinsics.checkNotNullParameter(r3, "view");
        Intrinsics.checkNotNullParameter(r4, "parent");
        Intrinsics.checkNotNullParameter(r5, "state");
        super.getItemOffsets(r2, r3, r4, r5);
        RecyclerView.a0 r6 = r4.findContainingViewHolder(r3);
        if (r6 == null) goto L5;
        int r7 = r6.getAdapterPosition();
    L6:
        if (r7 <= 0) goto L9;
        r2.set(0, w0.d(10.0f), 0, 0);
        return;
    L9:
        return;
    L5:
        r7 = -1;
        goto L6
    }
}
