package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.os.PowerManager;
import android.util.Log;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class M5 {
    public static byte[] A00;
    public static final String A01 = null;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 23);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A00 = new byte[]{100, -105, -126, -124, -113, -109, -120, -114, -115, Utf8.REPLACEMENT_BYTE, -120, -115, Utf8.REPLACEMENT_BYTE, -110, -126, -111, -124, -124, -115, Utf8.REPLACEMENT_BYTE, -120, -115, -109, -124, -111, -128, -126, -109, -120, -107, -124, Utf8.REPLACEMENT_BYTE, -126, -121, -124, -126, -118, 75, Utf8.REPLACEMENT_BYTE, -128, -110, -110, -108, -116, -120, -115, -122, Utf8.REPLACEMENT_BYTE, -120, -115, -109, -124, -111, -128, -126, -109, -120, -107, -124, 77, -103, -104, -96, -114, -101, -46, -55, -45, -53, -39};
    }

    static {
        A01();
        A01 = M5.class.getSimpleName();
    }

    public M5() {
    }

    public static boolean A02(C3780Yn r1) {
        if (A03(r1) == true) goto L5;
    L8:
        return false;
    L5:
        if (M6.A03(r1) == false) goto L8;
        return true;
    }

    public static boolean A03(C3780Yn r8) {
        if (r8 != null) goto L14;
        return true;
    L14:
        PowerManager r2 = (PowerManager) r8.getSystemService(A00(60, 5, 18));     // Catch: Exception -> L11
        if (Build.VERSION.SDK_INT < 20) goto L10;
        return r2.isInteractive();
    L10:
        return r2.isScreenOn();
    L11:
        e = move-exception;
        Log.e(A01, A00(0, 60, 8), e);
        AnonymousClass89 r5 = r8.A07();
        int r4 = C8A.A2S;
        C8B r3 = new C8B(e);
        r5.A9a(A00(65, 5, 73), r4, r3);
        return true;
    }
}
