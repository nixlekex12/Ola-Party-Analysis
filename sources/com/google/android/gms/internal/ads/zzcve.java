package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcve {
    private final Executor zza;
    private final ScheduledExecutorService zzb;
    private final com.google.common.util.concurrent.m zzc;
    private volatile boolean zzd;

    public zzcve(Executor r2, ScheduledExecutorService r3, com.google.common.util.concurrent.m r4) {
        this.zzd = true;
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
    }

    static /* bridge */ /* synthetic */ void zzb(final zzcve r5, List r6, final zzgfp r7) {
        if (r6 != null) goto L4;
    L12:
        r5.zza.execute(new zzcuz(r7));
        return;
    L4:
        if (r6.isEmpty() == true) goto L12;
        com.google.common.util.concurrent.m r0 = zzgft.zzh(null);
        Iterator r8 = r6.iterator();
    L8:
        if (r8.hasNext() == false) goto L10;
        final com.google.common.util.concurrent.m r1 = (com.google.common.util.concurrent.m) r8.next();
        r0 = zzgft.zzn(zzgft.zzf(r0, Throwable.class, new zzcva(r7), r5.zza), new zzcvb(r5, r7, r1), r5.zza);
        goto L8
    L10:
        zzgft.zzr(r0, new zzcvd(r5, r7), r5.zza);
    }

    static /* bridge */ /* synthetic */ void zzc(final zzcve r2) {
        zzcci.zze.execute(new zzcuy(r2));
    }

    final /* synthetic */ com.google.common.util.concurrent.m zza(zzgfp r3, com.google.common.util.concurrent.m r4, zzcup r5) throws Exception {
        if (r5 == null) goto L4;
        r3.zzb(r5);
    L4:
        long r0 = ((Long) zzbgx.zzb.zze()).longValue();
        ScheduledExecutorService r6 = this.zzb;
        return zzgft.zzo(r4, r0, TimeUnit.MILLISECONDS, r6);
    }

    final /* synthetic */ void zzd() {
        this.zzd = false;
    }

    public final void zze(zzgfp r3) {
        zzcvc r0 = new zzcvc(this, r3);
        Executor r4 = this.zza;
        zzgft.zzr(this.zzc, r0, r4);
    }

    public final boolean zzf() {
        return this.zzd;
    }
}
