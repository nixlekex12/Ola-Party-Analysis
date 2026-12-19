package com.yy.mediaservice;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public abstract class f extends h {

    @NotNull
    private final com.yy.mediaservice.room.a c;
    private final long d;

    @NotNull
    private final String e;

    public f(@NotNull com.yy.mediaservice.room.a r2, long r3, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r2, "mediaRoom");
        Intrinsics.checkNotNullParameter(r5, "cid");
        this.c = r2;
        this.d = r3;
        this.e = r5;
    }

    public abstract void l();

    @NotNull
    public final com.yy.mediaservice.room.a m() {
        return this.c;
    }
}
