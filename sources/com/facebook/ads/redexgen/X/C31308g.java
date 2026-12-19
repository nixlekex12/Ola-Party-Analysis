package com.facebook.ads.redexgen.X;

import android.content.SharedPreferences;
import android.os.Build;
import com.facebook.ads.internal.util.process.ProcessUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8g, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C31308g {
    public static String A00;
    public static LA A01;
    public static byte[] A02;
    public static String[] A03;
    public static final Map<String, Integer> A04 = null;
    public static final AtomicInteger A05 = null;

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 80);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A05() {
        A02 = new byte[]{-87, -56, -51, -41};
    }

    static {
        A03 = new String[]{"pgH9SdtSFWTXX0l", "vxegEtvJMZ23RgjyHpc", "ulS7n8X7nNx1Irtm69lPCCFagtwQ2KXJ", "SMp4Mt4DU3EtKobKtaKcK4J1Rc2yK13N", "2t39yg7rltV6biRCRlaAvBIZnsjhSKww", "tY1PV27PV17ox8mww3so5aazg5RDJQQX", "2fotvTqtzlir49zwNSe", "KHZMFPmOyKnxl7a"};
        A05();
        A00 = null;
        A05 = new AtomicInteger(0);
        A04 = new HashMap();
    }

    public C31308g() {
    }

    public static synchronized LA A00(C31087f r2) {
        monitor-enter(C31308g.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (A01 != null) goto L7;
        A01 = LB.A00(r2);     // Catch: Throwable -> L10
    L7:
        LA r0 = A01;     // Catch: Throwable -> L10
        monitor-exit(C31308g.class);
        return r0;
    }

    public static Integer A01(String r2) {
        Map<String, Integer> r1 = A04;
        monitor-enter(r1);
        Integer r0 = r1.get(r2);     // Catch: Throwable -> L11
        if (r0 == null) goto L7;
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r0;
    L7:
        monitor-exit(r1);     // Catch: Throwable -> L11
        return 0;
    L11:
        th = move-exception;
        throw th;
    }

    public static /* synthetic */ Map A03() {
        return A04;
    }

    public static /* synthetic */ AtomicInteger A04() {
        return A05;
    }

    public static void A06(C31087f r2, String r3, Map<String, String> params) {
        if (A0A(r2) == false) goto L8;
        String r4 = C3412Kc.A03(r3);
    L5:
        if (r4 == null) goto L9;
        String fingerprint = A02(1, 3, 55);
        params.put(fingerprint, r4);
        return;
    L9:
        return;
    L8:
        r4 = A00;
        goto L5
    }

    public static void A07(final C31087f r7, boolean r8) {
        if (A05.compareAndSet(0, 1) == true) goto L5;
        return;
    L5:
        A00(r7);
        final SharedPreferences r5 = KE.A00(r7);     // Catch: Exception -> L9
        final C8K r4 = new C8K(r7);     // Catch: Exception -> L9
        final String r2 = Build.FINGERPRINT + A02(0, 1, 30) + r4.A06();     // Catch: Exception -> L9
        A00 = r5.getString(r2, null);     // Catch: Exception -> L9
        FutureTask r0 = new FutureTask(new CallableC31298f(r7, r4, r5, r2));     // Catch: Exception -> L9
        Executors.newSingleThreadExecutor().submit(r0);     // Catch: Exception -> L9
        if (r8 == false) goto L17;
        r0.get();     // Catch: Exception -> L9
        return;
    L17:
        return;
    L9:
        AtomicInteger r6 = A05;
        String[] r3 = A03;
        if (r3[1].length() == r3[6].length()) goto L13;
        Exception e = new RuntimeException();
        throw e;
    L13:
        String[] r9 = A03;
        r9[7] = "qnCKfAZ4ZrzI6TW";
        r9[0] = "3RwSqq6UclGHbC0";
        r6.set(0);
    }

    public static void A08(C31087f r1, boolean r2, String r3) {
        if (A0A(r1) == false) goto L6;
        A09(r1, r2, r3);
        return;
    L6:
        A07(r1, r2);
    }

    public static void A09(C31087f r1, boolean r2, final String r3) {
        if (r3 != null) goto L4;
        r3 = r1.getPackageName();
    L4:
        if (A0B(r3) == false) goto L7;
        return;
    L7:
        A00(r1);
        final C3412Kc r0 = new C3412Kc(r1, r3);
        r0.A06();     // Catch: Exception -> L11
        FutureTask r4 = new FutureTask(new CallableC31288e(r0, r3));     // Catch: Exception -> L11
        Executors.newSingleThreadExecutor().submit(r4);     // Catch: Exception -> L11
        if (r2 == false) goto L24;
        r4.get();     // Catch: Exception -> L11
        return;
    L24:
        return;
    L11:
        Map<String, Integer> r5 = A04;
        monitor-enter(r5);
        r5.put(r3, 0);     // Catch: Throwable -> L17
        return;
    L17:
        th = move-exception;
        throw th;
    }

    public static boolean A0A(C31087f r1) {
        if (ProcessUtils.isRemoteRenderingProcess() == false) goto L5;
    L6:
        return true;
    L5:
        if (C3369Ih.A2L(r1) == true) goto L6;
        return false;
    }

    public static boolean A0B(String r3) {
        Map<String, Integer> r2 = A04;
        monitor-enter(r2);
        int status = A01(r3).intValue();     // Catch: Throwable -> L12
        if (status == 0) goto L8;
        monitor-exit(r2);     // Catch: Throwable -> L12
        return true;
    L8:
        r2.put(r3, 1);     // Catch: Throwable -> L12
        monitor-exit(r2);     // Catch: Throwable -> L12
        return false;
    L12:
        th = move-exception;
        throw th;
    }
}
