package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzeoh implements zzepr {
    final /* synthetic */ zzeoi zza;

    zzeoh(zzeoi r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzepr
    public final void zza() {
        zzeoi r0 = this.zza;
        monitor-enter(r0);
        zzeoi.zzc(this.zza, null);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzepr
    public final /* bridge */ /* synthetic */ void zzb(Object r4) {
        zzeoi r0 = this.zza;
        zzcsf r5 = (zzcsf) r4;
        monitor-enter(r0);
        zzeoi r1 = this.zza;     // Catch: Throwable -> L10
        if (zzeoi.zzb(r1) == null) goto L7;
        zzeoi.zzb(r1).zzb();     // Catch: Throwable -> L10
    L7:
        zzeoi.zzc(this.zza, r5);     // Catch: Throwable -> L10
        zzeoi.zzb(this.zza).zzj();     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
