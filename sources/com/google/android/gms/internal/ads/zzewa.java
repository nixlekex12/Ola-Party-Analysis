package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzewa implements zzexw {
    private final zzgge zza;
    private final Context zzb;
    private final Set zzc;

    public zzewa(zzgge r1, Context r2, Set r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 27;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        Callable r0 = new zzevz(this);
        return this.zza.zzb(r0);
    }

    final /* synthetic */ zzewb zzc() throws Exception {
        zzbeg r0 = zzbep.zzeZ;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L17;
        zzbeg r1 = zzbep.zzfk;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == true) goto L14;
        Set r2 = this.zzc;
        if (r2.contains("rewarded") == true) goto L14;
        if (r2.contains("interstitial") == true) goto L14;
        if (r2.contains("native") == true) goto L14;
        if (r2.contains("banner") == false) goto L17;
    L14:
        Context r3 = this.zzb;
        return new zzewb(com.google.android.gms.ads.internal.zzu.zzA().zzf(r3));
    L17:
        return new zzewb(null);
    }
}
