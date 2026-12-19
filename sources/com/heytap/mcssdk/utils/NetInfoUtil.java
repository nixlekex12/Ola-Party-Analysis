package com.heytap.mcssdk.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"DefaultLocale"})
public class NetInfoUtil {
    public NetInfoUtil() {
    }

    @SuppressLint({"DefaultLocale"})
    public static String getNetType(Context r2) {
        ConnectivityManager r3 = (ConnectivityManager) r2.getSystemService("connectivity");     // Catch: Exception -> L14
        if (r3 == null) goto L6;
        NetworkInfo r4 = r3.getActiveNetworkInfo();     // Catch: Exception -> L14
    L7:
        if (r4 == null) goto L19;
        String r0 = r4.getTypeName().toUpperCase();     // Catch: Exception -> L14
        if (r0.equals("MOBILE") == false) goto L20;
        String r5 = r4.getExtraInfo();     // Catch: Exception -> L14
        if (TextUtils.isEmpty(r5) == true) goto L21;
        return r5.toUpperCase();
    L21:
        return r0;
    L20:
        return r0;
    L19:
        return "0";
    L6:
        r4 = null;
    L14:
        e = move-exception;
        LogUtil.e(e);
        return "0";
    }

    private static int getNetworkClassByType(int r1) {
        int r0 = -101;
        if (r1 == (-101)) goto L15;
        r0 = -1;
        if (r1 == (-1)) goto L15;
        switch(r1) {
            case 1: goto L13;
            case 2: goto L13;
            case 3: goto L11;
            case 4: goto L13;
            case 5: goto L11;
            case 6: goto L11;
            case 7: goto L13;
            case 8: goto L11;
            case 9: goto L11;
            case 10: goto L11;
            case 11: goto L13;
            case 12: goto L11;
            case 13: goto L9;
            case 14: goto L11;
            case 15: goto L11;
            default: goto L7;
        };
    L7:
        return 0;
    L9:
        return 3;
    L11:
        return 2;
    L13:
        return 1;
    L15:
        return r0;
    }

    public static String getNetworkType(Context r6) {
        int r3 = 0;
        ConnectivityManager r4 = (ConnectivityManager) r6.getSystemService("connectivity");     // Catch: Exception -> L21
        if (r4 == null) goto L6;
        NetworkInfo r5 = r4.getActiveNetworkInfo();     // Catch: Exception -> L21
    L7:
        if (r5 != null) goto L9;
    L20:
        r3 = -1;
    L23:
        int r7 = getNetworkClassByType(r3);
        if (r7 == (-101)) goto L36;
        if (r7 == (-1)) goto L40;
        if (r7 == 0) goto L41;
        if (r7 != 1) goto L29;
        return "2G";
    L29:
        if (r7 != 2) goto L31;
        return "3G";
    L31:
        if (r7 != 3) goto L45;
        return "4G";
    L45:
        return GrsBaseInfo.CountryCodeSource.UNKNOWN;
    L41:
        return GrsBaseInfo.CountryCodeSource.UNKNOWN;
    L40:
        return GrsBaseInfo.CountryCodeSource.UNKNOWN;
    L36:
        return "WIFI";
    L9:
        if (r5.isAvailable() == false) goto L20;
        if (r5.isConnected() == false) goto L20;
        int r8 = r5.getType();     // Catch: Exception -> L21
        if (r8 != 1) goto L15;
        r3 = -101;
        goto L23
    L15:
        if (r8 != 0) goto L23;
        TelephonyManager r9 = (TelephonyManager) r6.getSystemService("phone");     // Catch: Exception -> L21
        if (r9 == null) goto L23;
        r3 = r9.getNetworkType();     // Catch: Exception -> L21
        goto L23
    L6:
        r5 = null;
    L21:
        e = move-exception;
        e.printStackTrace();
        goto L23
    }

    public static boolean is2GNetwork(Context r2) {
        String r3 = getNetType(r2);     // Catch: Exception -> L16
        if (r3.equals("UNINET") == true) goto L22;
        if (r3.equals("UNIWAP") == true) goto L22;
        if (r3.equals("CMNET") == true) goto L22;
        if (r3.equals("CMWAP") == true) goto L22;
        if (r3.equals("CTNET") == true) goto L22;
        if (r3.equals("CTWAP") == true) goto L22;
        return false;
    L22:
        return true;
    L16:
        e = move-exception;
        LogUtil.e(e);
        return false;
    }

    public static boolean is3GNetwork(Context r2) {
        String r3 = getNetType(r2);     // Catch: Exception -> L8
        if (r3.equals("3GNET") == true) goto L14;
        if (r3.equals("3GWAP") == true) goto L14;
        return false;
    L14:
        return true;
    L8:
        e = move-exception;
        LogUtil.e(e);
        return false;
    }

    public static boolean isConnectNet(Context r2) {
        NetworkInfo r3 = ((ConnectivityManager) r2.getSystemService("connectivity")).getActiveNetworkInfo();     // Catch: Exception -> L7
        if (r3 == null) goto L12;
        return r3.isConnected();
    L12:
        return false;
    L7:
        e = move-exception;
        LogUtil.e(e);
        return false;
    }

    public static boolean isWapNet(Context r1) {
        String r2 = getNetType(r1);
        if (r2.equals("CMWAP") == false) goto L5;
        return true;
    L5:
        if (r2.equals("3GWAP") == false) goto L7;
        return true;
    L7:
        if (r2.equals("UNIWAP") == true) goto L14;
        return false;
    L14:
        return true;
    }

    public static boolean isWifiNetWork(Context r1) {
        return getNetType(r1).equals("WIFI");
    L4:
        e = move-exception;
        LogUtil.e(e);
        return false;
    }
}
