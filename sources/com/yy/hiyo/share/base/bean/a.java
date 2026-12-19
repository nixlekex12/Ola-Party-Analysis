package com.yy.hiyo.share.base.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    @NotNull
    private final String a;

    @NotNull
    private final String b;
    private final int c;
    private final long d;

    @NotNull
    private final String e;
    private final long f;

    @NotNull
    private final String g;

    public a(@NotNull String r2, @NotNull String r3, int r4, long r5, @NotNull String r7, long r8, @NotNull String r10) {
        Intrinsics.checkNotNullParameter(r2, "otherName");
        Intrinsics.checkNotNullParameter(r3, "otherAvatar");
        Intrinsics.checkNotNullParameter(r7, "extend");
        Intrinsics.checkNotNullParameter(r10, "gid");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r7;
        this.f = r8;
        this.g = r10;
    }

    public final int a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.e;
    }

    @NotNull
    public final String c() {
        return this.g;
    }

    @NotNull
    public final String d() {
        return this.b;
    }

    @NotNull
    public final String e() {
        return this.a;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof a) == true) goto L8;
        return false;
    L8:
        a r9 = (a) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L18;
        return false;
    L18:
        if (this.d == r9.d) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r9.e) == true) goto L24;
        return false;
    L24:
        if (this.f == r9.f) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.g, r9.g) == true) goto L29;
        return false;
    L29:
        return true;
    }

    public final long f() {
        return this.d;
    }

    public final long g() {
        return this.f;
    }

    public int hashCode() {
        return (((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d)) * 31) + this.e.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.f)) * 31) + this.g.hashCode();
    }

    @NotNull
    public String toString() {
        return "GameCardShareParam(otherName=" + this.a + ", otherAvatar=" + this.b + ", bannerType=" + this.c + ", pkNum=" + this.d + ", extend=" + this.e + ", uid=" + this.f + ", gid=" + this.g + ')';
    }
}
