package com.yy.hiyo.channel.module.recommend.v2.common;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends a {

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.base.bean.a0 a;

    public d(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.a0 r2) {
        Intrinsics.checkNotNullParameter(r2, "itemPositionInfo");
        super(null);
        this.a = r2;
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.base.bean.a0 a() {
        return this.a;
    }

    @NotNull
    public String toString() {
        return "MlbbGangupGroupShow(itemPositionInfo=" + this.a + ')';
    }
}
