package com.yy.hiyo.gamelist.home.statistics;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    @NotNull
    private final String a;
    private int b;
    private int c;

    public e(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        this.a = r2;
    }

    public final int a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    public final int c() {
        return this.b;
    }

    public final void d(int r1) {
        this.c = r1;
    }

    public final void e(int r1) {
        this.b = r1;
    }
}
