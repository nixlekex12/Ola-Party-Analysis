package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3807Zp implements InterfaceC30444m {
    public static byte[] A04;
    public static String[] A05;
    public int A00;
    public int A01;
    public int A02;
    public int[] A03;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A04, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 83);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A04 = new byte[]{-87, -66, -42, -52, -46, -47, 125, -51, -52, -48, -58, -47, -58, -52, -53, -48, 125, -54, -46, -48, -47, 125, -65, -62, 125, -53, -52, -53, -118, -53, -62, -60, -66, -47, -58, -45, -62, -60, -35, -20, -39, -32, -108, -40, -35, -25, -24, -43, -30, -41, -39, -108, -31, -23, -25, -24, -108, -42, -39, -108, -30, -29, -30, -95, -30, -39, -37, -43, -24, -35, -22, -39};
    }

    static {
        A05 = new String[]{"yYJ6SOT3uDFyj2TBTti7WWfRsn28EaA0", "ibfMp1J9gSZsYrxVf4NvaZx8D9JO1QBg", "rjgnGVcZwB7yGoiyculy9B4zYqmoHpCR", "", "BFeMqfRovMahqpkErO60kJAdny9RRdno", "ZwvbtEc0kmFFJCTTqnK3GQ6ySyfI7Whf", "3RaP0tr92GxZHPCEm9", "lHI5DV8"};
        A01();
    }

    public C3807Zp() {
    }

    public final void A02() {
        int[] r4 = this.A03;
        if (r4 != null) goto L5;
    L9:
        this.A00 = 0;
        return;
    L5:
        if (A05[7].length() != 7) goto L7;
        A05[7] = "V5jR13F";
        Arrays.fill(r4, -1);
        goto L9
    L7:
        throw new RuntimeException();
    }

    public final void A03(int r1, int r2) {
        this.A01 = r1;
        this.A02 = r2;
    }

    public final void A04(C3263Eb r7, boolean r8) {
        this.A00 = 0;
        int[] r1 = this.A03;
        if (r1 == null) goto L5;
        Arrays.fill(r1, -1);
    L5:
        AbstractC30464o r3 = r7.A06;
        if (r7.A04 == null) goto L27;
        if (r3 != null) goto L9;
        return;
    L9:
        if (r3.A1U() == false) goto L29;
        if (r8 == false) goto L23;
        boolean r4 = r7.A00.A0B();
        String[] r2 = A05;
        String r5 = r2[0];
        String r6 = r2[5];
        if (r5.charAt(30) == r6.charAt(30)) goto L26;
        A05[7] = "b5aEeD0";
        if (r4 == true) goto L16;
        r3.A1r(r7.A04.A0E(), this);
    L16:
        int r9 = this.A00;
        int r10 = r3.A00;
        String[] r11 = A05;
        String r12 = r11[3];
        String r0 = r11[6];
        if (r12.length() == r0.length()) goto L26;
        A05[7] = "TjVTm35";
        if (r9 <= r10) goto L30;
        r3.A00 = this.A00;
        r3.A08 = r8;
        r7.A0r.A0O();
        return;
    L30:
        return;
    L26:
        throw new RuntimeException();
    L23:
        if (r7.A1p() == true) goto L16;
        r3.A1q(this.A01, this.A02, r7.A0s, this);
        goto L16
    L29:
        return;
    }

    public final boolean A05(int r5) {
        if (this.A03 == null) goto L15;
        int r2 = this.A00 * 2;
        int i = 0;
    L5:
        if (i >= r2) goto L19;
        int count = this.A03[i];
        if (count == r5) goto L8;
        i = i + 2;
        goto L5
    L8:
        String[] r3 = A05;
        String r1 = r3[0];
        String r4 = r3[5];
        int i2 = r1.charAt(30);
        int count2 = r4.charAt(30);
        if (i2 == count2) goto L14;
        A05[2] = "SVfMGWcG5IEJEA83X9P3956xbutBXkdM";
        return true;
    L14:
        throw new RuntimeException();
    L19:
        return false;
    L15:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC30444m
    public final void A3S(int r6, int r7) {
        if (r6 < 0) goto L15;
        if (r7 < 0) goto L13;
        int r4 = this.A00 * 2;
        int[] r0 = this.A03;
        if (r0 != null) goto L9;
        int[] r1 = new int[4];
        this.A03 = r1;
        Arrays.fill(r1, -1);
    L7:
        int[] r2 = this.A03;
        r2[r4] = r6;
        int storagePosition = r4 + 1;
        r2[storagePosition] = r7;
        int storagePosition2 = this.A00;
        this.A00 = storagePosition2 + 1;
        return;
    L9:
        int storagePosition3 = r0.length;
        if (r4 < storagePosition3) goto L7;
        int[] r3 = this.A03;
        int storagePosition4 = r4 * 2;
        int[] r5 = new int[storagePosition4];
        this.A03 = r5;
        System.arraycopy(r3, 0, r5, 0, r3.length);
        goto L7
    L13:
        throw new IllegalArgumentException(A00(37, 35, 33));
    L15:
        throw new IllegalArgumentException(A00(0, 37, 10));
    }
}
