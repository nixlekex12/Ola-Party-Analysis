package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdzn implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;

    public zzdzn(zzhlg r1, zzhlg r2, zzhlg r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        final zzaxd r0 = (zzaxd) this.zza.zzb();
        final Context r1 = ((zzcjj) this.zzb).zza();
        zzgge r2 = zzcci.zza;
        zzhkx.zzb(r2);
        com.google.common.util.concurrent.m r3 = r2.zzb(new zzdzk(r0, r1));
        zzhkx.zzb(r3);
        return r3;
    }
}
