package com.yy.hiyo.channel.family;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements a {

    @NotNull
    private final String a;

    public c(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "text");
        this.a = r2;
    }

    @NotNull
    public final String a() {
        return this.a;
    }
}
