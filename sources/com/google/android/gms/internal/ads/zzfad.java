package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfad implements zzexw {
    final zzgge zza;
    final Context zzb;
    final zzbdb zzc;

    public zzfad(zzbdb r1, zzgge r2, Context r3) {
        this.zzc = r1;
        this.zza = r2;
        this.zzb = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 45;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        Callable r0 = new zzfac(this);
        return this.zza.zzb(r0);
    }
}
