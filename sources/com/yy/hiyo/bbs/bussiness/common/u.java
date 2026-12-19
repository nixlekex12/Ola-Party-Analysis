package com.yy.hiyo.bbs.bussiness.common;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class u extends c0 {

    @NotNull
    private final com.yy.hiyo.bbs.base.bean.e0 a;
    private final int b;

    public u(@NotNull com.yy.hiyo.bbs.base.bean.e0 r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "item");
        super(null);
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final com.yy.hiyo.bbs.base.bean.e0 a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }
}
