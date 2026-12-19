package com.bytedance.sdk.openadsdk.kj;

/* JADX INFO: loaded from: classes2.dex */
public class yiw {
    private static pvs pvs;

    public interface pvs {
        void pvs(String r1, String r2, Throwable r3);
    }

    public static void pvs(pvs r0) {
        pvs = r0;
    }

    public static void pvs(String r1, String r2, Throwable r3) {
        if (pvs != null) goto L5;
        return;
    L5:
        if (r3 != null) goto L7;
        r3 = new Throwable();
    L7:
        pvs.pvs(r1, r2, r3);
    }

    public static boolean pvs() {
        if (pvs == null) goto L6;
        return true;
    L6:
        return false;
    }
}
