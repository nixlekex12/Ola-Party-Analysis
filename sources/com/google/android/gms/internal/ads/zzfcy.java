package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzfcy implements zzepr {
    final /* synthetic */ zzfcz zza;

    zzfcy(zzfcz r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzepr
    public final void zza() {
        zzfcz r0 = this.zza;
        monitor-enter(r0);
        this.zza.zza = null;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzepr
    public final /* bridge */ /* synthetic */ void zzb(Object r7) {
        zzfcz r0 = this.zza;
        zzcrz r8 = (zzcrz) r7;
        monitor-enter(r0);
        zzcrz r1 = this.zza.zza;     // Catch: Throwable -> L10
        if (r1 == null) goto L7;
        r1.zzb();     // Catch: Throwable -> L10
    L7:
        zzfcz r2 = this.zza;     // Catch: Throwable -> L10
        r2.zza = r8;     // Catch: Throwable -> L10
        r8.zzc(r2);     // Catch: Throwable -> L10
        zzfcz r3 = this.zza;     // Catch: Throwable -> L10
        zzfcz.zzm(r3).zzk(new zzcsa(r8, r3, zzfcz.zzm(r3), zzfcz.zzh(r3)));     // Catch: Throwable -> L10
        r8.zzj();     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
