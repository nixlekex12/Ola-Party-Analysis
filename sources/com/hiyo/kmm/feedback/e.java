package com.hiyo.kmm.feedback;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class e {

    @NotNull
    private final String a;
    private final long b;

    @NotNull
    private final String c;

    @NotNull
    private final g d;

    @NotNull
    private final i e;

    @NotNull
    private final h f;
    private final long g;
    private final int h;

    @Metadata
    public static final class a {

        @NotNull
        private final String a;
        private long b;

        @NotNull
        private String c;

        @NotNull
        private g d;

        @NotNull
        private i e;

        @NotNull
        private h f;
        private long g;
        private int h;

        public a(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "appId");
            this.a = r3;
            this.b = 10485760;
            this.c = "https://imobfeedback.duowan.com/userFeedbackSec";
            this.d = new com.hiyo.kmm.feedback.a();
            this.e = new c();
            this.f = new b();
            this.g = 259200000;
            this.h = 3;
        }

        @NotNull
        public final e a() {
            return new e(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h);
        }

        @NotNull
        public final a b(@NotNull g r2) {
            Intrinsics.checkNotNullParameter(r2, "value");
            this.d = r2;
            return this;
        }

        @NotNull
        public final a c(@NotNull h r2) {
            Intrinsics.checkNotNullParameter(r2, "value");
            this.f = r2;
            return this;
        }

        @NotNull
        public final a d(@NotNull i r2) {
            Intrinsics.checkNotNullParameter(r2, "value");
            this.e = r2;
            return this;
        }

        @NotNull
        public final a e(long r1) {
            this.b = r1;
            return this;
        }

        @NotNull
        public final a f(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "value");
            this.c = r2;
            return this;
        }
    }

    public e(@NotNull String r2, long r3, @NotNull String r5, @NotNull g r6, @NotNull i r7, @NotNull h r8, long r9, int r11) {
        Intrinsics.checkNotNullParameter(r2, "appId");
        Intrinsics.checkNotNullParameter(r5, "postUrl");
        Intrinsics.checkNotNullParameter(r6, "executor");
        Intrinsics.checkNotNullParameter(r7, "logger");
        Intrinsics.checkNotNullParameter(r8, "httpClient");
        this.a = r2;
        this.b = r3;
        this.c = r5;
        this.d = r6;
        this.e = r7;
        this.f = r8;
        this.g = r9;
        this.h = r11;
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    public final long b() {
        return this.g;
    }

    @NotNull
    public final g c() {
        return this.d;
    }

    @NotNull
    public final h d() {
        return this.f;
    }

    @NotNull
    public final i e() {
        return this.e;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof e) == true) goto L8;
        return false;
    L8:
        e r9 = (e) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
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
        return this.h;
    }

    public final long g() {
        return this.b;
    }

    @NotNull
    public final String h() {
        return this.c;
    }

    public int hashCode() {
        return (((((((((((((this.a.hashCode() * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.g)) * 31) + this.h;
    }

    @NotNull
    public String toString() {
        return "FeedbackConfig(appId=" + this.a + ", maxZipBytes=" + this.b + ", postUrl=" + this.c + ", executor=" + this.d + ", logger=" + this.e + ", httpClient=" + this.f + ", cacheExpiryMillis=" + this.g + ", maxRetryAttempts=" + this.h + ')';
    }
}
