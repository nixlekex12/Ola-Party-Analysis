package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzerl implements zzexw {
    private final zzgge zza;
    private final zzfho zzb;
    private final VersionInfoParcel zzc;
    private final zzccc zzd;

    public zzerl(zzgge r1, zzfho r2, VersionInfoParcel r3, zzccc r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 9;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        Callable r0 = new zzerk(this);
        return this.zza.zzb(r0);
    }

    final /* synthetic */ zzerm zzc() throws Exception {
        com.google.android.gms.ads.internal.client.zzw r0 = this.zzb.zzj;
        zzccc r2 = this.zzd;
        return new zzerm(r0, this.zzc, r2.zzm());
    }
}
