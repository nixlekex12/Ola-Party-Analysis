package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.DeadObjectException;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.BaseGmsClient;

/* JADX INFO: loaded from: classes3.dex */
final class zzbcs implements BaseGmsClient.BaseConnectionCallbacks {
    final /* synthetic */ zzbcu zza;

    zzbcs(zzbcu r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(@Nullable Bundle r3) {
        Object r4 = zzbcu.zze(this.zza);
        monitor-enter(r4);
        zzbcu r0 = this.zza;     // Catch: Throwable -> L8 DeadObjectException -> L10
        if (zzbcu.zzc(r0) == null) goto L12;
        zzbcu.zzk(r0, zzbcu.zzc(r0).zzq());     // Catch: Throwable -> L8 DeadObjectException -> L10
    L12:
        zzbcu.zze(this.zza).notifyAll();     // Catch: Throwable -> L8
        monitor-exit(r4);     // Catch: Throwable -> L8
        return;
    L10:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Unable to obtain a cache service instance.", e);     // Catch: Throwable -> L8
        zzbcu.zzh(this.zza);     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnectionSuspended(int r3) {
        Object r4 = zzbcu.zze(this.zza);
        monitor-enter(r4);
        zzbcu.zzk(this.zza, null);     // Catch: Throwable -> L7
        zzbcu.zze(this.zza).notifyAll();     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
