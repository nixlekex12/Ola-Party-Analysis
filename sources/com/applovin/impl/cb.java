package com.applovin.impl;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class cb implements Map, Serializable {
    static final Map.Entry[] d = null;
    private transient eb a;
    private transient eb b;
    private transient ya c;

    public static class a {
        Comparator a;
        Object[] b;
        int c;
        boolean d;

        public a() {
            this(4);
        }

        a(int r1) {
            this.b = new Object[r1 * 2];
            this.c = 0;
            this.d = false;
        }

        private void a(int r3) {
            int r4 = r3 * 2;
            Object[] r0 = this.b;
            if (r4 <= r0.length) goto L6;
            this.b = Arrays.copyOf(r0, ya.b.a(r0.length, r4));
            this.d = false;
            return;
        }

        public a a(Iterable r3) {
            if ((r3 instanceof Collection) == false) goto L5;
            a(this.c + ((Collection) r3).size());
        L5:
            Iterator r4 = r3.iterator();
        L7:
            if (r4.hasNext() == false) goto L9;
            a((Map.Entry) r4.next());
            goto L7
        L9:
            return this;
        }

        public a a(Object r4, Object r5) {
            a(this.c + 1);
            n3.a(r4, r5);
            Object[] r0 = this.b;
            int r1 = this.c;
            int r2 = r1 * 2;
            r0[r2] = r4;
            r0[r2 + 1] = r5;
            this.c = r1 + 1;
            return this;
        }

        public a a(Map.Entry r2) {
            return a(r2.getKey(), r2.getValue());
        }

        public cb a() {
            b();
            this.d = true;
            return ji.a(this.c, this.b);
        }

        void b() {
            if (this.a != null) goto L5;
            return;
        L5:
            if (this.d == false) goto L7;
            this.b = Arrays.copyOf(this.b, this.c * 2);
        L7:
            Map.Entry[] r0 = new Map.Entry[this.c];
            int r1 = 0;
            int r2 = 0;
        L8:
            int r3 = this.c;
            if (r2 >= r3) goto L11;
            Object[] r4 = this.b;
            int r5 = r2 * 2;
            r0[r2] = new AbstractMap.SimpleImmutableEntry(r4[r5], r4[r5 + 1]);
            r2 = r2 + 1;
            goto L8
        L11:
            Arrays.sort(r0, 0, r3, tg.a(this.a).a(qc.c()));
        L13:
            if (r1 >= this.c) goto L18;
            int r6 = r1 * 2;
            this.b[r6] = r0[r1].getKey();
            this.b[r6 + 1] = r0[r1].getValue();
            r1 = r1 + 1;
            goto L13
        }
    }

    static {
        d = new Map.Entry[0];
    }

    cb() {
    }

    public static a a() {
        return new a();
    }

    public static cb a(Iterable r2) {
        if ((r2 instanceof Collection) == false) goto L5;
        int r0 = ((Collection) r2).size();
    L6:
        a r1 = new a(r0);
        r1.a(r2);
        return r1.a();
    L5:
        r0 = 4;
        goto L6
    }

    public static cb a(Map r2) {
        if ((r2 instanceof cb) == false) goto L10;
        if ((r2 instanceof SortedMap) == true) goto L10;
        cb r0 = (cb) r2;
        if (r0.f() == true) goto L10;
        return r0;
    L10:
        return a(r2.entrySet());
    }

    public static cb h() {
        return ji.i;
    }

    abstract eb b();

    abstract eb c();

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(Object r1) {
        if (get(r1) == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.Map
    public boolean containsValue(Object r2) {
        return i().contains(r2);
    }

    abstract ya d();

    public eb e() {
        eb r0 = this.a;
        if (r0 != null) goto L6;
        eb r1 = b();
        this.a = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Set entrySet() {
        return e();
    }

    @Override // java.util.Map
    public boolean equals(Object r1) {
        return qc.a(this, r1);
    }

    abstract boolean f();

    public eb g() {
        eb r0 = this.b;
        if (r0 != null) goto L6;
        eb r1 = c();
        this.b = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // java.util.Map
    public abstract Object get(Object r1);

    @Override // java.util.Map
    public final Object getOrDefault(Object r1, Object r2) {
        Object r3 = get(r1);
        if (r3 != null) goto L5;
        return r2;
    L5:
        return r3;
    }

    @Override // java.util.Map
    public int hashCode() {
        return nj.a(e());
    }

    public ya i() {
        ya r0 = this.c;
        if (r0 != null) goto L6;
        ya r1 = d();
        this.c = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        if (size() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Set keySet() {
        return g();
    }

    @Override // java.util.Map
    public final Object put(Object r1, Object r2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map r1) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object r1) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return qc.a(this);
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Collection values() {
        return i();
    }
}
