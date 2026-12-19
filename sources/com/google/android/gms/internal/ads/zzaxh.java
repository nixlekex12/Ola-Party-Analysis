package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Build;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaxh {
    private NetworkCapabilities zza;

    zzaxh(ConnectivityManager r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (Build.VERSION.SDK_INT < 24) goto L23;
        androidx.work.impl.constraints.trackers.f.a(r3, new zzaxg(this));     // Catch: RuntimeException -> L9
        return;
    L10:
        monitor-enter(zzaxh.class);
        this.zza = null;     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        throw th;
    }

    public static zzaxh zzc(Context r2) {
        if (r2 != null) goto L4;
        return null;
    L4:
        return new zzaxh((ConnectivityManager) r2.getSystemService("connectivity"));
    }

    static /* bridge */ /* synthetic */ void zzd(zzaxh r0, NetworkCapabilities r1) {
        r0.zza = r1;
    }

    public final long zza() {
        monitor-enter(zzaxh.class);
        NetworkCapabilities r1 = this.zza;     // Catch: Throwable -> L24
        if (r1 != null) goto L7;
    L21:
        monitor-exit(zzaxh.class);     // Catch: Throwable -> L24
        return -1;
    L7:
        if (r1.hasTransport(4) == false) goto L12;
        monitor-exit(zzaxh.class);     // Catch: Throwable -> L24
        return 2;
    L12:
        if (this.zza.hasTransport(1) == false) goto L17;
        monitor-exit(zzaxh.class);     // Catch: Throwable -> L24
        return 1;
    L17:
        if (this.zza.hasTransport(0) == false) goto L21;
        monitor-exit(zzaxh.class);     // Catch: Throwable -> L24
        return 0;
    L24:
        th = move-exception;
        throw th;
    }

    public final NetworkCapabilities zzb() {
        return this.zza;
    }
}
