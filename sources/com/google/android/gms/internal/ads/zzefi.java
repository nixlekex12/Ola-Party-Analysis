package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzefi implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;

    public zzefi(zzhlg r1, zzhlg r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final zzefh zza() {
        return new zzefh((zzeev) this.zza.zzb(), ((zzefa) this.zzb).zza());
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
