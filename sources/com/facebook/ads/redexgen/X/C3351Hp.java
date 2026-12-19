package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3351Hp {
    public static byte[] A02;
    public static String[] A03;
    public int A00;
    public long[] A01;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L11;
        r6[r7] = (byte) ((r6[r7] - r5) - 21);
        if (A03[5].charAt(4) != 'v') goto L8;
        String[] r2 = A03;
        r2[7] = "qrOxj9WknsOFQ70fALMeLyi";
        r2[0] = "P1AmcEUhDx5DKosu43I345dx";
        r7 = r7 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r6);
    }

    public static void A01() {
        A02 = new byte[]{90, 78, -95, -105, -88, -109, 78, -105, -95, 78, -118, -81, -73, -94, -83, -86, -91, 97, -86, -81, -91, -90, -71, 97};
    }

    static {
        A03 = new String[]{"ufcJ2HAihJosUsaZFLNZtYY8", "bmlqQEKzdEWSmfzemHV42aEu6x62Jcg2", "qe0e3vE0", "cU6ka9kke0C1UssuXKKId6s3LH0TnDgR", "NBXEsDwyr5gxTvwsXm2VTXnbHZeH6Vn2", "9ROYvUVyiX7gohkAn481H2mOSrWfwkEW", "kg13vNZY", "wCuY9NPZDJo5EDMJHr19Ezs"};
        A01();
    }

    public C3351Hp() {
        this(32);
    }

    public C3351Hp(int r2) {
        this.A01 = new long[r2];
    }

    public final int A02() {
        return this.A00;
    }

    public final long A03(int r5) {
        if (r5 < 0) goto L8;
        if (r5 >= this.A00) goto L8;
        return this.A01[r5];
    L8:
        throw new IndexOutOfBoundsException(A00(10, 14, 44) + r5 + A00(0, 10, 25) + this.A00);
    }

    public final void A04(long r6) {
        int r1 = this.A00;
        long[] r4 = this.A01;
        if (r1 != r4.length) goto L9;
        int r3 = r1 * 2;
        String[] r2 = A03;
        String r5 = r2[6];
        String r0 = r2[2];
        if (r5.length() != r0.length()) goto L7;
        String[] r7 = A03;
        r7[6] = "C4hqpLWZ";
        r7[2] = "upiEXy76";
        this.A01 = Arrays.copyOf(r4, r3);
        goto L9
    L7:
        throw new RuntimeException();
    L9:
        long[] r8 = this.A01;
        int r9 = this.A00;
        this.A00 = r9 + 1;
        r8[r9] = r6;
    }

    public final long[] A05() {
        return Arrays.copyOf(this.A01, this.A00);
    }
}
