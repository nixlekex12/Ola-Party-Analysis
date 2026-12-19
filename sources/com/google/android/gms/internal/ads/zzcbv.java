package com.google.android.gms.internal.ads;

import android.net.ConnectivityManager;
import android.net.Network;

/* JADX INFO: loaded from: classes3.dex */
final class zzcbv extends ConnectivityManager.NetworkCallback {
    final /* synthetic */ zzcby zza;

    zzcbv(zzcby r1) {
        this.zza = r1;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network r2) {
        zzcby.zzp(this.zza).set(true);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network r2) {
        zzcby.zzp(this.zza).set(false);
    }
}
