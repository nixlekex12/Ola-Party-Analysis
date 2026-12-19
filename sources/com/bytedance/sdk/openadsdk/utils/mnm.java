package com.bytedance.sdk.openadsdk.utils;

/* JADX INFO: loaded from: classes2.dex */
public class mnm {
    public static final long pvs = 0;

    static {
        pvs = pvs(0.05f);
    }

    private static void icD(final long r2, final String r4) {
        final String r1 = "isMemoryEnough";
        ae.icD(new AnonymousClass1(r1, r4, r2), 5);
    }

    public static int pvs() {
        int r2 = (int) (Runtime.getRuntime().maxMemory() / 33554432);
        if (r2 <= 2) goto L15;
        if (r2 < 5) goto L10;
        return 5;
    L10:
        return r2;
    L15:
        return 2;
    L16:
        return 2;
    }

    public static long pvs(float r2) {
        return Double.valueOf(r2 * Runtime.getRuntime().maxMemory()).longValue();
    }

    public static boolean pvs(long r8, String r10) {
        if (com.bytedance.sdk.openadsdk.core.mnm.Jd().Ju() == true) goto L5;
        return true;
    L5:
        if ((Runtime.getRuntime().maxMemory() - (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory())) < r8) goto L7;
        return true;
    L7:
        icD(r8, r10);
        return false;
    }
}
