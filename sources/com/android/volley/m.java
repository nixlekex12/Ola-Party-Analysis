package com.android.volley;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: classes.dex */
class m implements Request.b {
    private final Map<String, List<Request<?>>> a;
    private final j b;

    @Nullable
    private final RequestQueue c;

    @Nullable
    private final b d;

    @Nullable
    private final BlockingQueue<Request<?>> e;

    m(@NonNull b r2, @NonNull BlockingQueue<Request<?>> r3, j r4) {
        this.a = new HashMap();
        this.c = null;
        this.b = r4;
        this.d = r2;
        this.e = r3;
    }

    @Override // com.android.volley.Request.b
    public synchronized void a(Request<?> r7) {
        monitor-enter(this);
        String r8 = r7.getCacheKey();     // Catch: Throwable -> L23
        List<Request<?>> r0 = this.a.remove(r8);     // Catch: Throwable -> L23
        if (r0 != null) goto L6;
    L21:
        monitor-exit(this);
        return;
    L6:
        if (r0.isEmpty() == true) goto L21;
        if (l.b == false) goto L10;
        l.e("%d waiting requests for cacheKey=%s; resend to network", new Object[]{Integer.valueOf(r0.size()), r8});     // Catch: Throwable -> L23
    L10:
        Request<?> r1 = r0.remove(0);     // Catch: Throwable -> L23
        this.a.put(r8, r0);     // Catch: Throwable -> L23
        r1.setNetworkRequestCompleteListener(this);     // Catch: Throwable -> L23
        RequestQueue r9 = this.c;     // Catch: Throwable -> L23
        if (r9 == null) goto L14;
        r9.f(r1);     // Catch: Throwable -> L23
        goto L21
    L14:
        if (this.d == null) goto L21;
        BlockingQueue<Request<?>> r10 = this.e;     // Catch: Throwable -> L23
        if (r10 == null) goto L21;
        r10.put(r1);     // Catch: InterruptedException -> L19 Throwable -> L23
    L19:
        e = move-exception;
        l.c("Couldn't add request to queue. %s", new Object[]{e.toString()});     // Catch: Throwable -> L23
        Thread.currentThread().interrupt();     // Catch: Throwable -> L23
        this.d.d();     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        throw th;
    }

    @Override // com.android.volley.Request.b
    public void b(Request<?> r6, i<?> r7) {
        a.C0104a r0 = r7.b;
        if (r0 != null) goto L5;
    L23:
        a(r6);
        return;
    L5:
        if (r0.a() == true) goto L23;
        String r8 = r6.getCacheKey();
        monitor-enter(this);
        List<Request<?>> r1 = this.a.remove(r8);     // Catch: Throwable -> L20
        monitor-exit(this);     // Catch: Throwable -> L20
        if (r1 != null) goto L13;
        return;
    L13:
        if (l.b == false) goto L15;
        l.e("Releasing %d waiting requests for cacheKey=%s.", new Object[]{Integer.valueOf(r1.size()), r8});
    L15:
        Iterator<Request<?>> r9 = r1.iterator();
    L17:
        if (r9.hasNext() == false) goto L28;
        this.b.a(r9.next(), r7);
        goto L17
    L28:
        return;
    L20:
        th = move-exception;
        throw th;
    }

    synchronized boolean c(Request<?> r6) {
        monitor-enter(this);
        String r0 = r6.getCacheKey();     // Catch: Throwable -> L18
        if (this.a.containsKey(r0) == false) goto L13;
        List<Request<?>> r1 = this.a.get(r0);     // Catch: Throwable -> L18
        if (r1 != null) goto L8;
        r1 = new ArrayList();     // Catch: Throwable -> L18
    L8:
        r6.addMarker("waiting-for-response");     // Catch: Throwable -> L18
        r1.add(r6);     // Catch: Throwable -> L18
        this.a.put(r0, r1);     // Catch: Throwable -> L18
        if (l.b == false) goto L11;
        l.b("Request for cacheKey=%s is in flight, putting on hold.", new Object[]{r0});     // Catch: Throwable -> L18
    L11:
        monitor-exit(this);
        return true;
    L13:
        this.a.put(r0, null);     // Catch: Throwable -> L18
        r6.setNetworkRequestCompleteListener(this);     // Catch: Throwable -> L18
        if (l.b == false) goto L16;
        l.b("new request, sending to network %s", new Object[]{r0});     // Catch: Throwable -> L18
    L16:
        monitor-exit(this);
        return false;
    L18:
        th = move-exception;
        throw th;
    }
}
