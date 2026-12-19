package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import java.util.Locale;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzecx extends zzeda {
    private zzbwv zzh;

    zzecx(Context r1, ScheduledExecutorService r2) {
        this.zze = r1;
        this.zzf = com.google.android.gms.ads.internal.zzu.zzt().zzb();
        this.zzg = r2;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final synchronized void onConnected(@Nullable Bundle r4) {
        monitor-enter(this);
    L18:
        th = move-exception;
        throw th;
    L4:
        if (this.zzc == true) goto L16;
        this.zzc = true;     // Catch: Throwable -> L18
        this.zzd.zzp().zzf(this.zzh, new zzecz(this));     // Catch: Throwable -> L9 RemoteException -> L13
        monitor-exit(this);
        return;
    L13:
        this.zza.zzd(new zzebh(1));     // Catch: Throwable -> L18
        return;
    L9:
        th = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(th, "RemoteAdsServiceSignalClientTask.onConnected");     // Catch: Throwable -> L18
        this.zza.zzd(th);     // Catch: Throwable -> L18
        return;
    L16:
        monitor-exit(this);
    }

    @Override // com.google.android.gms.internal.ads.zzeda, com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnectionSuspended(int r5) {
        String r6 = String.format(Locale.US, "Remote ad service connection suspended, cause: %d.", new Object[]{Integer.valueOf(r5)});
        com.google.android.gms.ads.internal.util.client.zzm.zze(r6);
        this.zza.zzd(new zzebh(1, r6));
    }

    public final synchronized com.google.common.util.concurrent.m zza(zzbwv r3, long r4) {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if (this.zzb == false) goto L9;
        com.google.common.util.concurrent.m r5 = zzgft.zzo(this.zza, r4, TimeUnit.MILLISECONDS, this.zzg);     // Catch: Throwable -> L12
        monitor-exit(this);
        return r5;
    L9:
        this.zzb = true;     // Catch: Throwable -> L12
        this.zzh = r3;     // Catch: Throwable -> L12
        zzb();     // Catch: Throwable -> L12
        com.google.common.util.concurrent.m r6 = zzgft.zzo(this.zza, r4, TimeUnit.MILLISECONDS, this.zzg);     // Catch: Throwable -> L12
        r6.addListener(new zzecw(this), zzcci.zzf);     // Catch: Throwable -> L12
        monitor-exit(this);
        return r6;
    }
}
