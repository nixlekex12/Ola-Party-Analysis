package com.yy.hiyo.gamelist.home.data.repository;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
final class d {
    private final int a;
    private final int b;

    @NotNull
    private final String c;

    public d(int r2, int r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "name");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public final int a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    public final int c() {
        return this.b;
    }

    @NotNull
    public String toString() {
        return "{name: " + this.c + ", id: " + this.a + ", score: " + this.b + '}';
    }
}
