package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class zM {
    private static boolean pvs;

    static {
    }

    public static void icD() {
        pvs = false;
    }

    public static void icD(String r1, String r2) {
        if (pvs == true) goto L5;
        return;
    L5:
        if (r2 != null) goto L7;
        return;
    L7:
        Log.e(pvs(r1), r2);
    }

    public static void icD(String r0, String r1, Object... r2) {
        icD(vG(r0, r1), r2);
    }

    public static void icD(String r1, Object... r2) {
        if (pvs == true) goto L5;
        return;
    L5:
        if (r2 != null) goto L7;
        return;
    L7:
        Log.e(pvs(r1), pvs(r2));
    }

    private static String pvs(String r4) {
        if (TextUtils.isEmpty("PangleSDK-6109") == false) goto L6;
        return r4;
    L6:
        return pvs(new Object[]{"[PangleSDK-6109]-[" + r4 + "]"});
    }

    private static String pvs(Object... r4) {
        if (r4 != null) goto L4;
        return "";
    L4:
        if (r4.length == 0) goto L20;
        StringBuilder r0 = new StringBuilder();
        int r1 = r4.length;
        int r2 = 0;
    L7:
        if (r2 >= r1) goto L14;
        Object r3 = r4[r2];
        if (r3 == null) goto L11;
        String r5 = r3.toString();
    L12:
        r0.append(r5);
        r0.append(" ");
        r2 = r2 + 1;
        goto L7
    L11:
        r5 = " null ";
        goto L12
    L14:
        return r0.toString();
    L20:
        return "";
    }

    public static void pvs() {
        pvs = true;
    }

    public static void pvs(String r0, String r1) {
    }

    public static void pvs(String r0, String r1, Object... r2) {
        pvs(vG(r0, r1), r2);
    }

    public static void pvs(String r0, Object... r1) {
    }

    private static String vG(String r3, String r4) {
        if (TextUtils.isEmpty("PangleSDK-6109") == false) goto L6;
        return r3;
    L6:
        return pvs(new Object[]{r4 + "]-[" + r3});
    }
}
