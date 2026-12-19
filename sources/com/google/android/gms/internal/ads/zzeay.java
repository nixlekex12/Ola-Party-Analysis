package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeay extends zzeas {
    private String zzg;
    private int zzh;

    zzeay(Context r3) {
        this.zzh = 1;
        this.zzf = new zzbwr(r3, com.google.android.gms.ads.internal.zzu.zzt().zzb(), this, this);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(@Nullable Bundle r5) {
        Object r6 = this.zzb;
        monitor-enter(r6);
    L21:
        th = move-exception;
        throw th;
    L5:
        if (this.zzd == true) goto L19;
        this.zzd = true;     // Catch: Throwable -> L21
        int r1 = this.zzh;     // Catch: Throwable -> L15 Throwable -> L18
        if (r1 != 2) goto L11;
        this.zzf.zzp().zze(this.zze, new zzear(this));     // Catch: Throwable -> L15 Throwable -> L18
    L26:
    L11:
        if (r1 != 3) goto L13;
        this.zzf.zzp().zzh(this.zzg, new zzear(this));     // Catch: Throwable -> L15 Throwable -> L18
        goto L26
    L13:
        this.zza.zzd(new zzebh(1));     // Catch: Throwable -> L15 Throwable -> L18
    L18:
        zzccn r2 = this.zza;     // Catch: Throwable -> L21
        zzebh r3 = new zzebh(1);     // Catch: Throwable -> L21
    L17:
        r2.zzd(r3);     // Catch: Throwable -> L21
    L15:
        th = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(th, "RemoteUrlAndCacheKeyClientTask.onConnected");     // Catch: Throwable -> L21
        r2 = this.zza;     // Catch: Throwable -> L21
        r3 = new zzebh(1);     // Catch: Throwable -> L21
    L19:
        monitor-exit(r6);     // Catch: Throwable -> L21
    }

    @Override // com.google.android.gms.internal.ads.zzeas, com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    public final void onConnectionFailed(@NonNull ConnectionResult r2) {
        com.google.android.gms.ads.internal.util.client.zzm.zze("Cannot connect to remote service, fallback to local instance.");
        zzebh r3 = new zzebh(1);
        this.zza.zzd(r3);
    }

    public final com.google.common.util.concurrent.m zza(zzbxu r5) {
        Object r0 = this.zzb;
        monitor-enter(r0);
        int r1 = this.zzh;     // Catch: Throwable -> L18
        if (r1 == 1) goto L11;
        if (r1 == 2) goto L11;
        com.google.common.util.concurrent.m r6 = zzgft.zzg(new zzebh(2));     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
        return r6;
    L11:
        if (this.zzc == false) goto L15;
        zzccn r7 = this.zza;     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
        return r7;
    L15:
        this.zzh = 2;     // Catch: Throwable -> L18
        this.zzc = true;     // Catch: Throwable -> L18
        this.zze = r5;     // Catch: Throwable -> L18
        this.zzf.checkAvailabilityAndConnect();     // Catch: Throwable -> L18
        this.zza.addListener(new zzeaw(this), zzcci.zzf);     // Catch: Throwable -> L18
        zzccn r8 = this.zza;     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
        return r8;
    L18:
        th = move-exception;
        throw th;
    }

    public final com.google.common.util.concurrent.m zzd(String r5) {
        Object r0 = this.zzb;
        monitor-enter(r0);
        int r1 = this.zzh;     // Catch: Throwable -> L18
        if (r1 == 1) goto L11;
        if (r1 == 3) goto L11;
        com.google.common.util.concurrent.m r6 = zzgft.zzg(new zzebh(2));     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
        return r6;
    L11:
        if (this.zzc == false) goto L15;
        zzccn r7 = this.zza;     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
        return r7;
    L15:
        this.zzh = 3;     // Catch: Throwable -> L18
        this.zzc = true;     // Catch: Throwable -> L18
        this.zzg = r5;     // Catch: Throwable -> L18
        this.zzf.checkAvailabilityAndConnect();     // Catch: Throwable -> L18
        this.zza.addListener(new zzeax(this), zzcci.zzf);     // Catch: Throwable -> L18
        zzccn r8 = this.zza;     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
        return r8;
    L18:
        th = move-exception;
        throw th;
    }
}
