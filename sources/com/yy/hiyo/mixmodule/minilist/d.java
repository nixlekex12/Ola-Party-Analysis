package com.yy.hiyo.mixmodule.minilist;

import com.yy.framework.core.m;
import com.yy.hiyo.mixmodule.base.minilist.MiniTypeDef$SubType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements com.yy.hiyo.mixmodule.base.minilist.b {

    @NotNull
    private final c a;

    public d(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "baseEnv");
        this.a = new c(r2);
    }

    @Override // com.yy.hiyo.mixmodule.base.minilist.b
    public void V7(boolean r2) {
        this.a.V7(r2);
    }

    @Override // com.yy.hiyo.mixmodule.base.minilist.b
    public void es(@MiniTypeDef$SubType int r2, @NotNull com.yy.hiyo.mixmodule.base.minilist.a r3) {
        Intrinsics.checkNotNullParameter(r3, "listener");
        this.a.es(r2, r3);
    }

    @Override // com.yy.hiyo.mixmodule.base.minilist.b
    public void yJ(@MiniTypeDef$SubType int r2) {
        this.a.yJ(r2);
    }
}
