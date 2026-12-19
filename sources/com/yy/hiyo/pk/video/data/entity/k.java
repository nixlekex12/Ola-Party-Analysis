package com.yy.hiyo.pk.video.data.entity;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class k {
    private final long a;
    private final long b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;
    private final long e;
    private final long f;

    @NotNull
    private final List<l> g;

    public k(long r2, long r4, @NotNull String r6, @NotNull String r7, long r8, long r10, @NotNull List<l> r12) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.ICON);
        Intrinsics.checkNotNullParameter(r7, "grayIcon");
        Intrinsics.checkNotNullParameter(r12, "reward");
        this.a = r2;
        this.b = r4;
        this.c = r6;
        this.d = r7;
        this.e = r8;
        this.f = r10;
        this.g = r12;
    }

    @NotNull
    public final String a() {
        return this.d;
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    public final long c() {
        return this.b;
    }

    @NotNull
    public final List<l> d() {
        return this.g;
    }

    public final long e() {
        return this.a;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof k) == true) goto L8;
        return false;
    L8:
        k r9 = (k) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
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
        if (this.f == r9.f) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.g, r9.g) == true) goto L29;
        return false;
    L29:
        return true;
    }

    public int hashCode() {
        return (((((((((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.e)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.f)) * 31) + this.g.hashCode();
    }

    @NotNull
    public String toString() {
        return "PkReward(stage=" + this.a + ", lv=" + this.b + ", icon=" + this.c + ", grayIcon=" + this.d + ", powerStart=" + this.e + ", powerEnd=" + this.f + ", reward=" + this.g + ')';
    }
}
