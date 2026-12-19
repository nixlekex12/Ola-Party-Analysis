package com.yy.hiyo.bbs.bussiness.common;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class z extends c0 {

    @NotNull
    private final com.yy.hiyo.bbs.base.bean.e0 a;

    public z(@NotNull com.yy.hiyo.bbs.base.bean.e0 r2) {
        Intrinsics.checkNotNullParameter(r2, "item");
        super(null);
        this.a = r2;
    }

    @NotNull
    public final com.yy.hiyo.bbs.base.bean.e0 a() {
        return this.a;
    }
}
