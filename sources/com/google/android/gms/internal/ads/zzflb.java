package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzflb {
    final /* synthetic */ zzfll zza;
    private final Object zzb;
    private final List zzc;

    /* synthetic */ zzflb(zzfll r1, Object r2, List r3, zzfla r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    public final zzflk zza(Callable r12) {
        zzgfs r0 = zzgft.zzb(this.zzc);
        com.google.common.util.concurrent.m r7 = r0.zza(new zzfkz(), zzcci.zzf);
        com.google.common.util.concurrent.m r9 = r0.zza(r12, zzfll.zze(this.zza));
        List r8 = this.zzc;
        return new zzflk(this.zza, this.zzb, null, r7, r8, r9, null);
    }
}
