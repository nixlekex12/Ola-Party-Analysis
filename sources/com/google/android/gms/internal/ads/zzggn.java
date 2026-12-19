package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzggn implements Runnable {

    @CheckForNull
    zzggq zza;

    zzggn(zzggq r1) {
        this.zza = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzggq r0 = this.zza;
        if (r0 == null) goto L32;
        com.google.common.util.concurrent.m r1 = zzggq.zze(r0);
        if (r1 == null) goto L28;
        this.zza = null;
        if (r1.isDone() == false) goto L31;
        r0.zzs(r1);
        return;
    L31:
        ScheduledFuture r4 = zzggq.zzv(r0);     // Catch: Throwable -> L25
        zzggq.zzw(r0, null);     // Catch: Throwable -> L25
        String r5 = "Timed out";
        if (r4 != null) goto L29;
    L19:
        r0.zzd(new zzggp(r5 + ": " + r1.toString(), null));     // Catch: Throwable -> L25
        r1.cancel(true);
        return;
    L17:
        th = move-exception;
        r0.zzd(new zzggp(r5, null));     // Catch: Throwable -> L25
        throw th;     // Catch: Throwable -> L25
    L29:
        long r6 = Math.abs(r4.getDelay(TimeUnit.MILLISECONDS));     // Catch: Throwable -> L17
        if (r6 <= 10) goto L19;
        r5 = "Timed out (timeout delayed by " + r6 + " ms after scheduled time)";     // Catch: Throwable -> L17
    L25:
        th = move-exception;
        r1.cancel(true);
        throw th;
    L28:
        return;
    }
}
