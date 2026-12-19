package com.yy.pushsvc.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;

/* JADX INFO: loaded from: classes10.dex */
public class NetUtil {
    public NetUtil() {
    }

    private static NetworkInfo getActiveNetworkInfo(Context r1) {
        return ((ConnectivityManager) r1.getSystemService("connectivity")).getActiveNetworkInfo();
    }

    public static int getNetWorkType(Context r3) {
        if (r3 == null) goto L25;
        NetworkInfo r4 = getActiveNetworkInfo(r3.getApplicationContext());
        if (r4 == null) goto L25;
        if (r4.isAvailable() == false) goto L25;
        if (r4.getType() != 1) goto L12;
        return 1;
    L12:
        if (r4.getType() == 0) goto L14;
        return 5;
    L14:
        switch(r4.getSubtype()) {
            case 1: goto L32;
            case 2: goto L32;
            case 3: goto L23;
            case 4: goto L32;
            case 5: goto L23;
            case 6: goto L23;
            case 7: goto L32;
            case 8: goto L23;
            case 9: goto L23;
            case 10: goto L23;
            case 11: goto L32;
            case 12: goto L23;
            case 13: goto L30;
            case 14: goto L23;
            case 15: goto L23;
            case 16: goto L32;
            case 17: goto L23;
            case 18: goto L30;
            default: goto L15;
        };
    L15:
        String r5 = r4.getSubtypeName();
        if (r5.equalsIgnoreCase("TD-SCDMA") == true) goto L23;
        if (r5.equalsIgnoreCase("WCDMA") == true) goto L23;
        if (r5.equalsIgnoreCase("CDMA2000") == true) goto L23;
        return 5;
    L23:
        return 3;
    L30:
        return 4;
    L32:
        return 2;
    L25:
        return -1;
    }

    public static boolean isNetworkAvailable(Context r3) {
        ConnectivityManager r4 = (ConnectivityManager) r3.getSystemService("connectivity");     // Catch: Throwable -> L13
        NetworkInfo r1 = null;
        if (r4 == null) goto L6;
        r1 = r4.getActiveNetworkInfo();     // Catch: Throwable -> L13
    L6:
        if (r1 != null) goto L8;
        return false;
    L8:
        if (r1.isConnected() == false) goto L19;
        if (r1.isAvailable() == false) goto L20;
        return true;
    L20:
        return false;
    L19:
        return false;
    L13:
        th = move-exception;
        Log.e("NetUtil", "isNetworkAvailable exception:" + th);
        return false;
    }
}
