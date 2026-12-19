package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcxg implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;

    public zzcxg(zzhlg r1, zzhlg r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdha((zzdds) this.zza.zzb(), (Executor) this.zzb.zzb());
    }
}
