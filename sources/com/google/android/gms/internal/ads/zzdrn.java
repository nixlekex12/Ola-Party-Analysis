package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdrn implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;

    public zzdrn(zzhlg r1, zzhlg r2, zzhlg r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* synthetic */ Object zzb() {
        int r0 = ((zzczc) this.zzc).zza().zzo.zza;
        if (r0 == 0) goto L11;
        if ((r0 - 1) == 0) goto L7;
        zzhlg r1 = this.zzb;
    L9:
        return ((zzemy) r1).zza();
    L7:
        r1 = this.zza;
        goto L9
    L11:
        throw null;
    }
}
