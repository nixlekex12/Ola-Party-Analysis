package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzfev implements zzgfp {
    final /* synthetic */ zzepr zza;
    final /* synthetic */ zzfmn zzb;
    final /* synthetic */ zzfmc zzc;
    final /* synthetic */ zzdjh zzd;
    final /* synthetic */ zzfew zze;

    zzfev(zzfew r1, zzepr r2, zzfmn r3, zzfmc r4, zzdjh r5) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r6) {
        final com.google.android.gms.ads.internal.client.zze r0 = this.zzd.zza().zza(r6);
        zzfew r1 = this.zze;
        monitor-enter(r1);
        zzfew.zzg(this.zze, null);     // Catch: Throwable -> L15
        this.zzd.zzb().zzdB(r0);     // Catch: Throwable -> L15
        zzbeg r2 = zzbep.zzim;     // Catch: Throwable -> L15
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).booleanValue() == false) goto L7;
        zzfew.zzf(this.zze).execute(new zzfer(this, r0));     // Catch: Throwable -> L15
        zzfew.zzf(this.zze).execute(new zzfes(this, r0));     // Catch: Throwable -> L15
    L7:
        zzfil.zzb(r0.zza, r6, "InterstitialAdLoader.onFailure");     // Catch: Throwable -> L15
        this.zza.zza();     // Catch: Throwable -> L15
        if (((Boolean) zzbgd.zzc.zze()).booleanValue() == false) goto L12;
        zzfmn r3 = this.zzb;     // Catch: Throwable -> L15
        if (r3 == null) goto L12;
        r3.zzc(r0);     // Catch: Throwable -> L15
        zzfmc r4 = this.zzc;     // Catch: Throwable -> L15
        r4.zzi(r6);     // Catch: Throwable -> L15
        r4.zzh(false);     // Catch: Throwable -> L15
        r3.zza(r4);     // Catch: Throwable -> L15
        r3.zzi();     // Catch: Throwable -> L15
    L13:
        monitor-exit(r1);     // Catch: Throwable -> L15
        return;
    L12:
        zzfmq r5 = zzfew.zze(this.zze);     // Catch: Throwable -> L15
        zzfmc r7 = this.zzc;     // Catch: Throwable -> L15
        r7.zza(r0);     // Catch: Throwable -> L15
        r7.zzi(r6);     // Catch: Throwable -> L15
        r7.zzh(false);     // Catch: Throwable -> L15
        r5.zzb(r7.zzn());     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final /* bridge */ /* synthetic */ void zzb(Object r6) {
        zzdig r7 = (zzdig) r6;
        zzfew r0 = this.zze;
        monitor-enter(r0);
        zzfew.zzg(this.zze, null);     // Catch: Throwable -> L18
        zzbeg r1 = zzbep.zzim;     // Catch: Throwable -> L18
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L7;
        zzddq r2 = r7.zzn();     // Catch: Throwable -> L18
        r2.zza(zzfew.zzc(this.zze));     // Catch: Throwable -> L18
        r2.zzd(zzfew.zzd(this.zze));     // Catch: Throwable -> L18
    L7:
        this.zza.zzb(r7);     // Catch: Throwable -> L18
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L11;
        zzfew.zzf(this.zze).execute(new zzfet(this));     // Catch: Throwable -> L18
        zzfew.zzf(this.zze).execute(new zzfeu(this));     // Catch: Throwable -> L18
    L11:
        if (((Boolean) zzbgd.zzc.zze()).booleanValue() == false) goto L15;
        zzfmn r3 = this.zzb;     // Catch: Throwable -> L18
        if (r3 == null) goto L15;
        r3.zzh(r7.zzp().zzb);     // Catch: Throwable -> L18
        r3.zzf(r7.zzl().zzg());     // Catch: Throwable -> L18
        zzfmc r8 = this.zzc;     // Catch: Throwable -> L18
        r8.zzh(true);     // Catch: Throwable -> L18
        r3.zza(r8);     // Catch: Throwable -> L18
        r3.zzi();     // Catch: Throwable -> L18
    L16:
        monitor-exit(r0);     // Catch: Throwable -> L18
        return;
    L15:
        zzfmq r4 = zzfew.zze(this.zze);     // Catch: Throwable -> L18
        zzfmc r5 = this.zzc;     // Catch: Throwable -> L18
        r5.zzb(r7.zzp().zzb);     // Catch: Throwable -> L18
        r5.zze(r7.zzl().zzg());     // Catch: Throwable -> L18
        r5.zzh(true);     // Catch: Throwable -> L18
        r4.zzb(r5.zzn());     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    }
}
