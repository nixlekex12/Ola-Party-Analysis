package com.yy.hiyo.channel.component.invite.online.onlinewithinvite.style1;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.utils.e0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends RecyclerView.l {
    private final int a;

    public c(int r1) {
        this.a = r1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
        Intrinsics.checkNotNullParameter(r2, "outRect");
        Intrinsics.checkNotNullParameter(r3, "view");
        Intrinsics.checkNotNullParameter(r4, "parent");
        Intrinsics.checkNotNullParameter(r5, "state");
        super.getItemOffsets(r2, r3, r4, r5);
        int r6 = r4.getChildAdapterPosition(r3);
        int r0 = 0;
        r2.set(0, 0, this.a, 0);
        if (e0.i() == false) goto L6;
        if (r6 != 0) goto L12;
    L5:
        r2.setEmpty();
        return;
    L12:
        return;
    L6:
        RecyclerView.Adapter r7 = r4.getAdapter();
        if (r7 == null) goto L10;
        r0 = r7.getItemCount();
    L10:
        if (r6 == (r0 - 1)) goto L5;
    }
}
