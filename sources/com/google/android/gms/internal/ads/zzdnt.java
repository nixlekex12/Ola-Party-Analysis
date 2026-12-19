package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdnt implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;

    public zzdnt(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzdlt r0 = ((zzdmm) this.zza).zza();
        zzdly r1 = ((zzdkv) this.zzb).zza();
        Executor r2 = (Executor) this.zzc.zzb();
        zzgge r3 = zzcci.zza;
        zzhkx.zzb(r3);
        return new zzdns(r0, r1, r2, r3);
    }
}
