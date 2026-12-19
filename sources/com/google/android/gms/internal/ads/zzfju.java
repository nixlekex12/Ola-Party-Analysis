package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzfju implements zzgfp {
    final /* synthetic */ zzfjx zza;
    final /* synthetic */ zzfjy zzb;

    zzfju(zzfjy r1, zzfjx r2) {
        this.zza = r2;
        this.zzb = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r3) {
        zzfjy r4 = this.zzb;
        monitor-enter(r4);
        zzfjy.zzc(this.zzb, null);     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final /* bridge */ /* synthetic */ void zzb(Object r4) {
        Void r5 = (Void) r4;
        zzfjy r6 = this.zzb;
        monitor-enter(r6);
        zzfjy.zzc(this.zzb, null);     // Catch: Throwable -> L9
        zzfjy.zzb(this.zzb).addFirst(this.zza);     // Catch: Throwable -> L9
        zzfjy r0 = this.zzb;     // Catch: Throwable -> L9
        if (zzfjy.zzg(r0) != 1) goto L7;
        zzfjy.zzd(r0);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r6);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
