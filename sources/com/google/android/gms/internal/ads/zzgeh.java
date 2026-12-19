package com.google.android.gms.internal.ads;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.CheckForNull;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzgeh<V> extends zzggw implements com.google.common.util.concurrent.m<V> {
    private static final Object zzbc = null;
    private static final zza zzbf = null;
    static final boolean zzd = false;
    static final zzggd zze = null;

    @CheckForNull
    private volatile zzd listeners;

    @CheckForNull
    private volatile Object value;

    @CheckForNull
    private volatile zzk waiters;

    abstract class zza {
        /* synthetic */ zza(zzgeg r1) {
        }

        abstract zzd zza(zzgeh r1, zzd r2);

        abstract zzk zzb(zzgeh r1, zzk r2);

        abstract void zzc(zzk r1, @CheckForNull zzk r2);

        abstract void zzd(zzk r1, Thread r2);

        abstract boolean zze(zzgeh r1, @CheckForNull zzd r2, zzd r3);

        abstract boolean zzf(zzgeh r1, @CheckForNull Object r2, Object r3);

        abstract boolean zzg(zzgeh r1, @CheckForNull zzk r2, @CheckForNull zzk r3);
    }

    final class zzb {

        @CheckForNull
        static final zzb zza = null;

        @CheckForNull
        static final zzb zzb = null;
        final boolean zzc;

        @CheckForNull
        final Throwable zzd;

        static {
            if (zzgeh.zzd == false) goto L6;
            zzb = null;
            zza = null;
            return;
        L6:
            zzb = new zzb(false, null);
            zza = new zzb(true, null);
        }

        zzb(boolean r1, @CheckForNull Throwable r2) {
            this.zzc = r1;
            this.zzd = r2;
        }
    }

    final class zzc {
        static final zzc zza = null;
        final Throwable zzb;

        static {
            final String r2 = "Failure occurred while trying to finish a future.";
            zza = new zzc(new AnonymousClass1(r2));
        }

        zzc(Throwable r1) {
            r1.getClass();
            this.zzb = r1;
        }
    }

    final class zzd {
        static final zzd zza = null;

        @CheckForNull
        zzd next;

        @CheckForNull
        final Runnable zzb;

        @CheckForNull
        final Executor zzc;

        static {
            zza = new zzd();
        }

        zzd() {
        }

        zzd(Runnable r1, Executor r2) {
            this.zzb = r1;
            this.zzc = r2;
        }
    }

    final class zze extends zza {
        final AtomicReferenceFieldUpdater<zzk, Thread> zza;
        final AtomicReferenceFieldUpdater<zzk, zzk> zzb;
        final AtomicReferenceFieldUpdater<zzgeh, zzk> zzc;
        final AtomicReferenceFieldUpdater<zzgeh, zzd> zzd;
        final AtomicReferenceFieldUpdater<zzgeh, Object> zze;

        zze(AtomicReferenceFieldUpdater r2, AtomicReferenceFieldUpdater r3, AtomicReferenceFieldUpdater r4, AtomicReferenceFieldUpdater r5, AtomicReferenceFieldUpdater r6) {
            super(null);
            this.zza = r2;
            this.zzb = r3;
            this.zzc = r4;
            this.zzd = r5;
            this.zze = r6;
        }

        @Override // com.google.android.gms.internal.ads.zzgeh.zza
        final zzd zza(zzgeh r2, zzd r3) {
            return this.zzd.getAndSet(r2, r3);
        }

        @Override // com.google.android.gms.internal.ads.zzgeh.zza
        final zzk zzb(zzgeh r2, zzk r3) {
            return this.zzc.getAndSet(r2, r3);
        }

        @Override // com.google.android.gms.internal.ads.zzgeh.zza
        final void zzc(zzk r2, @CheckForNull zzk r3) {
            this.zzb.lazySet(r2, r3);
        }

        @Override // com.google.android.gms.internal.ads.zzgeh.zza
        final void zzd(zzk r2, Thread r3) {
            this.zza.lazySet(r2, r3);
        }

        @Override // com.google.android.gms.internal.ads.zzgeh.zza
        final boolean zze(zzgeh r2, @CheckForNull zzd r3, zzd r4) {
            return zzgei.zza(this.zzd, r2, r3, r4);
        }

        @Override // com.google.android.gms.internal.ads.zzgeh.zza
        final boolean zzf(zzgeh r2, @CheckForNull Object r3, Object r4) {
            return zzgei.zza(this.zze, r2, r3, r4);
        }

        @Override // com.google.android.gms.internal.ads.zzgeh.zza
        final boolean zzg(zzgeh r2, @CheckForNull zzk r3, @CheckForNull zzk r4) {
            return zzgei.zza(this.zzc, r2, r3, r4);
        }
    }

    final class zzf<V> implements Runnable {
        final zzgeh<V> zza;
        final com.google.common.util.concurrent.m<? extends V> zzb;

        zzf(zzgeh r1, com.google.common.util.concurrent.m r2) {
            this.zza = r1;
            this.zzb = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (zzgeh.zzj(this.zza) != this) goto L10;
            com.google.common.util.concurrent.m<? extends V> r0 = this.zzb;
            zzgeh<V> r1 = this.zza;
            Object r2 = zzgeh.zzk(r0);
            if (zzgeh.zzg().zzf(r1, this, r2) == false) goto L9;
            zzgeh.zzp(this.zza, false);
            return;
        L9:
            return;
        }
    }

    final class zzg extends zza {
        private zzg() {
            throw null;
        }

        /* synthetic */ zzg(zzgej r1) {
            super(null);
        }

        @Override // com.google.android.gms.internal.ads.zzgeh.zza
        final zzd zza(zzgeh r2, zzd r3) {
            monitor-enter(r2);
            zzd r0 = zzgeh.zzh(r2);     // Catch: Throwable -> L8
            if (r0 == r3) goto L6;
            zzgeh.zzm(r2, r3);     // Catch: Throwable -> L8
        L6:
            monitor-exit(r2);     // Catch: Throwable -> L8
            return r0;
        L8:
            th = move-exception;
            throw th;
        }

        @Override // com.google.android.gms.internal.ads.zzgeh.zza
        final zzk zzb(zzgeh r2, zzk r3) {
            monitor-enter(r2);
            zzk r0 = zzgeh.zzi(r2);     // Catch: Throwable -> L8
            if (r0 == r3) goto L6;
            zzgeh.zzo(r2, r3);     // Catch: Throwable -> L8
        L6:
            monitor-exit(r2);     // Catch: Throwable -> L8
            return r0;
        L8:
            th = move-exception;
            throw th;
        }

        @Override // com.google.android.gms.internal.ads.zzgeh.zza
        final void zzc(zzk r1, @CheckForNull zzk r2) {
            r1.next = r2;
        }

        @Override // com.google.android.gms.internal.ads.zzgeh.zza
        final void zzd(zzk r1, Thread r2) {
            r1.thread = r2;
        }

        @Override // com.google.android.gms.internal.ads.zzgeh.zza
        final boolean zze(zzgeh r2, @CheckForNull zzd r3, zzd r4) {
            monitor-enter(r2);
        L12:
            th = move-exception;
            throw th;
        L4:
            if (zzgeh.zzh(r2) != r3) goto L9;
            zzgeh.zzm(r2, r4);     // Catch: Throwable -> L12
            monitor-exit(r2);     // Catch: Throwable -> L12
            return true;
        L9:
            monitor-exit(r2);     // Catch: Throwable -> L12
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzgeh.zza
        final boolean zzf(zzgeh r2, @CheckForNull Object r3, Object r4) {
            monitor-enter(r2);
        L12:
            th = move-exception;
            throw th;
        L4:
            if (zzgeh.zzj(r2) != r3) goto L9;
            zzgeh.zzn(r2, r4);     // Catch: Throwable -> L12
            monitor-exit(r2);     // Catch: Throwable -> L12
            return true;
        L9:
            monitor-exit(r2);     // Catch: Throwable -> L12
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzgeh.zza
        final boolean zzg(zzgeh r2, @CheckForNull zzk r3, @CheckForNull zzk r4) {
            monitor-enter(r2);
        L12:
            th = move-exception;
            throw th;
        L4:
            if (zzgeh.zzi(r2) != r3) goto L9;
            zzgeh.zzo(r2, r4);     // Catch: Throwable -> L12
            monitor-exit(r2);     // Catch: Throwable -> L12
            return true;
        L9:
            monitor-exit(r2);     // Catch: Throwable -> L12
            return false;
        }
    }

    interface zzh<V> extends com.google.common.util.concurrent.m<V> {
        @Override // com.google.common.util.concurrent.m
        /* synthetic */ void addListener(Runnable r1, Executor r2);
    }

    abstract class zzi<V> extends zzgeh<V> implements zzh<V> {
        zzi() {
        }
    }

    final class zzj extends zza {
        static final Unsafe zza = null;
        static final long zzb = 0;
        static final long zzc = 0;
        static final long zzd = 0;
        static final long zze = 0;
        static final long zzf = 0;

        static {
            Unsafe r1 = Unsafe.getUnsafe();     // Catch: SecurityException -> L5
        L16:
            zzc = r1.objectFieldOffset(zzgeh.class.getDeclaredField("waiters"));     // Catch: NoSuchFieldException -> L8
            zzb = r1.objectFieldOffset(zzgeh.class.getDeclaredField("listeners"));     // Catch: NoSuchFieldException -> L8
            zzd = r1.objectFieldOffset(zzgeh.class.getDeclaredField("value"));     // Catch: NoSuchFieldException -> L8
            zze = r1.objectFieldOffset(zzk.class.getDeclaredField("thread"));     // Catch: NoSuchFieldException -> L8
            zzf = r1.objectFieldOffset(zzk.class.getDeclaredField("next"));     // Catch: NoSuchFieldException -> L8
            zza = r1;     // Catch: NoSuchFieldException -> L8
            return;
        L8:
            e = move-exception;
            throw new RuntimeException(e);
        L5:
            r1 = (Unsafe) AccessController.doPrivileged(new AnonymousClass1());     // Catch: PrivilegedActionException -> L11
        L11:
            e = move-exception;
            throw new RuntimeException("Could not initialize intrinsics", e.getCause());
        }

        private zzj() {
            throw null;
        }

        /* synthetic */ zzj(zzgel r1) {
            super(null);
        }

        @Override // com.google.android.gms.internal.ads.zzgeh.zza
        final zzd zza(zzgeh r3, zzd r4) {
        L2:
            zzd r0 = zzgeh.zzh(r3);
            if (r4 == r0) goto L7;
            if (zze(r3, r0, r4) == false) goto L2;
        L7:
            return r0;
        }

        @Override // com.google.android.gms.internal.ads.zzgeh.zza
        final zzk zzb(zzgeh r3, zzk r4) {
        L2:
            zzk r0 = zzgeh.zzi(r3);
            if (r4 == r0) goto L7;
            if (zzg(r3, r0, r4) == false) goto L2;
        L7:
            return r0;
        }

        @Override // com.google.android.gms.internal.ads.zzgeh.zza
        final void zzc(zzk r4, @CheckForNull zzk r5) {
            zza.putObject(r4, zzf, r5);
        }

        @Override // com.google.android.gms.internal.ads.zzgeh.zza
        final void zzd(zzk r4, Thread r5) {
            zza.putObject(r4, zze, r5);
        }

        @Override // com.google.android.gms.internal.ads.zzgeh.zza
        final boolean zze(zzgeh r7, @CheckForNull zzd r8, zzd r9) {
            return zzgek.zza(zza, r7, zzb, r8, r9);
        }

        @Override // com.google.android.gms.internal.ads.zzgeh.zza
        final boolean zzf(zzgeh r7, @CheckForNull Object r8, Object r9) {
            return zzgek.zza(zza, r7, zzd, r8, r9);
        }

        @Override // com.google.android.gms.internal.ads.zzgeh.zza
        final boolean zzg(zzgeh r7, @CheckForNull zzk r8, @CheckForNull zzk r9) {
            return zzgek.zza(zza, r7, zzc, r8, r9);
        }
    }

    final class zzk {
        static final zzk zza = null;

        @CheckForNull
        volatile zzk next;

        @CheckForNull
        volatile Thread thread;

        static {
            zza = new zzk(false);
        }

        zzk() {
            zzgeh.zzg().zzd(this, Thread.currentThread());
        }

        zzk(boolean r1) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        boolean r1 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));     // Catch: SecurityException -> L5
    L6:
        zzd = r1;
        zze = new zzggd(zzgeh.class);
        Object[] r2 = 0;
        zza r3 = new zzj(null);     // Catch: Error -> L9 Throwable -> L11
        Throwable r5 = null;
        Throwable r9 = null;
    L18:
        zzbf = r3;
        if (r9 == null) goto L21;
        zzggd r6 = zze;
        Logger r0 = r6.zza();
        Level r7 = Level.SEVERE;
        r0.logp(r7, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", r5);
        r6.zza().logp(r7, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", r9);
    L21:
        zzbc = new Object();
        return;
    L11:
        e = move-exception;
        r5 = e;
        r3 = new zze(AtomicReferenceFieldUpdater.newUpdater(zzk.class, Thread.class, "thread"), AtomicReferenceFieldUpdater.newUpdater(zzk.class, zzk.class, "next"), AtomicReferenceFieldUpdater.newUpdater(zzgeh.class, zzk.class, "waiters"), AtomicReferenceFieldUpdater.newUpdater(zzgeh.class, zzd.class, "listeners"), AtomicReferenceFieldUpdater.newUpdater(zzgeh.class, Object.class, "value"));     // Catch: Error -> L14 Throwable -> L16
        r9 = null;
    L16:
        e = move-exception;
        r9 = e;
        r5 = e;
        r3 = new zzg(r2 == true ? 1 : 0);
    L5:
        r1 = false;
        goto L6
    }

    protected zzgeh() {
    }

    private static final Object zzA(Object r2) throws ExecutionException {
        if ((r2 instanceof zzb) == false) goto L5;
        Throwable r3 = ((zzb) r2).zzd;
        CancellationException r0 = new CancellationException("Task was cancelled.");
        r0.initCause(r3);
        throw r0;
    L5:
        if ((r2 instanceof zzc) == true) goto L11;
        if (r2 != zzbc) goto L14;
        return null;
    L14:
        return r2;
    L11:
        throw new ExecutionException(((zzc) r2).zzb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static Object zze(com.google.common.util.concurrent.m r7) {
        if ((r7 instanceof zzh) == false) goto L15;
        Object r8 = ((zzgeh) r7).value;
        if ((r8 instanceof zzb) == false) goto L12;
        zzb r0 = (zzb) r8;
        if (r0.zzc == false) goto L12;
        Throwable r9 = r0.zzd;
        if (r9 == null) goto L11;
        r8 = new zzb(false, r9);
        goto L12
    L11:
        r8 = zzb.zzb;
    L12:
        Objects.requireNonNull(r8);
        return r8;
    L15:
        if ((r7 instanceof zzggw) == false) goto L21;
        Throwable r1 = ((zzggw) r7).zzl();
        if (r1 == null) goto L21;
        return new zzc(r1);
    L21:
        boolean r2 = r7.isCancelled();
        if (((!zzd) & r2) == false) goto L49;
        zzb r10 = zzb.zzb;
        Objects.requireNonNull(r10);
        return r10;
    L49:
        Object r3 = zzf(r7);     // Catch: Error -> L32 Exception -> L34 CancellationException -> L37 ExecutionException -> L43
        if (r2 == true) goto L28;
        if (r3 == null) goto L31;
        return r3;
    L31:
        return zzbc;
    L28:
        return new zzb(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + String.valueOf(r7)));
    L32:
        e = e;
    L36:
        return new zzc(e);
    L37:
        e = move-exception;
        if (r2 == true) goto L42;
        return new zzc(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(r7)), e));
    L42:
        return new zzb(false, e);
    L43:
        e = move-exception;
        if (r2 == false) goto L48;
        return new zzb(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(r7)), e));
    L48:
        return new zzc(e.getCause());
    L34:
        e = e;
        goto L36
    }

    private static Object zzf(Future r1) throws ExecutionException {
        boolean r0 = false;
    L13:
        Object r2 = r1.get();     // Catch: Throwable -> L7 InterruptedException -> L12
    L4:
        if (r0 == false) goto L6;
        Thread.currentThread().interrupt();
    L6:
        return r2;
    L12:
        r0 = true;
    L7:
        th = move-exception;
        if (r0 == false) goto L11;
        Thread.currentThread().interrupt();
    L11:
        throw th;
    }

    static /* bridge */ /* synthetic */ zza zzg() {
        return zzbf;
    }

    static /* bridge */ /* synthetic */ zzd zzh(zzgeh r0) {
        return r0.listeners;
    }

    static /* bridge */ /* synthetic */ zzk zzi(zzgeh r0) {
        return r0.waiters;
    }

    static /* bridge */ /* synthetic */ Object zzj(zzgeh r0) {
        return r0.value;
    }

    static /* bridge */ /* synthetic */ Object zzk(com.google.common.util.concurrent.m r0) {
        return zze(r0);
    }

    static /* bridge */ /* synthetic */ void zzm(zzgeh r0, zzd r1) {
        r0.listeners = r1;
    }

    static /* bridge */ /* synthetic */ void zzn(zzgeh r0, Object r1) {
        r0.value = r1;
    }

    static /* bridge */ /* synthetic */ void zzo(zzgeh r0, zzk r1) {
        r0.waiters = r1;
    }

    static /* bridge */ /* synthetic */ void zzp(zzgeh r0, boolean r1) {
        zzx(r0, false);
    }

    private final void zzu(StringBuilder r4) {
        String r0 = "]";
        Object r1 = zzf(this);     // Catch: Exception -> L12 CancellationException -> L16 ExecutionException -> L17
        r4.append("SUCCESS, result=[");     // Catch: Exception -> L12 CancellationException -> L16 ExecutionException -> L17
        if (r1 != null) goto L7;
        String r2 = "null";
    L6:
        r4.append(r2);     // Catch: Exception -> L12 CancellationException -> L16 ExecutionException -> L17
        r4.append("]");     // Catch: Exception -> L12 CancellationException -> L16 ExecutionException -> L17
        return;
    L7:
        if (r1 != this) goto L9;
        r2 = "this future";
        goto L6
    L9:
        r4.append(r1.getClass().getName());     // Catch: Exception -> L12 CancellationException -> L16 ExecutionException -> L17
        r4.append("@");     // Catch: Exception -> L12 CancellationException -> L16 ExecutionException -> L17
        r2 = Integer.toHexString(System.identityHashCode(r1));     // Catch: Exception -> L12 CancellationException -> L16 ExecutionException -> L17
    L16:
        r0 = "CANCELLED";
    L14:
        r4.append(r0);
        return;
    L17:
        e = move-exception;
        r4.append("FAILURE, cause=[");
        r4.append(e.getCause());
    L12:
        e = move-exception;
        r4.append("UNKNOWN, cause=[");
        r4.append(e.getClass());
        r0 = " thrown from get()]";
        goto L14
    }

    private final void zzv(StringBuilder r5) {
        int r0 = r5.length();
        r5.append("PENDING");
        Object r1 = this.value;
        if ((r1 instanceof zzf) == false) goto L18;
        r5.append(", setFuture=[");
        zzw(r5, ((zzf) r1).zzb);
    L5:
        r5.append("]");
    L15:
        if (isDone() == false) goto L20;
        r5.delete(r0, r5.length());
        zzu(r5);
        return;
    L20:
        return;
    L18:
        String r2 = zzfyv.zza(zza());     // Catch: StackOverflowError -> L8 Throwable -> L10
    L12:
        if (r2 == null) goto L15;
        r5.append(", info=[");
        r5.append(r2);
    L10:
        e = move-exception;
        r2 = "Exception thrown from implementation: ".concat(String.valueOf(e.getClass()));
        goto L12
    }

    private final void zzw(StringBuilder r2, @CheckForNull Object r3) {
        if (r3 != this) goto L5;
        r2.append("this future");     // Catch: StackOverflowError -> L7 Throwable -> L9
        return;
    L5:
        r2.append(r3);     // Catch: StackOverflowError -> L7 Throwable -> L9
        return;
    L9:
        e = move-exception;
        r2.append("Exception thrown from implementation: ");
        r2.append(e.getClass());
    }

    private static void zzx(zzgeh r5, boolean r6) {
        zzd r1 = null;
    L3:
        zzk r2 = zzbf.zzb(r5, zzk.zza);
    L4:
        if (r2 == null) goto L9;
        Thread r3 = r2.thread;
        if (r3 == null) goto L8;
        r2.thread = null;
        LockSupport.unpark(r3);
    L8:
        r2 = r2.next;
        goto L4
    L9:
        if (r6 == false) goto L11;
        r5.zzq();
    L11:
        r5.zzb();
        zzd r4 = r1;
        zzd r7 = zzbf.zza(r5, zzd.zza);
        zzd r8 = r4;
    L12:
        if (r7 == null) goto L14;
        zzd r9 = r7.next;
        r7.next = r8;
        r8 = r7;
        r7 = r9;
    L14:
        if (r8 == null) goto L24;
        r1 = r8.next;
        Runnable r10 = r8.zzb;
        Objects.requireNonNull(r10);
        Runnable r11 = r10;
        if ((r11 instanceof zzf) == false) goto L22;
        zzf r12 = (zzf) r11;
        r5 = r12.zza;
        if (r5.value != r12) goto L23;
        if (zzbf.zzf(r5, r12, zze(r12.zzb)) == false) goto L23;
        r6 = false;
    L23:
        r8 = r1;
        goto L14
    L22:
        Executor r13 = r8.zzc;
        Objects.requireNonNull(r13);
        zzy(r11, r13);
        goto L23
    }

    private static void zzy(Runnable r6, Executor r7) {
        r7.execute(r6);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        zze.zza().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", "RuntimeException while executing runnable " + String.valueOf(r6) + " with executor " + String.valueOf(r7), e);
    }

    private final void zzz(zzk r5) {
        r5.thread = null;
    L3:
        zzk r6 = this.waiters;
        if (r6 == zzk.zza) goto L18;
        zzk r1 = null;
    L6:
        if (r6 == null) goto L27;
        zzk r2 = r6.next;
        if (r6.thread == null) goto L10;
        r1 = r6;
    L17:
        r6 = r2;
        goto L6
    L10:
        if (r1 == null) goto L15;
        r1.next = r2;
        if (r1.thread != null) goto L17;
    L15:
        if (zzbf.zzg(this, r6, r2) == true) goto L17;
    L27:
        return;
    }

    @Override // com.google.common.util.concurrent.m
    public void addListener(Runnable r4, Executor r5) {
        zzfyg.zzc(r4, "Runnable was null.");
        zzfyg.zzc(r5, "Executor was null.");
        if (isDone() == true) goto L12;
        zzd r0 = this.listeners;
        if (r0 == zzd.zza) goto L12;
        zzd r1 = new zzd(r4, r5);
    L7:
        r1.next = r0;
        if (zzbf.zze(this, r0, r1) == true) goto L9;
        r0 = this.listeners;
        if (r0 != zzd.zza) goto L7;
    L9:
        return;
    L12:
        zzy(r4, r5);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean r8) {
        Object r0 = this.value;
        boolean r1 = r0 instanceof zzf;
        if (r0 != null) goto L5;
        boolean r4 = true;
    L7:
        if ((r1 | r4) == true) goto L9;
        return false;
    L9:
        if (zzd == false) goto L11;
        zzb r2 = new zzb(r8, new CancellationException("Future.cancel() was called."));
    L15:
        boolean r5 = false;
        zzgeh<V> r6 = this;
    L17:
        if (zzbf.zzf(r6, r0, r2) == true) goto L18;
        r0 = r6.value;
        if ((r0 instanceof zzf) == true) goto L17;
        return r5;
    L18:
        zzx(r6, r8);
        if ((r0 instanceof zzf) == false) goto L30;
        com.google.common.util.concurrent.m<? extends V> r3 = ((zzf) r0).zzb;
        if ((r3 instanceof zzh) == false) goto L29;
        r6 = (zzgeh) r3;
        r0 = r6.value;
        if (r0 != null) goto L25;
        boolean r7 = true;
    L27:
        if ((r7 | (r0 instanceof zzf)) == false) goto L30;
        r5 = true;
        goto L17
    L25:
        r7 = false;
        goto L27
    L29:
        r3.cancel(r8);
    L30:
        return true;
    L11:
        if (r8 == false) goto L13;
        r2 = zzb.zza;
    L14:
        Objects.requireNonNull(r2);
        goto L15
    L13:
        r2 = zzb.zzb;
        goto L14
    L5:
        r4 = false;
        goto L7
    }

    @Override // java.util.concurrent.Future
    public Object get() throws InterruptedException, ExecutionException {
        if (Thread.interrupted() == true) goto L34;
        Object r0 = this.value;
        if (r0 == null) goto L7;
        boolean r3 = true;
    L9:
        if ((r3 & (!(r0 instanceof zzf))) == true) goto L11;
        zzk r1 = this.waiters;
        if (r1 == zzk.zza) goto L31;
        zzk r4 = new zzk();
    L15:
        zza r5 = zzbf;
        r5.zzc(r4, r1);
        if (r5.zzg(this, r1, r4) == true) goto L17;
        r1 = this.waiters;
        if (r1 != zzk.zza) goto L15;
    L17:
        LockSupport.park(this);
        if (Thread.interrupted() == true) goto L27;
        Object r2 = this.value;
        if (r2 == null) goto L22;
        boolean r6 = true;
    L24:
        if ((r6 & (!(r2 instanceof zzf))) == false) goto L17;
        return zzA(r2);
    L22:
        r6 = false;
        goto L24
    L27:
        zzz(r4);
        throw new InterruptedException();
    L31:
        Object r7 = this.value;
        Objects.requireNonNull(r7);
        return zzA(r7);
    L11:
        return zzA(r0);
    L7:
        r3 = false;
        goto L9
    L34:
        throw new InterruptedException();
    }

    @Override // java.util.concurrent.Future
    public Object get(long r19, TimeUnit r21) throws InterruptedException, TimeoutException, ExecutionException {
        long r4 = r21.toNanos(r19);
        if (Thread.interrupted() == true) goto L80;
        Object r6 = this.value;
        boolean r8 = true;
        if (r6 == null) goto L7;
        boolean r9 = true;
    L9:
        if ((r9 & (!(r6 instanceof zzf))) == false) goto L13;
        return zzA(r6);
    L13:
        if (r4 <= 0) goto L15;
        long r11 = System.nanoTime() + r4;
    L17:
        if (r4 < 1000) goto L43;
        zzk r7 = this.waiters;
        if (r7 == zzk.zza) goto L40;
        zzk r15 = new zzk();
    L21:
        zza r10 = zzbf;
        r10.zzc(r15, r7);
        if (r10.zzg(this, r7, r15) == true) goto L23;
        r7 = this.waiters;
        if (r7 != zzk.zza) goto L21;
    L23:
        LockSupport.parkNanos(this, Math.min(r4, 2147483647999999999L));
        if (Thread.interrupted() == true) goto L36;
        Object r5 = this.value;
        if (r5 == null) goto L28;
        boolean r12 = true;
    L30:
        if ((r12 & (!(r5 instanceof zzf))) == true) goto L32;
        r4 = r11 - System.nanoTime();
        if (r4 >= 1000) goto L23;
        zzz(r15);
        goto L43
    L32:
        return zzA(r5);
    L28:
        r12 = false;
        goto L30
    L36:
        zzz(r15);
        throw new InterruptedException();
    L40:
        Object r1 = this.value;
        Objects.requireNonNull(r1);
        return zzA(r1);
    L43:
        if (r4 <= 0) goto L57;
        Object r13 = this.value;
        if (r13 == null) goto L47;
        boolean r14 = true;
    L49:
        if ((r14 & (!(r13 instanceof zzf))) == true) goto L51;
        if (Thread.interrupted() == true) goto L56;
        r4 = r11 - System.nanoTime();
        goto L43
    L56:
        throw new InterruptedException();
    L51:
        return zzA(r13);
    L47:
        r14 = false;
        goto L49
    L57:
        String r16 = toString();
        String r17 = r21.toString();
        Locale r18 = Locale.ROOT;
        String r20 = r17.toLowerCase(r18);
        String r2 = "Waited " + r19 + " " + r21.toString().toLowerCase(r18);
        if ((r4 + 1000) >= 0) goto L74;
        String r3 = r2.concat(" (plus ");
        long r22 = -r4;
        long r110 = r21.convert(r22, TimeUnit.NANOSECONDS);
        long r23 = r22 - r21.toNanos(r110);
        if (r110 != 0) goto L62;
    L65:
        if (r110 <= 0) goto L70;
        String r24 = r3 + r110 + " " + r20;
        if (r8 == false) goto L69;
        r24 = r24.concat(",");
    L69:
        r3 = r24.concat(" ");
    L70:
        if (r8 == false) goto L72;
        r3 = r3 + r23 + " nanoseconds ";
    L72:
        r2 = r3.concat("delay)");
        goto L74
    L62:
        if (r23 > 1000) goto L65;
        r8 = false;
    L74:
        if (isDone() == false) goto L78;
        throw new TimeoutException(r2.concat(" but future completed as timeout expired"));
    L78:
        throw new TimeoutException(r2 + " for " + r16);
    L15:
        r11 = 0;
        goto L17
    L7:
        r9 = false;
        goto L9
    L80:
        throw new InterruptedException();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.value instanceof zzb;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        Object r0 = this.value;
        boolean r1 = r0 instanceof zzf;
        if (r0 == null) goto L5;
        boolean r2 = true;
    L7:
        return r2 & (!r1);
    L5:
        r2 = false;
        goto L7
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.") == false) goto L5;
        String r1 = getClass().getSimpleName();
    L6:
        r0.append(r1);
        r0.append('@');
        r0.append(Integer.toHexString(System.identityHashCode(this)));
        r0.append("[status=");
        if (isCancelled() == false) goto L10;
        r0.append("CANCELLED");
    L13:
        r0.append("]");
        return r0.toString();
    L10:
        if (isDone() == false) goto L12;
        zzu(r0);
        goto L13
    L12:
        zzv(r0);
        goto L13
    L5:
        r1 = getClass().getName();
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    @CheckForNull
    protected String zza() {
        if ((this instanceof ScheduledFuture) == true) goto L5;
        return null;
    L5:
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    protected void zzb() {
    }

    protected boolean zzc(Object r3) {
        if (r3 != null) goto L5;
        r3 = zzbc;
    L5:
        if (zzbf.zzf(this, null, r3) == false) goto L8;
        zzx(this, false);
        return true;
    L8:
        return false;
    }

    protected boolean zzd(Throwable r3) {
        r3.getClass();
        zzc r0 = new zzc(r3);
        if (zzbf.zzf(this, null, r0) == false) goto L6;
        zzx(this, false);
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzggw
    @CheckForNull
    protected final Throwable zzl() {
        if ((this instanceof zzh) == false) goto L8;
        Object r0 = this.value;
        if ((r0 instanceof zzc) == true) goto L7;
        return null;
    L7:
        return ((zzc) r0).zzb;
    L8:
        return null;
    }

    protected void zzq() {
    }

    final void zzr(@CheckForNull Future r3) {
        if (r3 == null) goto L4;
        boolean r0 = true;
    L6:
        if ((r0 & isCancelled()) == false) goto L9;
        r3.cancel(zzt());
        return;
    L9:
        return;
    L4:
        r0 = false;
        goto L6
    }

    protected final boolean zzs(com.google.common.util.concurrent.m r6) {
        r6.getClass();
        Object r0 = this.value;
        if (r0 != null) goto L23;
        if (r6.isDone() == false) goto L11;
        Object r7 = zze(r6);
        if (zzbf.zzf(this, null, r7) == false) goto L10;
        zzx(this, false);
        return true;
    L10:
        return false;
    L11:
        zzf r1 = new zzf(this, r6);
        if (zzbf.zzf(this, null, r1) == true) goto L26;
        r0 = this.value;
        goto L23
    L26:
        r6.addListener(r1, zzgfh.zza);     // Catch: Throwable -> L15
    L20:
        return true;
    L15:
        th = move-exception;
        zzc r2 = new zzc(th);     // Catch: Throwable -> L18
    L19:
        zzbf.zzf(this, r1, r2);
    L18:
        r2 = zzc.zza;
    L23:
        if ((r0 instanceof zzb) == false) goto L25;
        r6.cancel(((zzb) r0).zzc);
    L25:
        return false;
    }

    protected final boolean zzt() {
        Object r0 = this.value;
        if ((r0 instanceof zzb) == true) goto L5;
        return false;
    L5:
        if (((zzb) r0).zzc == false) goto L10;
        return true;
    L10:
        return false;
    }
}
