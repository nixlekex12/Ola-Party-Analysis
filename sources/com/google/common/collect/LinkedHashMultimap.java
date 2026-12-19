package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class LinkedHashMultimap<K, V> extends LinkedHashMultimapGwtSerializationDependencies<K, V> {

    @GwtIncompatible
    private static final long serialVersionUID = 1;
    private transient ValueEntry<K, V> multimapHeaderEntry;

    @VisibleForTesting
    transient int valueSetCapacity;

    @VisibleForTesting
    static final class ValueEntry<K, V> extends ImmutableEntry<K, V> implements c<K, V> {

        @CheckForNull
        ValueEntry<K, V> nextInValueBucket;

        @CheckForNull
        ValueEntry<K, V> predecessorInMultimap;

        @CheckForNull
        c<K, V> predecessorInValueSet;
        final int smearedValueHash;

        @CheckForNull
        ValueEntry<K, V> successorInMultimap;

        @CheckForNull
        c<K, V> successorInValueSet;

        ValueEntry(@ParametricNullness K r1, @ParametricNullness V r2, int r3, @CheckForNull ValueEntry<K, V> r4) {
            super(r1, r2);
            this.smearedValueHash = r3;
            this.nextInValueBucket = r4;
        }

        static <K, V> ValueEntry<K, V> newHeader() {
            return new ValueEntry(null, null, 0, null);
        }

        public ValueEntry<K, V> getPredecessorInMultimap() {
            ValueEntry<K, V> r0 = this.predecessorInMultimap;
            Objects.requireNonNull(r0);
            return r0;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.c
        public c<K, V> getPredecessorInValueSet() {
            c<K, V> r0 = this.predecessorInValueSet;
            Objects.requireNonNull(r0);
            return r0;
        }

        public ValueEntry<K, V> getSuccessorInMultimap() {
            ValueEntry<K, V> r0 = this.successorInMultimap;
            Objects.requireNonNull(r0);
            return r0;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.c
        public c<K, V> getSuccessorInValueSet() {
            c<K, V> r0 = this.successorInValueSet;
            Objects.requireNonNull(r0);
            return r0;
        }

        boolean matchesValue(@CheckForNull Object r2, int r3) {
            if (this.smearedValueHash == r3) goto L5;
        L7:
            return false;
        L5:
            if (com.google.common.base.l.a(getValue(), r2) == false) goto L7;
            return true;
        }

        public void setPredecessorInMultimap(ValueEntry<K, V> r1) {
            this.predecessorInMultimap = r1;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.c
        public void setPredecessorInValueSet(c<K, V> r1) {
            this.predecessorInValueSet = r1;
        }

        public void setSuccessorInMultimap(ValueEntry<K, V> r1) {
            this.successorInMultimap = r1;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.c
        public void setSuccessorInValueSet(c<K, V> r1) {
            this.successorInValueSet = r1;
        }
    }

    class a implements Iterator<Map.Entry<K, V>> {
        ValueEntry<K, V> a;

        @CheckForNull
        ValueEntry<K, V> b;
        final /* synthetic */ LinkedHashMultimap c;

        a(LinkedHashMultimap r1) {
            this.c = r1;
            this.a = LinkedHashMultimap.access$300(r1).getSuccessorInMultimap();
        }

        public Map.Entry<K, V> a() {
            if (hasNext() == false) goto L7;
            ValueEntry<K, V> r0 = this.a;
            this.b = r0;
            this.a = r0.getSuccessorInMultimap();
            return r0;
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.a == LinkedHashMultimap.access$300(this.c)) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return a();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.b == null) goto L5;
            boolean r0 = true;
        L6:
            com.google.common.base.o.w(r0, "no calls to next() since the last call to remove()");
            this.c.remove(this.b.getKey(), this.b.getValue());
            this.b = null;
            return;
        L5:
            r0 = false;
            goto L6
        }
    }

    @VisibleForTesting
    final class b extends Sets.a<V> implements c<K, V> {

        @ParametricNullness
        private final K a;

        @VisibleForTesting
        ValueEntry<K, V>[] b;
        private int c;
        private int d;
        private c<K, V> f;
        private c<K, V> g;
        final /* synthetic */ LinkedHashMultimap h;

        class a implements Iterator<V> {
            c<K, V> a;

            @CheckForNull
            ValueEntry<K, V> b;
            int c;
            final /* synthetic */ b d;

            a(b r2) {
                this.d = r2;
                this.a = b.a(r2);
                this.c = b.b(r2);
            }

            private void a() {
                if (b.b(this.d) != this.c) goto L6;
                return;
            L6:
                throw new ConcurrentModificationException();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                a();
                if (this.a == this.d) goto L5;
                return true;
            L5:
                return false;
            }

            @Override // java.util.Iterator
            @ParametricNullness
            public V next() {
                if (hasNext() == false) goto L7;
                ValueEntry<K, V> r0 = (ValueEntry) this.a;
                V r1 = r0.getValue();
                this.b = r0;
                this.a = r0.getSuccessorInValueSet();
                return r1;
            L7:
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                a();
                if (this.b == null) goto L5;
                boolean r0 = true;
            L6:
                com.google.common.base.o.w(r0, "no calls to next() since the last call to remove()");
                this.d.remove(this.b.getValue());
                this.c = b.b(this.d);
                this.b = null;
                return;
            L5:
                r0 = false;
                goto L6
            }
        }

        b(@ParametricNullness LinkedHashMultimap r1, K r2, int r3) {
            this.h = r1;
            this.a = r2;
            this.f = this;
            this.g = this;
            this.b = new ValueEntry[f0.a(r3, 1.0d)];
        }

        static /* synthetic */ c a(b r0) {
            return r0.f;
        }

        static /* synthetic */ int b(b r0) {
            return r0.d;
        }

        private int c() {
            return this.b.length - 1;
        }

        private void d() {
            if (f0.b(this.c, this.b.length, 1.0d) == false) goto L7;
            int r0 = this.b.length * 2;
            ValueEntry<K, V>[] r1 = new ValueEntry[r0];
            this.b = r1;
            int r2 = r0 - 1;
            c<K, V> r3 = this.f;
        L5:
            if (r3 == this) goto L9;
            ValueEntry<K, V> r4 = (ValueEntry) r3;
            int r5 = r4.smearedValueHash & r2;
            r4.nextInValueBucket = r1[r5];
            r1[r5] = r4;
            r3 = r3.getSuccessorInValueSet();
            goto L5
        L9:
            return;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean add(@ParametricNullness V r6) {
            int r0 = f0.d(r6);
            int r1 = c() & r0;
            ValueEntry<K, V> r2 = this.b[r1];
            ValueEntry<K, V> r3 = r2;
        L3:
            if (r3 == null) goto L9;
            if (r3.matchesValue(r6, r0) == true) goto L6;
            r3 = r3.nextInValueBucket;
            goto L3
        L6:
            return false;
        L9:
            ValueEntry<K, V> r4 = new ValueEntry(this.a, r6, r0, r2);
            LinkedHashMultimap.access$200(this.g, r4);
            LinkedHashMultimap.access$200(r4, this);
            LinkedHashMultimap.access$400(LinkedHashMultimap.access$300(this.h).getPredecessorInMultimap(), r4);
            LinkedHashMultimap.access$400(r4, LinkedHashMultimap.access$300(this.h));
            this.b[r1] = r4;
            this.c++;
            this.d++;
            d();
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            Arrays.fill(this.b, null);
            this.c = 0;
            c<K, V> r0 = this.f;
        L3:
            if (r0 == this) goto L5;
            LinkedHashMultimap.access$600((ValueEntry) r0);
            r0 = r0.getSuccessorInValueSet();
            goto L3
        L5:
            LinkedHashMultimap.access$200(this, this);
            this.d++;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object r4) {
            int r0 = f0.d(r4);
            ValueEntry<K, V> r1 = this.b[c() & r0];
        L3:
            if (r1 == null) goto L9;
            if (r1.matchesValue(r4, r0) == true) goto L6;
            r1 = r1.nextInValueBucket;
            goto L3
        L6:
            return true;
        L9:
            return false;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.c
        public c<K, V> getPredecessorInValueSet() {
            return this.g;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.c
        public c<K, V> getSuccessorInValueSet() {
            return this.f;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<V> iterator() {
            return new a(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @CanIgnoreReturnValue
        public boolean remove(@CheckForNull Object r7) {
            int r0 = f0.d(r7);
            int r1 = c() & r0;
            ValueEntry<K, V> r2 = this.b[r1];
            ValueEntry<K, V> r3 = null;
        L3:
            if (r2 == null) goto L12;
            if (r2.matchesValue(r7, r0) == true) goto L6;
            r3 = r2;
            r2 = r2.nextInValueBucket;
            goto L3
        L6:
            if (r3 != null) goto L8;
            this.b[r1] = r2.nextInValueBucket;
        L9:
            LinkedHashMultimap.access$500(r2);
            LinkedHashMultimap.access$600(r2);
            this.c--;
            this.d++;
            return true;
        L8:
            r3.nextInValueBucket = r2.nextInValueBucket;
            goto L9
        L12:
            return false;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.c
        public void setPredecessorInValueSet(c<K, V> r1) {
            this.g = r1;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.c
        public void setSuccessorInValueSet(c<K, V> r1) {
            this.f = r1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.c;
        }
    }

    private interface c<K, V> {
        c<K, V> getPredecessorInValueSet();

        c<K, V> getSuccessorInValueSet();

        void setPredecessorInValueSet(c<K, V> r1);

        void setSuccessorInValueSet(c<K, V> r1);
    }

    private LinkedHashMultimap(int r1, int r2) {
        super(q0.e(r1));
        this.valueSetCapacity = 2;
        m.b(r2, "expectedValuesPerKey");
        this.valueSetCapacity = r2;
        ValueEntry<K, V> r3 = ValueEntry.newHeader();
        this.multimapHeaderEntry = r3;
        succeedsInMultimap(r3, r3);
    }

    static /* synthetic */ void access$200(c r0, c r1) {
        succeedsInValueSet(r0, r1);
    }

    static /* synthetic */ ValueEntry access$300(LinkedHashMultimap r0) {
        return r0.multimapHeaderEntry;
    }

    static /* synthetic */ void access$400(ValueEntry r0, ValueEntry r1) {
        succeedsInMultimap(r0, r1);
    }

    static /* synthetic */ void access$500(c r0) {
        deleteFromValueSet(r0);
    }

    static /* synthetic */ void access$600(ValueEntry r0) {
        deleteFromMultimap(r0);
    }

    public static <K, V> LinkedHashMultimap<K, V> create() {
        return new LinkedHashMultimap(16, 2);
    }

    public static <K, V> LinkedHashMultimap<K, V> create(int r1, int r2) {
        return new LinkedHashMultimap(Maps.e(r1), Maps.e(r2));
    }

    public static <K, V> LinkedHashMultimap<K, V> create(j0<? extends K, ? extends V> r2) {
        LinkedHashMultimap<K, V> r0 = create(r2.keySet().size(), 2);
        r0.putAll(r2);
        return r0;
    }

    private static <K, V> void deleteFromMultimap(ValueEntry<K, V> r1) {
        succeedsInMultimap(r1.getPredecessorInMultimap(), r1.getSuccessorInMultimap());
    }

    private static <K, V> void deleteFromValueSet(c<K, V> r1) {
        succeedsInValueSet(r1.getPredecessorInValueSet(), r1.getSuccessorInValueSet());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @GwtIncompatible
    private void readObject(ObjectInputStream r7) throws IOException, ClassNotFoundException {
        r7.defaultReadObject();
        ValueEntry<K, V> r0 = ValueEntry.newHeader();
        this.multimapHeaderEntry = r0;
        succeedsInMultimap(r0, r0);
        this.valueSetCapacity = 2;
        int r1 = r7.readInt();
        Map r2 = q0.e(12);
        int r3 = 0;
        int r4 = 0;
    L3:
        if (r4 >= r1) goto L5;
        Object r5 = r7.readObject();
        r2.put(r5, createCollection(r5));
        r4 = r4 + 1;
        goto L3
    L5:
        int r6 = r7.readInt();
    L6:
        if (r3 >= r6) goto L8;
        Object r8 = r7.readObject();
        Object r9 = r7.readObject();
        Collection r10 = (Collection) r2.get(r8);
        Objects.requireNonNull(r10);
        r10.add(r9);
        r3 = r3 + 1;
        goto L6
    L8:
        setMap(r2);
    }

    private static <K, V> void succeedsInMultimap(ValueEntry<K, V> r0, ValueEntry<K, V> r1) {
        r0.setSuccessorInMultimap(r1);
        r1.setPredecessorInMultimap(r0);
    }

    private static <K, V> void succeedsInValueSet(c<K, V> r0, c<K, V> r1) {
        r0.setSuccessorInValueSet(r1);
        r1.setPredecessorInValueSet(r0);
    }

    @GwtIncompatible
    private void writeObject(ObjectOutputStream r4) throws IOException {
        r4.defaultWriteObject();
        r4.writeInt(keySet().size());
        Iterator<K> r0 = keySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r4.writeObject(r0.next());
        goto L4
    L6:
        r4.writeInt(size());
        Iterator<Map.Entry<K, V>> r1 = entries().iterator();
    L8:
        if (r1.hasNext() == false) goto L10;
        Map.Entry<K, V> r2 = r1.next();
        r4.writeObject(r2.getKey());
        r4.writeObject(r2.getValue());
        goto L8
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.c, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ Map asMap() {
        return super.asMap();
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.j0
    public void clear() {
        super.clear();
        ValueEntry<K, V> r0 = this.multimapHeaderEntry;
        succeedsInMultimap(r0, r0);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ boolean containsEntry(@CheckForNull Object r1, @CheckForNull Object r2) {
        return super.containsEntry(r1, r2);
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ boolean containsKey(@CheckForNull Object r1) {
        return super.containsKey(r1);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ boolean containsValue(@CheckForNull Object r1) {
        return super.containsValue(r1);
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
    /* bridge */ /* synthetic */ Collection createCollection() {
        return createCollection();
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap
    Collection<V> createCollection(@ParametricNullness K r3) {
        return new b(this, r3, this.valueSetCapacity);
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
    Set<V> createCollection() {
        return q0.f(this.valueSetCapacity);
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.c, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ Collection entries() {
        return entries();
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.c, com.google.common.collect.j0
    public Set<Map.Entry<K, V>> entries() {
        return super.entries();
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.c
    Iterator<Map.Entry<K, V>> entryIterator() {
        return new a(this);
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.c, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ boolean equals(@CheckForNull Object r1) {
        return super.equals(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ Set get(@ParametricNullness Object r1) {
        return super.get(r1);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    public Set<K> keySet() {
        return super.keySet();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ k0 keys() {
        return super.keys();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.c, com.google.common.collect.j0
    @CanIgnoreReturnValue
    public /* bridge */ /* synthetic */ boolean put(@ParametricNullness Object r1, @ParametricNullness Object r2) {
        return super.put(r1, r2);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    @CanIgnoreReturnValue
    public /* bridge */ /* synthetic */ boolean putAll(j0 r1) {
        return super.putAll(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.c, com.google.common.collect.j0
    @CanIgnoreReturnValue
    public /* bridge */ /* synthetic */ boolean putAll(@ParametricNullness Object r1, Iterable r2) {
        return super.putAll(r1, r2);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    @CanIgnoreReturnValue
    public /* bridge */ /* synthetic */ boolean remove(@CheckForNull Object r1, @CheckForNull Object r2) {
        return super.remove(r1, r2);
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.j0
    @CanIgnoreReturnValue
    public /* bridge */ /* synthetic */ Set removeAll(@CheckForNull Object r1) {
        return super.removeAll(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.c, com.google.common.collect.j0
    @CanIgnoreReturnValue
    public /* bridge */ /* synthetic */ Collection replaceValues(@ParametricNullness Object r1, Iterable r2) {
        return replaceValues(r1, r2);
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.c, com.google.common.collect.j0
    @CanIgnoreReturnValue
    public Set<V> replaceValues(@ParametricNullness K r1, Iterable<? extends V> r2) {
        return super.replaceValues(r1, r2);
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ int size() {
        return super.size();
    }

    @Override // com.google.common.collect.c
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.c
    Iterator<V> valueIterator() {
        return Maps.L(entryIterator());
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.c, com.google.common.collect.j0
    public Collection<V> values() {
        return super.values();
    }
}
