package com.yy.hiyo.gamelist.home.tag;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.utils.w0;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
final class t extends RecyclerView.l {
    private final int a;

    @NotNull
    private final GridLayoutManager b;

    public t(int r2, @NotNull GridLayoutManager r3) {
        Intrinsics.checkNotNullParameter(r3, "gridLayoutManager");
        this.a = r2;
        this.b = r3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(@NotNull Rect r3, @NotNull View r4, @NotNull RecyclerView r5, @NotNull RecyclerView.x r6) {
        Intrinsics.checkNotNullParameter(r3, "outRect");
        Intrinsics.checkNotNullParameter(r4, "view");
        Intrinsics.checkNotNullParameter(r5, "parent");
        Intrinsics.checkNotNullParameter(r6, "state");
        super.getItemOffsets(r3, r4, r5, r6);
        int r7 = r5.getChildAdapterPosition(r4);
        int r8 = this.b.o().getSpanIndex(r7, this.a);
        int r9 = this.b.o().getSpanSize(r7);
        if (this.b.o().getSpanGroupIndex(r7, this.a) != 0) goto L5;
        int r10 = AModuleData.DP_15;
    L6:
        r3.top = r10;
        int r11 = this.a;
        if (r9 != r11) goto L11;
        float r12 = 15;
        r3.left = w0.d(r12);
    L9:
        r3.right = w0.d(r12);
        r3.bottom = AModuleData.DP_10;
        return;
    L11:
        if (r8 != 0) goto L13;
        r3.left = w0.d(15);
        r12 = 5;
        goto L9
    L13:
        int r13 = r11 - 1;
        r3.left = w0.d(5);
        r12 = 15;
        goto L9
    L5:
        r10 = 0;
        goto L6
    }
}
