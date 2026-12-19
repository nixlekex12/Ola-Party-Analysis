package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8d, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C31278d {
    public static HashMap<String, String> A00;
    public static byte[] A01;

    static {
        A02();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 101);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A01 = new byte[]{Utf8.REPLACEMENT_BYTE, 46, 46, 60, 43, 55, 50, 58, 118, 103, 103, 121, 118, 122, 114, 27, 10, 10, 12, 31, 8, 9, 14, 25, 2, 8, 0, 9, 47, 45, 38, 39, 46, 15, 19, 53, 41, 44, Utf8.REPLACEMENT_BYTE, 40, 41, 101, 114, 125, 114, 101, 106, 126, 119, 100, 115, 114, 104, 110, 111, 126, 104, 126, 126, 100, 98, 99, 114, 100, 105, 51, 60, 54, 32, 61, 59, 54};
    }

    public C31278d() {
    }

    public static synchronized Map<String, String> A01(C31087f r5) {
        monitor-enter(C31278d.class);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (A00 == null) goto L9;
        HashMap r0 = new HashMap(A00);     // Catch: Throwable -> L12
        monitor-exit(C31278d.class);
        return r0;
    L9:
        HashMap<String, String> r3 = new HashMap();     // Catch: Throwable -> L12
        A00 = r3;     // Catch: Throwable -> L12
        r3.put(A00(22, 6, 41), r5.getPackageName());     // Catch: Throwable -> L12
        A03(r5, A00, null);     // Catch: Throwable -> L12
        HashMap r1 = new HashMap(A00);     // Catch: Throwable -> L12
        monitor-exit(C31278d.class);
        return r1;
    }

    public static synchronized void A03(C31087f r5, Map<String, String> r6, String r7) {
        monitor-enter(C31278d.class);
        r6.put(A00(41, 3, 83), A00(65, 7, 55));     // Catch: Throwable -> L7
        r6.put(A00(44, 11, 68), r5.A04().A8I());     // Catch: Throwable -> L7
        r6.put(A00(33, 2, 37), r5.A04().A8H());     // Catch: Throwable -> L7
        r6.put(A00(35, 6, 31), C8K.A04);     // Catch: Throwable -> L7
        C8K r3 = new C8K(r5, r7);     // Catch: Throwable -> L7
        r6.put(A00(15, 7, 63), r3.A06());     // Catch: Throwable -> L7
        r6.put(A00(8, 7, 82), r3.A05());     // Catch: Throwable -> L7
        r6.put(A00(0, 8, 27), String.valueOf(r3.A04()));     // Catch: Throwable -> L7
        r6.put(A00(28, 5, 7), r3.A0A());     // Catch: Throwable -> L7
        r6.put(A00(55, 10, 72), r5.A08().A02());     // Catch: Throwable -> L7
        monitor-exit(C31278d.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
