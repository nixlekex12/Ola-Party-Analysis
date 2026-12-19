package com.hiyo.networkokhttp;

import com.hiyo.grace.u0;
import com.hiyo.grace.v;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class e {
    private final int a;
    private final int b;
    private final long c;
    private final long d;
    private final long e;
    private final long f;
    private final boolean g;
    private final boolean h;
    private final boolean i;

    @Nullable
    private final List<String> j;

    @Nullable
    private final v k;

    @NotNull
    private final u0.b l;
    private final boolean m;
    private final boolean n;

    public e(int r5, int r6, long r7, long r9, long r11, long r13, boolean r15, boolean r16, boolean r17, @Nullable List<String> r18, @Nullable v r19, @NotNull u0.b r20, boolean r21, boolean r22) {
        Intrinsics.checkNotNullParameter(r20, "connectionPoolParam");
        this.a = r5;
        this.b = r6;
        this.c = r7;
        this.d = r9;
        this.e = r11;
        this.f = r13;
        this.g = r15;
        this.h = r16;
        this.i = r17;
        this.j = r18;
        this.k = r19;
        this.l = r20;
        this.m = r21;
        this.n = r22;
    }

    public final long a() {
        return this.c;
    }

    @Nullable
    public final v b() {
        return this.k;
    }

    public final boolean c() {
        return this.m;
    }

    public final boolean d() {
        return this.h;
    }

    public final boolean e() {
        return this.n;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 == null) goto L8;
        Class<?> r2 = r8.getClass();
    L10:
        if (Intrinsics.c(e.class, r2) == true) goto L12;
        return false;
    L12:
        Intrinsics.f(r8, "null cannot be cast to non-null type com.hiyo.networkokhttp.OkHttpKey");
        e r9 = (e) r8;
        if (this.a == r9.a) goto L16;
        return false;
    L16:
        if (this.b == r9.b) goto L19;
        return false;
    L19:
        if (this.c == r9.c) goto L22;
        return false;
    L22:
        if (this.d == r9.d) goto L25;
        return false;
    L25:
        if (this.e == r9.e) goto L28;
        return false;
    L28:
        if (this.f == r9.f) goto L31;
        return false;
    L31:
        if (this.g == r9.g) goto L34;
        return false;
    L34:
        if (this.h == r9.h) goto L37;
        return false;
    L37:
        if (this.i == r9.i) goto L40;
        return false;
    L40:
        if (Intrinsics.c(this.j, r9.j) == true) goto L43;
        return false;
    L43:
        if (Intrinsics.c(this.k, r9.k) == true) goto L46;
        return false;
    L46:
        if (Intrinsics.c(this.l, r9.l) == true) goto L49;
        return false;
    L49:
        if (this.m == r9.m) goto L52;
        return false;
    L52:
        if (this.n == r9.n) goto L54;
        return false;
    L54:
        return true;
    L8:
        r2 = null;
        goto L10
    }

    public final int f() {
        return this.a;
    }

    public final int g() {
        return this.b;
    }

    public final long h() {
        return this.d;
    }

    public int hashCode() {
        int r0 = ((((((((((((((((this.a * 31) + this.b) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.e)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.f)) * 31) + androidx.privacysandbox.ads.adservices.adid.a.a(this.g)) * 31) + androidx.privacysandbox.ads.adservices.adid.a.a(this.h)) * 31) + androidx.privacysandbox.ads.adservices.adid.a.a(this.i)) * 31;
        List<String> r1 = this.j;
        int r2 = 0;
        if (r1 == null) goto L5;
        int r3 = r1.hashCode();
    L6:
        int r4 = (r0 + r3) * 31;
        v r5 = this.k;
        if (r5 == null) goto L10;
        r2 = r5.hashCode();
    L10:
        return ((((((r4 + r2) * 31) + this.l.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adid.a.a(this.m)) * 31) + androidx.privacysandbox.ads.adservices.adid.a.a(this.n);
    L5:
        r3 = 0;
        goto L6
    }

    public final boolean i() {
        return this.i;
    }

    @Nullable
    public final List<String> j() {
        return this.j;
    }

    public final long k() {
        return this.e;
    }

    @NotNull
    public String toString() {
        return "OkHttpKey(maxRequestCount=" + this.a + ", maxRequestCountPerHost=" + this.b + ", connectTimeout=" + this.c + ", readTimeout=" + this.d + ", writeTimeout=" + this.e + ", pingInterval=" + this.f + ", tlsV3=" + this.g + ", enableHttp2=" + this.h + ", trustAllCert=" + this.i + ", trustHosts=" + this.j + ", connectionPoolParam=" + this.l + ", enableCache=" + this.m + ", followRedirects=" + this.n + ')';
    }
}
