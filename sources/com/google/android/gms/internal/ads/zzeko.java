package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzeko implements zzgfp {
    final /* synthetic */ zzfgt zza;
    final /* synthetic */ zzekp zzb;

    zzeko(zzekp r1, zzfgt r2) {
        this.zza = r2;
        this.zzb = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r4) {
        zzekp r0 = this.zzb;
        monitor-enter(r0);
        zzekp.zza(this.zzb).zzb(r4, this.zza);     // Catch: Throwable -> L12
        zzfgt r5 = zzekp.zza(this.zzb).zza();     // Catch: Throwable -> L12
        if (this.zza.zzaw == false) goto L8;
    L6:
        if (r5 == null) goto L10;
        zzekp.zzc(this.zzb, r5);     // Catch: Throwable -> L12
        r5 = zzekp.zza(this.zzb).zza();     // Catch: Throwable -> L12
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L8:
        if (r5 == null) goto L10;
        zzekp.zzc(this.zzb, r5);     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final /* bridge */ /* synthetic */ void zzb(Object r4) {
        zzekp r0 = this.zzb;
        zzelg r5 = (zzelg) r4;
        monitor-enter(r0);
        zzekp.zza(this.zzb).zzc(r5, this.zza);     // Catch: Throwable -> L9
        zzfgt r6 = zzekp.zza(this.zzb).zza();     // Catch: Throwable -> L9
        if (r6 == null) goto L7;
        zzekp.zzc(this.zzb, r6);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
