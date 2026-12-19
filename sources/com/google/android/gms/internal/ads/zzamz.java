package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzamz implements zzalq {
    private final zzams zza;
    private final long[] zzb;
    private final Map zzc;
    private final Map zzd;
    private final Map zze;

    public zzamz(zzams r1, Map r2, Map r3, Map r4) {
        this.zza = r1;
        this.zzd = r3;
        this.zze = r4;
        this.zzc = Collections.unmodifiableMap(r2);
        this.zzb = r1.zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzalq
    public final int zza() {
        return this.zzb.length;
    }

    @Override // com.google.android.gms.internal.ads.zzalq
    public final long zzb(int r4) {
        return this.zzb[r4];
    }

    @Override // com.google.android.gms.internal.ads.zzalq
    public final List zzc(long r7) {
        Map r3 = this.zzc;
        Map r4 = this.zzd;
        Map r5 = this.zze;
        return this.zza.zze(r7, r3, r4, r5);
    }
}
