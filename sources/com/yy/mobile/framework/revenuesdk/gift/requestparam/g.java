package com.yy.mobile.framework.revenuesdk.gift.requestparam;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes10.dex */
public class g {
    public int a;
    public int b;
    public int c;
    public long d;
    public long e;
    public long f;
    public long g;
    public String h;
    public String i;
    public int j;
    public String k;
    public ArrayList<Integer> l;
    public String m;
    public int n;
    public String o;
    public String p;
    public boolean q;
    public boolean r;

    public g() {
        this.h = "";
        this.i = "NA";
        this.k = "";
        this.m = "";
        this.o = "";
        this.p = "";
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 != null) goto L8;
    L98:
        return false;
    L8:
        if (getClass() != r8.getClass()) goto L98;
        g r9 = (g) r8;
        if (this.a == r9.a) goto L14;
        return false;
    L14:
        if (this.b == r9.b) goto L17;
        return false;
    L17:
        if (this.c == r9.c) goto L20;
        return false;
    L20:
        if (this.d == r9.d) goto L23;
        return false;
    L23:
        if (this.e == r9.e) goto L26;
        return false;
    L26:
        if (this.f == r9.f) goto L29;
        return false;
    L29:
        if (this.g == r9.g) goto L32;
        return false;
    L32:
        if (this.j == r9.j) goto L35;
        return false;
    L35:
        if (this.n == r9.n) goto L38;
        return false;
    L38:
        if (this.q == r9.q) goto L41;
        return false;
    L41:
        if (this.r == r9.r) goto L43;
        return false;
    L43:
        String r2 = this.h;
        if (r2 == null) goto L49;
        if (r2.equals(r9.h) == false) goto L50;
    L51:
        String r3 = this.i;
        if (r3 == null) goto L57;
        if (r3.equals(r9.i) == false) goto L58;
    L59:
        String r4 = this.k;
        if (r4 == null) goto L65;
        if (r4.equals(r9.k) == false) goto L66;
    L67:
        ArrayList<Integer> r5 = this.l;
        if (r5 == null) goto L73;
        if (r5.equals(r9.l) == false) goto L74;
    L75:
        String r6 = this.m;
        if (r6 == null) goto L81;
        if (r6.equals(r9.m) == false) goto L82;
    L83:
        String r7 = this.o;
        if (r7 == null) goto L89;
        if (r7.equals(r9.o) == false) goto L90;
    L91:
        String r10 = this.p;
        String r11 = r9.p;
        if (r10 != null) goto L99;
        if (r11 == null) goto L100;
        return false;
    L100:
        return true;
    L99:
        return r10.equals(r11);
    L90:
        return false;
    L89:
        if (r9.o == null) goto L91;
    L82:
        return false;
    L81:
        if (r9.m == null) goto L83;
    L74:
        return false;
    L73:
        if (r9.l == null) goto L75;
    L66:
        return false;
    L65:
        if (r9.k == null) goto L67;
    L58:
        return false;
    L57:
        if (r9.i == null) goto L59;
    L50:
        return false;
    L49:
        if (r9.h == null) goto L51;
        goto L50
    }

    public int hashCode() {
        int r0 = ((((this.a * 31) + this.b) * 31) + this.c) * 31;
        long r1 = this.d;
        int r2 = (r0 + ((int) (r1 ^ (r1 >>> 32)))) * 31;
        long r3 = this.e;
        int r4 = (r2 + ((int) (r3 ^ (r3 >>> 32)))) * 31;
        long r5 = this.f;
        int r6 = (r4 + ((int) (r5 ^ (r5 >>> 32)))) * 31;
        long r7 = this.g;
        int r8 = (r6 + ((int) (r7 ^ (r7 >>> 32)))) * 31;
        String r9 = this.h;
        int r10 = 0;
        if (r9 == null) goto L5;
        int r11 = r9.hashCode();
    L6:
        int r12 = (r8 + r11) * 31;
        String r13 = this.i;
        if (r13 == null) goto L9;
        int r14 = r13.hashCode();
    L10:
        int r15 = (((r12 + r14) * 31) + this.j) * 31;
        String r16 = this.k;
        if (r16 == null) goto L13;
        int r17 = r16.hashCode();
    L14:
        int r18 = (r15 + r17) * 31;
        ArrayList<Integer> r19 = this.l;
        if (r19 == null) goto L17;
        int r20 = r19.hashCode();
    L18:
        int r21 = (r18 + r20) * 31;
        String r22 = this.m;
        if (r22 == null) goto L21;
        int r23 = r22.hashCode();
    L22:
        int r24 = (((r21 + r23) * 31) + this.n) * 31;
        String r25 = this.o;
        if (r25 == null) goto L25;
        int r26 = r25.hashCode();
    L26:
        int r27 = (r24 + r26) * 31;
        String r28 = this.p;
        if (r28 == null) goto L30;
        r10 = r28.hashCode();
    L30:
        return ((((r27 + r10) * 31) + (this.q ? 1 : 0)) * 31) + (this.r ? 1 : 0);
    L25:
        r26 = 0;
        goto L26
    L21:
        r23 = 0;
        goto L22
    L17:
        r20 = 0;
        goto L18
    L13:
        r17 = 0;
        goto L14
    L9:
        r14 = 0;
        goto L10
    L5:
        r11 = 0;
        goto L6
    }
}
