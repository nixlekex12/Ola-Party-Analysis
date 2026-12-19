package com.yy.hiyo.gamelist.home.adapter.item.topgame;

import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.hiyo.gamelist.home.adapter.item.b;
import com.yy.hiyo.x2c.X2CUtils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends com.yy.hiyo.gamelist.home.adapter.item.a<TopGameHolder> {
    public a() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.a
    public /* bridge */ /* synthetic */ b g(ViewGroup r1, int r2) {
        return h(r1, r2);
    }

    @NotNull
    public TopGameHolder h(@NotNull ViewGroup r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "parent");
        View r6 = X2CUtils.inflate(r4.getContext(), R.layout.item_home_top_game, r4, false);
        Intrinsics.checkNotNullExpressionValue(r6, "inflate(parent.context, …_top_game, parent, false)");
        return new TopGameHolder(r6);
    }
}
