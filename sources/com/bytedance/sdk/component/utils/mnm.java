package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class mnm {
    public static boolean Jd(Context r1) {
        if (vG(r1) != 4) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean NB(Context r1) {
        if (vG(r1) != 5) goto L6;
        return true;
    L6:
        return false;
    }

    public static int icD(Context r2) {
        int r3 = vG(r2);
        if (r3 != 1) goto L5;
        return 0;
    L5:
        if (r3 != 4) goto L7;
        return 1;
    L7:
        if (r3 != 5) goto L9;
        return 4;
    L9:
        if (r3 == 6) goto L11;
        return r3;
    L11:
        return 6;
    }

    public static boolean pvs(Context r0) {
        if (vG(r0) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean pvs(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
        return false;
    L5:
        if (r1.startsWith("http://") == false) goto L7;
        return true;
    L7:
        if (r1.startsWith("https://") == false) goto L13;
        return true;
    L13:
        return false;
    }

    public static boolean sUS(Context r1) {
        if (vG(r1) != 6) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean so(Context r6) {
        if (r6 != null) goto L5;
        return false;
    L5:
        int r7 = vG(r6);
        char r2 = 5;
        if (r7 == 2) goto L16;
        if (r7 == 3) goto L15;
        if (r7 == 4) goto L14;
        if (r7 != 5) goto L11;
        r2 = 4;
    L17:
        if (r2 != 0) goto L19;
        return false;
    L19:
        return true;
    L11:
        if (r7 == 6) goto L17;
        r2 = 0;
        goto L17
    L14:
        r2 = 1;
        goto L17
    L15:
        r2 = 3;
        goto L17
    L16:
        r2 = 2;
        goto L17
    }

    public static int vG(Context r2) {
        return ny.pvs(r2, 60000);
    }

    public static String yiw(Context r1) {
        int r2 = vG(r1);
        if (r2 != 2) goto L5;
        return "2g";
    L5:
        if (r2 != 3) goto L7;
        return "3g";
    L7:
        if (r2 != 4) goto L9;
        return "wifi";
    L9:
        if (r2 != 5) goto L11;
        return "4g";
    L11:
        if (r2 == 6) goto L13;
        return "mobile";
    L13:
        return "5g";
    }
}
