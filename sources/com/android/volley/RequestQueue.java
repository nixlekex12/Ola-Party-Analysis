package com.android.volley;

import android.os.Handler;
import android.os.Looper;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class RequestQueue {
    private final AtomicInteger a;
    private final Set<Request<?>> b;
    private final PriorityBlockingQueue<Request<?>> c;
    private final PriorityBlockingQueue<Request<?>> d;
    private final com.android.volley.a e;
    private final f f;
    private final j g;
    private final g[] h;
    private com.android.volley.b i;
    private final List<b> j;
    private final List<a> k;

    @Retention(RetentionPolicy.SOURCE)
    public @interface RequestEvent {
    }

    public interface a {
        void a(Request<?> r1, int r2);
    }

    @Deprecated
    public interface b<T> {
        void a(Request<T> r1);
    }

    public RequestQueue(com.android.volley.a r2, f r3) {
        this(r2, r3, 4);
    }

    public RequestQueue(com.android.volley.a r4, f r5, int r6) {
        this(r4, r5, r6, new d(new Handler(Looper.getMainLooper())));
    }

    public RequestQueue(com.android.volley.a r2, f r3, int r4, j r5) {
        this.a = new AtomicInteger();
        this.b = new HashSet();
        this.c = new PriorityBlockingQueue();
        this.d = new PriorityBlockingQueue();
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.e = r2;
        this.f = r3;
        this.h = new g[r4];
        this.g = r5;
    }

    public <T> Request<T> a(Request<T> r3) {
        r3.setRequestQueue(this);
        Set<Request<?>> r0 = this.b;
        monitor-enter(r0);
        this.b.add(r3);     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        r3.setSequence(d());
        r3.addMarker("add-to-queue");
        e(r3, 0);
        b(r3);
        return r3;
    L8:
        th = move-exception;
        throw th;
    }

    <T> void b(Request<T> r2) {
        if (r2.shouldCache() == true) goto L5;
        f(r2);
        return;
    L5:
        this.c.add(r2);
    }

    <T> void c(Request<T> r4) {
        Set<Request<?>> r0 = this.b;
        monitor-enter(r0);
        this.b.remove(r4);     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
        List<b> r1 = this.j;
        monitor-enter(r1);
        Iterator<b> r2 = this.j.iterator();     // Catch: Throwable -> L15
    L10:
        if (r2.hasNext() == false) goto L12;
        r2.next().a(r4);     // Catch: Throwable -> L15
        goto L10
    L12:
        monitor-exit(r1);     // Catch: Throwable -> L15
        e(r4, 5);
        return;
    L15:
        th = move-exception;
        throw th;
    L18:
        th = move-exception;
        throw th;
    }

    public int d() {
        return this.a.incrementAndGet();
    }

    void e(Request<?> r4, int r5) {
        List<a> r0 = this.k;
        monitor-enter(r0);
        Iterator<a> r1 = this.k.iterator();     // Catch: Throwable -> L10
    L6:
        if (r1.hasNext() == false) goto L8;
        r1.next().a(r4, r5);     // Catch: Throwable -> L10
        goto L6
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    <T> void f(Request<T> r2) {
        this.d.add(r2);
    }

    public void g() {
        h();
        com.android.volley.b r0 = new com.android.volley.b(this.c, this.d, this.e, this.g);
        this.i = r0;
        com.yy.base.taskexecutor.hook.f.h(r0, "\u200bcom.android.volley.RequestQueue").start();
        int r1 = 0;
    L4:
        if (r1 >= this.h.length) goto L6;
        g r2 = new g(this.d, this.f, this.e, this.g);
        this.h[r1] = r2;
        com.yy.base.taskexecutor.hook.f.h(r2, "\u200bcom.android.volley.RequestQueue").start();
        r1 = r1 + 1;
        goto L4
    }

    public void h() {
        com.android.volley.b r0 = this.i;
        if (r0 == null) goto L5;
        r0.d();
    L5:
        g[] r1 = this.h;
        int r2 = r1.length;
        int r3 = 0;
    L6:
        if (r3 >= r2) goto L11;
        g r4 = r1[r3];
        if (r4 == null) goto L10;
        r4.e();
    L10:
        r3 = r3 + 1;
        goto L6
    }
}
