package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzggr extends zzggc {
    final /* synthetic */ zzggt zza;
    private final zzgez zzb;

    zzggr(zzggt r1, zzgez r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzggc
    final /* bridge */ /* synthetic */ Object zza() throws Exception {
        zzgez r0 = this.zzb;
        com.google.common.util.concurrent.m r1 = r0.zza();
        zzfyg.zzd(r1, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", r0);
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzggc
    final String zzb() {
        return this.zzb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzggc
    final void zzd(Throwable r2) {
        this.zza.zzd(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzggc
    final /* synthetic */ void zze(Object r2) {
        this.zza.zzs((com.google.common.util.concurrent.m) r2);
    }

    @Override // com.google.android.gms.internal.ads.zzggc
    final boolean zzg() {
        return this.zza.isDone();
    }
}
