package com.google.android.gms.internal.ads;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzdxd implements zzgfp {
    final /* synthetic */ zzdxf zza;

    zzdxd(zzdxf r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r8) {
        monitor-enter(this);
        zzdxf.zzi(this.zza, true);     // Catch: Throwable -> L6
        zzdxf.zzk(this.zza, "com.google.android.gms.ads.MobileAds", false, "Internal Error.", (int) (com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime() - zzdxf.zza(this.zza)));     // Catch: Throwable -> L6
        zzdxf.zzb(this.zza).zzd(new Exception());     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final /* bridge */ /* synthetic */ void zzb(@Nullable Object r9) {
        final String r10 = (String) r9;
        monitor-enter(this);
        zzdxf.zzi(this.zza, true);     // Catch: Throwable -> L7
        zzdxf.zzk(this.zza, "com.google.android.gms.ads.MobileAds", true, "", (int) (com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime() - zzdxf.zza(this.zza)));     // Catch: Throwable -> L7
        zzdxf.zzh(this.zza).execute(new zzdxc(this, r10));     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
