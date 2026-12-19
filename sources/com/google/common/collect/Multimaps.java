package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.errorprone.annotations.concurrent.LazyInit;
import com.google.j2objc.annotations.Weak;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Multimaps {

    private static class CustomListMultimap<K, V> extends AbstractListMultimap<K, V> {

        @GwtIncompatible
        private static final long serialVersionUID = 0;
        transient com.google.common.base.s<? extends List<V>> factory;

        CustomListMultimap(Map<K, Collection<V>> r1, com.google.common.base.s<? extends List<V>> r2) {
            super(r1);
            this.factory = (com.google.common.base.s) com.google.common.base.o.p(r2);
        }

        @GwtIncompatible
        private void readObject(ObjectInputStream r2) throws IOException, ClassNotFoundException {
            r2.defaultReadObject();
            this.factory = (com.google.common.base.s) r2.readObject();
            setMap((Map) r2.readObject());
        }

        @GwtIncompatible
        private void writeObject(ObjectOutputStream r2) throws IOException {
            r2.defaultWriteObject();
            r2.writeObject(this.factory);
            r2.writeObject(backingMap());
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.c
        Map<K, Collection<V>> createAsMap() {
            return createMaybeNavigableAsMap();
        }

        @Override // com.google.common.collect.AbstractListMultimap, com.google.common.collect.AbstractMapBasedMultimap
        protected /* bridge */ /* synthetic */ Collection createCollection() {
            return createCollection();
        }

        @Override // com.google.common.collect.AbstractListMultimap, com.google.common.collect.AbstractMapBasedMultimap
        protected List<V> createCollection() {
            return this.factory.get();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.c
        Set<K> createKeySet() {
            return createMaybeNavigableKeySet();
        }
    }

    private static class CustomMultimap<K, V> extends AbstractMapBasedMultimap<K, V> {

        @GwtIncompatible
        private static final long serialVersionUID = 0;
        transient com.google.common.base.s<? extends Collection<V>> factory;

        CustomMultimap(Map<K, Collection<V>> r1, com.google.common.base.s<? extends Collection<V>> r2) {
            super(r1);
            this.factory = (com.google.common.base.s) com.google.common.base.o.p(r2);
        }

        @GwtIncompatible
        private void readObject(ObjectInputStream r2) throws IOException, ClassNotFoundException {
            r2.defaultReadObject();
            this.factory = (com.google.common.base.s) r2.readObject();
            setMap((Map) r2.readObject());
        }

        @GwtIncompatible
        private void writeObject(ObjectOutputStream r2) throws IOException {
            r2.defaultWriteObject();
            r2.writeObject(this.factory);
            r2.writeObject(backingMap());
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.c
        Map<K, Collection<V>> createAsMap() {
            return createMaybeNavigableAsMap();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap
        protected Collection<V> createCollection() {
            return this.factory.get();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.c
        Set<K> createKeySet() {
            return createMaybeNavigableKeySet();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap
        <E> Collection<E> unmodifiableCollectionSubclass(Collection<E> r2) {
            if ((r2 instanceof NavigableSet) == false) goto L7;
            return Sets.i((NavigableSet) r2);
        L7:
            if ((r2 instanceof SortedSet) == false) goto L11;
            return Collections.unmodifiableSortedSet((SortedSet) r2);
        L11:
            if ((r2 instanceof Set) == false) goto L15;
            return Collections.unmodifiableSet((Set) r2);
        L15:
            if ((r2 instanceof List) == false) goto L19;
            return Collections.unmodifiableList((List) r2);
        L19:
            return Collections.unmodifiableCollection(r2);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap
        Collection<V> wrapCollection(@ParametricNullness K r3, Collection<V> r4) {
            if ((r4 instanceof List) == false) goto L7;
            return wrapList(r3, (List) r4, null);
        L7:
            if ((r4 instanceof NavigableSet) == false) goto L11;
            return new AbstractMapBasedMultimap.m(this, r3, (NavigableSet) r4, null);
        L11:
            if ((r4 instanceof SortedSet) == false) goto L15;
            return new AbstractMapBasedMultimap.o(this, r3, (SortedSet) r4, null);
        L15:
            if ((r4 instanceof Set) == false) goto L19;
            return new AbstractMapBasedMultimap.n(this, r3, (Set) r4);
        L19:
            return new AbstractMapBasedMultimap.k(this, r3, r4, null);
        }
    }

    private static class CustomSetMultimap<K, V> extends AbstractSetMultimap<K, V> {

        @GwtIncompatible
        private static final long serialVersionUID = 0;
        transient com.google.common.base.s<? extends Set<V>> factory;

        CustomSetMultimap(Map<K, Collection<V>> r1, com.google.common.base.s<? extends Set<V>> r2) {
            super(r1);
            this.factory = (com.google.common.base.s) com.google.common.base.o.p(r2);
        }

        @GwtIncompatible
        private void readObject(ObjectInputStream r2) throws IOException, ClassNotFoundException {
            r2.defaultReadObject();
            this.factory = (com.google.common.base.s) r2.readObject();
            setMap((Map) r2.readObject());
        }

        @GwtIncompatible
        private void writeObject(ObjectOutputStream r2) throws IOException {
            r2.defaultWriteObject();
            r2.writeObject(this.factory);
            r2.writeObject(backingMap());
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.c
        Map<K, Collection<V>> createAsMap() {
            return createMaybeNavigableAsMap();
        }

        @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
        protected /* bridge */ /* synthetic */ Collection createCollection() {
            return createCollection();
        }

        @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
        protected Set<V> createCollection() {
            return this.factory.get();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.c
        Set<K> createKeySet() {
            return createMaybeNavigableKeySet();
        }

        @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
        <E> Collection<E> unmodifiableCollectionSubclass(Collection<E> r2) {
            if ((r2 instanceof NavigableSet) == false) goto L7;
            return Sets.i((NavigableSet) r2);
        L7:
            if ((r2 instanceof SortedSet) == false) goto L11;
            return Collections.unmodifiableSortedSet((SortedSet) r2);
        L11:
            return Collections.unmodifiableSet((Set) r2);
        }

        @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
        Collection<V> wrapCollection(@ParametricNullness K r3, Collection<V> r4) {
            if ((r4 instanceof NavigableSet) == false) goto L7;
            return new AbstractMapBasedMultimap.m(this, r3, (NavigableSet) r4, null);
        L7:
            if ((r4 instanceof SortedSet) == false) goto L11;
            return new AbstractMapBasedMultimap.o(this, r3, (SortedSet) r4, null);
        L11:
            return new AbstractMapBasedMultimap.n(this, r3, (Set) r4);
        }
    }

    private static class CustomSortedSetMultimap<K, V> extends AbstractSortedSetMultimap<K, V> {

        @GwtIncompatible
        private static final long serialVersionUID = 0;
        transient com.google.common.base.s<? extends SortedSet<V>> factory;

        @CheckForNull
        transient Comparator<? super V> valueComparator;

        CustomSortedSetMultimap(Map<K, Collection<V>> r1, com.google.common.base.s<? extends SortedSet<V>> r2) {
            super(r1);
            this.factory = (com.google.common.base.s) com.google.common.base.o.p(r2);
            this.valueComparator = r2.get().comparator();
        }

        @GwtIncompatible
        private void readObject(ObjectInputStream r2) throws IOException, ClassNotFoundException {
            r2.defaultReadObject();
            com.google.common.base.s<? extends SortedSet<V>> r0 = (com.google.common.base.s) r2.readObject();
            this.factory = r0;
            this.valueComparator = r0.get().comparator();
            setMap((Map) r2.readObject());
        }

        @GwtIncompatible
        private void writeObject(ObjectOutputStream r2) throws IOException {
            r2.defaultWriteObject();
            r2.writeObject(this.factory);
            r2.writeObject(backingMap());
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.c
        Map<K, Collection<V>> createAsMap() {
            return createMaybeNavigableAsMap();
        }

        @Override // com.google.common.collect.AbstractSortedSetMultimap, com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
        protected /* bridge */ /* synthetic */ Collection createCollection() {
            return createCollection();
        }

        @Override // com.google.common.collect.AbstractSortedSetMultimap, com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
        protected /* bridge */ /* synthetic */ Set createCollection() {
            return createCollection();
        }

        @Override // com.google.common.collect.AbstractSortedSetMultimap, com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
        protected SortedSet<V> createCollection() {
            return this.factory.get();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.c
        Set<K> createKeySet() {
            return createMaybeNavigableKeySet();
        }

        @Override // com.google.common.collect.AbstractSortedSetMultimap, com.google.common.collect.b1
        @CheckForNull
        public Comparator<? super V> valueComparator() {
            return this.valueComparator;
        }
    }

    private static class MapMultimap<K, V> extends com.google.common.collect.c<K, V> implements w0<K, V>, Serializable {
        private static final long serialVersionUID = 7845222491160860175L;
        final Map<K, V> map;

        class a extends Sets.a<V> {
            final /* synthetic */ Object a;
            final /* synthetic */ MapMultimap b;

            /* JADX INFO: renamed from: com.google.common.collect.Multimaps$MapMultimap$a$a, reason: collision with other inner class name */
            class C0366a implements Iterator<V> {
                int a;
                final /* synthetic */ a b;

                C0366a(a r1) {
                    this.b = r1;
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    if (this.a != 0) goto L7;
                    a r0 = this.b;
                    if (r0.b.map.containsKey(r0.a) == false) goto L7;
                    return true;
                L7:
                    return false;
                }

                @Override // java.util.Iterator
                @ParametricNullness
                public V next() {
                    if (hasNext() == false) goto L7;
                    this.a++;
                    a r0 = this.b;
                    return (V) l0.a(r0.b.map.get(r0.a));
                L7:
                    throw new NoSuchElementException();
                }

                @Override // java.util.Iterator
                public void remove() {
                    boolean r1 = true;
                    if (this.a == 1) goto L6;
                    r1 = false;
                L6:
                    m.e(r1);
                    this.a = -1;
                    a r0 = this.b;
                    r0.b.map.remove(r0.a);
                }
            }

            a(MapMultimap r1, Object r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<V> iterator() {
                return new C0366a(this);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return this.b.map.containsKey(this.a) ? 1 : 0;
            }
        }

        MapMultimap(Map<K, V> r1) {
            this.map = (Map) com.google.common.base.o.p(r1);
        }

        @Override // com.google.common.collect.j0
        public void clear() {
            this.map.clear();
        }

        @Override // com.google.common.collect.c, com.google.common.collect.j0
        public boolean containsEntry(@CheckForNull Object r2, @CheckForNull Object r3) {
            return this.map.entrySet().contains(Maps.j(r2, r3));
        }

        @Override // com.google.common.collect.j0
        public boolean containsKey(@CheckForNull Object r2) {
            return this.map.containsKey(r2);
        }

        @Override // com.google.common.collect.c, com.google.common.collect.j0
        public boolean containsValue(@CheckForNull Object r2) {
            return this.map.containsValue(r2);
        }

        @Override // com.google.common.collect.c
        Map<K, Collection<V>> createAsMap() {
            return new a(this);
        }

        @Override // com.google.common.collect.c
        Collection<Map.Entry<K, V>> createEntries() {
            throw new AssertionError("unreachable");
        }

        @Override // com.google.common.collect.c
        Set<K> createKeySet() {
            return this.map.keySet();
        }

        @Override // com.google.common.collect.c
        k0<K> createKeys() {
            return new c(this);
        }

        @Override // com.google.common.collect.c
        Collection<V> createValues() {
            return this.map.values();
        }

        @Override // com.google.common.collect.c, com.google.common.collect.j0
        public /* bridge */ /* synthetic */ Collection entries() {
            return entries();
        }

        @Override // com.google.common.collect.c, com.google.common.collect.j0
        public Set<Map.Entry<K, V>> entries() {
            return this.map.entrySet();
        }

        @Override // com.google.common.collect.c
        Iterator<Map.Entry<K, V>> entryIterator() {
            return this.map.entrySet().iterator();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.j0
        public /* bridge */ /* synthetic */ Collection get(@ParametricNullness Object r1) {
            return get(r1);
        }

        @Override // com.google.common.collect.j0
        public Set<V> get(@ParametricNullness K r2) {
            return new a(this, r2);
        }

        @Override // com.google.common.collect.c, com.google.common.collect.j0
        public int hashCode() {
            return this.map.hashCode();
        }

        @Override // com.google.common.collect.c, com.google.common.collect.j0
        public boolean put(@ParametricNullness K r1, @ParametricNullness V r2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.c, com.google.common.collect.j0
        public boolean putAll(j0<? extends K, ? extends V> r1) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.c, com.google.common.collect.j0
        public boolean putAll(@ParametricNullness K r1, Iterable<? extends V> r2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.c, com.google.common.collect.j0
        public boolean remove(@CheckForNull Object r2, @CheckForNull Object r3) {
            return this.map.entrySet().remove(Maps.j(r2, r3));
        }

        @Override // com.google.common.collect.j0
        public /* bridge */ /* synthetic */ Collection removeAll(@CheckForNull Object r1) {
            return removeAll(r1);
        }

        @Override // com.google.common.collect.j0
        public Set<V> removeAll(@CheckForNull Object r3) {
            HashSet r0 = new HashSet(2);
            if (this.map.containsKey(r3) == true) goto L5;
            return r0;
        L5:
            r0.add(this.map.remove(r3));
            return r0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.c, com.google.common.collect.j0
        public /* bridge */ /* synthetic */ Collection replaceValues(@ParametricNullness Object r1, Iterable r2) {
            return replaceValues(r1, r2);
        }

        @Override // com.google.common.collect.c, com.google.common.collect.j0
        public Set<V> replaceValues(@ParametricNullness K r1, Iterable<? extends V> r2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.j0
        public int size() {
            return this.map.size();
        }
    }

    private static class UnmodifiableListMultimap<K, V> extends UnmodifiableMultimap<K, V> implements i0<K, V> {
        private static final long serialVersionUID = 0;

        UnmodifiableListMultimap(i0<K, V> r1) {
            super(r1);
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.x, com.google.common.collect.z
        public i0<K, V> delegate() {
            return (i0) super.delegate();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.x, com.google.common.collect.z
        public /* bridge */ /* synthetic */ j0 delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.x, com.google.common.collect.z
        public /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.x, com.google.common.collect.j0
        public /* bridge */ /* synthetic */ Collection get(@ParametricNullness Object r1) {
            return get(r1);
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.x, com.google.common.collect.j0
        public List<V> get(@ParametricNullness K r2) {
            return Collections.unmodifiableList(delegate().get(r2));
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.x, com.google.common.collect.j0
        public /* bridge */ /* synthetic */ Collection removeAll(@CheckForNull Object r1) {
            return removeAll(r1);
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.x, com.google.common.collect.j0
        public List<V> removeAll(@CheckForNull Object r1) {
            throw new UnsupportedOperationException();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.x, com.google.common.collect.j0
        public /* bridge */ /* synthetic */ Collection replaceValues(@ParametricNullness Object r1, Iterable r2) {
            return replaceValues(r1, r2);
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.x, com.google.common.collect.j0
        public List<V> replaceValues(@ParametricNullness K r1, Iterable<? extends V> r2) {
            throw new UnsupportedOperationException();
        }
    }

    private static class UnmodifiableMultimap<K, V> extends x<K, V> implements Serializable {
        private static final long serialVersionUID = 0;
        final j0<K, V> delegate;

        @CheckForNull
        @LazyInit
        transient Collection<Map.Entry<K, V>> entries;

        @CheckForNull
        @LazyInit
        transient Set<K> keySet;

        @CheckForNull
        @LazyInit
        transient k0<K> keys;

        @CheckForNull
        @LazyInit
        transient Map<K, Collection<V>> map;

        @CheckForNull
        @LazyInit
        transient Collection<V> values;

        class a implements com.google.common.base.g<Collection<V>, Collection<V>> {
            a(UnmodifiableMultimap r1) {
            }

            public Collection<V> a(Collection<V> r1) {
                return Multimaps.a(r1);
            }

            @Override // com.google.common.base.g
            public /* bridge */ /* synthetic */ Object apply(Object r1) {
                return a((Collection) r1);
            }
        }

        UnmodifiableMultimap(j0<K, V> r1) {
            this.delegate = (j0) com.google.common.base.o.p(r1);
        }

        @Override // com.google.common.collect.x, com.google.common.collect.j0
        public Map<K, Collection<V>> asMap() {
            Map<K, Collection<V>> r0 = this.map;
            if (r0 != null) goto L6;
            Map<K, Collection<V>> r1 = Collections.unmodifiableMap(Maps.D(this.delegate.asMap(), new a(this)));
            this.map = r1;
            return r1;
        L6:
            return r0;
        }

        @Override // com.google.common.collect.x, com.google.common.collect.j0
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.x, com.google.common.collect.z
        protected j0<K, V> delegate() {
            return this.delegate;
        }

        @Override // com.google.common.collect.x, com.google.common.collect.z
        protected /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.x, com.google.common.collect.j0
        public Collection<Map.Entry<K, V>> entries() {
            Collection<Map.Entry<K, V>> r0 = this.entries;
            if (r0 != null) goto L6;
            Collection<Map.Entry<K, V>> r1 = Multimaps.b(this.delegate.entries());
            this.entries = r1;
            return r1;
        L6:
            return r0;
        }

        @Override // com.google.common.collect.x, com.google.common.collect.j0
        public Collection<V> get(@ParametricNullness K r2) {
            return Multimaps.a(this.delegate.get(r2));
        }

        @Override // com.google.common.collect.x, com.google.common.collect.j0
        public Set<K> keySet() {
            Set<K> r0 = this.keySet;
            if (r0 != null) goto L6;
            Set<K> r1 = Collections.unmodifiableSet(this.delegate.keySet());
            this.keySet = r1;
            return r1;
        L6:
            return r0;
        }

        @Override // com.google.common.collect.x, com.google.common.collect.j0
        public k0<K> keys() {
            k0<K> r0 = this.keys;
            if (r0 != null) goto L6;
            k0<K> r1 = Multisets.o(this.delegate.keys());
            this.keys = r1;
            return r1;
        L6:
            return r0;
        }

        @Override // com.google.common.collect.x, com.google.common.collect.j0
        public boolean put(@ParametricNullness K r1, @ParametricNullness V r2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.x, com.google.common.collect.j0
        public boolean putAll(j0<? extends K, ? extends V> r1) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.x, com.google.common.collect.j0
        public boolean putAll(@ParametricNullness K r1, Iterable<? extends V> r2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.x, com.google.common.collect.j0
        public boolean remove(@CheckForNull Object r1, @CheckForNull Object r2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.x, com.google.common.collect.j0
        public Collection<V> removeAll(@CheckForNull Object r1) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.x, com.google.common.collect.j0
        public Collection<V> replaceValues(@ParametricNullness K r1, Iterable<? extends V> r2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.x, com.google.common.collect.j0
        public Collection<V> values() {
            Collection<V> r0 = this.values;
            if (r0 != null) goto L6;
            Collection<V> r1 = Collections.unmodifiableCollection(this.delegate.values());
            this.values = r1;
            return r1;
        L6:
            return r0;
        }
    }

    private static class UnmodifiableSetMultimap<K, V> extends UnmodifiableMultimap<K, V> implements w0<K, V> {
        private static final long serialVersionUID = 0;

        UnmodifiableSetMultimap(w0<K, V> r1) {
            super(r1);
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.x, com.google.common.collect.z
        public /* bridge */ /* synthetic */ j0 delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.x, com.google.common.collect.z
        public w0<K, V> delegate() {
            return (w0) super.delegate();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.x, com.google.common.collect.z
        public /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.x, com.google.common.collect.j0
        public /* bridge */ /* synthetic */ Collection entries() {
            return entries();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.x, com.google.common.collect.j0
        public Set<Map.Entry<K, V>> entries() {
            return Maps.H(delegate().entries());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.x, com.google.common.collect.j0
        public /* bridge */ /* synthetic */ Collection get(@ParametricNullness Object r1) {
            return get(r1);
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.x, com.google.common.collect.j0
        public Set<V> get(@ParametricNullness K r2) {
            return Collections.unmodifiableSet(delegate().get(r2));
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.x, com.google.common.collect.j0
        public /* bridge */ /* synthetic */ Collection removeAll(@CheckForNull Object r1) {
            return removeAll(r1);
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.x, com.google.common.collect.j0
        public Set<V> removeAll(@CheckForNull Object r1) {
            throw new UnsupportedOperationException();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.x, com.google.common.collect.j0
        public /* bridge */ /* synthetic */ Collection replaceValues(@ParametricNullness Object r1, Iterable r2) {
            return replaceValues(r1, r2);
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.x, com.google.common.collect.j0
        public Set<V> replaceValues(@ParametricNullness K r1, Iterable<? extends V> r2) {
            throw new UnsupportedOperationException();
        }
    }

    private static class UnmodifiableSortedSetMultimap<K, V> extends UnmodifiableSetMultimap<K, V> implements b1<K, V> {
        private static final long serialVersionUID = 0;

        UnmodifiableSortedSetMultimap(b1<K, V> r1) {
            super(r1);
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.x, com.google.common.collect.z
        public b1<K, V> delegate() {
            return (b1) super.delegate();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.x, com.google.common.collect.z
        public /* bridge */ /* synthetic */ j0 delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.x, com.google.common.collect.z
        public /* bridge */ /* synthetic */ w0 delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.x, com.google.common.collect.z
        public /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.x, com.google.common.collect.j0
        public /* bridge */ /* synthetic */ Collection get(@ParametricNullness Object r1) {
            return get(r1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.x, com.google.common.collect.j0
        public /* bridge */ /* synthetic */ Set get(@ParametricNullness Object r1) {
            return get(r1);
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.x, com.google.common.collect.j0
        public SortedSet<V> get(@ParametricNullness K r2) {
            return Collections.unmodifiableSortedSet(delegate().get(r2));
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.x, com.google.common.collect.j0
        public /* bridge */ /* synthetic */ Collection removeAll(@CheckForNull Object r1) {
            return removeAll(r1);
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.x, com.google.common.collect.j0
        public /* bridge */ /* synthetic */ Set removeAll(@CheckForNull Object r1) {
            return removeAll(r1);
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.x, com.google.common.collect.j0
        public SortedSet<V> removeAll(@CheckForNull Object r1) {
            throw new UnsupportedOperationException();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.x, com.google.common.collect.j0
        public /* bridge */ /* synthetic */ Collection replaceValues(@ParametricNullness Object r1, Iterable r2) {
            return replaceValues(r1, r2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.x, com.google.common.collect.j0
        public /* bridge */ /* synthetic */ Set replaceValues(@ParametricNullness Object r1, Iterable r2) {
            return replaceValues(r1, r2);
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.x, com.google.common.collect.j0
        public SortedSet<V> replaceValues(@ParametricNullness K r1, Iterable<? extends V> r2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.b1
        @CheckForNull
        public Comparator<? super V> valueComparator() {
            return delegate().valueComparator();
        }
    }

    static final class a<K, V> extends Maps.u<K, Collection<V>> {

        @Weak
        private final j0<K, V> d;

        /* JADX INFO: renamed from: com.google.common.collect.Multimaps$a$a, reason: collision with other inner class name */
        class C0367a extends Maps.j<K, Collection<V>> {
            final /* synthetic */ a a;

            /* JADX INFO: renamed from: com.google.common.collect.Multimaps$a$a$a, reason: collision with other inner class name */
            class C0368a implements com.google.common.base.g<K, Collection<V>> {
                final /* synthetic */ C0367a a;

                C0368a(C0367a r1) {
                    this.a = r1;
                }

                public Collection<V> a(@ParametricNullness K r2) {
                    return a.g(this.a.a).get(r2);
                }

                @Override // com.google.common.base.g
                public /* bridge */ /* synthetic */ Object apply(@ParametricNullness Object r1) {
                    return a(r1);
                }
            }

            C0367a(a r1) {
                this.a = r1;
            }

            @Override // com.google.common.collect.Maps.j
            Map<K, Collection<V>> a() {
                return this.a;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, Collection<V>>> iterator() {
                return Maps.d(a.g(this.a).keySet(), new C0368a(this));
            }

            @Override // com.google.common.collect.Maps.j, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(@CheckForNull Object r2) {
                if (contains(r2) == true) goto L6;
                return false;
            L6:
                Map.Entry r3 = (Map.Entry) r2;
                Objects.requireNonNull(r3);
                this.a.j(r3.getKey());
                return true;
            }
        }

        a(j0<K, V> r1) {
            this.d = (j0) com.google.common.base.o.p(r1);
        }

        static /* synthetic */ j0 g(a r0) {
            return r0.d;
        }

        @Override // com.google.common.collect.Maps.u
        protected Set<Map.Entry<K, Collection<V>>> a() {
            return new C0367a(this);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            this.d.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@CheckForNull Object r2) {
            return this.d.containsKey(r2);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @CheckForNull
        public /* bridge */ /* synthetic */ Object get(@CheckForNull Object r1) {
            return h(r1);
        }

        @CheckForNull
        public Collection<V> h(@CheckForNull Object r2) {
            if (containsKey(r2) == true) goto L7;
            return null;
        L7:
            return this.d.get(r2);
        }

        @CheckForNull
        public Collection<V> i(@CheckForNull Object r2) {
            if (containsKey(r2) == true) goto L7;
            return null;
        L7:
            return this.d.removeAll(r2);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return this.d.isEmpty();
        }

        void j(@CheckForNull Object r2) {
            this.d.keySet().remove(r2);
        }

        @Override // com.google.common.collect.Maps.u, java.util.AbstractMap, java.util.Map
        public Set<K> keySet() {
            return this.d.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        @CheckForNull
        public /* bridge */ /* synthetic */ Object remove(@CheckForNull Object r1) {
            return i(r1);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.d.keySet().size();
        }
    }

    static abstract class b<K, V> extends AbstractCollection<Map.Entry<K, V>> {
        b() {
        }

        abstract j0<K, V> a();

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(@CheckForNull Object r3) {
            if ((r3 instanceof Map.Entry) == false) goto L6;
            Map.Entry r4 = (Map.Entry) r3;
            return a().containsEntry(r4.getKey(), r4.getValue());
        L6:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(@CheckForNull Object r3) {
            if ((r3 instanceof Map.Entry) == false) goto L6;
            Map.Entry r4 = (Map.Entry) r3;
            return a().remove(r4.getKey(), r4.getValue());
        L6:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return a().size();
        }
    }

    static class c<K, V> extends d<K> {

        @Weak
        final j0<K, V> a;

        class a extends e1<Map.Entry<K, Collection<V>>, k0.a<K>> {

            /* JADX INFO: renamed from: com.google.common.collect.Multimaps$c$a$a, reason: collision with other inner class name */
            class C0369a extends Multisets.b<K> {
                final /* synthetic */ Map.Entry a;

                C0369a(a r1, Map.Entry r2) {
                    this.a = r2;
                }

                @Override // com.google.common.collect.k0.a
                public int getCount() {
                    return ((Collection) this.a.getValue()).size();
                }

                @Override // com.google.common.collect.k0.a
                @ParametricNullness
                public K getElement() {
                    return (K) this.a.getKey();
                }
            }

            a(c r1, Iterator r2) {
                super(r2);
            }

            @Override // com.google.common.collect.e1
            /* bridge */ /* synthetic */ Object a(Object r1) {
                return b((Map.Entry) r1);
            }

            k0.a<K> b(Map.Entry<K, Collection<V>> r2) {
                return new C0369a(this, r2);
            }
        }

        c(j0<K, V> r1) {
            this.a = r1;
        }

        @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.a.clear();
        }

        @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.k0
        public boolean contains(@CheckForNull Object r2) {
            return this.a.containsKey(r2);
        }

        @Override // com.google.common.collect.k0
        public int count(@CheckForNull Object r2) {
            Collection r3 = (Collection) Maps.x(this.a.asMap(), r2);
            if (r3 != null) goto L6;
            return 0;
        L6:
            return r3.size();
        }

        @Override // com.google.common.collect.d
        int distinctElements() {
            return this.a.asMap().size();
        }

        @Override // com.google.common.collect.d
        Iterator<K> elementIterator() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.d, com.google.common.collect.k0
        public Set<K> elementSet() {
            return this.a.keySet();
        }

        @Override // com.google.common.collect.d
        Iterator<k0.a<K>> entryIterator() {
            return new a(this, this.a.asMap().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.k0
        public Iterator<K> iterator() {
            return Maps.m(this.a.entries().iterator());
        }

        @Override // com.google.common.collect.d, com.google.common.collect.k0
        public int remove(@CheckForNull Object r3, int r4) {
            m.b(r4, "occurrences");
            if (r4 == 0) goto L5;
            Collection r5 = (Collection) Maps.x(this.a.asMap(), r3);
            int r0 = 0;
            if (r5 != null) goto L9;
            return 0;
        L9:
            int r1 = r5.size();
            if (r4 < r1) goto L12;
            r5.clear();
        L15:
            return r1;
        L12:
            Iterator r6 = r5.iterator();
        L13:
            if (r0 >= r4) goto L15;
            r6.next();
            r6.remove();
            r0 = r0 + 1;
            goto L13
        L5:
            return count(r3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.k0
        public int size() {
            return this.a.size();
        }
    }

    static /* synthetic */ Collection a(Collection r0) {
        return e(r0);
    }

    static /* synthetic */ Collection b(Collection r0) {
        return d(r0);
    }

    static boolean c(j0<?, ?> r1, @CheckForNull Object r2) {
        if (r2 != r1) goto L6;
        return true;
    L6:
        if ((r2 instanceof j0) == true) goto L8;
        return false;
    L8:
        return r1.asMap().equals(((j0) r2).asMap());
    }

    private static <K, V> Collection<Map.Entry<K, V>> d(Collection<Map.Entry<K, V>> r1) {
        if ((r1 instanceof Set) == false) goto L7;
        return Maps.H((Set) r1);
    L7:
        return new Maps.r(Collections.unmodifiableCollection(r1));
    }

    private static <V> Collection<V> e(Collection<V> r1) {
        if ((r1 instanceof SortedSet) == false) goto L7;
        return Collections.unmodifiableSortedSet((SortedSet) r1);
    L7:
        if ((r1 instanceof Set) == false) goto L11;
        return Collections.unmodifiableSet((Set) r1);
    L11:
        if ((r1 instanceof List) == false) goto L15;
        return Collections.unmodifiableList((List) r1);
    L15:
        return Collections.unmodifiableCollection(r1);
    }
}
