package com.yy.hiyo.gamelist.home.adapter.item.roomgamematch;

import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.hiyo.gamelist.home.ui.k;
import com.yy.hiyo.x2c.X2CUtils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends com.yy.hiyo.gamelist.home.adapter.item.a<c> {
    public a() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.a
    public /* bridge */ /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.b g(ViewGroup r1, int r2) {
        return h(r1, r2);
    }

    @NotNull
    public c h(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        View r5 = X2CUtils.inflate(r3.getContext(), R.layout.item_room_game_match_home, r3, false);
        r5.getLayoutParams().width = (int) ((k.d() * 315.0f) / 360.0f);
        r5.getLayoutParams().height = -2;
        Intrinsics.checkNotNullExpressionValue(r5, "itemView");
        return new c(r5);
    }
}
