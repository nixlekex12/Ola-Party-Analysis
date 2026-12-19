package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class zzega implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;

    public zzega(zzhlg r1, zzhlg r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        Context r0 = ((zzcjj) this.zza).zza();
        zzgge r1 = zzcci.zza;
        zzhkx.zzb(r1);
        return new zzefz(r0, r1);
    }
}
