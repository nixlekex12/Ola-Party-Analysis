package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzesw implements zzexw {
    private final zzgge zza;

    zzesw(zzgge r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 55;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        Callable r0 = new zzesv(this);
        return this.zza.zzb(r0);
    }
}
