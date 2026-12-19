package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdug implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;

    public zzdug(zzhlg r1, zzhlg r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final zzduf zza() {
        return new zzduf((zzbdm) this.zza.zzb(), ((zzhkt) this.zzb).zzd());
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
