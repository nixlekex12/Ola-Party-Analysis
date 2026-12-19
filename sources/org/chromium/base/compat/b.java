package org.chromium.base.compat;

import android.net.ConnectivityManager;
import android.net.Network;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class b {
    public static /* bridge */ /* synthetic */ void a(ConnectivityManager r0, Network r1, boolean r2) {
        r0.reportNetworkConnectivity(r1, r2);
    }
}
