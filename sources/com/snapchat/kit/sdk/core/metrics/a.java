package com.snapchat.kit.sdk.core.metrics;

import androidx.annotation.AnyThread;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class a<T> implements MetricQueue<T> {
    private final MetricPublisher<T> a;
    private final ScheduledExecutorService b;
    private final b c;
    private final LinkedHashSet<c<T>> d;
    private final LinkedHashSet<c<T>> e;
    private final AtomicReference<Future<?>> f;
    private final int g;

    @VisibleForTesting
    private final Runnable h;

    a(MetricPublisher<T> r2, ScheduledExecutorService r3, b r4, int r5) {
        this.d = new LinkedHashSet();
        this.e = new LinkedHashSet();
        this.f = new AtomicReference();
        this.h = new AnonymousClass1(this);
        this.a = r2;
        this.b = r3;
        this.g = r5;
        this.c = r4;
    }

    static /* synthetic */ MetricPublisher a(a r0) {
        return r0.a;
    }

    @VisibleForTesting
    static <T> List<T> a(Collection<c<T>> r2) {
        ArrayList r0 = new ArrayList(r2.size());
        Iterator<c<T>> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r0.add(r3.next().c());
        goto L4
    L6:
        return r0;
    }

    static /* synthetic */ LinkedHashSet b(a r0) {
        return r0.d;
    }

    static /* synthetic */ Runnable c(a r0) {
        return r0.h;
    }

    static /* synthetic */ ScheduledExecutorService d(a r0) {
        return r0.b;
    }

    @WorkerThread
    private void d() {
        ArrayList r0 = new ArrayList(this.d);
        r0.addAll(this.e);
        this.a.persistMetrics(r0);
    }

    static /* synthetic */ AtomicReference e(a r0) {
        return r0.f;
    }

    static /* synthetic */ void f(a r0) {
        r0.d();
    }

    static /* synthetic */ int g(a r0) {
        return r0.g;
    }

    static /* synthetic */ LinkedHashSet h(a r0) {
        return r0.e;
    }

    @AnyThread
    public void a() {
        this.b.execute(new AnonymousClass2(this));
        this.c.a(this);
    }

    @VisibleForTesting
    @WorkerThread
    void b() {
        Future<?> r0 = this.f.getAndSet(null);
        if (r0 == null) goto L6;
        r0.cancel(false);
    L6:
        if (this.d.isEmpty() == false) goto L8;
        return;
    L8:
        final ArrayList r1 = new ArrayList(this.d);
        this.d.clear();
        this.e.addAll(r1);
        this.a.publishMetrics(a(r1), new AnonymousClass4(this, r1));
    }

    Runnable c() {
        return this.h;
    }

    @Override // com.snapchat.kit.sdk.core.metrics.MetricQueue
    @AnyThread
    public void push(final T r3) {
        this.b.execute(new AnonymousClass3(this, r3));
    }
}
