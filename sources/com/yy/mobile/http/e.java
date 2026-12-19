package com.yy.mobile.http;

import android.os.Process;
import android.util.Log;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes10.dex */
public class e extends Thread {
    private final BlockingQueue<Request> a;
    private final BlockingQueue<Request> b;
    private volatile boolean c;
    private v d;

    class a implements Runnable {
        final /* synthetic */ Request a;
        final /* synthetic */ e b;

        a(e r1, Request r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            e.a(this.b).put(this.a);     // Catch: InterruptedException -> L4
            return;
        L4:
            e = move-exception;
            Log.e("CacheDispatcher", "Empty Catch on run", e);
        }
    }

    public e(BlockingQueue<Request> r2, BlockingQueue<Request> r3, String r4, v r5) {
        super(com.yy.base.taskexecutor.hook.f.f(r4 + "CacheThread", "\u200bcom.yy.mobile.http.CacheDispatcher"));
        this.c = false;
        this.a = r2;
        this.b = r3;
        this.d = r5;
    }

    static /* synthetic */ BlockingQueue a(e r0) {
        return r0.b;
    }

    private void c() {
        AtomicBoolean r0 = this.d.e();
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (r0.get() == false) goto L13;
        n.f("Cache Wait for pause", new Object[0]);     // Catch: Throwable -> L15
        r0.wait();     // Catch: InterruptedException -> L9 Throwable -> L15
        n.f("Cache Resume pause", new Object[0]);     // Catch: Throwable -> L15
        goto L13
    L9:
        e = move-exception;
        n.c(e, "Cache Wait for pause interrupted", new Object[0]);     // Catch: Throwable -> L15
        return;
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
    }

    public void b() {
        this.c = true;
        interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Process.setThreadPriority(10);
    L26:
        Request r1 = this.a.take();     // Catch: Error -> L19 Exception -> L21 InterruptedException -> L23
        c();     // Catch: Error -> L19 Exception -> L21 InterruptedException -> L23
        goto L24
    L5:
        if (r1.isCanceled() == true) goto L6;
        c.a r2 = r1.N().get(r1.getKey());     // Catch: Error -> L19 Exception -> L21 InterruptedException -> L23
        if (r2 == null) goto L9;
        if (r2.a() == true) goto L13;
        n.f("Cache hit", new Object[0]);     // Catch: Error -> L19 Exception -> L21 InterruptedException -> L23
        r1.m(new x(r2.a, r2.f, r1.Q()));     // Catch: Error -> L19 Exception -> L21 InterruptedException -> L23
        n.f("Cache parsed", new Object[0]);     // Catch: Error -> L19 Exception -> L21 InterruptedException -> L23
        if (r2.b() == false) goto L16;
        n.f("Cache refresh needed", new Object[0]);     // Catch: Error -> L19 Exception -> L21 InterruptedException -> L23
        r1.U(r2);     // Catch: Error -> L19 Exception -> L21 InterruptedException -> L23
        r1.getResponse().d = true;     // Catch: Error -> L19 Exception -> L21 InterruptedException -> L23
        r1.l(new a(this, r1));     // Catch: Error -> L19 Exception -> L21 InterruptedException -> L23
        goto L26
    L16:
        r1.V();     // Catch: Error -> L19 Exception -> L21 InterruptedException -> L23
        goto L26
    L13:
        n.f("Cache expired", new Object[0]);     // Catch: Error -> L19 Exception -> L21 InterruptedException -> L23
        r1.U(r2);     // Catch: Error -> L19 Exception -> L21 InterruptedException -> L23
        BlockingQueue<Request> r3 = this.b;     // Catch: Error -> L19 Exception -> L21 InterruptedException -> L23
    L10:
        r3.put(r1);     // Catch: Error -> L19 Exception -> L21 InterruptedException -> L23
        goto L26
    L9:
        n.f("Cache miss", new Object[0]);     // Catch: Error -> L19 Exception -> L21 InterruptedException -> L23
        r3 = this.b;     // Catch: Error -> L19 Exception -> L21 InterruptedException -> L23
        goto L10
    L6:
        r1.k("Cache discard canceled");     // Catch: Error -> L19 Exception -> L21 InterruptedException -> L23
    L19:
        e = move-exception;
        n.c(e, "Unhandled error " + e.toString(), new Object[0]);
    L21:
        e = move-exception;
        n.c(e, "Uncatch error.", new Object[0]);
    L24:
        if (this.c == false) goto L26;
    }
}
