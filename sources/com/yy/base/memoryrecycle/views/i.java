package com.yy.base.memoryrecycle.views;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public abstract class i implements Runnable {

    @NotNull
    private final String a;

    public i(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "name");
        this.a = r2;
    }

    @NotNull
    public final String a() {
        return this.a;
    }
}
