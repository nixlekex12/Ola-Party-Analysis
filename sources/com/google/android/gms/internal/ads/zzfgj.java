package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzfgj implements zzepr {
    final /* synthetic */ zzfgk zza;

    zzfgj(zzfgk r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzepr
    public final void zza() {
        zzfgk r0 = this.zza;
        monitor-enter(r0);
        zzfgk.zzt(this.zza, null);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzepr
    public final /* bridge */ /* synthetic */ void zzb(Object r4) {
        zzfgk r0 = this.zza;
        monitor-enter(r0);
        zzfgk.zzt(this.zza, (zzdrh) r4);     // Catch: Throwable -> L10
        zzbeg r1 = zzbep.zzdy;     // Catch: Throwable -> L10
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L7;
        zzfhh r5 = ((zzdrh) r4).zzd();     // Catch: Throwable -> L10
        r5.zza = zzfgk.zzs(this.zza);     // Catch: Throwable -> L10
    L7:
        zzfgk.zzr(this.zza).zzj();     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
