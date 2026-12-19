package com.google.gson.internal;

import com.huawei.hms.framework.common.ContainerUtils;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class LinkedTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Comparator<Comparable> NATURAL_ORDER = null;
    Comparator<? super K> comparator;
    private LinkedTreeMap<K, V>.b entrySet;
    final e<K, V> header;
    private LinkedTreeMap<K, V>.c keySet;
    int modCount;
    e<K, V> root;
    int size;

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

    class b extends AbstractSet<Map.Entry<K, V>> {
        final /* synthetic */ LinkedTreeMap a;

        class a extends LinkedTreeMap<K, V>.d<Map.Entry<K, V>> {
            final /* synthetic */ b f;

            a(b r1) {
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

        b(LinkedTreeMap r1) {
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
            e<K, V> r4 = this.a.findByEntry((Map.Entry) r3);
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

    final class c extends AbstractSet<K> {
        final /* synthetic */ LinkedTreeMap a;

        class a extends LinkedTreeMap<K, V>.d<K> {
            final /* synthetic */ c f;

            a(c r1) {
                this.f = r1;
                super(r1.a);
            }

            @Override // java.util.Iterator
            public K next() {
                return a().g;
            }
        }

        c(LinkedTreeMap r1) {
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

    private abstract class d<T> implements Iterator<T> {
        e<K, V> a;
        e<K, V> b;
        int c;
        final /* synthetic */ LinkedTreeMap d;

        d(LinkedTreeMap r2) {
            this.d = r2;
            this.a = r2.header.d;
            this.c = r2.modCount;
        }

        final e<K, V> a() {
            e<K, V> r0 = this.a;
            LinkedTreeMap r1 = this.d;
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
            e<K, V> r0 = this.b;
            if (r0 == null) goto L7;
            this.d.removeInternal(r0, true);
            this.b = null;
            this.c = this.d.modCount;
            return;
        L7:
            throw new IllegalStateException();
        }
    }

    static final class e<K, V> implements Map.Entry<K, V> {
        e<K, V> a;
        e<K, V> b;
        e<K, V> c;
        e<K, V> d;
        e<K, V> f;
        final K g;
        V h;
        int i;

        e() {
            this.f = this;
            this.d = this;
        }

        e(e<K, V> r1, K r2, e<K, V> r3, e<K, V> r4) {
            this.a = r1;
            this.g = r2;
            this.i = 1;
            this.d = r3;
            this.f = r4;
            r4.d = this;
            r3.f = this;
        }

        public e<K, V> a() {
            e<K, V> r0 = this.b;
            e<K, V> r1 = this;
        L3:
            if (r0 == null) goto L5;
            r1 = r0;
            r0 = r0.b;
            goto L3
        L5:
            return r1;
        }

        public e<K, V> b() {
            e<K, V> r0 = this.c;
            e<K, V> r1 = this;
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
            V r1 = this.h;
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
            return this.h;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K r0 = this.g;
            int r1 = 0;
            if (r0 != null) goto L5;
            int r2 = 0;
        L6:
            V r3 = this.h;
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
            V r0 = this.h;
            this.h = r2;
            return r0;
        }

        public String toString() {
            return this.g + ContainerUtils.KEY_VALUE_DELIMITER + this.h;
        }
    }

    static {
        NATURAL_ORDER = new a();
    }

    public LinkedTreeMap() {
        this(NATURAL_ORDER);
    }

    public LinkedTreeMap(Comparator<? super K> r2) {
        this.header = new e();
        if (r2 != null) goto L6;
        r2 = NATURAL_ORDER;
    L6:
        this.comparator = r2;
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

    private void rebalance(e<K, V> r8, boolean r9) {
    L2:
        if (r8 == null) goto L52;
        e<K, V> r0 = r8.b;
        e<K, V> r1 = r8.c;
        int r2 = 0;
        if (r0 == null) goto L6;
        int r3 = r0.i;
    L7:
        if (r1 == null) goto L9;
        int r4 = r1.i;
    L10:
        int r5 = r3 - r4;
        if (r5 != (-2)) goto L28;
        e<K, V> r6 = r1.b;
        e<K, V> r7 = r1.c;
        if (r7 == null) goto L15;
        int r10 = r7.i;
    L16:
        if (r6 == null) goto L18;
        r2 = r6.i;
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
        e<K, V> r12 = r0.b;
        e<K, V> r13 = r0.c;
        if (r13 == null) goto L32;
        int r14 = r13.i;
    L33:
        if (r12 == null) goto L35;
        r2 = r12.i;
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
        r8.i = r3 + 1;
        if (r9 == false) goto L51;
        return;
    L48:
        r8.i = Math.max(r3, r4) + 1;
        if (r9 == true) goto L51;
        return;
    L9:
        r4 = 0;
        goto L10
    L6:
        r3 = 0;
        goto L7
    }

    private void replaceInParent(e<K, V> r3, e<K, V> r4) {
        e<K, V> r0 = r3.a;
        r3.a = null;
        if (r4 == null) goto L5;
        r4.a = r0;
    L5:
        if (r0 != null) goto L7;
        this.root = r4;
        return;
    L7:
        if (r0.b != r3) goto L9;
        r0.b = r4;
        return;
    L9:
        r0.c = r4;
    }

    private void rotateLeft(e<K, V> r6) {
        e<K, V> r0 = r6.b;
        e<K, V> r1 = r6.c;
        e<K, V> r2 = r1.b;
        e<K, V> r3 = r1.c;
        r6.c = r2;
        if (r2 == null) goto L5;
        r2.a = r6;
    L5:
        replaceInParent(r6, r1);
        r1.b = r6;
        r6.a = r1;
        int r4 = 0;
        if (r0 == null) goto L8;
        int r5 = r0.i;
    L9:
        if (r2 == null) goto L11;
        int r7 = r2.i;
    L12:
        int r8 = Math.max(r5, r7) + 1;
        r6.i = r8;
        if (r3 == null) goto L15;
        r4 = r3.i;
    L15:
        r1.i = Math.max(r8, r4) + 1;
        return;
    L11:
        r7 = 0;
        goto L12
    L8:
        r5 = 0;
        goto L9
    }

    private void rotateRight(e<K, V> r6) {
        e<K, V> r0 = r6.b;
        e<K, V> r1 = r6.c;
        e<K, V> r2 = r0.b;
        e<K, V> r3 = r0.c;
        r6.b = r3;
        if (r3 == null) goto L5;
        r3.a = r6;
    L5:
        replaceInParent(r6, r0);
        r0.c = r6;
        r6.a = r0;
        int r4 = 0;
        if (r1 == null) goto L8;
        int r5 = r1.i;
    L9:
        if (r3 == null) goto L11;
        int r7 = r3.i;
    L12:
        int r8 = Math.max(r5, r7) + 1;
        r6.i = r8;
        if (r2 == null) goto L15;
        r4 = r2.i;
    L15:
        r0.i = Math.max(r8, r4) + 1;
        return;
    L11:
        r7 = 0;
        goto L12
    L8:
        r5 = 0;
        goto L9
    }

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.root = null;
        this.size = 0;
        this.modCount++;
        e<K, V> r0 = this.header;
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
        LinkedTreeMap<K, V>.b r0 = this.entrySet;
        if (r0 != null) goto L7;
        LinkedTreeMap<K, V>.b r1 = new b(this);
        this.entrySet = r1;
        return r1;
    L7:
        return r0;
    }

    e<K, V> find(K r7, boolean r8) {
        Comparator<? super K> r0 = this.comparator;
        e<K, V> r1 = this.root;
        if (r1 != null) goto L5;
        int r4 = 0;
    L21:
        if (r8 == true) goto L23;
        return null;
    L23:
        e<K, V> r9 = this.header;
        if (r1 == null) goto L26;
        e<K, V> r2 = new e(r1, r7, r9, r9.f);
        if (r4 >= 0) goto L36;
        r1.b = r2;
    L37:
        rebalance(r1, true);
    L38:
        this.size++;
        this.modCount++;
        return r2;
    L36:
        r1.c = r2;
        goto L37
    L26:
        if (r0 == NATURAL_ORDER) goto L28;
    L32:
        r2 = new e(r1, r7, r9, r9.f);
        this.root = r2;
        goto L38
    L28:
        if ((r7 instanceof Comparable) == true) goto L32;
        throw new ClassCastException(r7.getClass().getName() + " is not Comparable");
    L5:
        if (r0 != NATURAL_ORDER) goto L7;
        Comparable r3 = (Comparable) r7;
    L8:
        K r5 = r1.g;
        if (r3 == null) goto L11;
        r4 = r3.compareTo(r5);
    L12:
        if (r4 == 0) goto L13;
        if (r4 >= 0) goto L16;
        e<K, V> r6 = r1.b;
    L17:
        if (r6 == null) goto L21;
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

    e<K, V> findByEntry(Map.Entry<?, ?> r3) {
        e<K, V> r0 = findByObject(r3.getKey());
        if (r0 != null) goto L5;
    L7:
        boolean r4 = false;
    L8:
        if (r4 == true) goto L12;
        return null;
    L12:
        return r0;
    L5:
        if (equal(r0.h, r3.getValue()) == false) goto L7;
        r4 = true;
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    e<K, V> findByObject(Object r3) {
        if (r3 != 0) goto L8;
        return null;
    L8:
        return find(r3, false);
    L11:
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object r1) {
        e<K, V> r2 = findByObject(r1);
        if (r2 != null) goto L7;
        return null;
    L7:
        return r2.h;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        LinkedTreeMap<K, V>.c r0 = this.keySet;
        if (r0 != null) goto L7;
        LinkedTreeMap<K, V>.c r1 = new c(this);
        this.keySet = r1;
        return r1;
    L7:
        return r0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K r2, V r3) {
        if (r2 == null) goto L6;
        e<K, V> r4 = find(r2, true);
        V r0 = r4.h;
        r4.h = r3;
        return r0;
    L6:
        throw new NullPointerException("key == null");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object r1) {
        e<K, V> r2 = removeInternalByKey(r1);
        if (r2 != null) goto L7;
        return null;
    L7:
        return r2.h;
    }

    void removeInternal(e<K, V> r6, boolean r7) {
        if (r7 == false) goto L4;
        e<K, V> r8 = r6.f;
        r8.d = r6.d;
        r6.d.f = r8;
    L4:
        e<K, V> r9 = r6.b;
        e<K, V> r0 = r6.c;
        e<K, V> r1 = r6.a;
        int r2 = 0;
        if (r9 == null) goto L20;
        if (r0 == null) goto L20;
        if (r9.i <= r0.i) goto L10;
        e<K, V> r10 = r9.b();
    L11:
        removeInternal(r10, false);
        e<K, V> r3 = r6.b;
        if (r3 == null) goto L14;
        int r4 = r3.i;
        r10.b = r3;
        r3.a = r10;
        r6.b = null;
    L15:
        e<K, V> r5 = r6.c;
        if (r5 == null) goto L18;
        r2 = r5.i;
        r10.c = r5;
        r5.a = r10;
        r6.c = null;
    L18:
        r10.i = Math.max(r4, r2) + 1;
        replaceInParent(r6, r10);
        return;
    L14:
        r4 = 0;
        goto L15
    L10:
        r10 = r0.a();
    L20:
        if (r9 == null) goto L22;
        replaceInParent(r6, r9);
        r6.b = null;
    L25:
        rebalance(r1, false);
        this.size--;
        this.modCount++;
        return;
    L22:
        if (r0 == null) goto L24;
        replaceInParent(r6, r0);
        r6.c = null;
        goto L25
    L24:
        replaceInParent(r6, null);
        goto L25
    }

    e<K, V> removeInternalByKey(Object r2) {
        e<K, V> r3 = findByObject(r2);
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
