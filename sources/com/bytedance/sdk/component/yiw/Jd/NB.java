package com.bytedance.sdk.component.yiw.Jd;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class NB {
    public static boolean pvs(Context r6) {
        ConnectivityManager r7 = (ConnectivityManager) r6.getSystemService("connectivity");     // Catch: Throwable -> L18
        if (r7 != null) goto L6;
        return false;
    L6:
        NetworkInfo[] r8 = r7.getAllNetworkInfo();     // Catch: Throwable -> L18
        if (r8 == null) goto L20;
        int r1 = r8.length;     // Catch: Throwable -> L18
        int r2 = 0;
    L9:
        if (r2 >= r1) goto L20;
        NetworkInfo r3 = r8[r2];     // Catch: Throwable -> L18
        if (r3.getState() == NetworkInfo.State.CONNECTED) goto L16;
        if (r3.getState() == NetworkInfo.State.CONNECTING) goto L26;
        r2 = r2 + 1;
        goto L9
    L26:
        return true;
    L16:
        return true;
    L20:
        return false;
    L18:
        th = move-exception;
        Log.e("ignored", th.toString());
        goto L20
    }
}
