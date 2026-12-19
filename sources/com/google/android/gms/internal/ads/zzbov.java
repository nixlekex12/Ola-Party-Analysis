package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzbov implements zzblp {
    final /* synthetic */ zzbow zza;
    private final zzblp zzb;

    public zzbov(zzbow r1, zzblp r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    static /* bridge */ /* synthetic */ zzblp zzb(zzbov r0) {
        return r0.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final /* bridge */ /* synthetic */ void zza(Object r2, Map r3) {
        zzchd r4 = (zzchd) r2;
        this.zzb.zza(this.zza, r3);
    }
}
