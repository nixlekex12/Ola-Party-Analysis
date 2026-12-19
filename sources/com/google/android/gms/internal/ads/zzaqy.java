package com.google.android.gms.internal.ads;

import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaqy extends Thread {
    private final BlockingQueue zza;
    private final zzaqx zzb;
    private final zzaqo zzc;
    private volatile boolean zzd;
    private final zzaqv zze;

    public zzaqy(BlockingQueue r2, zzaqx r3, zzaqo r4, zzaqv r5) {
        super("\u200bcom.google.android.gms.internal.ads.zzaqy");
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zze = r5;
    }

    private void zzb() throws InterruptedException {
        zzare r0 = (zzare) this.zza.take();
        SystemClock.elapsedRealtime();
        r0.zzt(3);
        r0.zzm("network-queue-take");     // Catch: Throwable -> L13 Exception -> L15 zzarn -> L18
        r0.zzw();     // Catch: Throwable -> L13 Exception -> L15 zzarn -> L18
        TrafficStats.setThreadStatsTag(r0.zzc());     // Catch: Throwable -> L13 Exception -> L15 zzarn -> L18
        zzara r2 = this.zzb.zza(r0);     // Catch: Throwable -> L13 Exception -> L15 zzarn -> L18
        r0.zzm("network-http-complete");     // Catch: Throwable -> L13 Exception -> L15 zzarn -> L18
        if (r2.zze == true) goto L6;
    L8:
        zzark r3 = r0.zzh(r2);     // Catch: Throwable -> L13 Exception -> L15 zzarn -> L18
        r0.zzm("network-parse-complete");     // Catch: Throwable -> L13 Exception -> L15 zzarn -> L18
        if (r3.zzb == null) goto L11;
        this.zzc.zzd(r0.zzj(), r3.zzb);     // Catch: Throwable -> L13 Exception -> L15 zzarn -> L18
        r0.zzm("network-cache-written");     // Catch: Throwable -> L13 Exception -> L15 zzarn -> L18
    L11:
        r0.zzq();     // Catch: Throwable -> L13 Exception -> L15 zzarn -> L18
        this.zze.zzb(r0, r3, null);     // Catch: Throwable -> L13 Exception -> L15 zzarn -> L18
        r0.zzs(r3);     // Catch: Throwable -> L13 Exception -> L15 zzarn -> L18
    L21:
        r0.zzt(4);
        return;
    L6:
        if (r0.zzv() == false) goto L8;
        r0.zzp("not-modified");     // Catch: Throwable -> L13 Exception -> L15 zzarn -> L18
        r0.zzr();     // Catch: Throwable -> L13 Exception -> L15 zzarn -> L18
    L13:
        th = move-exception;
        r0.zzt(4);
        throw th;
    L18:
        e = move-exception;
        SystemClock.elapsedRealtime();     // Catch: Throwable -> L13
        this.zze.zza(r0, e);     // Catch: Throwable -> L13
    L17:
        r0.zzr();     // Catch: Throwable -> L13
    L15:
        e = move-exception;
        zzarq.zzc(e, "Unhandled exception %s", new Object[]{e.toString()});     // Catch: Throwable -> L13
        zzarn r4 = new zzarn(e);     // Catch: Throwable -> L13
        SystemClock.elapsedRealtime();     // Catch: Throwable -> L13
        this.zze.zza(r0, r4);     // Catch: Throwable -> L13
        goto L17
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(10);
    L10:
        zzb();     // Catch: InterruptedException -> L5
    L6:
        if (this.zzd == true) goto L7;
        zzarq.zzb("Ignoring spurious interrupt of NetworkDispatcher thread; use quit() to terminate it", new Object[0]);
        goto L10
    L7:
        Thread.currentThread().interrupt();
    }

    public final void zza() {
        this.zzd = true;
        interrupt();
    }
}
