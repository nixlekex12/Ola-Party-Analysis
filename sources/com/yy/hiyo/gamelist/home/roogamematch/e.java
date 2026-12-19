package com.yy.hiyo.gamelist.home.roogamematch;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
final class e {

    @NotNull
    private final RequestState a;

    public e(@NotNull RequestState r2) {
        Intrinsics.checkNotNullParameter(r2, "requestState");
        this.a = r2;
    }

    @NotNull
    public final RequestState a() {
        return this.a;
    }
}
