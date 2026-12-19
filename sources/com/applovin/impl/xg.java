package com.applovin.impl;

import com.inmobi.commons.core.configs.AdConfig;
import java.nio.charset.Charset;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public final class xg {
    public byte[] a;
    private int b;
    private int c;
    private int d;

    public xg() {
        this.a = yp.f;
    }

    public xg(byte[] r2) {
        this(r2, r2.length);
    }

    public xg(byte[] r1, int r2) {
        this.a = r1;
        this.d = r2;
    }

    private void a() {
        int r0 = this.b;
        if (r0 < 0) goto L10;
        int r1 = this.d;
        if (r0 < r1) goto L9;
        if (r0 != r1) goto L10;
        if (this.c != 0) goto L10;
    L9:
        boolean r2 = true;
    L11:
        a1.b(r2);
        return;
    L10:
        r2 = false;
        goto L11
    }

    public int a(int r8) {
        if (r8 != 0) goto L5;
        return 0;
    L5:
        this.c += r8;
        int r1 = 0;
    L6:
        int r2 = this.c;
        if (r2 <= 8) goto L9;
        int r3 = r2 - 8;
        this.c = r3;
        byte[] r4 = this.a;
        int r5 = this.b;
        this.b = r5 + 1;
        r1 = r1 | ((r4[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << r3);
        goto L6
    L9:
        byte[] r6 = this.a;
        int r7 = this.b;
        int r9 = ((-1) >>> (32 - r8)) & (r1 | ((r6[r7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> (8 - r2)));
        if (r2 != 8) goto L12;
        this.c = 0;
        this.b = r7 + 1;
    L12:
        a();
        return r9;
    }

    public String a(int r3, Charset r4) {
        byte[] r0 = new byte[r3];
        b(r0, 0, r3);
        return new String(r0, r4);
    }

    public void a(int r9, int r10) {
        if (r10 >= 32) goto L5;
        r9 = r9 & ((1 << r10) - 1);
    L5:
        int r1 = Math.min(8 - this.c, r10);
        int r3 = this.c;
        int r4 = (8 - r3) - r1;
        byte[] r5 = this.a;
        int r6 = this.b;
        byte r7 = (byte) (((65280 >> r3) | ((1 << r4) - 1)) & r5[r6]);
        r5[r6] = r7;
        int r2 = r10 - r1;
        r5[r6] = (byte) (r7 | ((r9 >>> r2) << r4));
        int r8 = r6 + 1;
    L6:
        if (r2 <= 8) goto L8;
        this.a[r8] = (byte) (r9 >>> (r2 - 8));
        r2 = r2 - 8;
        r8 = r8 + 1;
        goto L6
    L8:
        int r11 = 8 - r2;
        byte[] r12 = this.a;
        byte r13 = (byte) (r12[r8] & ((1 << r11) - 1));
        r12[r8] = r13;
        r12[r8] = (byte) (((r9 & ((1 << r2) - 1)) << r11) | r13);
        d(r10);
        a();
    }

    public void a(yg r3) {
        a(r3.c(), r3.e());
        c(r3.d() * 8);
    }

    public void a(byte[] r2) {
        a(r2, r2.length);
    }

    public void a(byte[] r1, int r2) {
        this.a = r1;
        this.b = 0;
        this.c = 0;
        this.d = r2;
    }

    public void a(byte[] r8, int r9, int r10) {
        int r0 = (r10 >> 3) + r9;
    L4:
        if (r9 >= r0) goto L6;
        byte[] r3 = this.a;
        int r4 = this.b;
        int r5 = r4 + 1;
        this.b = r5;
        byte r6 = r3[r4];
        int r7 = this.c;
        byte r11 = (byte) (r6 << r7);
        r8[r9] = r11;
        r8[r9] = (byte) (((255 & r3[r5]) >> (8 - r7)) | r11);
        r9 = r9 + 1;
        goto L4
    L6:
        int r12 = r10 & 7;
        if (r12 != 0) goto L9;
        return;
    L9:
        byte r13 = (byte) (r8[r0] & (255 >> r12));
        r8[r0] = r13;
        int r14 = this.c;
        if ((r14 + r12) <= 8) goto L12;
        byte[] r15 = this.a;
        int r16 = this.b;
        this.b = r16 + 1;
        r8[r0] = (byte) (r13 | ((r15[r16] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << r14));
        this.c = r14 - 8;
    L12:
        int r17 = this.c + r12;
        this.c = r17;
        byte[] r18 = this.a;
        int r19 = this.b;
        int r1 = (255 & r18[r19]) >> (8 - r17);
        byte r20 = (byte) (r1 << (8 - r12));
        r8[r0] = (byte) (r20 | r8[r0]);
        if (r17 != 8) goto L15;
        this.c = 0;
        this.b = r19 + 1;
    L15:
        a();
    }

    public int b() {
        return ((this.d - this.b) * 8) - this.c;
    }

    public long b(int r3) {
        if (r3 > 32) goto L7;
        return yp.i(a(r3));
    L7:
        return yp.c(a(r3 - 32), a(32));
    }

    public void b(byte[] r3, int r4, int r5) {
        if (this.c != 0) goto L5;
        boolean r0 = true;
    L6:
        a1.b(r0);
        System.arraycopy(this.a, this.b, r3, r4, r5);
        this.b += r5;
        a();
        return;
    L5:
        r0 = false;
        goto L6
    }

    public void c() {
        if (this.c != 0) goto L5;
        return;
    L5:
        this.c = 0;
        this.b++;
        a();
    }

    public void c(int r2) {
        int r0 = r2 / 8;
        this.b = r0;
        this.c = r2 - (r0 * 8);
        a();
    }

    public int d() {
        if (this.c != 0) goto L5;
        boolean r0 = true;
    L6:
        a1.b(r0);
        return this.b;
    L5:
        r0 = false;
        goto L6
    }

    public void d(int r4) {
        int r0 = r4 / 8;
        int r1 = this.b + r0;
        this.b = r1;
        int r2 = this.c + (r4 - (r0 * 8));
        this.c = r2;
        if (r2 <= 7) goto L5;
        this.b = r1 + 1;
        this.c = r2 - 8;
    L5:
        a();
    }

    public int e() {
        return (this.b * 8) + this.c;
    }

    public void e(int r2) {
        if (this.c != 0) goto L5;
        boolean r0 = true;
    L6:
        a1.b(r0);
        this.b += r2;
        a();
        return;
    L5:
        r0 = false;
        goto L6
    }

    public boolean f() {
        if ((this.a[this.b] & (TJ.FLAG_FORCESSE3 >> this.c)) == 0) goto L5;
        boolean r0 = true;
    L6:
        g();
        return r0;
    L5:
        r0 = false;
        goto L6
    }

    public void g() {
        int r0 = this.c + 1;
        this.c = r0;
        if (r0 != 8) goto L5;
        this.c = 0;
        this.b++;
    L5:
        a();
    }
}
