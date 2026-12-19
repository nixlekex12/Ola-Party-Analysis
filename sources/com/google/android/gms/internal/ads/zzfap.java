package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfap implements zzexw {
    final zzgge zza;
    final List zzb;
    final zzbdy zzc;

    public zzfap(zzbdy r1, zzgge r2, List r3) {
        this.zzc = r1;
        this.zza = r2;
        this.zzb = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 48;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        Callable r0 = new zzfao(this);
        return this.zza.zzb(r0);
    }
}
