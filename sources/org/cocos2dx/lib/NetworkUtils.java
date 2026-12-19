package org.cocos2dx.lib;

import android.app.Activity;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* JADX INFO: loaded from: classes11.dex */
public class NetworkUtils {
    private static volatile NetworkInfo sNetworkInfo;

    public NetworkUtils() {
    }

    private static NetworkInfo getActiveNetwork(Activity r2) {
        NetworkInfo r0 = sNetworkInfo;
        if (r0 != null) goto L6;
    L4:
        sNetworkInfo = getActiveNetworkFromService(r2);
        return sNetworkInfo;
    L6:
        if (r0.isAvailable() == false) goto L4;
        if (r0.isConnectedOrConnecting() == false) goto L4;
        return r0;
    }

    private static NetworkInfo getActiveNetworkFromService(Context r2) {
        if (r2 == null) goto L14;
    L8:
        th = move-exception;
        th.printStackTrace();
        return null;
    L5:
        if (r2.getSystemService("connectivity") == null) goto L15;
        return ((ConnectivityManager) r2.getSystemService("connectivity")).getActiveNetworkInfo();
    L15:
        return null;
    L14:
        return null;
    }

    public static int getNetworkType(Context r7) {
        NetworkInfo r8 = getActiveNetworkFromService(r7);
        if (r8 == null) goto L41;
        int r5 = r8.getType();
        if (r5 != 1) goto L7;
    L40:
        return 1;
    L7:
        if (r5 == 6) goto L40;
        if (r5 != 0) goto L39;
        int r9 = r8.getSubtype();
        if (r9 == 7) goto L38;
        if (r9 == 3) goto L38;
        if (r9 == 14) goto L38;
        if (r9 == 5) goto L38;
        if (r9 == 6) goto L38;
        if (r9 == 12) goto L38;
        if (r9 == 8) goto L38;
        if (r9 == 10) goto L38;
        if (r9 == 15) goto L38;
        if (r9 == 9) goto L38;
        if (r9 == 1) goto L37;
        if (r9 == 4) goto L37;
        if (r9 == 2) goto L37;
        if (r9 == 11) goto L37;
        if (r9 != 13) goto L39;
        return 4;
    L37:
        return 2;
    L38:
        return 3;
    L39:
        return 5;
    L41:
        return 0;
    }
}
