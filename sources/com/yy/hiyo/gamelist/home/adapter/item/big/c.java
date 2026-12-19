package com.yy.hiyo.gamelist.home.adapter.item.big;

import android.view.ViewGroup;
import com.yy.hiyo.gamelist.home.adapter.module.ModuleContainer;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends com.yy.hiyo.gamelist.home.adapter.item.a<d> {
    public c() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.a
    public /* bridge */ /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.b g(ViewGroup r1, int r2) {
        return h(r1, r2);
    }

    @NotNull
    public d h(@NotNull ViewGroup r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        return new d(new ModuleContainer(r2.getContext()));
    }
}
