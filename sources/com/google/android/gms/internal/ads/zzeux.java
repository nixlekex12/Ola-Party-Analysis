package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeux implements zzexw {
    private final zzgge zza;
    private final zzfho zzb;

    zzeux(zzgge r1, zzfho r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 21;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        Callable r0 = new zzeuw(this);
        return this.zza.zzb(r0);
    }

    final /* synthetic */ zzeuy zzc() throws Exception {
        return new zzeuy("requester_type_2".equals(com.google.android.gms.ads.nonagon.signalgeneration.zzp.zzc(this.zzb.zzd)));
    }
}
