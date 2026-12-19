package com.bytedance.adsdk.lottie;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.component.sdk.annotation.RestrictTo;
import com.yy.base.taskexecutor.hook.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes.dex */
public class kj<T> {
    public static Executor pvs;
    private final Handler Jd;
    private volatile qh<T> NB;
    private final Set<Wyp<T>> icD;
    private final Set<Wyp<Throwable>> vG;

    private class pvs extends FutureTask<qh<T>> {
        final /* synthetic */ kj pvs;

        pvs(kj r1, Callable<qh<T>> r2) {
            this.pvs = r1;
            super(r2);
        }

        @Override // java.util.concurrent.FutureTask
        protected void done() {
            if (isCancelled() == false) goto L12;
            return;
        L12:
            kj.pvs(this.pvs, get());     // Catch: ExecutionException -> L7 Throwable -> L9
            return;
        L9:
            e = move-exception;
            kj.pvs(this.pvs, new qh(e));
        }
    }

    static {
        pvs = a.b("\u200bcom.bytedance.adsdk.lottie.kj", "com.bytedance.adsdk.lottie.kj#<clinit>");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public kj(Callable<qh<T>> r2) {
        this(r2, false);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    kj(Callable<qh<T>> r3, boolean r4) {
        this.icD = new LinkedHashSet(1);
        this.vG = new LinkedHashSet(1);
        this.Jd = new Handler(Looper.getMainLooper());
        this.NB = null;
        if (r4 == true) goto L11;
        pvs.execute(new pvs(this, r3));
        return;
    L11:
        pvs(r3.call());     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        pvs(new qh(th));
    }

    static /* synthetic */ qh pvs(kj r0) {
        return r0.NB;
    }

    private void pvs() {
        this.Jd.post(new AnonymousClass1(this));
    }

    static /* synthetic */ void pvs(kj r0, qh r1) {
        r0.pvs(r1);
    }

    static /* synthetic */ void pvs(kj r0, Object r1) {
        r0.pvs(r1);
    }

    static /* synthetic */ void pvs(kj r0, Throwable r1) {
        r0.pvs(r1);
    }

    private void pvs(qh<T> r2) {
        if (this.NB != null) goto L7;
        this.NB = r2;
        pvs();
        return;
    L7:
        throw new IllegalStateException("A task may only be set once.");
    }

    private synchronized void pvs(T r3) {
        monitor-enter(this);
        Iterator r0 = new ArrayList(this.icD).iterator();     // Catch: Throwable -> L10
    L5:
        if (r0.hasNext() == false) goto L8;
        ((Wyp) r0.next()).pvs(r3);     // Catch: Throwable -> L10
        goto L5
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    private synchronized void pvs(Throwable r3) {
        monitor-enter(this);
        ArrayList r0 = new ArrayList(this.vG);     // Catch: Throwable -> L14
        if (r0.isEmpty() == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        Iterator r1 = r0.iterator();     // Catch: Throwable -> L14
    L9:
        if (r1.hasNext() == false) goto L12;
        ((Wyp) r1.next()).pvs(r3);     // Catch: Throwable -> L14
        goto L9
    L12:
        monitor-exit(this);
        return;
    L14:
        th = move-exception;
        throw th;
    }

    public synchronized kj<T> Jd(Wyp<Throwable> r2) {
        monitor-enter(this);
        this.vG.remove(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return this;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized kj<T> icD(Wyp<T> r2) {
        monitor-enter(this);
        this.icD.remove(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return this;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized kj<T> pvs(Wyp<T> r3) {
        monitor-enter(this);
        qh<T> r0 = this.NB;     // Catch: Throwable -> L11
        if (r0 != null) goto L6;
    L8:
        this.icD.add(r3);     // Catch: Throwable -> L11
        monitor-exit(this);
        return this;
    L6:
        if (r0.pvs() == null) goto L8;
        r3.pvs(r0.pvs());     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    public synchronized kj<T> vG(Wyp<Throwable> r3) {
        monitor-enter(this);
        qh<T> r0 = this.NB;     // Catch: Throwable -> L11
        if (r0 != null) goto L6;
    L8:
        this.vG.add(r3);     // Catch: Throwable -> L11
        monitor-exit(this);
        return this;
    L6:
        if (r0.icD() == null) goto L8;
        r3.pvs(r0.icD());     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }
}
