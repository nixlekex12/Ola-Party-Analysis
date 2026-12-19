package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class D4 {
    public static String[] A05;
    public int A00;
    public byte[] A01;
    public boolean A02;
    public boolean A03;
    public final int A04;

    static {
        A05 = new String[]{"iFsZT", "GIrwtjs5Y9yKRnQprRliKFssvnZ626eg", "zaANWFIQpg9VP0PHXhMzOh2uHy4vuPX", "SXuHzyzb5Klrd", "166Epp2tdWdGB7BvYI0", "pZQUhJ", "kvzgTqzGY4juGUAH8hr6m1KZDAgAa2C", "eJKNB8bktVjQii80zBcR1gNx5SzXp2s0"};
    }

    public D4(int r4, int r5) {
        this.A04 = r4;
        byte[] r2 = new byte[r5 + 3];
        this.A01 = r2;
        r2[2] = 1;
    }

    public final void A00() {
        this.A03 = false;
        this.A02 = false;
    }

    public final void A01(int r4) {
        boolean r2 = true;
        AbstractC3336Ha.A04(!this.A03);
        if (r4 != this.A04) goto L8;
    L4:
        this.A03 = r2;
        if (r2 == false) goto L9;
        this.A00 = 3;
        this.A02 = false;
        return;
    L9:
        return;
    L8:
        r2 = false;
        goto L4
    }

    public final void A02(byte[] r5, int r6, int r7) {
        if (this.A03 == true) goto L5;
        return;
    L5:
        int r8 = r7 - r6;
        byte[] r3 = this.A01;
        int r2 = r3.length;
        int r1 = this.A00;
        int readLength = r1 + r8;
        if (r2 >= readLength) goto L8;
        int readLength2 = (r1 + r8) * 2;
        this.A01 = Arrays.copyOf(r3, readLength2);
    L8:
        byte[] r4 = this.A01;
        int readLength3 = this.A00;
        System.arraycopy(r5, r6, r4, readLength3, r8);
        int readLength4 = this.A00;
        this.A00 = readLength4 + r8;
    }

    public final boolean A03() {
        return this.A02;
    }

    public final boolean A04(int r6) {
        if (this.A03 == true) goto L5;
        return false;
    L5:
        int r3 = this.A00;
        String[] r2 = A05;
        String r1 = r2[2];
        String r0 = r2[6];
        if (r1.length() != r0.length()) goto L8;
        String[] r4 = A05;
        r4[0] = "YBe0L";
        r4[4] = "0OBHzAzgulxKkAZ8kiy";
        this.A00 = r3 - r6;
        this.A03 = false;
        this.A02 = true;
        return true;
    L8:
        throw new RuntimeException();
    }
}
