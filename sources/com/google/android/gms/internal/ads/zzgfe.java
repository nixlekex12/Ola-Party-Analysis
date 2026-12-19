package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
final class zzgfe extends zzgff {
    final /* synthetic */ zzgfg zza;
    private final Callable zzc;

    zzgfe(zzgfg r1, Callable r2, Executor r3) {
        this.zza = r1;
        super(r1, r3);
        this.zzc = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzggc
    final Object zza() throws Exception {
        return this.zzc.call();
    }

    @Override // com.google.android.gms.internal.ads.zzggc
    final String zzb() {
        return this.zzc.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzgff
    final void zzc(Object r2) {
        this.zza.zzc(r2);
    }
}
