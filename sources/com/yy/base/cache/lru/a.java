package com.yy.base.cache.lru;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes5.dex */
public class a<K, V> {
    private int a;
    private int b;
    private int c;
    private int d;
    private final HashMap<K, b<K, V>> e;
    private b<K, V> f;
    private b<K, V> g;
    private final ReentrantReadWriteLock h;

    /* JADX INFO: renamed from: com.yy.base.cache.lru.a$a, reason: collision with other inner class name */
    public interface InterfaceC0800a<K, V> {
        boolean a(@NonNull K r1, @NonNull V r2);
    }

    public a(int r3, float r4) {
        this.e = new HashMap(100);
        this.f = null;
        this.g = null;
        this.h = new ReentrantReadWriteLock();
        k(r3, r4);
    }

    private boolean b(int r5) {
        b<K, V> r0 = null;
    L4:
        if (this.a <= r5) goto L14;
    L5:
        r0 = this.f.c;
        if (r0.f.get() < 2) goto L13;
        r0.b(1);
        m(r0);
    L9:
        if (this.c <= this.d) goto L5;
        if (l(this.g.c) == true) goto L9;
    L13:
        this.e.remove(r0.a);
        j(r0);
        goto L4
    L14:
        if (r0 != null) goto L24;
        return false;
    L24:
        return true;
    }

    private void e(@NonNull b<K, V> r2, @NonNull b<K, V> r3) {
        r2.d = r3;
        r2.c = r3.c;
        r3.c.d = r2;
        r3.c = r2;
    }

    private void j(@NonNull b<K, V> r3) {
        b<K, V> r0 = r3.d;
        if (r0 != r3) goto L6;
        b<K, V> r1 = null;
        m(null);
    L5:
        l(r1);
    L12:
        int r2 = this.a;
        int r4 = r3.e;
        this.a = r2 - r4;
        if (r3.g == true) goto L16;
        this.c -= r4;
        return;
    L16:
        return;
    L6:
        r0.c = r3.c;
        r3.c.d = r0;
        if (this.f != r3) goto L10;
        m(r3.d);
    L10:
        if (this.g != r3) goto L12;
        r1 = r3.d;
        goto L5
    }

    private boolean l(@Nullable b<K, V> r3) {
        this.g = r3;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (this.f != r3) goto L8;
        return false;
    L8:
        if (r3.g == true) goto L10;
        this.c -= r3.e;
    L10:
        r3.g = true;
        return true;
    }

    private void m(@Nullable b<K, V> r3) {
        if (r3 != null) goto L4;
    L7:
        this.f = r3;
        return;
    L4:
        if (r3.g == false) goto L6;
        this.c += r3.e;
    L6:
        r3.g = false;
        goto L7
    }

    public void a() {
        this.h.writeLock().lock();
        this.e.clear();
        m(null);
        l(null);
        this.a = 0;
        this.c = 0;
        this.h.writeLock().unlock();
    }

    @Nullable
    public V c(@NonNull K r2) {
        this.h.readLock().lock();
        b<K, V> r3 = this.e.get(r2);
        if (r3 == null) goto L5;
        r3.a();
    L5:
        this.h.readLock().unlock();
        if (r3 != null) goto L9;
        return null;
    L9:
        return r3.b;
    }

    protected int d(@NonNull V r1) {
        return 1;
    }

    public final int f() {
        return this.d;
    }

    public final int g() {
        return this.b;
    }

