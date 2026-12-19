package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzgen extends zzgep {
    zzgen(com.google.common.util.concurrent.m r1, zzgfa r2) {
        super(r1, r2);
    }

    @Override // com.google.android.gms.internal.ads.zzgep
    final /* bridge */ /* synthetic */ Object zze(Object r2, Object r3) throws Exception {
        zzgfa r4 = (zzgfa) r2;
        com.google.common.util.concurrent.m r5 = r4.zza(r3);
        zzfyg.zzd(r5, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", r4);
        return r5;
    }

    @Override // com.google.android.gms.internal.ads.zzgep
    final /* synthetic */ void zzf(Object r1) {
        zzs((com.google.common.util.concurrent.m) r1);
    }
}
