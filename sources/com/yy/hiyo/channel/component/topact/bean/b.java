package com.yy.hiyo.channel.component.topact.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @Nullable
    private String a;

    @Nullable
    private String b;

    @Nullable
    private String c;

    @Nullable
    private String d;

    @Nullable
    private Float e;

    @Nullable
    private Long f;

    @Nullable
    private Long g;

    @Nullable
    private String h;
    private long i;

    @Nullable
    private a j;

    @Nullable
    private Boolean k;
    private long l;

    @NotNull
    private String m;
    private long n;
    private long o;
    private long p;

    public static final class a {

        @Nullable
        private String a;

        @Nullable
        private String b;

        @Nullable
        private Long c;

        public a(@Nullable String r1, @Nullable String r2, @Nullable Long r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Nullable
        public final Long a() {
            return this.c;
        }

        @Nullable
        public final String b() {
            return this.a;
        }

        @Nullable
        public final String c() {
            return this.b;
        }

        public boolean equals(@Nullable Object r4) {
            if ((r4 instanceof a) == true) goto L5;
            return false;
        L5:
            a r5 = (a) r4;
            if (Intrinsics.c(r5.a, this.a) == true) goto L8;
            return false;
        L8:
            if (Intrinsics.c(r5.b, this.b) == true) goto L10;
            return false;
        L10:
            if (Intrinsics.c(r5.c, this.c) == false) goto L15;
            return true;
        L15:
            return false;
        }

        public int hashCode() {
            String r0 = this.a;
            int r1 = 0;
            if (r0 != null) goto L5;
            int r2 = 0;
        L6:
            int r3 = r2 * 31;
            String r4 = this.b;
            if (r4 != null) goto L9;
            int r5 = 0;
        L10:
            int r6 = (r3 + r5) * 31;
            Long r7 = this.c;
            if (r7 == null) goto L15;
            r1 = r7.hashCode();
        L15:
            return r6 + r1;
        L9:
            r5 = r4.hashCode();
            goto L10
        L5:
            r2 = r0.hashCode();
            goto L6
        }

        @NotNull
        public String toString() {
            return "TemporaryInfo(picUrl=" + this.a + ", tipMsg=" + this.b + ", expire=" + this.c + ')';
        }
    }

    public b(@Nullable String r5, @Nullable String r6, @Nullable String r7, @Nullable String r8, @Nullable Float r9, @Nullable Long r10, @Nullable Long r11, @Nullable String r12, long r13, @Nullable a r15, @Nullable Boolean r16, long r17, @NotNull String r19, long r20, long r22, long r24) {
        Intrinsics.checkNotNullParameter(r19, "svgaUrl");
        this.a = r5;
        this.b = r6;
        this.c = r7;
        this.d = r8;
        this.e = r9;
        this.f = r10;
        this.g = r11;
        this.h = r12;
        this.i = r13;
        this.j = r15;
        this.k = r16;
        this.l = r17;
        this.m = r19;
        this.n = r20;
        this.o = r22;
        this.p = r24;
    }

    public final long a() {
        return this.l;
    }

    @Nullable
    public final Long b() {
        return this.g;
    }

    @Nullable
    public final String c() {
        return this.b;
    }

    @Nullable
    public final String d() {
        return this.d;
    }

    @Nullable
    public final String e() {
        return this.c;
    }

    public boolean equals(@Nullable Object r7) {
        if ((r7 instanceof b) == true) goto L5;
        return false;
    L5:
        b r8 = (b) r7;
        if (Intrinsics.c(r8.a, this.a) == true) goto L8;
        return false;
    L8:
        if (Intrinsics.c(r8.b, this.b) == true) goto L10;
        return false;
    L10:
        if (Intrinsics.c(r8.c, this.c) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(r8.d, this.d) == true) goto L14;
        return false;
    L14:
        if (Intrinsics.b(r8.e, this.e) == true) goto L16;
        return false;
    L16:
        if (Intrinsics.c(r8.f, this.f) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(r8.g, this.g) == true) goto L20;
        return false;
    L20:
        if (Intrinsics.c(r8.h, this.h) == true) goto L22;
        return false;
    L22:
        if (r8.i == this.i) goto L24;
        return false;
    L24:
        if (Intrinsics.c(r8.j, this.j) == true) goto L26;
        return false;
    L26:
        if (Intrinsics.c(r8.k, this.k) == true) goto L28;
        return false;
    L28:
        if (r8.l == this.l) goto L30;
        return false;
    L30:
        if (Intrinsics.c(r8.m, this.m) == true) goto L32;
        return false;
    L32:
        if (r8.n == this.n) goto L34;
        return false;
    L34:
        if (r8.o == this.o) goto L36;
        return false;
    L36:
        if (r8.p != this.p) goto L54;
        return true;
    L54:
        return false;
    }

    @Nullable
    public final Float f() {
        return this.e;
    }

    @Nullable
    public final Long g() {
        return this.f;
    }

    @Nullable
    public final String h() {
        return this.a;
    }

    public int hashCode() {
        String r0 = this.a;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = r2 * 31;
        String r4 = this.b;
        if (r4 != null) goto L9;
        int r5 = 0;
    L10:
        int r6 = (r3 + r5) * 31;
        String r7 = this.c;
        if (r7 != null) goto L13;
        int r8 = 0;
    L14:
        int r9 = (r6 + r8) * 31;
        String r10 = this.d;
        if (r10 != null) goto L17;
        int r11 = 0;
    L18:
        int r12 = (r9 + r11) * 31;
        Float r13 = this.e;
        if (r13 != null) goto L21;
        int r14 = 0;
    L22:
        int r15 = (r12 + r14) * 31;
        Long r16 = this.f;
        if (r16 != null) goto L25;
        int r17 = 0;
    L26:
        int r18 = (r15 + r17) * 31;
        Long r19 = this.g;
        if (r19 != null) goto L29;
        int r20 = 0;
    L30:
        int r21 = (r18 + r20) * 31;
        String r22 = this.h;
        if (r22 != null) goto L33;
        int r23 = 0;
    L34:
        int r24 = (((r21 + r23) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.i)) * 31;
        a r25 = this.j;
        if (r25 != null) goto L37;
        int r26 = 0;
    L38:
        int r27 = (r24 + r26) * 31;
        Boolean r28 = this.k;
        if (r28 == null) goto L43;
        r1 = r28.hashCode();
    L43:
        return ((((((((((r27 + r1) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.l)) * 31) + this.m.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.n)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.o)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.p);
    L37:
        r26 = r25.hashCode();
        goto L38
    L33:
        r23 = r22.hashCode();
        goto L34
    L29:
        r20 = r19.hashCode();
        goto L30
    L25:
        r17 = r16.hashCode();
        goto L26
    L21:
        r14 = r13.hashCode();
        goto L22
    L17:
        r11 = r10.hashCode();
        goto L18
    L13:
        r8 = r7.hashCode();
        goto L14
    L9:
        r5 = r4.hashCode();
        goto L10
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    public final long i() {
        return this.n;
    }

    @NotNull
    public final String j() {
        return this.m;
    }

    public final long k() {
        return this.p;
    }

    public final long l() {
        return this.o;
    }

    @Nullable
    public final a m() {
        return this.j;
    }

    public final long n() {
        return this.i;
    }

    @Nullable
    public final String o() {
        return this.h;
    }

    @Nullable
    public final Boolean p() {
        return this.k;
    }

    @NotNull
    public String toString() {
        return "EntranceBroInfo(roomId=" + this.a + ", jumpUrl=" + this.b + ", picUrl=" + this.c + ", msg=" + this.d + ", rate=" + this.e + ", rateType=" + this.f + ", giftType=" + this.g + ", tipMsg=" + this.h + ", tipExpire=" + this.i + ", temporaryInfo=" + this.j + ", isOpen=" + this.k + ", countDown=" + this.l + ", svgaUrl=" + this.m + ", svgaRepeat=" + this.n + ", sweepType=" + this.o + ", sweepRepeat=" + this.p + ')';
    }
}
