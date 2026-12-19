package com.yy.base.event.core;

import androidx.annotation.NonNull;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    private final transient HashMap<a, h> mConnections;
    private final transient Object mLock;

    public c() {
        this.mLock = new Object();
        this.mConnections = new HashMap();
    }

    public void addBinding(@NonNull a r4, @NonNull g r5) {
        Object r0 = this.mLock;
        monitor-enter(r0);
        h r1 = this.mConnections.get(r4);     // Catch: Throwable -> L10
        if (r1 != null) goto L7;
        r1 = buildEventReceiverList(r4);     // Catch: Throwable -> L10
        this.mConnections.put(r4, r1);     // Catch: Throwable -> L10
    L7:
        r1.a(r5);     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    protected h buildEventReceiverList(a r2) {
        return new h(r2);
    }

    public boolean hasConnections() {
        Object r0 = this.mLock;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.mConnections.isEmpty() == true) goto L7;
        boolean r1 = true;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    L7:
        r1 = false;
        goto L8
    }

    public void notifyEvent(@NonNull d r5) {
        a r0 = r5.c();
        Object r1 = this.mLock;
        monitor-enter(r1);
        h r2 = this.mConnections.get(r0);     // Catch: Throwable -> L22
        monitor-exit(r1);     // Catch: Throwable -> L22
        if (r2 == null) goto L10;
        r2.c(r5);
        return;
    L10:
        if (r0.c() == true) goto L12;
        return;
    L12:
        Object r3 = this.mLock;
        monitor-enter(r3);
    L19:
        th = move-exception;
        throw th;
    L15:
        if (this.mConnections.get(r0) != null) goto L17;
        h r4 = buildEventReceiverList(r0);     // Catch: Throwable -> L19
        this.mConnections.put(r0, r4);     // Catch: Throwable -> L19
        r4.c(r5);     // Catch: Throwable -> L19
    L17:
        monitor-exit(r3);     // Catch: Throwable -> L19
        return;
    L22:
        th = move-exception;
        throw th;
    }

    public void removeBinding(@NonNull a r3, @NonNull g r4) {
        Object r0 = this.mLock;
        monitor-enter(r0);
        h r1 = this.mConnections.get(r3);     // Catch: Throwable -> L24
        monitor-exit(r0);     // Catch: Throwable -> L24
        if (r1 != null) goto L8;
        return;
    L8:
        r1.g(r4);
        if (r3.c() == false) goto L11;
        return;
    L11:
        if (r1.i() > 0) goto L31;
        Object r5 = this.mLock;
        monitor-enter(r5);
        h r6 = this.mConnections.get(r3);     // Catch: Throwable -> L20
        if (r6 == null) goto L18;
        r6.e(this.mConnections);     // Catch: Throwable -> L20
    L18:
        monitor-exit(r5);     // Catch: Throwable -> L20
        return;
    L20:
        th = move-exception;
        throw th;
    L31:
        return;
    L24:
        th = move-exception;
        throw th;
    }
}
