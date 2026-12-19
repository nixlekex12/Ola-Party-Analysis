package com.yy.hiyo.pk.video.data.entity;

import biz.UserInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class j implements a {

    @NotNull
    private final UserInfo a;

    @NotNull
    private final UserInfo b;
    private final int c;
    private final long d;
    private final long f;
    private final int g;
    private final long h;

    public j(@NotNull UserInfo r2, @NotNull UserInfo r3, int r4, long r5, long r7, int r9, long r10) {
        Intrinsics.checkNotNullParameter(r2, "myInfo");
        Intrinsics.checkNotNullParameter(r3, "otherUser");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.f = r7;
        this.g = r9;
        this.h = r10;
    }

    public final long a() {
        return this.h;
    }

    public final long b() {
        return this.f;
    }

    @NotNull
    public final UserInfo c() {
        return this.a;
    }

    @NotNull
    public final UserInfo d() {
        return this.b;
    }

    public final int e() {
        return this.c;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof j) == true) goto L8;
        return false;
    L8:
        j r9 = (j) r8;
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
        if (this.f == r9.f) goto L24;
        return false;
    L24:
        if (this.g == r9.g) goto L27;
        return false;
    L27:
        if (this.h == r9.h) goto L29;
        return false;
    L29:
        return true;
    }

    public final long f() {
        return this.d;
    }

    public final int g() {
        return this.g;
    }

    public int hashCode() {
        return (((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.f)) * 31) + this.g) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.h);
    }

    @NotNull
    public String toString() {
        return "PkRecordUserInfo(myInfo=" + this.a + ", otherUser=" + this.b + ", pkRes=" + this.c + ", power=" + this.d + ", extra=" + this.f + ", type=" + this.g + ", createTime=" + this.h + ')';
    }
}
