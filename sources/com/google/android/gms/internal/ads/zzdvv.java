package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdvv implements zzhkp {
    private final zzdvq zza;
    private final zzhlg zzb;
    private final zzhlg zzc;

    public zzdvv(zzdvq r1, zzhlg r2, zzhlg r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzdwa r0 = (zzdwa) this.zzb.zzb();
        zzgge r1 = zzcci.zza;
        zzhkx.zzb(r1);
        Set r2 = zzdvq.zze(r0, r1);
        zzhkx.zzb(r2);
        return r2;
    }
}
