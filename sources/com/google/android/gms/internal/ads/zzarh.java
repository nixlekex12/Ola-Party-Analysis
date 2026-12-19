package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public final class zzarh {
    private final AtomicInteger zza;
    private final Set zzb;
    private final PriorityBlockingQueue zzc;
    private final PriorityBlockingQueue zzd;
    private final zzaqo zze;
    private final zzaqx zzf;
    private final zzaqy[] zzg;
    private zzaqq zzh;
    private final List zzi;
    private final List zzj;
    private final zzaqv zzk;

    public zzarh(zzaqo r3, zzaqx r4, int r5) {
        zzaqv r6 = new zzaqv(new Handler(Looper.getMainLooper()));
        this.zza = new AtomicInteger();
        this.zzb = new HashSet();
        this.zzc = new PriorityBlockingQueue();
        this.zzd = new PriorityBlockingQueue();
        this.zzi = new ArrayList();
        this.zzj = new ArrayList();
        this.zze = r3;
        this.zzf = r4;
        this.zzg = new zzaqy[4];
        this.zzk = r6;
    }

    public final zzare zza(zzare r3) {
        r3.zzf(this);
        Set r0 = this.zzb;
        monitor-enter(r0);
        this.zzb.add(r3);     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        r3.zzg(this.zza.incrementAndGet());
        r3.zzm("add-to-queue");
        zzc(r3, 0);
        this.zzc.add(r3);
        return r3;
    L8:
        th = move-exception;
        throw th;
    }

    final void zzb(zzare r4) {
        Set r0 = this.zzb;
        monitor-enter(r0);
        this.zzb.remove(r4);     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
        List r1 = this.zzi;
        monitor-enter(r1);
        Iterator r2 = this.zzi.iterator();     // Catch: Throwable -> L15
    L10:
        if (r2.hasNext() == false) goto L12;
        ((zzarg) r2.next()).zza();     // Catch: Throwable -> L15
        goto L10
    L12:
        monitor-exit(r1);     // Catch: Throwable -> L15
        zzc(r4, 5);
        return;
    L15:
        th = move-exception;
        throw th;
    L18:
        th = move-exception;
        throw th;
    }

    final void zzc(zzare r2, int r3) {
        List r4 = this.zzj;
        monitor-enter(r4);
        Iterator r5 = this.zzj.iterator();     // Catch: Throwable -> L10
    L6:
        if (r5.hasNext() == false) goto L8;
        ((zzarf) r5.next()).zza();     // Catch: Throwable -> L10
        goto L6
    L8:
        monitor-exit(r4);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public final void zzd() {
        zzaqq r0 = this.zzh;
        if (r0 == null) goto L5;
        r0.zzb();
    L5:
        zzaqy[] r1 = this.zzg;
        int r2 = 0;
        int r3 = 0;
    L7:
        if (r3 >= 4) goto L12;
        zzaqy r4 = r1[r3];
        if (r4 == null) goto L11;
        r4.zza();
    L11:
        r3 = r3 + 1;
        goto L7
    L12:
        zzaqq r6 = new zzaqq(this.zzc, this.zzd, this.zze, this.zzk);
        this.zzh = r6;
        com.yy.base.taskexecutor.hook.f.h(r6, "\u200bcom.google.android.gms.internal.ads.zzarh").start();
    L13:
        if (r2 >= 4) goto L15;
        zzaqy r7 = new zzaqy(this.zzd, this.zzf, this.zze, this.zzk);
        this.zzg[r2] = r7;
        com.yy.base.taskexecutor.hook.f.h(r7, "\u200bcom.google.android.gms.internal.ads.zzarh").start();
        r2 = r2 + 1;
        goto L13
    }
}
