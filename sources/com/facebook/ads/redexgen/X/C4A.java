package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4A, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C4A {
    public static byte[] A02;
    public static String[] A03;
    public long A00;
    public C4A A01;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 5);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A02 = new byte[]{-34, -34};
    }

    static {
        A03 = new String[]{"bULQ32o9JJN83aCucFVWf9xMaMFfdsau", "BEVDZxUetTHXZyMQk8onv0fPj1ZBZ1Qa", "0vYpub5LBkfCpAgXclsnPo1", "vVWBcEJQjEsfNalmzVe1r7miASaPIW1B", "LFkzDQh", "g5RhG8eWHWtWI7ENz9qYtKd", "50dEOoYhOQRa91fvkd77j3svvS12NHRj", "eQbNRdF"};
        A02();
    }

    public C4A() {
        this.A00 = 0;
    }

    private void A01() {
        if (this.A01 != null) goto L6;
        this.A01 = new C4A();
        return;
    }

    public final int A03(int r7) {
        C4A r1 = this.A01;
        if (r1 != null) goto L9;
        if (r7 < 64) goto L8;
        return Long.bitCount(this.A00);
    L8:
        return Long.bitCount(this.A00 & ((1 << r7) - 1));
    L9:
        if (r7 >= 64) goto L13;
        return Long.bitCount(this.A00 & ((1 << r7) - 1));
    L13:
        return r1.A03(r7 - 64) + Long.bitCount(this.A00);
    }

    public final void A04() {
        this.A00 = 0;
        C4A r0 = this.A01;
        if (r0 == null) goto L6;
        r0.A04();
        return;
    }

    public final void A05(int r7) {
        if (r7 < 64) goto L8;
        C4A r1 = this.A01;
        if (r1 == null) goto L13;
        r1.A05(r7 - 64);
        return;
    L13:
        return;
    L8:
        long r2 = this.A00 & ((1 << r7) ^ (-1));
        if (A03[1].charAt(31) != 'a') goto L11;
        String[] r4 = A03;
        r4[6] = "FQtQPqX5zshXn4VmNwTVsnzPJS3Krcw4";
        r4[3] = "mEVd87EgPvtBoIzzDeJnjIPIOSUL2jIs";
        this.A00 = r2;
        return;
    L11:
        throw new RuntimeException();
    }

    public final void A06(int r5) {
        if (r5 < 64) goto L6;
        A01();
        this.A01.A06(r5 - 64);
        return;
    L6:
        this.A00 |= 1 << r5;
    }

    public final void A07(int r12, boolean r13) {
        if (r12 < 64) goto L6;
        A01();
        this.A01.A07(r12 - 64, r13);
        return;
    L6:
        long r4 = this.A00;
        if ((Long.MIN_VALUE & r4) == 0) goto L17;
        boolean r8 = true;
    L9:
        long r6 = (1 << r12) - 1;
        this.A00 = (r4 & r6) | ((r4 & ((-1) ^ r6)) << 1);
        if (r13 == false) goto L16;
        A06(r12);
    L12:
        if (r8 == false) goto L14;
    L15:
        A01();
        this.A01.A07(0, r8);
        return;
    L14:
        if (this.A01 != null) goto L15;
        return;
    L16:
        A05(r12);
        goto L12
    L17:
        r8 = false;
        goto L9
    }

    public final boolean A08(int r6) {
        if (r6 < 64) goto L7;
        A01();
        return this.A01.A08(r6 - 64);
    L7:
        if ((this.A00 & (1 << r6)) == 0) goto L10;
        return true;
    L10:
        return false;
    }

    public final boolean A09(int r16) {
        if (r16 < 64) goto L6;
        A01();
        return this.A01.A09(r16 - 64);
    L6:
        long r11 = 1 << r16;
        long r6 = this.A00;
        if ((r6 & r11) == 0) goto L16;
        boolean r9 = true;
    L9:
        long r7 = r6 & (r11 ^ (-1));
        this.A00 = r7;
        long r12 = r11 - 1;
        long mask = r7 & r12;
        long before = Long.rotateRight(r7 & ((-1) ^ r12), 1);
        this.A00 = mask | before;
        C4A r0 = this.A01;
        if (r0 != null) goto L12;
    L15:
        return r9;
    L12:
        if (r0.A08(0) == false) goto L14;
        A06(63);
    L14:
        this.A01.A09(0);
        goto L15
    L16:
        r9 = false;
        goto L9
    }

    public final String toString() {
        if (this.A01 != null) goto L11;
        long r2 = this.A00;
        if (A03[1].charAt(31) != 'a') goto L7;
        String[] r4 = A03;
        r4[2] = "hJ9KUEYMHtIt6rT1Ez0KfdL";
        r4[5] = "B6CHA8tZa8vt0H5l4hWvu9Y";
        return Long.toBinaryString(r2);
    L7:
        throw new RuntimeException();
    L11:
        return this.A01.toString() + A00(0, 2, 97) + Long.toBinaryString(this.A00);
    }
}
