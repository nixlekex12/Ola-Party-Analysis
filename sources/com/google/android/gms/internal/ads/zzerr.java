package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzerr implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;

    public zzerr(zzhlg r1, zzhlg r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final zzerq zza() {
        zzgge r0 = zzcci.zza;
        zzhkx.zzb(r0);
        return new zzerq(r0, (zzcby) this.zzb.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
