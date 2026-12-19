package com.google.android.gms.internal.ads;

import android.os.Looper;
import android.os.Message;
import androidx.annotation.CheckResult;
import androidx.annotation.GuardedBy;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfh {
    private final zzer zza;
    private final zzfb zzb;
    private final zzff zzc;
    private final CopyOnWriteArraySet zzd;
    private final ArrayDeque zze;
    private final ArrayDeque zzf;
    private final Object zzg;

    @GuardedBy
    private boolean zzh;
    private boolean zzi;

    public zzfh(Looper r7, zzer r8, zzff r9) {
        this(new CopyOnWriteArraySet(), r7, r8, r9, true);
    }

    private zzfh(CopyOnWriteArraySet r1, Looper r2, zzer r3, zzff r4, boolean r5) {
        this.zza = r3;
        this.zzd = r1;
        this.zzc = r4;
        this.zzg = new Object();
        this.zze = new ArrayDeque();
        this.zzf = new ArrayDeque();
        this.zzb = r3.zzb(r2, new zzfc(this));
        this.zzi = r5;
    }

    public static /* synthetic */ boolean zzg(zzfh r2, Message r3) {
        Iterator r4 = r2.zzd.iterator();
    L4:
        if (r4.hasNext() == false) goto L7;
        ((zzfg) r4.next()).zzb(r2.zzc);
        if (r2.zzb.zzg(0) == false) goto L4;
        return true;
    L7:
        return true;
    }

    private final void zzh() {
        if (this.zzi == true) goto L5;
        return;
    L5:
        zzfb r0 = this.zzb;
        if (Thread.currentThread() != r0.zza().getThread()) goto L8;
        boolean r1 = true;
    L9:
        zzeq.zzf(r1);
        return;
    L8:
        r1 = false;
        goto L9
    }

    @CheckResult
    public final zzfh zza(Looper r8, zzff r9) {
        boolean r5 = this.zzi;
        return new zzfh(this.zzd, r8, this.zza, r9, r5);
    }

    public final void zzb(Object r4) {
        Object r0 = this.zzg;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.zzh == false) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L8:
        this.zzd.add(new zzfg(r4));     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
    }

    public final void zzc() {
        zzh();
        if (this.zzf.isEmpty() == false) goto L6;
        return;
    L6:
        if (this.zzb.zzg(0) == true) goto L8;
        zzfb r0 = this.zzb;
        r0.zzk(r0.zzb(0));
    L8:
        boolean r1 = !this.zze.isEmpty();
        this.zze.addAll(this.zzf);
        this.zzf.clear();
        if (r1 == false) goto L11;
        return;
    L11:
        if (this.zze.isEmpty() == true) goto L16;
        ((Runnable) this.zze.peekFirst()).run();
        this.zze.removeFirst();
        goto L11
    }

    public final void zzd(final int r3, final zzfe r4) {
        zzh();
        final CopyOnWriteArraySet r0 = new CopyOnWriteArraySet(this.zzd);
        Runnable r1 = new zzfd(r0, r3, r4);
        this.zzf.add(r1);
    }

    public final void zze() {
        zzh();
        Object r0 = this.zzg;
        monitor-enter(r0);
        this.zzh = true;     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        Iterator r1 = this.zzd.iterator();
    L9:
        if (r1.hasNext() == false) goto L11;
        ((zzfg) r1.next()).zzc(this.zzc);
        goto L9
    L11:
        this.zzd.clear();
        return;
    L13:
        th = move-exception;
        throw th;
    }

    public final void zzf(Object r4) {
        zzh();
        Iterator r0 = this.zzd.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        zzfg r1 = (zzfg) r0.next();
        if (r1.zza.equals(r4) == false) goto L4;
        r1.zzc(this.zzc);
        this.zzd.remove(r1);
        goto L4
    }
}
