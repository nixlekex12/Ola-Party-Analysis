package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.internal.ads.zzcci;
import com.google.android.gms.internal.ads.zzead;
import com.google.android.gms.internal.ads.zzgge;
import com.google.android.gms.internal.ads.zzhkp;
import com.google.android.gms.internal.ads.zzhkx;
import com.google.android.gms.internal.ads.zzhlg;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaw implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;

    public zzaw(zzhlg r1, zzhlg r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final zzav zza() {
        zzgge r0 = zzcci.zza;
        zzhkx.zzb(r0);
        return new zzav(r0, ((zzead) this.zzb).zza());
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
