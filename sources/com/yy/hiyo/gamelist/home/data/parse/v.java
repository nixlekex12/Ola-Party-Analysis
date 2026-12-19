package com.yy.hiyo.gamelist.home.data.parse;

import android.view.ViewGroup;
import com.live.party.R;
import com.yy.hiyo.x2c.X2CUtils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class v extends com.yy.hiyo.gamelist.home.adapter.item.a<u> {
    public v() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.a
    public /* bridge */ /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.b g(ViewGroup r1, int r2) {
        return h(r1, r2);
    }

    @NotNull
    public u h(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        com.yy.hiyo.gamelist.databinding.k r5 = com.yy.hiyo.gamelist.databinding.k.a(X2CUtils.inflate(r3.getContext(), R.layout.home_item_coin_single, r3, false));
        Intrinsics.checkNotNullExpressionValue(r5, "bind(itemView)");
        return new u(r5);
    }
}
