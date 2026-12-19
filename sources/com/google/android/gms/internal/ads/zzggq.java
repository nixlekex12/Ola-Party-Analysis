package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzggq extends zzgfj {

    @CheckForNull
    private com.google.common.util.concurrent.m zza;

    @CheckForNull
    private ScheduledFuture zzb;

    private zzggq(com.google.common.util.concurrent.m r1) {
        r1.getClass();
        this.zza = r1;
    }

    static /* bridge */ /* synthetic */ com.google.common.util.concurrent.m zze(zzggq r0) {
        return r0.zza;
    }

    static com.google.common.util.concurrent.m zzf(com.google.common.util.concurrent.m r2, long r3, TimeUnit r5, ScheduledExecutorService r6) {
        zzggq r0 = new zzggq(r2);
        zzggn r1 = new zzggn(r0);
        r0.zzb = r6.schedule(r1, r3, r5);
        r2.addListener(r1, zzgfh.zza);
        return r0;
    }

    static /* bridge */ /* synthetic */ ScheduledFuture zzv(zzggq r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ void zzw(zzggq r0, ScheduledFuture r1) {
        r0.zzb = null;
    }

    @Override // com.google.android.gms.internal.ads.zzgeh
    @CheckForNull
    protected final String zza() {
        com.google.common.util.concurrent.m r0 = this.zza;
        ScheduledFuture r1 = this.zzb;
        if (r0 == null) goto L10;
        String r2 = "inputFuture=[" + r0.toString() + "]";
        if (r1 == null) goto L12;
        long r3 = r1.getDelay(TimeUnit.MILLISECONDS);
        if (r3 > 0) goto L9;
        return r2;
    L9:
        return r2 + ", remaining delay=[" + r3 + " ms]";
    L12:
        return r2;
    L10:
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzgeh
    protected final void zzb() {
        zzr(this.zza);
        ScheduledFuture r0 = this.zzb;
        if (r0 == null) goto L5;
        r0.cancel(false);
    L5:
        this.zza = null;
        this.zzb = null;
    }
}
