package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfis implements zzhkp {
    private final zzfir zza;

    public zzfis(zzfir r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* synthetic */ Object zzb() {
        Clock r0 = DefaultClock.getInstance();
        zzhkx.zzb(r0);
        return r0;
    }
}
