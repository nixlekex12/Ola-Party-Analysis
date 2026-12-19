package org.chromium.base.compat;

import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.os.Handler;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class h {
    public static /* bridge */ /* synthetic */ void a(ConnectivityManager r0, NetworkRequest r1, ConnectivityManager.NetworkCallback r2, Handler r3) {
        r0.registerNetworkCallback(r1, r2, r3);
    }
}
