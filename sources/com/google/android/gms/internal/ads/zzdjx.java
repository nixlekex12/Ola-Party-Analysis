package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdjx implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;
    private final zzhlg zze;

    public zzdjx(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4, zzhlg r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        Map r2 = ((zzhkt) this.zza).zzd();
        Map r3 = ((zzhkt) this.zzb).zzd();
        Map r4 = ((zzhkt) this.zzc).zzd();
        zzdme r6 = ((zzdkb) this.zze).zza();
        return new zzdjw(r2, r3, r4, this.zzd, r6);
    }
}
