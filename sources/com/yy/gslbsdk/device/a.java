package com.yy.gslbsdk.device;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.yy.gslbsdk.util.e;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static int a(Context r3) {
        if ("CN".equalsIgnoreCase(com.yy.gslbsdk.util.c.d) == true) goto L6;
        return 0;
    L6:
        if (com.yy.gslbsdk.util.c.R == true) goto L8;
        return 0;
    L8:
        if (r3 == null) goto L37;
        String r4 = ((TelephonyManager) r3.getSystemService("phone")).getSimOperator();     // Catch: Exception -> L32
        if (r4 != null) goto L12;
        return 0;
    L12:
        if (r4.equals("46000") == true) goto L42;
        if (r4.equals("46002") == true) goto L42;
        if (r4.equals("46007") == true) goto L42;
        if (r4.equals("46020") == true) goto L42;
        if (r4.equals("46001") == true) goto L41;
        if (r4.equals("46006") == true) goto L41;
        if (r4.equals("46003") == true) goto L40;
        if (r4.equals("46005") == true) goto L40;
        return 0;
    L40:
        return 1;
    L41:
        return 2;
    L42:
        return 3;
    L32:
        e = move-exception;
        e.b("DeviceMgr", "getISP() exception:" + e.getMessage());
        return 0;
    L37:
        return 0;
    }

    public static b b(Context r1) {
        return c(r1, d(r1));
    }

    public static b c(Context r1, int r2) {
        b r0 = new b();
        r0.f(r2);
        r0.e(a(r1));
        r0.h(com.yy.gslbsdk.control.a.l().i());
        r0.g(com.yy.gslbsdk.control.b.c());
        return r0;
    }

    public static int d(Context r3) {
        if (r3 != null) goto L35;
    L34:
        return 1;
    L35:
        ConnectivityManager r4 = (ConnectivityManager) r3.getSystemService("connectivity");     // Catch: Exception -> L32
        if (r4 != null) goto L7;
        return 1;
    L7:
        NetworkInfo r5 = r4.getActiveNetworkInfo();     // Catch: Exception -> L32
        if (r5 != null) goto L11;
        return 0;
    L11:
        if (r5.isAvailable() == true) goto L13;
    L31:
        return 0;
    L13:
        if (r5.isConnected() == false) goto L31;
        if (r5.getType() != 1) goto L20;
        return 2;
    L20:
        if (r5.getType() != 0) goto L30;
        switch(r5.getSubtype()) {
            case 1: goto L28;
            case 2: goto L28;
            case 3: goto L26;
            case 4: goto L28;
            case 5: goto L26;
            case 6: goto L26;
            case 7: goto L28;
            case 8: goto L26;
            case 9: goto L26;
            case 10: goto L26;
            case 11: goto L28;
            case 12: goto L23;
            case 13: goto L24;
            case 14: goto L23;
            case 15: goto L26;
            default: goto L23;
        };
    L23:
        return 1;
    L24:
        return 5;
    L26:
        return 4;
    L28:
        return 3;
    L30:
        return 1;
    L32:
        e = move-exception;
        e.b("DeviceMgr", "getNetworkType() exception:" + e.getMessage());
        goto L34
    }
}
