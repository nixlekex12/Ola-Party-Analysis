package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzdll implements zzban {
    final /* synthetic */ String zza;
    final /* synthetic */ zzdlo zzb;

    zzdll(zzdlo r1, String r2) {
        this.zza = r2;
        this.zzb = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzban
    public final void zzdp(zzbam r5) {
        zzbeg r0 = zzbep.zzbK;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L18;
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L6:
        if (r5.zzj == false) goto L12;
        zzdlo r6 = this.zzb;     // Catch: Throwable -> L14
        if (zzdlo.zze(r6) != null) goto L11;
        monitor-exit(this);     // Catch: Throwable -> L14
        return;
    L11:
        zzdlo.zzh(r6).put(this.zza, Boolean.TRUE);     // Catch: Throwable -> L14
        zzdlo r7 = this.zzb;     // Catch: Throwable -> L14
        r7.zzB(zzdlo.zze(r7).zzf(), zzdlo.zze(this.zzb).zzl(), zzdlo.zze(this.zzb).zzm(), true);     // Catch: Throwable -> L14
    L12:
        monitor-exit(this);     // Catch: Throwable -> L14
        return;
    L18:
        if (r5.zzj == false) goto L22;
        zzdlo r8 = this.zzb;
        String r1 = this.zza;
        zzdlo.zzh(r8).put(r1, Boolean.TRUE);
        zzdlo r9 = this.zzb;
        r9.zzB(zzdlo.zze(r9).zzf(), zzdlo.zze(this.zzb).zzl(), zzdlo.zze(this.zzb).zzm(), true);
        return;
    }
}
