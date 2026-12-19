package com.yy.hiyo.gamelist.home.adapter.item.rank;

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
    public a h(@NotNull ViewGroup r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        View r4 = f(r2, R.layout.home_item_rank);
        Intrinsics.checkNotNullExpressionValue(r4, "inflate(parent, R.layout.home_item_rank)");
        return new a(r4);
    }
}
