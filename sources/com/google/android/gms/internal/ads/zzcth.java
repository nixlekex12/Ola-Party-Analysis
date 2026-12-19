package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcth implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;

    public zzcth(zzhlg r1, zzhlg r2, zzhlg r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* synthetic */ Object zzb() {
        zzfho r0 = ((zzczc) this.zza).zza();
        zzejf r1 = ((zzejg) this.zzb).zza();
        zzeim r2 = ((zzein) this.zzc).zza();
        if (r0.zza() != null) goto L5;
        return r2;
    L5:
        return r1;
    }
}
