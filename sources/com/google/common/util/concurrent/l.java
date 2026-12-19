package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
class l<V> implements m<V> {
    static final m<?> b = null;
    private static final Logger c = null;

    @ParametricNullness
    private final V a;

    static final class a<V> extends AbstractFuture.i<V> {
        a(Throwable r1) {
            C(r1);
        }
    }

    static {
        b = new l(null);
        c = Logger.getLogger(l.class.getName());
    }

    l(@ParametricNullness V r1) {
        this.a = r1;
    }

    @Override // com.google.common.util.concurrent.m
    public void addListener(Runnable r6, Executor r7) {
        com.google.common.base.o.q(r6, "Runnable was null.");
        com.google.common.base.o.q(r7, "Executor was null.");
        r7.execute(r6);     // Catch: RuntimeException -> L5
        return;
    L5:
        e = move-exception;
        Logger r1 = c;
        Level r2 = Level.SEVERE;
        String r8 = String.valueOf(r6);
        String r9 = String.valueOf(r7);
        StringBuilder r4 = new StringBuilder((r8.length() + 57) + r9.length());
        r4.append("RuntimeException while executing runnable ");
        r4.append(r8);
        r4.append(" with executor ");
        r4.append(r9);
        r1.log(r2, r4.toString(), e);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean r1) {
        return false;
    }

    @Override // java.util.concurrent.Future
    @ParametricNullness
    public V get() {
        return this.a;
    }

    @Override // java.util.concurrent.Future
    @ParametricNullness
    public V get(long r1, TimeUnit r3) throws ExecutionException {
        com.google.common.base.o.p(r3);
        return get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return true;
    }

    public String toString() {
        String r0 = super.toString();
        String r1 = String.valueOf(this.a);
        StringBuilder r3 = new StringBuilder((String.valueOf(r0).length() + 27) + r1.length());
        r3.append(r0);
        r3.append("[status=SUCCESS, result=[");
        r3.append(r1);
        r3.append("]]");
        return r3.toString();
    }
}
