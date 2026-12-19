package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.primitives.Ints;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
class CompactHashMap<K, V> extends AbstractMap<K, V> implements Serializable {
    private static final Object NOT_FOUND = null;

    @VisibleForTesting
    @CheckForNull
    transient int[] entries;

    @CheckForNull
    private transient Set<Map.Entry<K, V>> entrySetView;

    @CheckForNull
    private transient Set<K> keySetView;

    @VisibleForTesting
    @CheckForNull
    transient Object[] keys;
    private transient int metadata;
    private transient int size;

    @CheckForNull
    private transient Object table;

    @VisibleForTesting
    @CheckForNull
    transient Object[] values;

    @CheckForNull
    private transient Collection<V> valuesView;

    class a extends CompactHashMap<K, V>.e<K> {
        final /* synthetic */ CompactHashMap f;

        a(CompactHashMap r2) {
            this.f = r2;
            super(r2, null);
        }

        @Override // com.google.common.collect.CompactHashMap.e
        @ParametricNullness
        K b(int r2) {
            return (K) CompactHashMap.access$100(this.f, r2);
        }
    }

    class b extends CompactHashMap<K, V>.e<Map.Entry<K, V>> {
        final /* synthetic */ CompactHashMap f;

        b(CompactHashMap r2) {
            this.f = r2;
            super(r2, null);
        }

        @Override // com.google.common.collect.CompactHashMap.e
        /* bridge */ /* synthetic */ Object b(int r1) {
            return d(r1);
        }

        Map.Entry<K, V> d(int r3) {
            return new g(this.f, r3);
        }
    }

    class c extends CompactHashMap<K, V>.e<V> {
        final /* synthetic */ CompactHashMap f;

        c(CompactHashMap r2) {
            this.f = r2;
            super(r2, null);
        }

        @Override // com.google.common.collect.CompactHashMap.e
        @ParametricNullness
        V b(int r2) {
            return (V) CompactHashMap.access$600(this.f, r2);
        }
    }

    class d extends AbstractSet<Map.Entry<K, V>> {
        final /* synthetic */ CompactHashMap a;

        d(CompactHashMap r1) {
            this.a = r1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object r4) {
            Map<K, V> r0 = this.a.delegateOrNull();
            if (r0 == null) goto L7;
            return r0.entrySet().contains(r4);
        L7:
            if ((r4 instanceof Map.Entry) == false) goto L14;
            Map.Entry r5 = (Map.Entry) r4;
            int r1 = CompactHashMap.access$500(this.a, r5.getKey());
            if (r1 != (-1)) goto L11;
            return false;
        L11:
            if (com.google.common.base.l.a(CompactHashMap.access$600(this.a, r1), r5.getValue()) == false) goto L16;
            return true;
        L16:
            return false;
        L14:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return this.a.entrySetIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@CheckForNull Object r10) {
            Map<K, V> r0 = this.a.delegateOrNull();
            if (r0 == null) goto L7;
            return r0.entrySet().remove(r10);
        L7:
            if ((r10 instanceof Map.Entry) == false) goto L16;
            Map.Entry r11 = (Map.Entry) r10;
            if (this.a.needsAllocArrays() == false) goto L11;
            return false;
        L11:
            int r1 = CompactHashMap.access$700(this.a);
            int r12 = o.f(r11.getKey(), r11.getValue(), r1, CompactHashMap.access$800(this.a), CompactHashMap.access$900(this.a), CompactHashMap.access$1000(this.a), CompactHashMap.access$1100(this.a));
            if (r12 != (-1)) goto L14;
            return false;
        L14:
            this.a.moveLastEntry(r12, r1);
            CompactHashMap.access$1210(this.a);
            this.a.incrementModCount();
            return true;
        L16:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.a.size();
        }
    }

    private abstract class e<T> implements Iterator<T> {
        int a;
        int b;
        int c;
        final /* synthetic */ CompactHashMap d;

        private e(CompactHashMap r2) {
            this.d = r2;
            this.a = CompactHashMap.access$000(r2);
            this.b = r2.firstEntryIndex();
            this.c = -1;
        }

