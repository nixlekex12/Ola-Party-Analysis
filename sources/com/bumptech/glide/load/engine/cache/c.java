package com.bumptech.glide.load.engine.cache;

import com.bumptech.glide.util.l;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
final class c {
    private final Map<String, a> a;
    private final b b;

    private static class a {
        final Lock a;
        int b;

        a() {
            this.a = new ReentrantLock();
        }
    }

    private static class b {
        private final Queue<a> a;

        b() {
            this.a = new ArrayDeque();
        }

        a a() {
            Queue<a> r0 = this.a;
            monitor-enter(r0);
            a r1 = this.a.poll();     // Catch: Throwable -> L9
            monitor-exit(r0);     // Catch: Throwable -> L9
            if (r1 == null) goto L8;
            return r1;
        L8:
            return new a();
        L9:
            th = move-exception;
            throw th;
        }

        void b(a r4) {
            Queue<a> r0 = this.a;
            monitor-enter(r0);
        L9:
            th = move-exception;
            throw th;
        L5:
            if (this.a.size() >= 10) goto L7;
            this.a.offer(r4);     // Catch: Throwable -> L9
        L7:
            monitor-exit(r0);     // Catch: Throwable -> L9
        }
    }

    c() {
        this.a = new HashMap();
        this.b = new b();
    }

    void a(String r3) {
        monitor-enter(this);
        a r0 = this.a.get(r3);     // Catch: Throwable -> L10
        if (r0 != null) goto L6;
        r0 = this.b.a();     // Catch: Throwable -> L10
        this.a.put(r3, r0);     // Catch: Throwable -> L10
    L6:
        r0.b++;     // Catch: Throwable -> L10
        monitor-exit(this);     // Catch: Throwable -> L10
        r0.a.lock();
        return;
    L10:
        th = move-exception;
        throw th;
    }

    void b(String r6) {
        monitor-enter(this);
        a r0 = (a) l.d(this.a.get(r6));     // Catch: Throwable -> L17
        int r1 = r0.b;     // Catch: Throwable -> L17
        if (r1 < 1) goto L16;
        int r2 = r1 - 1;     // Catch: Throwable -> L17
        r0.b = r2;     // Catch: Throwable -> L17
        if (r2 != 0) goto L12;
        a r3 = this.a.remove(r6);     // Catch: Throwable -> L17
        if (r3.equals(r0) == false) goto L11;
        this.b.b(r3);     // Catch: Throwable -> L17
        goto L12
    L11:
        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + r0 + ", but actually removed: " + r3 + ", safeKey: " + r6);     // Catch: Throwable -> L17
    L12:
        monitor-exit(this);     // Catch: Throwable -> L17
        r0.a.unlock();
        return;
    L16:
        throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + r6 + ", interestedThreads: " + r0.b);     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    }
}
