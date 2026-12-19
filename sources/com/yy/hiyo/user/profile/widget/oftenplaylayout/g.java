package com.yy.hiyo.user.profile.widget.oftenplaylayout;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.utils.e0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class g extends RecyclerView.l {
    final /* synthetic */ OftenPlayLayout a;

    g(OftenPlayLayout r1) {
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
        if (OftenPlayLayout.hc(this.a) == 2) goto L5;
    L7:
        r2.top = CommonExtensionsKt.d(10).intValue();
        r2.bottom = CommonExtensionsKt.d(10).intValue();
        if ((r6 % 2) == 0) goto L10;
        return;
    L10:
        if (e0.i() == false) goto L12;
        r2.left = CommonExtensionsKt.d(10).intValue();
        return;
    L12:
        r2.right = CommonExtensionsKt.d(10).intValue();
        return;
    L5:
        if (r6 != (OftenPlayLayout.gc(this.a).getItemCount() - 1)) goto L7;
    }
}
