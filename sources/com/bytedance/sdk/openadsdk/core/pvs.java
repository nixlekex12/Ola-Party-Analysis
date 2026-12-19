package com.bytedance.sdk.openadsdk.core;

import android.util.Base64;

/* JADX INFO: loaded from: classes2.dex */
public final class pvs {
    private static final String icD = null;
    private static final String pvs = null;

    static {
        pvs = vG();
        icD = mnm.Jd().vG();
    }

    public static String icD() {
        return new String(Base64.decode(icD, 0)).substring(2);
    }

    public static String pvs() {
        return new String(Base64.decode(pvs, 0)).substring(2);
    }

    private static String vG() {
        char[] r1 = {203, 182, 168, 176, 207, 148, 149, 178, 205, 182, 149, 166, 134, 178, 184, 176, 206, 174, 187, 178, 150, 185, 167, 166};
        char[] r0 = new char[24];
        int r2 = 23;
    L3:
        if (r2 < 0) goto L6;
        r0[23 - r2] = (char) (r1[r2] ^ 255);
        r2 = r2 - 1;
        goto L3
    L6:
        return new String(r0);
    }
}
