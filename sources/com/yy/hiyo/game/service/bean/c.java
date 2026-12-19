package com.yy.hiyo.game.service.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    @NotNull
    private String a;

    public c() {
        this.a = "";
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    public final void b(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }
}