    public boolean h(@NonNull K r6, @NonNull V r7) {
        b<K, V> r0 = new b(r6, r7, d(r7));
        boolean r2 = false;
        if (r0.e <= this.b) goto L5;
        return false;
    L5:
        this.h.writeLock().lock();
        b<K, V> r8 = this.e.put(r6, r0);     // Catch: Throwable -> L40
        if (r8 == null) goto L9;
        int r1 = r8.f.get();     // Catch: Throwable -> L40
        j(r8);     // Catch: Throwable -> L40
        r0.b(r1 + 1);     // Catch: Throwable -> L40
    L9:
        if (r8 != null) goto L11;
        boolean r9 = b(this.b - r0.e);     // Catch: Throwable -> L40
    L12:
        b<K, V> r3 = this.f;     // Catch: Throwable -> L40
        if (r3 == null) goto L18;
        b<K, V> r4 = this.g;     // Catch: Throwable -> L40
        if (r4 == null) goto L18;
        if (r9 == false) goto L18;
        e(r0, r4);     // Catch: Throwable -> L40
        this.g = r0;     // Catch: Throwable -> L40
        r0.g = true;     // Catch: Throwable -> L40
        this.a += r0.e;     // Catch: Throwable -> L40
    L38:
        this.h.writeLock().unlock();
        return true;
    L18:
        if (r3 == null) goto L20;
        e(r0, r3);     // Catch: Throwable -> L40
    L21:
        b<K, V> r10 = this.g;     // Catch: Throwable -> L40
        if (r10 != this.f) goto L24;
        r2 = true;
    L24:
        this.f = r0;     // Catch: Throwable -> L40
        int r5 = this.c;     // Catch: Throwable -> L40
        int r11 = r0.e;     // Catch: Throwable -> L40
        int r12 = r5 + r11;     // Catch: Throwable -> L40
        this.c = r12;     // Catch: Throwable -> L40
        int r13 = this.a + r11;     // Catch: Throwable -> L40
        this.a = r13;     // Catch: Throwable -> L40
        if (r10 != null) goto L31;
        if (r13 <= this.d) goto L38;
        b<K, V> r14 = r0.c;     // Catch: Throwable -> L40
    L29:
        l(r14);     // Catch: Throwable -> L40
        goto L38
    L31:
        if (r12 <= this.d) goto L38;
        if (r2 == true) goto L34;
    L36:
        r14 = r10.c;     // Catch: Throwable -> L40
        goto L29
    L34:
        if (r10.c == r10) goto L36;
        this.c = r12 - r10.e;     // Catch: Throwable -> L40
        r10.g = true;     // Catch: Throwable -> L40
        goto L36
    L20:
        r0.c = r0;     // Catch: Throwable -> L40
        r0.d = r0;     // Catch: Throwable -> L40
        goto L21
    L11:
        r9 = false;
    L40:
        th = move-exception;
        this.h.writeLock().unlock();
        throw th;
    }

    @Nullable
    public final V i(@NonNull K r2) {
        this.h.writeLock().lock();
        b<K, V> r3 = this.e.remove(r2);     // Catch: Throwable -> L14
        if (r3 == null) goto L8;
        r3.b(-1);     // Catch: Throwable -> L14
        if (r3.c == null) goto L8;
        j(r3);     // Catch: Throwable -> L14
    L8:
        this.h.writeLock().unlock();
        if (r3 != null) goto L13;
        return null;
    L13:
        return r3.b;
    L14:
        th = move-exception;
        this.h.writeLock().unlock();
        throw th;
    }

    public void k(int r2, float r3) {
        if (r2 < 2) goto L18;
        if (r3 < 0.0f) goto L18;
        if (r3 >= 1.0f) goto L18;
        this.h.writeLock().lock();
        this.b = r2;     // Catch: Throwable -> L14
        this.d = Math.min(r2 - 1, Math.max(1, (int) (r2 * r3)));     // Catch: Throwable -> L14
        int r4 = this.a;     // Catch: Throwable -> L14
        int r5 = this.b;     // Catch: Throwable -> L14
        if (r4 <= r5) goto L12;
        b(r5);     // Catch: Throwable -> L14
    L12:
        this.h.writeLock().unlock();
        return;
    L14:
        th = move-exception;
        this.h.writeLock().unlock();
        throw th;
    L18:
        throw new RuntimeException("HotEndLruCache size parameters error");
    }

    public final int n() {
        return this.a;
    }

    public int o(int r5, @NonNull InterfaceC0800a<K, V> r6) {
        this.h.writeLock().lock();
        b<K, V> r0 = this.f;     // Catch: Throwable -> L25
        int r1 = 0;
        if (r0 != null) goto L8;
    L6:
        this.h.writeLock().unlock();
        return 0;
    L8:
        b<K, V> r2 = r0.c;     // Catch: Throwable -> L25
        if (r2 == null) goto L6;
    L11:
        if (r1 >= r5) goto L23;
        if (r6.a(r2.a, r2.b) == true) goto L19;
        r2.b(1);     // Catch: Throwable -> L25
        m(r2);     // Catch: Throwable -> L25
    L16:
        if (this.c <= this.d) goto L19;
        if (l(this.g.c) == true) goto L16;
    L19:
        b<K, V> r3 = r2.c;     // Catch: Throwable -> L25
        if (r3 == r2) goto L23;
        r1 = r1 + 1;
        r2 = r3;
    L23:
        this.h.writeLock().unlock();
        return r1;
    L25:
        th = move-exception;
        this.h.writeLock().unlock();
        throw th;
    }

    public boolean p(int r2) {
        this.h.writeLock().lock();
        boolean r3 = b(r2);     // Catch: Throwable -> L6
        this.h.writeLock().unlock();
        return r3;
    L6:
        th = move-exception;
        this.h.writeLock().unlock();
        throw th;
    }

    public String toString() {
        return "HotEndLruCache{mCurSize=" + this.a + ", mMaxSize=" + this.b + ", mHotSize=" + this.c + ", mMaxHotSize=" + this.d + ", mHotHead=" + this.f + ", mColdHead=" + this.g + '}';
    }
}
