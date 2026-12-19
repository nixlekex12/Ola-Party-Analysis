package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeck {
    private final zzgge zza;
    private final zzecf zzb;
    private final zzflt zzc;

    zzeck(zzgge r1, zzecf r2, zzflt r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    public final com.google.common.util.concurrent.m zza(final zzbxu r4) {
        com.google.common.util.concurrent.m r0 = zzgft.zzm(zzgft.zzh(null), new zzech(r4), this.zza);
        zzflk r1 = this.zzc.zzb(zzfln.zze, r0);
        final zzecf r2 = this.zzb;
        Objects.requireNonNull(r2);
        return zzgft.zzm(r1.zzf(new zzeci(r2)).zza(), new zzecj(this, r4), this.zza);
    }
}
