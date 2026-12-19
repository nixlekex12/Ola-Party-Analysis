package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzggc extends AtomicReference implements Runnable {
    private static final Runnable zza = null;
    private static final Runnable zzb = null;

    static {
        zza = new zzggb(null);
        zzb = new zzggb(null);
    }

    zzggc() {
    }

    private final void zzc(Thread r8) {
        Runnable r0 = (Runnable) get();
        zzgfz r2 = null;
        boolean r3 = false;
        int r4 = 0;
    L4:
        if ((r0 instanceof zzgfz) == false) goto L6;
        r2 = (zzgfz) r0;
    L12:
        r4 = r4 + 1;
        if (r4 <= 1000) goto L25;
        Runnable r6 = zzb;
        if (r0 == r6) goto L19;
        if (compareAndSet(r0, r6) == true) goto L19;
    L26:
        r0 = (Runnable) get();
    L19:
        if (Thread.interrupted() == true) goto L23;
        if (r3 == true) goto L23;
        r3 = false;
    L24:
        LockSupport.park(r2);
    L23:
        r3 = true;
        goto L24
    L25:
        Thread.yield();
        goto L26
    L6:
        if (r0 == zzb) goto L12;
        if (r3 == false) goto L31;
        r8.interrupt();
        return;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Thread r0 = Thread.currentThread();
        Object r1 = null;
        if (compareAndSet(null, r0) == false) goto L34;
        boolean r2 = !zzg();
        if (r2 == false) goto L24;
        r1 = zza();     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        zzggl.zza(th);     // Catch: Throwable -> L16
        if (compareAndSet(r0, zza) == true) goto L14;
        zzc(r0);
    L14:
        zzd(th);
        return;
    L16:
        th = move-exception;
        if (compareAndSet(r0, zza) == true) goto L21;
        zzc(r0);
    L21:
        zze(null);
        throw th;
    L24:
        if (compareAndSet(r0, zza) == true) goto L26;
        zzc(r0);
    L26:
        if (r2 == false) goto L33;
        zze(r1);
        return;
    L33:
        return;
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        Runnable r0 = (Runnable) get();
        if (r0 != zza) goto L6;
        String r1 = "running=[DONE]";
    L13:
        return r1 + ", " + zzb();
    L6:
        if ((r0 instanceof zzgfz) == false) goto L9;
        r1 = "running=[INTERRUPTED]";
        goto L13
    L9:
        if ((r0 instanceof Thread) == false) goto L11;
        r1 = "running=[RUNNING ON " + ((Thread) r0).getName() + "]";
        goto L13
    L11:
        r1 = "running=[NOT STARTED YET]";
        goto L13
    }

    abstract Object zza() throws Exception;

    abstract String zzb();

    abstract void zzd(Throwable r1);

    abstract void zze(Object r1);

    abstract boolean zzg();

    final void zzh() {
        Runnable r0 = (Runnable) get();
        if ((r0 instanceof Thread) == false) goto L17;
        zzgfz r1 = new zzgfz(this, null);
        zzgfz.zza(r1, Thread.currentThread());
        if (compareAndSet(r0, r1) == false) goto L20;
        Thread r2 = (Thread) r0;     // Catch: Throwable -> L11
        r2.interrupt();     // Catch: Throwable -> L11
        if (((Runnable) getAndSet(zza)) != zzb) goto L21;
        LockSupport.unpark(r2);
        return;
    L21:
        return;
    L11:
        th = move-exception;
        if (((Runnable) getAndSet(zza)) != zzb) goto L16;
        LockSupport.unpark((Thread) r0);
    L16:
        throw th;
    L20:
        return;
    }
}
