package com.google.protobuf;

import com.huawei.hms.framework.common.ContainerUtils;
import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
class f1<K extends Comparable<K>, V> extends AbstractMap<K, V> {
    private List<f1<K, V>.e> entryList;
    private boolean isImmutable;
    private volatile f1<K, V>.c lazyDescendingEntrySet;
    private volatile f1<K, V>.g lazyEntrySet;
    private final int maxArraySize;
    private Map<K, V> overflowEntries;
    private Map<K, V> overflowEntriesDescending;

    /* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
    class a<FieldDescriptorType> extends f1<FieldDescriptorType, Object> {
        a(int r2) {
            super(r2, null);
        }

        @Override // com.google.protobuf.f1
        public void makeImmutable() {
            if (isImmutable() == true) goto L17;
            int r0 = 0;
        L6:
            if (r0 >= getNumArrayEntries()) goto L11;
            Map.Entry<FieldDescriptorType, Object> r1 = getArrayEntryAt(r0);
            if (((t.c) r1.getKey()).isRepeated() == false) goto L10;
            r1.setValue(Collections.unmodifiableList((List) r1.getValue()));
        L10:
            r0 = r0 + 1;
            goto L6
        L11:
            Iterator<Map.Entry<FieldDescriptorType, Object>> r2 = getOverflowEntries().iterator();
        L13:
            if (r2.hasNext() == false) goto L17;
            Map.Entry<FieldDescriptorType, Object> r3 = r2.next();
            if (((t.c) r3.getKey()).isRepeated() == false) goto L13;
            r3.setValue(Collections.unmodifiableList((List) r3.getValue()));
        L17:
            super.makeImmutable();
        }

        @Override // com.google.protobuf.f1, java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object r1, Object r2) {
            return super.put((Comparable) r1, r2);
        }
    }

    private class b implements Iterator<Map.Entry<K, V>> {
        private Iterator<Map.Entry<K, V>> lazyOverflowIterator;
        private int pos;
        final /* synthetic */ f1 this$0;

        private b(f1 r1) {
            this.this$0 = r1;
            this.pos = f1.access$600(r1).size();
        }

        /* synthetic */ b(f1 r1, a r2) {
            this(r1);
        }

        private Iterator<Map.Entry<K, V>> getOverflowIterator() {
            if (this.lazyOverflowIterator != null) goto L6;
            this.lazyOverflowIterator = f1.access$900(this.this$0).entrySet().iterator();
        L6:
            return this.lazyOverflowIterator;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int r0 = this.pos;
            if (r0 <= 0) goto L7;
            if (r0 > f1.access$600(this.this$0).size()) goto L7;
        L8:
            return true;
        L7:
            if (getOverflowIterator().hasNext() == true) goto L8;
            return false;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return next();
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            if (getOverflowIterator().hasNext() == false) goto L7;
            Map.Entry<K, V> r0 = getOverflowIterator().next();
        L6:
            return r0;
        L7:
            List r1 = f1.access$600(this.this$0);
            int r2 = this.pos - 1;
            this.pos = r2;
            r0 = (Map.Entry<K, V>) r1.get(r2);
            goto L6
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    private class c extends f1<K, V>.g {
        final /* synthetic */ f1 this$0;

        private c(f1 r2) {
            this.this$0 = r2;
            super(r2, null);
        }

        /* synthetic */ c(f1 r1, a r2) {
            this(r1);
        }

        @Override // com.google.protobuf.f1.g, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new b(this.this$0, null);
        }
    }

    private static class d {
        private static final Iterable<Object> ITERABLE = null;
        private static final Iterator<Object> ITERATOR = null;

        class a implements Iterator<Object> {
            a() {
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return false;
            }

            @Override // java.util.Iterator
            public Object next() {
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        }

        class b implements Iterable<Object> {
            b() {
            }

            @Override // java.lang.Iterable
            public Iterator<Object> iterator() {
                return d.access$1000();
            }
        }

        static {
            ITERATOR = new a();
            ITERABLE = new b();
        }

        private d() {
        }

        static /* synthetic */ Iterator access$1000() {
            return ITERATOR;
        }

        static <T> Iterable<T> iterable() {
            return (Iterable<T>) ITERABLE;
        }
    }

    private class e implements Map.Entry<K, V>, Comparable<f1<K, V>.e> {
        private final K key;
        final /* synthetic */ f1 this$0;
        private V value;

