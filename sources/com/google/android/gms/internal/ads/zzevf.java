package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzevf implements zzexw {
    private final zzgge zza;
    private final zzdya zzb;

    zzevf(zzgge r1, zzdya r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 23;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        Callable r0 = new zzeve(this);
        return this.zza.zzb(r0);
    }

    final /* synthetic */ zzevg zzc() throws Exception {
        zzdya r0 = this.zzb;
        String r2 = r0.zzc();
        boolean r3 = r0.zzr();
        boolean r4 = com.google.android.gms.ads.internal.zzu.zzs().zzl();
        zzdya r1 = this.zzb;
        return new zzevg(r2, r3, r4, r1.zzp(), r1.zzs());
    }
}
