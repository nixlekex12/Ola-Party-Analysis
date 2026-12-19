package com.joyy.hagorpc;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class t {

    @NotNull
    private final String a;
    private final long b;

    @NotNull
    private final byte[] c;

    public t(@NotNull String r2, long r3, @NotNull byte[] r5) {
        Intrinsics.checkNotNullParameter(r2, "sname");
        Intrinsics.checkNotNullParameter(r5, "payload");
        this.a = r2;
        this.b = r3;
        this.c = r5;
    }

    @NotNull
    public final byte[] a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    public final long c() {
        return this.b;
    }
}
