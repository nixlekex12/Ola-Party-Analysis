package com.yy.hiyo.bbs.base.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes6.dex */
public final class h0 {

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

    public h0() {
        this(null, 0, null, 0, 0, 0, null, null, null, null, 1023, null);
    }

    public h0(@NotNull String r2, int r3, @NotNull String r4, int r5, int r6, int r7, @NotNull String r8, @NotNull String r9, @NotNull String r10, @NotNull String r11) {
        Intrinsics.checkNotNullParameter(r2, "path");
        Intrinsics.checkNotNullParameter(r4, "coverUrl");
        Intrinsics.checkNotNullParameter(r8, "mRemoteUrl");
        Intrinsics.checkNotNullParameter(r9, "remoteFileName");
        Intrinsics.checkNotNullParameter(r10, "mRemoteCoverUrl");
        Intrinsics.checkNotNullParameter(r11, "mRemoteCoverName");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
        this.i = r10;
        this.j = r11;
    }

    public /* synthetic */ h0(String r12, int r13, String r14, int r15, int r16, int r17, String r18, String r19, String r20, String r21, int r22, DefaultConstructorMarker r23) {
        String r2 = "";
        if ((r22 & 1) == 0) goto L5;
        String r1 = "";
    L6:
        int r4 = 0;
        if ((r22 & 2) == 0) goto L9;
        int r3 = 0;
    L11:
        if ((r22 & 4) == 0) goto L13;
        String r5 = "";
    L15:
        if ((r22 & 8) == 0) goto L17;
        int r6 = 1;
    L19:
        if ((r22 & 16) == 0) goto L21;
        int r7 = 0;
    L23:
        if ((r22 & 32) != 0) goto L27;
        r4 = r17;
    L27:
        if ((r22 & 64) == 0) goto L29;
        String r8 = "";
    L31:
        if ((r22 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        String r9 = "";
    L35:
        if ((r22 & 256) == 0) goto L37;
        String r10 = "";
    L39:
        if ((r22 & 512) != 0) goto L42;
        r2 = r21;
    L42:
        this(r1, r3, r5, r6, r7, r4, r8, r9, r10, r2);
        return;
    L37:
        r10 = r20;
        goto L39
    L33:
        r9 = r19;
        goto L35
    L29:
        r8 = r18;
        goto L31
    L21:
        r7 = r16;
        goto L23
    L17:
        r6 = r15;
        goto L19
    L13:
        r5 = r14;
        goto L15
    L9:
        r3 = r13;
        goto L11
    L5:
        r1 = r12;
        goto L6
    }

    @NotNull
    public final String a() {
        return this.c;
    }

    public final int b() {
        return this.b;
    }

    public final int c() {
        return this.f;
    }

    @NotNull
    public final String d() {
        return this.j;
    }

    @NotNull
    public final String e() {
        return this.i;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof h0) == true) goto L8;
        return false;
    L8:
        h0 r6 = (h0) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (this.d == r6.d) goto L21;
        return false;
    L21:
        if (this.e == r6.e) goto L24;
        return false;
    L24:
        if (this.f == r6.f) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.g, r6.g) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.h, r6.h) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.i, r6.i) == true) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.j, r6.j) == true) goto L38;
        return false;
    L38:
        return true;
    }

    @NotNull
    public final String f() {
        return this.g;
    }

    public final int g() {
        return this.e;
    }

    @NotNull
    public final String h() {
        return this.a;
    }

    public int hashCode() {
        return (((((((((((((((((this.a.hashCode() * 31) + this.b) * 31) + this.c.hashCode()) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g.hashCode()) * 31) + this.h.hashCode()) * 31) + this.i.hashCode()) * 31) + this.j.hashCode();
    }

    @NotNull
    public final String i() {
        return this.h;
    }

    public final void j(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.j = r2;
    }

    public final void k(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }

    public final void l(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }

    public final void m(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }

    @NotNull
    public String toString() {
        return "MediaEntity(path=" + this.a + ", duration=" + this.b + ", coverUrl=" + this.c + ", type=" + this.d + ", mWidth=" + this.e + ", mHeight=" + this.f + ", mRemoteUrl=" + this.g + ", remoteFileName=" + this.h + ", mRemoteCoverUrl=" + this.i + ", mRemoteCoverName=" + this.j + ')';
    }
}
