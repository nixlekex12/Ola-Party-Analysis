package com.yy.hiyo.emotion.base.gif.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends RecyclerView.l {
    private final int a;
    private final int b;
    private final int c;
    private final int d;

    public d(int r1, int r2) {
        this.a = r1;
        int r3 = w0.d(r2);
        this.b = r3;
        int r4 = r3 / 2;
        this.c = r4;
        this.d = r3 - r4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
        Intrinsics.checkNotNullParameter(r2, "outRect");
        Intrinsics.checkNotNullParameter(r3, "child");
        Intrinsics.checkNotNullParameter(r4, "parent");
        Intrinsics.checkNotNullParameter(r5, "state");
        super.getItemOffsets(r2, r3, r4, r5);
        int r6 = r4.getChildAdapterPosition(r3);
        int r7 = this.a;
        int r8 = r6 % r7;
        r2.top = this.c;
        r2.bottom = this.d;
        int r9 = this.b;
        r2.left = (r8 * r9) / r7;
        r2.right = r9 - (((r8 + 1) * r9) / r7);
    }
}
