package com.yy.hiyo.gamelist.home.adapter.item.quarter;

import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.hiyo.x2c.X2CUtils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends com.yy.hiyo.gamelist.home.adapter.item.a<b> {
    public c() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.a
    public /* bridge */ /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.b g(ViewGroup r1, int r2) {
        return h(r1, r2);
    }

    @NotNull
    public b h(@NotNull ViewGroup r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "parent");
        View r6 = X2CUtils.inflate(r4.getContext(), R.layout.layout_quarter_item, r4, false);
        if (r5 != 20007) goto L5;
        Intrinsics.checkNotNullExpressionValue(r6, "itemView");
        return new b(r6);
    L5:
        Intrinsics.checkNotNullExpressionValue(r6, "itemView");
        return new a(r6);
    }
}
