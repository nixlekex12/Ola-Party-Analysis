package com.huawei.hms.hatool;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* JADX INFO: loaded from: classes4.dex */
public class h {
    public static String a(int r0, String r1) {
        switch(r0) {
            case 1: goto L11;
            case 2: goto L11;
            case 3: goto L12;
            case 4: goto L11;
            case 5: goto L12;
            case 6: goto L12;
            case 7: goto L11;
            case 8: goto L12;
            case 9: goto L12;
            case 10: goto L12;
            case 11: goto L11;
            case 12: goto L12;
            case 13: goto L10;
            case 14: goto L12;
            case 15: goto L12;
            default: goto L4;
        };
    L10:
        return "4G";
    L11:
        return "2G";
    L12:
        return "3G";
    L4:
        if (r1.equalsIgnoreCase("TD-SCDMA") == true) goto L12;
        if (r1.equalsIgnoreCase("WCDMA") == true) goto L12;
        if (r1.equalsIgnoreCase("CDMA2000") == true) goto L12;
        return r1;
    }

    public static String a(Context r5) {
        if (r5 != null) goto L5;
    L27:
        y.f("hmsSdk", "not have network state phone permission!");
        return "";
    L5:
        if (r5.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", r5.getPackageName()) != 0) goto L27;
        ConnectivityManager r6 = (ConnectivityManager) r5.getSystemService("connectivity");
        if (r6 == null) goto L29;
        NetworkInfo r7 = r6.getActiveNetworkInfo();
        if (r7 != null) goto L12;
        return "";
    L12:
        if (r7.isConnected() == true) goto L14;
        return "";
    L14:
        if (r7.getType() != 1) goto L17;
        return "WIFI";
    L17:
        if (r7.getType() != 0) goto L20;
        String r0 = r7.getSubtypeName();
        y.c("hmsSdk", "Network getSubtypeName : " + r0);
        return a(r7.getSubtype(), r0);
    L20:
        if (r7.getType() != 16) goto L23;
        y.f("hmsSdk", "type name = COMPANION_PROXY");
        return "COMPANION_PROXY";
    L23:
        if (r7.getType() != 9) goto L25;
        y.c("hmsSdk", "type name = ETHERNET");
        return "ETHERNET";
    L25:
        y.c("hmsSdk", "type name = " + r7.getType());
        return "OTHER_NETWORK_TYPE";
    L29:
        return "";
    }
}
