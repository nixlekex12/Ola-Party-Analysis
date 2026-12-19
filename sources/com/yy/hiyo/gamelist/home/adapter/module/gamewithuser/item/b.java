package com.yy.hiyo.gamelist.home.adapter.module.gamewithuser.item;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends com.yy.hiyo.gamelist.home.adapter.item.a<a> {
    public b() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.a
    public /* bridge */ /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.b g(ViewGroup r1, int r2) {
        return h(r1, r2);
    }

    @NotNull
    public a h(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        View r5 = LayoutInflater.from(r3.getContext()).inflate(R.layout.home_game_with_user_item_layout, r3, false);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView");
        return new a(r5);
    }
}
