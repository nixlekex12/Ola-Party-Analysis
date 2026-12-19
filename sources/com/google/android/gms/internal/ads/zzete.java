package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

/* JADX INFO: loaded from: classes3.dex */
public final class zzete implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;

    public zzete(zzhlg r1, zzhlg r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzeyd r0 = ((zzeye) this.zza).zza();
        Clock r1 = (Clock) this.zzb.zzb();
        return new zzesu(r0, ((Long) zzbfz.zza.zze()).longValue(), r1);
    }
}
