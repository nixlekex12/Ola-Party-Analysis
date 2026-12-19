package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdzw implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;

    public zzdzw(zzhlg r1, zzhlg r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final zzeap zza() {
        Context r0 = (Context) this.zza.zzb();
        zzgge r1 = zzcci.zza;
        zzhkx.zzb(r1);
        return new zzeap(r0, r1);
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
