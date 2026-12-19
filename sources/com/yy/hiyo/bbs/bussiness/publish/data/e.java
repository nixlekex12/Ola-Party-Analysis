package com.yy.hiyo.bbs.bussiness.publish.data;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    @NotNull
    private final String a;
    private final int b;

    @NotNull
    private final String c;
    private final int d;
    private final int e;
    private final int f;

    @NotNull
    private String g;

    @NotNull
    private String h;

    @NotNull
    private String i;

    @NotNull
    private String j;

    @NotNull
    private String k;

    @NotNull
    private String l;
    private long m;
    private int n;

    @Nullable
    private String o;

    public e(@NotNull String r11, int r12, @NotNull String r13, int r14, int r15, int r16, @NotNull String r17, @NotNull String r18, @NotNull String r19, @NotNull String r20, @NotNull String r21, @NotNull String r22, long r23, int r25, @Nullable String r26) {
        Intrinsics.checkNotNullParameter(r11, "path");
        Intrinsics.checkNotNullParameter(r13, "coverUrl");
        Intrinsics.checkNotNullParameter(r17, "mRemoteUrl");
        Intrinsics.checkNotNullParameter(r18, "remoteFileName");
        Intrinsics.checkNotNullParameter(r19, "mRemoteCoverUrl");
        Intrinsics.checkNotNullParameter(r20, "mRemoteCoverName");
        Intrinsics.checkNotNullParameter(r21, "songId");
        Intrinsics.checkNotNullParameter(r22, "songName");
        this.a = r11;
        this.b = r12;
        this.c = r13;
        this.d = r14;
        this.e = r15;
        this.f = r16;
        this.g = r17;
        this.h = r18;
        this.i = r19;
        this.j = r20;
        this.k = r21;
        this.l = r22;
        this.m = r23;
        this.n = r25;
        this.o = r26;
    }

    public final int a() {
        return this.n;
    }

    @Nullable
    public final String b() {
        return this.o;
    }

    @NotNull
    public final String c() {
        return this.c;
    }

    public final int d() {
        return this.b;
    }

    public final int e() {
        return this.f;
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
        if (this.d == r9.d) goto L21;
        return false;
    L21:
        if (this.e == r9.e) goto L24;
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
        if (Intrinsics.c(this.j, r9.j) == true) goto L39;
        return false;
    L39:
        if (Intrinsics.c(this.k, r9.k) == true) goto L42;
        return false;
    L42:
        if (Intrinsics.c(this.l, r9.l) == true) goto L45;
        return false;
    L45:
        if (this.m == r9.m) goto L48;
        return false;
    L48:
        if (this.n == r9.n) goto L51;
        return false;
    L51:
        if (Intrinsics.c(this.o, r9.o) == true) goto L53;
        return false;
    L53:
        return true;
    }

    @NotNull
    public final String f() {
        return this.i;
    }

    @NotNull
    public final String g() {
        return this.g;
    }

    public final int h() {
        return this.e;
    }

    public int hashCode() {
        int r0 = ((((((((((((((((((((((((((this.a.hashCode() * 31) + this.b) * 31) + this.c.hashCode()) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g.hashCode()) * 31) + this.h.hashCode()) * 31) + this.i.hashCode()) * 31) + this.j.hashCode()) * 31) + this.k.hashCode()) * 31) + this.l.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.m)) * 31) + this.n) * 31;
        String r1 = this.o;
        if (r1 != null) goto L5;
        int r2 = 0;
    L7:
        return r0 + r2;
    L5:
        r2 = r1.hashCode();
        goto L7
    }

    @NotNull
    public final String i() {
        return this.a;
    }

    @NotNull
    public final String j() {
        return this.h;
    }

    @NotNull
    public final String k() {
        return this.k;
    }

    @NotNull
    public final String l() {
        return this.l;
    }

    public final long m() {
        return this.m;
    }

    public final void n(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.j = r2;
    }

    public final void o(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }

    public final void p(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }

    public final void q(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }

    @NotNull
    public String toString() {
        return "PublishMediaEntity(path=" + this.a + ", duration=" + this.b + ", coverUrl=" + this.c + ", type=" + this.d + ", mWidth=" + this.e + ", mHeight=" + this.f + ", mRemoteUrl=" + this.g + ", remoteFileName=" + this.h + ", mRemoteCoverUrl=" + this.i + ", mRemoteCoverName=" + this.j + ", songId=" + this.k + ", songName=" + this.l + ", videoFrom=" + this.m + ", bitrate=" + this.n + ", codec=" + this.o + ')';
    }
}
