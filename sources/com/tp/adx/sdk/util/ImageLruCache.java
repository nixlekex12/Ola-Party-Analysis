package com.tp.adx.sdk.util;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ImageLruCache<K, V> {
    public final LinkedHashMap<K, V> a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;

    public ImageLruCache(int r4) {
        if (r4 <= 0) goto L7;
        this.c = r4;
        this.a = new LinkedHashMap(0, 0.75f, true);
        return;
    L7:
        throw new IllegalArgumentException("maxSize <= 0");
    }

    public final int a(K r4, V r5) {
        int r0 = sizeOf(r4, r5);
        if (r0 < 0) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Negative size: " + r4 + ContainerUtils.KEY_VALUE_DELIMITER + r5);
    }

    public final void a(int r6) {
    L2:
        monitor-enter(this);
    L24:
        th = move-exception;
        throw th;
    L4:
        if (this.b < 0) goto L23;
        if (this.a.isEmpty() == false) goto L10;
        if (this.b != 0) goto L23;
    L10:
        if (this.b <= r6) goto L17;
        if (this.a.entrySet().size() <= 0) goto L15;
        Map.Entry<K, V> r0 = this.a.entrySet().iterator().next();     // Catch: Throwable -> L24
    L16:
        if (r0 == null) goto L17;
        K r2 = r0.getKey();     // Catch: Throwable -> L24
        V r1 = r0.getValue();     // Catch: Throwable -> L24
        this.a.remove(r2);     // Catch: Throwable -> L24
        this.b -= a(r2, r1);     // Catch: Throwable -> L24
        this.f++;     // Catch: Throwable -> L24
        monitor-exit(this);     // Catch: Throwable -> L24
        entryRemoved(true, r2, r1, null);
        goto L2
    L15:
        r0 = null;
    L17:
        monitor-exit(this);     // Catch: Throwable -> L24
        return;
    L23:
        throw new IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");     // Catch: Throwable -> L24
    }

    public void clear() {
        LinkedHashMap<K, V> r0 = this.a;
        monitor-enter(r0);
    L36:
        monitor-enter(this);     // Catch: Throwable -> L32
    L29:
        th = move-exception;
        throw th;     // Catch: Throwable -> L32
    L6:
        if (this.b < 0) goto L28;
        if (this.a.isEmpty() == false) goto L12;
        if (this.b != 0) goto L28;
    L12:
        if (this.b == 0) goto L19;
        if (this.a.entrySet().size() <= 0) goto L17;
        Map.Entry<K, V> r1 = this.a.entrySet().iterator().next();     // Catch: Throwable -> L29
    L18:
        if (r1 == null) goto L19;
        K r3 = r1.getKey();     // Catch: Throwable -> L29
        V r2 = r1.getValue();     // Catch: Throwable -> L29
        this.a.remove(r3);     // Catch: Throwable -> L29
        this.b -= a(r3, r2);     // Catch: Throwable -> L29
        this.f++;     // Catch: Throwable -> L29
        monitor-exit(this);     // Catch: Throwable -> L29
        entryRemoved(true, r3, r2, null);     // Catch: Throwable -> L32
        goto L36
    L17:
        r1 = null;
    L19:
        monitor-exit(this);     // Catch: Throwable -> L29
        this.a.clear();     // Catch: Throwable -> L32
        monitor-exit(r0);     // Catch: Throwable -> L32
        return;
    L28:
        throw new IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");     // Catch: Throwable -> L29
    L32:
        th = move-exception;
        throw th;
    }

    public V create(K r1) {
        return null;
    }

    public final synchronized int createCount() {
        monitor-enter(this);
        int r0 = this.e;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public void entryRemoved(boolean r1, K r2, V r3, V r4) {
    }

    public final void evictAll() {
        a(-1);
    }

    public final synchronized int evictionCount() {
        monitor-enter(this);
        int r0 = this.f;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final V get(K r5) {
        if (r5 == null) goto L33;
        monitor-enter(this);
        V r0 = this.a.get(r5);     // Catch: Throwable -> L29
        if (r0 == null) goto L9;
        this.g++;     // Catch: Throwable -> L29
        monitor-exit(this);     // Catch: Throwable -> L29
        return r0;
    L9:
        this.h++;     // Catch: Throwable -> L29
        monitor-exit(this);     // Catch: Throwable -> L29
        V r1 = create(r5);
        if (r1 != null) goto L15;
        return null;
    L15:
        monitor-enter(this);
        this.e++;     // Catch: Throwable -> L26
        V r2 = this.a.put(r5, r1);     // Catch: Throwable -> L26
        if (r2 == null) goto L19;
        this.a.put(r5, r2);     // Catch: Throwable -> L26
    L20:
        monitor-exit(this);     // Catch: Throwable -> L26
        if (r2 == null) goto L24;
        entryRemoved(false, r5, r1, r2);
        return r2;
    L24:
        a(this.c);
        return r1;
    L19:
        this.b += a(r5, r1);     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        throw th;
    L29:
        th = move-exception;
        throw th;
    L33:
        throw new NullPointerException("key == null");
    }

    public final synchronized int hitCount() {
        monitor-enter(this);
        int r0 = this.g;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized int maxSize() {
        monitor-enter(this);
        int r0 = this.c;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized int missCount() {
        monitor-enter(this);
        int r0 = this.h;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final V put(K r3, V r4) {
        if (r3 == null) goto L15;
        if (r4 == null) goto L15;
        monitor-enter(this);
        this.d++;     // Catch: Throwable -> L11
        this.b += a(r3, r4);     // Catch: Throwable -> L11
        V r0 = this.a.put(r3, r4);     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        if (r0 == null) goto L9;
        entryRemoved(false, r3, r0, r4);
    L9:
        a(this.c);
        return r0;
    L11:
        th = move-exception;
        throw th;
    L15:
        throw new NullPointerException("key == null || value == null");
    }

    public final synchronized int putCount() {
        monitor-enter(this);
        int r0 = this.d;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final V remove(K r4) {
        if (r4 == null) goto L15;
        monitor-enter(this);
        V r0 = this.a.remove(r4);     // Catch: Throwable -> L11
        if (r0 == null) goto L7;
        this.b -= a(r4, r0);     // Catch: Throwable -> L11
    L7:
        monitor-exit(this);     // Catch: Throwable -> L11
        if (r0 == null) goto L10;
        entryRemoved(false, r4, r0, null);
    L10:
        return r0;
    L11:
        th = move-exception;
        throw th;
    L15:
        throw new NullPointerException("key == null");
    }

    public void resize(int r2) {
        if (r2 <= 0) goto L12;
        monitor-enter(this);
        this.c = r2;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        a(r2);
        return;
    L8:
        th = move-exception;
        throw th;
    L12:
        throw new IllegalArgumentException("maxSize <= 0");
    }

    public final synchronized int size() {
        monitor-enter(this);
        int r0 = this.b;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public int sizeOf(K r1, V r2) {
        return 1;
    }

    public final synchronized Map<K, V> snapshot() {
        monitor-enter(this);
        LinkedHashMap r0 = new LinkedHashMap(this.a);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized String toString() {
        monitor-enter(this);
        int r0 = this.g;     // Catch: Throwable -> L10
        int r1 = this.h + r0;     // Catch: Throwable -> L10
        if (r1 == 0) goto L6;
        int r2 = (r0 * 100) / r1;     // Catch: Throwable -> L10
    L7:
        String r3 = String.format("LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", new Object[]{Integer.valueOf(this.c), Integer.valueOf(this.g), Integer.valueOf(this.h), Integer.valueOf(r2)});     // Catch: Throwable -> L10
        monitor-exit(this);
        return r3;
    L6:
        r2 = 0;
    L10:
        th = move-exception;
        throw th;
    }
}
