package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3934bu {
    public static byte[] A00;

    static {
        A04();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 4);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A04() {
        A00 = new byte[]{-119, -42, -34, -36, -35, -119, -41, -40, -35, -119, -53, -50, -119, -41, -34, -43, -43, -87, -99, -19, -34, -17, -34, -22, -30, -15, -30, -17, -99, 74, -52, -35, -18, -35, -23, -31, -16, -31, -18, -100, -17, -20, -31, -33, -27, -30, -27, -31, -32, -100, -35, -17, -100, -22, -21, -22, -87, -22, -15, -24, -24, -100, -27, -17, -100, -22, -15, -24, -24, -74, -100, -23, -31, -16, -28, -21, -32, -100};
    }

    public C3934bu() {
    }

    public static String A01(String r6) {
        StackTraceElement[] r3 = Thread.currentThread().getStackTrace();
        String r2 = C3934bu.class.getName();
        int r1 = 0;
    L4:
        if (r3[r1].getClassName().equals(r2) == true) goto L7;
        r1 = r1 + 1;
    L7:
        if (r3[r1].getClassName().equals(r2) == false) goto L9;
        r1 = r1 + 1;
        goto L7
    L9:
        StackTraceElement r0 = r3[r1];
        String methodName = r0.getClassName();
        String className = r0.getMethodName();
        return A00(30, 48, 120) + methodName + A00(29, 1, 24) + className + A00(17, 12, 121) + r6;
    }

    public static <T extends Throwable> T A02(T r1) {
        return (T) A03(r1, C3934bu.class.getName());
    }

    public static <T extends Throwable> T A03(T throwable, String r6) {
        StackTraceElement[] r4 = throwable.getStackTrace();
        int i = r4.length;
        int lastIntrinsic = -1;
        int size = 0;
    L3:
        if (size >= i) goto L8;
        if (r6.equals(r4[size].getClassName()) == false) goto L7;
        lastIntrinsic = size;
    L7:
        size = size + 1;
        goto L3
    L8:
        StackTraceElement[] stackTrace = (StackTraceElement[]) Arrays.copyOfRange(r4, lastIntrinsic + 1, i);
        throwable.setStackTrace(stackTrace);
        return throwable;
    }

    public static void A05(Object r0, String r1) {
        if (r0 != null) goto L5;
        A08(r1);
        throw null;
    }

    public static void A06(Object r2, String r3) {
        if (r2 == null) goto L5;
        return;
    L5:
        throw ((NullPointerException) A02(new NullPointerException(r3 + A00(0, 17, 101))));
    }

    public static void A07(Object r0, String r1) {
        if (r0 != null) goto L5;
        A09(r1);
        throw null;
    }

    public static void A08(String r1) {
        throw ((NullPointerException) A02(new NullPointerException(r1)));
    }

    public static void A09(String r1) {
        throw ((NullPointerException) A02(new NullPointerException(A01(r1))));
    }

    public static boolean A0A(Object r0, Object r1) {
        if (r0 != null) goto L9;
        if (r1 != null) goto L6;
        return true;
    L6:
        return false;
    L9:
        return r0.equals(r1);
    }
}
