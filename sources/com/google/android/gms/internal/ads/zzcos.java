package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcos implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;

    public zzcos(zzhlg r1, zzhlg r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final zzcor zza() {
        return new zzcor(((zzhkt) this.zza).zzd(), ((zzhkt) this.zzb).zzd());
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
