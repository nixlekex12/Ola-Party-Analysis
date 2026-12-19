package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzfll {
    private static final com.google.common.util.concurrent.m zza = null;
    private final zzgge zzb;
    private final ScheduledExecutorService zzc;
    private final zzflm zzd;

    static {
        zza = zzgft.zzh(null);
    }

    public zzfll(zzgge r1, ScheduledExecutorService r2, zzflm r3) {
        this.zzb = r1;
        this.zzc = r2;
        this.zzd = r3;
    }

    static /* bridge */ /* synthetic */ zzflm zzc(zzfll r0) {
        return r0.zzd;
    }

    static /* bridge */ /* synthetic */ com.google.common.util.concurrent.m zzd() {
        return zza;
    }

    static /* bridge */ /* synthetic */ zzgge zze(zzfll r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ ScheduledExecutorService zzg(zzfll r0) {
        return r0.zzc;
    }

    public final zzflb zza(Object r3, com.google.common.util.concurrent.m... r4) {
        return new zzflb(this, r3, Arrays.asList(r4), null);
    }

    public final zzflk zzb(Object r10, com.google.common.util.concurrent.m r11) {
        String r3 = null;
        return new zzflk(this, r10, r3, r11, Collections.singletonList(r11), r11, null);
    }

    protected abstract String zzf(Object r1);
}
