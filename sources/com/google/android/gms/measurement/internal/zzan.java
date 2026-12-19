package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzan implements Runnable {
    final /* synthetic */ zzhd zza;
    final /* synthetic */ zzao zzb;

    zzan(zzao r1, zzhd r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzax();
        if (zzaa.zza() == false) goto L6;
        this.zza.zzaA().zzp(this);
        return;
    L6:
        boolean r0 = this.zzb.zze();
        zzao.zza(this.zzb, 0);
        if (r0 == false) goto L10;
        this.zzb.zzc();
        return;
    }
}
