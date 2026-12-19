package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdog implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;

    public zzdog(zzhlg r1, zzhlg r2, zzhlg r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        com.google.android.gms.ads.internal.util.zzbq r0 = (com.google.android.gms.ads.internal.util.zzbq) this.zza.zzb();
        Clock r1 = (Clock) this.zzb.zzb();
        zzgge r2 = zzcci.zza;
        zzhkx.zzb(r2);
        return new zzdof(r0, r1, r2);
    }
}
