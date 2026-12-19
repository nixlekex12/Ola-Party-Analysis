package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

/* JADX INFO: loaded from: classes3.dex */
public final class zzetd implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;

    public zzetd(zzhlg r1, zzhlg r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzesu(((zzesp) this.zza).zza(), 10000, (Clock) this.zzb.zzb());
    }
}
