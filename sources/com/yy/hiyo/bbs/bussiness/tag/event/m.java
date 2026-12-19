package com.yy.hiyo.bbs.bussiness.tag.event;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends u {

    @NotNull
    private final com.yy.hiyo.bbs.base.bean.f a;

    public m(@NotNull com.yy.hiyo.bbs.base.bean.f r2) {
        Intrinsics.checkNotNullParameter(r2, "moduleBean");
        super(null);
        this.a = r2;
    }

    @NotNull
    public final com.yy.hiyo.bbs.base.bean.f a() {
        return this.a;
    }
}
