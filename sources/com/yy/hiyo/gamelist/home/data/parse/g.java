package com.yy.hiyo.gamelist.home.data.parse;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class g extends RecyclerView.l {

    @NotNull
    private final List<AItemData> a;

    /* JADX WARN: Multi-variable type inference failed */
    public g(@NotNull List<? extends AItemData> r2) {
        Intrinsics.checkNotNullParameter(r2, "itemList");
        this.a = r2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
        Intrinsics.checkNotNullParameter(r2, "outRect");
        Intrinsics.checkNotNullParameter(r3, "view");
        Intrinsics.checkNotNullParameter(r4, "parent");
        Intrinsics.checkNotNullParameter(r5, "state");
        super.getItemOffsets(r2, r3, r4, r5);
        int r6 = r4.getChildAdapterPosition(r3);
        if (r6 != 0) goto L7;
        r2.left = com.yy.base.utils.w0.d(15);
        float r7 = 4;
    L5:
        r2.right = com.yy.base.utils.w0.d(r7);
        return;
    L7:
        if (r6 != kotlin.collections.r.o(this.a)) goto L9;
        r2.left = com.yy.base.utils.w0.d(4);
        r7 = 15;
        goto L5
    L9:
        r7 = 4;
        r2.left = com.yy.base.utils.w0.d(r7);
        goto L5
    }
}
