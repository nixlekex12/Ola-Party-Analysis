package com.yy.hiyo.gamelist.home.adapter.item.favorite;

import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder;
import com.yy.hiyo.gamelist.home.adapter.item.b;
import com.yy.hiyo.x2c.X2CUtils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends com.yy.hiyo.gamelist.home.adapter.item.a<BaseGameHolder<?>> {
    public a() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.a
    public /* bridge */ /* synthetic */ b g(ViewGroup r1, int r2) {
        return h(r1, r2);
    }

    @NotNull
    public BaseGameHolder<?> h(@NotNull ViewGroup r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "parent");
        if (r5 != 20014) goto L5;
        View r6 = X2CUtils.inflate(r4.getContext(), R.layout.item_favorite_new, r4, false);
        Intrinsics.checkNotNullExpressionValue(r6, "inflate(parent.context, …orite_new, parent, false)");
        return new FavoriteItemHolder(r6);
    L5:
        View r7 = f(r4, R.layout.item_favorite_detail);
        Intrinsics.checkNotNullExpressionValue(r7, "inflate(parent, R.layout.item_favorite_detail)");
        return new FavoriteDetailItemHolder(r7);
    }
}
