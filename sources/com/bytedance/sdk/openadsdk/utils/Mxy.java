package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class Mxy {
    private static String icD(String r1, String r2) {
        if (TextUtils.isEmpty(r1) == false) goto L10;
        return "";
    L10:
        return com.bytedance.sdk.openadsdk.multipro.Jd.Jd.icD(null, r1, r2);
    L9:
        return r2;
    }

    public static String pvs() {
        return icD("any_door_id", null);
    }

    public static void pvs(String r1) {
        pvs("any_door_id", r1);
    }

    private static void pvs(String r1, String r2) {
        if (TextUtils.isEmpty(r1) == false) goto L9;
        return;
    L9:
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs(null, r1, r2);     // Catch: Throwable -> L8
        return;
    }
}
