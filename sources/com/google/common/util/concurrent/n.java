package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public class n<V> extends FutureTask<V> implements m<V> {
    private final e a;

    n(Callable<V> r1) {
        super(r1);
        this.a = new e();
    }

    public static <V> n<V> a(Callable<V> r1) {
        return new n(r1);
    }

    @Override // com.google.common.util.concurrent.m
    public void addListener(Runnable r2, Executor r3) {
        this.a.a(r2, r3);
    }

    @Override // java.util.concurrent.FutureTask
    protected void done() {
        this.a.b();
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
    @CanIgnoreReturnValue
    @ParametricNullness
    public V get(long r6, TimeUnit r8) throws TimeoutException, InterruptedException, ExecutionException {
        long r0 = r8.toNanos(r6);
        if (r0 > 2147483647999999999L) goto L7;
        return (V) super.get(r6, r8);
    L7:
        return (V) super.get(Math.min(r0, 2147483647999999999L), TimeUnit.NANOSECONDS);
    }
}
