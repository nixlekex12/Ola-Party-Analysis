package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zziz implements Runnable {
    final /* synthetic */ zziu zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzjb zzc;

    zziz(zzjb r1, zziu r2, long r3) {
        this.zzc = r1;
        this.zza = r2;
        this.zzb = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzjb.zzq(this.zzc, this.zza, false, this.zzb);
        zzjb r0 = this.zzc;
        r0.zza = null;
        r0.zzs.zzt().zzG(null);
    }
}
