package com.yy.hiyo.cp.base.bean;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class g {
    private final boolean a;

    @NotNull
    private final a b;

    @NotNull
    private final String c;
    private final long d;

    @NotNull
    private final String e;
    private final long f;

    @NotNull
    private final String g;

    @NotNull
    private final String h;

    @NotNull
    private final List<String> i;
    private final long j;
    private final boolean k;

    public static final class a {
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

        public a(long r2, long r4, @NotNull String r6, @NotNull String r7, @NotNull String r8, @NotNull String r9) {
            Intrinsics.checkNotNullParameter(r6, "labelBg");
            Intrinsics.checkNotNullParameter(r7, "labelText");
            Intrinsics.checkNotNullParameter(r8, "cpBg");
            Intrinsics.checkNotNullParameter(r9, "priceCpBg");
            this.a = r2;
            this.b = r4;
            this.c = r6;
            this.d = r7;
            this.e = r8;
            this.f = r9;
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
            if (Intrinsics.c(this.d, r9.d) == true) goto L21;
            return false;
        L21:
            if (Intrinsics.c(this.e, r9.e) == true) goto L24;
            return false;
        L24:
            if (Intrinsics.c(this.f, r9.f) == true) goto L26;
            return false;
        L26:
            return true;
        }

        public int hashCode() {
            return (((((((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode();
        }

        @NotNull
        public String toString() {
            return "CoupleInfo(cpNum=" + this.a + ", cpLevel=" + this.b + ", labelBg=" + this.c + ", labelText=" + this.d + ", cpBg=" + this.e + ", priceCpBg=" + this.f + ')';
        }
    }

    public g(boolean r2, @NotNull a r3, @NotNull String r4, long r5, @NotNull String r7, long r8, @NotNull String r10, @NotNull String r11, @NotNull List<String> r12, long r13, boolean r15) {
        Intrinsics.checkNotNullParameter(r3, "cpInfo");
        Intrinsics.checkNotNullParameter(r4, "myUserAvatar");
        Intrinsics.checkNotNullParameter(r7, "cpUserAvatar");
        Intrinsics.checkNotNullParameter(r10, "cpName");
        Intrinsics.checkNotNullParameter(r11, "jumpUrl");
        Intrinsics.checkNotNullParameter(r12, "otherAvatar");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r7;
        this.f = r8;
        this.g = r10;
        this.h = r11;
        this.i = r12;
        this.j = r13;
        this.k = r15;
    }

    @NotNull
    public final a a() {
        return this.b;
    }

    @NotNull
    public final String b() {
        return this.g;
    }

    public final long c() {
        return this.j;
    }

    @NotNull
    public final String d() {
        return this.e;
    }

    public final long e() {
        return this.f;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof g) == true) goto L8;
        return false;
    L8:
        g r9 = (g) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r9.c) == true) goto L18;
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
        if (Intrinsics.c(this.g, r9.g) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.h, r9.h) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.i, r9.i) == true) goto L36;
        return false;
    L36:
        if (this.j == r9.j) goto L39;
        return false;
    L39:
        if (this.k == r9.k) goto L41;
        return false;
    L41:
        return true;
    }

    public final boolean f() {
        return this.k;
    }

    @NotNull
    public final String g() {
        return this.h;
    }

    @NotNull
    public final String h() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v21, types: [int] */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public int hashCode() {
        boolean r0 = this.a;
        ?? r1 = 1;
        ?? r2 = r0;
        if (r0 == false) goto L5;
        r2 = 1;
    L5:
        int r3 = ((((((((((((((((((r2 * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d)) * 31) + this.e.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.f)) * 31) + this.g.hashCode()) * 31) + this.h.hashCode()) * 31) + this.i.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.j)) * 31;
        boolean r4 = this.k;
        if (r4 == true) goto L10;
        r1 = r4;
    L10:
        return r3 + r1;
    }

    @NotNull
    public final List<String> i() {
        return this.i;
    }

    public final boolean j() {
        return this.a;
    }

    @NotNull
    public String toString() {
        return "ProfileCpData(isShow=" + this.a + ", cpInfo=" + this.b + ", myUserAvatar=" + this.c + ", myUid=" + this.d + ", cpUserAvatar=" + this.e + ", cpUserUid=" + this.f + ", cpName=" + this.g + ", jumpUrl=" + this.h + ", otherAvatar=" + this.i + ", cpPrice=" + this.j + ", hasCp=" + this.k + ')';
    }
}
