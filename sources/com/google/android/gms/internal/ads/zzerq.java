package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzerq implements zzexw {
    private final Executor zza;
    private final zzcby zzb;

    zzerq(Executor r1, zzcby r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 10;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        zzbeg r0 = zzbep.zzcJ;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L7;
        return zzgft.zzh(null);
    L7:
        return zzgft.zzm(this.zzb.zzk(), new zzerp(), this.zza);
    }
}
