package com.facebook.ads.redexgen.X;

import android.util.Log;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Lf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3438Lf {
    public static byte[] A00;
    public static String[] A01;
    public static final InterfaceC3437Le A02 = null;

    public static String A03(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 25);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A07() {
        A00 = new byte[]{-76, -67, -62, -11, 84, 81, 85, 86, 87, -83, -53, -40, -111, -34, -118, -48, -39, -36, -41, -53, -34, -118, -34, -45, -41, -49, -104};
    }

    static {
        A01 = new String[]{"XEo7ApDkixomJl", "UTo8fMhBtcAYVBkj97ZdrNE79DqyVdeE", "qjsfLXTzdQjFcrr1MQWDVCv1RezJVkpD", "uyyak5D0vLW0qS4el0H9V3NvWvs7WmEw", "dfkt", "aZ9WVO7oGzsQrfntNmAENBSB60kWMi8d", "vBzt6OuEytEA3fr2a70IMY3R4BM3PC0Z", "3Sjf17E3qVEfPkL5Ydo7ZoDPJxNqRPuV"};
        A07();
    }

    public C3438Lf() {
    }

    public static long A00() {
        InterfaceC3437Le r0 = A02;
        if (r0 == null) goto L7;
        return r0.A50();
    L7:
        return System.currentTimeMillis();
    }

    public static long A01(long r5) {
        if (r5 != (-1)) goto L5;
        return -1;
    L5:
        long r3 = System.currentTimeMillis();
        String[] r2 = A01;
        String r1 = r2[1];
        String r4 = r2[2];
        if (r1.charAt(28) != r4.charAt(28)) goto L8;
        A01[3] = "urCZ1k15svGSg9r6LMSBF5zX9epx6b4x";
        return r3 - r5;
    L8:
        throw new RuntimeException();
    }

    public static String A02(double r5) {
        return String.format(Locale.US, A03(0, 4, 118), new Object[]{Double.valueOf(r5)});
    L4:
        e = move-exception;
        Log.e(C3438Lf.class.getSimpleName(), A03(9, 18, 81), e);
        return A03(4, 5, 10);
    }

    public static String A04(long r0) {
        return String.valueOf(A01(r0));
    }

    @Deprecated
    public static String A05(long r4) {
        return A02(r4 / 1000.0d);
    }

    public static String A06(long r0) {
        return Long.toString(r0);
    }
}
