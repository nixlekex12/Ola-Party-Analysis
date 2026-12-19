package com.yy.hago.cronet;

import androidx.annotation.Nullable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public final class g {

    @Deprecated
    private int a;

    @Nullable
    private Runnable b;

    @Deprecated
    private int c;

    @Nullable
    private ExecutorService d;
    private final Deque<c> e;
    private final Deque<e> f;

    public g() {
        this.a = 64;
        this.c = 5;
        this.e = new ArrayDeque();
        this.f = new ArrayDeque();
    }

    public g(ExecutorService r2) {
        this.a = 64;
        this.c = 5;
        this.e = new ArrayDeque();
        this.f = new ArrayDeque();
        this.d = r2;
    }

    public static /* synthetic */ Thread a(Runnable r0) {
        return k(r0);
    }

    private <T> void h(Deque<T> r1, T r2) {
        monitor-enter(this);
    L17:
        th = move-exception;
        throw th;
    L4:
        if (r1.remove(r2) == true) goto L7;
        monitor-exit(this);     // Catch: Throwable -> L17
        return;
    L7:
        Runnable r3 = this.b;     // Catch: Throwable -> L17
        monitor-exit(this);     // Catch: Throwable -> L17
        if (p() <= 0) goto L12;
        boolean r4 = true;
    L13:
        if (r4 == true) goto L21;
        if (r3 == null) goto L22;
        r3.run();
        return;
    L22:
        return;
    L21:
        return;
    L12:
        r4 = false;
        goto L13
    }

    private static /* synthetic */ Thread k(Runnable r4) {
        com.yy.base.taskexecutor.hook.f r0 = new com.yy.base.taskexecutor.hook.f(r4, "Cronet Dispatcher", "\u200bcom.yy.hago.cronet.Dispatcher", "com.yy.hago.cronet.Dispatcher#lambda$executorService$0");
        r0.setDaemon(false);
        return r0;
    }

    private void l(c r2) {
        monitor-enter(this);
        this.e.add(r2);     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        r2.a(e());
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public synchronized void b() {
        monitor-enter(this);
        Iterator<c> r0 = this.e.iterator();     // Catch: Throwable -> L14
    L5:
        if (r0.hasNext() == false) goto L7;
        r0.next().b().cancel();     // Catch: Throwable -> L14
        goto L5
    L7:
        Iterator<e> r1 = this.f.iterator();     // Catch: Throwable -> L14
    L8:
        if (r1.hasNext() == false) goto L12;
        r1.next().cancel();     // Catch: Throwable -> L14
        goto L8
    L12:
        monitor-exit(this);
        return;
    L14:
        th = move-exception;
        throw th;
    }

    void c(c r1) {
        l(r1);
    }

    synchronized void d(e r2) {
        monitor-enter(this);
        this.f.add(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized ExecutorService e() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.d != null) goto L6;
        this.d = new com.yy.base.taskexecutor.hook.g(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), new f(), "\u200bcom.yy.hago.cronet.Dispatcher", "com.yy.hago.cronet.Dispatcher#executorService");     // Catch: Throwable -> L9
    L6:
        ExecutorService r0 = this.d;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    void f(c r2) {
        h(this.e, r2);
    }

    void g(e r2) {
        h(this.f, r2);
    }

    @Deprecated
    public synchronized int i() {
        monitor-enter(this);
        int r0 = this.a;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Deprecated
    public synchronized int j() {
        monitor-enter(this);
        int r0 = this.c;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Deprecated
    public synchronized List<a> m() {
        monitor-enter(this);
        List<a> r0 = Collections.emptyList();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Deprecated
    public synchronized int n() {
        monitor-enter(this);
        monitor-exit(this);
        return 0;
    }

    public synchronized List<a> o() {
        monitor-enter(this);
        ArrayList r0 = new ArrayList(this.f);     // Catch: Throwable -> L10
        Iterator<c> r1 = this.e.iterator();     // Catch: Throwable -> L10
    L5:
        if (r1.hasNext() == false) goto L7;
        r0.add(r1.next().b());     // Catch: Throwable -> L10
        goto L5
    L7:
        List<a> r2 = Collections.unmodifiableList(r0);     // Catch: Throwable -> L10
        monitor-exit(this);
        return r2;
    L10:
        th = move-exception;
        throw th;
    }

    public synchronized int p() {
        monitor-enter(this);
        int r0 = this.e.size() + this.f.size();
        monitor-exit(this);
        return r0;
    L7:
        th = move-exception;
        throw th;
    }

    @Deprecated
    public void q(int r1) {
    }

    @Deprecated
    public void r(int r1) {
    }
}
