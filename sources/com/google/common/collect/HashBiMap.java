package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.concurrent.LazyInit;
import com.google.j2objc.annotations.RetainedWith;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class HashBiMap<K, V> extends AbstractMap<K, V> implements k<K, V>, Serializable {
    private transient Set<Map.Entry<K, V>> entrySet;
    private transient int firstInInsertionOrder;
    private transient int[] hashTableKToV;
    private transient int[] hashTableVToK;

    @RetainedWith
    @CheckForNull
    @LazyInit
    private transient k<V, K> inverse;
    private transient Set<K> keySet;
    transient K[] keys;
    private transient int lastInInsertionOrder;
    transient int modCount;
    private transient int[] nextInBucketKToV;
    private transient int[] nextInBucketVToK;
    private transient int[] nextInInsertionOrder;
    private transient int[] prevInInsertionOrder;
    transient int size;
    private transient Set<V> valueSet;
    transient V[] values;

    static class Inverse<K, V> extends AbstractMap<V, K> implements k<V, K>, Serializable {
        private final HashBiMap<K, V> forward;
        private transient Set<Map.Entry<V, K>> inverseEntrySet;

        Inverse(HashBiMap<K, V> r1) {
            this.forward = r1;
        }

        @GwtIncompatible
        private void readObject(ObjectInputStream r1) throws ClassNotFoundException, IOException {
            r1.defaultReadObject();
            HashBiMap.access$302(this.forward, this);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            this.forward.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@CheckForNull Object r2) {
            return this.forward.containsValue(r2);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsValue(@CheckForNull Object r2) {
            return this.forward.containsKey(r2);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<V, K>> entrySet() {
            Set<Map.Entry<V, K>> r0 = this.inverseEntrySet;
            if (r0 != null) goto L6;
            d r1 = new d(this.forward);
            this.inverseEntrySet = r1;
            return r1;
        L6:
            return r0;
        }

        @Override // com.google.common.collect.k
        @CanIgnoreReturnValue
        @CheckForNull
        public K forcePut(@ParametricNullness V r3, @ParametricNullness K r4) {
            return this.forward.putInverse(r3, r4, true);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @CheckForNull
        public K get(@CheckForNull Object r2) {
            return this.forward.getInverse(r2);
        }

        @Override // com.google.common.collect.k
        public k<K, V> inverse() {
            return this.forward;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<V> keySet() {
            return this.forward.values();
        }

        @Override // java.util.AbstractMap, java.util.Map
        @CanIgnoreReturnValue
        @CheckForNull
        public K put(@ParametricNullness V r3, @ParametricNullness K r4) {
            return this.forward.putInverse(r3, r4, false);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @CanIgnoreReturnValue
        @CheckForNull
        public K remove(@CheckForNull Object r2) {
            return this.forward.removeInverse(r2);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.forward.size;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Collection values() {
            return values();
        }

        @Override // java.util.AbstractMap, java.util.Map, com.google.common.collect.k
        public Set<K> values() {
            return this.forward.keySet();
        }
    }

    final class a extends com.google.common.collect.b<K, V> {

        @ParametricNullness
        final K a;
        int b;
        final /* synthetic */ HashBiMap c;

        a(HashBiMap r1, int r2) {
            this.c = r1;
            this.a = (K) l0.a(r1.keys[r2]);
            this.b = r2;
        }

        void a() {
            int r0 = this.b;
            if (r0 == (-1)) goto L8;
            HashBiMap r1 = this.c;
            if (r0 > r1.size) goto L8;
            if (com.google.common.base.l.a(r1.keys[r0], this.a) == false) goto L8;
            return;
        L8:
            this.b = this.c.findEntryByKey(this.a);
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        @ParametricNullness
        public K getKey() {
            return this.a;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        @ParametricNullness
        public V getValue() {
            a();
            int r0 = this.b;
            if (r0 != (-1)) goto L6;
            return (V) l0.b();
        L6:
            return (V) l0.a(this.c.values[r0]);
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        @ParametricNullness
        public V setValue(@ParametricNullness V r5) {
            a();
            int r0 = this.b;
            if (r0 != (-1)) goto L6;
            this.c.put(this.a, r5);
            return (V) l0.b();
        L6:
            V r1 = (V) l0.a(this.c.values[r0]);
            if (com.google.common.base.l.a(r1, r5) == false) goto L9;
            return r5;
        L9:
            HashBiMap.access$200(this.c, this.b, r5, false);
            return r1;
        }
    }

    static final class b<K, V> extends com.google.common.collect.b<V, K> {
        final HashBiMap<K, V> a;

        @ParametricNullness
        final V b;
        int c;

        b(HashBiMap<K, V> r1, int r2) {
            this.a = r1;
            this.b = (V) l0.a(r1.values[r2]);
            this.c = r2;
        }

        private void a() {
            int r0 = this.c;
            if (r0 == (-1)) goto L8;
            HashBiMap<K, V> r1 = this.a;
            if (r0 > r1.size) goto L8;
            if (com.google.common.base.l.a(this.b, r1.values[r0]) == false) goto L8;
            return;
        L8:
            this.c = this.a.findEntryByValue(this.b);
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        @ParametricNullness
        public V getKey() {
            return this.b;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        @ParametricNullness
        public K getValue() {
            a();
            int r0 = this.c;
            if (r0 != (-1)) goto L6;
            return (K) l0.b();
        L6:
            return (K) l0.a(this.a.keys[r0]);
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        @ParametricNullness
        public K setValue(@ParametricNullness K r5) {
            a();
            int r0 = this.c;
            if (r0 != (-1)) goto L6;
            this.a.putInverse(this.b, r5, false);
            return (K) l0.b();
        L6:
            K r1 = (K) l0.a(this.a.keys[r0]);
            if (com.google.common.base.l.a(r1, r5) == false) goto L9;
            return r5;
        L9:
            HashBiMap.access$400(this.a, this.c, r5, false);
            return r1;
        }
    }

    final class c extends g<K, V, Map.Entry<K, V>> {
        final /* synthetic */ HashBiMap b;

        c(HashBiMap r1) {
            this.b = r1;
            super(r1);
        }

        @Override // com.google.common.collect.HashBiMap.g
        /* bridge */ /* synthetic */ Object a(int r1) {
            return b(r1);
        }

        Map.Entry<K, V> b(int r3) {
            return new a(this.b, r3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object r4) {
            if ((r4 instanceof Map.Entry) == false) goto L10;
            Map.Entry r5 = (Map.Entry) r4;
            Object r0 = r5.getKey();
            Object r6 = r5.getValue();
            int r1 = this.b.findEntryByKey(r0);
            if (r1 != (-1)) goto L7;
            return false;
        L7:
            if (com.google.common.base.l.a(r6, this.b.values[r1]) == false) goto L12;
            return true;
        L12:
            return false;
        L10:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @CanIgnoreReturnValue
        public boolean remove(@CheckForNull Object r4) {
            if ((r4 instanceof Map.Entry) == false) goto L10;
            Map.Entry r5 = (Map.Entry) r4;
            Object r0 = r5.getKey();
            Object r6 = r5.getValue();
            int r1 = f0.d(r0);
            int r2 = this.b.findEntryByKey(r0, r1);
            if (r2 != (-1)) goto L7;
            return false;
        L7:
            if (com.google.common.base.l.a(r6, this.b.values[r2]) == false) goto L13;
            this.b.removeEntryKeyHashKnown(r2, r1);
            return true;
        L13:
            return false;
        L10:
            return false;
        }
    }

    static class d<K, V> extends g<K, V, Map.Entry<V, K>> {
        d(HashBiMap<K, V> r1) {
            super(r1);
        }

        @Override // com.google.common.collect.HashBiMap.g
        /* bridge */ /* synthetic */ Object a(int r1) {
            return b(r1);
        }

        Map.Entry<V, K> b(int r3) {
            return new b(this.a, r3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object r4) {
            if ((r4 instanceof Map.Entry) == false) goto L10;
            Map.Entry r5 = (Map.Entry) r4;
            Object r0 = r5.getKey();
            Object r6 = r5.getValue();
            int r1 = this.a.findEntryByValue(r0);
            if (r1 != (-1)) goto L7;
            return false;
        L7:
            if (com.google.common.base.l.a(this.a.keys[r1], r6) == false) goto L12;
            return true;
        L12:
            return false;
        L10:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@CheckForNull Object r4) {
            if ((r4 instanceof Map.Entry) == false) goto L10;
            Map.Entry r5 = (Map.Entry) r4;
            Object r0 = r5.getKey();
            Object r6 = r5.getValue();
            int r1 = f0.d(r0);
            int r2 = this.a.findEntryByValue(r0, r1);
            if (r2 != (-1)) goto L7;
            return false;
        L7:
            if (com.google.common.base.l.a(this.a.keys[r2], r6) == false) goto L13;
            this.a.removeEntryValueHashKnown(r2, r1);
            return true;
        L13:
            return false;
        L10:
            return false;
        }
    }

    final class e extends g<K, V, K> {
        final /* synthetic */ HashBiMap b;

        e(HashBiMap r1) {
            this.b = r1;
            super(r1);
        }

        @Override // com.google.common.collect.HashBiMap.g
        @ParametricNullness
        K a(int r2) {
            return (K) l0.a(this.b.keys[r2]);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object r2) {
            return this.b.containsKey(r2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@CheckForNull Object r3) {
            int r0 = f0.d(r3);
            int r4 = this.b.findEntryByKey(r3, r0);
            if (r4 == (-1)) goto L6;
            this.b.removeEntryKeyHashKnown(r4, r0);
            return true;
        L6:
            return false;
        }
    }

    final class f extends g<K, V, V> {
        final /* synthetic */ HashBiMap b;

        f(HashBiMap r1) {
            this.b = r1;
            super(r1);
        }

        @Override // com.google.common.collect.HashBiMap.g
        @ParametricNullness
        V a(int r2) {
            return (V) l0.a(this.b.values[r2]);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object r2) {
            return this.b.containsValue(r2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@CheckForNull Object r3) {
            int r0 = f0.d(r3);
            int r4 = this.b.findEntryByValue(r3, r0);
            if (r4 == (-1)) goto L6;
            this.b.removeEntryValueHashKnown(r4, r0);
            return true;
        L6:
            return false;
        }
    }

    static abstract class g<K, V, T> extends AbstractSet<T> {
        final HashBiMap<K, V> a;

        class a implements Iterator<T> {
            private int a;
            private int b;
            private int c;
            private int d;
            final /* synthetic */ g f;

            a(g r2) {
                this.f = r2;
                this.a = HashBiMap.access$000(r2.a);
                this.b = -1;
                HashBiMap<K, V> r3 = r2.a;
                this.c = r3.modCount;
                this.d = r3.size;
            }

            private void a() {
                if (this.f.a.modCount != this.c) goto L6;
                return;
            L6:
                throw new ConcurrentModificationException();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                a();
                if (this.a != (-2)) goto L5;
            L7:
                return false;
            L5:
                if (this.d <= 0) goto L7;
                return true;
            }

            @Override // java.util.Iterator
            @ParametricNullness
            public T next() {
                if (hasNext() == false) goto L7;
                T r0 = (T) this.f.a(this.a);
                this.b = this.a;
                this.a = HashBiMap.access$100(this.f.a)[this.a];
                this.d--;
                return r0;
            L7:
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                a();
                if (this.b == (-1)) goto L5;
                boolean r0 = true;
            L6:
                m.e(r0);
                this.f.a.removeEntry(this.b);
                int r1 = this.a;
                HashBiMap<K, V> r2 = this.f.a;
                if (r1 != r2.size) goto L9;
                this.a = this.b;
            L9:
                this.b = -1;
                this.c = r2.modCount;
                return;
            L5:
                r0 = false;
                goto L6
            }
        }

        g(HashBiMap<K, V> r1) {
            this.a = r1;
        }

        @ParametricNullness
        abstract T a(int r1);

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<T> iterator() {
            return new a(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.a.size;
        }
    }

    private HashBiMap(int r1) {
        init(r1);
    }

    static /* synthetic */ int access$000(HashBiMap r0) {
        return r0.firstInInsertionOrder;
    }

    static /* synthetic */ int[] access$100(HashBiMap r0) {
        return r0.nextInInsertionOrder;
    }

    static /* synthetic */ void access$200(HashBiMap r0, int r1, Object r2, boolean r3) {
        r0.replaceValueInEntry(r1, r2, r3);
    }

    static /* synthetic */ k access$302(HashBiMap r0, k r1) {
        r0.inverse = r1;
        return r1;
    }

    static /* synthetic */ void access$400(HashBiMap r0, int r1, Object r2, boolean r3) {
        r0.replaceKeyInEntry(r1, r2, r3);
    }

    private int bucket(int r2) {
        return r2 & (this.hashTableKToV.length - 1);
    }

    public static <K, V> HashBiMap<K, V> create() {
        return create(16);
    }

    public static <K, V> HashBiMap<K, V> create(int r1) {
        return new HashBiMap(r1);
    }

    public static <K, V> HashBiMap<K, V> create(Map<? extends K, ? extends V> r1) {
        HashBiMap<K, V> r0 = create(r1.size());
        r0.putAll(r1);
        return r0;
    }

    private static int[] createFilledWithAbsent(int r1) {
        int[] r2 = new int[r1];
        Arrays.fill(r2, -1);
        return r2;
    }

    private void deleteFromTableKToV(int r6, int r7) {
        if (r6 == (-1)) goto L5;
        boolean r1 = true;
    L6:
        com.google.common.base.o.d(r1);
        int r8 = bucket(r7);
        int[] r2 = this.hashTableKToV;
        int r3 = r2[r8];
        if (r3 != r6) goto L10;
        int[] r4 = this.nextInBucketKToV;
        r2[r8] = r4[r6];
        r4[r6] = -1;
        return;
    L10:
        int r9 = this.nextInBucketKToV[r3];
    L11:
        int r5 = r3;
        r3 = r9;
        if (r3 == (-1)) goto L17;
        if (r3 == r6) goto L14;
        r9 = this.nextInBucketKToV[r3];
        goto L11
    L14:
        int[] r10 = this.nextInBucketKToV;
        r10[r5] = r10[r6];
        r10[r6] = -1;
        return;
    L17:
        String r11 = String.valueOf(this.keys[r6]);
        StringBuilder r12 = new StringBuilder(r11.length() + 32);
        r12.append("Expected to find entry with key ");
        r12.append(r11);
        throw new AssertionError(r12.toString());
    L5:
        r1 = false;
        goto L6
    }

    private void deleteFromTableVToK(int r6, int r7) {
        if (r6 == (-1)) goto L5;
        boolean r1 = true;
    L6:
        com.google.common.base.o.d(r1);
        int r8 = bucket(r7);
        int[] r2 = this.hashTableVToK;
        int r3 = r2[r8];
        if (r3 != r6) goto L10;
        int[] r4 = this.nextInBucketVToK;
        r2[r8] = r4[r6];
        r4[r6] = -1;
        return;
    L10:
        int r9 = this.nextInBucketVToK[r3];
    L11:
        int r5 = r3;
        r3 = r9;
        if (r3 == (-1)) goto L17;
        if (r3 == r6) goto L14;
        r9 = this.nextInBucketVToK[r3];
        goto L11
    L14:
        int[] r10 = this.nextInBucketVToK;
        r10[r5] = r10[r6];
        r10[r6] = -1;
        return;
    L17:
        String r11 = String.valueOf(this.values[r6]);
        StringBuilder r12 = new StringBuilder(r11.length() + 34);
        r12.append("Expected to find entry with value ");
        r12.append(r11);
        throw new AssertionError(r12.toString());
    L5:
        r1 = false;
        goto L6
    }

    private void ensureCapacity(int r5) {
        int[] r0 = this.nextInBucketKToV;
        if (r0.length >= r5) goto L6;
        int r1 = ImmutableCollection.b.e(r0.length, r5);
        this.keys = (K[]) Arrays.copyOf(this.keys, r1);
        this.values = (V[]) Arrays.copyOf(this.values, r1);
        this.nextInBucketKToV = expandAndFillWithAbsent(this.nextInBucketKToV, r1);
        this.nextInBucketVToK = expandAndFillWithAbsent(this.nextInBucketVToK, r1);
        this.prevInInsertionOrder = expandAndFillWithAbsent(this.prevInInsertionOrder, r1);
        this.nextInInsertionOrder = expandAndFillWithAbsent(this.nextInInsertionOrder, r1);
    L6:
        if (this.hashTableKToV.length >= r5) goto L11;
        int r6 = f0.a(r5, 1.0d);
        this.hashTableKToV = createFilledWithAbsent(r6);
        this.hashTableVToK = createFilledWithAbsent(r6);
        int r7 = 0;
    L9:
        if (r7 >= this.size) goto L13;
        int r2 = bucket(f0.d(this.keys[r7]));
        int[] r3 = this.nextInBucketKToV;
        int[] r4 = this.hashTableKToV;
        r3[r7] = r4[r2];
        r4[r2] = r7;
        int r8 = bucket(f0.d(this.values[r7]));
        int[] r9 = this.nextInBucketVToK;
        int[] r10 = this.hashTableVToK;
        r9[r7] = r10[r8];
        r10[r8] = r7;
        r7 = r7 + 1;
        goto L9
    L13:
        return;
    }

    private static int[] expandAndFillWithAbsent(int[] r2, int r3) {
        int r0 = r2.length;
        int[] r4 = Arrays.copyOf(r2, r3);
        Arrays.fill(r4, r0, r3, -1);
        return r4;
    }

    private void insertIntoTableKToV(int r4, int r5) {
        if (r4 == (-1)) goto L5;
        boolean r0 = true;
    L6:
        com.google.common.base.o.d(r0);
        int r6 = bucket(r5);
        int[] r1 = this.nextInBucketKToV;
        int[] r2 = this.hashTableKToV;
        r1[r4] = r2[r6];
        r2[r6] = r4;
        return;
    L5:
        r0 = false;
        goto L6
    }

    private void insertIntoTableVToK(int r4, int r5) {
        if (r4 == (-1)) goto L5;
        boolean r0 = true;
    L6:
        com.google.common.base.o.d(r0);
        int r6 = bucket(r5);
        int[] r1 = this.nextInBucketVToK;
        int[] r2 = this.hashTableVToK;
        r1[r4] = r2[r6];
        r2[r6] = r4;
        return;
    L5:
        r0 = false;
        goto L6
    }

    private void moveEntryToIndex(int r6, int r7) {
        if (r6 != r7) goto L4;
        return;
    L4:
        int r0 = this.prevInInsertionOrder[r6];
        int r1 = this.nextInInsertionOrder[r6];
        setSucceeds(r0, r7);
        setSucceeds(r7, r1);
        K[] r2 = this.keys;
        K r3 = r2[r6];
        V[] r4 = this.values;
        V r5 = r4[r6];
        r2[r7] = r3;
        r4[r7] = r5;
        int r8 = bucket(f0.d(r3));
        int[] r9 = this.hashTableKToV;
        int r10 = r9[r8];
        if (r10 != r6) goto L7;
        r9[r8] = r7;
    L11:
        int[] r11 = this.nextInBucketKToV;
        r11[r7] = r11[r6];
        r11[r6] = -1;
        int r12 = bucket(f0.d(r5));
        int[] r13 = this.hashTableVToK;
        int r14 = r13[r12];
        if (r14 != r6) goto L14;
        r13[r12] = r7;
    L18:
        int[] r15 = this.nextInBucketVToK;
        r15[r7] = r15[r6];
        r15[r6] = -1;
        return;
    L14:
        int r16 = this.nextInBucketVToK[r14];
    L15:
        int r17 = r14;
        r14 = r16;
        if (r14 == r6) goto L17;
        r16 = this.nextInBucketVToK[r14];
        goto L15
    L17:
        this.nextInBucketVToK[r17] = r7;
        goto L18
    L7:
        int r18 = this.nextInBucketKToV[r10];
    L8:
        int r19 = r10;
        r10 = r18;
        if (r10 == r6) goto L10;
        r18 = this.nextInBucketKToV[r10];
        goto L8
    L10:
        this.nextInBucketKToV[r19] = r7;
        goto L11
    }

    @GwtIncompatible
    private void readObject(ObjectInputStream r3) throws IOException, ClassNotFoundException {
        r3.defaultReadObject();
        int r0 = v0.h(r3);
        init(16);
        v0.c(this, r3, r0);
    }

    private void removeEntry(int r3, int r4, int r5) {
        if (r3 == (-1)) goto L5;
        boolean r1 = true;
    L6:
        com.google.common.base.o.d(r1);
        deleteFromTableKToV(r3, r4);
        deleteFromTableVToK(r3, r5);
        setSucceeds(this.prevInInsertionOrder[r3], this.nextInInsertionOrder[r3]);
        moveEntryToIndex(this.size - 1, r3);
        K[] r6 = this.keys;
        int r7 = this.size;
        r6[r7 - 1] = null;
        this.values[r7 - 1] = null;
        this.size = r7 - 1;
        this.modCount++;
        return;
    L5:
        r1 = false;
        goto L6
    }

    private void replaceKeyInEntry(int r6, @ParametricNullness K r7, boolean r8) {
        if (r6 == (-1)) goto L5;
        boolean r1 = true;
    L6:
        com.google.common.base.o.d(r1);
        int r2 = f0.d(r7);
        int r3 = findEntryByKey(r7, r2);
        int r4 = this.lastInInsertionOrder;
        int r5 = -2;
        if (r3 == (-1)) goto L14;
        if (r8 == false) goto L12;
        r4 = this.prevInInsertionOrder[r3];
        r5 = this.nextInInsertionOrder[r3];
        removeEntryKeyHashKnown(r3, r2);
        if (r6 != this.size) goto L14;
        r6 = r3;
        goto L14
    L12:
        String r9 = String.valueOf(r7);
        StringBuilder r0 = new StringBuilder(r9.length() + 28);
        r0.append("Key already present in map: ");
        r0.append(r9);
        throw new IllegalArgumentException(r0.toString());
    L14:
        if (r4 != r6) goto L17;
        r4 = this.prevInInsertionOrder[r6];
    L19:
        if (r5 != r6) goto L22;
        r3 = this.nextInInsertionOrder[r6];
    L25:
        setSucceeds(this.prevInInsertionOrder[r6], this.nextInInsertionOrder[r6]);
        deleteFromTableKToV(r6, f0.d(this.keys[r6]));
        this.keys[r6] = r7;
        insertIntoTableKToV(r6, f0.d(r7));
        setSucceeds(r4, r6);
        setSucceeds(r6, r3);
        return;
    L22:
        if (r5 == this.size) goto L25;
        r3 = r5;
        goto L25
    L17:
        if (r4 != this.size) goto L19;
        r4 = r3;
        goto L19
    L5:
        r1 = false;
        goto L6
    }

    private void replaceValueInEntry(int r4, @ParametricNullness V r5, boolean r6) {
        if (r4 == (-1)) goto L5;
        boolean r1 = true;
    L6:
        com.google.common.base.o.d(r1);
        int r2 = f0.d(r5);
        int r3 = findEntryByValue(r5, r2);
        if (r3 == (-1)) goto L14;
        if (r6 == false) goto L12;
        removeEntryValueHashKnown(r3, r2);
        if (r4 != this.size) goto L14;
        r4 = r3;
        goto L14
    L12:
        String r7 = String.valueOf(r5);
        StringBuilder r0 = new StringBuilder(r7.length() + 30);
        r0.append("Value already present in map: ");
        r0.append(r7);
        throw new IllegalArgumentException(r0.toString());
    L14:
        deleteFromTableVToK(r4, f0.d(this.values[r4]));
        this.values[r4] = r5;
        insertIntoTableVToK(r4, r2);
        return;
    L5:
        r1 = false;
        goto L6
    }

    private void setSucceeds(int r3, int r4) {
        if (r3 != (-2)) goto L5;
        this.firstInInsertionOrder = r4;
    L6:
        if (r4 != (-2)) goto L8;
        this.lastInInsertionOrder = r3;
        return;
    L8:
        this.prevInInsertionOrder[r4] = r3;
        return;
    L5:
        this.nextInInsertionOrder[r3] = r4;
        goto L6
    }

    @GwtIncompatible
    private void writeObject(ObjectOutputStream r1) throws IOException {
        r1.defaultWriteObject();
        v0.i(this, r1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.keys, 0, this.size, null);
        Arrays.fill(this.values, 0, this.size, null);
        Arrays.fill(this.hashTableKToV, -1);
        Arrays.fill(this.hashTableVToK, -1);
        Arrays.fill(this.nextInBucketKToV, 0, this.size, -1);
        Arrays.fill(this.nextInBucketVToK, 0, this.size, -1);
        Arrays.fill(this.prevInInsertionOrder, 0, this.size, -1);
        Arrays.fill(this.nextInInsertionOrder, 0, this.size, -1);
        this.size = 0;
        this.firstInInsertionOrder = -2;
        this.lastInInsertionOrder = -2;
        this.modCount++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(@CheckForNull Object r2) {
        if (findEntryByKey(r2) == (-1)) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(@CheckForNull Object r2) {
        if (findEntryByValue(r2) == (-1)) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> r0 = this.entrySet;
        if (r0 != null) goto L6;
        c r1 = new c(this);
        this.entrySet = r1;
        return r1;
    L6:
        return r0;
    }

    int findEntry(@CheckForNull Object r1, int r2, int[] r3, int[] r4, Object[] r5) {
        int r6 = r3[bucket(r2)];
    L4:
        if (r6 == (-1)) goto L9;
        if (com.google.common.base.l.a(r5[r6], r1) == true) goto L7;
        r6 = r4[r6];
        goto L4
    L7:
        return r6;
    L9:
        return -1;
    }

    int findEntryByKey(@CheckForNull Object r2) {
        return findEntryByKey(r2, f0.d(r2));
    }

    int findEntryByKey(@CheckForNull Object r7, int r8) {
        return findEntry(r7, r8, this.hashTableKToV, this.nextInBucketKToV, this.keys);
    }

    int findEntryByValue(@CheckForNull Object r2) {
        return findEntryByValue(r2, f0.d(r2));
    }

    int findEntryByValue(@CheckForNull Object r7, int r8) {
        return findEntry(r7, r8, this.hashTableVToK, this.nextInBucketVToK, this.values);
    }

    @Override // com.google.common.collect.k
    @CanIgnoreReturnValue
    @CheckForNull
    public V forcePut(@ParametricNullness K r2, @ParametricNullness V r3) {
        return put(r2, r3, true);
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public V get(@CheckForNull Object r2) {
        int r3 = findEntryByKey(r2);
        if (r3 != (-1)) goto L6;
        return null;
    L6:
        return this.values[r3];
    }

    @CheckForNull
    K getInverse(@CheckForNull Object r2) {
        int r3 = findEntryByValue(r2);
        if (r3 != (-1)) goto L6;
        return null;
    L6:
        return this.keys[r3];
    }

    void init(int r3) {
        m.b(r3, "expectedSize");
        int r0 = f0.a(r3, 1.0d);
        this.size = 0;
        this.keys = (K[]) new Object[r3];
        this.values = (V[]) new Object[r3];
        this.hashTableKToV = createFilledWithAbsent(r0);
        this.hashTableVToK = createFilledWithAbsent(r0);
        this.nextInBucketKToV = createFilledWithAbsent(r3);
        this.nextInBucketVToK = createFilledWithAbsent(r3);
        this.firstInInsertionOrder = -2;
        this.lastInInsertionOrder = -2;
        this.prevInInsertionOrder = createFilledWithAbsent(r3);
        this.nextInInsertionOrder = createFilledWithAbsent(r3);
    }

    @Override // com.google.common.collect.k
    public k<V, K> inverse() {
        k<V, K> r0 = this.inverse;
        if (r0 != null) goto L6;
        Inverse r1 = new Inverse(this);
        this.inverse = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> r0 = this.keySet;
        if (r0 != null) goto L6;
        e r1 = new e(this);
        this.keySet = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CanIgnoreReturnValue
    @CheckForNull
    public V put(@ParametricNullness K r2, @ParametricNullness V r3) {
        return put(r2, r3, false);
    }

    @CheckForNull
    V put(@ParametricNullness K r6, @ParametricNullness V r7, boolean r8) {
        int r0 = f0.d(r6);
        int r1 = findEntryByKey(r6, r0);
        if (r1 == (-1)) goto L9;
        V r9 = this.values[r1];
        if (com.google.common.base.l.a(r9, r7) == false) goto L7;
        return r7;
    L7:
        replaceValueInEntry(r1, r7, r8);
        return r9;
    L9:
        int r2 = f0.d(r7);
        int r3 = findEntryByValue(r7, r2);
        if (r8 == false) goto L13;
        if (r3 == (-1)) goto L17;
        removeEntryValueHashKnown(r3, r2);
    L17:
        ensureCapacity(this.size + 1);
        K[] r10 = this.keys;
        int r4 = this.size;
        r10[r4] = r6;
        this.values[r4] = r7;
        insertIntoTableKToV(r4, r0);
        insertIntoTableVToK(this.size, r2);
        setSucceeds(this.lastInInsertionOrder, this.size);
        setSucceeds(this.size, -2);
        this.size++;
        this.modCount++;
        return null;
    L13:
        if (r3 != (-1)) goto L15;
        boolean r11 = true;
    L16:
        com.google.common.base.o.k(r11, "Value already present: %s", r7);
        goto L17
    L15:
        r11 = false;
        goto L16
    }

    @CanIgnoreReturnValue
    @CheckForNull
    K putInverse(@ParametricNullness V r7, @ParametricNullness K r8, boolean r9) {
        int r0 = f0.d(r7);
        int r1 = findEntryByValue(r7, r0);
        if (r1 == (-1)) goto L9;
        K r10 = this.keys[r1];
        if (com.google.common.base.l.a(r10, r8) == false) goto L7;
        return r8;
    L7:
        replaceKeyInEntry(r1, r8, r9);
        return r10;
    L9:
        int r2 = this.lastInInsertionOrder;
        int r3 = f0.d(r8);
        int r4 = findEntryByKey(r8, r3);
        if (r9 == false) goto L13;
        if (r4 == (-1)) goto L17;
        r2 = this.prevInInsertionOrder[r4];
        removeEntryKeyHashKnown(r4, r3);
    L17:
        ensureCapacity(this.size + 1);
        K[] r11 = this.keys;
        int r5 = this.size;
        r11[r5] = r8;
        this.values[r5] = r7;
        insertIntoTableKToV(r5, r3);
        insertIntoTableVToK(this.size, r0);
        if (r2 != (-2)) goto L20;
        int r12 = this.firstInInsertionOrder;
    L21:
        setSucceeds(r2, this.size);
        setSucceeds(this.size, r12);
        this.size++;
        this.modCount++;
        return null;
    L20:
        r12 = this.nextInInsertionOrder[r2];
        goto L21
    L13:
        if (r4 != (-1)) goto L15;
        boolean r13 = true;
    L16:
        com.google.common.base.o.k(r13, "Key already present: %s", r8);
        goto L17
    L15:
        r13 = false;
        goto L16
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CanIgnoreReturnValue
    @CheckForNull
    public V remove(@CheckForNull Object r3) {
        int r0 = f0.d(r3);
        int r4 = findEntryByKey(r3, r0);
        if (r4 != (-1)) goto L6;
        return null;
    L6:
        V r1 = this.values[r4];
        removeEntryKeyHashKnown(r4, r0);
        return r1;
    }

    void removeEntry(int r2) {
        removeEntryKeyHashKnown(r2, f0.d(this.keys[r2]));
    }

    void removeEntryKeyHashKnown(int r2, int r3) {
        removeEntry(r2, r3, f0.d(this.values[r2]));
    }

    void removeEntryValueHashKnown(int r2, int r3) {
        removeEntry(r2, f0.d(this.keys[r2]), r3);
    }

    @CheckForNull
    K removeInverse(@CheckForNull Object r3) {
        int r0 = f0.d(r3);
        int r4 = findEntryByValue(r3, r0);
        if (r4 != (-1)) goto L6;
        return null;
    L6:
        K r1 = this.keys[r4];
        removeEntryValueHashKnown(r4, r0);
        return r1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ Collection values() {
        return values();
    }

    @Override // java.util.AbstractMap, java.util.Map, com.google.common.collect.k
    public Set<V> values() {
        Set<V> r0 = this.valueSet;
        if (r0 != null) goto L6;
        f r1 = new f(this);
        this.valueSet = r1;
        return r1;
    L6:
        return r0;
    }
}
