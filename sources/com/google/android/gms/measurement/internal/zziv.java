package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
final class zziv implements Runnable {
    final /* synthetic */ Bundle zza;
    final /* synthetic */ zziu zzb;
    final /* synthetic */ zziu zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ zzjb zze;

    zziv(zzjb r1, Bundle r2, zziu r3, zziu r4, long r5) {
        this.zze = r1;
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzjb.zzp(this.zze, this.zza, this.zzb, this.zzc, this.zzd);
    }
}
