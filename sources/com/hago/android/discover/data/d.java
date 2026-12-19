package com.hago.android.discover.data;

import com.yy.appbase.kvo.UserInfoKS;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements m {

    @NotNull
    private final String a;

    @NotNull
    private final UserInfoKS b;
    private final long c;
    private final float d;

    @NotNull
    private final String f;

    @NotNull
    private final String g;
    private final int h;

    @NotNull
    private final String i;
    private int j;

    public d(@NotNull String r2, @NotNull UserInfoKS r3, long r4, float r6, @NotNull String r7, @NotNull String r8, int r9, @NotNull String r10) {
        Intrinsics.checkNotNullParameter(r2, "medal");
        Intrinsics.checkNotNullParameter(r3, "user");
        Intrinsics.checkNotNullParameter(r7, "gameIcon");
        Intrinsics.checkNotNullParameter(r8, "gameName");
        Intrinsics.checkNotNullParameter(r10, "gid");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
        this.i = r10;
    }

    @NotNull
    public final String a() {
        return this.f;
    }

    @NotNull
    public final String b() {
        return this.g;
    }

    @NotNull
    public final String c() {
        return this.i;
    }

    public final int d() {
        return this.j;
    }

    @NotNull
    public final String e() {
        return this.a;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof d) == true) goto L8;
        return false;
    L8:
        d r9 = (d) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L18;
        return false;
    L18:
        if (Float.compare(this.d, r9.d) == 0) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f, r9.f) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.g, r9.g) == true) goto L27;
        return false;
    L27:
        if (this.h == r9.h) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.i, r9.i) == true) goto L32;
        return false;
    L32:
        return true;
    }

    public final long f() {
        return this.c;
    }

    @NotNull
    public final UserInfoKS g() {
        return this.b;
    }

    public final float h() {
        return this.d;
    }

    public int hashCode() {
        return (((((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31) + Float.floatToIntBits(this.d)) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31) + this.h) * 31) + this.i.hashCode();
    }

    public final void i(int r1) {
        this.j = r1;
    }

    @NotNull
    public String toString() {
        return "DiscoverGameItem(medal=" + this.a + ", user=" + this.b + ", playTime=" + this.c + ", winRate=" + this.d + ", gameIcon=" + this.f + ", gameName=" + this.g + ", gameMode=" + this.h + ", gid=" + this.i + ')';
    }
}
