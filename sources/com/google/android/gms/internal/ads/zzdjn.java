package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdjn implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;

    public zzdjn(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzflt r0 = (zzflt) this.zza.zzb();
        zzgge r1 = (zzgge) this.zzb.zzb();
        zzejw r2 = ((zzejx) this.zzc).zza();
        return new zzemx(r0, r1, ((zzemr) this.zzd).zza(), r2);
    }
}
