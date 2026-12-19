package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
final class zzbe implements zzbf {
    private final zzg zza;
    private final String zzb;

    public zzbe(zzg r1, String r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.measurement.zzbf
    public final zzg zza(zzap r3) {
        zzg r0 = this.zza.zza();
        r0.zze(this.zzb, r3);
        return r0;
    }
}
