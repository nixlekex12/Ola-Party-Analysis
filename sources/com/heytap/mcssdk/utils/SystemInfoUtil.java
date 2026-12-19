package com.heytap.mcssdk.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.SystemProperties;
import android.telephony.TelephonyManager;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"DefaultLocale"})
public class SystemInfoUtil {
    public SystemInfoUtil() {
    }

    public static String getAndroidVersion() {
        return Build.VERSION.RELEASE;
    }

    public static String getCarrierName(Context r2) {
        String r3 = getOperator(r2).toLowerCase();
        r3.hashCode();
        byte r1 = -1;
        switch(r3.hashCode()) {
            case -42227884: goto L38;
            case 278980793: goto L34;
            case 394699659: goto L30;
            case 507293352: goto L26;
            case 618558396: goto L22;
            case 618596989: goto L18;
            case 618663094: goto L14;
            case 623012218: goto L10;
            case 1661280486: goto L6;
            default: goto L41;
        };
    L41:
        switch(r1) {
            case 0: goto L45;
            case 1: goto L44;
            case 2: goto L44;
            case 3: goto L43;
            case 4: goto L45;
            case 5: goto L44;
            case 6: goto L43;
            case 7: goto L43;
            case 8: goto L45;
            default: goto L42;
        };
    L42:
        return "none";
    L43:
        return "China Unicom";
    L44:
        return "China Mobile";
    L45:
        return "China Net";
    L6:
        if (r3.equals("chinanet") == false) goto L41;
        r1 = 8;
        goto L41
    L10:
        if (r3.equals("china unicom") == false) goto L41;
        r1 = 7;
        goto L41
    L14:
        if (r3.equals("中国联通") == false) goto L41;
        r1 = 6;
        goto L41
    L18:
        if (r3.equals("中国移动") == false) goto L41;
        r1 = 5;
        goto L41
    L22:
        if (r3.equals("中国电信") == false) goto L41;
        r1 = 4;
        goto L41
    L26:
        if (r3.equals("chinaunicom") == false) goto L41;
        r1 = 3;
        goto L41
    L30:
        if (r3.equals("china mobile") == false) goto L41;
        r1 = 2;
        goto L41
    L34:
        if (r3.equals("chinamobile") == false) goto L41;
        r1 = 1;
        goto L41
    L38:
        if (r3.equals("china net") == false) goto L41;
        r1 = 0;
        goto L41
    }

    public static String getModel() {
        String r0 = Build.MODEL;
        if (isEmpty(r0) == false) goto L7;
        LogUtil.w("No MODEL.");
        return "0";
    L7:
        return r0.toUpperCase();
    }

    public static String getOperator(Context r2) {
        TelephonyManager r3 = (TelephonyManager) r2.getSystemService("phone");     // Catch: Exception -> L7
        if (r3 == null) goto L12;
        return r3.getNetworkOperatorName();
    L12:
        return "";
    L7:
        e = move-exception;
        LogUtil.e(e);
        return "";
    }

    public static String getRomVersion() {
        return SystemProperties.get("ro.build.display.id", "");
    }

    private static boolean isEmpty(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
        return true;
    L5:
        if ("null".equals(r1) == true) goto L11;
        return false;
    L11:
        return true;
    }
}
