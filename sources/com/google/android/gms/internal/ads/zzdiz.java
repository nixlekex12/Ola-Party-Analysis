package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdiz implements zzhkp {
    private final zzhlg zza;

    public zzdiz(zzhlg r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set r0 = Collections.singleton(new zzdha((zzdjs) this.zza.zzb(), zzcci.zzf));
        zzhkx.zzb(r0);
        return r0;
    }
}
