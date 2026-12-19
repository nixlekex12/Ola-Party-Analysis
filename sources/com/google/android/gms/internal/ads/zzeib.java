package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeib implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;

    public zzeib(zzhlg r1, zzhlg r2, zzhlg r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        Context r0 = (Context) this.zza.zzb();
        zzcrt r1 = (zzcrt) this.zzb.zzb();
        zzgge r2 = zzcci.zza;
        zzhkx.zzb(r2);
        return new zzeia(r0, r1, r2);
    }
}
