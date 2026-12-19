package com.yy.hiyo.gamelist.home.adapter.item.videogame;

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
    public b h(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        View r5 = X2CUtils.inflate(r3.getContext(), R.layout.home_video_game_item_layout, r3, false);
        Intrinsics.f(r5, "null cannot be cast to non-null type android.view.ViewGroup");
        return new b((ViewGroup) r5);
    }
}