        /* synthetic */ e(CompactHashMap r1, a r2) {
            this(r1);
        }

        private void a() {
            if (CompactHashMap.access$000(this.d) != this.a) goto L6;
            return;
        L6:
            throw new ConcurrentModificationException();
        }

        @ParametricNullness
        abstract T b(int r1);

        void c() {
            this.a += 32;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.b < 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.Iterator
        @ParametricNullness
        public T next() {
            a();
            if (hasNext() == false) goto L7;
            int r0 = this.b;
            this.c = r0;
            T r1 = b(r0);
            this.b = this.d.getSuccessor(this.b);
            return r1;
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            a();
            if (this.c < 0) goto L5;
            boolean r0 = true;
        L6:
            m.e(r0);
            c();
            CompactHashMap r1 = this.d;
            r1.remove(CompactHashMap.access$100(r1, this.c));
            this.b = this.d.adjustAfterRemove(this.b, this.c);
            this.c = -1;
            return;
        L5:
            r0 = false;
            goto L6
        }
    }

    class f extends AbstractSet<K> {
        final /* synthetic */ CompactHashMap a;

        f(CompactHashMap r1) {
            this.a = r1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object r2) {
            return this.a.containsKey(r2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return this.a.keySetIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@CheckForNull Object r2) {
            Map<K, V> r0 = this.a.delegateOrNull();
            if (r0 == null) goto L6;
            return r0.keySet().remove(r2);
        L6:
            if (CompactHashMap.access$200(this.a, r2) == CompactHashMap.access$300()) goto L8;
            return true;
        L8:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.a.size();
        }
    }

    final class g extends com.google.common.collect.b<K, V> {

        @ParametricNullness
        private final K a;
        private int b;
        final /* synthetic */ CompactHashMap c;

        g(CompactHashMap r1, int r2) {
            this.c = r1;
            this.a = (K) CompactHashMap.access$100(r1, r2);
            this.b = r2;
        }

