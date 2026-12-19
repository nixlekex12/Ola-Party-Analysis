package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeut implements zzexw {
    private final Context zza;
    private final zzgge zzb;

    zzeut(zzgge r1, Context r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 57;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        Callable r0 = new zzeus(this);
        return this.zzb.zzb(r0);
    }

    final /* synthetic */ zzeuu zzc() throws Exception {
        com.google.android.gms.ads.internal.zzu.zzp();
        return new zzeuu(com.google.android.gms.ads.internal.util.zzt.zzs(this.zza));
    }
}
