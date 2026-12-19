package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzkt extends zzao {
    final /* synthetic */ zzku zza;

    zzkt(zzku r1, zzhd r2) {
        this.zza = r1;
        super(r2);
    }

    @Override // com.google.android.gms.measurement.internal.zzao
    public final void zzc() {
        this.zza.zza();
        this.zza.zzs.zzaz().zzj().zza("Starting upload from DelayedRunnable");
        this.zza.zzf.zzW();
    }
}
