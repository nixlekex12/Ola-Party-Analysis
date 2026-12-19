package com.opensource.svgaplayer.recycle;

import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements com.opensource.svgaplayer.recycle.b {
    private final f<a, Object> a;
    private final b b;
    private final Map<Class<?>, NavigableMap<Integer, Integer>> c;
    private final Map<Class<?>, com.opensource.svgaplayer.recycle.a<?>> d;
    private final int e;
    private int f;

    private static final class a implements k {
        private final b a;
        int b;
        private Class<?> c;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.opensource.svgaplayer.recycle.k
        public void a() {
            this.a.c(this);
        }

        void b(int r1, Class<?> r2) {
            this.b = r1;
            this.c = r2;
        }

        public boolean equals(Object r4) {
            if ((r4 instanceof a) == false) goto L10;
            a r5 = (a) r4;
            if (this.b == r5.b) goto L7;
            return false;
        L7:
            if (this.c != r5.c) goto L12;
            return true;
        L12:
            return false;
        L10:
            return false;
        }

        public int hashCode() {
            int r0 = this.b * 31;
            Class<?> r1 = this.c;
            if (r1 == null) goto L5;
            int r2 = r1.hashCode();
        L7:
            return r0 + r2;
        L5:
            r2 = 0;
            goto L7
        }

        public String toString() {
            return "Key{size=" + this.b + "array=" + this.c + '}';
        }
    }

    private static final class b extends c<a> {
        b() {
        }

        @Override // com.opensource.svgaplayer.recycle.c
        protected /* bridge */ /* synthetic */ k a() {
            return d();
        }

        protected a d() {
            return new a(this);
        }

        a e(int r2, Class<?> r3) {
            a r0 = b();
            r0.b(r2, r3);
            return r0;
        }
    }

    public h(int r2) {
        this.a = new f();
        this.b = new b();
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = r2;
    }

    private void b(int r4, Class<?> r5) {
        NavigableMap<Integer, Integer> r6 = j(r5);
        Integer r0 = r6.get(Integer.valueOf(r4));
        if (r0 == null) goto L10;
        int r1 = r0.intValue();
        Integer r7 = Integer.valueOf(r4);
        if (r1 != 1) goto L7;
        r6.remove(r7);
        return;
    L7:
        r6.put(r7, Integer.valueOf(r0.intValue() - 1));
        return;
    L10:
        throw new NullPointerException("Tried to decrement empty size, size: " + r4 + ", this: " + this);
    }

    private void c() {
        e(this.e);
    }

    private void e(int r6) {
    L3:
        if (this.f <= r6) goto L7;
        Object r0 = this.a.f();
        com.opensource.svgaplayer.utils.b.a(r0);
        com.opensource.svgaplayer.recycle.a r1 = f(r0);
        this.f -= r1.a(r0) * r1.b();
        b(r1.a(r0), r0.getClass());
        if (com.opensource.svgaplayer.utils.log.e.c() == false) goto L3;
        com.opensource.svgaplayer.utils.log.d.f(r1.getTag(), "evicted: " + r1.a(r0));
        goto L3
    }

    private <T> com.opensource.svgaplayer.recycle.a<T> f(T r1) {
        return g(r1.getClass());
    }

    private <T> com.opensource.svgaplayer.recycle.a<T> g(Class<T> r4) {
        com.opensource.svgaplayer.recycle.a<T> r0 = (com.opensource.svgaplayer.recycle.a) this.d.get(r4);
        if (r0 == null) goto L5;
    L13:
        return r0;
    L5:
        if (r4.equals(int[].class) == false) goto L8;
        r0 = new g();
    L10:
        this.d.put(r4, r0);
        goto L13
    L8:
        if (r4.equals(byte[].class) == false) goto L12;
        r0 = new e();
        goto L10
    L12:
        throw new IllegalArgumentException("No array pool found for: " + r4.getSimpleName());
    }

    @Nullable
    private <T> T h(a r2) {
        return (T) this.a.a(r2);
    }

    private <T> T i(a r6, Class<T> r7) {
        com.opensource.svgaplayer.recycle.a<T> r0 = g(r7);
        T r1 = (T) h(r6);
        if (r1 == null) goto L5;
        this.f -= r0.a(r1) * r0.b();
        b(r0.a(r1), r7);
    L5:
        if (r1 == null) goto L7;
        return r1;
    L7:
        if (com.opensource.svgaplayer.utils.log.e.c() == false) goto L10;
        com.opensource.svgaplayer.utils.log.d.f(r0.getTag(), "Allocated " + r6.b + " bytes");
    L10:
        return r0.newArray(r6.b);
    }

    private NavigableMap<Integer, Integer> j(Class<?> r3) {
        NavigableMap<Integer, Integer> r0 = this.c.get(r3);
        if (r0 != null) goto L6;
        TreeMap r1 = new TreeMap();
        this.c.put(r3, r1);
        return r1;
    L6:
        return r0;
    }

    private boolean k() {
        int r0 = this.f;
        if (r0 != 0) goto L5;
    L8:
        return true;
    L5:
        if ((this.e / r0) >= 2) goto L8;
        return false;
    }

    private boolean l(int r2) {
        if (r2 > (this.e / 2)) goto L5;
        return true;
    L5:
        return false;
    }

    private boolean m(int r2, Integer r3) {
        if (r3 != null) goto L4;
    L8:
        return false;
    L4:
        if (k() == false) goto L6;
    L7:
        return true;
    L6:
        if (r3.intValue() > (r2 * 8)) goto L8;
        goto L7
    }

    public synchronized void a() {
        monitor-enter(this);
        e(0);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.opensource.svgaplayer.recycle.b
    public synchronized <T> T d(int r3, Class<T> r4) {
        monitor-enter(this);
        Integer r0 = j(r4).ceilingKey(Integer.valueOf(r3));     // Catch: Throwable -> L10
        if (m(r3, r0) == false) goto L6;
        a r5 = this.b.e(r0.intValue(), r4);     // Catch: Throwable -> L10
    L7:
        T r6 = (T) i(r5, r4);
        monitor-exit(this);
        return r6;
    L6:
        r5 = this.b.e(r3, r4);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    public void n() {
        e(this.e / 2);
    }

    @Override // com.opensource.svgaplayer.recycle.b
    public synchronized <T> void put(T r5) {
        monitor-enter(this);
        Class<?> r0 = r5.getClass();     // Catch: Throwable -> L14
        com.opensource.svgaplayer.recycle.a<T> r1 = g(r0);     // Catch: Throwable -> L14
        int r2 = r1.a(r5);     // Catch: Throwable -> L14
        int r3 = r1.b() * r2;     // Catch: Throwable -> L14
        if (l(r3) == true) goto L7;
        monitor-exit(this);
        return;
    L7:
        a r4 = this.b.e(r2, r0);     // Catch: Throwable -> L14
        this.a.d(r4, r5);     // Catch: Throwable -> L14
        NavigableMap<Integer, Integer> r6 = j(r0);     // Catch: Throwable -> L14
        Integer r7 = r6.get(Integer.valueOf(r4.b));     // Catch: Throwable -> L14
        Integer r8 = Integer.valueOf(r4.b);     // Catch: Throwable -> L14
        int r9 = 1;
        if (r7 == null) goto L11;
        r9 = 1 + r7.intValue();     // Catch: Throwable -> L14
    L11:
        r6.put(r8, Integer.valueOf(r9));     // Catch: Throwable -> L14
        this.f += r3;     // Catch: Throwable -> L14
        c();     // Catch: Throwable -> L14
        monitor-exit(this);
        return;
    L14:
        th = move-exception;
        throw th;
    }
}
