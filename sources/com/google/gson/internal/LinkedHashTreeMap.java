package com.google.gson.internal;

import com.huawei.hms.framework.common.ContainerUtils;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class LinkedHashTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Comparator<Comparable> NATURAL_ORDER = null;
    Comparator<? super K> comparator;
    private LinkedHashTreeMap<K, V>.d entrySet;
    final g<K, V> header;
    private LinkedHashTreeMap<K, V>.e keySet;
    int modCount;
    int size;
    g<K, V>[] table;
    int threshold;

    class a implements Comparator<Comparable> {
        a() {
        }

        public int a(Comparable r1, Comparable r2) {
            return r1.compareTo(r2);
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(Comparable r1, Comparable r2) {
            return a(r1, r2);
        }
    }

    static final class b<K, V> {
        private g<K, V> a;
        private int b;
        private int c;
        private int d;

        b() {
        }

        void a(g<K, V> r6) {
            r6.c = null;
            r6.a = null;
            r6.b = null;
            r6.j = 1;
            int r1 = this.b;
            if (r1 <= 0) goto L7;
            int r2 = this.d;
            if ((r2 & 1) != 0) goto L7;
            this.d = r2 + 1;
            this.b = r1 - 1;
            this.c++;
        L7:
            r6.a = this.a;
            this.a = r6;
            int r7 = this.d + 1;
            this.d = r7;
            int r3 = this.b;
            if (r3 > 0) goto L10;
        L12:
            int r8 = 4;
        L13:
            int r4 = r8 - 1;
            if ((this.d & r4) != r4) goto L26;
            int r5 = this.c;
            if (r5 != 0) goto L19;
            g<K, V> r9 = this.a;
            g<K, V> r10 = r9.a;
            g<K, V> r11 = r10.a;
            r10.a = r11.a;
            this.a = r10;
            r10.b = r11;
            r10.c = r9;
            r10.j = r9.j + 1;
            r11.a = r10;
            r9.a = r10;
        L25:
            r8 = r8 * 2;
            goto L13
        L19:
            if (r5 != 1) goto L23;
            g<K, V> r12 = this.a;
            g<K, V> r13 = r12.a;
            this.a = r13;
            r13.c = r12;
            r13.j = r12.j + 1;
            r12.a = r13;
        L21:
            this.c = 0;
            goto L25
        L23:
            if (r5 != 2) goto L25;
        L26:
            return;
        L10:
            if ((r7 & 1) != 0) goto L12;
            this.d = r7 + 1;
            this.b = r3 - 1;
            this.c++;
            goto L12
        }

        void b(int r2) {
            this.b = ((Integer.highestOneBit(r2) * 2) - 1) - r2;
            this.d = 0;
            this.c = 0;
            this.a = null;
        }

        g<K, V> c() {
            g<K, V> r0 = this.a;
            if (r0.a != null) goto L6;
            return r0;
        L6:
            throw new IllegalStateException();
        }
    }

    static class c<K, V> {
        private g<K, V> a;

        c() {
        }

        public g<K, V> a() {
            g<K, V> r0 = this.a;
            if (r0 != null) goto L5;
            return null;
        L5:
            g<K, V> r2 = r0.a;
            r0.a = null;
            g<K, V> r1 = r0.c;
        L6:
            g<K, V> r3 = r2;
            r2 = r1;
            if (r2 == null) goto L9;
            r2.a = r3;
            r1 = r2.b;
            goto L6
        L9:
            this.a = r3;
            return r0;
        }

        void b(g<K, V> r3) {
            g<K, V> r0 = null;
        L3:
            if (r3 == null) goto L5;
            r3.a = r0;
            r0 = r3;
            r3 = r3.b;
            goto L3
        L5:
            this.a = r0;
        }
    }

    final class d extends AbstractSet<Map.Entry<K, V>> {
        final /* synthetic */ LinkedHashTreeMap a;

        class a extends LinkedHashTreeMap<K, V>.f<Map.Entry<K, V>> {
            final /* synthetic */ d f;

            a(d r1) {
                this.f = r1;
                super(r1.a);
            }

            public Map.Entry<K, V> b() {
                return a();
            }

            @Override // java.util.Iterator
            public /* bridge */ /* synthetic */ Object next() {
                return b();
            }
        }

        d(LinkedHashTreeMap r1) {
            this.a = r1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object r2) {
            if ((r2 instanceof Map.Entry) == true) goto L5;
        L7:
            return false;
        L5:
            if (this.a.findByEntry((Map.Entry) r2) == null) goto L7;
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new a(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object r3) {
            if ((r3 instanceof Map.Entry) == true) goto L5;
            return false;
        L5:
            g<K, V> r4 = this.a.findByEntry((Map.Entry) r3);
            if (r4 != null) goto L8;
            return false;
        L8:
            this.a.removeInternal(r4, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.a.size;
        }
    }

    final class e extends AbstractSet<K> {
        final /* synthetic */ LinkedHashTreeMap a;

        class a extends LinkedHashTreeMap<K, V>.f<K> {
            final /* synthetic */ e f;

            a(e r1) {
                this.f = r1;
                super(r1.a);
            }

            @Override // java.util.Iterator
            public K next() {
                return a().g;
            }
        }

        e(LinkedHashTreeMap r1) {
            this.a = r1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object r2) {
            return this.a.containsKey(r2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object r2) {
            if (this.a.removeInternalByKey(r2) == null) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.a.size;
        }
    }

    private abstract class f<T> implements Iterator<T> {
        g<K, V> a;
        g<K, V> b;
        int c;
        final /* synthetic */ LinkedHashTreeMap d;

        f(LinkedHashTreeMap r2) {
            this.d = r2;
            this.a = r2.header.d;
            this.c = r2.modCount;
        }

        final g<K, V> a() {
            g<K, V> r0 = this.a;
            LinkedHashTreeMap r1 = this.d;
            if (r0 == r1.header) goto L11;
            if (r1.modCount != this.c) goto L9;
            this.a = r0.d;
            this.b = r0;
            return r0;
        L9:
            throw new ConcurrentModificationException();
        L11:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.a == this.d.header) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.Iterator
        public final void remove() {
            g<K, V> r0 = this.b;
            if (r0 == null) goto L7;
            this.d.removeInternal(r0, true);
            this.b = null;
            this.c = this.d.modCount;
            return;
        L7:
            throw new IllegalStateException();
        }
    }

    static final class g<K, V> implements Map.Entry<K, V> {
        g<K, V> a;
        g<K, V> b;
        g<K, V> c;
        g<K, V> d;
        g<K, V> f;
        final K g;
        final int h;
        V i;
        int j;

        g() {
            this.h = -1;
            this.f = this;
            this.d = this;
        }

        g(g<K, V> r1, K r2, int r3, g<K, V> r4, g<K, V> r5) {
            this.a = r1;
            this.g = r2;
            this.h = r3;
            this.j = 1;
            this.d = r4;
            this.f = r5;
            r5.d = this;
            r4.f = this;
        }

        public g<K, V> a() {
            g<K, V> r0 = this.b;
            g<K, V> r1 = this;
        L3:
            if (r0 == null) goto L5;
            r1 = r0;
            r0 = r0.b;
            goto L3
        L5:
            return r1;
        }

        public g<K, V> b() {
            g<K, V> r0 = this.c;
            g<K, V> r1 = this;
        L3:
            if (r0 == null) goto L5;
            r1 = r0;
            r0 = r0.c;
            goto L3
        L5:
            return r1;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object r4) {
            if ((r4 instanceof Map.Entry) == false) goto L19;
            Map.Entry r5 = (Map.Entry) r4;
            K r0 = this.g;
            if (r0 != null) goto L10;
            if (r5.getKey() != null) goto L20;
        L11:
            V r1 = this.i;
            Object r6 = r5.getValue();
            if (r1 != null) goto L16;
            if (r6 != null) goto L22;
        L17:
            return true;
        L22:
            return false;
        L16:
            if (r1.equals(r6) == true) goto L17;
            return false;
        L20:
            return false;
        L10:
            if (r0.equals(r5.getKey()) == true) goto L11;
            return false;
        L19:
            return false;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.g;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.i;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K r0 = this.g;
            int r1 = 0;
            if (r0 != null) goto L5;
            int r2 = 0;
        L6:
            V r3 = this.i;
            if (r3 == null) goto L11;
            r1 = r3.hashCode();
        L11:
            return r2 ^ r1;
        L5:
            r2 = r0.hashCode();
            goto L6
        }

        @Override // java.util.Map.Entry
        public V setValue(V r2) {
            V r0 = this.i;
            this.i = r2;
            return r0;
        }

        public String toString() {
            return this.g + ContainerUtils.KEY_VALUE_DELIMITER + this.i;
        }
    }

    static {
        NATURAL_ORDER = new a();
    }

    public LinkedHashTreeMap() {
        this(NATURAL_ORDER);
    }

    public LinkedHashTreeMap(Comparator<? super K> r2) {
        if (r2 != null) goto L6;
        r2 = NATURAL_ORDER;
    L6:
        this.comparator = r2;
        this.header = new g();
        g<K, V>[] r3 = new g[16];
        this.table = r3;
        this.threshold = (r3.length / 2) + (r3.length / 4);
    }

    private void doubleCapacity() {
        g<K, V>[] r0 = doubleCapacity(this.table);
        this.table = r0;
        this.threshold = (r0.length / 2) + (r0.length / 4);
    }

    static <K, V> g<K, V>[] doubleCapacity(g<K, V>[] r11) {
        int r0 = r11.length;
        g<K, V>[] r1 = new g[r0 * 2];
        c r2 = new c();
        b r3 = new b();
        b r4 = new b();
        int r6 = 0;
    L3:
        if (r6 >= r0) goto L30;
        g<K, V> r7 = r11[r6];
        if (r7 == null) goto L29;
        r2.b(r7);
        int r8 = 0;
        int r9 = 0;
    L8:
        g<K, V> r10 = r2.a();
        if (r10 == null) goto L14;
        if ((r10.h & r0) == 0) goto L12;
        r9 = r9 + 1;
        goto L8
    L12:
        r8 = r8 + 1;
        goto L8
    L14:
        r3.b(r8);
        r4.b(r9);
        r2.b(r7);
    L15:
        g<K, V> r12 = r2.a();
        if (r12 == null) goto L21;
        if ((r12.h & r0) == 0) goto L19;
        r4.a(r12);
        goto L15
    L19:
        r3.a(r12);
        goto L15
    L21:
        g<K, V> r13 = null;
        if (r8 <= 0) goto L24;
        g<K, V> r14 = r3.c();
    L25:
        r1[r6] = r14;
        int r15 = r6 + r0;
        if (r9 <= 0) goto L28;
        r13 = r4.c();
    L28:
        r1[r15] = r13;
        goto L29
    L24:
        r14 = null;
    L29:
        r6 = r6 + 1;
        goto L3
    L30:
        return r1;
    }

    private boolean equal(Object r1, Object r2) {
        if (r1 == r2) goto L8;
        if (r1 != null) goto L5;
    L7:
        return false;
    L5:
        if (r1.equals(r2) == false) goto L7;
    L8:
        return true;
    }

    private void rebalance(g<K, V> r8, boolean r9) {
    L2:
        if (r8 == null) goto L52;
        g<K, V> r0 = r8.b;
        g<K, V> r1 = r8.c;
        int r2 = 0;
        if (r0 == null) goto L6;
        int r3 = r0.j;
    L7:
        if (r1 == null) goto L9;
        int r4 = r1.j;
    L10:
        int r5 = r3 - r4;
        if (r5 != (-2)) goto L28;
        g<K, V> r6 = r1.b;
        g<K, V> r7 = r1.c;
        if (r7 == null) goto L15;
        int r10 = r7.j;
    L16:
        if (r6 == null) goto L18;
        r2 = r6.j;
    L18:
        int r11 = r2 - r10;
        if (r11 == (-1)) goto L24;
        if (r11 != 0) goto L23;
        if (r9 == false) goto L24;
    L23:
        rotateRight(r1);
    L24:
        rotateLeft(r8);
        if (r9 == false) goto L51;
        return;
    L51:
        r8 = r8.a;
        goto L2
    L15:
        r10 = 0;
        goto L16
    L28:
        if (r5 != 2) goto L44;
        g<K, V> r12 = r0.b;
        g<K, V> r13 = r0.c;
        if (r13 == null) goto L32;
        int r14 = r13.j;
    L33:
        if (r12 == null) goto L35;
        r2 = r12.j;
    L35:
        int r15 = r2 - r14;
        if (r15 == 1) goto L41;
        if (r15 != 0) goto L40;
        if (r9 == false) goto L41;
    L40:
        rotateLeft(r0);
    L41:
        rotateRight(r8);
        if (r9 == false) goto L51;
        return;
    L32:
        r14 = 0;
        goto L33
    L44:
        if (r5 != 0) goto L48;
        r8.j = r3 + 1;
        if (r9 == false) goto L51;
        return;
    L48:
        r8.j = Math.max(r3, r4) + 1;
        if (r9 == true) goto L51;
        return;
    L9:
        r4 = 0;
        goto L10
    L6:
        r3 = 0;
        goto L7
    }

    private void replaceInParent(g<K, V> r3, g<K, V> r4) {
        g<K, V> r0 = r3.a;
        r3.a = null;
        if (r4 == null) goto L5;
        r4.a = r0;
    L5:
        if (r0 != null) goto L7;
        int r5 = r3.h;
        g<K, V>[] r1 = this.table;
        r1[r5 & (r1.length - 1)] = r4;
        return;
    L7:
        if (r0.b != r3) goto L9;
        r0.b = r4;
        return;
    L9:
        r0.c = r4;
    }

    private void rotateLeft(g<K, V> r6) {
        g<K, V> r0 = r6.b;
        g<K, V> r1 = r6.c;
        g<K, V> r2 = r1.b;
        g<K, V> r3 = r1.c;
        r6.c = r2;
        if (r2 == null) goto L5;
        r2.a = r6;
    L5:
        replaceInParent(r6, r1);
        r1.b = r6;
        r6.a = r1;
        int r4 = 0;
        if (r0 == null) goto L8;
        int r5 = r0.j;
    L9:
        if (r2 == null) goto L11;
        int r7 = r2.j;
    L12:
        int r8 = Math.max(r5, r7) + 1;
        r6.j = r8;
        if (r3 == null) goto L15;
        r4 = r3.j;
    L15:
        r1.j = Math.max(r8, r4) + 1;
        return;
    L11:
        r7 = 0;
        goto L12
    L8:
        r5 = 0;
        goto L9
    }

    private void rotateRight(g<K, V> r6) {
        g<K, V> r0 = r6.b;
        g<K, V> r1 = r6.c;
        g<K, V> r2 = r0.b;
        g<K, V> r3 = r0.c;
        r6.b = r3;
        if (r3 == null) goto L5;
        r3.a = r6;
    L5:
        replaceInParent(r6, r0);
        r0.c = r6;
        r6.a = r0;
        int r4 = 0;
        if (r1 == null) goto L8;
        int r5 = r1.j;
    L9:
        if (r3 == null) goto L11;
        int r7 = r3.j;
    L12:
        int r8 = Math.max(r5, r7) + 1;
        r6.j = r8;
        if (r2 == null) goto L15;
        r4 = r2.j;
    L15:
        r0.j = Math.max(r8, r4) + 1;
        return;
    L11:
        r7 = 0;
        goto L12
    L8:
        r5 = 0;
        goto L9
    }

    private static int secondaryHash(int r2) {
        int r3 = r2 ^ ((r2 >>> 20) ^ (r2 >>> 12));
        int r0 = (r3 >>> 7) ^ r3;
        return (r3 >>> 4) ^ r0;
    }

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.table, null);
        this.size = 0;
        this.modCount++;
        g<K, V> r0 = this.header;
        g<K, V> r2 = r0.d;
    L3:
        if (r2 == r0) goto L5;
        g<K, V> r3 = r2.d;
        r2.f = null;
        r2.d = null;
        r2 = r3;
        goto L3
    L5:
        r0.f = r0;
        r0.d = r0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object r1) {
        if (findByObject(r1) == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        LinkedHashTreeMap<K, V>.d r0 = this.entrySet;
        if (r0 != null) goto L7;
        LinkedHashTreeMap<K, V>.d r1 = new d(this);
        this.entrySet = r1;
        return r1;
    L7:
        return r0;
    }

    g<K, V> find(K r13, boolean r14) {
        Comparator<? super K> r0 = this.comparator;
        g<K, V>[] r1 = this.table;
        int r6 = secondaryHash(r13.hashCode());
        int r2 = (r1.length - 1) & r6;
        g<K, V> r3 = r1[r2];
        if (r3 != null) goto L5;
        g<K, V> r10 = r3;
        int r11 = 0;
    L21:
        if (r14 == true) goto L23;
        return null;
    L23:
        g<K, V> r7 = this.header;
        if (r10 == null) goto L26;
        g<K, V> r15 = new g(r10, r13, r6, r7, r7.f);
        if (r11 >= 0) goto L36;
        r10.b = r15;
    L37:
        rebalance(r10, true);
    L38:
        int r16 = this.size;
        this.size = r16 + 1;
        if (r16 <= this.threshold) goto L41;
        doubleCapacity();
    L41:
        this.modCount++;
        return r15;
    L36:
        r10.c = r15;
        goto L37
    L26:
        if (r0 == NATURAL_ORDER) goto L28;
    L32:
        r15 = new g(r10, r13, r6, r7, r7.f);
        r1[r2] = r15;
        goto L38
    L28:
        if ((r13 instanceof Comparable) == true) goto L32;
        throw new ClassCastException(r13.getClass().getName() + " is not Comparable");
    L5:
        if (r0 != NATURAL_ORDER) goto L7;
        Comparable r5 = (Comparable) r13;
    L8:
        K r8 = r3.g;
        if (r5 == null) goto L11;
        int r9 = r5.compareTo(r8);
    L12:
        if (r9 == 0) goto L13;
        if (r9 >= 0) goto L16;
        g<K, V> r12 = r3.b;
    L17:
        if (r12 == null) goto L18;
        r3 = r12;
        goto L8
    L18:
        r10 = r3;
        r11 = r9;
        goto L21
    L16:
        r12 = r3.c;
        goto L17
    L13:
        return r3;
    L11:
        r9 = r0.compare(r13, r8);
        goto L12
    L7:
        r5 = null;
        goto L8
    }

    g<K, V> findByEntry(Map.Entry<?, ?> r3) {
        g<K, V> r0 = findByObject(r3.getKey());
        if (r0 != null) goto L5;
    L7:
        boolean r4 = false;
    L8:
        if (r4 == true) goto L12;
        return null;
    L12:
        return r0;
    L5:
        if (equal(r0.i, r3.getValue()) == false) goto L7;
        r4 = true;
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    g<K, V> findByObject(Object r3) {
        if (r3 != 0) goto L8;
        return null;
    L8:
        return find(r3, false);
    L11:
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object r1) {
        g<K, V> r2 = findByObject(r1);
        if (r2 != null) goto L7;
        return null;
    L7:
        return r2.i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        LinkedHashTreeMap<K, V>.e r0 = this.keySet;
        if (r0 != null) goto L7;
        LinkedHashTreeMap<K, V>.e r1 = new e(this);
        this.keySet = r1;
        return r1;
    L7:
        return r0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K r2, V r3) {
        if (r2 == null) goto L6;
        g<K, V> r4 = find(r2, true);
        V r0 = r4.i;
        r4.i = r3;
        return r0;
    L6:
        throw new NullPointerException("key == null");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object r1) {
        g<K, V> r2 = removeInternalByKey(r1);
        if (r2 != null) goto L7;
        return null;
    L7:
        return r2.i;
    }

    void removeInternal(g<K, V> r6, boolean r7) {
        if (r7 == false) goto L5;
        g<K, V> r8 = r6.f;
        r8.d = r6.d;
        r6.d.f = r8;
        r6.f = null;
        r6.d = null;
    L5:
        g<K, V> r9 = r6.b;
        g<K, V> r1 = r6.c;
        g<K, V> r2 = r6.a;
        int r3 = 0;
        if (r9 == null) goto L21;
        if (r1 == null) goto L21;
        if (r9.j <= r1.j) goto L11;
        g<K, V> r10 = r9.b();
    L12:
        removeInternal(r10, false);
        g<K, V> r4 = r6.b;
        if (r4 == null) goto L15;
        int r5 = r4.j;
        r10.b = r4;
        r4.a = r10;
        r6.b = null;
    L16:
        g<K, V> r11 = r6.c;
        if (r11 == null) goto L19;
        r3 = r11.j;
        r10.c = r11;
        r11.a = r10;
        r6.c = null;
    L19:
        r10.j = Math.max(r5, r3) + 1;
        replaceInParent(r6, r10);
        return;
    L15:
        r5 = 0;
        goto L16
    L11:
        r10 = r1.a();
    L21:
        if (r9 == null) goto L23;
        replaceInParent(r6, r9);
        r6.b = null;
    L26:
        rebalance(r2, false);
        this.size--;
        this.modCount++;
        return;
    L23:
        if (r1 == null) goto L25;
        replaceInParent(r6, r1);
        r6.c = null;
        goto L26
    L25:
        replaceInParent(r6, null);
        goto L26
    }

    g<K, V> removeInternalByKey(Object r2) {
        g<K, V> r3 = findByObject(r2);
        if (r3 == null) goto L5;
        removeInternal(r3, true);
    L5:
        return r3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }
}
