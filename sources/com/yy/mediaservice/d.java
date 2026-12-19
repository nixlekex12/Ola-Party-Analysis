package com.yy.mediaservice;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public abstract class d extends e {

    @NotNull
    private final z j;

    public d(@NotNull z r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "rtcComponent");
        Intrinsics.checkNotNullParameter(r3, "cid");
        super(r3);
        this.j = r2;
    }

    @NotNull
    public final z u() {
        return this.j;
    }

    public abstract void v(@NotNull com.yy.hiyo.voice.base.mediav1.bean.a r1);

    public abstract void w();
}
