package com.yy.hiyo.bbs.bussiness.publish.mention.data;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    @NotNull
    private String a;

    @NotNull
    private String b;
    private long c;
    private boolean d;

    public b() {
        this.a = "";
        this.b = "";
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.b;
    }

    public final boolean c() {
        return this.d;
    }

    public final long d() {
        return this.c;
    }

    public final void e(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public final void f(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void g(boolean r1) {
        this.d = r1;
    }

    public final void h(long r1) {
        this.c = r1;
    }
}
