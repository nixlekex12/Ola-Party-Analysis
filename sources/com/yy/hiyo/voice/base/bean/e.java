package com.yy.hiyo.voice.base.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes9.dex */
public final class e {
    private int a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;

    public e() {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, null);
    }

    public e(int r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11, int r12) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
        this.f = r6;
        this.g = r7;
        this.h = r8;
        this.i = r9;
        this.j = r10;
        this.k = r11;
        this.l = r12;
    }

    public /* synthetic */ e(int r14, int r15, int r16, int r17, int r18, int r19, int r20, int r21, int r22, int r23, int r24, int r25, int r26, DefaultConstructorMarker r27) {
        int r2 = 0;
        if ((r26 & 1) == 0) goto L5;
        int r1 = 0;
    L7:
        if ((r26 & 2) == 0) goto L9;
        int r3 = 0;
    L11:
        if ((r26 & 4) == 0) goto L13;
        int r4 = 0;
    L15:
        if ((r26 & 8) == 0) goto L17;
        int r5 = 0;
    L19:
        if ((r26 & 16) == 0) goto L21;
        int r6 = 0;
    L23:
        if ((r26 & 32) == 0) goto L25;
        int r7 = 0;
    L27:
        if ((r26 & 64) == 0) goto L29;
        int r8 = 0;
    L31:
        if ((r26 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        int r9 = 0;
    L35:
        if ((r26 & 256) == 0) goto L37;
        int r10 = 0;
    L39:
        if ((r26 & 512) == 0) goto L41;
        int r11 = 0;
    L43:
        if ((r26 & Segment.SHARE_MINIMUM) == 0) goto L45;
        int r12 = 0;
    L47:
        if ((r26 & 2048) != 0) goto L50;
        r2 = r25;
    L50:
        this(r1, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r2);
        return;
    L45:
        r12 = r24;
        goto L47
    L41:
        r11 = r23;
        goto L43
    L37:
        r10 = r22;
        goto L39
    L33:
        r9 = r21;
        goto L35
    L29:
        r8 = r20;
        goto L31
    L25:
        r7 = r19;
        goto L27
    L21:
        r6 = r18;
        goto L23
    L17:
        r5 = r17;
        goto L19
    L13:
        r4 = r16;
        goto L15
    L9:
        r3 = r15;
        goto L11
    L5:
        r1 = r14;
        goto L7
    }

    public final int a() {
        return this.k;
    }

    public final int b() {
        return this.l;
    }

    public final int c() {
        return this.e;
    }

    public final int d() {
        return this.j;
    }

    public final int e() {
        return this.c;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof e) == true) goto L8;
        return false;
    L8:
        e r6 = (e) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L15;
        return false;
    L15:
        if (this.c == r6.c) goto L18;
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
        if (this.g == r6.g) goto L30;
        return false;
    L30:
        if (this.h == r6.h) goto L33;
        return false;
    L33:
        if (this.i == r6.i) goto L36;
        return false;
    L36:
        if (this.j == r6.j) goto L39;
        return false;
    L39:
        if (this.k == r6.k) goto L42;
        return false;
    L42:
        if (this.l == r6.l) goto L44;
        return false;
    L44:
        return true;
    }

    public final int f() {
        return this.g;
    }

    public final int g() {
        return this.d;
    }

    public final int h() {
        return this.f;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + this.i) * 31) + this.j) * 31) + this.k) * 31) + this.l;
    }

    public final int i() {
        return this.i;
    }

    public final int j() {
        return this.b;
    }

    public final void k(int r1) {
        this.k = r1;
    }

    public final void l(int r1) {
        this.l = r1;
    }

    public final void m(int r1) {
        this.e = r1;
    }

    public final void n(int r1) {
        this.a = r1;
    }

    public final void o(int r1) {
        this.j = r1;
    }

    public final void p(int r1) {
        this.c = r1;
    }

    public final void q(int r1) {
        this.g = r1;
    }

    public final void r(int r1) {
        this.d = r1;
    }

    public final void s(int r1) {
        this.f = r1;
    }

    public final void t(int r1) {
        this.h = r1;
    }

    @NotNull
    public String toString() {
        return "RemoteVideoStats(delay=" + this.a + ", width=" + this.b + ", height=" + this.c + ", receivedBitrate=" + this.d + ", decoderOutputFrameRate=" + this.e + ", rendererOutputFrameRate=" + this.f + ", packetLossRate=" + this.g + ", rxStreamType=" + this.h + ", totalFrozenTime=" + this.i + ", frozenRate=" + this.j + ", codecType=" + this.k + ", decodedType=" + this.l + ')';
    }

    public final void u(int r1) {
        this.i = r1;
    }

    public final void v(int r1) {
        this.b = r1;
    }
}
