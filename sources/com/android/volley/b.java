package com.android.volley;

import android.os.Process;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public class b extends Thread {
    private static final boolean h = false;
    private final BlockingQueue<Request<?>> a;
    private final BlockingQueue<Request<?>> b;
    private final com.android.volley.a c;
    private final j d;
    private volatile boolean f;
    private final m g;

    class a implements Runnable {
        final /* synthetic */ Request a;
        final /* synthetic */ b b;

        a(b r1, Request r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.a(this.b).put(this.a);     // Catch: InterruptedException -> L4
            return;
        L4:
            Thread.currentThread().interrupt();
        }
    }

    static {
        h = l.b;
    }

    public b(BlockingQueue<Request<?>> r2, BlockingQueue<Request<?>> r3, com.android.volley.a r4, j r5) {
        super("\u200bcom.android.volley.CacheDispatcher");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.g = new m(this, r3, r5);
    }

    static /* synthetic */ BlockingQueue a(b r0) {
        return r0.b;
    }

    private void b() throws InterruptedException {
        c(this.a.take());
    }

    @VisibleForTesting
    void c(Request<?> r9) throws InterruptedException {
        r9.addMarker("cache-queue-take");
        r9.sendEvent(1);
    L40:
        th = move-exception;
        r9.sendEvent(2);
        throw th;
    L4:
        if (r9.isCanceled() == false) goto L8;
        r9.finish("cache-discard-canceled");     // Catch: Throwable -> L40
        r9.sendEvent(2);
        return;
    L8:
        com.android.volley.a.C0104a r2 = this.c.get(r9.getCacheKey());     // Catch: Throwable -> L40
        if (r2 != null) goto L15;
        r9.addMarker("cache-miss");     // Catch: Throwable -> L40
        if (this.g.c(r9) == true) goto L13;
        this.b.put(r9);     // Catch: Throwable -> L40
    L13:
        r9.sendEvent(2);
        return;
    L15:
        long r3 = System.currentTimeMillis();     // Catch: Throwable -> L40
        if (r2.b(r3) == false) goto L22;
        r9.addMarker("cache-hit-expired");     // Catch: Throwable -> L40
        r9.setCacheEntry(r2);     // Catch: Throwable -> L40
        if (this.g.c(r9) == true) goto L20;
        this.b.put(r9);     // Catch: Throwable -> L40
    L20:
        r9.sendEvent(2);
        return;
    L22:
        r9.addMarker("cache-hit");     // Catch: Throwable -> L40
        i<?> r5 = r9.parseNetworkResponse(new h(r2.a, r2.g));     // Catch: Throwable -> L40
        r9.addMarker("cache-hit-parsed");     // Catch: Throwable -> L40
        if (r5.b() == true) goto L30;
        r9.addMarker("cache-parsing-failed");     // Catch: Throwable -> L40
        this.c.a(r9.getCacheKey(), true);     // Catch: Throwable -> L40
        r9.setCacheEntry(null);     // Catch: Throwable -> L40
        if (this.g.c(r9) == true) goto L27;
        this.b.put(r9);     // Catch: Throwable -> L40
    L27:
        r9.sendEvent(2);
        return;
    L30:
        if (r2.c(r3) == true) goto L33;
        j r0 = this.d;     // Catch: Throwable -> L40
    L32:
        r0.a(r9, r5);     // Catch: Throwable -> L40
    L38:
        r9.sendEvent(2);
        return;
    L33:
        r9.addMarker("cache-hit-refresh-needed");     // Catch: Throwable -> L40
        r9.setCacheEntry(r2);     // Catch: Throwable -> L40
        r5.d = true;     // Catch: Throwable -> L40
        if (this.g.c(r9) == true) goto L36;
        this.d.b(r9, r5, new a(this, r9));     // Catch: Throwable -> L40
        goto L38
    L36:
        r0 = this.d;     // Catch: Throwable -> L40
        goto L32
    }

    public void d() {
        this.f = true;
        interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        if (h == false) goto L5;
        l.e("start new dispatcher", new Object[0]);
    L5:
        Process.setThreadPriority(10);
        this.c.initialize();
    L13:
        b();     // Catch: InterruptedException -> L8
    L9:
        if (this.f == true) goto L10;
        l.c("Ignoring spurious interrupt of CacheDispatcher thread; use quit() to terminate it", new Object[0]);
        goto L13
    L10:
        Thread.currentThread().interrupt();
    }
}
