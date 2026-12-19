package com.tradplus.ads.common.serialization.util;

import com.huawei.hms.framework.common.ContainerUtils;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Random;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class AntiCollisionHashMap<K, V> extends AbstractMap<K, V> implements Cloneable, Serializable {
    private static final long serialVersionUID = 362498820763181265L;
    private transient Set<Map.Entry<K, V>> entrySet;
    volatile transient Set<K> keySet;
    final float loadFactor;
    volatile transient int modCount;
    final int random;
    transient int size;
    transient Entry<K, V>[] table;
    int threshold;
    volatile transient Collection<V> values;

    /* JADX INFO: renamed from: com.tradplus.ads.common.serialization.util.AntiCollisionHashMap$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static class Entry<K, V> implements Map.Entry<K, V> {
        final int hash;
        final K key;
        Entry<K, V> next;
        V value;

        Entry(int r1, K r2, V r3, Entry<K, V> r4) {
            this.value = r3;
            this.next = r4;
            this.key = r2;
            this.hash = r1;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object r4) {
            if ((r4 instanceof Map.Entry) == true) goto L5;
            return false;
        L5:
            Map.Entry r5 = (Map.Entry) r4;
            K r0 = getKey();
            Object r2 = r5.getKey();
            if (r0 == r2) goto L10;
            if (r0 != null) goto L9;
        L16:
            return false;
        L9:
            if (r0.equals(r2) == false) goto L16;
        L10:
            V r1 = getValue();
            Object r6 = r5.getValue();
            if (r1 == r6) goto L17;
            if (r1 == null) goto L16;
            if (r1.equals(r6) == false) goto L16;
            return true;
        L17:
            return true;
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.key;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.value;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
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
        public final V setValue(V r2) {
            V r0 = this.value;
            this.value = r2;
            return r0;
        }

        public final String toString() {
            return getKey() + ContainerUtils.KEY_VALUE_DELIMITER + getValue();
        }
    }

    private final class EntryIterator extends AntiCollisionHashMap<K, V>.HashIterator<Map.Entry<K, V>> {
        final /* synthetic */ AntiCollisionHashMap this$0;

        private EntryIterator(AntiCollisionHashMap r1) {
            this.this$0 = r1;
            super(r1);
        }

        /* synthetic */ EntryIterator(AntiCollisionHashMap r1, AnonymousClass1 r2) {
            this(r1);
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return next();
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            return nextEntry();
        }
    }

    private final class EntrySet extends AbstractSet<Map.Entry<K, V>> {
        final /* synthetic */ AntiCollisionHashMap this$0;

        private EntrySet(AntiCollisionHashMap r1) {
            this.this$0 = r1;
        }

        /* synthetic */ EntrySet(AntiCollisionHashMap r1, AnonymousClass1 r2) {
            this(r1);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.this$0.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object r4) {
            if ((r4 instanceof Map.Entry) == true) goto L5;
            return false;
        L5:
            Map.Entry r5 = (Map.Entry) r4;
            Entry<K, V> r0 = this.this$0.getEntry(r5.getKey());
            if (r0 != null) goto L8;
            return false;
        L8:
            if (r0.equals(r5) == false) goto L12;
            return true;
        L12:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return this.this$0.newEntryIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object r2) {
            if (this.this$0.removeMapping(r2) == null) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.this$0.size;
        }
    }

    private abstract class HashIterator<E> implements Iterator<E> {
        Entry<K, V> current;
        int expectedModCount;
        int index;
        Entry<K, V> next;
        final /* synthetic */ AntiCollisionHashMap this$0;

        HashIterator(AntiCollisionHashMap r3) {
            this.this$0 = r3;
            this.expectedModCount = r3.modCount;
            if (r3.size <= 0) goto L10;
            Entry<K, V>[] r4 = r3.table;
        L5:
            int r0 = this.index;
            if (r0 >= r4.length) goto L14;
            this.index = r0 + 1;
            Entry<K, V> r1 = r4[r0];
            this.next = r1;
            if (r1 == null) goto L5;
            return;
        L14:
            return;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.next == null) goto L5;
            return true;
        L5:
            return false;
        }

        final Entry<K, V> nextEntry() {
            if (this.this$0.modCount != this.expectedModCount) goto L19;
            Entry<K, V> r0 = this.next;
            if (r0 == null) goto L17;
            Entry<K, V> r1 = r0.next;
            this.next = r1;
            if (r1 != null) goto L14;
            Entry<K, V>[] r2 = this.this$0.table;
        L9:
            int r3 = this.index;
            if (r3 >= r2.length) goto L14;
            this.index = r3 + 1;
            Entry<K, V> r4 = r2[r3];
            this.next = r4;
            if (r4 == null) goto L9;
        L14:
            this.current = r0;
            return r0;
        L17:
            throw new NoSuchElementException();
        L19:
            throw new ConcurrentModificationException();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.current == null) goto L11;
            if (this.this$0.modCount != this.expectedModCount) goto L9;
            K r0 = this.current.key;
            this.current = null;
            this.this$0.removeEntryForKey(r0);
            this.expectedModCount = this.this$0.modCount;
            return;
        L9:
            throw new ConcurrentModificationException();
        L11:
            throw new IllegalStateException();
        }
    }

    private final class KeyIterator extends AntiCollisionHashMap<K, V>.HashIterator<K> {
        final /* synthetic */ AntiCollisionHashMap this$0;

        private KeyIterator(AntiCollisionHashMap r1) {
            this.this$0 = r1;
            super(r1);
        }

        /* synthetic */ KeyIterator(AntiCollisionHashMap r1, AnonymousClass1 r2) {
            this(r1);
        }

        @Override // java.util.Iterator
        public K next() {
            return nextEntry().getKey();
        }
    }

    private final class KeySet extends AbstractSet<K> {
        final /* synthetic */ AntiCollisionHashMap this$0;

        private KeySet(AntiCollisionHashMap r1) {
            this.this$0 = r1;
        }

        /* synthetic */ KeySet(AntiCollisionHashMap r1, AnonymousClass1 r2) {
            this(r1);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.this$0.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object r2) {
            return this.this$0.containsKey(r2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return this.this$0.newKeyIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object r2) {
            if (this.this$0.removeEntryForKey(r2) == null) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.this$0.size;
        }
    }

    private final class ValueIterator extends AntiCollisionHashMap<K, V>.HashIterator<V> {
        final /* synthetic */ AntiCollisionHashMap this$0;

        private ValueIterator(AntiCollisionHashMap r1) {
            this.this$0 = r1;
            super(r1);
        }

        /* synthetic */ ValueIterator(AntiCollisionHashMap r1, AnonymousClass1 r2) {
            this(r1);
        }

        @Override // java.util.Iterator
        public V next() {
            return nextEntry().value;
        }
    }

    private final class Values extends AbstractCollection<V> {
        final /* synthetic */ AntiCollisionHashMap this$0;

        private Values(AntiCollisionHashMap r1) {
            this.this$0 = r1;
        }

        /* synthetic */ Values(AntiCollisionHashMap r1, AnonymousClass1 r2) {
            this(r1);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.this$0.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object r2) {
            return this.this$0.containsValue(r2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return this.this$0.newValueIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.this$0.size;
        }
    }

    public AntiCollisionHashMap() {
        this.keySet = null;
        this.values = null;
        this.random = new Random().nextInt(99999);
        this.entrySet = null;
        this.loadFactor = 0.75f;
        this.threshold = 12;
        this.table = new Entry[16];
        init();
    }

    public AntiCollisionHashMap(int r2) {
        this(r2, 0.75f);
    }

    public AntiCollisionHashMap(int r4, float r5) {
        this.keySet = null;
        this.values = null;
        this.random = new Random().nextInt(99999);
        this.entrySet = null;
        if (r4 < 0) goto L19;
        if (r4 <= 1073741824) goto L8;
        r4 = 1073741824;
    L8:
        if (r5 <= 0.0f) goto L17;
        if (Float.isNaN(r5) == true) goto L17;
        int r0 = 1;
    L12:
        if (r0 >= r4) goto L14;
        r0 = r0 << 1;
        goto L12
    L14:
        this.loadFactor = r5;
        this.threshold = (int) (r0 * r5);
        this.table = new Entry[r0];
        init();
        return;
    L17:
        throw new IllegalArgumentException("Illegal load factor: " + r5);
    L19:
        throw new IllegalArgumentException("Illegal initial capacity: " + r4);
    }

    public AntiCollisionHashMap(Map<? extends K, ? extends V> r4) {
        this(Math.max(((int) (r4.size() / 0.75f)) + 1, 16), 0.75f);
        putAllForCreate(r4);
    }

    private boolean containsNullValue() {
        Entry<K, V>[] r0 = this.table;
        int r2 = 0;
    L4:
        if (r2 >= r0.length) goto L13;
        Entry<K, V> r3 = r0[r2];
    L6:
        if (r3 == null) goto L12;
        if (r3.value == null) goto L9;
        r3 = r3.next;
        goto L6
    L9:
        return true;
    L12:
        r2 = r2 + 1;
        goto L4
    L13:
        return false;
    }

    private Set<Map.Entry<K, V>> entrySet0() {
        Set<Map.Entry<K, V>> r0 = this.entrySet;
        if (r0 != null) goto L7;
        EntrySet r1 = new EntrySet(this, null);
        this.entrySet = r1;
        return r1;
    L7:
        return r0;
    }

    private V getForNullKey() {
        Entry<K, V> r0 = this.table[0];
    L3:
        if (r0 == null) goto L9;
        if (r0.key == null) goto L7;
        r0 = r0.next;
        goto L3
    L7:
        return r0.value;
    L9:
        return null;
    }

    static int hash(int r2) {
        int r3 = r2 * r2;
        int r4 = r3 ^ ((r3 >>> 20) ^ (r3 >>> 12));
        int r0 = (r4 >>> 7) ^ r4;
        return (r4 >>> 4) ^ r0;
    }

    private int hashString(String r4) {
        int r0 = this.random * (-2128831035);
        int r1 = 0;
    L4:
        if (r1 >= r4.length()) goto L7;
        r0 = (r0 * 16777619) ^ r4.charAt(r1);
        r1 = r1 + 1;
        goto L4
    L7:
        return ((r0 >> 1) ^ r0) & (-2023358765);
    }

    static int indexFor(int r0, int r1) {
        return r0 & (r1 - 1);
    }

    private void putAllForCreate(Map<? extends K, ? extends V> r3) {
        Iterator<Map.Entry<? extends K, ? extends V>> r4 = r3.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        Map.Entry<? extends K, ? extends V> r0 = r4.next();
        putForCreate(r0.getKey(), r0.getValue());
        goto L4
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void putForCreate(K r5, V r6) {
        if (r5 != 0) goto L5;
        int r0 = 0;
    L9:
        int r1 = indexFor(r0, this.table.length);
        Entry<K, V> r2 = this.table[r1];
    L10:
        if (r2 == null) goto L21;
        if (r2.hash != r0) goto L20;
        K r3 = r2.key;
        if (r3 == r5) goto L18;
        if (r5 == 0) goto L20;
        if (r5.equals(r3) == false) goto L20;
    L18:
        r2.value = r6;
        return;
    L20:
        r2 = r2.next;
        goto L10
    L21:
        createEntry(r0, r5, r6, r1);
        return;
    L5:
        if ((r5 instanceof String) == false) goto L7;
        int r4 = hashString((String) r5);
    L8:
        r0 = hash(r4);
        goto L9
    L7:
        r4 = r5.hashCode();
        goto L8
    }

    private V putForNullKey(V r4) {
        Entry<K, V> r0 = this.table[0];
    L3:
        if (r0 == null) goto L9;
        if (r0.key == null) goto L6;
        r0 = r0.next;
        goto L3
    L6:
        V r1 = r0.value;
        r0.value = r4;
        return r1;
    L9:
        this.modCount++;
        addEntry(0, null, r4, 0);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream r5) {
        r5.defaultReadObject();
        this.table = new Entry[r5.readInt()];
        init();
        int r0 = r5.readInt();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        putForCreate(r5.readObject(), r5.readObject());
        r1 = r1 + 1;
        goto L3
    }

    private void writeObject(ObjectOutputStream r4) {
        if (this.size <= 0) goto L5;
        Iterator<Map.Entry<K, V>> r0 = entrySet0().iterator();
    L6:
        r4.defaultWriteObject();
        r4.writeInt(this.table.length);
        r4.writeInt(this.size);
        if (r0 != null) goto L9;
        return;
    L9:
        if (r0.hasNext() == false) goto L13;
        Map.Entry<K, V> r1 = r0.next();
        r4.writeObject(r1.getKey());
        r4.writeObject(r1.getValue());
        goto L9
    L13:
        return;
    L5:
        r0 = null;
        goto L6
    }

    void addEntry(int r4, K r5, V r6, int r7) {
        Entry<K, V>[] r0 = this.table;
        r0[r7] = new Entry(r4, r5, r6, r0[r7]);
        int r8 = this.size;
        this.size = r8 + 1;
        if (r8 < this.threshold) goto L6;
        resize(this.table.length * 2);
        return;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.modCount++;
        Entry<K, V>[] r0 = this.table;
        int r2 = 0;
    L4:
        if (r2 >= r0.length) goto L6;
        r0[r2] = null;
        r2 = r2 + 1;
        goto L4
    L6:
        this.size = 0;
    }

    @Override // java.util.AbstractMap
    public Object clone() {
        AntiCollisionHashMap r1 = (AntiCollisionHashMap) super.clone();     // Catch: CloneNotSupportedException -> L5
    L6:
        r1.table = new Entry[this.table.length];
        r1.entrySet = null;
        r1.modCount = 0;
        r1.size = 0;
        r1.init();
        r1.putAllForCreate(this);
        return r1;
    L5:
        r1 = null;
        goto L6
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object r1) {
        if (getEntry(r1) == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object r6) {
        if (r6 == null) goto L4;
        Entry<K, V>[] r0 = this.table;
        int r2 = 0;
    L7:
        if (r2 >= r0.length) goto L16;
        Entry<K, V> r3 = r0[r2];
    L9:
        if (r3 == null) goto L15;
        if (r6.equals(r3.value) == true) goto L12;
        r3 = r3.next;
        goto L9
    L12:
        return true;
    L15:
        r2 = r2 + 1;
        goto L7
    L16:
        return false;
    L4:
        return containsNullValue();
    }

    void createEntry(int r4, K r5, V r6, int r7) {
        Entry<K, V>[] r0 = this.table;
        r0[r7] = new Entry(r4, r5, r6, r0[r7]);
        this.size++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return entrySet0();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object r4) {
        if (r4 != null) goto L6;
        return getForNullKey();
    L6:
        if ((r4 instanceof String) == false) goto L8;
        int r0 = hashString((String) r4);
    L9:
        int r1 = hash(r0);
        Entry<K, V>[] r2 = this.table;
        Entry<K, V> r3 = r2[indexFor(r1, r2.length)];
    L10:
        if (r3 == null) goto L20;
        if (r3.hash != r1) goto L19;
        K r5 = r3.key;
        if (r5 == r4) goto L18;
        if (r4.equals(r5) == false) goto L19;
    L18:
        return r3.value;
    L19:
        r3 = r3.next;
        goto L10
    L20:
        return null;
    L8:
        r0 = r4.hashCode();
        goto L9
    }

    final Entry<K, V> getEntry(Object r4) {
        if (r4 != null) goto L5;
        int r0 = 0;
    L9:
        Entry<K, V>[] r1 = this.table;
        Entry<K, V> r2 = r1[indexFor(r0, r1.length)];
    L10:
        if (r2 == null) goto L20;
        if (r2.hash != r0) goto L19;
        K r3 = r2.key;
        if (r3 == r4) goto L18;
        if (r4 == null) goto L19;
        if (r4.equals(r3) == false) goto L19;
    L18:
        return r2;
    L19:
        r2 = r2.next;
        goto L10
    L20:
        return null;
    L5:
        if ((r4 instanceof String) == false) goto L7;
        int r5 = hashString((String) r4);
    L8:
        r0 = hash(r5);
        goto L9
    L7:
        r5 = r4.hashCode();
        goto L8
    }

    void init() {
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        if (this.size != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> r0 = this.keySet;
        if (r0 != null) goto L7;
        KeySet r1 = new KeySet(this, null);
        this.keySet = r1;
        return r1;
    L7:
        return r0;
    }

    Iterator<Map.Entry<K, V>> newEntryIterator() {
        return new EntryIterator(this, null);
    }

    Iterator<K> newKeyIterator() {
        return new KeyIterator(this, null);
    }

    Iterator<V> newValueIterator() {
        return new ValueIterator(this, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public V put(K r5, V r6) {
        if (r5 != 0) goto L6;
        return putForNullKey(r6);
    L6:
        if ((r5 instanceof String) == false) goto L8;
        int r0 = hashString((String) r5);
    L9:
        int r1 = hash(r0);
        int r2 = indexFor(r1, this.table.length);
        Entry<K, V> r3 = this.table[r2];
    L10:
        if (r3 == null) goto L20;
        if (r3.hash != r1) goto L19;
        K r4 = r3.key;
        if (r4 == r5) goto L17;
        if (r5.equals(r4) == false) goto L19;
    L17:
        V r7 = r3.value;
        r3.value = r6;
        return r7;
    L19:
        r3 = r3.next;
        goto L10
    L20:
        this.modCount++;
        addEntry(r1, r5, r6, r2);
        return null;
    L8:
        r0 = r5.hashCode();
        goto L9
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> r3) {
        int r0 = r3.size();
        if (r0 != 0) goto L6;
        return;
    L6:
        if (r0 <= this.threshold) goto L16;
        int r1 = (int) ((r0 / this.loadFactor) + 1.0f);
        if (r1 <= 1073741824) goto L10;
        r1 = 1073741824;
    L10:
        int r2 = this.table.length;
    L11:
        if (r2 >= r1) goto L14;
        r2 = r2 << 1;
        goto L11
    L14:
        if (r2 <= this.table.length) goto L16;
        resize(r2);
    L16:
        Iterator<Map.Entry<? extends K, ? extends V>> r4 = r3.entrySet().iterator();
    L18:
        if (r4.hasNext() == false) goto L20;
        Map.Entry<? extends K, ? extends V> r5 = r4.next();
        put(r5.getKey(), r5.getValue());
        goto L18
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object r1) {
        Entry<K, V> r2 = removeEntryForKey(r1);
        if (r2 != null) goto L6;
        return null;
    L6:
        return r2.value;
    }

    final Entry<K, V> removeEntryForKey(Object r7) {
        if (r7 != null) goto L5;
        int r0 = 0;
    L9:
        int r1 = indexFor(r0, this.table.length);
        Entry<K, V> r2 = this.table[r1];
        Entry<K, V> r3 = r2;
    L10:
        if (r2 == null) goto L24;
        Entry<K, V> r4 = r2.next;
        if (r2.hash != r0) goto L23;
        K r5 = r2.key;
        if (r5 == r7) goto L18;
        if (r7 == null) goto L23;
        if (r7.equals(r5) == false) goto L23;
    L18:
        this.modCount++;
        this.size--;
        if (r3 != r2) goto L21;
        this.table[r1] = r4;
    L22:
        return r2;
    L21:
        r3.next = r4;
    L23:
        r3 = r2;
        r2 = r4;
        goto L10
    L24:
        return r2;
    L5:
        if ((r7 instanceof String) == false) goto L7;
        int r6 = hashString((String) r7);
    L8:
        r0 = hash(r6);
        goto L9
    L7:
        r6 = r7.hashCode();
        goto L8
    }

    final Entry<K, V> removeMapping(Object r7) {
        if ((r7 instanceof Map.Entry) == true) goto L6;
        return null;
    L6:
        Map.Entry r8 = (Map.Entry) r7;
        Object r0 = r8.getKey();
        if (r0 != null) goto L10;
        int r1 = 0;
    L14:
        int r2 = indexFor(r1, this.table.length);
        Entry<K, V> r3 = this.table[r2];
        Entry<K, V> r4 = r3;
    L15:
        if (r3 == null) goto L26;
        Entry<K, V> r5 = r3.next;
        if (r3.hash != r1) goto L25;
        if (r3.equals(r8) == false) goto L25;
        this.modCount++;
        this.size--;
        if (r4 != r3) goto L23;
        this.table[r2] = r5;
    L24:
        return r3;
    L23:
        r4.next = r5;
    L25:
        r4 = r3;
        r3 = r5;
        goto L15
    L26:
        return r3;
    L10:
        if ((r0 instanceof String) == false) goto L12;
        int r6 = hashString((String) r0);
    L13:
        r1 = hash(r6);
        goto L14
    L12:
        r6 = r0.hashCode();
        goto L13
    }

    void resize(int r3) {
        if (this.table.length != 1073741824) goto L7;
        int r4 = Integer.MAX_VALUE;
    L5:
        this.threshold = r4;
        return;
    L7:
        Entry<K, V>[] r0 = new Entry[r3];
        transfer(r0);
        this.table = r0;
        r4 = (int) (r3 * this.loadFactor);
        goto L5
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    void transfer(Entry[] r8) {
        Entry<K, V>[] r0 = this.table;
        int r1 = r8.length;
        int r2 = 0;
    L4:
        if (r2 >= r0.length) goto L13;
        Entry<K, V> r3 = r0[r2];
        if (r3 == null) goto L12;
        r0[r2] = null;
    L8:
        Entry<K, V> r4 = r3.next;
        int r5 = indexFor(r3.hash, r1);
        r3.next = r8[r5];
        r8[r5] = r3;
        if (r4 == null) goto L12;
        r3 = r4;
    L12:
        r2 = r2 + 1;
        goto L4
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> r0 = this.values;
        if (r0 != null) goto L7;
        Values r1 = new Values(this, null);
        this.values = r1;
        return r1;
    L7:
        return r0;
    }
}
