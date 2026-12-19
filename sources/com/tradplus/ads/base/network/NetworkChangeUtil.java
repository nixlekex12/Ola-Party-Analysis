package com.tradplus.ads.base.network;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* JADX INFO: loaded from: classes4.dex */
public class NetworkChangeUtil {
    public NetworkChangeUtil() {
    }

    public static int getConnectivityStatus(Context r2) {
        NetworkInfo r3 = ((ConnectivityManager) r2.getSystemService("connectivity")).getActiveNetworkInfo();
        if (r3 != null) goto L5;
        return 0;
    L5:
        if (r3.getType() != 1) goto L8;
        return 1;
    L8:
        if (r3.getType() != 0) goto L13;
        return 2;
    L13:
        return 0;
    }
}
