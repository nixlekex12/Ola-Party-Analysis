package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
final class zzggs extends zzggc {
    final /* synthetic */ zzggt zza;
    private final Callable zzb;

    zzggs(zzggt r1, Callable r2) {
        this.zza = r1;
        r2.getClass();
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzggc
    final Object zza() throws Exception {
        return this.zzb.call();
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
    final void zze(Object r2) {
        this.zza.zzc(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzggc
    final boolean zzg() {
        return this.zza.isDone();
    }
}
