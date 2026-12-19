package com.bytedance.sdk.component.utils;

import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class Ju {
    private static String Jd = "";
    private static int icD = 4;
    private static boolean pvs;
    private static com.bytedance.sdk.component.pvs vG;

    static {
    }

    public static boolean Jd() {
        return pvs;
    }

    public static String icD(String r3, String r4) {
        if (TextUtils.isEmpty(Jd) == false) goto L6;
        return r3;
    L6:
        return pvs(new Object[]{r4 + "]-[" + r3});
    }

    public static void icD() {
        pvs = true;
        pvs(3);
    }

    public static void icD(String r1) {
        if (pvs == true) goto L5;
        return;
    L5:
        pvs("Logger", r1);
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

    public static void pvs(int r0) {
        icD = r0;
    }

    public static void pvs(String r0) {
        Jd = r0;
    }

    public static void pvs(String r2, String r3) {
        if (vG == null) goto L6;
        vG(r2);
    L6:
        if (pvs == true) goto L8;
        return;
    L8:
        if (r3 != null) goto L11;
        return;
    L11:
        if (icD > 6) goto L14;
        Log.e(vG(r2), r3);
        return;
    }

    public static void pvs(String r1, String r2, String r3, Throwable r4) {
        if (pvs == true) goto L5;
        return;
    L5:
        pvs(icD(r1, r2), r3, r4);
    }

    public static void pvs(String r2, String r3, Throwable r4) {
        if (vG == null) goto L6;
        vG(r2);
    L6:
        if (pvs == true) goto L8;
        return;
    L8:
        if (r3 != null) goto L12;
        if (r4 != null) goto L12;
        return;
    L12:
        if (icD > 6) goto L15;
        Log.e(vG(r2), r3, r4);
        return;
    }

    public static void pvs(String r2, Object... r3) {
        if (vG == null) goto L6;
        vG(r2);
        pvs(r3);
    L6:
        if (pvs == true) goto L8;
        return;
    L8:
        if (r3 != null) goto L11;
        return;
    L11:
        if (icD > 6) goto L14;
        Log.e(vG(r2), pvs(r3));
        return;
    }

    public static boolean pvs() {
        if (icD > 3) goto L6;
        return true;
    L6:
        return false;
    }

    public static String vG(String r4) {
        if (TextUtils.isEmpty(Jd) == false) goto L6;
        return r4;
    L6:
        return pvs(new Object[]{"[" + Jd + "]-[" + r4 + "]"});
    }

    public static void vG() {
        pvs = false;
        pvs(7);
    }
}
