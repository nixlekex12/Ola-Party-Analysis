package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfqr {
    private final BlockingQueue zza;
    private final ThreadPoolExecutor zzb;
    private final ArrayDeque zzc;
    private zzfqq zzd;

    public zzfqr() {
        this.zzc = new ArrayDeque();
        this.zzd = null;
        LinkedBlockingQueue r7 = new LinkedBlockingQueue();
        this.zza = r7;
        this.zzb = new com.yy.base.taskexecutor.hook.g(1, 1, 1, TimeUnit.SECONDS, r7, "\u200bcom.google.android.gms.internal.ads.zzfqr", "com.google.android.gms.internal.ads.zzfqr#<init>");
    }

    private final void zzc() {
        zzfqq r0 = (zzfqq) this.zzc.poll();
        this.zzd = r0;
        if (r0 == null) goto L6;
        r0.executeOnExecutor(this.zzb, new Object[0]);
        return;
    }

    public final void zza(zzfqq r1) {
        this.zzd = null;
        zzc();
    }

    public final void zzb(zzfqq r2) {
        r2.zzb(this);
        this.zzc.add(r2);
        if (this.zzd != null) goto L6;
        zzc();
        return;
    }
}
