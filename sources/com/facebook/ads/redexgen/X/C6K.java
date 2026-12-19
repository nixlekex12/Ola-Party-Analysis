package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Looper;
import android.text.TextUtils;
import com.facebook.ads.internal.attribution.GmsAttributionProvider$GoogleAdInfo;
import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6K, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class C6K {
    public static String A00;
    public static byte[] A01;
    public static String[] A02;
    public static final String A03 = null;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C6C A02(C31087f r9) {
        boolean r4 = true;
        Method r1 = C6L.A02(A00, A04(257, 29, 114), new Class[]{Context.class});
        if (r1 != null) goto L5;
        return null;
    L5:
        Object r0 = C6L.A00(null, r1, new Object[]{r9});
        if (r0 != null) goto L8;
    L9:
        return null;
    L8:
        if (((Integer) r0).intValue() != 0) goto L9;
        Method r2 = C6L.A02(A04(65, 57, 11), A04(232, 20, 55), new Class[]{Context.class});
        if (r2 != null) goto L13;
        return null;
    L13:
        Object r7 = C6L.A00(null, r2, new Object[]{r9});
        if (r7 != null) goto L16;
        return null;
    L16:
        Method r5 = C6L.A01(r7.getClass(), A04(252, 5, 38), new Class[0]);
        Method r3 = C6L.A01(r7.getClass(), A04(286, 24, 120), new Class[0]);
        if (r5 == null) goto L19;
        if (r3 == null) goto L19;
        String r6 = (String) C6L.A00(r7, r5, new Object[0]);
        Boolean r8 = (Boolean) C6L.A00(r7, r3, new Object[0]);
        if (r6 == null) goto L28;
        if (r8 != null) goto L24;
    L27:
        r4 = false;
    L26:
        return new C6C(r6, r4, C6B.A07);
    L24:
        if (r8.booleanValue() == false) goto L27;
    L28:
        return null;
    L19:
        return null;
    }

    public static String A04(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 58);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A05() {
        byte[] r3 = {112, 82, 93, 93, 92, 71, 19, 84, 86, 71, 19, 82, 87, 69, 86, 65, 71, 90, 64, 90, 93, 84, 19, 90, 93, 85, 92, 19, 92, 93, 19, 94, 82, 90, 93, 19, 71, 91, 65, 86, 82, 87, 29, 91, 87, 85, 22, 95, 87, 87, 95, 84, 93, 22, 89, 86, 92, 74, 87, 81, 92, 22, 95, 85, 75, 82, 94, 92, 31, 86, 94, 94, 86, 93, 84, 31, 80, 95, 85, 67, 94, 88, 85, 31, 86, 92, 66, 31, 80, 85, 66, 31, 88, 85, 84, 95, 69, 88, 87, 88, 84, 67, 31, 112, 85, 71, 84, 67, 69, 88, 66, 88, 95, 86, 120, 85, 114, 93, 88, 84, 95, 69, 109, 97, 99, 32, 105, 97, 97, 105, 98, 107, 32, 111, 96, 106, 124, 97, 103, 106, 32, 105, 99, 125, 32, 111, 106, 125, 32, 103, 106, 107, 96, 122, 103, 104, 103, 107, 124, 32, 125, 107, 124, 120, 103, 109, 107, 32, 93, 90, 79, 92, 90, 18, 30, 28, 95, 22, 30, 30, 22, 29, 20, 95, 16, 31, 21, 3, 30, 24, 21, 95, 22, 28, 2, 95, 18, 30, 28, 28, 30, 31, 95, 54, 30, 30, 22, 29, 20, 33, 29, 16, 8, 34, 20, 3, 7, 24, 18, 20, 2, 36, 5, 24, 29, 67, 65, 74, 65, 86, 77, 71, 106, 104, 121, 76, 105, 123, 104, 127, 121, 100, 126, 100, 99, 106, 68, 105, 68, 99, 107, 98, 123, 121, 104, 85, 120, 33, 59, 15, 39, 39, 47, 36, 45, 24, 36, 41, 49, 27, 45, 58, 62, 33, 43, 45, 59, 9, 62, 41, 33, 36, 41, 42, 36, 45, 43, 49, 14, 43, 47, 43, 54, 3, 38, 22, 48, 35, 33, 41, 43, 44, 37, 7, 44, 35, 32, 46, 39, 38};
        if (A02[0].charAt(25) != 'L') goto L5;
        String[] r2 = A02;
        r2[7] = "5c2qL4dH8BvO0Uzn9h0t1hzuT";
        r2[3] = "iopOujFX2mYmGwDZvEry";
        A01 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A02 = new String[]{"o8zuart55Bmx3Pw0EGryupigSLJoPiZx", "bq35BXrVyo2MmN2pvK0AAoIbsBJXmHFn", "Ag4UQwTEuL9TJhKNxG6", "PmxOul6ExA7xevKGmIJ7", "bJjslG0QPgIDYXjJzGe0RXJuWF5PAt6I", "GLZoSVJacutm5kJ9CSmVpuybEaBnhneX", "dIwLXajRtHFv7I4e8IdUhcaSFtkhp8vw", "TtnuuoV6cihzxwpt43jVepBLS"};
        A05();
        A03 = C6C.class.getSimpleName();
        A00 = A04(173, 52, 75);
    }

    public static C6C A00(C31087f r5) {
        if (Looper.myLooper() == Looper.getMainLooper()) goto L19;
        C6C r4 = A01(r5);
        if (r4 == null) goto L12;
        boolean r3 = TextUtils.isEmpty(r4.A03());
        if (A02[0].charAt(25) != 'L') goto L9;
        A02[4] = "uy9l7RLQ2P1HyKRuXc5qKTdvpqbxTZwF";
        if (r3 == true) goto L12;
    L13:
        if (r4 == null) goto L17;
        if (TextUtils.isEmpty(r4.A03()) == true) goto L17;
        return r4;
    L17:
        return A03(r5);
    L9:
        throw new RuntimeException();
    L12:
        r4 = A02(r5);
        goto L13
    L19:
        throw new IllegalStateException(A04(0, 43, 9));
    }

    public static C6C A01(C31087f r3) {
        InterfaceC31117j adId = r3.A04().A7p();
        if (adId != null) goto L5;
        return null;
    L5:
        return new C6C(adId.getId(), adId.A97(), C6B.A03);
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [com.facebook.ads.internal.attribution.GmsAttributionProvider$GoogleAdInfo] */
    public static C6C A03(C31087f r7) {
        C6J r5 = new C6J(null);
        Intent r3 = new Intent(A04(122, 51, 52));
        r3.setPackage(A04(43, 22, 2));
        if (r7.bindService(r3, r5, 1) == true) goto L14;
    L13:
        return null;
    L14:
        final IBinder r1 = r5.A02();     // Catch: Throwable -> L7
        ?? r0 = new GmsAttributionProvider$GoogleAdInfo(r1);     // Catch: Throwable -> L7
        C6C r2 = new C6C(r0.A02(), r0.A03(), C6B.A08);     // Catch: Throwable -> L7
        r7.unbindService(r5);
        return r2;
    L7:
        th = move-exception;
        r7.A07().A9a(A04(225, 7, 30), C8A.A1Q, new C8B(th));     // Catch: Throwable -> L9
        r7.unbindService(r5);
    L9:
        th = move-exception;
        r7.unbindService(r5);
        throw th;
    }
}
