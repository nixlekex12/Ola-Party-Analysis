package com.bytedance.adsdk.lottie;

import android.content.Context;
import android.os.Trace;
import com.bytedance.component.sdk.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class NB {
    private static boolean Jd = true;
    private static com.bytedance.adsdk.lottie.Jd.sUS Mxy = null;
    private static String[] NB = null;
    private static com.bytedance.adsdk.lottie.Jd.NB Wyp = null;
    private static boolean icD = false;
    private static volatile com.bytedance.adsdk.lottie.Jd.yiw kj = null;
    public static boolean pvs = false;
    private static volatile com.bytedance.adsdk.lottie.Jd.so qh = null;
    private static long[] sUS = null;
    private static int so = 0;
    private static boolean vG = true;
    private static int yiw;

    static {
    }

    public static float icD(String r4) {
        int r0 = so;
        if (r0 <= 0) goto L7;
        so = r0 - 1;
        return 0.0f;
    L7:
        if (icD == true) goto L9;
        return 0.0f;
    L9:
        int r1 = yiw - 1;
        yiw = r1;
        if (r1 == (-1)) goto L18;
        if (r4.equals(NB[r1]) == false) goto L16;
        Trace.endSection();
        return (System.nanoTime() - sUS[yiw]) / 1000000.0f;
    L16:
        throw new IllegalStateException("Unbalanced trace call " + r4 + ". Expected " + NB[yiw] + ".");
    L18:
        throw new IllegalStateException("Can't end trace section. There are none.");
    }

    public static com.bytedance.adsdk.lottie.Jd.yiw icD(Context r3) {
        if (vG == true) goto L6;
        return null;
    L6:
        final Context r4 = r3.getApplicationContext();
        com.bytedance.adsdk.lottie.Jd.yiw r0 = kj;
        if (r0 == null) goto L9;
        return r0;
    L9:
        monitor-enter(com.bytedance.adsdk.lottie.Jd.yiw.class);
        com.bytedance.adsdk.lottie.Jd.yiw r1 = kj;     // Catch: Throwable -> L19
        if (r1 != null) goto L17;
        com.bytedance.adsdk.lottie.Jd.NB r2 = Wyp;     // Catch: Throwable -> L19
        if (r2 != null) goto L16;
        r2 = new AnonymousClass1(r4);     // Catch: Throwable -> L19
    L16:
        r1 = new com.bytedance.adsdk.lottie.Jd.yiw(r2);     // Catch: Throwable -> L19
        kj = r1;     // Catch: Throwable -> L19
    L17:
        monitor-exit(com.bytedance.adsdk.lottie.Jd.yiw.class);     // Catch: Throwable -> L19
        return r1;
    L19:
        th = move-exception;
        throw th;
    }

    public static com.bytedance.adsdk.lottie.Jd.so pvs(Context r3) {
        com.bytedance.adsdk.lottie.Jd.so r0 = qh;
        if (r0 == null) goto L5;
        return r0;
    L5:
        monitor-enter(com.bytedance.adsdk.lottie.Jd.so.class);
        com.bytedance.adsdk.lottie.Jd.so r1 = qh;     // Catch: Throwable -> L15
        if (r1 != null) goto L13;
        com.bytedance.adsdk.lottie.Jd.yiw r4 = icD(r3);     // Catch: Throwable -> L15
        com.bytedance.adsdk.lottie.Jd.sUS r2 = Mxy;     // Catch: Throwable -> L15
        if (r2 != null) goto L12;
        r2 = new com.bytedance.adsdk.lottie.Jd.icD();     // Catch: Throwable -> L15
    L12:
        r1 = new com.bytedance.adsdk.lottie.Jd.so(r4, r2);     // Catch: Throwable -> L15
        qh = r1;     // Catch: Throwable -> L15
    L13:
        monitor-exit(com.bytedance.adsdk.lottie.Jd.so.class);     // Catch: Throwable -> L15
        return r1;
    L15:
        th = move-exception;
        throw th;
    }

    public static void pvs(String r4) {
        if (icD == true) goto L5;
        return;
    L5:
        int r0 = yiw;
        if (r0 != 20) goto L9;
        so++;
        return;
    L9:
        NB[r0] = r4;
        sUS[r0] = System.nanoTime();
        Trace.beginSection(r4);
        yiw++;
    }

    public static boolean pvs() {
        return Jd;
    }
}
