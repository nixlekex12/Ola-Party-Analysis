package com.applovin.impl.sdk;

import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class c {
    private final k a;
    private final t b;
    private final Object c;
    private final Map d;
    private final Map e;

    c(k r4) {
        this.a = r4;
        this.b = r4.L();
        this.d = new HashMap();
        this.e = new HashMap();
        this.c = new Object();
        Iterator r5 = com.applovin.impl.h0.a().iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        com.applovin.impl.h0 r0 = (com.applovin.impl.h0) r5.next();
        this.d.put(r0, new v());
        this.e.put(r0, new v());
        goto L4
    }

    private v b(com.applovin.impl.h0 r4) {
        Object r0 = this.c;
        monitor-enter(r0);
        v r1 = (v) this.e.get(r4);     // Catch: Throwable -> L9
        if (r1 != null) goto L7;
        r1 = new v();     // Catch: Throwable -> L9
        this.e.put(r4, r1);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return r1;
    L9:
        th = move-exception;
        throw th;
    }

    private v c(com.applovin.impl.h0 r4) {
        Object r0 = this.c;
        monitor-enter(r0);
        v r1 = b(r4);     // Catch: Throwable -> L11
        if (r1.b() <= 0) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L11
        return r1;
    L8:
        v r5 = d(r4);     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return r5;
    L11:
        th = move-exception;
        throw th;
    }

    private v d(com.applovin.impl.h0 r4) {
        Object r0 = this.c;
        monitor-enter(r0);
        v r1 = (v) this.d.get(r4);     // Catch: Throwable -> L9
        if (r1 != null) goto L7;
        r1 = new v();     // Catch: Throwable -> L9
        this.d.put(r4, r1);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return r1;
    L9:
        th = move-exception;
        throw th;
    }

    public AppLovinAdImpl a(com.applovin.impl.h0 r2) {
        Object r0 = this.c;
        monitor-enter(r0);
        AppLovinAdImpl r3 = c(r2).a();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r3;
    L7:
        th = move-exception;
        throw th;
    }

    void a(AppLovinAdImpl r6) {
        Object r0 = this.c;
        monitor-enter(r0);
        d(r6.getAdZone()).a(r6);     // Catch: Throwable -> L9
        if (t.a() == false) goto L7;
        this.b.a("AdPreloadManager", "Ad enqueued: " + r6);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public void b(AppLovinAdImpl r3) {
        Object r0 = this.c;
        monitor-enter(r0);
        c(r3.getAdZone()).b(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public AppLovinAdImpl e(com.applovin.impl.h0 r5) {
        Object r0 = this.c;
        monitor-enter(r0);
        v r1 = d(r5);     // Catch: Throwable -> L17
        if (r1.b() <= 0) goto L7;
        b(r5).a(r1.a());     // Catch: Throwable -> L17
        com.applovin.impl.sdk.ad.c r2 = new com.applovin.impl.sdk.ad.c(r5, this.a);     // Catch: Throwable -> L17
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L17
        boolean r3 = t.a();
        if (r2 == null) goto L13;
        if (r3 == false) goto L16;
        t r4 = this.b;
        StringBuilder r6 = new StringBuilder();
        String r7 = "Retrieved ad of zone ";
    L15:
        r6.append(r7);
        r6.append(r5);
        r6.append("...");
        r4.a("AdPreloadManager", r6.toString());
    L16:
        return r2;
    L13:
        if (r3 == false) goto L16;
        r4 = this.b;
        r6 = new StringBuilder();
        r7 = "Unable to retrieve ad of zone ";
        goto L15
    L7:
        r2 = null;
    L17:
        th = move-exception;
        throw th;
    }

    public AppLovinAdBase f(com.applovin.impl.h0 r2) {
        Object r0 = this.c;
        monitor-enter(r0);
        AppLovinAdImpl r3 = c(r2).d();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r3;
    L7:
        th = move-exception;
        throw th;
    }
}
