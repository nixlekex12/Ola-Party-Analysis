package com.android.volley;

import android.annotation.TargetApi;
import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public class g extends Thread {
    private final BlockingQueue<Request<?>> a;
    private final f b;
    private final a c;
    private final j d;
    private volatile boolean f;

    public g(BlockingQueue<Request<?>> r2, f r3, a r4, j r5) {
        super("\u200bcom.android.volley.NetworkDispatcher");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    @TargetApi(14)
    private void a(Request<?> r1) {
        TrafficStats.setThreadStatsTag(r1.getTrafficStatsTag());
    }

    private void b(Request<?> r2, VolleyError r3) {
        VolleyError r4 = r2.parseNetworkError(r3);
        this.d.c(r2, r4);
    }

    private void c() throws InterruptedException {
        d(this.a.take());
    }

    @VisibleForTesting
    void d(Request<?> r9) {
        long r0 = SystemClock.elapsedRealtime();
        r9.sendEvent(3);
        r9.addMarker("network-queue-take");     // Catch: Throwable -> L22 Exception -> L24 VolleyError -> L27
        if (r9.isCanceled() == false) goto L8;
        r9.finish("network-discard-cancelled");     // Catch: Throwable -> L22 Exception -> L24 VolleyError -> L27
        r9.notifyListenerResponseNotUsable();     // Catch: Throwable -> L22 Exception -> L24 VolleyError -> L27
        r9.sendEvent(4);
        return;
    L8:
        a(r9);     // Catch: Throwable -> L22 Exception -> L24 VolleyError -> L27
        h r3 = this.b.a(r9);     // Catch: Throwable -> L22 Exception -> L24 VolleyError -> L27
        r9.addMarker("network-http-complete");     // Catch: Throwable -> L22 Exception -> L24 VolleyError -> L27
        if (r3.e == true) goto L11;
    L15:
        i<?> r4 = r9.parseNetworkResponse(r3);     // Catch: Throwable -> L22 Exception -> L24 VolleyError -> L27
        r9.addMarker("network-parse-complete");     // Catch: Throwable -> L22 Exception -> L24 VolleyError -> L27
        if (r9.shouldCache() == true) goto L18;
    L20:
        r9.markDelivered();     // Catch: Throwable -> L22 Exception -> L24 VolleyError -> L27
        this.d.a(r9, r4);     // Catch: Throwable -> L22 Exception -> L24 VolleyError -> L27
        r9.notifyListenerResponseReceived(r4);     // Catch: Throwable -> L22 Exception -> L24 VolleyError -> L27
    L30:
        r9.sendEvent(4);
        return;
    L18:
        if (r4.b == null) goto L20;
        this.c.b(r9.getCacheKey(), r4.b);     // Catch: Throwable -> L22 Exception -> L24 VolleyError -> L27
        r9.addMarker("network-cache-written");     // Catch: Throwable -> L22 Exception -> L24 VolleyError -> L27
        goto L20
    L11:
        if (r9.hasHadResponseDelivered() == false) goto L15;
        r9.finish("not-modified");     // Catch: Throwable -> L22 Exception -> L24 VolleyError -> L27
        r9.notifyListenerResponseNotUsable();     // Catch: Throwable -> L22 Exception -> L24 VolleyError -> L27
        r9.sendEvent(4);
        return;
    L22:
        th = move-exception;
        r9.sendEvent(4);
        throw th;
    L27:
        e = move-exception;
        e.setNetworkTimeMs(SystemClock.elapsedRealtime() - r0);     // Catch: Throwable -> L22
        b(r9, e);     // Catch: Throwable -> L22
    L26:
        r9.notifyListenerResponseNotUsable();     // Catch: Throwable -> L22
    L24:
        e = move-exception;
        l.d(e, "Unhandled exception %s", new Object[]{e.toString()});     // Catch: Throwable -> L22
        VolleyError r5 = new VolleyError(e);     // Catch: Throwable -> L22
        r5.setNetworkTimeMs(SystemClock.elapsedRealtime() - r0);     // Catch: Throwable -> L22
        this.d.c(r9, r5);     // Catch: Throwable -> L22
        goto L26
    }

    public void e() {
        this.f = true;
        interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Process.setThreadPriority(10);
    L10:
        c();     // Catch: InterruptedException -> L5
    L6:
        if (this.f == true) goto L7;
        l.c("Ignoring spurious interrupt of NetworkDispatcher thread; use quit() to terminate it", new Object[0]);
        goto L10
    L7:
        Thread.currentThread().interrupt();
    }
}
