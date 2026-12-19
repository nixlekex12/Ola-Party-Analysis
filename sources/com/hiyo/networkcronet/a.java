package com.hiyo.networkcronet;

import com.hiyo.grace.v;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class a {
    private final int a;
    private final int b;
    private final long c;
    private final long d;
    private final long e;
    private final int f;
    private final boolean g;
    private final boolean h;

    @Nullable
    private final v i;

    @Nullable
    private final com.hiyo.netlibbase.config.e j;
    private final boolean k;

    @Nullable
    private final List<String> l;
    private final boolean m;

    public a(int r4, int r5, long r6, long r8, long r10, int r12, boolean r13, boolean r14, @Nullable v r15, @Nullable com.hiyo.netlibbase.config.e r16, boolean r17, @Nullable List<String> r18, boolean r19) {
        this.a = r4;
        this.b = r5;
        this.c = r6;
        this.d = r8;
        this.e = r10;
        this.f = r12;
        this.g = r13;
        this.h = r14;
        this.i = r15;
        this.j = r16;
        this.k = r17;
        this.l = r18;
        this.m = r19;
    }

    public final long a() {
        return this.c;
    }

    @Nullable
    public final v b() {
        return this.i;
    }

    public final boolean c() {
        return this.g;
    }

    public final boolean d() {
        return this.h;
    }

    public final boolean e() {
        return this.m;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 == null) goto L8;
        Class<?> r2 = r8.getClass();
    L10:
        if (Intrinsics.c(a.class, r2) == true) goto L12;
        return false;
    L12:
        Intrinsics.f(r8, "null cannot be cast to non-null type com.hiyo.networkcronet.CronetKey");
        a r9 = (a) r8;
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
        if (Intrinsics.c(this.i, r9.i) == true) goto L40;
        return false;
    L40:
        if (Intrinsics.c(this.j, r9.j) == true) goto L43;
        return false;
    L43:
        if (this.k == r9.k) goto L46;
        return false;
    L46:
        if (Intrinsics.c(this.l, r9.l) == true) goto L49;
        return false;
    L49:
        if (this.m == r9.m) goto L51;
        return false;
    L51:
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

    @Nullable
    public final com.hiyo.netlibbase.config.e h() {
        return this.j;
    }

    public int hashCode() {
        int r0 = ((((((((((((((this.a * 31) + this.b) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.e)) * 31) + this.f) * 31) + androidx.privacysandbox.ads.adservices.adid.a.a(this.g)) * 31) + androidx.privacysandbox.ads.adservices.adid.a.a(this.h)) * 31;
        v r1 = this.i;
        int r2 = 0;
        if (r1 == null) goto L5;
        int r3 = r1.hashCode();
    L6:
        int r4 = (r0 + r3) * 31;
        com.hiyo.netlibbase.config.e r5 = this.j;
        if (r5 == null) goto L9;
        int r6 = r5.hashCode();
    L10:
        int r7 = (((r4 + r6) * 31) + androidx.privacysandbox.ads.adservices.adid.a.a(this.k)) * 31;
        List<String> r8 = this.l;
        if (r8 == null) goto L14;
        r2 = r8.hashCode();
    L14:
        return ((r7 + r2) * 31) + androidx.privacysandbox.ads.adservices.adid.a.a(this.m);
    L9:
        r6 = 0;
        goto L10
    L5:
        r3 = 0;
        goto L6
    }

    public final long i() {
        return this.d;
    }

    public final boolean j() {
        return this.k;
    }

    @Nullable
    public final List<String> k() {
        return this.l;
    }

    public final int l() {
        return this.f;
    }

    public final long m() {
        return this.e;
    }

    @NotNull
    public String toString() {
        return "CronetKey(maxRequestCount=" + this.a + ", maxRequestCountPerHost=" + this.b + ", connectTimeout=" + this.c + ", readTimeout=" + this.d + ", writeTimeout=" + this.e + ", websocketBuffer=" + this.f + ", enableCache=" + this.g + ", enableHttp2=" + this.h + ", trustAllCert=" + this.k + ", trustHosts=" + this.l + ", enableNativeTimeout=" + this.m + ')';
    }
}
