package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcal implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;

    public zzcal(zzhlg r1, zzhlg r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final zzcak zza() {
        return new zzcak((Clock) this.zza.zzb(), (zzcai) this.zzb.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
