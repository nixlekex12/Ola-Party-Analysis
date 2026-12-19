package com.hago.android.discover.modules.square.page;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends RecyclerView.l {
    private final int a;
    private final int b;
    private final int c;

    public j() {
        this.a = w0.d(5.0f);
        this.b = w0.d(10.0f);
        this.c = w0.d(15.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
        Intrinsics.checkNotNullParameter(r2, "outRect");
        Intrinsics.checkNotNullParameter(r3, "view");
        Intrinsics.checkNotNullParameter(r4, "parent");
        Intrinsics.checkNotNullParameter(r5, "state");
        super.getItemOffsets(r2, r3, r4, r5);
        if ((r4.getChildAdapterPosition(r3) % 2) != 0) goto L5;
        r2.left = this.c;
        int r6 = this.a;
    L6:
        r2.right = r6;
        r2.top = this.b;
        return;
    L5:
        r2.left = this.a;
        r6 = this.c;
        goto L6
    }
}
