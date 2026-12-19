package com.facebook.ads.redexgen.X;

import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3755Xo implements C1 {
    public static byte[] A06;
    public static String[] A07;
    public final int A00;
    public final int[] A01;
    public final long[] A02;
    public final long[] A03;
    public final long[] A04;
    public final long A05;

    public static String A01(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A06, r4, r4 + r5);
        int r8 = 0;
    L3:
        int r3 = r7.length;
        if (A07[4].charAt(10) != 'A') goto L6;
        A07[4] = "JIPli7exaIAIPM4JFFKoxJbhk98Su8Fy";
        if (r8 >= r3) goto L11;
        r7[r8] = (byte) ((r7[r8] - r6) - 64);
        r8 = r8 + 1;
        goto L3
    L11:
        return new String(r7);
    L6:
        throw new RuntimeException();
    }

    public static void A02() {
        A06 = new byte[]{-102, -67, -79, -11, 6, 3, -14, 5, -6, 0, -1, 4, -26, 4, -50, -115, -127, -48, -57, -57, -44, -58, -43, -44, -98, -44, -56, 27, 17, 34, 13, 27, -27, -60, -72, 12, 1, 5, -3, -19, 11, -43, -83, -46, -33, -40, -43, -77, -40, -50, -49, -30, -110, -42, -49, -40, -47, -34, -46, -89};
    }

    static {
        A07 = new String[]{"HjdDham6vZahXcTgWUbgEUyOKT1h9oJK", "zmqCaLmLP1EpiJCwLkXvkq6", "CCbuEfBP0uWpi7Hb1GvcX1U", "o4gQJY", "SL8jfjRVMuAieuHRUGCaPmGht5z7gRIo", "vKspY8ykEL6aMh62Xj5Lb9b4d0l6Zd9e", "qubnoWgXtnI1btvkRUNPdfYA8lWuJej8", "m2UxGDvrz36qppfZRjFAvHiLdTY4MpZ4"};
        A02();
    }

    public C3755Xo(int[] r5, long[] r6, long[] r7, long[] r8) {
        this.A01 = r5;
        this.A03 = r6;
        this.A02 = r7;
        this.A04 = r8;
        int r1 = r5.length;
        this.A00 = r1;
        if (r1 <= 0) goto L6;
        this.A05 = r7[r1 - 1] + r8[r1 - 1];
        return;
    L6:
        this.A05 = 0;
    }

    private final int A00(long r3) {
        return IF.A0B(this.A04, r3, true, true);
    }

    @Override // com.facebook.ads.redexgen.X.C1
    public final long A6r() {
        return this.A05;
    }

    @Override // com.facebook.ads.redexgen.X.C1
    public final C0 A7t(long r9) {
        int r7 = A00(r9);
        C2 r6 = new C2(this.A04[r7], this.A03[r7]);
        if (r6.A01 >= r9) goto L7;
        int chunkIndex = this.A00;
        if (r7 == (chunkIndex - 1)) goto L7;
        int chunkIndex2 = r7 + 1;
        long r4 = this.A04[chunkIndex2];
        int chunkIndex3 = r7 + 1;
        C2 seekPoint = new C2(r4, this.A03[chunkIndex3]);
        return new C0(r6, seekPoint);
    L7:
        return new C0(r6);
    }

    @Override // com.facebook.ads.redexgen.X.C1
    public final boolean A9I() {
        return true;
    }

    public final String toString() {
        return A01(42, 18, 42) + this.A00 + A01(25, 8, LocationRequest.PRIORITY_LOW_POWER) + Arrays.toString(this.A01) + A01(15, 10, 33) + Arrays.toString(this.A03) + A01(33, 9, 88) + Arrays.toString(this.A04) + A01(1, 14, 81) + Arrays.toString(this.A02) + A01(0, 1, 49);
    }
}
