package com.yy.hiyo.channel.base.bean;

import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.family.FamilyLvConf;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class z {
    private final int a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;
    private final long e;

    @NotNull
    private final androidx.lifecycle.t<FamilyLvConf> f;
    private final int g;
    private final int h;

    public z(int r2, @NotNull String r3, @NotNull String r4, @NotNull String r5, long r6, @NotNull androidx.lifecycle.t<FamilyLvConf> r8, int r9, int r10) {
        Intrinsics.checkNotNullParameter(r3, "fid");
        Intrinsics.checkNotNullParameter(r4, "name");
        Intrinsics.checkNotNullParameter(r5, "avatar");
        Intrinsics.checkNotNullParameter(r8, "config");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r8;
        this.g = r9;
        this.h = r10;
    }

    @NotNull
    public final String a() {
        return this.d;
    }

    @NotNull
    public final androidx.lifecycle.t<FamilyLvConf> b() {
        return this.f;
    }

    public final long c() {
        return this.e;
    }

    @NotNull
    public final String d() {
        return this.b;
    }

    public final int e() {
        return this.a;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof z) == true) goto L8;
        return false;
    L8:
        z r9 = (z) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r9.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r9.d) == true) goto L21;
        return false;
    L21:
        if (this.e == r9.e) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f, r9.f) == true) goto L27;
        return false;
    L27:
        if (this.g == r9.g) goto L30;
        return false;
    L30:
        if (this.h == r9.h) goto L32;
        return false;
    L32:
        return true;
    }

    public final int f() {
        return this.g;
    }

    public final int g() {
        return this.h;
    }

    @NotNull
    public final String h() {
        return this.c;
    }

    public int hashCode() {
        return (((((((((((((this.a * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.e)) * 31) + this.f.hashCode()) * 31) + this.g) * 31) + this.h;
    }

    @NotNull
    public String toString() {
        return "FamilyInfoBean(lv=" + this.a + ", fid=" + this.b + ", name=" + this.c + ", avatar=" + this.d + ", familyScore=" + this.e + ", config=" + this.f + ", memberCount=" + this.g + ", memberLimit=" + this.h + ')';
    }
}
