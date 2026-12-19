package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeap extends zzeas {
    private final Context zzg;
    private final Executor zzh;

    public zzeap(Context r2, Executor r3) {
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
        this.zzf.zzp().zzg(this.zze, new zzear(this));     // Catch: Throwable -> L9 Throwable -> L12
    L12:
        zzccn r1 = this.zza;     // Catch: Throwable -> L15
        zzebh r2 = new zzebh(1);     // Catch: Throwable -> L15
    L11:
        r1.zzd(r2);     // Catch: Throwable -> L15
    L9:
        th = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(th, "RemoteAdRequestClientTask.onConnected");     // Catch: Throwable -> L15
        r1 = this.zza;     // Catch: Throwable -> L15
        r2 = new zzebh(1);     // Catch: Throwable -> L15
    L13:
        monitor-exit(r6);     // Catch: Throwable -> L15
    }

    @Override // com.google.android.gms.internal.ads.zzeas, com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    public final void onConnectionFailed(@NonNull ConnectionResult r2) {
        com.google.android.gms.ads.internal.util.client.zzm.zze("Cannot connect to remote service, fallback to local instance.");
        zzebh r3 = new zzebh(1);
        this.zza.zzd(r3);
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
        this.zza.addListener(new zzeao(this), zzcci.zzf);     // Catch: Throwable -> L12
        zzeas.zzc(this.zzg, this.zza, this.zzh);     // Catch: Throwable -> L12
        zzccn r6 = this.zza;     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r6;
    }
}