        e(f1 r1, K r2, V r3) {
            this.this$0 = r1;
            this.key = r2;
            this.value = r3;
        }

        e(f1 r2, Map.Entry<K, V> r3) {
            this(r2, r3.getKey(), r3.getValue());
        }

        private boolean equals(Object r1, Object r2) {
            if (r1 != null) goto L7;
            if (r2 != null) goto L5;
            return true;
        L5:
            return false;
        L7:
            return r1.equals(r2);
        }

        public int compareTo(f1<K, V>.e r2) {
            return getKey().compareTo(r2.getKey());
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object r1) {
            return compareTo((e) r1);
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof Map.Entry) == true) goto L8;
            return false;
        L8:
            Map.Entry r6 = (Map.Entry) r5;
            if (equals(this.key, r6.getKey()) == true) goto L11;
        L13:
            return false;
        L11:
            if (equals(this.value, r6.getValue()) == false) goto L13;
            return true;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.key;
        }

        @Override // java.util.Map.Entry
        public /* bridge */ /* synthetic */ Object getKey() {
            return getKey();
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.value;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K r0 = this.key;
            int r1 = 0;
            if (r0 != null) goto L5;
            int r2 = 0;
        L6:
            V r3 = this.value;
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
            f1.access$300(this.this$0);
            V r0 = this.value;
            this.value = r2;
            return r0;
        }

