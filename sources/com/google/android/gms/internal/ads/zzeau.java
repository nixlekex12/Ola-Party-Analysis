package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeau extends zzeas {
    private final Context zzg;
    private final Executor zzh;

    zzeau(Context r2, Executor r3) {
        this.zzg = r2;
        this.zzh = r3;
        this.zzf = new zzbwr(r2, com.google.android.gms.ads.internal.zzu.zzt().zzb(), this, this);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(Bundle r5) {
        Object r6 = this.zzb;
        monitor-enter(r6);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (this.zzd == true) goto L13;
        this.zzd = true;     // Catch: Throwable -> L15
        this.zzf.zzp().zzf(this.zze, new zzear(this));     // Catch: Throwable -> L9 Throwable -> L12
    L12:
        zzccn r1 = this.zza;     // Catch: Throwable -> L15
        zzebh r2 = new zzebh(1);     // Catch: Throwable -> L15
    L11:
        r1.zzd(r2);     // Catch: Throwable -> L15
    L9:
        th = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(th, "RemoteSignalsClientTask.onConnected");     // Catch: Throwable -> L15
        r1 = this.zza;     // Catch: Throwable -> L15
        r2 = new zzebh(1);     // Catch: Throwable -> L15
    L13:
        monitor-exit(r6);     // Catch: Throwable -> L15
    }

    public final com.google.common.util.concurrent.m zza(zzbxu r4) {
        Object r0 = this.zzb;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.zzc == false) goto L9;
        zzccn r5 = this.zza;     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r5;
    L9:
        this.zzc = true;     // Catch: Throwable -> L12
        this.zze = r4;     // Catch: Throwable -> L12
        this.zzf.checkAvailabilityAndConnect();     // Catch: Throwable -> L12
        this.zza.addListener(new zzeat(this), zzcci.zzf);     // Catch: Throwable -> L12
        zzeas.zzc(this.zzg, this.zza, this.zzh);     // Catch: Throwable -> L12
        zzccn r6 = this.zza;     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r6;
    }
}
