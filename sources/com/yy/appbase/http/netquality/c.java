package com.yy.appbase.http.netquality;

import android.net.ConnectivityManager;
import android.net.Network;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c {
    public static /* bridge */ /* synthetic */ boolean a(ConnectivityManager r0, Network r1) {
        return r0.bindProcessToNetwork(r1);
    }
}
