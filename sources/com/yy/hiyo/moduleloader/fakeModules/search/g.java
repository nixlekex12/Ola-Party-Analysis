package com.yy.hiyo.moduleloader.fakeModules.search;

import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.search.base.data.SearchModuleData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements com.yy.hiyo.search.base.c {
    public g() {
    }

    @Override // com.yy.hiyo.search.base.c
    @NotNull
    public SearchModuleData a() {
        return new SearchModuleData();
    }

    @Override // com.yy.hiyo.search.base.c
    public void a4(@NotNull EnterParam r2) {
        Intrinsics.checkNotNullParameter(r2, "enterParam");
    }
}
