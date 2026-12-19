package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class AbstractMapBasedMultimap<K, V> extends com.google.common.collect.c<K, V> implements Serializable {
    private static final long serialVersionUID = 2447537837011683357L;
    private transient Map<K, Collection<V>> map;
    private transient int totalSize;

    class a extends AbstractMapBasedMultimap<K, V>.d<V> {
        a(AbstractMapBasedMultimap r1) {
            super(r1);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.d
        @ParametricNullness
        V a(@ParametricNullness K r1, @ParametricNullness V r2) {
            return r2;
        }
    }

    class b extends AbstractMapBasedMultimap<K, V>.d<Map.Entry<K, V>> {
        b(AbstractMapBasedMultimap r1) {
            super(r1);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.d
        /* bridge */ /* synthetic */ Object a(@ParametricNullness Object r1, @ParametricNullness Object r2) {
            return b(r1, r2);
        }

        Map.Entry<K, V> b(@ParametricNullness K r1, @ParametricNullness V r2) {
            return Maps.j(r1, r2);
        }
    }

    private class c extends Maps.u<K, Collection<V>> {
        final transient Map<K, Collection<V>> d;
        final /* synthetic */ AbstractMapBasedMultimap f;

        class a extends Maps.j<K, Collection<V>> {
            final /* synthetic */ c a;

            a(c r1) {
                this.a = r1;
            }

            @Override // com.google.common.collect.Maps.j
            Map<K, Collection<V>> a() {
                return this.a;
            }

            @Override // com.google.common.collect.Maps.j, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(@CheckForNull Object r2) {
                return com.google.common.collect.n.c(this.a.d.entrySet(), r2);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, Collection<V>>> iterator() {
                return new b(this.a);
            }

            @Override // com.google.common.collect.Maps.j, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(@CheckForNull Object r2) {
                if (contains(r2) == true) goto L6;
                return false;
            L6:
                Map.Entry r3 = (Map.Entry) r2;
                Objects.requireNonNull(r3);
                AbstractMapBasedMultimap.access$300(this.a.f, r3.getKey());
                return true;
            }
        }

        class b implements Iterator<Map.Entry<K, Collection<V>>> {
            final Iterator<Map.Entry<K, Collection<V>>> a;

            @CheckForNull
            Collection<V> b;
            final /* synthetic */ c c;

            b(c r1) {
                this.c = r1;
                this.a = r1.d.entrySet().iterator();
            }

            public Map.Entry<K, Collection<V>> a() {
                Map.Entry<K, Collection<V>> r0 = this.a.next();
                this.b = r0.getValue();
                return this.c.i(r0);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.a.hasNext();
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
                this.a.remove();
                AbstractMapBasedMultimap.access$220(this.c.f, this.b.size());
                this.b.clear();
                this.b = null;
                return;
            L5:
                r0 = false;
                goto L6
            }
        }

        c(AbstractMapBasedMultimap r1, Map<K, Collection<V>> r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.google.common.collect.Maps.u
        protected Set<Map.Entry<K, Collection<V>>> a() {
            return new a(this);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            if (this.d != AbstractMapBasedMultimap.access$000(this.f)) goto L5;
            this.f.clear();
            return;
        L5:
            Iterators.d(new b(this));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@CheckForNull Object r2) {
            return Maps.w(this.d, r2);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean equals(@CheckForNull Object r2) {
            if (this != r2) goto L4;
        L7:
            return true;
        L4:
            if (this.d.equals(r2) == true) goto L7;
            return false;
        }

        @CheckForNull
        public Collection<V> g(@CheckForNull Object r3) {
            Collection<V> r0 = (Collection) Maps.x(this.d, r3);
            if (r0 != null) goto L7;
            return null;
        L7:
            return this.f.wrapCollection(r3, r0);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @CheckForNull
        public /* bridge */ /* synthetic */ Object get(@CheckForNull Object r1) {
            return g(r1);
        }

        @CheckForNull
        public Collection<V> h(@CheckForNull Object r4) {
            Collection<V> r5 = this.d.remove(r4);
            if (r5 != null) goto L6;
            return null;
        L6:
            Collection<V> r0 = this.f.createCollection();
            r0.addAll(r5);
            AbstractMapBasedMultimap.access$220(this.f, r5.size());
            r5.clear();
            return r0;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int hashCode() {
            return this.d.hashCode();
        }

        Map.Entry<K, Collection<V>> i(Map.Entry<K, Collection<V>> r3) {
            K r0 = r3.getKey();
            return Maps.j(r0, this.f.wrapCollection(r0, r3.getValue()));
        }

        @Override // com.google.common.collect.Maps.u, java.util.AbstractMap, java.util.Map
        public Set<K> keySet() {
            return this.f.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        @CheckForNull
        public /* bridge */ /* synthetic */ Object remove(@CheckForNull Object r1) {
            return h(r1);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.d.size();
        }

        @Override // java.util.AbstractMap
        public String toString() {
            return this.d.toString();
        }
    }

    private abstract class d<T> implements Iterator<T> {
        final Iterator<Map.Entry<K, Collection<V>>> a;

        @CheckForNull
        K b;

        @CheckForNull
        Collection<V> c;
        Iterator<V> d;
        final /* synthetic */ AbstractMapBasedMultimap f;

        d(AbstractMapBasedMultimap r1) {
            this.f = r1;
            this.a = AbstractMapBasedMultimap.access$000(r1).entrySet().iterator();
            this.b = null;
            this.c = null;
            this.d = Iterators.j();
        }

        abstract T a(@ParametricNullness K r1, @ParametricNullness V r2);

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.a.hasNext() == false) goto L5;
        L8:
            return true;
        L5:
            if (this.d.hasNext() == true) goto L8;
            return false;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.d.hasNext() == true) goto L6;
            Map.Entry<K, Collection<V>> r0 = this.a.next();
            this.b = r0.getKey();
            Collection<V> r1 = r0.getValue();
            this.c = r1;
            this.d = r1.iterator();
        L6:
            return a(l0.a(this.b), this.d.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            this.d.remove();
            Collection<V> r0 = this.c;
            Objects.requireNonNull(r0);
            if (r0.isEmpty() == false) goto L5;
            this.a.remove();
        L5:
            AbstractMapBasedMultimap.access$210(this.f);
        }
    }

    private class e extends Maps.m<K, Collection<V>> {
        final /* synthetic */ AbstractMapBasedMultimap b;

        class a implements Iterator<K> {

            @CheckForNull
            Map.Entry<K, Collection<V>> a;
            final /* synthetic */ Iterator b;
            final /* synthetic */ e c;

            a(e r1, Iterator r2) {
                this.c = r1;
                this.b = r2;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.b.hasNext();
            }

            @Override // java.util.Iterator
            @ParametricNullness
            public K next() {
                Map.Entry<K, Collection<V>> r0 = (Map.Entry) this.b.next();
                this.a = r0;
                return r0.getKey();
            }

            @Override // java.util.Iterator
            public void remove() {
                if (this.a == null) goto L5;
                boolean r0 = true;
            L6:
                com.google.common.base.o.w(r0, "no calls to next() since the last call to remove()");
                Collection<V> r1 = this.a.getValue();
                this.b.remove();
                AbstractMapBasedMultimap.access$220(this.c.b, r1.size());
                r1.clear();
                this.a = null;
                return;
            L5:
                r0 = false;
                goto L6
            }
        }

        e(AbstractMapBasedMultimap r1, Map<K, Collection<V>> r2) {
            this.b = r1;
            super(r2);
        }

        @Override // com.google.common.collect.Maps.m, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            Iterators.d(iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> r2) {
            return a().keySet().containsAll(r2);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(@CheckForNull Object r2) {
            if (this != r2) goto L4;
        L7:
            return true;
        L4:
            if (a().keySet().equals(r2) == true) goto L7;
            return false;
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return a().keySet().hashCode();
        }

        @Override // com.google.common.collect.Maps.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a(this, a().entrySet().iterator());
        }

        @Override // com.google.common.collect.Maps.m, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@CheckForNull Object r3) {
            Collection<V> r4 = a().remove(r3);
            if (r4 == null) goto L5;
            int r1 = r4.size();
            r4.clear();
            AbstractMapBasedMultimap.access$220(this.b, r1);
        L6:
            if (r1 <= 0) goto L9;
            return true;
        L9:
            return false;
        L5:
            r1 = 0;
            goto L6
        }
    }

    class f extends AbstractMapBasedMultimap<K, V>.i implements NavigableMap<K, Collection<V>> {
        final /* synthetic */ AbstractMapBasedMultimap i;

        f(AbstractMapBasedMultimap r1, NavigableMap<K, Collection<V>> r2) {
            this.i = r1;
            super(r1, r2);
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, Collection<V>> ceilingEntry(@ParametricNullness K r2) {
            Map.Entry<K, Collection<V>> r3 = p().ceilingEntry(r2);
            if (r3 != null) goto L6;
            return null;
        L6:
            return i(r3);
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public K ceilingKey(@ParametricNullness K r2) {
            return p().ceilingKey(r2);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.i, com.google.common.collect.Maps.u
        /* bridge */ /* synthetic */ Set d() {
            return m();
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            return descendingMap().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> descendingMap() {
            return new f(this.i, p().descendingMap());
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, Collection<V>> firstEntry() {
            Map.Entry<K, Collection<V>> r0 = p().firstEntry();
            if (r0 != null) goto L6;
            return null;
        L6:
            return i(r0);
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, Collection<V>> floorEntry(@ParametricNullness K r2) {
            Map.Entry<K, Collection<V>> r3 = p().floorEntry(r2);
            if (r3 != null) goto L6;
            return null;
        L6:
            return i(r3);
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public K floorKey(@ParametricNullness K r2) {
            return p().floorKey(r2);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> headMap(@ParametricNullness K r4, boolean r5) {
            return new f(this.i, p().headMap(r4, r5));
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.i, java.util.SortedMap, java.util.NavigableMap
        public /* bridge */ /* synthetic */ SortedMap headMap(@ParametricNullness Object r1) {
            return n(r1);
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, Collection<V>> higherEntry(@ParametricNullness K r2) {
            Map.Entry<K, Collection<V>> r3 = p().higherEntry(r2);
            if (r3 != null) goto L6;
            return null;
        L6:
            return i(r3);
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public K higherKey(@ParametricNullness K r2) {
            return p().higherKey(r2);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.i
        /* bridge */ /* synthetic */ SortedSet j() {
            return m();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.i
        public /* bridge */ /* synthetic */ SortedSet k() {
            return keySet();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.i, com.google.common.collect.AbstractMapBasedMultimap.c, com.google.common.collect.Maps.u, java.util.AbstractMap, java.util.Map
        public NavigableSet<K> keySet() {
            return (NavigableSet) super.k();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.i, com.google.common.collect.AbstractMapBasedMultimap.c, com.google.common.collect.Maps.u, java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Set keySet() {
            return keySet();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.i
        /* bridge */ /* synthetic */ SortedMap l() {
            return p();
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, Collection<V>> lastEntry() {
            Map.Entry<K, Collection<V>> r0 = p().lastEntry();
            if (r0 != null) goto L6;
            return null;
        L6:
            return i(r0);
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, Collection<V>> lowerEntry(@ParametricNullness K r2) {
            Map.Entry<K, Collection<V>> r3 = p().lowerEntry(r2);
            if (r3 != null) goto L6;
            return null;
        L6:
            return i(r3);
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public K lowerKey(@ParametricNullness K r2) {
            return p().lowerKey(r2);
        }

        NavigableSet<K> m() {
            return new g(this.i, p());
        }

        public NavigableMap<K, Collection<V>> n(@ParametricNullness K r2) {
            return headMap(r2, false);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            return keySet();
        }

        @CheckForNull
        Map.Entry<K, Collection<V>> o(Iterator<Map.Entry<K, Collection<V>>> r4) {
            if (r4.hasNext() == true) goto L6;
            return null;
        L6:
            Map.Entry<K, Collection<V>> r0 = r4.next();
            Collection<V> r1 = this.i.createCollection();
            r1.addAll(r0.getValue());
            r4.remove();
            return Maps.j(r0.getKey(), this.i.unmodifiableCollectionSubclass(r1));
        }

        NavigableMap<K, Collection<V>> p() {
            return (NavigableMap) super.l();
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, Collection<V>> pollFirstEntry() {
            return o(entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, Collection<V>> pollLastEntry() {
            return o(descendingMap().entrySet().iterator());
        }

        public NavigableMap<K, Collection<V>> q(@ParametricNullness K r3, @ParametricNullness K r4) {
            return subMap(r3, true, r4, false);
        }

        public NavigableMap<K, Collection<V>> r(@ParametricNullness K r2) {
            return tailMap(r2, true);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> subMap(@ParametricNullness K r4, boolean r5, @ParametricNullness K r6, boolean r7) {
            return new f(this.i, p().subMap(r4, r5, r6, r7));
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.i, java.util.SortedMap, java.util.NavigableMap
        public /* bridge */ /* synthetic */ SortedMap subMap(@ParametricNullness Object r1, @ParametricNullness Object r2) {
            return q(r1, r2);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> tailMap(@ParametricNullness K r4, boolean r5) {
            return new f(this.i, p().tailMap(r4, r5));
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.i, java.util.SortedMap, java.util.NavigableMap
        public /* bridge */ /* synthetic */ SortedMap tailMap(@ParametricNullness Object r1) {
            return r(r1);
        }
    }

    class g extends AbstractMapBasedMultimap<K, V>.j implements NavigableSet<K> {
        final /* synthetic */ AbstractMapBasedMultimap d;

        g(AbstractMapBasedMultimap r1, NavigableMap<K, Collection<V>> r2) {
            this.d = r1;
            super(r1, r2);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.j
        /* bridge */ /* synthetic */ SortedMap b() {
            return d();
        }

        public NavigableSet<K> c(@ParametricNullness K r2) {
            return headSet(r2, false);
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public K ceiling(@ParametricNullness K r2) {
            return d().ceilingKey(r2);
        }

        NavigableMap<K, Collection<V>> d() {
            return (NavigableMap) super.b();
        }

        @Override // java.util.NavigableSet
        public Iterator<K> descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> descendingSet() {
            return new g(this.d, d().descendingMap());
        }

        public NavigableSet<K> e(@ParametricNullness K r3, @ParametricNullness K r4) {
            return subSet(r3, true, r4, false);
        }

        public NavigableSet<K> f(@ParametricNullness K r2) {
            return tailSet(r2, true);
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public K floor(@ParametricNullness K r2) {
            return d().floorKey(r2);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> headSet(@ParametricNullness K r4, boolean r5) {
            return new g(this.d, d().headMap(r4, r5));
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.j, java.util.SortedSet, java.util.NavigableSet
        public /* bridge */ /* synthetic */ SortedSet headSet(@ParametricNullness Object r1) {
            return c(r1);
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public K higher(@ParametricNullness K r2) {
            return d().higherKey(r2);
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public K lower(@ParametricNullness K r2) {
            return d().lowerKey(r2);
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public K pollFirst() {
            return (K) Iterators.q(iterator());
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public K pollLast() {
            return (K) Iterators.q(descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> subSet(@ParametricNullness K r4, boolean r5, @ParametricNullness K r6, boolean r7) {
            return new g(this.d, d().subMap(r4, r5, r6, r7));
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.j, java.util.SortedSet, java.util.NavigableSet
        public /* bridge */ /* synthetic */ SortedSet subSet(@ParametricNullness Object r1, @ParametricNullness Object r2) {
            return e(r1, r2);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> tailSet(@ParametricNullness K r4, boolean r5) {
            return new g(this.d, d().tailMap(r4, r5));
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.j, java.util.SortedSet, java.util.NavigableSet
        public /* bridge */ /* synthetic */ SortedSet tailSet(@ParametricNullness Object r1) {
            return f(r1);
        }
    }

    private class h extends AbstractMapBasedMultimap<K, V>.l implements RandomAccess {
        h(@ParametricNullness AbstractMapBasedMultimap r1, K r2, @CheckForNull List<V> r3, AbstractMapBasedMultimap<K, V>.k r4) {
            super(r1, r2, r3, r4);
        }
    }

    private class i extends AbstractMapBasedMultimap<K, V>.c implements SortedMap<K, Collection<V>> {

        @CheckForNull
        SortedSet<K> g;
        final /* synthetic */ AbstractMapBasedMultimap h;

        i(AbstractMapBasedMultimap r1, SortedMap<K, Collection<V>> r2) {
            this.h = r1;
            super(r1, r2);
        }

        @Override // java.util.SortedMap
        @CheckForNull
        public Comparator<? super K> comparator() {
            return l().comparator();
        }

        @Override // com.google.common.collect.Maps.u
        /* bridge */ /* synthetic */ Set d() {
            return j();
        }

        @Override // java.util.SortedMap
        @ParametricNullness
        public K firstKey() {
            return l().firstKey();
        }

        public SortedMap<K, Collection<V>> headMap(@ParametricNullness K r4) {
            return new i(this.h, l().headMap(r4));
        }

        SortedSet<K> j() {
            return new j(this.h, l());
        }

        public SortedSet<K> k() {
            SortedSet<K> r0 = this.g;
            if (r0 != null) goto L6;
            SortedSet<K> r1 = j();
            this.g = r1;
            return r1;
        L6:
            return r0;
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.c, com.google.common.collect.Maps.u, java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Set keySet() {
            return k();
        }

        SortedMap<K, Collection<V>> l() {
            return (SortedMap) this.d;
        }

        @Override // java.util.SortedMap
        @ParametricNullness
        public K lastKey() {
            return l().lastKey();
        }

        public SortedMap<K, Collection<V>> subMap(@ParametricNullness K r4, @ParametricNullness K r5) {
            return new i(this.h, l().subMap(r4, r5));
        }

        public SortedMap<K, Collection<V>> tailMap(@ParametricNullness K r4) {
            return new i(this.h, l().tailMap(r4));
        }
    }

    private class j extends AbstractMapBasedMultimap<K, V>.e implements SortedSet<K> {
        final /* synthetic */ AbstractMapBasedMultimap c;

        j(AbstractMapBasedMultimap r1, SortedMap<K, Collection<V>> r2) {
            this.c = r1;
            super(r1, r2);
        }

        SortedMap<K, Collection<V>> b() {
            return (SortedMap) super.a();
        }

        @Override // java.util.SortedSet
        @CheckForNull
        public Comparator<? super K> comparator() {
            return b().comparator();
        }

        @Override // java.util.SortedSet
        @ParametricNullness
        public K first() {
            return b().firstKey();
        }

        public SortedSet<K> headSet(@ParametricNullness K r4) {
            return new j(this.c, b().headMap(r4));
        }

        @Override // java.util.SortedSet
        @ParametricNullness
        public K last() {
            return b().lastKey();
        }

        public SortedSet<K> subSet(@ParametricNullness K r4, @ParametricNullness K r5) {
            return new j(this.c, b().subMap(r4, r5));
        }

        public SortedSet<K> tailSet(@ParametricNullness K r4) {
            return new j(this.c, b().tailMap(r4));
        }
    }

    class k extends AbstractCollection<V> {

        @ParametricNullness
        final K a;
        Collection<V> b;

        @CheckForNull
        final AbstractMapBasedMultimap<K, V>.k c;

        @CheckForNull
        final Collection<V> d;
        final /* synthetic */ AbstractMapBasedMultimap f;

        class a implements Iterator<V> {
            final Iterator<V> a;
            final Collection<V> b;
            final /* synthetic */ k c;

            a(k r1) {
                this.c = r1;
                Collection<V> r2 = r1.b;
                this.b = r2;
                this.a = AbstractMapBasedMultimap.access$100(r2);
            }

            a(k r1, Iterator<V> r2) {
                this.c = r1;
                this.b = r1.b;
                this.a = r2;
            }

            Iterator<V> a() {
                b();
                return this.a;
            }

            void b() {
                this.c.e();
                if (this.c.b != this.b) goto L6;
                return;
            L6:
                throw new ConcurrentModificationException();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                b();
                return this.a.hasNext();
            }

            @Override // java.util.Iterator
            @ParametricNullness
            public V next() {
                b();
                return this.a.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.a.remove();
                AbstractMapBasedMultimap.access$210(this.c.f);
                this.c.f();
            }
        }

        k(@ParametricNullness AbstractMapBasedMultimap r1, K r2, @CheckForNull Collection<V> r3, AbstractMapBasedMultimap<K, V>.k r4) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            if (r4 != null) goto L5;
            Collection<V> r5 = null;
        L6:
            this.d = r5;
            return;
        L5:
            r5 = r4.c();
            goto L6
        }

        void a() {
            AbstractMapBasedMultimap<K, V>.k r0 = this.c;
            if (r0 == null) goto L5;
            r0.a();
            return;
        L5:
            AbstractMapBasedMultimap.access$000(this.f).put(this.a, this.b);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(@ParametricNullness V r3) {
            e();
            boolean r0 = this.b.isEmpty();
            boolean r4 = this.b.add(r3);
            if (r4 == false) goto L7;
            AbstractMapBasedMultimap.access$208(this.f);
            if (r0 == false) goto L7;
            a();
        L7:
            return r4;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection<? extends V> r4) {
            if (r4.isEmpty() == false) goto L6;
            return false;
        L6:
            int r0 = size();
            boolean r5 = this.b.addAll(r4);
            if (r5 == false) goto L11;
            int r1 = this.b.size();
            AbstractMapBasedMultimap.access$212(this.f, r1 - r0);
            if (r0 != 0) goto L11;
            a();
        L11:
            return r5;
        }

        @CheckForNull
        AbstractMapBasedMultimap<K, V>.k b() {
            return this.c;
        }

        Collection<V> c() {
            return this.b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            int r0 = size();
            if (r0 != 0) goto L5;
            return;
        L5:
            this.b.clear();
            AbstractMapBasedMultimap.access$220(this.f, r0);
            f();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(@CheckForNull Object r2) {
            e();
            return this.b.contains(r2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection<?> r2) {
            e();
            return this.b.containsAll(r2);
        }

        @ParametricNullness
        K d() {
            return this.a;
        }

        void e() {
            AbstractMapBasedMultimap<K, V>.k r0 = this.c;
            if (r0 == null) goto L10;
            r0.e();
            if (this.c.c() != this.d) goto L8;
            return;
        L8:
            throw new ConcurrentModificationException();
        L10:
            if (this.b.isEmpty() == false) goto L15;
            Collection<V> r1 = (Collection) AbstractMapBasedMultimap.access$000(this.f).get(this.a);
            if (r1 == null) goto L16;
            this.b = r1;
            return;
        L16:
            return;
        }

        @Override // java.util.Collection
        public boolean equals(@CheckForNull Object r2) {
            if (r2 != this) goto L5;
            return true;
        L5:
            e();
            return this.b.equals(r2);
        }

        void f() {
            AbstractMapBasedMultimap<K, V>.k r0 = this.c;
            if (r0 == null) goto L6;
            r0.f();
            return;
        L6:
            if (this.b.isEmpty() == false) goto L10;
            AbstractMapBasedMultimap.access$000(this.f).remove(this.a);
            return;
        }

        @Override // java.util.Collection
        public int hashCode() {
            e();
            return this.b.hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            e();
            return new a(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(@CheckForNull Object r2) {
            e();
            boolean r3 = this.b.remove(r2);
            if (r3 == false) goto L5;
            AbstractMapBasedMultimap.access$210(this.f);
            f();
        L5:
            return r3;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> r4) {
            if (r4.isEmpty() == false) goto L6;
            return false;
        L6:
            int r0 = size();
            boolean r5 = this.b.removeAll(r4);
            if (r5 == false) goto L9;
            int r1 = this.b.size();
            AbstractMapBasedMultimap.access$212(this.f, r1 - r0);
            f();
        L9:
            return r5;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> r4) {
            com.google.common.base.o.p(r4);
            int r0 = size();
            boolean r5 = this.b.retainAll(r4);
            if (r5 == false) goto L5;
            int r1 = this.b.size();
            AbstractMapBasedMultimap.access$212(this.f, r1 - r0);
            f();
        L5:
            return r5;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            e();
            return this.b.size();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            e();
            return this.b.toString();
        }
    }

    class l extends AbstractMapBasedMultimap<K, V>.k implements List<V> {
        final /* synthetic */ AbstractMapBasedMultimap g;

        private class a extends AbstractMapBasedMultimap<K, V>.k.a implements ListIterator<V> {
            final /* synthetic */ l d;

            a(l r1) {
                this.d = r1;
                super(r1);
            }

            public a(l r2, int r3) {
                this.d = r2;
                super(r2, r2.g().listIterator(r3));
            }

            private ListIterator<V> c() {
                return (ListIterator) a();
            }

            @Override // java.util.ListIterator
            public void add(@ParametricNullness V r3) {
                boolean r0 = this.d.isEmpty();
                c().add(r3);
                AbstractMapBasedMultimap.access$208(this.d.g);
                if (r0 == false) goto L6;
                this.d.a();
                return;
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return c().hasPrevious();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return c().nextIndex();
            }

            @Override // java.util.ListIterator
            @ParametricNullness
            public V previous() {
                return c().previous();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return c().previousIndex();
            }

            @Override // java.util.ListIterator
            public void set(@ParametricNullness V r2) {
                c().set(r2);
            }
        }

        l(@ParametricNullness AbstractMapBasedMultimap r1, K r2, @CheckForNull List<V> r3, AbstractMapBasedMultimap<K, V>.k r4) {
            this.g = r1;
            super(r1, r2, r3, r4);
        }

        @Override // java.util.List
        public void add(int r3, @ParametricNullness V r4) {
            e();
            boolean r0 = c().isEmpty();
            g().add(r3, r4);
            AbstractMapBasedMultimap.access$208(this.g);
            if (r0 == false) goto L6;
            a();
            return;
        }

        @Override // java.util.List
        public boolean addAll(int r3, Collection<? extends V> r4) {
            if (r4.isEmpty() == false) goto L6;
            return false;
        L6:
            int r0 = size();
            boolean r5 = g().addAll(r3, r4);
            if (r5 == false) goto L11;
            int r6 = c().size();
            AbstractMapBasedMultimap.access$212(this.g, r6 - r0);
            if (r0 != 0) goto L11;
            a();
        L11:
            return r5;
        }

        List<V> g() {
            return (List) c();
        }

        @Override // java.util.List
        @ParametricNullness
        public V get(int r2) {
            e();
            return g().get(r2);
        }

        @Override // java.util.List
        public int indexOf(@CheckForNull Object r2) {
            e();
            return g().indexOf(r2);
        }

        @Override // java.util.List
        public int lastIndexOf(@CheckForNull Object r2) {
            e();
            return g().lastIndexOf(r2);
        }

        @Override // java.util.List
        public ListIterator<V> listIterator() {
            e();
            return new a(this);
        }

        @Override // java.util.List
        public ListIterator<V> listIterator(int r2) {
            e();
            return new a(this, r2);
        }

        @Override // java.util.List
        @ParametricNullness
        public V remove(int r2) {
            e();
            V r3 = g().remove(r2);
            AbstractMapBasedMultimap.access$210(this.g);
            f();
            return r3;
        }

        @Override // java.util.List
        @ParametricNullness
        public V set(int r2, @ParametricNullness V r3) {
            e();
            return g().set(r2, r3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.List
        public List<V> subList(int r4, int r5) {
            e();
            AbstractMapBasedMultimap r0 = this.g;
            Object r1 = d();
            List<V> r6 = g().subList(r4, r5);
            if (b() != null) goto L5;
            k r7 = this;
        L7:
            return r0.wrapList(r1, r6, r7);
        L5:
            r7 = b();
            goto L7
        }
    }

    class m extends AbstractMapBasedMultimap<K, V>.o implements NavigableSet<V> {
        final /* synthetic */ AbstractMapBasedMultimap h;

        m(@ParametricNullness AbstractMapBasedMultimap r1, K r2, @CheckForNull NavigableSet<V> r3, AbstractMapBasedMultimap<K, V>.k r4) {
            this.h = r1;
            super(r1, r2, r3, r4);
        }

        private NavigableSet<V> i(NavigableSet<V> r5) {
            AbstractMapBasedMultimap r1 = this.h;
            K r2 = this.a;
            if (b() != null) goto L5;
            k r3 = this;
        L7:
            return new m(r1, r2, r5, r3);
        L5:
            r3 = b();
            goto L7
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public V ceiling(@ParametricNullness V r2) {
            return h().ceiling(r2);
        }

        @Override // java.util.NavigableSet
        public Iterator<V> descendingIterator() {
            return new k.a(this, h().descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<V> descendingSet() {
            return i(h().descendingSet());
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public V floor(@ParametricNullness V r2) {
            return h().floor(r2);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.o
        /* bridge */ /* synthetic */ SortedSet g() {
            return h();
        }

        NavigableSet<V> h() {
            return (NavigableSet) super.g();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<V> headSet(@ParametricNullness V r2, boolean r3) {
            return i(h().headSet(r2, r3));
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public V higher(@ParametricNullness V r2) {
            return h().higher(r2);
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public V lower(@ParametricNullness V r2) {
            return h().lower(r2);
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public V pollFirst() {
            return (V) Iterators.q(iterator());
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public V pollLast() {
            return (V) Iterators.q(descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<V> subSet(@ParametricNullness V r2, boolean r3, @ParametricNullness V r4, boolean r5) {
            return i(h().subSet(r2, r3, r4, r5));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<V> tailSet(@ParametricNullness V r2, boolean r3) {
            return i(h().tailSet(r2, r3));
        }
    }

    class n extends AbstractMapBasedMultimap<K, V>.k implements Set<V> {
        final /* synthetic */ AbstractMapBasedMultimap g;

        n(@ParametricNullness AbstractMapBasedMultimap r2, K r3, Set<V> r4) {
            this.g = r2;
            super(r2, r3, r4, null);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.k, java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> r4) {
            if (r4.isEmpty() == false) goto L6;
            return false;
        L6:
            int r0 = size();
            boolean r5 = Sets.g((Set) this.b, r4);
            if (r5 == false) goto L9;
            int r1 = this.b.size();
            AbstractMapBasedMultimap.access$212(this.g, r1 - r0);
            f();
        L9:
            return r5;
        }
    }

    class o extends AbstractMapBasedMultimap<K, V>.k implements SortedSet<V> {
        final /* synthetic */ AbstractMapBasedMultimap g;

        o(@ParametricNullness AbstractMapBasedMultimap r1, K r2, @CheckForNull SortedSet<V> r3, AbstractMapBasedMultimap<K, V>.k r4) {
            this.g = r1;
            super(r1, r2, r3, r4);
        }

        @Override // java.util.SortedSet
        @CheckForNull
        public Comparator<? super V> comparator() {
            return g().comparator();
        }

        @Override // java.util.SortedSet
        @ParametricNullness
        public V first() {
            e();
            return g().first();
        }

        SortedSet<V> g() {
            return (SortedSet) c();
        }

        @Override // java.util.SortedSet
        public SortedSet<V> headSet(@ParametricNullness V r5) {
            e();
            AbstractMapBasedMultimap r1 = this.g;
            Object r2 = d();
            SortedSet<V> r6 = g().headSet(r5);
            if (b() != null) goto L5;
            k r3 = this;
        L7:
            return new o(r1, r2, r6, r3);
        L5:
            r3 = b();
            goto L7
        }

        @Override // java.util.SortedSet
        @ParametricNullness
        public V last() {
            e();
            return g().last();
        }

        @Override // java.util.SortedSet
        public SortedSet<V> subSet(@ParametricNullness V r5, @ParametricNullness V r6) {
            e();
            AbstractMapBasedMultimap r1 = this.g;
            Object r2 = d();
            SortedSet<V> r7 = g().subSet(r5, r6);
            if (b() != null) goto L5;
            k r8 = this;
        L7:
            return new o(r1, r2, r7, r8);
        L5:
            r8 = b();
            goto L7
        }

        @Override // java.util.SortedSet
        public SortedSet<V> tailSet(@ParametricNullness V r5) {
            e();
            AbstractMapBasedMultimap r1 = this.g;
            Object r2 = d();
            SortedSet<V> r6 = g().tailSet(r5);
            if (b() != null) goto L5;
            k r3 = this;
        L7:
            return new o(r1, r2, r6, r3);
        L5:
            r3 = b();
            goto L7
        }
    }

    protected AbstractMapBasedMultimap(Map<K, Collection<V>> r2) {
        com.google.common.base.o.d(r2.isEmpty());
        this.map = r2;
    }

    static /* synthetic */ Map access$000(AbstractMapBasedMultimap r0) {
        return r0.map;
    }

    static /* synthetic */ Iterator access$100(Collection r0) {
        return iteratorOrListIterator(r0);
    }

    static /* synthetic */ int access$208(AbstractMapBasedMultimap r2) {
        int r0 = r2.totalSize;
        r2.totalSize = r0 + 1;
        return r0;
    }

    static /* synthetic */ int access$210(AbstractMapBasedMultimap r2) {
        int r0 = r2.totalSize;
        r2.totalSize = r0 - 1;
        return r0;
    }

    static /* synthetic */ int access$212(AbstractMapBasedMultimap r1, int r2) {
        int r0 = r1.totalSize + r2;
        r1.totalSize = r0;
        return r0;
    }

    static /* synthetic */ int access$220(AbstractMapBasedMultimap r1, int r2) {
        int r0 = r1.totalSize - r2;
        r1.totalSize = r0;
        return r0;
    }

    static /* synthetic */ void access$300(AbstractMapBasedMultimap r0, Object r1) {
        r0.removeValuesForKey(r1);
    }

    private Collection<V> getOrCreateCollection(@ParametricNullness K r3) {
        Collection<V> r0 = this.map.get(r3);
        if (r0 != null) goto L6;
        Collection<V> r1 = createCollection(r3);
        this.map.put(r3, r1);
        return r1;
    L6:
        return r0;
    }

    private static <E> Iterator<E> iteratorOrListIterator(Collection<E> r1) {
        if ((r1 instanceof List) == false) goto L6;
        return ((List) r1).listIterator();
    L6:
        return r1.iterator();
    }

    private void removeValuesForKey(@CheckForNull Object r2) {
        Collection r3 = (Collection) Maps.y(this.map, r2);
        if (r3 == null) goto L6;
        int r0 = r3.size();
        r3.clear();
        this.totalSize -= r0;
        return;
    }

    Map<K, Collection<V>> backingMap() {
        return this.map;
    }

    @Override // com.google.common.collect.j0
    public void clear() {
        Iterator<Collection<V>> r0 = this.map.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().clear();
        goto L4
    L6:
        this.map.clear();
        this.totalSize = 0;
    }

    @Override // com.google.common.collect.j0
    public boolean containsKey(@CheckForNull Object r2) {
        return this.map.containsKey(r2);
    }

    @Override // com.google.common.collect.c
    Map<K, Collection<V>> createAsMap() {
        return new c(this, this.map);
    }

    abstract Collection<V> createCollection();

    Collection<V> createCollection(@ParametricNullness K r1) {
        return createCollection();
    }

    @Override // com.google.common.collect.c
    Collection<Map.Entry<K, V>> createEntries() {
        if ((this instanceof w0) == false) goto L7;
        return new com.google.common.collect.c.b(this);
    L7:
        return new com.google.common.collect.c.a(this);
    }

    @Override // com.google.common.collect.c
    Set<K> createKeySet() {
        return new e(this, this.map);
    }

    @Override // com.google.common.collect.c
    k0<K> createKeys() {
        return new Multimaps.c(this);
    }

    final Map<K, Collection<V>> createMaybeNavigableAsMap() {
        Map<K, Collection<V>> r0 = this.map;
        if ((r0 instanceof NavigableMap) == false) goto L7;
        return new f(this, (NavigableMap) this.map);
    L7:
        if ((r0 instanceof SortedMap) == false) goto L11;
        return new i(this, (SortedMap) this.map);
    L11:
        return new c(this, this.map);
    }

    final Set<K> createMaybeNavigableKeySet() {
        Map<K, Collection<V>> r0 = this.map;
        if ((r0 instanceof NavigableMap) == false) goto L7;
        return new g(this, (NavigableMap) this.map);
    L7:
        if ((r0 instanceof SortedMap) == false) goto L11;
        return new j(this, (SortedMap) this.map);
    L11:
        return new e(this, this.map);
    }

    Collection<V> createUnmodifiableEmptyCollection() {
        return (Collection<V>) unmodifiableCollectionSubclass(createCollection());
    }

    @Override // com.google.common.collect.c
    Collection<V> createValues() {
        return new com.google.common.collect.c.C0374c(this);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    public Collection<Map.Entry<K, V>> entries() {
        return super.entries();
    }

    @Override // com.google.common.collect.c
    Iterator<Map.Entry<K, V>> entryIterator() {
        return new b(this);
    }

    @Override // com.google.common.collect.j0
    public Collection<V> get(@ParametricNullness K r2) {
        Collection<V> r0 = this.map.get(r2);
        if (r0 != null) goto L6;
        r0 = createCollection(r2);
    L6:
        return wrapCollection(r2, r0);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    public boolean put(@ParametricNullness K r3, @ParametricNullness V r4) {
        Collection<V> r0 = this.map.get(r3);
        if (r0 != null) goto L11;
        Collection<V> r1 = createCollection(r3);
        if (r1.add(r4) == false) goto L9;
        this.totalSize++;
        this.map.put(r3, r1);
        return true;
    L9:
        throw new AssertionError("New Collection violated the Collection spec");
    L11:
        if (r0.add(r4) == false) goto L14;
        this.totalSize++;
        return true;
    L14:
        return false;
    }

    @Override // com.google.common.collect.j0
    public Collection<V> removeAll(@CheckForNull Object r4) {
        Collection<V> r5 = this.map.remove(r4);
        if (r5 == null) goto L5;
        Collection r0 = createCollection();
        r0.addAll(r5);
        this.totalSize -= r5.size();
        r5.clear();
        return (Collection<V>) unmodifiableCollectionSubclass(r0);
    L5:
        return createUnmodifiableEmptyCollection();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    public Collection<V> replaceValues(@ParametricNullness K r4, Iterable<? extends V> r5) {
        Iterator<? extends V> r6 = r5.iterator();
        if (r6.hasNext() == false) goto L5;
        Collection<V> r7 = getOrCreateCollection(r4);
        Collection<V> r0 = createCollection();
        r0.addAll(r7);
        this.totalSize -= r7.size();
        r7.clear();
    L8:
        if (r6.hasNext() == false) goto L13;
        if (r7.add(r6.next()) == false) goto L8;
        this.totalSize++;
        goto L8
    L13:
        return (Collection<V>) unmodifiableCollectionSubclass(r0);
    L5:
        return removeAll(r4);
    }

    final void setMap(Map<K, Collection<V>> r3) {
        this.map = r3;
        this.totalSize = 0;
        Iterator<Collection<V>> r4 = r3.values().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        Collection<V> r0 = r4.next();
        com.google.common.base.o.d(!r0.isEmpty());
        this.totalSize += r0.size();
        goto L4
    }

    @Override // com.google.common.collect.j0
    public int size() {
        return this.totalSize;
    }

    <E> Collection<E> unmodifiableCollectionSubclass(Collection<E> r1) {
        return Collections.unmodifiableCollection(r1);
    }

    @Override // com.google.common.collect.c
    Iterator<V> valueIterator() {
        return new a(this);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.j0
    public Collection<V> values() {
        return super.values();
    }

    Collection<V> wrapCollection(@ParametricNullness K r3, Collection<V> r4) {
        return new k(this, r3, r4, null);
    }

    final List<V> wrapList(@ParametricNullness K r2, List<V> r3, @CheckForNull AbstractMapBasedMultimap<K, V>.k r4) {
        if ((r3 instanceof RandomAccess) == false) goto L6;
        return new h(this, r2, r3, r4);
    L6:
        return new l(this, r2, r3, r4);
    }
}
