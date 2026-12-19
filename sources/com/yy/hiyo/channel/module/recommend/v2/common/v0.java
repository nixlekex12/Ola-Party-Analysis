package com.yy.hiyo.channel.module.recommend.v2.common;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class v0 extends a {

    @NotNull
    private final String a;

    @Nullable
    private final com.yy.appbase.recommend.bean.p b;

    public v0(@NotNull String r2, @Nullable com.yy.appbase.recommend.bean.p r3) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        super(null);
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @Nullable
    public final com.yy.appbase.recommend.bean.p b() {
        return this.b;
    }

    @NotNull
    public String toString() {
        return "OnMatchBtnClick(cid=" + this.a + ')';
    }
}
