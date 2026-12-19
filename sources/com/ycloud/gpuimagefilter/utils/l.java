package com.ycloud.gpuimagefilter.utils;

import com.ycloud.gpuimagefilter.utils.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public class l<K, V extends d<V>> {
    AtomicLong a;
    private List<com.ycloud.gpuimagefilter.utils.a> b;
    private List<f> c;
    private List<w.a> d;
    private TreeMap<K, a<K, V>> e;

    public static class a<K, V extends d<V>> {
        private TreeMap<K, V> a;
        private TreeMap<K, CopyOnWriteArrayList<V>> b;
        private u c;

        public a() {
            this.a = new TreeMap();
            this.b = new TreeMap();
            this.c = null;
        }

        public void a(K r2, K r3, V r4) {
            monitor-enter(this);
            this.a.put(r2, r4);     // Catch: Throwable -> L9
            CopyOnWriteArrayList<V> r5 = this.b.get(r3);     // Catch: Throwable -> L9
            if (r5 != null) goto L6;
            r5 = new CopyOnWriteArrayList();     // Catch: Throwable -> L9
            this.b.put(r3, r5);     // Catch: Throwable -> L9
        L6:
            r5.add(r4);     // Catch: Throwable -> L9
            monitor-exit(this);     // Catch: Throwable -> L9
            return;
        L9:
            th = move-exception;
            throw th;
        }

        public ArrayList<V> b() {
            if (this.a.isEmpty() == false) goto L6;
            return null;
        L6:
            ArrayList<V> r0 = new ArrayList();
            Iterator<Map.Entry<K, V>> r1 = this.a.entrySet().iterator();
        L8:
            if (r1.hasNext() == false) goto L10;
            r0.add(r1.next().getValue());
            goto L8
        L10:
            return r0;
        }

        public V c(K r2) {
            monitor-enter(this);
            V r3 = this.a.get(r2);     // Catch: Throwable -> L12
            if (r3 != null) goto L6;
        L10:
            monitor-exit(this);     // Catch: Throwable -> L12
            return r3;
        L6:
            if (r3.isDupable() == false) goto L10;
            V r4 = (V) r3.duplicate();     // Catch: Throwable -> L12
            monitor-exit(this);     // Catch: Throwable -> L12
            return r4;
        L12:
            th = move-exception;
            throw th;
        }

        public CopyOnWriteArrayList<V> d(K r2) {
            monitor-enter(this);
            CopyOnWriteArrayList<V> r3 = this.b.get(r2);     // Catch: Throwable -> L6
            monitor-exit(this);     // Catch: Throwable -> L6
            return r3;
        L6:
            th = move-exception;
            throw th;
        }

        public u e() {
            return this.c;
        }

        public ArrayList<K> f() {
            ArrayList<K> r0 = new ArrayList();
            monitor-enter(this);
            Iterator<Map.Entry<K, V>> r1 = this.a.entrySet().iterator();     // Catch: Throwable -> L11
        L6:
            if (r1.hasNext() == false) goto L8;
            r0.add(r1.next().getKey());     // Catch: Throwable -> L11
            goto L6
        L8:
            this.a.clear();     // Catch: Throwable -> L11
            this.b.clear();     // Catch: Throwable -> L11
            monitor-exit(this);     // Catch: Throwable -> L11
            return r0;
        L11:
            th = move-exception;
            throw th;
        }

        public boolean g(K r5, K r6) {
            monitor-enter(this);
            V r7 = this.a.remove(r5);     // Catch: Throwable -> L22
            if (r7 == null) goto L6;
            CopyOnWriteArrayList<V> r0 = this.b.get(r6);     // Catch: Throwable -> L22
            if (r0 == null) goto L20;
            ListIterator<V> r1 = r0.listIterator();     // Catch: Throwable -> L22
        L12:
            if (r1.hasNext() == false) goto L17;
            V r2 = r1.next();     // Catch: Throwable -> L22
            if (r2.equals(r7) == false) goto L12;
            r0.remove(r2);     // Catch: Throwable -> L22
        L17:
            if (r0.isEmpty() == false) goto L20;
            this.b.remove(r6);     // Catch: Throwable -> L22
        L20:
            monitor-exit(this);     // Catch: Throwable -> L22
            return true;
        L6:
            monitor-exit(this);     // Catch: Throwable -> L22
            return false;
        L22:
            th = move-exception;
            throw th;
        }

        public void h(u r1) {
            this.c = r1;
        }

        public V i(K r2) {
            return this.a.get(r2);
        }
    }

    public static class b<K, V> {
        public long a;
        public boolean b;
        public ArrayList<K> c;
        public ArrayList<V> d;
        public CopyOnWriteArrayList<V> e;
        public V f;

        public b() {
            this.b = true;
        }
    }

    public l() {
        this.a = new AtomicLong(0);
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new TreeMap();
    }

    private a<K, V> i(K r2, boolean r3) {
        a<K, V> r0 = this.e.get(r2);
        if (r0 != null) goto L7;
        if (r3 == false) goto L8;
        a<K, V> r1 = new a();
        this.e.put(r2, r1);
        return r1;
    L8:
        return r0;
    L7:
        return r0;
    }

    public long a(K r2, K r3, V r4, K r5) {
        monitor-enter(this);
        i(r5, true).a(r2, r3, r4);     // Catch: Throwable -> L7
        long r6 = this.a.incrementAndGet();     // Catch: Throwable -> L7
        com.ycloud.toolbox.log.c.j(this, "datastore.addFilter, version=" + r6);     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        return r6;
    L7:
        th = move-exception;
        throw th;
    }

    public void b(int r2) {
        a<K, V> r3 = this.e.get(Integer.valueOf(r2));
        if (r3 == null) goto L5;
        r3.f();
    L5:
        this.e.clear();
    }

    public List<com.ycloud.gpuimagefilter.utils.a> c() {
        return this.b;
    }

    public List<f> d() {
        return this.c;
    }

    public b<K, V> e(K r4) {
        monitor-enter(this);
        b<K, V> r0 = new b();     // Catch: Throwable -> L8
        r0.a = this.a.get();     // Catch: Throwable -> L8
        a<K, V> r5 = i(r4, false);     // Catch: Throwable -> L8
        if (r5 == null) goto L6;
        r0.d = r5.b();     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return r0;
    L8:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [V, com.ycloud.gpuimagefilter.utils.d] */
    public b<K, V> f(K r4, K r5) {
        monitor-enter(this);
        b<K, V> r0 = new b();     // Catch: Throwable -> L8
        r0.a = this.a.get();     // Catch: Throwable -> L8
        a<K, V> r6 = i(r5, false);     // Catch: Throwable -> L8
        if (r6 == null) goto L6;
        r0.f = r6.c(r4);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return r0;
    L8:
        th = move-exception;
        throw th;
    }

    public b<K, V> g(K r4, K r5) {
        monitor-enter(this);
        b<K, V> r0 = new b();     // Catch: Throwable -> L26
        r0.a = this.a.get();     // Catch: Throwable -> L26
        int r1 = 0;
        a<K, V> r6 = i(r5, false);     // Catch: Throwable -> L26
        if (r6 != null) goto L7;
        monitor-exit(this);     // Catch: Throwable -> L26
        return r0;
    L7:
        CopyOnWriteArrayList<V> r7 = r6.d(r4);     // Catch: Throwable -> L26
        if (r7 != null) goto L10;
    L24:
        monitor-exit(this);     // Catch: Throwable -> L26
        return r0;
    L10:
        if (r7.isEmpty() == true) goto L24;
        if (r7.get(0).isDupable() == true) goto L17;
        r0.e = r7;     // Catch: Throwable -> L26
        monitor-exit(this);     // Catch: Throwable -> L26
        return r0;
    L17:
        CopyOnWriteArrayList<V> r8 = new CopyOnWriteArrayList();     // Catch: Throwable -> L26
    L19:
        if (r1 >= r7.size()) goto L21;
        r8.add(r7.get(r1).duplicate());     // Catch: Throwable -> L26
        r1 = r1 + 1;     // Catch: Throwable -> L26
        goto L19
    L21:
        r0.e = r8;     // Catch: Throwable -> L26
        monitor-exit(this);     // Catch: Throwable -> L26
        return r0;
    L26:
        th = move-exception;
        throw th;
    }

    public u h(K r2) {
        return i(r2, true).e();
    }

    public List<w.a> j() {
        return this.d;
    }

    public b<K, V> k(K r5) {
        monitor-enter(this);
        b<K, V> r0 = new b();     // Catch: Throwable -> L11
        r0.a = this.a.incrementAndGet();     // Catch: Throwable -> L11
        com.ycloud.toolbox.log.c.j(this, "datastore.removeAllFilter, version=" + r0.a);     // Catch: Throwable -> L11
        a<K, V> r6 = i(r5, false);     // Catch: Throwable -> L11
        if (r6 != null) goto L8;
        r0.b = false;     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        return r0;
    L8:
        r0.c = r6.f();     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        return r0;
    L11:
        th = move-exception;
        throw th;
    }

    public b<K, V> l(K r5, K r6, K r7) {
        monitor-enter(this);
        b<K, V> r0 = new b();     // Catch: Throwable -> L11
        r0.a = this.a.incrementAndGet();     // Catch: Throwable -> L11
        com.ycloud.toolbox.log.c.j(this, "datastore.removeFilter, version=" + r0.a);     // Catch: Throwable -> L11
        a<K, V> r8 = i(r7, false);     // Catch: Throwable -> L11
        if (r8 != null) goto L8;
        r0.b = false;     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        return r0;
    L8:
        r8.g(r5, r6);     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        return r0;
    L11:
        th = move-exception;
        throw th;
    }

    public void m(u r2, K r3) {
        i(r3, true).h(r2);
    }

    public V n(K r2, K r3) {
        a<K, V> r4 = i(r3, false);
        if (r4 != null) goto L5;
        return null;
    L5:
        return (V) r4.i(r2);
    }
}
