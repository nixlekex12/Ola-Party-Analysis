package com.yy.hiyo.channel.module.recommend.base.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {
    private final int a;

    @NotNull
    private final String b;

    public c(int r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "labelText");
        this.a = r2;
        this.b = r3;
    }

    public final int a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.b;
    }
}
