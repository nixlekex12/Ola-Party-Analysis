package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcsx implements zzhkp {
    private final zzcsm zza;
    private final zzhlg zzb;

    public zzcsx(zzcsm r1, zzhlg r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set r0 = Collections.singleton(new zzdha((zzcue) this.zzb.zzb(), zzcci.zzf));
        zzhkx.zzb(r0);
        return r0;
    }
}
