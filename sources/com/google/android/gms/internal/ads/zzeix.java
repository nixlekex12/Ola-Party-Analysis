package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeix implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;

    public zzeix(zzhlg r1, zzhlg r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final zzeiw zza() {
        return new zzeiw((Context) this.zza.zzb(), (zzctg) this.zzb.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
