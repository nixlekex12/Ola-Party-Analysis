package com.hago.android.discover;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class n extends RecyclerView.l {

    @NotNull
    private final GridLayoutManager a;
    private final int b;
    private final int c;
    private final int d;

    public n(@NotNull GridLayoutManager r2) {
        Intrinsics.checkNotNullParameter(r2, "gridLayoutManager");
        this.a = r2;
        this.b = w0.d(5.0f);
        this.c = w0.d(10.0f);
        this.d = w0.d(15.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
        Intrinsics.checkNotNullParameter(r2, "outRect");
        Intrinsics.checkNotNullParameter(r3, "view");
        Intrinsics.checkNotNullParameter(r4, "parent");
        Intrinsics.checkNotNullParameter(r5, "state");
        super.getItemOffsets(r2, r3, r4, r5);
        int r6 = r4.getChildAdapterPosition(r3);
        int r7 = this.a.o().getSpanSize(r6);
        int r8 = this.a.o().getSpanIndex(r6, 2);
        if (r7 != 1) goto L9;
        if (r8 != 0) goto L6;
        r2.left = this.d;
        int r9 = this.b;
    L7:
        r2.right = r9;
        r2.bottom = this.c;
        return;
    L6:
        r2.left = this.b;
        r9 = this.d;
        goto L7
    }
}
