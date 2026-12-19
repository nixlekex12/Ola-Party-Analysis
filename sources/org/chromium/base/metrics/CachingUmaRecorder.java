package org.chromium.base.metrics;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes10.dex */
final class CachingUmaRecorder implements b {
    private final ReentrantReadWriteLock a;

    @GuardedBy
    private Map<String, Histogram> b;
    private AtomicInteger c;

    @GuardedBy
    private List<Object> d;

    @Nullable
    @GuardedBy
    private b e;

    @VisibleForTesting
    static class Histogram {
        private final int a;
        private final String b;
        private final int c;
        private final int d;
        private final int e;

        @GuardedBy
        private final List<Integer> f;

        @Retention(RetentionPolicy.SOURCE)
        @interface Type {
        }

        static {
        }

        Histogram(int r1, String r2, int r3, int r4, int r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = new ArrayList(1);
        }

        synchronized boolean a(int r1, String r2, int r3, int r4, int r5, int r6) {
            monitor-enter(this);
        L11:
            th = move-exception;
            throw th;
        L5:
            if (this.f.size() < 256) goto L9;
            boolean r7 = false;
        L7:
            monitor-exit(this);
            return r7;
        L9:
            this.f.add(Integer.valueOf(r3));     // Catch: Throwable -> L11
            r7 = true;
            goto L7
        }
    }

    static {
    }

    CachingUmaRecorder() {
        this.a = new ReentrantReadWriteLock(false);
        this.b = new HashMap();
        this.c = new AtomicInteger();
        this.d = new ArrayList();
    }

    @GuardedBy
    private void e(int r9, String r10, int r11, int r12, int r13, int r14) {
        Histogram r0 = this.b.get(r10);
        if (r0 != null) goto L10;
        if (this.b.size() < 256) goto L8;
        this.c.incrementAndGet();
        return;
    L8:
        Histogram r7 = new Histogram(r9, r10, r12, r13, r14);
        this.b.put(r10, r7);
        r0 = r7;
    L10:
        if (r0.a(r9, r10, r11, r12, r13, r14) == true) goto L13;
        this.c.incrementAndGet();
        return;
    }

    private void f(int r2, String r3, int r4, int r5, int r6, int r7) {
        if (h(r2, r3, r4, r5, r6, r7) == false) goto L5;
        return;
    L5:
        this.a.writeLock().lock();
    L19:
        th = move-exception;
        this.a.writeLock().unlock();
        throw th;
    L7:
        if (this.e != null) goto L11;
        e(r2, r3, r4, r5, r6, r7);     // Catch: Throwable -> L19
        this.a.writeLock().unlock();
        return;
    L11:
        this.a.readLock().lock();     // Catch: Throwable -> L19
        this.a.writeLock().unlock();
        g(r2, r3, r4, r5, r6, r7);     // Catch: Throwable -> L16
        this.a.readLock().unlock();
        return;
    L16:
        th = move-exception;
        this.a.readLock().unlock();
        throw th;
    }

    @GuardedBy
    private void g(int r8, String r9, int r10, int r11, int r12, int r13) {
        boolean r0 = true;
        if (r8 != 1) goto L5;
        b r14 = this.e;
        if (r10 != 0) goto L19;
        r0 = false;
    L19:
        r14.c(r9, r0);
        return;
    L5:
        if (r8 != 2) goto L7;
        this.e.d(r9, r10, r11, r12, r13);
        return;
    L7:
        if (r8 != 3) goto L9;
        this.e.a(r9, r10, r11, r12, r13);
        return;
    L9:
        if (r8 != 4) goto L12;
        this.e.b(r9, r10);
        return;
    L12:
        throw new UnsupportedOperationException("Unknown histogram type " + r8);
    }

    private boolean h(int r10, String r11, int r12, int r13, int r14, int r15) {
        this.a.readLock().lock();
    L17:
        th = move-exception;
        this.a.readLock().unlock();
        throw th;
    L4:
        if (this.e == null) goto L8;
        g(r10, r11, r12, r13, r14, r15);     // Catch: Throwable -> L17
    L6:
        this.a.readLock().unlock();
        return true;
    L8:
        Histogram r2 = this.b.get(r11);     // Catch: Throwable -> L17
        if (r2 != null) goto L14;
        this.a.readLock().unlock();
        return false;
    L14:
        if (r2.a(r10, r11, r12, r13, r14, r15) == true) goto L6;
        this.c.incrementAndGet();     // Catch: Throwable -> L17
        goto L6
    }

    @Override // org.chromium.base.metrics.b
    public void a(String r8, int r9, int r10, int r11, int r12) {
        f(3, r8, r9, r10, r11, r12);
    }

    @Override // org.chromium.base.metrics.b
    public void b(String r8, int r9) {
        f(4, r8, r9, 0, 0, 0);
    }

    @Override // org.chromium.base.metrics.b
    public void c(String r8, boolean r9) {
        f(1, r8, r9 ? 1 : 0, 0, 0, 0);
    }

    @Override // org.chromium.base.metrics.b
    public void d(String r8, int r9, int r10, int r11, int r12) {
        f(2, r8, r9, r10, r11, r12);
    }
}
