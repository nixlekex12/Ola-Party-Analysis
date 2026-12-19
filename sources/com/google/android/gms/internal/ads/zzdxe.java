package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzdxe extends zzbnq {
    final /* synthetic */ Object zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ zzfmc zzd;
    final /* synthetic */ zzccn zze;
    final /* synthetic */ zzdxf zzf;

    zzdxe(zzdxf r1, Object r2, String r3, long r4, zzfmc r6, zzccn r7) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r6;
        this.zze = r7;
        this.zzf = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbnr
    public final void zze(String r8) {
        Object r0 = this.zza;
        monitor-enter(r0);
        zzdxf.zzk(this.zzf, this.zzb, false, r8, (int) (com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime() - this.zzc));     // Catch: Throwable -> L7
        zzdxf.zzd(this.zzf).zzb(this.zzb, "error");     // Catch: Throwable -> L7
        zzdxf.zzc(this.zzf).zzb(this.zzb, "error");     // Catch: Throwable -> L7
        zzfmq r1 = zzdxf.zze(this.zzf);     // Catch: Throwable -> L7
        zzfmc r2 = this.zzd;     // Catch: Throwable -> L7
        r2.zzc(r8);     // Catch: Throwable -> L7
        r2.zzh(false);     // Catch: Throwable -> L7
        r1.zzb(r2.zzn());     // Catch: Throwable -> L7
        this.zze.zzc(Boolean.FALSE);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbnr
    public final void zzf() {
        Object r0 = this.zza;
        monitor-enter(r0);
        zzdxf.zzk(this.zzf, this.zzb, true, "", (int) (com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime() - this.zzc));     // Catch: Throwable -> L7
        zzdxf.zzd(this.zzf).zzd(this.zzb);     // Catch: Throwable -> L7
        zzdxf.zzc(this.zzf).zzd(this.zzb);     // Catch: Throwable -> L7
        zzfmq r1 = zzdxf.zze(this.zzf);     // Catch: Throwable -> L7
        zzfmc r2 = this.zzd;     // Catch: Throwable -> L7
        r2.zzh(true);     // Catch: Throwable -> L7
        r1.zzb(r2.zzn());     // Catch: Throwable -> L7
        this.zze.zzc(Boolean.TRUE);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
