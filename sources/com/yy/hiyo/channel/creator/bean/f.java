package com.yy.hiyo.channel.creator.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f {
    private int a;

    @NotNull
    private String b;

    public f(int r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "tabName");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final String a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }
}
