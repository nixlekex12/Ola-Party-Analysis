package com.yy.hago.gamesdk.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata
public final class e {

    @NotNull
    private final String a;

    @NotNull
    private final String b;
    private final int c;

    @NotNull
    private final String d;

    @NotNull
    private final String e;

    @NotNull
    private final String f;

    @NotNull
    private final String g;
    private final long h;

    public e(@NotNull String r2, @NotNull String r3, int r4, @NotNull String r5, @NotNull String r6, @NotNull String r7, @NotNull String r8, long r9) {
        Intrinsics.g(r2, "nickName");
        Intrinsics.g(r3, "avatarUrl");
        Intrinsics.g(r5, "country");
        Intrinsics.g(r6, "province");
        Intrinsics.g(r7, "city");
        Intrinsics.g(r8, "language");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
    }

    @NotNull
    public final String a() {
        return this.b;
    }

    @NotNull
    public final String b() {
        return this.f;
    }

    @NotNull
    public final String c() {
        return this.d;
    }

    public final int d() {
        return this.c;
    }

    @NotNull
    public final String e() {
        return this.g;
    }

    @NotNull
    public final String f() {
        return this.a;
    }

    @NotNull
    public final String g() {
        return this.e;
    }

    public final long h() {
        return this.h;
    }
}
