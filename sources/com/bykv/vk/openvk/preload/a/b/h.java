package com.bykv.vk.openvk.preload.a.b;

import com.huawei.hms.framework.common.ContainerUtils;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class h<K, V> extends AbstractMap<K, V> implements Serializable {
    static final /* synthetic */ boolean f = false;
    private static final Comparator<Comparable> g = null;
    Comparator<? super K> a;
    d<K, V> b;
    int c;
    int d;
    final d<K, V> e;
    private h<K, V>.a h;
    private h<K, V>.b i;

    class a extends AbstractSet<Map.Entry<K, V>> {
        final /* synthetic */ h a;

        a(h r1) {
            this.a = r1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            this.a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object r2) {
            if ((r2 instanceof Map.Entry) == true) goto L5;
            return false;
        L5:
            if (this.a.a((Map.Entry) r2) == null) goto L10;
            return true;
        L10:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new AnonymousClass1(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object r3) {
            if ((r3 instanceof Map.Entry) == true) goto L5;
            return false;
        L5:
            d<K, V> r4 = this.a.a((Map.Entry) r3);
            if (r4 != null) goto L8;
            return false;
        L8:
            this.a.a(r4, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return this.a.c;
        }
    }

    final class b extends AbstractSet<K> {
        final /* synthetic */ h a;

        b(h r1) {
            this.a = r1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            this.a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object r2) {
            return this.a.containsKey(r2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<K> iterator() {
            return new AnonymousClass1(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object r2) {
            if (this.a.a(r2) == null) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return this.a.c;
        }
    }

    abstract class c<T> implements Iterator<T> {
        d<K, V> b;
        d<K, V> c;
        int d;
        final /* synthetic */ h e;

        c(h r2) {
            this.e = r2;
            this.b = r2.e.d;
            this.d = r2.d;
        }

        final d<K, V> a() {
            d<K, V> r0 = this.b;
            h r1 = this.e;
            if (r0 == r1.e) goto L11;
            if (r1.d != this.d) goto L9;
            this.b = r0.d;
            this.c = r0;
            return r0;
        L9:
            throw new ConcurrentModificationException();
        L11:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.b == this.e.e) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // java.util.Iterator
        public final void remove() {
            d<K, V> r0 = this.c;
            if (r0 == null) goto L7;
            this.e.a(r0, true);
            this.c = null;
            this.d = this.e.d;
            return;
        L7:
            throw new IllegalStateException();
        }
    }

    static final class d<K, V> implements Map.Entry<K, V> {
        d<K, V> a;
        d<K, V> b;
        d<K, V> c;
        d<K, V> d;
        d<K, V> e;
        final K f;
        V g;
        int h;

        d() {
            this.e = this;
            this.d = this;
        }

        d(d<K, V> r1, K r2, d<K, V> r3, d<K, V> r4) {
            this.a = r1;
            this.f = r2;
            this.h = 1;
            this.d = r3;
            this.e = r4;
            r4.d = this;
            r3.e = this;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object r4) {
            if ((r4 instanceof Map.Entry) == false) goto L19;
            Map.Entry r5 = (Map.Entry) r4;
            K r0 = this.f;
            if (r0 != null) goto L10;
            if (r5.getKey() != null) goto L19;
        L11:
            V r1 = this.g;
            Object r6 = r5.getValue();
            if (r1 != null) goto L16;
            if (r6 != null) goto L19;
            return true;
        L16:
            if (r1.equals(r6) == false) goto L19;
            return true;
        L10:
            if (r0.equals(r5.getKey()) == true) goto L11;
        L19:
            return false;
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.g;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            K r0 = this.f;
            int r1 = 0;
            if (r0 != null) goto L5;
            int r2 = 0;
        L6:
            V r3 = this.g;
            if (r3 == null) goto L11;
            r1 = r3.hashCode();
        L11:
            return r2 ^ r1;
        L5:
            r2 = r0.hashCode();
            goto L6
        }

        @Override // java.util.Map.Entry
        public final V setValue(V r2) {
            V r0 = this.g;
            this.g = r2;
            return r0;
        }

        public final String toString() {
            return this.f + ContainerUtils.KEY_VALUE_DELIMITER + this.g;
        }
    }

    static {
        f = true;
        g = new AnonymousClass1();
    }

    public h() {
        this(g);
    }

    private h(Comparator<? super K> r2) {
        this.e = new d();
        if (r2 != null) goto L6;
        r2 = g;
    L6:
        this.a = r2;
    }

    private d<K, V> a(K r7, boolean r8) {
        Comparator<? super K> r0 = this.a;
        d<K, V> r1 = this.b;
        if (r1 != null) goto L5;
        int r4 = 0;
    L20:
        if (r8 == true) goto L22;
        return null;
    L22:
        d<K, V> r9 = this.e;
        if (r1 == null) goto L25;
        d<K, V> r2 = new d(r1, r7, r9, r9.e);
        if (r4 >= 0) goto L35;
        r1.b = r2;
    L36:
        b(r1, true);
    L37:
        this.c++;
        this.d++;
        return r2;
    L35:
        r1.c = r2;
        goto L36
    L25:
        if (r0 == g) goto L27;
    L31:
        r2 = new d(r1, r7, r9, r9.e);
        this.b = r2;
        goto L37
    L27:
        if ((r7 instanceof Comparable) == true) goto L31;
        throw new ClassCastException(r7.getClass().getName() + " is not Comparable");
    L5:
        if (r0 != g) goto L7;
        Comparable r3 = (Comparable) r7;
    L8:
        K r5 = r1.f;
        if (r3 == null) goto L11;
        r4 = r3.compareTo(r5);
    L12:
        if (r4 == 0) goto L13;
        if (r4 >= 0) goto L16;
        d<K, V> r6 = r1.b;
    L17:
        if (r6 == null) goto L20;
        r1 = r6;
        goto L8
    L16:
        r6 = r1.c;
        goto L17
    L13:
        return r1;
    L11:
        r4 = r0.compare(r7, r5);
        goto L12
    L7:
        r3 = null;
        goto L8
    }

    private void a(d<K, V> r6) {
        d<K, V> r0 = r6.b;
        d<K, V> r1 = r6.c;
        d<K, V> r2 = r1.b;
        d<K, V> r3 = r1.c;
        r6.c = r2;
        if (r2 == null) goto L5;
        r2.a = r6;
    L5:
        a(r6, r1);
        r1.b = r6;
        r6.a = r1;
        int r4 = 0;
        if (r0 == null) goto L8;
        int r5 = r0.h;
    L9:
        if (r2 == null) goto L11;
        int r7 = r2.h;
    L12:
        int r8 = Math.max(r5, r7) + 1;
        r6.h = r8;
        if (r3 == null) goto L15;
        r4 = r3.h;
    L15:
        r1.h = Math.max(r8, r4) + 1;
        return;
    L11:
        r7 = 0;
        goto L12
    L8:
        r5 = 0;
        goto L9
    }

    private void a(d<K, V> r3, d<K, V> r4) {
        d<K, V> r0 = r3.a;
        r3.a = null;
        if (r4 == null) goto L5;
        r4.a = r0;
    L5:
        if (r0 != null) goto L7;
        this.b = r4;
        return;
    L7:
        if (r0.b != r3) goto L11;
        r0.b = r4;
        return;
    L11:
        if (f == false) goto L13;
    L17:
        r0.c = r4;
        return;
    L13:
        if (r0.c == r3) goto L17;
        throw new AssertionError();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private d<K, V> b(Object r3) {
        if (r3 != 0) goto L9;
    L7:
        return null;
    L9:
        return a(r3, false);
    }

    private void b(d<K, V> r6) {
        d<K, V> r0 = r6.b;
        d<K, V> r1 = r6.c;
        d<K, V> r2 = r0.b;
        d<K, V> r3 = r0.c;
        r6.b = r3;
        if (r3 == null) goto L5;
        r3.a = r6;
    L5:
        a(r6, r0);
        r0.c = r6;
        r6.a = r0;
        int r4 = 0;
        if (r1 == null) goto L8;
        int r5 = r1.h;
    L9:
        if (r3 == null) goto L11;
        int r7 = r3.h;
    L12:
        int r8 = Math.max(r5, r7) + 1;
        r6.h = r8;
        if (r2 == null) goto L15;
        r4 = r2.h;
    L15:
        r0.h = Math.max(r8, r4) + 1;
        return;
    L11:
        r7 = 0;
        goto L12
    L8:
        r5 = 0;
        goto L9
    }

    private void b(d<K, V> r10, boolean r11) {
    L2:
        if (r10 == null) goto L70;
        d<K, V> r0 = r10.b;
        d<K, V> r1 = r10.c;
        int r2 = 0;
        if (r0 == null) goto L6;
        int r3 = r0.h;
    L7:
        if (r1 == null) goto L9;
        int r4 = r1.h;
    L10:
        int r5 = r3 - r4;
        if (r5 != (-2)) goto L34;
        d<K, V> r6 = r1.b;
        d<K, V> r7 = r1.c;
        if (r7 == null) goto L15;
        int r8 = r7.h;
    L16:
        if (r6 == null) goto L18;
        r2 = r6.h;
    L18:
        int r9 = r2 - r8;
        if (r9 == (-1)) goto L30;
        if (r9 != 0) goto L24;
        if (r11 == false) goto L30;
    L24:
        if (f == true) goto L29;
        if (r9 == 1) goto L29;
        throw new AssertionError();
    L29:
        b(r1);
    L30:
        a(r10);
        if (r11 == false) goto L69;
        return;
    L69:
        r10 = r10.a;
        goto L2
    L15:
        r8 = 0;
        goto L16
    L34:
        if (r5 != 2) goto L56;
        d<K, V> r12 = r0.b;
        d<K, V> r13 = r0.c;
        if (r13 == null) goto L38;
        int r14 = r13.h;
    L39:
        if (r12 == null) goto L41;
        r2 = r12.h;
    L41:
        int r15 = r2 - r14;
        if (r15 == 1) goto L53;
        if (r15 != 0) goto L47;
        if (r11 == false) goto L53;
    L47:
        if (f == true) goto L52;
        if (r15 == (-1)) goto L52;
        throw new AssertionError();
    L52:
        a(r0);
    L53:
        b(r10);
        if (r11 == false) goto L69;
        return;
    L38:
        r14 = 0;
        goto L39
    L56:
        if (r5 != 0) goto L61;
        r10.h = r3 + 1;
        if (r11 == false) goto L69;
        return;
    L61:
        if (f == true) goto L67;
        if (r5 == (-1)) goto L67;
        if (r5 == 1) goto L67;
        throw new AssertionError();
    L67:
        r10.h = Math.max(r3, r4) + 1;
        if (r11 == true) goto L69;
        return;
    L9:
        r4 = 0;
        goto L10
    L6:
        r3 = 0;
        goto L7
    }

    final d<K, V> a(Object r2) {
        d<K, V> r3 = b(r2);
        if (r3 == null) goto L5;
        a(r3, true);
    L5:
        return r3;
    }

    final d<K, V> a(Map.Entry<?, ?> r5) {
        d<K, V> r0 = b(r5.getKey());
        boolean r1 = true;
        if (r0 == null) goto L14;
        V r3 = r0.g;
        Object r6 = r5.getValue();
        if (r3 == r6) goto L11;
        if (r3 != null) goto L8;
    L10:
        boolean r7 = false;
    L12:
        if (r7 == false) goto L14;
    L15:
        if (r1 == false) goto L17;
        return r0;
    L17:
        return null;
    L8:
        if (r3.equals(r6) == false) goto L10;
    L11:
        r7 = true;
    L14:
        r1 = false;
        goto L15
    }

    final void a(d<K, V> r7, boolean r8) {
        if (r8 == false) goto L4;
        d<K, V> r9 = r7.e;
        r9.d = r7.d;
        r7.d.e = r9;
    L4:
        d<K, V> r10 = r7.b;
        d<K, V> r0 = r7.c;
        d<K, V> r1 = r7.a;
        int r2 = 0;
        if (r10 == null) goto L24;
        if (r0 == null) goto L24;
        if (r10.h <= r0.h) goto L12;
    L9:
        r0 = r10;
        r10 = r10.c;
        if (r10 != null) goto L9;
    L14:
        a(r0, false);
        d<K, V> r11 = r7.b;
        if (r11 == null) goto L17;
        int r3 = r11.h;
        r0.b = r11;
        r11.a = r0;
        r7.b = null;
    L18:
        d<K, V> r12 = r7.c;
        if (r12 == null) goto L21;
        r2 = r12.h;
        r0.c = r12;
        r12.a = r0;
        r7.c = null;
    L21:
        r0.h = Math.max(r3, r2) + 1;
        a(r7, r0);
        return;
    L17:
        r3 = 0;
    L12:
        d<K, V> r13 = r0.b;
        if (r13 == null) goto L14;
        r0 = r13;
    L24:
        if (r10 == null) goto L26;
        a(r7, r10);
        r7.b = null;
    L29:
        b(r1, false);
        this.c--;
        this.d++;
        return;
    L26:
        if (r0 == null) goto L28;
        a(r7, r0);
        r7.c = null;
        goto L29
    L28:
        a(r7, null);
        goto L29
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.b = null;
        this.c = 0;
        this.d++;
        d<K, V> r0 = this.e;
        r0.e = r0;
        r0.d = r0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object r1) {
        if (b(r1) == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        h<K, V>.a r0 = this.h;
        if (r0 == null) goto L5;
        return r0;
    L5:
        h<K, V>.a r1 = new a(this);
        this.h = r1;
        return r1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object r1) {
        d<K, V> r2 = b(r1);
        if (r2 != null) goto L5;
        return null;
    L5:
        return r2.g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<K> keySet() {
        h<K, V>.b r0 = this.i;
        if (r0 == null) goto L5;
        return r0;
    L5:
        h<K, V>.b r1 = new b(this);
        this.i = r1;
        return r1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V put(K r2, V r3) {
        if (r2 == null) goto L6;
        d<K, V> r4 = a(r2, true);
        V r0 = r4.g;
        r4.g = r3;
        return r0;
    L6:
        throw new NullPointerException("key == null");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object r1) {
        d<K, V> r2 = a(r1);
        if (r2 != null) goto L5;
        return null;
    L5:
        return r2.g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.c;
    }
}
