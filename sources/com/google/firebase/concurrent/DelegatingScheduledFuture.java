package com.google.firebase.concurrent;

import android.annotation.SuppressLint;
import androidx.concurrent.futures.AbstractResolvableFuture;
import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"RestrictedApi"})
class DelegatingScheduledFuture<V> extends AbstractResolvableFuture<V> implements ScheduledFuture<V> {
    private final ScheduledFuture<?> upstreamFuture;

    interface Completer<T> {
        void set(T r1);

        void setException(Throwable r1);
    }

    interface Resolver<T> {
        ScheduledFuture<?> addCompleter(Completer<T> r1);
    }

    DelegatingScheduledFuture(Resolver<V> r2) {
        this.upstreamFuture = r2.addCompleter(new AnonymousClass1(this));
    }

    static /* synthetic */ boolean access$000(DelegatingScheduledFuture r0, Object r1) {
        return r0.set(r1);
    }

    static /* synthetic */ boolean access$100(DelegatingScheduledFuture r0, Throwable r1) {
        return r0.setException(r1);
    }

    @Override // androidx.concurrent.futures.AbstractResolvableFuture
    protected void afterDone() {
        this.upstreamFuture.cancel(wasInterrupted());
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Delayed r1) {
        return compareTo2(r1);
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(Delayed r2) {
        return this.upstreamFuture.compareTo(r2);
    }

    @Override // java.util.concurrent.Delayed
    public long getDelay(TimeUnit r3) {
        return this.upstreamFuture.getDelay(r3);
    }
}
