package com.hiyo.grace;

import com.inmobi.commons.core.configs.CrashConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class u0 {
    private final long a;
    private final long b;
    private final long c;
    private final long d;

    @Nullable
    private final b e;

    @Nullable
    private final v f;
    private final long g;
    private final boolean h;
    private final boolean i;
    private final int j;
    private final int k;

    @NotNull
    private final c0 l;

    @NotNull
    private final c0 m;

    @Nullable
    private final c0 n;

    @NotNull
    private final c0 o;

    @Metadata
    public static final class a {
        private long a;
        private long b;
        private long c;
        private long d;

        @Nullable
        private v e;
        private boolean f;
        private long g;

        @Nullable
        private b h;

        @Nullable
        private c0 i;

        @Nullable
        private c0 j;

        @Nullable
        private c0 k;

        @Nullable
        private c0 l;
        private int m;
        private int n;
        private boolean o;

        public a() {
            this.a = CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
            this.m = 5;
            this.n = 64;
            this.o = true;
        }

        public a(@NotNull u0 r3) {
            Intrinsics.checkNotNullParameter(r3, "config");
            this.a = CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
            this.m = 5;
            this.n = 64;
            this.o = true;
            this.a = r3.e();
            this.b = r3.b();
            this.c = r3.m();
            this.d = r3.n();
            this.e = r3.d();
            this.f = r3.o();
            this.g = r3.j();
            this.h = r3.c();
            this.i = r3.a();
            this.j = r3.k();
            this.k = r3.l();
            this.l = r3.g();
            this.m = r3.i();
            this.n = r3.h();
        }

        @NotNull
        public final u0 a() {
            return new u0(this.i, this.j, this.k, this.l, this.a, this.b, this.c, this.d, this.h, this.e, this.g, this.f, this.o, this.n, this.m, null);
        }

        @NotNull
        public final a b(@Nullable c0 r1) {
            this.i = r1;
            return this;
        }

        @NotNull
        public final a c(long r1) {
            this.b = r1;
            return this;
        }

        @NotNull
        public final a d(int r2, int r3) {
            int r4 = r3 / 60000;
            if (r4 > 0) goto L5;
            r4 = 1;
        L5:
            this.h = new b(r2, r4);
            return this;
        }

        @NotNull
        public final a e(@Nullable v r1) {
            this.e = r1;
            return this;
        }

        @NotNull
        public final a f(boolean r1) {
            this.o = r1;
            return this;
        }

        @NotNull
        public final a g(long r1) {
            this.g = r1;
            return this;
        }

        @NotNull
        public final a h(@Nullable c0 r1) {
            this.j = r1;
            return this;
        }

        @NotNull
        public final a i(@Nullable c0 r1) {
            this.k = r1;
            return this;
        }

        @NotNull
        public final a j(long r1) {
            this.c = r1;
            return this;
        }

        @NotNull
        public final a k(long r1) {
            this.d = r1;
            return this;
        }
    }

    @Metadata
    public static final class b {
        private final int a;
        private final int b;

        public b(int r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        public final int a() {
            return this.b;
        }

        public final int b() {
            return this.a;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L5;
            return true;
        L5:
            Intrinsics.f(r5, "null cannot be cast to non-null type com.hiyo.grace.NetworkGeneralConfig.ConnectionPoolParam");
            b r6 = (b) r5;
            if (this.a == r6.a) goto L9;
        L7:
            return false;
        L9:
            if (this.b != r6.b) goto L7;
            return true;
        }

        public int hashCode() {
            int r0 = this.a * 31;
            int r1 = this.b;
            return r0 + (r1 ^ (r1 >>> 32));
        }

        @NotNull
        public String toString() {
            return "ConnectionPoolParam{maxIdleConnections=" + this.a + ", keepAliveDuration=" + this.b + '}';
        }
    }

    private u0(c0 r4, c0 r5, c0 r6, c0 r7, long r8, long r10, long r12, long r14, b r16, v r17, long r18, boolean r20, boolean r21, int r22, int r23) {
        this.a = r8;
        this.b = r10;
        this.c = r12;
        this.d = r14;
        this.e = r16;
        this.f = r17;
        this.g = r18;
        this.h = r20;
        this.i = r21;
        this.j = r22;
        this.k = r23;
        if (r5 != null) goto L5;
        c0 r1 = new r();
    L6:
        this.l = r1;
        if (r6 != null) goto L9;
        c0 r2 = new s();
    L10:
        this.m = r2;
        this.n = r4;
        if (r7 != null) goto L13;
        c0 r3 = new k();
    L14:
        this.o = r3;
        return;
    L13:
        r3 = r7;
        goto L14
    L9:
        r2 = r6;
        goto L10
    L5:
        r1 = r5;
        goto L6
    }

    public /* synthetic */ u0(c0 r1, c0 r2, c0 r3, c0 r4, long r5, long r7, long r9, long r11, b r13, v r14, long r15, boolean r17, boolean r18, int r19, int r20, DefaultConstructorMarker r21) {
        this(r1, r2, r3, r4, r5, r7, r9, r11, r13, r14, r15, r17, r18, r19, r20);
    }

    @Nullable
    public final c0 a() {
        return this.n;
    }

    public final long b() {
        return this.b;
    }

    @Nullable
    public final b c() {
        return this.e;
    }

    @Nullable
    public final v d() {
        return this.f;
    }

    public final long e() {
        return this.a;
    }

    public boolean equals(@Nullable Object r7) {
        if (this != r7) goto L5;
        return true;
    L5:
        Intrinsics.f(r7, "null cannot be cast to non-null type com.hiyo.grace.NetworkGeneralConfig");
        u0 r8 = (u0) r7;
        if (this.a == r8.a) goto L9;
        return false;
    L9:
        if (this.b == r8.b) goto L12;
        return false;
    L12:
        if (this.c == r8.c) goto L15;
        return false;
    L15:
        if (this.d == r8.d) goto L18;
        return false;
    L18:
        if (this.g == r8.g) goto L21;
        return false;
    L21:
        if (com.hiyo.grace.common.a.f(this.f, r8.f) == true) goto L24;
        return false;
    L24:
        if (com.hiyo.grace.common.a.f(g(), r8.g()) == true) goto L27;
        return false;
    L27:
        if (com.hiyo.grace.common.a.f(a(), r8.a()) == true) goto L30;
        return false;
    L30:
        if (com.hiyo.grace.common.a.f(l(), r8.l()) == true) goto L33;
        return false;
    L33:
        if (com.hiyo.grace.common.a.f(k(), r8.k()) == true) goto L36;
        return false;
    L36:
        return com.hiyo.grace.common.a.f(this.e, r8.e);
    }

    public final boolean f() {
        return this.i;
    }

    @NotNull
    public final c0 g() {
        return this.o;
    }

    public final int h() {
        return this.j;
    }

    public int hashCode() {
        int r0 = ((((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d)) * 31;
        v r1 = this.f;
        int r2 = 0;
        if (r1 == null) goto L5;
        int r3 = r1.hashCode();
    L6:
        int r4 = (r0 + r3) * 31;
        b r5 = this.e;
        if (r5 == null) goto L9;
        int r6 = r5.hashCode();
    L10:
        int r7 = (((r4 + r6) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.g)) * 31;
        c0 r8 = this.n;
        if (r8 == null) goto L14;
        r2 = r8.hashCode();
    L14:
        return ((((((r7 + r2) * 31) + this.l.hashCode()) * 31) + this.m.hashCode()) * 31) + this.o.hashCode();
    L9:
        r6 = 0;
        goto L10
    L5:
        r3 = 0;
        goto L6
    }

    public final int i() {
        return this.k;
    }

    public final long j() {
        return this.g;
    }

    @NotNull
    public final c0 k() {
        return this.l;
    }

    @NotNull
    public final c0 l() {
        return this.m;
    }

    public final long m() {
        return this.c;
    }

    public final long n() {
        return this.d;
    }

    public final boolean o() {
        return this.h;
    }

    @NotNull
    public final a p() {
        return new a(this);
    }
}
