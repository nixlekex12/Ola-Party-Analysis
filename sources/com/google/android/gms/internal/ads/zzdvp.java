package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdvp implements zzhkp {
    private final zzhlg zza;

    public zzdvp(zzhlg r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdvo((Clock) this.zza.zzb());
    }
}
