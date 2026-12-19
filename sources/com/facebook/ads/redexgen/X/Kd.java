package com.facebook.ads.redexgen.X;

import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum Kd extends Enum<Kd> {
    public static byte[] A01;
    public static final /* synthetic */ Kd[] A02 = null;
    public static final Kd A03 = null;
    public static final Kd A04 = null;
    public static final Kd A05 = null;
    public static final Kd A06 = null;
    public static final Kd A07 = null;
    public static final Kd A08 = null;
    public static final Kd A09 = null;
    public static final Kd A0A = null;
    public static final Kd A0B = null;
    public static final Kd A0C = null;
    public int A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 7);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{85, 93, 64, 68, 73, 79, 81, 83, 68, 89, 70, 89, 68, 89, 85, 67, 79, 66, 85, 86, 92, 85, 83, 68, 89, 95, 94, 38, 36, 47, 36, 51, 40, 34, 62, 36, 51, 51, 46, 51, 102, 107, 127, 100, 105, 98, 111, 120, 117, 108, 101, 127, 100, 110, 117, 107, 122, 99, 24, 27, 37, 40, 60, 39, 42, 33, 44, 59, 54, 47, 38, 60, 39, 45, 54, 59, 44, 47, 37, 44, 42, 61, 32, 38, 39, 59, 58, 42, 52, 54, 33, 60, 35, 60, 33, 44, 42, 38, 48, 39, 35, 60, 54, 48, 67, 66, 82, 65, 76, 88, 67, 78, 69, 72, 95, 82, 75, 66, 88, 67, 73, 82, 76, 93, 68, Utf8.REPLACEMENT_BYTE, 60, 32, 33, 49, 34, 47, 59, 32, 45, 38, 43, 60, 49, 40, 33, 59, 32, 42, 49, 60, 43, 40, 34, 43, 45, 58, 39, 33, 32, 91, 90, 74, 71, 64, 91, 91, 92, 91, 82, 74, 65, 84, 70, 94, 70, 102, 125, 100, 100, 119, 105, 107, 124, 97, 126, 97, 124, 97, 109, 123, 119, 122, 109, 110, 100, 109, 107, 124, 97, 103, 102, 72, 83, 74, 74, 89, 69, 73, 72, 82, 67, 94, 82};
    }

    static {
        A01();
        Kd r14 = new Kd(A00(27, 13, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY), 0, 0);
        A04 = r14;
        Kd r12 = new Kd(A00(197, 12, 1), 1, 1);
        A0C = r12;
        Kd r10 = new Kd(A00(85, 19, 114), 2, 2);
        A07 = r10;
        Kd r0 = new Kd(A00(155, 16, 18), 3, 3);
        A0A = r0;
        Kd r8 = new Kd(A00(LocationRequest.PRIORITY_LOW_POWER, 23, 10), 4, 4);
        A08 = r8;
        Kd r7 = new Kd(A00(171, 26, 47), 5, 5);
        A0B = r7;
        Kd r6 = new Kd(A00(0, 27, 23), 6, 6);
        A03 = r6;
        Kd r5 = new Kd(A00(127, 28, LocationRequest.PRIORITY_NO_POWER), 7, 7);
        A09 = r5;
        Kd r4 = new Kd(A00(40, 20, 45), 8, 8);
        A05 = r4;
        Kd r2 = new Kd(A00(60, 25, 110), 9, 9);
        A06 = r2;
        A02 = new Kd[]{r14, r12, r10, r0, r8, r7, r6, r5, r4, r2};
    }

    public Kd(String r1, int r2, int r3) {
        super(r1, r2);
        this.A00 = r3;
    }

    public static Kd valueOf(String r1) {
        return (Kd) Enum.valueOf(Kd.class, r1);
    }

    public static Kd[] values() {
        return (Kd[]) A02.clone();
    }
}
