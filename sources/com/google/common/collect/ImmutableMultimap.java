package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotCall;
import com.google.errorprone.annotations.DoNotMock;
import com.google.j2objc.annotations.Weak;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ImmutableMultimap<K, V> extends j<K, V> implements Serializable {
    private static final long serialVersionUID = 0;
    final transient ImmutableMap<K, ? extends ImmutableCollection<V>> map;
    final transient int size;

    private static class EntryCollection<K, V> extends ImmutableCollection<Map.Entry<K, V>> {
        private static final long serialVersionUID = 0;

        @Weak
        final ImmutableMultimap<K, V> multimap;

        EntryCollection(ImmutableMultimap<K, V> r1) {
            this.multimap = r1;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object r3) {
            if ((r3 instanceof Map.Entry) == false) goto L6;
            Map.Entry r4 = (Map.Entry) r3;
            return this.multimap.containsEntry(r4.getKey(), r4.getValue());
        L6:
            return false;
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return this.multimap.isPartialView();
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public h1<Map.Entry<K, V>> iterator() {
            return this.multimap.entryIterator();
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.multimap.size();
        }
    }

    class Keys extends ImmutableMultiset<K> {
        final /* synthetic */ ImmutableMultimap this$0;

        Keys(ImmutableMultimap r1) {
            this.this$0 = r1;
        }

        @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object r2) {
            return this.this$0.containsKey(r2);
        }

        @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.k0
        public int count(@CheckForNull Object r2) {
            ImmutableCollection<V> r3 = this.this$0.map.get(r2);
            if (r3 != null) goto L6;
            return 0;
        L6:
            return r3.size();
        }

        @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.k0
        public ImmutableSet<K> elementSet() {
            return this.this$0.keySet();
        }

        @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.k0
        public /* bridge */ /* synthetic */ Set elementSet() {
            return elementSet();
        }

        @Override // com.google.common.collect.ImmutableMultiset
        k0.a<K> getEntry(int r2) {
            Map.Entry<K, ? extends ImmutableCollection<V>> r3 = this.this$0.map.entrySet().asList().get(r2);
            return Multisets.g(r3.getKey(), r3.getValue().size());
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.k0
        public int size() {
            return this.this$0.size();
        }

        @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection
        @GwtIncompatible
        Object writeReplace() {
            return new KeysSerializedForm(this.this$0);
        }
    }

    @GwtIncompatible
    private static final class KeysSerializedForm implements Serializable {
        final ImmutableMultimap<?, ?> multimap;

        KeysSerializedForm(ImmutableMultimap<?, ?> r1) {
            this.multimap = r1;
        }

        Object readResolve() {
            return this.multimap.keys();
        }
    }

    private static final class Values<K, V> extends ImmutableCollection<V> {
        private static final long serialVersionUID = 0;

        @Weak
        private final transient ImmutableMultimap<K, V> multimap;

        Values(ImmutableMultimap<K, V> r1) {
            this.multimap = r1;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object r2) {
            return this.multimap.containsValue(r2);
        }

        @Override // com.google.common.collect.ImmutableCollection
        @GwtIncompatible
        int copyIntoArray(Object[] r3, int r4) {
            h1<? extends ImmutableCollection<V>> r0 = this.multimap.map.values().iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            r4 = r0.next().copyIntoArray(r3, r4);
            goto L4
        L6:
            return r4;
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return true;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public h1<V> iterator() {
            return this.multimap.valueIterator();
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.multimap.size();
        }
    }

    class a extends h1<Map.Entry<K, V>> {
        final Iterator<? extends Map.Entry<K, ? extends ImmutableCollection<V>>> a;

        @CheckForNull
        K b;
        Iterator<V> c;
        final /* synthetic */ ImmutableMultimap d;

        a(ImmutableMultimap r1) {
            this.d = r1;
            this.a = r1.map.entrySet().iterator();
            this.b = null;
            this.c = Iterators.h();
        }

        public Map.Entry<K, V> a() {
            if (this.c.hasNext() == true) goto L5;
            Map.Entry<K, ? extends ImmutableCollection<V>> r0 = this.a.next();
            this.b = r0.getKey();
            this.c = r0.getValue().iterator();
        L5:
            K r1 = this.b;
            Objects.requireNonNull(r1);
            return Maps.j(r1, this.c.next());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.c.hasNext() == false) goto L5;
        L8:
            return true;
        L5:
            if (this.a.hasNext() == true) goto L8;
            return false;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return a();
        }
    }

    class b extends h1<V> {
        Iterator<? extends ImmutableCollection<V>> a;
        Iterator<V> b;
        final /* synthetic */ ImmutableMultimap c;

        b(ImmutableMultimap r1) {
            this.c = r1;
            this.a = r1.map.values().iterator();
            this.b = Iterators.h();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.b.hasNext() == false) goto L5;
        L8:
            return true;
        L5:
            if (this.a.hasNext() == true) goto L8;
            return false;
        }

        @Override // java.util.Iterator
        public V next() {
            if (this.b.hasNext() == true) goto L6;
            this.b = this.a.next().iterator();
        L6:
            return this.b.next();
        }
    }

    @DoNotMock
    public static class c<K, V> {
        final Map<K, Collection<V>> a;

        @CheckForNull
        Comparator<? super K> b;

        @CheckForNull
        Comparator<? super V> c;

        public c() {
            this.a = q0.h();
        }

        public ImmutableMultimap<K, V> a() {
            Collection r0 = this.a.entrySet();
            Comparator<? super K> r1 = this.b;
            if (r1 == null) goto L6;
            r0 = Ordering.from(r1).onKeys().immutableSortedCopy(r0);
        L6:
            return ImmutableListMultimap.fromMapEntries(r0, this.c);
        }

        Collection<V> b() {
            return new ArrayList();
        }

        @CanIgnoreReturnValue
        public c<K, V> c(K r3, V r4) {
            m.a(r3, r4);
            Collection<V> r0 = this.a.get(r3);
            if (r0 != null) goto L5;
            Map<K, Collection<V>> r1 = this.a;
            Collection<V> r2 = b();
            r1.put(r3, r2);
            r0 = r2;
        L5:
            r0.add(r4);
            return this;
        }

        @CanIgnoreReturnValue
        public c<K, V> d(Map.Entry<? extends K, ? extends V> r2) {
            return c(r2.getKey(), r2.getValue());
        }

        @CanIgnoreReturnValue
        @Beta
        public c<K, V> e(Iterable<? extends Map.Entry<? extends K, ? extends V>> r2) {
            Iterator<? extends Map.Entry<? extends K, ? extends V>> r3 = r2.iterator();
        L4:
            if (r3.hasNext() == false) goto L6;
            d(r3.next());
            goto L4
        L6:
            return this;
        }
    }

    @GwtIncompatible
    static class d {
        static final v0.b<ImmutableMultimap> a = null;
        static final v0.b<ImmutableMultimap> b = null;

        static {
            a = v0.a(ImmutableMultimap.class, "map");
            b = v0.a(ImmutableMultimap.class, "size");
        }
    }

    ImmutableMultimap(ImmutableMap<K, ? extends ImmutableCollection<V>> r1, int r2) {
        this.map = r1;
        this.size = r2;
    }

    public static <K, V> c<K, V> builder() {
        return new c();
    }

    public static <K, V> ImmutableMultimap<K, V> copyOf(j0<? extends K, ? extends V> r2) {
        if ((r2 instanceof ImmutableMultimap) == false) goto L8;
        ImmutableMultimap<K, V> r0 = (ImmutableMultimap) r2;
        if (r0.isPartialView() == true) goto L8;
        return r0;
    L8:
        return ImmutableListMultimap.copyOf(r2);
    }

    @Beta
    public static <K, V> ImmutableMultimap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> r0) {
        return ImmutableListMultimap.copyOf(r0);
    }

    public static <K, V> ImmutableMultimap<K, V> of() {
        return ImmutableListMultimap.of();
    }

    public static <K, V> ImmutableMultimap<K, V> of(K r0, V r1) {
        return ImmutableListMultimap.of(r0, r1);
    }

    public static <K, V> ImmutableMultimap<K, V> of(K r0, V r1, K r2, V r3) {
        return ImmutableListMultimap.of(r0, r1, r2, r3);
    }

    public static <K, V> ImmutableMultimap<K, V> of(K r0, V r1, K r2, V r3, K r4, V r5) {
        return ImmutableListMultimap.of(r0, r1, r2, r3, r4, r5);
    }

    public static <K, V> ImmutableMultimap<K, V> of(K r0, V r1, K r2, V r3, K r4, V r5, K r6, V r7) {
        return ImmutableListMultimap.of(r0, r1, r2, r3, r4, r5, r6, r7);
    }

    public static <K, V> ImmutableMultimap<K, V> of(K r0, V r1, K r2, V r3, K r4, V r5, K r6, V r7, K r8, V r9) {
        return ImmutableListMultimap.of(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    public ImmutableMap<K, Collection<V>> asMap() {
        return this.map;
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ Map asMap() {
        return asMap();
    }

    @Override // com.google.common.collect.j0
    @DoNotCall
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ boolean containsEntry(@CheckForNull Object r1, @CheckForNull Object r2) {
        return super.containsEntry(r1, r2);
    }

    @Override // com.google.common.collect.j0
    public boolean containsKey(@CheckForNull Object r2) {
        return this.map.containsKey(r2);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    public boolean containsValue(@CheckForNull Object r1) {
        if (r1 != null) goto L4;
    L6:
        return false;
    L4:
        if (super.containsValue(r1) == false) goto L6;
        return true;
    }

    @Override // com.google.common.collect.c
    Map<K, Collection<V>> createAsMap() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.c
    ImmutableCollection<Map.Entry<K, V>> createEntries() {
        return new EntryCollection(this);
    }

    @Override // com.google.common.collect.c
    /* bridge */ /* synthetic */ Collection createEntries() {
        return createEntries();
    }

    @Override // com.google.common.collect.c
    Set<K> createKeySet() {
        throw new AssertionError("unreachable");
    }

    @Override // com.google.common.collect.c
    ImmutableMultiset<K> createKeys() {
        return new Keys(this);
    }

    @Override // com.google.common.collect.c
    /* bridge */ /* synthetic */ k0 createKeys() {
        return createKeys();
    }

    @Override // com.google.common.collect.c
    ImmutableCollection<V> createValues() {
        return new Values(this);
    }

    @Override // com.google.common.collect.c
    /* bridge */ /* synthetic */ Collection createValues() {
        return createValues();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    public ImmutableCollection<Map.Entry<K, V>> entries() {
        return (ImmutableCollection) super.entries();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ Collection entries() {
        return entries();
    }

    @Override // com.google.common.collect.c
    h1<Map.Entry<K, V>> entryIterator() {
        return new a(this);
    }

    @Override // com.google.common.collect.c
    /* bridge */ /* synthetic */ Iterator entryIterator() {
        return entryIterator();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ boolean equals(@CheckForNull Object r1) {
        return super.equals(r1);
    }

    @Override // com.google.common.collect.j0
    public abstract ImmutableCollection<V> get(K r1);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.j0
    public /* bridge */ /* synthetic */ Collection get(Object r1) {
        return get(r1);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public abstract ImmutableMultimap<V, K> inverse();

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    boolean isPartialView() {
        return this.map.isPartialView();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    public ImmutableSet<K> keySet() {
        return this.map.keySet();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ Set keySet() {
        return keySet();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    public ImmutableMultiset<K> keys() {
        return (ImmutableMultiset) super.keys();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ k0 keys() {
        return keys();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final boolean put(K r1, V r2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final boolean putAll(j0<? extends K, ? extends V> r1) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final boolean putAll(K r1, Iterable<? extends V> r2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final boolean remove(@CheckForNull Object r1, @CheckForNull Object r2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.j0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public ImmutableCollection<V> removeAll(@CheckForNull Object r1) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.j0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public /* bridge */ /* synthetic */ Collection removeAll(@CheckForNull Object r1) {
        return removeAll(r1);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public ImmutableCollection<V> replaceValues(K r1, Iterable<? extends V> r2) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.c, com.google.common.collect.j0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public /* bridge */ /* synthetic */ Collection replaceValues(Object r1, Iterable r2) {
        return replaceValues(r1, r2);
    }

    @Override // com.google.common.collect.j0
    public int size() {
        return this.size;
    }

    @Override // com.google.common.collect.c
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.c
    h1<V> valueIterator() {
        return new b(this);
    }

    @Override // com.google.common.collect.c
    /* bridge */ /* synthetic */ Iterator valueIterator() {
        return valueIterator();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    public ImmutableCollection<V> values() {
        return (ImmutableCollection) super.values();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ Collection values() {
        return values();
    }
}
