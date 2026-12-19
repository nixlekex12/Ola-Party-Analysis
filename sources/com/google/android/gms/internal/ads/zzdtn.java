package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdtn implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;

    public zzdtn(zzhlg r1, zzhlg r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzgge r0 = zzcci.zza;
        zzhkx.zzb(r0);
        zzduf r1 = ((zzdug) this.zzb).zza();
        zzbeg r2 = zzbep.zzeT;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).booleanValue() == false) goto L5;
        Set r3 = Collections.singleton(new zzdha(r1, r0));
    L6:
        zzhkx.zzb(r3);
        return r3;
    L5:
        r3 = Collections.emptySet();
        goto L6
    }
}
