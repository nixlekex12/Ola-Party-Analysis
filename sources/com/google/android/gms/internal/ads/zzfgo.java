package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzfgo implements zzepr {
    final /* synthetic */ zzfgq zza;

    zzfgo(zzfgq r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzepr
    public final void zza() {
        zzfgq r0 = this.zza;
        monitor-enter(r0);
        zzfgq.zzx(this.zza, null);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzepr
    public final /* bridge */ /* synthetic */ void zzb(Object r4) {
        zzfgq r0 = this.zza;
        monitor-enter(r0);
        zzfgq.zzx(this.zza, (zzdrh) r4);     // Catch: Throwable -> L10
        zzbeg r1 = zzbep.zzdy;     // Catch: Throwable -> L10
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L7;
        zzfhh r5 = ((zzdrh) r4).zzd();     // Catch: Throwable -> L10
        r5.zza = zzfgq.zzw(this.zza);     // Catch: Throwable -> L10
    L7:
        zzfgq.zzv(this.zza).zzj();     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
