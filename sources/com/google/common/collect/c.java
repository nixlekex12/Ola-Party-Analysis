package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class c<K, V> implements j0<K, V> {

    @CheckForNull
    @LazyInit
    private transient Map<K, Collection<V>> asMap;

    @CheckForNull
    @LazyInit
    private transient Collection<Map.Entry<K, V>> entries;

    @CheckForNull
    @LazyInit
    private transient Set<K> keySet;

    @CheckForNull
    @LazyInit
    private transient k0<K> keys;

    @CheckForNull
    @LazyInit
    private transient Collection<V> values;

    class a extends Multimaps.b<K, V> {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // com.google.common.collect.Multimaps.b
        j0<K, V> a() {
            return this.a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<Map.Entry<K, V>> iterator() {
            return this.a.entryIterator();
        }
    }

    class b extends c<K, V>.a implements Set<Map.Entry<K, V>> {
        b(c r1) {
            super(r1);
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(@CheckForNull Object r1) {
            return Sets.a(this, r1);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return Sets.b(this);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.c$c, reason: collision with other inner class name */
    class C0374c extends AbstractCollection<V> {
        final /* synthetic */ c a;

        C0374c(c r1) {
            this.a = r1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(@CheckForNull Object r2) {
            return this.a.containsValue(r2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return this.a.valueIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.a.size();
        }
    }

    c() {
    }

    @Override // com.google.common.collect.j0
    public Map<K, Collection<V>> asMap() {
        Map<K, Collection<V>> r0 = this.asMap;
        if (r0 != null) goto L6;
        Map<K, Collection<V>> r1 = createAsMap();
        this.asMap = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.google.common.collect.j0
    public boolean containsEntry(@CheckForNull Object r2, @CheckForNull Object r3) {
        Collection<V> r4 = asMap().get(r2);
        if (r4 != null) goto L5;
    L7:
        return false;
    L5:
        if (r4.contains(r3) == false) goto L7;
        return true;
    }

    @Override // com.google.common.collect.j0
    public boolean containsValue(@CheckForNull Object r3) {
        Iterator<Collection<V>> r0 = asMap().values().iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        if (r0.next().contains(r3) == false) goto L4;
        return true;
    L9:
        return false;
    }

    abstract Map<K, Collection<V>> createAsMap();

    abstract Collection<Map.Entry<K, V>> createEntries();

    abstract Set<K> createKeySet();

    abstract k0<K> createKeys();

    abstract Collection<V> createValues();

    @Override // com.google.common.collect.j0
    public Collection<Map.Entry<K, V>> entries() {
        Collection<Map.Entry<K, V>> r0 = this.entries;
        if (r0 != null) goto L6;
        Collection<Map.Entry<K, V>> r1 = createEntries();
        this.entries = r1;
        return r1;
    L6:
        return r0;
    }

    abstract Iterator<Map.Entry<K, V>> entryIterator();

    @Override // com.google.common.collect.j0
    public boolean equals(@CheckForNull Object r1) {
        return Multimaps.c(this, r1);
    }

    @Override // com.google.common.collect.j0
    public int hashCode() {
        return asMap().hashCode();
    }

    @Override // com.google.common.collect.j0
    public boolean isEmpty() {
        if (size() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.google.common.collect.j0
    public Set<K> keySet() {
        Set<K> r0 = this.keySet;
        if (r0 != null) goto L6;
        Set<K> r1 = createKeySet();
        this.keySet = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.google.common.collect.j0
    public k0<K> keys() {
        k0<K> r0 = this.keys;
        if (r0 != null) goto L6;
        k0<K> r1 = createKeys();
        this.keys = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.google.common.collect.j0
    @CanIgnoreReturnValue
    public boolean put(@ParametricNullness K r1, @ParametricNullness V r2) {
        return get(r1).add(r2);
    }

    @Override // com.google.common.collect.j0
    @CanIgnoreReturnValue
    public boolean putAll(j0<? extends K, ? extends V> r4) {
        Iterator<Map.Entry<? extends K, ? extends V>> r5 = r4.entries().iterator();
        boolean r0 = false;
    L4:
        if (r5.hasNext() == false) goto L6;
        Map.Entry<? extends K, ? extends V> r1 = r5.next();
        r0 = r0 | put(r1.getKey(), r1.getValue());
        goto L4
    L6:
        return r0;
    }

    @Override // com.google.common.collect.j0
    @CanIgnoreReturnValue
    public boolean putAll(@ParametricNullness K r4, Iterable<? extends V> r5) {
        com.google.common.base.o.p(r5);
        if ((r5 instanceof Collection) == false) goto L11;
        Collection<? extends V> r6 = (Collection) r5;
        if (r6.isEmpty() == false) goto L7;
    L9:
        return false;
    L7:
        if (get(r4).addAll(r6) == false) goto L9;
        return true;
    L11:
        Iterator<? extends V> r7 = r5.iterator();
        if (r7.hasNext() == true) goto L14;
    L16:
        return false;
    L14:
        if (Iterators.a(get(r4), r7) == false) goto L16;
        return true;
    }

    @Override // com.google.common.collect.j0
    @CanIgnoreReturnValue
    public boolean remove(@CheckForNull Object r2, @CheckForNull Object r3) {
        Collection<V> r4 = asMap().get(r2);
        if (r4 != null) goto L5;
    L7:
        return false;
    L5:
        if (r4.remove(r3) == false) goto L7;
        return true;
    }

    @Override // com.google.common.collect.j0
    @CanIgnoreReturnValue
    public Collection<V> replaceValues(@ParametricNullness K r2, Iterable<? extends V> r3) {
        com.google.common.base.o.p(r3);
        Collection<V> r0 = removeAll(r2);
        putAll(r2, r3);
        return r0;
    }

    public String toString() {
        return asMap().toString();
    }

    Iterator<V> valueIterator() {
        return Maps.L(entries().iterator());
    }

    @Override // com.google.common.collect.j0
    public Collection<V> values() {
        Collection<V> r0 = this.values;
        if (r0 != null) goto L6;
        Collection<V> r1 = createValues();
        this.values = r1;
        return r1;
    L6:
        return r0;
    }
}
