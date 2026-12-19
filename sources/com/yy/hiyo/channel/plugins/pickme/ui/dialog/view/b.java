package com.yy.hiyo.channel.plugins.pickme.ui.dialog.view;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.extensions.CommonExtensionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class b extends RecyclerView.l {
    private int a;
    private int b;
    private int c;

    public b() {
        this.a = CommonExtensionsKt.d(10).intValue();
        this.b = CommonExtensionsKt.d(15).intValue();
    }

    public final void b(int r1) {
        this.a = r1;
    }

    public final void d(int r1) {
        this.c = r1;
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
    L7:
        if (r7 > 0) goto L9;
    L11:
        if (r7 <= 0) goto L13;
        r2.set(0, this.b, 0, 0);
        return;
    L13:
        r2.set(0, 0, 0, 0);
        return;
    L9:
        if (r7 != (this.c - 1)) goto L11;
        r2.set(0, this.b, 0, this.a);
        return;
    L5:
        r7 = -1;
        goto L7
    }
}
