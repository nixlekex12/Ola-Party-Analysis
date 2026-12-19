package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeuj implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;

    public zzeuj(zzhlg r1, zzhlg r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final zzeui zza() {
        Context r0 = ((zzcjj) this.zza).zza();
        zzgge r1 = zzcci.zza;
        zzhkx.zzb(r1);
        return new zzeui(r0, r1);
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
