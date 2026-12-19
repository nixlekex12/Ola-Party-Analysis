package com.yy.hiyo.gamelist.home.adapter.module.coin;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
final class m extends RecyclerView.l {
    public m() {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(@NotNull Rect r3, @NotNull View r4, @NotNull RecyclerView r5, @NotNull RecyclerView.x r6) {
        Intrinsics.checkNotNullParameter(r3, "outRect");
        Intrinsics.checkNotNullParameter(r4, "view");
        Intrinsics.checkNotNullParameter(r5, "parent");
        Intrinsics.checkNotNullParameter(r6, "state");
        int r7 = r5.getChildAdapterPosition(r4);
        RecyclerView.Adapter r8 = r5.getAdapter();
        if (r8 != null) goto L5;
    L14:
        int r9 = 0;
        int r1 = 0;
    L15:
        r3.set(r1, 0, r9, 0);
        return;
    L5:
        if (r8.getItemCount() <= 3) goto L14;
        if (r7 != 0) goto L9;
        r1 = w0.d(5);
    L11:
        if (r7 != (r8.getItemCount() - 1)) goto L13;
        r9 = w0.d(5);
        goto L15
    L13:
        r9 = 0;
        goto L15
    L9:
        r1 = 0;
        goto L11
    }
}
