package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeqm implements zzexw {
    private final zzgge zza;
    private final zzfho zzb;
    private final zzfid zzc;

    zzeqm(zzgge r1, zzfho r2, zzfid r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 5;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        Callable r0 = new zzeql(this);
        return this.zza.zzb(r0);
    }

    final /* synthetic */ zzeqn zzc() throws Exception {
        zzbeg r1 = zzbep.zzhr;
        String r2 = null;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L8;
        if ("requester_type_2".equals(com.google.android.gms.ads.nonagon.signalgeneration.zzp.zzc(this.zzb.zzd)) == false) goto L8;
        r2 = zzfid.zza();
    L8:
        return new zzeqn(r2);
    }
}
