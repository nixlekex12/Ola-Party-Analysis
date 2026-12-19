package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Charsets;
import com.inmobi.commons.core.configs.AdConfig;
import java.nio.charset.Charset;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class yg {
    private byte[] a;
    private int b;
    private int c;

    public yg() {
        this.a = yp.f;
    }

    public yg(int r2) {
        this.a = new byte[r2];
        this.c = r2;
    }

    public yg(byte[] r1) {
        this.a = r1;
        this.c = r1.length;
    }

    public yg(byte[] r1, int r2) {
        this.a = r1;
        this.c = r2;
    }

    public int A() {
        int r0 = j();
        if (r0 < 0) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Top bit not zero: " + r0);
    }

    public long B() {
        long r0 = s();
        if (r0 < 0) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Top bit not zero: " + r0);
    }

    public int C() {
        byte[] r0 = this.a;
        int r1 = this.b;
        int r2 = r1 + 1;
        int r3 = (r0[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        this.b = r1 + 2;
        return (r0[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r3;
    }

    public long D() {
        long r0 = this.a[this.b];
        int r3 = 7;
    L3:
        int r5 = 1;
        if (r3 < 0) goto L12;
        int r6 = 1 << r3;
        if ((((long) r6) & r0) == 0) goto L7;
        r3 = r3 - 1;
        goto L3
    L7:
        if (r3 >= 6) goto L9;
        r0 = r0 & ((long) (r6 - 1));
        int r2 = 7 - r3;
    L13:
        if (r2 == 0) goto L23;
    L14:
        if (r5 >= r2) goto L20;
        byte r4 = this.a[this.b + r5];
        if ((r4 & 192) != 128) goto L19;
        r0 = (r0 << 6) | ((long) (r4 & Utf8.REPLACEMENT_BYTE));
        r5 = r5 + 1;
        goto L14
    L19:
        throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + r0);
    L20:
        this.b += r2;
        return r0;
    L23:
        throw new NumberFormatException("Invalid UTF-8 sequence first byte: " + r0);
    L9:
        if (r3 != 7) goto L12;
        r2 = 1;
    L12:
        r2 = 0;
        goto L13
    }

    public int a() {
        return this.c - this.b;
    }

    public String a(char r4) {
        if (a() != 0) goto L6;
        return null;
    L6:
        int r0 = this.b;
    L8:
        if (r0 >= this.c) goto L12;
        if (this.a[r0] == r4) goto L12;
        r0 = r0 + 1;
    L12:
        byte[] r5 = this.a;
        int r1 = this.b;
        String r6 = yp.a(r5, r1, r0 - r1);
        this.b = r0;
        if (r0 >= this.c) goto L15;
        this.b = r0 + 1;
    L15:
        return r6;
    }

    public String a(int r4, Charset r5) {
        String r0 = new String(this.a, this.b, r4, r5);
        this.b += r4;
        return r0;
    }

    public void a(int r2) {
        if (r2 <= b()) goto L6;
        this.a = Arrays.copyOf(this.a, r2);
        return;
    }

    public void a(xg r3, int r4) {
        a(r3.a, 0, r4);
        r3.c(0);
    }

    public void a(byte[] r2) {
        a(r2, r2.length);
    }

    public void a(byte[] r1, int r2) {
        this.a = r1;
        this.c = r2;
        this.b = 0;
    }

    public void a(byte[] r3, int r4, int r5) {
        System.arraycopy(this.a, this.b, r3, r4, r5);
        this.b += r5;
    }

    public int b() {
        return this.a.length;
    }

    public String b(int r4) {
        if (r4 != 0) goto L5;
        return "";
    L5:
        int r0 = this.b;
        int r1 = (r0 + r4) - 1;
        if (r1 < this.c) goto L8;
    L10:
        int r2 = r4;
    L11:
        String r3 = yp.a(this.a, r0, r2);
        this.b += r4;
        return r3;
    L8:
        if (this.a[r1] != 0) goto L10;
        r2 = r4 - 1;
        goto L11
    }

    public String c(int r2) {
        return a(r2, Charsets.UTF_8);
    }

    public byte[] c() {
        return this.a;
    }

    public int d() {
        return this.b;
    }

    public void d(int r2) {
        if (b() >= r2) goto L5;
        byte[] r0 = new byte[r2];
    L6:
        a(r0, r2);
        return;
    L5:
        r0 = this.a;
        goto L6
    }

    public int e() {
        return this.c;
    }

    public void e(int r2) {
        if (r2 >= 0) goto L4;
    L6:
        boolean r0 = false;
    L7:
        a1.a(r0);
        this.c = r2;
        return;
    L4:
        if (r2 > this.a.length) goto L6;
        r0 = true;
        goto L7
    }

    public char f() {
        byte[] r0 = this.a;
        int r1 = this.b;
        int r2 = (r0[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        return (char) ((r0[r1 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r2);
    }

    public void f(int r2) {
        if (r2 >= 0) goto L4;
    L6:
        boolean r0 = false;
    L7:
        a1.a(r0);
        this.b = r2;
        return;
    L4:
        if (r2 > this.c) goto L6;
        r0 = true;
        goto L7
    }

    public int g() {
        return this.a[this.b] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    public void g(int r2) {
        f(this.b + r2);
    }

    public double h() {
        return Double.longBitsToDouble(s());
    }

    public float i() {
        return Float.intBitsToFloat(j());
    }

    public int j() {
        byte[] r0 = this.a;
        int r1 = this.b;
        int r3 = (r0[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24;
        int r2 = ((r0[r1 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | r3;
        int r4 = r1 + 3;
        int r5 = r2 | ((r0[r1 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        this.b = r1 + 4;
        return (r0[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r5;
    }

    public int k() {
        byte[] r0 = this.a;
        int r1 = this.b;
        int r3 = ((r0[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) >> 8;
        int r4 = r1 + 2;
        int r2 = ((r0[r1 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | r3;
        this.b = r1 + 3;
        return (r0[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r2;
    }

    public String l() {
        if (a() != 0) goto L6;
        return null;
    L6:
        int r0 = this.b;
    L8:
        if (r0 >= this.c) goto L12;
        if (yp.h(this.a[r0]) == true) goto L12;
        r0 = r0 + 1;
    L12:
        int r1 = this.b;
        if ((r0 - r1) < 3) goto L21;
        byte[] r2 = this.a;
        if (r2[r1] != (-17)) goto L21;
        if (r2[r1 + 1] != (-69)) goto L21;
        if (r2[r1 + 2] != (-65)) goto L21;
        this.b = r1 + 3;
    L21:
        byte[] r3 = this.a;
        int r4 = this.b;
        String r5 = yp.a(r3, r4, r0 - r4);
        this.b = r0;
        int r6 = this.c;
        if (r0 != r6) goto L24;
        return r5;
    L24:
        byte[] r7 = this.a;
        if (r7[r0] != 13) goto L29;
        int r8 = r0 + 1;
        this.b = r8;
        if (r8 != r6) goto L29;
        return r5;
    L29:
        int r9 = this.b;
        if (r7[r9] != 10) goto L32;
        this.b = r9 + 1;
    L32:
        return r5;
    }

    public int m() {
        byte[] r0 = this.a;
        int r1 = this.b;
        int r3 = r0[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r2 = ((r0[r1 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | r3;
        int r4 = r1 + 3;
        int r5 = r2 | ((r0[r1 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
        this.b = r1 + 4;
        return ((r0[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | r5;
    }

    public long n() {
        byte[] r0 = this.a;
        int r1 = this.b;
        long r3 = (((long) r0[r1]) & 255) | ((((long) r0[r1 + 1]) & 255) << 8);
        long r4 = r3 | ((((long) r0[r1 + 2]) & 255) << 16);
        long r5 = r4 | ((((long) r0[r1 + 3]) & 255) << 24);
        long r6 = r5 | ((((long) r0[r1 + 4]) & 255) << 32);
        long r7 = r6 | ((((long) r0[r1 + 5]) & 255) << 40);
        int r8 = r1 + 7;
        long r9 = r7 | ((((long) r0[r1 + 6]) & 255) << 48);
        this.b = r1 + 8;
        return ((((long) r0[r8]) & 255) << 56) | r9;
    }

    public short o() {
        byte[] r0 = this.a;
        int r1 = this.b;
        int r2 = r1 + 1;
        int r3 = r0[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.b = r1 + 2;
        return (short) (((r0[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | r3);
    }

    public long p() {
        byte[] r0 = this.a;
        int r1 = this.b;
        int r4 = r1 + 3;
        long r2 = ((((long) r0[r1]) & 255) | ((((long) r0[r1 + 1]) & 255) << 8)) | ((((long) r0[r1 + 2]) & 255) << 16);
        this.b = r1 + 4;
        return ((((long) r0[r4]) & 255) << 24) | r2;
    }

    public int q() {
        int r0 = m();
        if (r0 < 0) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Top bit not zero: " + r0);
    }

    public int r() {
        byte[] r0 = this.a;
        int r1 = this.b;
        int r2 = r1 + 1;
        int r3 = r0[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.b = r1 + 2;
        return ((r0[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | r3;
    }

    public long s() {
        byte[] r0 = this.a;
        int r1 = this.b;
        long r2 = (((((long) r0[r1]) & 255) << 56) | ((((long) r0[r1 + 1]) & 255) << 48)) | ((((long) r0[r1 + 2]) & 255) << 40);
        long r3 = r2 | ((((long) r0[r1 + 3]) & 255) << 32);
        long r4 = r3 | ((((long) r0[r1 + 4]) & 255) << 24);
        long r5 = r4 | ((((long) r0[r1 + 5]) & 255) << 16);
        int r6 = r1 + 7;
        long r7 = r5 | ((((long) r0[r1 + 6]) & 255) << 8);
        this.b = r1 + 8;
        return (((long) r0[r6]) & 255) | r7;
    }

    public String t() {
        return a(0);
    }

    public short u() {
        byte[] r0 = this.a;
        int r1 = this.b;
        int r2 = r1 + 1;
        int r3 = (r0[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        this.b = r1 + 2;
        return (short) ((r0[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r3);
    }

    public int v() {
        int r0 = w();
        int r1 = w();
        int r2 = w();
        int r3 = ((r0 << 21) | (r1 << 14)) | (r2 << 7);
        return r3 | w();
    }

    public int w() {
        byte[] r0 = this.a;
        int r1 = this.b;
        this.b = r1 + 1;
        return r0[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    public int x() {
        byte[] r0 = this.a;
        int r1 = this.b;
        int r3 = (r0[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        int r2 = (r0[r1 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r3;
        this.b = r1 + 4;
        return r2;
    }

    public long y() {
        byte[] r0 = this.a;
        int r1 = this.b;
        int r4 = r1 + 3;
        long r2 = (((((long) r0[r1]) & 255) << 24) | ((((long) r0[r1 + 1]) & 255) << 16)) | ((((long) r0[r1 + 2]) & 255) << 8);
        this.b = r1 + 4;
        return (((long) r0[r4]) & 255) | r2;
    }

    public int z() {
        byte[] r0 = this.a;
        int r1 = this.b;
        int r3 = (r0[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16;
        int r4 = r1 + 2;
        int r2 = ((r0[r1 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | r3;
        this.b = r1 + 3;
        return (r0[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r2;
    }
}
