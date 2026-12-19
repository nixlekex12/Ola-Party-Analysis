package com.google.android.gms.internal.ads;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

/* JADX INFO: loaded from: classes3.dex */
final class zzaxg extends ConnectivityManager.NetworkCallback {
    final /* synthetic */ zzaxh zza;

    zzaxg(zzaxh r1) {
        this.zza = r1;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network r2, NetworkCapabilities r3) {
        monitor-enter(zzaxh.class);
        zzaxh.zzd(this.zza, r3);     // Catch: Throwable -> L7
        monitor-exit(zzaxh.class);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network r3) {
        monitor-enter(zzaxh.class);
        zzaxh.zzd(this.zza, null);     // Catch: Throwable -> L7
        monitor-exit(zzaxh.class);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
