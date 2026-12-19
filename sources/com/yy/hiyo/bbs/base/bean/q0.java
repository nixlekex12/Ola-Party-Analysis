package com.yy.hiyo.bbs.base.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes6.dex */
public final class q0 implements e0 {

    @NotNull
    private String a;
    private long b;

    @NotNull
    private String c;

    @NotNull
    private String d;
    private long f;
    private boolean g;

    @NotNull
    private String h;

    @NotNull
    private String i;

    @NotNull
    private String j;

    public q0() {
        this(null, 0, null, null, 0, false, null, null, null, 511, null);
    }

    public q0(@NotNull String r2, long r3, @NotNull String r5, @NotNull String r6, long r7, boolean r9, @NotNull String r10, @NotNull String r11, @NotNull String r12) {
        Intrinsics.checkNotNullParameter(r2, "header");
        Intrinsics.checkNotNullParameter(r5, "nick");
        Intrinsics.checkNotNullParameter(r6, "birthday");
        Intrinsics.checkNotNullParameter(r10, "reason");
        Intrinsics.checkNotNullParameter(r11, "moduleTitle");
        Intrinsics.checkNotNullParameter(r12, "bbsToken");
        this.a = r2;
        this.b = r3;
        this.c = r5;
        this.d = r6;
        this.f = r7;
        this.g = r9;
        this.h = r10;
        this.i = r11;
        this.j = r12;
    }

    public /* synthetic */ q0(String r13, long r14, String r16, String r17, long r18, boolean r20, String r21, String r22, String r23, int r24, DefaultConstructorMarker r25) {
        String r2 = "";
        if ((r24 & 1) == 0) goto L5;
        String r1 = "";
    L6:
        long r4 = 0;
        if ((r24 & 2) == 0) goto L9;
        long r6 = 0;
    L11:
        if ((r24 & 4) == 0) goto L13;
        String r3 = "";
    L15:
        if ((r24 & 8) == 0) goto L17;
        String r8 = "";
    L19:
        if ((r24 & 16) != 0) goto L23;
        r4 = r18;
    L23:
        if ((r24 & 32) == 0) goto L25;
        boolean r9 = false;
    L27:
        if ((r24 & 64) == 0) goto L29;
        String r10 = "";
    L31:
        if ((r24 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        String r11 = "";
    L35:
        if ((r24 & 256) != 0) goto L38;
        r2 = r23;
    L38:
        this(r1, r6, r3, r8, r4, r9, r10, r11, r2);
        return;
    L33:
        r11 = r22;
        goto L35
    L29:
        r10 = r21;
        goto L31
    L25:
        r9 = r20;
        goto L27
    L17:
        r8 = r17;
        goto L19
    L13:
        r3 = r16;
        goto L15
    L9:
        r6 = r14;
        goto L11
    L5:
        r1 = r13;
        goto L6
    }

    @NotNull
    public final String a() {
        return this.j;
    }

    @NotNull
    public final String b() {
        return this.d;
    }

    @NotNull
    public final String c() {
        return this.a;
    }

    @NotNull
    public final String d() {
        return this.i;
    }

    @NotNull
    public final String e() {
        return this.c;
    }

    @NotNull
    public final String f() {
        return this.h;
    }

    public final long g() {
        return this.f;
    }

    public final long h() {
        return this.b;
    }

    public final void i(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.j = r2;
    }

    public final void j(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    public final void k(boolean r1) {
        this.g = r1;
    }

    public final void l(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public final void m(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }

    public final void n(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void o(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }

    public final void p(long r1) {
        this.f = r1;
    }

    public final void q(long r1) {
        this.b = r1;
    }
}