        private void a() {
            int r0 = this.b;
            if (r0 != (-1)) goto L5;
        L8:
            this.b = CompactHashMap.access$500(this.c, this.a);
            return;
        L5:
            if (r0 >= this.c.size()) goto L8;
            if (com.google.common.base.l.a(this.a, CompactHashMap.access$100(this.c, this.b)) == false) goto L8;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        @ParametricNullness
        public K getKey() {
            return this.a;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        @ParametricNullness
        public V getValue() {
            Map<K, V> r0 = this.c.delegateOrNull();
            if (r0 != null) goto L5;
            a();
            int r1 = this.b;
            if (r1 != (-1)) goto L10;
            return (V) l0.b();
        L10:
            return (V) CompactHashMap.access$600(this.c, r1);
        L5:
            return (V) l0.a(r0.get(this.a));
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        @ParametricNullness
        public V setValue(@ParametricNullness V r4) {
            Map<K, V> r0 = this.c.delegateOrNull();
            if (r0 != null) goto L5;
            a();
            int r1 = this.b;
            if (r1 != (-1)) goto L10;
            this.c.put(this.a, r4);
            return (V) l0.b();
        L10:
            V r2 = (V) CompactHashMap.access$600(this.c, r1);
            CompactHashMap.access$1300(this.c, this.b, r4);
            return r2;
        L5:
            return (V) l0.a(r0.put(this.a, r4));
        }
    }

    class h extends AbstractCollection<V> {
        final /* synthetic */ CompactHashMap a;

        h(CompactHashMap r1) {
            this.a = r1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return this.a.valuesIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.a.size();
        }
    }

    static {
        NOT_FOUND = new Object();
    }

    CompactHashMap() {
        init(3);
    }

    CompactHashMap(int r1) {
        init(r1);
    }

    static /* synthetic */ int access$000(CompactHashMap r0) {
        return r0.metadata;
    }

    static /* synthetic */ Object access$100(CompactHashMap r0, int r1) {
        return r0.key(r1);
    }

    static /* synthetic */ Object[] access$1000(CompactHashMap r0) {
        return r0.requireKeys();
    }

    static /* synthetic */ Object[] access$1100(CompactHashMap r0) {
        return r0.requireValues();
    }

    static /* synthetic */ int access$1210(CompactHashMap r2) {
        int r0 = r2.size;
        r2.size = r0 - 1;
        return r0;
    }

    static /* synthetic */ void access$1300(CompactHashMap r0, int r1, Object r2) {
        r0.setValue(r1, r2);
    }

    static /* synthetic */ Object access$200(CompactHashMap r0, Object r1) {
        return r0.removeHelper(r1);
    }

    static /* synthetic */ Object access$300() {
        return NOT_FOUND;
    }

    static /* synthetic */ int access$500(CompactHashMap r0, Object r1) {
        return r0.indexOf(r1);
    }

    static /* synthetic */ Object access$600(CompactHashMap r0, int r1) {
        return r0.value(r1);
    }

    static /* synthetic */ int access$700(CompactHashMap r0) {
        return r0.hashTableMask();
    }

    static /* synthetic */ Object access$800(CompactHashMap r0) {
        return r0.requireTable();
    }

    static /* synthetic */ int[] access$900(CompactHashMap r0) {
        return r0.requireEntries();
    }

    public static <K, V> CompactHashMap<K, V> create() {
        return new CompactHashMap();
    }

    public static <K, V> CompactHashMap<K, V> createWithExpectedSize(int r1) {
        return new CompactHashMap(r1);
    }

    private int entry(int r2) {
        return requireEntries()[r2];
    }

    private int hashTableMask() {
        return (1 << (this.metadata & 31)) - 1;
    }

    private int indexOf(@CheckForNull Object r7) {
        if (needsAllocArrays() == false) goto L5;
        return -1;
    L5:
        int r0 = f0.d(r7);
        int r2 = hashTableMask();
        int r3 = o.h(requireTable(), r0 & r2);
        if (r3 != 0) goto L8;
        return -1;
    L8:
        int r1 = o.b(r0, r2);
    L9:
        int r4 = r3 - 1;
        int r5 = entry(r4);
        if (o.b(r5, r2) == r1) goto L12;
    L14:
        r3 = o.c(r5, r2);
        if (r3 != 0) goto L9;
        return -1;
    L12:
        if (com.google.common.base.l.a(r7, key(r4)) == false) goto L14;
        return r4;
    }

    private K key(int r2) {
        return (K) requireKeys()[r2];
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream r5) throws IOException, ClassNotFoundException {
        r5.defaultReadObject();
        int r0 = r5.readInt();
        if (r0 < 0) goto L8;
        init(r0);
        int r1 = 0;
    L5:
        if (r1 >= r0) goto L7;
        put(r5.readObject(), r5.readObject());
        r1 = r1 + 1;
        goto L5
    L7:
        return;
    L8:
        StringBuilder r2 = new StringBuilder(25);
        r2.append("Invalid size: ");
        r2.append(r0);
        throw new InvalidObjectException(r2.toString());
    }

    private Object removeHelper(@CheckForNull Object r9) {
        if (needsAllocArrays() == true) goto L5;
        int r7 = hashTableMask();
        int r10 = o.f(r9, null, r7, requireTable(), requireEntries(), requireKeys(), null);
        if (r10 == (-1)) goto L9;
        V r0 = value(r10);
        moveLastEntry(r10, r7);
        this.size--;
        incrementModCount();
        return r0;
    L9:
        return NOT_FOUND;
    L5:
        return NOT_FOUND;
    }

    private int[] requireEntries() {
        int[] r0 = this.entries;
        Objects.requireNonNull(r0);
        return r0;
    }

    private Object[] requireKeys() {
        Object[] r0 = this.keys;
        Objects.requireNonNull(r0);
        return r0;
    }

    private Object requireTable() {
        Object r0 = this.table;
        Objects.requireNonNull(r0);
        return r0;
    }

    private Object[] requireValues() {
        Object[] r0 = this.values;
        Objects.requireNonNull(r0);
        return r0;
    }

    private void resizeMeMaybe(int r4) {
        int r0 = requireEntries().length;
        if (r4 <= r0) goto L8;
        int r5 = Math.min(1073741823, (Math.max(1, r0 >>> 1) + r0) | 1);
        if (r5 == r0) goto L9;
        resizeEntries(r5);
        return;
    L9:
        return;
    }

    @CanIgnoreReturnValue
    private int resizeTable(int r9, int r10, int r11, int r12) {
        Object r0 = o.a(r10);
        int r13 = r10 - 1;
        if (r12 == 0) goto L5;
        o.i(r0, r11 & r13, r12 + 1);
    L5:
        Object r14 = requireTable();
        int[] r15 = requireEntries();
        int r1 = 0;
    L6:
        if (r1 > r9) goto L11;
        int r2 = o.h(r14, r1);
    L8:
        if (r2 == 0) goto L10;
        int r3 = r2 - 1;
        int r4 = r15[r3];
        int r5 = o.b(r4, r9) | r1;
        int r6 = r5 & r13;
        int r7 = o.h(r0, r6);
        o.i(r0, r6, r2);
        r15[r3] = o.d(r5, r7, r13);
        r2 = o.c(r4, r9);
        goto L8
    L10:
        r1 = r1 + 1;
        goto L6
    L11:
        this.table = r0;
        setHashTableMask(r13);
        return r13;
    }

    private void setEntry(int r2, int r3) {
        requireEntries()[r2] = r3;
    }

    private void setHashTableMask(int r3) {
        int r4 = 32 - Integer.numberOfLeadingZeros(r3);
        this.metadata = o.d(this.metadata, r4, 31);
    }

    private void setKey(int r2, K r3) {
        requireKeys()[r2] = r3;
    }

    private void setValue(int r2, V r3) {
        requireValues()[r2] = r3;
    }

    private V value(int r2) {
        return (V) requireValues()[r2];
    }

    private void writeObject(ObjectOutputStream r4) throws IOException {
        r4.defaultWriteObject();
        r4.writeInt(size());
        Iterator<Map.Entry<K, V>> r0 = entrySetIterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        Map.Entry<K, V> r1 = r0.next();
        r4.writeObject(r1.getKey());
        r4.writeObject(r1.getValue());
        goto L4
    }

    void accessEntry(int r1) {
    }

    int adjustAfterRemove(int r1, int r2) {
        return r1 - 1;
    }

    @CanIgnoreReturnValue
    int allocArrays() {
        com.google.common.base.o.w(needsAllocArrays(), "Arrays already allocated");
        int r0 = this.metadata;
        int r1 = o.j(r0);
        this.table = o.a(r1);
        setHashTableMask(r1 - 1);
        this.entries = new int[r0];
        this.keys = new Object[r0];
        this.values = new Object[r0];
        return r0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (needsAllocArrays() == false) goto L5;
        return;
    L5:
        incrementModCount();
        Map<K, V> r0 = delegateOrNull();
        if (r0 == null) goto L8;
        this.metadata = Ints.e(size(), 3, 1073741823);
        r0.clear();
        this.table = null;
    L9:
        this.size = 0;
        return;
    L8:
        Arrays.fill(requireKeys(), 0, this.size, null);
        Arrays.fill(requireValues(), 0, this.size, null);
        o.g(requireTable());
        Arrays.fill(requireEntries(), 0, this.size, 0);
        goto L9
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(@CheckForNull Object r2) {
        Map<K, V> r0 = delegateOrNull();
        if (r0 == null) goto L6;
        return r0.containsKey(r2);
    L6:
        if (indexOf(r2) == (-1)) goto L8;
        return true;
    L8:
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(@CheckForNull Object r4) {
        Map<K, V> r0 = delegateOrNull();
        if (r0 != null) goto L5;
        int r1 = 0;
    L8:
        if (r1 >= this.size) goto L14;
        if (com.google.common.base.l.a(r4, value(r1)) == true) goto L11;
        r1 = r1 + 1;
        goto L8
    L11:
        return true;
    L14:
        return false;
    L5:
        return r0.containsValue(r4);
    }

    @VisibleForTesting
    @CanIgnoreReturnValue
    Map<K, V> convertToHashFloodingResistantImplementation() {
        Map<K, V> r0 = createHashFloodingResistantDelegate(hashTableMask() + 1);
        int r1 = firstEntryIndex();
    L3:
        if (r1 < 0) goto L5;
        r0.put(key(r1), value(r1));
        r1 = getSuccessor(r1);
        goto L3
    L5:
        this.table = r0;
        this.entries = null;
        this.keys = null;
        this.values = null;
        incrementModCount();
        return r0;
    }

    Set<Map.Entry<K, V>> createEntrySet() {
        return new d(this);
    }

    Map<K, V> createHashFloodingResistantDelegate(int r3) {
        return new LinkedHashMap(r3, 1.0f);
    }

    Set<K> createKeySet() {
        return new f(this);
    }

    Collection<V> createValues() {
        return new h(this);
    }

    @VisibleForTesting
    @CheckForNull
    Map<K, V> delegateOrNull() {
        Object r0 = this.table;
        if ((r0 instanceof Map) == true) goto L5;
        return null;
    L5:
        return (Map) r0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> r0 = this.entrySetView;
        if (r0 != null) goto L6;
        Set<Map.Entry<K, V>> r1 = createEntrySet();
        this.entrySetView = r1;
        return r1;
    L6:
        return r0;
    }

    Iterator<Map.Entry<K, V>> entrySetIterator() {
        Map<K, V> r0 = delegateOrNull();
        if (r0 == null) goto L7;
        return r0.entrySet().iterator();
    L7:
        return new b(this);
    }

    int firstEntryIndex() {
        if (isEmpty() == false) goto L5;
        return -1;
    L5:
        return 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public V get(@CheckForNull Object r2) {
        Map<K, V> r0 = delegateOrNull();
        if (r0 != null) goto L5;
        int r3 = indexOf(r2);
        if (r3 != (-1)) goto L10;
        return null;
    L10:
        accessEntry(r3);
        return value(r3);
    L5:
        return r0.get(r2);
    }

    int getSuccessor(int r2) {
        int r3 = r2 + 1;
        if (r3 < this.size) goto L7;
        return -1;
    L7:
        return r3;
    }

    void incrementModCount() {
        this.metadata += 32;
    }

    void init(int r4) {
        if (r4 < 0) goto L5;
        boolean r1 = true;
    L6:
        com.google.common.base.o.e(r1, "Expected size must be >= 0");
        this.metadata = Ints.e(r4, 1, 1073741823);
        return;
    L5:
        r1 = false;
        goto L6
    }

    void insertEntry(int r2, @ParametricNullness K r3, @ParametricNullness V r4, int r5, int r6) {
        setEntry(r2, o.d(r5, 0, r6));
        setKey(r2, r3);
        setValue(r2, r4);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        if (size() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> r0 = this.keySetView;
        if (r0 != null) goto L6;
        Set<K> r1 = createKeySet();
        this.keySetView = r1;
        return r1;
    L6:
        return r0;
    }

    Iterator<K> keySetIterator() {
        Map<K, V> r0 = delegateOrNull();
        if (r0 == null) goto L7;
        return r0.keySet().iterator();
    L7:
        return new a(this);
    }

    void moveLastEntry(int r10, int r11) {
        Object r0 = requireTable();
        int[] r1 = requireEntries();
        Object[] r2 = requireKeys();
        Object[] r3 = requireValues();
        int r4 = size() - 1;
        if (r10 >= r4) goto L11;
        Object r7 = r2[r4];
        r2[r10] = r7;
        r3[r10] = r3[r4];
        r2[r4] = null;
        r3[r4] = null;
        r1[r10] = r1[r4];
        r1[r4] = 0;
        int r5 = f0.d(r7) & r11;
        int r6 = o.h(r0, r5);
        int r8 = r4 + 1;
        if (r6 != r8) goto L7;
        o.i(r0, r5, r10 + 1);
        return;
    L7:
        int r9 = r6 - 1;
        int r12 = r1[r9];
        int r13 = o.c(r12, r11);
        if (r13 == r8) goto L9;
        r6 = r13;
        goto L7
    L9:
        r1[r9] = o.d(r12, r10 + 1, r11);
        return;
    L11:
        r2[r10] = null;
        r3[r10] = null;
        r1[r10] = 0;
    }

    @VisibleForTesting
    boolean needsAllocArrays() {
        if (this.table != null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CanIgnoreReturnValue
    @CheckForNull
    public V put(@ParametricNullness K r13, @ParametricNullness V r14) {
        if (needsAllocArrays() == false) goto L5;
        allocArrays();
    L5:
        Map<K, V> r0 = delegateOrNull();
        if (r0 != null) goto L8;
        int[] r1 = requireEntries();
        Object[] r2 = requireKeys();
        Object[] r3 = requireValues();
        int r4 = this.size;
        int r9 = r4 + 1;
        int r7 = f0.d(r13);
        int r5 = hashTableMask();
        int r6 = r7 & r5;
        int r8 = o.h(requireTable(), r6);
        if (r8 != 0) goto L14;
        if (r9 <= r5) goto L13;
    L12:
        int r10 = resizeTable(r5, o.e(r5), r7, r4);
    L31:
        resizeMeMaybe(r9);
        insertEntry(r4, r13, r14, r7, r10);
        this.size = r9;
        incrementModCount();
        return null;
    L13:
        o.i(requireTable(), r6, r9);
    L30:
        r10 = r5;
        goto L31
    L14:
        int r11 = o.b(r7, r5);
        int r12 = 0;
    L15:
        int r15 = r8 - 1;
        int r16 = r1[r15];
        if (o.b(r16, r5) == r11) goto L18;
    L21:
        int r17 = o.c(r16, r5);
        r12 = r12 + 1;
        if (r17 == 0) goto L24;
        r8 = r17;
        goto L15
    L24:
        if (r12 >= 9) goto L26;
        if (r9 > r5) goto L12;
        r1[r15] = o.d(r16, r9, r5);
        goto L30
    L26:
        return convertToHashFloodingResistantImplementation().put(r13, r14);
    L18:
        if (com.google.common.base.l.a(r13, r2[r15]) == false) goto L21;
        V r18 = (V) r3[r15];
        r3[r15] = r14;
        accessEntry(r15);
        return r18;
    L8:
        return r0.put(r13, r14);
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CanIgnoreReturnValue
    @CheckForNull
    public V remove(@CheckForNull Object r2) {
        Map<K, V> r0 = delegateOrNull();
        if (r0 != null) goto L5;
        V r3 = (V) removeHelper(r2);
        if (r3 != NOT_FOUND) goto L10;
        return null;
    L10:
        return r3;
    L5:
        return r0.remove(r2);
    }

    void resizeEntries(int r2) {
        this.entries = Arrays.copyOf(requireEntries(), r2);
        this.keys = Arrays.copyOf(requireKeys(), r2);
        this.values = Arrays.copyOf(requireValues(), r2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        Map<K, V> r0 = delegateOrNull();
        if (r0 == null) goto L6;
        return r0.size();
    L6:
        return this.size;
    }

    public void trimToSize() {
        if (needsAllocArrays() == false) goto L5;
        return;
    L5:
        Map<K, V> r0 = delegateOrNull();
        if (r0 == null) goto L9;
        Map<K, V> r1 = createHashFloodingResistantDelegate(size());
        r1.putAll(r0);
        this.table = r1;
        return;
    L9:
        int r2 = this.size;
        if (r2 >= requireEntries().length) goto L12;
        resizeEntries(r2);
    L12:
        int r3 = o.j(r2);
        int r4 = hashTableMask();
        if (r3 >= r4) goto L16;
        resizeTable(r4, r3, 0, 0);
        return;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> r0 = this.valuesView;
        if (r0 != null) goto L6;
        Collection<V> r1 = createValues();
        this.valuesView = r1;
        return r1;
    L6:
        return r0;
    }

    Iterator<V> valuesIterator() {
        Map<K, V> r0 = delegateOrNull();
        if (r0 == null) goto L7;
        return r0.values().iterator();
    L7:
        return new c(this);
    }
}
