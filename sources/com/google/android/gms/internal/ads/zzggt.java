package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RunnableFuture;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzggt extends zzgfj implements RunnableFuture {

    @CheckForNull
    private volatile zzggc zza;

    zzggt(zzgez r2) {
        this.zza = new zzggr(this, r2);
    }

    zzggt(Callable r2) {
        this.zza = new zzggs(this, r2);
    }

    static zzggt zze(Runnable r1, Object r2) {
        return new zzggt(Executors.callable(r1, r2));
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        zzggc r0 = this.zza;
        if (r0 == null) goto L5;
        r0.run();
    L5:
        this.zza = null;
    }

    @Override // com.google.android.gms.internal.ads.zzgeh
    @CheckForNull
    protected final String zza() {
        zzggc r0 = this.zza;
        if (r0 == null) goto L7;
        return "task=[" + r0.toString() + "]";
    L7:
        return super.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzgeh
    protected final void zzb() {
        if (zzt() == false) goto L7;
        zzggc r0 = this.zza;
        if (r0 == null) goto L7;
        r0.zzh();
    L7:
        this.zza = null;
    }
}
