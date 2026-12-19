package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcts implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;

    public zzcts(zzhlg r1, zzhlg r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final zzctr zza() {
        return new zzctr(((zzctb) this.zza).zza(), (Executor) this.zzb.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
