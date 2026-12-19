package com.yy.base.taskexecutor.monitor;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class l {

    @NotNull
    private final String a;
    private final long b;

    public l(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "name");
        this.a = r3;
        this.b = System.currentTimeMillis();
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    public final long b() {
        return this.b;
    }
}
