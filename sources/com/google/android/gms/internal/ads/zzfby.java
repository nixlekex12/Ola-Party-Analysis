package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzfby implements zzgfp {
    final /* synthetic */ zzepr zza;
    final /* synthetic */ zzfmn zzb;
    final /* synthetic */ zzfmc zzc;
    final /* synthetic */ zzfca zzd;
    final /* synthetic */ zzfcb zze;

    zzfby(zzfcb r1, zzepr r2, zzfmn r3, zzfmc r4, zzfca r5) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r1;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [com.google.android.gms.internal.ads.zzcys, java.lang.Object] */
    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r6) {
        zzcrp r0 = (zzcrp) zzfcb.zzg(this.zze).zzd();
        if (r0 != null) goto L5;
        final com.google.android.gms.ads.internal.client.zze r2 = zzfiq.zzb(r6, null);
    L6:
        zzfcb r3 = this.zze;
        monitor-enter(r3);
        zzfcb.zzj(this.zze, null);     // Catch: Throwable -> L22
        if (r0 == null) goto L13;
        r0.zzc().zzdB(r2);     // Catch: Throwable -> L22
        zzbeg r1 = zzbep.zzil;     // Catch: Throwable -> L22
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L14;
        zzfcb.zzi(this.zze).execute(new zzfbx(this, r2));     // Catch: Throwable -> L22
    L14:
        zzfil.zzb(r2.zza, r6, "AppOpenAdLoader.onFailure");     // Catch: Throwable -> L22
        this.zza.zza();     // Catch: Throwable -> L22
        if (((Boolean) zzbgd.zzc.zze()).booleanValue() == false) goto L19;
        zzfmn r4 = this.zzb;     // Catch: Throwable -> L22
        if (r4 == null) goto L19;
        r4.zzc(r2);     // Catch: Throwable -> L22
        zzfmc r5 = this.zzc;     // Catch: Throwable -> L22
        r5.zzi(r6);     // Catch: Throwable -> L22
        r5.zzh(false);     // Catch: Throwable -> L22
        r4.zza(r5);     // Catch: Throwable -> L22
        r4.zzi();     // Catch: Throwable -> L22
    L20:
        monitor-exit(r3);     // Catch: Throwable -> L22
        return;
    L19:
        zzfmq r7 = zzfcb.zzh(this.zze);     // Catch: Throwable -> L22
        zzfmc r8 = this.zzc;     // Catch: Throwable -> L22
        r8.zza(r2);     // Catch: Throwable -> L22
        r8.zzi(r6);     // Catch: Throwable -> L22
        r8.zzh(false);     // Catch: Throwable -> L22
        r7.zzb(r8.zzn());     // Catch: Throwable -> L22
        goto L20
    L13:
        zzfcb.zzf(this.zze).zzdB(r2);     // Catch: Throwable -> L22
        zzfcb.zzd(this.zze, this.zzd).zzh().zzb().zzc().zzh();     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        throw th;
    L5:
        r2 = r0.zzb().zza(r6);
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final /* bridge */ /* synthetic */ void zzb(Object r6) {
        zzcup r7 = (zzcup) r6;
        zzfcb r0 = this.zze;
        monitor-enter(r0);
        zzfcb.zzj(this.zze, null);     // Catch: Throwable -> L15
        zzbeg r1 = zzbep.zzil;     // Catch: Throwable -> L15
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L7;
        r7.zzn().zzb(zzfcb.zzf(this.zze));     // Catch: Throwable -> L15
    L7:
        this.zza.zzb(r7);     // Catch: Throwable -> L15
        if (((Boolean) zzbgd.zzc.zze()).booleanValue() == false) goto L12;
        zzfmn r2 = this.zzb;     // Catch: Throwable -> L15
        if (r2 == null) goto L12;
        r2.zzh(r7.zzp().zzb);     // Catch: Throwable -> L15
        r2.zzf(r7.zzl().zzg());     // Catch: Throwable -> L15
        zzfmc r8 = this.zzc;     // Catch: Throwable -> L15
        r8.zzh(true);     // Catch: Throwable -> L15
        r2.zza(r8);     // Catch: Throwable -> L15
        r2.zzi();     // Catch: Throwable -> L15
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L12:
        zzfmq r3 = zzfcb.zzh(this.zze);     // Catch: Throwable -> L15
        zzfmc r4 = this.zzc;     // Catch: Throwable -> L15
        r4.zzb(r7.zzp().zzb);     // Catch: Throwable -> L15
        r4.zze(r7.zzl().zzg());     // Catch: Throwable -> L15
        r4.zzh(true);     // Catch: Throwable -> L15
        r3.zzb(r4.zzn());     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    }
}