        public String toString() {
            return this.key + ContainerUtils.KEY_VALUE_DELIMITER + this.value;
        }
    }

    private class f implements Iterator<Map.Entry<K, V>> {
        private Iterator<Map.Entry<K, V>> lazyOverflowIterator;
        private boolean nextCalledBeforeRemove;
        private int pos;
        final /* synthetic */ f1 this$0;

        private f(f1 r1) {
            this.this$0 = r1;
            this.pos = -1;
        }

        /* synthetic */ f(f1 r1, a r2) {
            this(r1);
        }

        private Iterator<Map.Entry<K, V>> getOverflowIterator() {
            if (this.lazyOverflowIterator != null) goto L6;
            this.lazyOverflowIterator = f1.access$700(this.this$0).entrySet().iterator();
        L6:
            return this.lazyOverflowIterator;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if ((this.pos + 1) >= f1.access$600(this.this$0).size()) goto L5;
            return true;
        L5:
            if (f1.access$700(this.this$0).isEmpty() == false) goto L7;
        L9:
            return false;
        L7:
            if (getOverflowIterator().hasNext() == false) goto L9;
            return true;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return next();
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            this.nextCalledBeforeRemove = true;
            int r1 = this.pos + 1;
            this.pos = r1;
            if (r1 >= f1.access$600(this.this$0).size()) goto L7;
            Map.Entry<K, V> r0 = (Map.Entry<K, V>) f1.access$600(this.this$0).get(this.pos);
        L6:
            return r0;
        L7:
            r0 = getOverflowIterator().next();
            goto L6
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.nextCalledBeforeRemove == false) goto L10;
            this.nextCalledBeforeRemove = false;
            f1.access$300(this.this$0);
            if (this.pos >= f1.access$600(this.this$0).size()) goto L7;
            f1 r0 = this.this$0;
            int r1 = this.pos;
            this.pos = r1 - 1;
            f1.access$800(r0, r1);
            return;
        L7:
            getOverflowIterator().remove();
            return;
        L10:
            throw new IllegalStateException("remove() was called before next()");
        }
    }

    private class g extends AbstractSet<Map.Entry<K, V>> {
        final /* synthetic */ f1 this$0;

        private g(f1 r1) {
            this.this$0 = r1;
        }

        /* synthetic */ g(f1 r1, a r2) {
            this(r1);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public /* bridge */ /* synthetic */ boolean add(Object r1) {
            return add((Map.Entry) r1);
        }

        public boolean add(Map.Entry<K, V> r3) {
            if (contains(r3) == true) goto L6;
            this.this$0.put(r3.getKey(), r3.getValue());
            return true;
        L6:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.this$0.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object r3) {
            Map.Entry r4 = (Map.Entry) r3;
            Object r0 = this.this$0.get(r4.getKey());
            Object r5 = r4.getValue();
            if (r0 == r5) goto L9;
            if (r0 != null) goto L6;
        L8:
            return false;
        L6:
            if (r0.equals(r5) == false) goto L8;
        L9:
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new f(this.this$0, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object r2) {
            Map.Entry r3 = (Map.Entry) r2;
            if (contains(r3) == false) goto L6;
            this.this$0.remove(r3.getKey());
            return true;
        L6:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.this$0.size();
        }
    }

    private f1(int r1) {
        this.maxArraySize = r1;
        this.entryList = Collections.emptyList();
        this.overflowEntries = Collections.emptyMap();
        this.overflowEntriesDescending = Collections.emptyMap();
    }

    /* synthetic */ f1(int r1, a r2) {
        this(r1);
    }

    static /* synthetic */ void access$300(f1 r0) {
        r0.checkMutable();
    }

    static /* synthetic */ List access$600(f1 r0) {
        return r0.entryList;
    }

    static /* synthetic */ Map access$700(f1 r0) {
        return r0.overflowEntries;
    }

    static /* synthetic */ Object access$800(f1 r0, int r1) {
        return r0.removeArrayEntryAt(r1);
    }

    static /* synthetic */ Map access$900(f1 r0) {
        return r0.overflowEntriesDescending;
    }

    private int binarySearchInArray(K r5) {
        int r0 = this.entryList.size() - 1;
        if (r0 < 0) goto L10;
        int r1 = r5.compareTo(this.entryList.get(r0).getKey());
        if (r1 > 0) goto L7;
        if (r1 != 0) goto L10;
        return r0;
    L7:
        return -(r0 + 2);
    L10:
        int r2 = 0;
    L11:
        if (r2 > r0) goto L19;
        int r3 = (r2 + r0) / 2;
        int r4 = r5.compareTo(this.entryList.get(r3).getKey());
        if (r4 < 0) goto L14;
        if (r4 <= 0) goto L17;
        r2 = r3 + 1;
        goto L11
    L17:
        return r3;
    L14:
        r0 = r3 - 1;
        goto L11
    L19:
        return -(r2 + 1);
    }

    private void checkMutable() {
        if (this.isImmutable == true) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    private void ensureEntryArrayMutable() {
        checkMutable();
        if (this.entryList.isEmpty() == true) goto L5;
        return;
    L5:
        if ((this.entryList instanceof ArrayList) == true) goto L9;
        this.entryList = new ArrayList(this.maxArraySize);
        return;
    }

    private SortedMap<K, V> getOverflowEntriesMutable() {
        checkMutable();
        if (this.overflowEntries.isEmpty() == false) goto L8;
        if ((this.overflowEntries instanceof TreeMap) == true) goto L8;
        TreeMap r0 = new TreeMap();
        this.overflowEntries = r0;
        this.overflowEntriesDescending = r0.descendingMap();
    L8:
        return (SortedMap) this.overflowEntries;
    }

    static <FieldDescriptorType extends t.c<FieldDescriptorType>> f1<FieldDescriptorType, Object> newFieldMap(int r1) {
        return new a(r1);
    }

    static <K extends Comparable<K>, V> f1<K, V> newInstanceForTest(int r1) {
        return new f1(r1);
    }

    private V removeArrayEntryAt(int r5) {
        checkMutable();
        V r6 = this.entryList.remove(r5).getValue();
        if (this.overflowEntries.isEmpty() == true) goto L5;
        Iterator<Map.Entry<K, V>> r0 = getOverflowEntriesMutable().entrySet().iterator();
        this.entryList.add(new e(this, r0.next()));
        r0.remove();
    L5:
        return r6;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        checkMutable();
        if (this.entryList.isEmpty() == true) goto L6;
        this.entryList.clear();
    L6:
        if (this.overflowEntries.isEmpty() == true) goto L9;
        this.overflowEntries.clear();
        return;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object r2) {
        Comparable r3 = (Comparable) r2;
        if (binarySearchInArray(r3) < 0) goto L5;
    L8:
        return true;
    L5:
        if (this.overflowEntries.containsKey(r3) == true) goto L8;
        return false;
    }

    Set<Map.Entry<K, V>> descendingEntrySet() {
        if (this.lazyDescendingEntrySet != null) goto L6;
        this.lazyDescendingEntrySet = new c(this, null);
    L6:
        return this.lazyDescendingEntrySet;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.lazyEntrySet != null) goto L6;
        this.lazyEntrySet = new g(this, null);
    L6:
        return this.lazyEntrySet;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof f1) == false) goto L8;
        f1 r9 = (f1) r8;
        int r1 = size();
        if (r1 == r9.size()) goto L12;
        return false;
    L12:
        int r2 = getNumArrayEntries();
        if (r2 != r9.getNumArrayEntries()) goto L15;
        int r4 = 0;
    L17:
        if (r4 >= r2) goto L22;
        if (getArrayEntryAt(r4).equals(r9.getArrayEntryAt(r4)) == false) goto L20;
        r4 = r4 + 1;
        goto L17
    L20:
        return false;
    L22:
        if (r2 != r1) goto L24;
        return true;
    L24:
        return this.overflowEntries.equals(r9.overflowEntries);
    L15:
        return entrySet().equals(r9.entrySet());
    L8:
        return super.equals(r8);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object r2) {
        Comparable r3 = (Comparable) r2;
        int r0 = binarySearchInArray(r3);
        if (r0 < 0) goto L7;
        return this.entryList.get(r0).getValue();
    L7:
        return this.overflowEntries.get(r3);
    }

    public Map.Entry<K, V> getArrayEntryAt(int r2) {
        return this.entryList.get(r2);
    }

    public int getNumArrayEntries() {
        return this.entryList.size();
    }

    public int getNumOverflowEntries() {
        return this.overflowEntries.size();
    }

    public Iterable<Map.Entry<K, V>> getOverflowEntries() {
        if (this.overflowEntries.isEmpty() == false) goto L6;
        return d.iterable();
    L6:
        return this.overflowEntries.entrySet();
    }

    Iterable<Map.Entry<K, V>> getOverflowEntriesDescending() {
        if (this.overflowEntriesDescending.isEmpty() == false) goto L6;
        return d.iterable();
    L6:
        return this.overflowEntriesDescending.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int r0 = getNumArrayEntries();
        int r1 = 0;
        int r2 = 0;
    L3:
        if (r1 >= r0) goto L6;
        r2 = r2 + this.entryList.get(r1).hashCode();
        r1 = r1 + 1;
        goto L3
    L6:
        if (getNumOverflowEntries() > 0) goto L8;
        return r2;
    L8:
        return r2 + this.overflowEntries.hashCode();
    }

    public boolean isImmutable() {
        return this.isImmutable;
    }

    public void makeImmutable() {
        if (this.isImmutable == false) goto L5;
        return;
    L5:
        if (this.overflowEntries.isEmpty() == false) goto L7;
        Map<K, V> r0 = Collections.emptyMap();
    L8:
        this.overflowEntries = r0;
        if (this.overflowEntriesDescending.isEmpty() == false) goto L11;
        Map<K, V> r1 = Collections.emptyMap();
    L12:
        this.overflowEntriesDescending = r1;
        this.isImmutable = true;
        return;
    L11:
        r1 = Collections.unmodifiableMap(this.overflowEntriesDescending);
        goto L12
    L7:
        r0 = Collections.unmodifiableMap(this.overflowEntries);
        goto L8
    }

    public V put(K r5, V r6) {
        checkMutable();
        int r0 = binarySearchInArray(r5);
        if (r0 >= 0) goto L5;
        ensureEntryArrayMutable();
        int r1 = -(r0 + 1);
        if (r1 >= this.maxArraySize) goto L9;
        int r2 = this.entryList.size();
        int r3 = this.maxArraySize;
        if (r2 != r3) goto L13;
        f1<K, V>.e r4 = this.entryList.remove(r3 - 1);
        getOverflowEntriesMutable().put(r4.getKey(), r4.getValue());
    L13:
        this.entryList.add(r1, new e(this, r5, r6));
        return null;
    L9:
        return getOverflowEntriesMutable().put(r5, r6);
    L5:
        return this.entryList.get(r0).setValue(r6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ Object put(Object r1, Object r2) {
        return put((Comparable) r1, r2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object r2) {
        checkMutable();
        Comparable r3 = (Comparable) r2;
        int r0 = binarySearchInArray(r3);
        if (r0 < 0) goto L7;
        return removeArrayEntryAt(r0);
    L7:
        if (this.overflowEntries.isEmpty() == false) goto L11;
        return null;
    L11:
        return this.overflowEntries.remove(r3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.entryList.size() + this.overflowEntries.size();
    }
}
