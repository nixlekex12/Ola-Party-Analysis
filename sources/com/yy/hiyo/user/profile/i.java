package com.yy.hiyo.user.profile;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.extensions.CommonExtensionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class i extends RecyclerView.l {
    i() {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
        Intrinsics.checkNotNullParameter(r2, "outRect");
        Intrinsics.checkNotNullParameter(r3, "view");
        Intrinsics.checkNotNullParameter(r4, "parent");
        Intrinsics.checkNotNullParameter(r5, "state");
        super.getItemOffsets(r2, r3, r4, r5);
        int r6 = r4.getChildAdapterPosition(r3);
        r2.top = CommonExtensionsKt.d(10).intValue();
        r2.bottom = CommonExtensionsKt.d(10).intValue();
        if ((r6 % 2) == 0) goto L5;
        r2.left = 0;
    L9:
        r2.right = 0;
        return;
    L5:
        if (com.yy.base.utils.e0.i() == false) goto L7;
        r2.left = CommonExtensionsKt.d(10).intValue();
        goto L9
    L7:
        r2.left = 0;
        r2.right = CommonExtensionsKt.d(10).intValue();
    }
}
