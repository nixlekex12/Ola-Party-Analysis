package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class D1 {
    public static String[] A0G;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public C3356Hu A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;

    static {
        A0G = new String[]{"pHpyHP8S", "m7Dm6DzF3JrYgJb8r3aBvOiHYZnTgqFt", "HDu7bLu972VfHIygI4M5b4TuY4lqC4yg", "iivH24vaI3kkb3LFmloVx1IOyWVuKza4", "KZ0yf6ou6J0TqVPjqp3i5DSivFyU8bNM", "Pc4fHgH2fAOt1gCYCPntkv807xx", "lUKVzHZS", "o3UNUm1DzZwOBzkgZiuDkjMNM5U"};
    }

    public D1() {
    }

    public /* synthetic */ D1(D0 r1) {
        this();
    }

    private boolean A00(D1 r6) {
        if (this.A0F == true) goto L5;
    L52:
        return false;
    L5:
        if (r6.A0F == true) goto L7;
        return true;
    L7:
        if (this.A03 == r6.A03) goto L9;
        return true;
    L9:
        if (this.A07 == r6.A07) goto L11;
        return true;
    L11:
        if (this.A0C != r6.A0C) goto L57;
        boolean r4 = this.A0B;
        String[] r2 = A0G;
        String r1 = r2[1];
        String r3 = r2[4];
        if (r1.charAt(29) == r3.charAt(29)) goto L54;
        String[] r5 = A0G;
        r5[7] = "XDMSMjR4OOJ5qpPgon6YqbblugR";
        r5[5] = "5xZUmDJH2T0z2hm3Lt8QCiFJvrf";
        if (r4 == true) goto L17;
    L20:
        int r7 = this.A05;
        int r0 = r6.A05;
        if (r7 == r0) goto L25;
        if (r7 == 0) goto L59;
        if (r0 != 0) goto L25;
        return true;
    L59:
        return true;
    L25:
        if (this.A09.A04 != 0) goto L33;
        if (r6.A09.A04 != 0) goto L33;
        if (this.A06 == r6.A06) goto L31;
        return true;
    L31:
        if (this.A02 == r6.A02) goto L33;
        return true;
    L33:
        if (this.A09.A04 == 1) goto L35;
    L42:
        boolean r8 = this.A0E;
        boolean r9 = r6.A0E;
        if (r8 != r9) goto L65;
        if (r8 == false) goto L52;
        if (r9 == false) goto L52;
        if (this.A04 == r6.A04) goto L52;
        return true;
    L65:
        return true;
    L35:
        if (r6.A09.A04 != 1) goto L42;
        int r10 = this.A00;
        if (A0G[2].length() != 32) goto L39;
        String[] r11 = A0G;
        r11[7] = "XRlTxrvrNP0CnKRouPcFPiOcqOY";
        r11[5] = "BA8SrIsjDMc450dTESwcliSODCW";
        if (r10 == r6.A00) goto L41;
        return true;
    L41:
        if (this.A01 == r6.A01) goto L42;
        return true;
    L39:
        if (r10 == r6.A00) goto L41;
        return true;
    L17:
        if (r6.A0B == false) goto L20;
        if (this.A0A == r6.A0A) goto L20;
        return true;
    L54:
        throw new RuntimeException();
    L57:
        return true;
    }

    public static /* synthetic */ boolean A01(D1 r0, D1 r1) {
        return r0.A00(r1);
    }

    public final void A02() {
        this.A0D = false;
        this.A0F = false;
    }

    public final void A03(int r2) {
        this.A08 = r2;
        this.A0D = true;
    }

    public final void A04(C3356Hu r2, int r3, int r4, int r5, int r6, boolean r7, boolean r8, boolean r9, boolean r10, int r11, int r12, int r13, int r14, int r15) {
        this.A09 = r2;
        this.A05 = r3;
        this.A08 = r4;
        this.A03 = r5;
        this.A07 = r6;
        this.A0C = r7;
        this.A0B = r8;
        this.A0A = r9;
        this.A0E = r10;
        this.A04 = r11;
        this.A06 = r12;
        this.A02 = r13;
        this.A00 = r14;
        this.A01 = r15;
        this.A0F = true;
        this.A0D = true;
    }

    public final boolean A05() {
        if (this.A0D == false) goto L10;
        int r1 = this.A08;
        if (r1 != 7) goto L7;
    L8:
        return true;
    L7:
        if (r1 == 2) goto L8;
    L10:
        return false;
    }
}
