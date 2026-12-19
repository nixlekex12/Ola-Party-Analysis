package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzesc implements zzexw {
    private final zzgge zza;
    private final VersionInfoParcel zzb;

    zzesc(VersionInfoParcel r1, zzgge r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 54;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        Callable r0 = new zzesb(this);
        return this.zza.zzb(r0);
    }

    final /* synthetic */ zzesd zzc() throws Exception {
        return zzesd.zzb(this.zzb);
    }
}
