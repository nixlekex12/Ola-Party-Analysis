package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzawt implements zzfsl {
    final /* synthetic */ zzfre zza;

    zzawt(zzfre r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzfsl
    public final void zza(int r3, long r4) {
        long r0 = System.currentTimeMillis() - r4;
        this.zza.zzd(r3, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzfsl
    public final void zzb(int r3, long r4, String r6) {
        long r0 = System.currentTimeMillis() - r4;
        this.zza.zze(r3, r0, r6);
    }
}
