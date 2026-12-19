package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzemr implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;

    public zzemr(zzhlg r1, zzhlg r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final zzemq zza() {
        return new zzemq((zzenu) this.zza.zzb(), (zzdst) this.zzb.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
