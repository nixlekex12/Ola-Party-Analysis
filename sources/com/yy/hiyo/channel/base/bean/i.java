package com.yy.hiyo.channel.base.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class i {

    @NotNull
    private final String a;
    private int b;

    public i(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        this.a = r2;
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    public final void b(int r1) {
        this.b = r1;
    }
}
