package com.google.android.gms.internal.ads;

import android.os.Process;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaqq extends Thread {
    private static final boolean zza = false;
    private final BlockingQueue zzb;
    private final BlockingQueue zzc;
    private final zzaqo zzd;
    private volatile boolean zze;
    private final zzarr zzf;
    private final zzaqv zzg;

    static {
        zza = zzarq.zzb;
    }

    public zzaqq(BlockingQueue r2, BlockingQueue r3, zzaqo r4, zzaqv r5) {
        super("\u200bcom.google.android.gms.internal.ads.zzaqq");
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zzg = r5;
        this.zzf = new zzarr(this, r3, r5);
    }

    static /* bridge */ /* synthetic */ BlockingQueue zza(zzaqq r0) {
        return r0.zzc;
    }

    private void zzc() throws InterruptedException {
        zzare r0 = (zzare) this.zzb.take();
        r0.zzm("cache-queue-take");
        r0.zzt(1);
        r0.zzw();     // Catch: Throwable -> L30
        zzaqn r3 = this.zzd.zza(r0.zzj());     // Catch: Throwable -> L30
        if (r3 != null) goto L9;
        r0.zzm("cache-miss");     // Catch: Throwable -> L30
        if (this.zzf.zzc(r0) == true) goto L28;
        BlockingQueue r1 = this.zzc;     // Catch: Throwable -> L30
    L8:
        r1.put(r0);     // Catch: Throwable -> L30
    L28:
        r0.zzt(2);
        return;
    L9:
        long r4 = System.currentTimeMillis();     // Catch: Throwable -> L30
        if (r3.zza(r4) == false) goto L14;
        r0.zzm("cache-hit-expired");     // Catch: Throwable -> L30
        r0.zze(r3);     // Catch: Throwable -> L30
        if (this.zzf.zzc(r0) == true) goto L28;
        r1 = this.zzc;     // Catch: Throwable -> L30
        goto L8
    L14:
        r0.zzm("cache-hit");     // Catch: Throwable -> L30
        zzark r6 = r0.zzh(new zzara(r3.zza, r3.zzg));     // Catch: Throwable -> L30
        r0.zzm("cache-hit-parsed");     // Catch: Throwable -> L30
        if (r6.zzc() == true) goto L20;
        r0.zzm("cache-parsing-failed");     // Catch: Throwable -> L30
        this.zzd.zzc(r0.zzj(), true);     // Catch: Throwable -> L30
        r0.zze(null);     // Catch: Throwable -> L30
        if (this.zzf.zzc(r0) == true) goto L28;
        r1 = this.zzc;     // Catch: Throwable -> L30
        goto L8
    L20:
        if (r3.zzf >= r4) goto L26;
        r0.zzm("cache-hit-refresh-needed");     // Catch: Throwable -> L30
        r0.zze(r3);     // Catch: Throwable -> L30
        r6.zzd = true;     // Catch: Throwable -> L30
        if (this.zzf.zzc(r0) == true) goto L24;
        this.zzg.zzb(r0, r6, new zzaqp(this, r0));     // Catch: Throwable -> L30
        goto L28
    L24:
        zzaqv r2 = this.zzg;     // Catch: Throwable -> L30
    L25:
        r2.zzb(r0, r6, null);     // Catch: Throwable -> L30
        goto L28
    L26:
        r2 = this.zzg;     // Catch: Throwable -> L30
    L30:
        th = move-exception;
        r0.zzt(2);
        throw th;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (zza == false) goto L5;
        zzarq.zzd("start new dispatcher", new Object[0]);
    L5:
        Process.setThreadPriority(10);
        this.zzd.zzb();
    L13:
        zzc();     // Catch: InterruptedException -> L8
    L9:
        if (this.zze == true) goto L10;
        zzarq.zzb("Ignoring spurious interrupt of CacheDispatcher thread; use quit() to terminate it", new Object[0]);
        goto L13
    L10:
        Thread.currentThread().interrupt();
    }

    public final void zzb() {
        this.zze = true;
        interrupt();
    }
}
