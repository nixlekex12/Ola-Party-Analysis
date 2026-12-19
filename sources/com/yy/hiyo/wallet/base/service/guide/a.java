package com.yy.hiyo.wallet.base.service.guide;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a {
    private final int a;
    private final long b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    @NotNull
    private String e;

    @NotNull
    private String f;

    @NotNull
    private String g;
    private boolean h;

    public a(int r2, long r3, @NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r5, "senderNick");
        Intrinsics.checkNotNullParameter(r6, "iconUrl");
        this.a = r2;
        this.b = r3;
        this.c = r5;
        this.d = r6;
        this.e = "";
        this.f = "";
        this.g = "";
    }

    @NotNull
    public final String a() {
        return this.e;
    }

    @NotNull
    public final String b() {
        return this.d;
    }

    @NotNull
    public final String c() {
        return this.f;
    }

    public final int d() {
        return this.a;
    }

    @NotNull
    public final String e() {
        return this.c;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof a) == true) goto L8;
        return false;
    L8:
        a r9 = (a) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r9.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r9.d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    @NotNull
    public final String f() {
        return this.g;
    }

    public final boolean g() {
        return this.h;
    }

    public final void h(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.e = r2;
    }

    public int hashCode() {
        return (((((this.a * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    public final void i(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public final void j(boolean r1) {
        this.h = r1;
    }

    public final void k(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }

    @NotNull
    public String toString() {
        return "PropGuideInfo(propId=" + this.a + ", senderUid=" + this.b + ", senderNick=" + this.c + ", iconUrl=" + this.d + ')';
    }
}
