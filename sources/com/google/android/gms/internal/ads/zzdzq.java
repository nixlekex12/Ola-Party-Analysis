package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.ApplicationInfo;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdzq implements zzhkp {
    private final zzhlg zza;

    public zzdzq(zzhlg r1) {
        this.zza = r1;
    }

    public final ApplicationInfo zza() {
        ApplicationInfo r0 = ((Context) this.zza.zzb()).getApplicationInfo();
        zzhkx.zzb(r0);
        return r0;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
