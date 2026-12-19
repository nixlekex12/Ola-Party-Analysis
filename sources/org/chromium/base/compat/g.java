package org.chromium.base.compat;

import android.net.ConnectivityManager;
import android.os.Handler;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class g {
    public static /* bridge */ /* synthetic */ void a(ConnectivityManager r0, ConnectivityManager.NetworkCallback r1, Handler r2) {
        r0.registerDefaultNetworkCallback(r1, r2);
    }
}
