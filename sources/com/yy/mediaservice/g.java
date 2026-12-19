package com.yy.mediaservice;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public abstract class g extends e {

    @NotNull
    private final com.yy.mediaservice.room.a j;

    public g(@NotNull com.yy.mediaservice.room.a r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "mediaRoom");
        Intrinsics.checkNotNullParameter(r3, "cid");
        super(r3);
        this.j = r2;
    }

    @NotNull
    public final com.yy.mediaservice.room.a u() {
        return this.j;
    }
}
