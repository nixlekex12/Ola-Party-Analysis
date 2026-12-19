package com.facebook.ads.redexgen.X;

import android.media.MediaCodec;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class DI extends Exception {
    public static byte[] A04;
    public final String A00;
    public final String A01;
    public final String A02;
    public final boolean A03;

    static {
        A03();
    }

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A04, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 113);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A04 = new byte[]{5, -7, -8, 25, 23, 35, 24, 25, 38, -44, 29, 34, 29, 40, -44, 26, 21, 29, 32, 25, 24, -18, -44, -21, 12, 10, 22, 11, 12, 25, -57, 16, 21, 16, 27, -57, 13, 8, 16, 19, 12, 11, -31, -57, 2, -22, -71, -83, 35, 47, 45, -18, 39, 47, 47, 39, 44, 37, -18, 33, 46, 36, 50, 47, 41, 36, -18, 37, 56, 47, 48, 44, 33, 57, 37, 50, -18, 13, 37, 36, 41, 33, 3, 47, 36, 37, 35, 20, 50, 33, 35, 43, 18, 37, 46, 36, 37, 50, 37, 50, 31, 92, 83, 85, 77};
    }

    public DI(Format r5, Throwable r6, boolean r7, int r8) {
        super(A01(23, 22, 54) + r8 + A01(45, 3, 28) + r5, r6);
        this.A02 = r5.A0O;
        this.A03 = r7;
        this.A00 = null;
        this.A01 = A00(r8);
    }

    public DI(Format r5, Throwable r6, boolean r7, String r8) {
        super(A01(2, 21, 67) + r8 + A01(0, 2, LocationRequest.PRIORITY_LOW_POWER) + r5, r6);
        this.A02 = r5.A0O;
        this.A03 = r7;
        this.A00 = r8;
        if (IF.A02 < 21) goto L7;
        String r0 = A02(r6);
    L5:
        this.A01 = r0;
        return;
    L7:
        r0 = null;
        goto L5
    }

    public static String A00(int r5) {
        if (r5 >= 0) goto L6;
        String r4 = A01(101, 4, 125);
    L4:
        StringBuilder r3 = new StringBuilder();
        String sign = A01(48, 53, 79);
        return r3.append(sign).append(r4).append(Math.abs(r5)).toString();
    L6:
        r4 = A01(0, 0, 80);
        goto L4
    }

    public static String A02(Throwable r1) {
        if ((r1 instanceof MediaCodec.CodecException) == true) goto L5;
        return null;
    L5:
        return ((MediaCodec.CodecException) r1).getDiagnosticInfo();
    }
}
