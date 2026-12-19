package com.applovin.impl.sdk;

import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
class v {
    private final Queue a;
    private final Object b;

    v() {
        this.a = new LinkedList();
        this.b = new Object();
    }

    AppLovinAdImpl a() {
        Object r0 = this.b;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (c() == true) goto L7;
        AppLovinAdImpl r1 = (AppLovinAdImpl) this.a.poll();     // Catch: Throwable -> L10
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    L7:
        r1 = null;
        goto L8
    }

    void a(AppLovinAdImpl r4) {
        Object r0 = this.b;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (b() > 25) goto L7;
        this.a.offer(r4);     // Catch: Throwable -> L10
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L7:
        t.h("AppLovinSdk", "Maximum queue capacity reached - discarding ad...");     // Catch: Throwable -> L10
        goto L8
    }

    int b() {
        Object r0 = this.b;
        monitor-enter(r0);
        int r1 = this.a.size();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    void b(AppLovinAdImpl r3) {
        Object r0 = this.b;
        monitor-enter(r0);
        this.a.remove(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    boolean c() {
        Object r0 = this.b;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (b() != 0) goto L7;
        boolean r1 = true;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    L7:
        r1 = false;
        goto L8
    }

    AppLovinAdImpl d() {
        Object r0 = this.b;
        monitor-enter(r0);
        AppLovinAdImpl r1 = (AppLovinAdImpl) this.a.peek();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }
}
