package com.yy.hiyo.gamelist.home.data.parse;

import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.hiyo.x2c.X2CUtils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class y0 extends com.yy.hiyo.gamelist.home.adapter.item.a<u0> {
    public y0() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.a
    public /* bridge */ /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.b g(ViewGroup r1, int r2) {
        return h(r1, r2);
    }

    @NotNull
    public u0 h(@NotNull ViewGroup r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "parent");
        View r6 = X2CUtils.inflate(r4.getContext(), R.layout.home_item_top_entry, r4, false);
        Intrinsics.checkNotNullExpressionValue(r6, "inflate(parent.context, …top_entry, parent, false)");
        return new u0(r6);
    }
}
