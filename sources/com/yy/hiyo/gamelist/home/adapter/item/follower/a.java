package com.yy.hiyo.gamelist.home.adapter.item.follower;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.hiyo.x2c.X2CUtils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends com.yy.hiyo.gamelist.home.adapter.item.a<com.yy.hiyo.gamelist.home.adapter.item.c<?>> {
    public a() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.a
    public /* bridge */ /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.b g(ViewGroup r1, int r2) {
        return h(r1, r2);
    }

    @NotNull
    public com.yy.hiyo.gamelist.home.adapter.item.c<?> h(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        if (r4 != 20055) goto L5;
        Context r5 = r3.getContext();
        int r1 = R.layout.item_home_follower_online_large;
    L6:
        View r6 = X2CUtils.inflate(r5, r1, r3, false);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView");
        return new FollowerOnlineViewHolder(r6);
    L5:
        r5 = r3.getContext();
        r1 = R.layout.item_home_follower_online;
        goto L6
    }
}
