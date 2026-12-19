package com.yy.hiyo.gamelist.home.nativead;

import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends com.yy.hiyo.gamelist.home.adapter.item.a<NativeAdHolder> {
    public d() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.a
    public /* bridge */ /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.b g(ViewGroup r1, int r2) {
        return h(r1, r2);
    }

    @NotNull
    public NativeAdHolder h(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        return new NativeAdHolder(r3, null, 2, null);
    }
}
