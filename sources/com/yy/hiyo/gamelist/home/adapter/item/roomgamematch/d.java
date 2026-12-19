package com.yy.hiyo.gamelist.home.adapter.item.roomgamematch;

import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.hiyo.x2c.X2CUtils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends com.yy.hiyo.gamelist.home.adapter.item.a<e> {
    public d() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.a
    public /* bridge */ /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.b g(ViewGroup r1, int r2) {
        return h(r1, r2);
    }

    @NotNull
    public e h(@NotNull ViewGroup r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "parent");
        View r6 = X2CUtils.inflate(r4.getContext(), R.layout.home_item_more_left, r4, false);
        Intrinsics.checkNotNullExpressionValue(r6, "inflate(parent.context, …more_left, parent, false)");
        return new e(r6);
    }
}
