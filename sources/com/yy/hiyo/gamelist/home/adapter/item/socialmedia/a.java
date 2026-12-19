package com.yy.hiyo.gamelist.home.adapter.item.socialmedia;

import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.hiyo.x2c.X2CUtils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends com.yy.hiyo.gamelist.home.adapter.item.a<d> {
    public a() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.a
    public /* bridge */ /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.b g(ViewGroup r1, int r2) {
        return h(r1, r2);
    }

    @NotNull
    public d h(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        View r5 = X2CUtils.inflate(r3.getContext(), R.layout.layout_home_social_media, r3, false);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView");
        return new d(r5);
    }
}
