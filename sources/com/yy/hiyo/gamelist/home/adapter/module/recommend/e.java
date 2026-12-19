package com.yy.hiyo.gamelist.home.adapter.module.recommend;

import android.view.ViewGroup;
import com.yy.hiyo.gamelist.home.adapter.module.ModuleContainer;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends com.yy.hiyo.gamelist.home.adapter.item.a<com.yy.hiyo.gamelist.home.adapter.module.grid.c> {
    public e() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.a
    public /* bridge */ /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.b g(ViewGroup r1, int r2) {
        return h(r1, r2);
    }

    @NotNull
    public com.yy.hiyo.gamelist.home.adapter.module.grid.c h(@NotNull ViewGroup r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        return new com.yy.hiyo.gamelist.home.adapter.module.grid.c(c.a(new ModuleContainer(r2.getContext())));
    }
}
