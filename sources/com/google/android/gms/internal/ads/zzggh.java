package com.google.android.gms.internal.ads;

import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
final class zzggh extends zzgfn implements ScheduledFuture {
    private final ScheduledFuture zza;

    public zzggh(com.google.common.util.concurrent.m r1, ScheduledFuture r2) {
        super(r1);
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzgfm, java.util.concurrent.Future
    public final boolean cancel(boolean r3) {
        boolean r0 = zzb().cancel(r3);
        if (r0 == false) goto L5;
        this.zza.cancel(r3);
    L5:
        return r0;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Delayed r2) {
        return this.zza.compareTo(r2);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit r3) {
        return this.zza.getDelay(r3);
    }
}
