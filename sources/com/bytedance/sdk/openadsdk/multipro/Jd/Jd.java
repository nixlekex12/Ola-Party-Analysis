package com.bytedance.sdk.openadsdk.multipro.Jd;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.so;

/* JADX INFO: loaded from: classes2.dex */
public class Jd {
    private static String icD(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L6;
        return "tt_sp";
    L6:
        return r1;
    }

    public static String icD(String r1, String r2, String r3) {
        if (pvs() == false) goto L6;
        return r3;
    L6:
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L10;
        return pvs.icD(icD(r1), r2, r3);
    L10:
        return pvs.pvs(mnm.pvs(), icD(r1), r2, r3);
    }

    public static int pvs(String r1, String r2, int r3) {
        if (pvs() == false) goto L6;
        return r3;
    L6:
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L10;
        return pvs.pvs(icD(r1), r2, r3);
    L10:
        return pvs.pvs(mnm.pvs(), icD(r1), r2, r3);
    }

    public static long pvs(String r1, String r2, long r3) {
        if (pvs() == false) goto L6;
        return r3;
    L6:
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L10;
        return pvs.pvs(icD(r1), r2, r3);
    L10:
        return pvs.pvs(mnm.pvs(), icD(r1), r2, r3);
    }

    public static void pvs(String r1) {
        if (pvs() == false) goto L6;
        return;
    L6:
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L9;
        pvs.pvs(icD(r1));
        return;
    L9:
        icD.icD(mnm.pvs(), icD(r1));
    }

    public static void pvs(String r1, String r2) {
        if (pvs() == false) goto L12;
        return;
    L12:
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L9;
        pvs.icD(icD(r1), r2);     // Catch: Throwable -> L11
        return;
    L9:
        icD.icD(mnm.pvs(), icD(r1), r2);     // Catch: Throwable -> L11
        return;
    }

    public static void pvs(String r1, String r2, Boolean r3) {
        if (pvs() == false) goto L5;
        return;
    L5:
        boolean r0 = com.bytedance.sdk.openadsdk.multipro.icD.vG();
        String r4 = icD(r1);
        if (r0 == false) goto L9;
        pvs.pvs(r4, r2, r3);
        return;
    L9:
        pvs(r4, r2, r3);
    }

    public static void pvs(String r1, String r2, Integer r3) {
        if (pvs() == false) goto L5;
        return;
    L5:
        boolean r0 = com.bytedance.sdk.openadsdk.multipro.icD.vG();
        String r4 = icD(r1);
        if (r0 == false) goto L9;
        pvs.pvs(r4, r2, r3);
        return;
    L9:
        pvs(r4, r2, r3);
    }

    public static void pvs(String r1, String r2, Long r3) {
        if (pvs() == false) goto L5;
        return;
    L5:
        boolean r0 = com.bytedance.sdk.openadsdk.multipro.icD.vG();
        String r4 = icD(r1);
        if (r0 == false) goto L9;
        pvs.pvs(r4, r2, r3);
        return;
    L9:
        pvs(r4, r2, r3);
    }

    private static <T> void pvs(String r1, String r2, T r3) {
        String r4 = pvs.pvs(r1, r2);
        if (so.NB(r4) == false) goto L6;
        com.bytedance.sdk.component.icD.vG r5 = com.bytedance.sdk.component.icD.pvs(mnm.pvs(), icD(r4)).icD();
        icD.pvs(r5, r2, r3);
        r5.apply();
        return;
    L6:
        SharedPreferences r6 = icD.pvs(mnm.pvs(), icD(r4));
        if (r6 != null) goto L9;
        return;
    L9:
        SharedPreferences.Editor r7 = r6.edit();
        icD.pvs(r7, r2, r3);
        r7.apply();
    }

    public static void pvs(String r1, String r2, String r3) {
        if (pvs() == false) goto L5;
        return;
    L5:
        boolean r0 = com.bytedance.sdk.openadsdk.multipro.icD.vG();
        String r4 = icD(r1);
        if (r0 == false) goto L9;
        pvs.pvs(r4, r2, r3);
        return;
    L9:
        pvs(r4, r2, r3);
    }

    private static boolean pvs() {
        if (mnm.pvs() != null) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean pvs(String r1, String r2, boolean r3) {
        if (pvs() == false) goto L6;
        return r3;
    L6:
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L10;
        return pvs.pvs(icD(r1), r2, r3);
    L10:
        return pvs.pvs(mnm.pvs(), icD(r1), r2, r3);
    }
}
