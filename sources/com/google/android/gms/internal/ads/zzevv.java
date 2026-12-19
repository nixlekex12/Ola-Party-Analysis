package com.google.android.gms.internal.ads;

import android.content.pm.PackageInfo;

/* JADX INFO: loaded from: classes3.dex */
public final class zzevv implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;

    public zzevv(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzgge r0 = zzcci.zza;
        zzhkx.zzb(r0);
        return new zzevt(r0, ((zzczc) this.zzb).zza(), (PackageInfo) this.zzc.zzb(), ((zzcjh) this.zzd).zza());
    }
}
