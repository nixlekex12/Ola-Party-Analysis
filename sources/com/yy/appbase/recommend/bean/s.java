package com.yy.appbase.recommend.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class s {
    private final long a;
    private final long b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    @NotNull
    private final String e;

    @NotNull
    private final String f;
    private final long g;
    private final boolean h;

    public s(long r2, long r4, @NotNull String r6, @NotNull String r7, @NotNull String r8, @NotNull String r9, long r10, boolean r12) {
        Intrinsics.checkNotNullParameter(r6, "nickname");
        Intrinsics.checkNotNullParameter(r7, "avatar");
        Intrinsics.checkNotNullParameter(r8, "birthday");
        Intrinsics.checkNotNullParameter(r9, "countryCode");
        this.a = r2;
        this.b = r4;
        this.c = r6;
        this.d = r7;
        this.e = r8;
        this.f = r9;
        this.g = r10;
        this.h = r12;
    }

    @NotNull
    public final String a() {
        return this.d;
    }

    @NotNull
    public final String b() {
        return this.e;
    }

    @NotNull
    public final String c() {
        return this.f;
    }

    public final long d() {
        return this.g;
    }

    public final long e() {
        return this.b;
    }

    @NotNull
    public final String f() {
        return this.c;
    }

    public final boolean g() {
        return this.h;
    }

    public final long h() {
        return this.a;
    }
}
