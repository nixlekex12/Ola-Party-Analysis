package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdja implements zzhkp {
    private final zzdik zza;
    private final zzhlg zzb;

    public zzdja(zzdik r1, zzhlg r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        Executor r0 = (Executor) this.zzb.zzb();
        return this.zza.zzd(r0);
    }
}
