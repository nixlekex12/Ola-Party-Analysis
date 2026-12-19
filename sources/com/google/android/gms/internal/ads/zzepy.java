package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzepy implements zzgfp {
    final /* synthetic */ zzepr zza;
    final /* synthetic */ zzfmn zzb;
    final /* synthetic */ zzfmc zzc;
    final /* synthetic */ zzdkd zzd;
    final /* synthetic */ zzepz zze;

    zzepy(zzepz r1, zzepr r2, zzfmn r3, zzfmc r4, zzdkd r5) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r5) {
        final com.google.android.gms.ads.internal.client.zze r0 = this.zzd.zza().zza(r5);
        this.zzd.zzb().zzdB(r0);
        zzepz.zzc(this.zze).zzB().execute(new zzepx(this, r0));
        zzfil.zzb(r0.zza, r5, "NativeAdLoader.onFailure");
        this.zza.zza();
        if (((Boolean) zzbgd.zzc.zze()).booleanValue() == false) goto L8;
        zzfmn r1 = this.zzb;
        if (r1 == null) goto L8;
        r1.zzc(r0);
        zzfmc r2 = this.zzc;
        r2.zzi(r5);
        r2.zzh(false);
        r1.zza(r2);
        r1.zzi();
        return;
    L8:
        zzepz r3 = this.zze;
        zzfmc r4 = this.zzc;
        zzfmq r6 = zzepz.zze(r3);
        r4.zza(r0);
        r4.zzi(r5);
        r4.zzh(false);
        r6.zzb(r4.zzn());
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final /* bridge */ /* synthetic */ void zzb(Object r6) {
        zzepz r0 = this.zze;
        zzcup r7 = (zzcup) r6;
        monitor-enter(r0);
        r7.zzn().zza(zzepz.zzd(this.zze).zzd());     // Catch: Throwable -> L12
        this.zza.zzb(r7);     // Catch: Throwable -> L12
        zzepz.zzc(this.zze).zzB().execute(new zzepw(this));     // Catch: Throwable -> L12
        if (((Boolean) zzbgd.zzc.zze()).booleanValue() == false) goto L9;
        zzfmn r1 = this.zzb;     // Catch: Throwable -> L12
        if (r1 == null) goto L9;
        r1.zzh(r7.zzp().zzb);     // Catch: Throwable -> L12
        r1.zzf(r7.zzl().zzg());     // Catch: Throwable -> L12
        zzfmc r8 = this.zzc;     // Catch: Throwable -> L12
        r8.zzh(true);     // Catch: Throwable -> L12
        r1.zza(r8);     // Catch: Throwable -> L12
        r1.zzi();     // Catch: Throwable -> L12
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L9:
        zzfmq r2 = zzepz.zze(this.zze);     // Catch: Throwable -> L12
        zzfmc r3 = this.zzc;     // Catch: Throwable -> L12
        r3.zzb(r7.zzp().zzb);     // Catch: Throwable -> L12
        r3.zze(r7.zzl().zzg());     // Catch: Throwable -> L12
        r3.zzh(true);     // Catch: Throwable -> L12
        r2.zzb(r3.zzn());     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }
}
