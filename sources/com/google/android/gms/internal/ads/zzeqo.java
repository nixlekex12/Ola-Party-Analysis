package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeqo implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;

    public zzeqo(zzhlg r1, zzhlg r2, zzhlg r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    public final zzeqm zza() {
        zzgge r0 = zzcci.zza;
        zzhkx.zzb(r0);
        return new zzeqm(r0, ((zzczc) this.zzb).zza(), (zzfid) this.zzc.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
