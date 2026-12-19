package org.chromium.base.compat;

import android.net.ConnectivityManager;
import android.net.Network;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class a {
    public static /* bridge */ /* synthetic */ Network a(ConnectivityManager r0) {
        return r0.getBoundNetworkForProcess();
    }
}
