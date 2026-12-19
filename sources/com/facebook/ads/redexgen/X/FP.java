package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class FP {
    public static String[] A05;
    public static final FP A06 = null;
    public final int A00;
    public final long A01;
    public final long A02;
    public final long[] A03;
    public final FN[] A04;

    static {
        A05 = new String[]{"uUgQSQgVsgHH0N1UsfY", "sl", "7AFLCGuL9JRzl", "SUkqvXm6rFeJNlyU4q2", "DM2QNBARzQjqq5KTyec", "OFwEtNlY3tfCjSjl1W0mAcBM0ytDkhEA", "Uou0zfuAqjYMYyC", "2ZbfYqEAzIBMf"};
        A06 = new FP(new long[0]);
    }

    public FP(long... r5) {
        int r3 = r5.length;
        this.A00 = r3;
        this.A03 = Arrays.copyOf(r5, r3);
        this.A04 = new FN[r3];
        int r2 = 0;
    L3:
        if (r2 >= r3) goto L5;
        this.A04[r2] = new FN();
        r2 = r2 + 1;
        goto L3
    L5:
        this.A01 = 0;
        this.A02 = -9223372036854775807L;
    }

    public final int A00(long r8) {
        int r3 = 0;
    L3:
        long[] r1 = this.A03;
        int index = r1.length;
        if (r3 >= index) goto L16;
        long r5 = r1[r3];
        if (r5 == Long.MIN_VALUE) goto L16;
        if (A05[5].charAt(14) == 'w') goto L15;
        A05[5] = "JOT1DKN2kTxJVBU4QbvAyq2E38ICiTh6";
        if (r8 >= r5) goto L13;
        if (this.A04[r3].A02() == true) goto L16;
    L13:
        r3 = r3 + 1;
        goto L3
    L15:
        throw new RuntimeException();
    L16:
        int index2 = this.A03.length;
        if (r3 >= index2) goto L19;
        return r3;
    L19:
        return -1;
    }

    public final int A01(long r7) {
        int r5 = this.A03.length - 1;
    L3:
        if (r5 < 0) goto L9;
        long r3 = this.A03[r5];
        if (r3 == Long.MIN_VALUE) goto L8;
        if (r3 <= r7) goto L9;
    L8:
        r5 = r5 - 1;
    L9:
        if (r5 >= 0) goto L11;
    L13:
        return -1;
    L11:
        if (this.A04[r5].A02() == false) goto L13;
        return r5;
    }
}
