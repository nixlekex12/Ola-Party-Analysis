package com.tradplus.ads.base;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class CommonUtil {
    public CommonUtil() {
    }

    public static int dip2px(Context r0, float r1) {
        return (int) ((r1 * r0.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static int getResId(Context r1, String r2, String r3) {
        if (r1 != null) goto L4;
        return -1;
    L4:
        return r1.getResources().getIdentifier(r2, r3, r1.getPackageName());
    }

    public static boolean isGranted(String r4, Context r5) {
    L11:
        return false;
    L5:
        if (r5.getPackageManager().checkPermission(r4, r5.getPackageName()) != 0) goto L8;
        boolean r6 = true;
        String r7 = "Permission " + r4 + " is granted";     // Catch: Exception -> L11
    L9:
        Log.d("CommonUtils", r7);     // Catch: Exception -> L11
        return r6;
    L8:
        r7 = "Permission " + r4 + " is NOT granted";     // Catch: Exception -> L11
        r6 = false;
        goto L9
    }

    public static boolean isNetConnect(Context r2) {
        NetworkInfo r3 = ((ConnectivityManager) r2.getSystemService("connectivity")).getActiveNetworkInfo();     // Catch: Exception -> L9
        if (r3 == null) goto L12;
        if (r3.isAvailable() == false) goto L13;
        return true;
    L13:
        return false;
    L12:
        return false;
    L14:
        return false;
    }

    public static <T extends String> boolean isNotNullOrEmpty(T r0) {
        if (r0 != null) goto L4;
    L6:
        return false;
    L4:
        if (r0.length() <= 0) goto L6;
        return true;
    }

    public static <T extends String> boolean isNullOrEmpty(T r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.length() == 0) goto L7;
        return false;
    }
}
