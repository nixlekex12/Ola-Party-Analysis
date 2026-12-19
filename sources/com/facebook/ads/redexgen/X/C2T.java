package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.util.process.ProcessUtils;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2T, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class C2T {
    public static C2S A00;
    public static byte[] A01;

    static {
        A02();
    }

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 45);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A01 = new byte[]{58, 54, 52, 119, Utf8.REPLACEMENT_BYTE, 56, 58, 60, 59, 54, 54, 50, 119, 56, 61, 42, 119, 24, 29, 6, 11, 28, 9, 22, 11, 13, 16, 23, 30, 6, 26, 22, 23, 31, 16, 30};
    }

    public static C2S A00(C3779Ym r4) {
        if (A00 != null) goto L15;
        monitor-enter(C2S.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (A00 != null) goto L9;
        A00 = new C2S(new C3828aC(r4.getSharedPreferences(ProcessUtils.getProcessSpecificName(A01(0, 36, 116), r4), 0)));     // Catch: Throwable -> L11
    L9:
        monitor-exit(C2S.class);     // Catch: Throwable -> L11
    L15:
        return A00;
    }
}
