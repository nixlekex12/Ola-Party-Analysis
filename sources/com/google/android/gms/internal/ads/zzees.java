package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzees implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;

    public zzees(zzhlg r1, zzhlg r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final zzeer zza() {
        return new zzeer(((zzeeo) this.zza).zza(), (zzgge) this.zzb.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
