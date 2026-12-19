package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcua implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;

    public zzcua(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzctv(((zzcwz) this.zza).zza(), ((zzctz) this.zzb).zza(), ((zzcty) this.zzc).zza(), (Executor) this.zzd.zzb());
    }
}
