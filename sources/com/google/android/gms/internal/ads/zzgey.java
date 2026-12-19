package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzgey extends zzgeh.zzi {
    private static final zzgeu zzbd = null;
    private static final zzggd zzbe = null;
    private volatile int remaining;

    @CheckForNull
    private volatile Set<Throwable> seenExceptions;

    static {
        zzbe = new zzggd(zzgey.class);
        zzgew r0 = null;
        zzgeu r1 = new zzgev(AtomicReferenceFieldUpdater.newUpdater(zzgey.class, Set.class, "seenExceptions"), AtomicIntegerFieldUpdater.newUpdater(zzgey.class, "remaining"));     // Catch: Throwable -> L5
        Throwable r8 = null;
    L7:
        zzbd = r1;
        if (r8 == null) goto L13;
        zzbe.zza().logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFutureState", "<clinit>", "SafeAtomicHelper is broken!", r8);
        return;
    L13:
        return;
    L5:
        th = move-exception;
        r8 = th;
        r1 = new zzgex(r0);
        goto L7
    }

    zzgey(int r1) {
        this.remaining = r1;
    }

    static /* bridge */ /* synthetic */ Set zzB(zzgey r0) {
        return r0.seenExceptions;
    }

    static /* bridge */ /* synthetic */ void zzD(zzgey r0, int r1) {
        r0.remaining = r1;
    }

    static /* bridge */ /* synthetic */ void zzE(zzgey r0, Set r1) {
        r0.seenExceptions = r1;
    }

    static /* bridge */ /* synthetic */ int zzz(zzgey r0) {
        return r0.remaining;
    }

    final int zzA() {
        return zzbd.zza(this);
    }

    final Set zzC() {
        Set<Throwable> r0 = this.seenExceptions;
        if (r0 != null) goto L6;
        Set r1 = Collections.newSetFromMap(new ConcurrentHashMap());
        zze(r1);
        zzbd.zzb(this, null, r1);
        Set<Throwable> r2 = this.seenExceptions;
        Objects.requireNonNull(r2);
        return r2;
    L6:
        return r0;
    }

    final void zzF() {
        this.seenExceptions = null;
    }

    abstract void zze(Set r1);
}
