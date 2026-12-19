package com.yy.hiyo.gamelist.home.adapter.item.bbsdiscoverpeople;

import android.view.ViewGroup;
import com.yy.hiyo.gamelist.home.adapter.module.ModuleContainer;
import com.yy.hiyo.gamelist.home.adapter.module.linear.g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends g {
    public a() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.linear.e, com.yy.hiyo.gamelist.home.adapter.item.a
    public /* bridge */ /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.b g(ViewGroup r1, int r2) {
        return h(r1, r2);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.linear.e
    @NotNull
    public com.yy.hiyo.gamelist.home.adapter.module.linear.f h(@NotNull ViewGroup r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        return new b(new ModuleContainer(r2.getContext()));
    }
}
