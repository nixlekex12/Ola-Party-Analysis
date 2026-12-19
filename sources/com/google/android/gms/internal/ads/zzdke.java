package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdke implements zzhkp {
    private final zzhlg zza;

    public zzdke(zzhlg r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        if (((zzdkb) this.zza).zza().zze() == null) goto L5;
        Set r0 = Collections.singleton("banner");
    L6:
        zzhkx.zzb(r0);
        return r0;
    L5:
        r0 = Collections.emptySet();
        goto L6
    }
}
