package com.yy.hiyo.http;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
final class k {

    @Nullable
    private final String a;

    @Nullable
    private final String b;

    @NotNull
    private final String c;

    public k(@Nullable String r2, @Nullable String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "appId");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @NotNull
    public final String a() {
        return this.c;
    }

    @Nullable
    public final String b() {
        return this.a;
    }

    @Nullable
    public final String c() {
        return this.b;
    }
}
