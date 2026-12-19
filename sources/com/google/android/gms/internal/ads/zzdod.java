package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdod implements zzhkp {
    private final zzdnw zza;
    private final zzhlg zzb;
    private final zzhlg zzc;

    public zzdod(zzdnw r1, zzhlg r2, zzhlg r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdha(((zzdrd) this.zzb).zza(), (Executor) this.zzc.zzb());
    }
}
