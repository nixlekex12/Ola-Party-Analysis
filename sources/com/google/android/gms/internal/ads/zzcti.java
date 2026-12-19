package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcti implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;

    public zzcti(zzhlg r1, zzhlg r2, zzhlg r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* synthetic */ Object zzb() {
        boolean r0 = ((zzcto) this.zza).zza().booleanValue();
        zzekx r1 = ((zzeky) this.zzb).zza();
        zzemx r2 = ((zzemy) this.zzc).zza();
        if (true == r0) goto L5;
        return r2;
    L5:
        return r1;
    }
}
