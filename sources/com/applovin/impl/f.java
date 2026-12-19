package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes.dex */
abstract class f extends com.applovin.impl.h implements Serializable {
    private transient Map d;
    private transient int f;

    class a extends c {
        final /* synthetic */ f g;

        a(f r1) {
            this.g = r1;
            super(r1);
        }

        @Override // com.applovin.impl.f.c
        Object a(Object r1, Object r2) {
            return r2;
        }
    }

    private class b extends qc.f {
        final transient Map c;
        final /* synthetic */ f d;

        class a extends qc.c {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // com.applovin.impl.qc.c
            Map a() {
                return this.a;
            }

            @Override // com.applovin.impl.qc.c, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object r2) {
                return o3.a(this.a.c.entrySet(), r2);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return new C0120b(this.a);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object r2) {
                if (contains(r2) == true) goto L6;
                return false;
            L6:
                f.a(this.a.d, ((Map.Entry) r2).getKey());
                return true;
            }
        }

        /* JADX INFO: renamed from: com.applovin.impl.f$b$b, reason: collision with other inner class name */
        class C0120b implements Iterator {
            final Iterator a;
            Collection b;
            final /* synthetic */ b c;

            C0120b(b r1) {
                this.c = r1;
                this.a = r1.c.entrySet().iterator();
            }

            public Map.Entry a() {
                Map.Entry r0 = (Map.Entry) this.a.next();
                this.b = (Collection) r0.getValue();
                return this.c.a(r0);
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
                n3.a(r0);
                this.a.remove();
                f.b(this.c.d, this.b.size());
                this.b.clear();
                this.b = null;
                return;
            L5:
                r0 = false;
                goto L6
            }
        }

        b(f r1, Map r2) {
            this.d = r1;
            this.c = r2;
        }

        Map.Entry a(Map.Entry r3) {
            Object r0 = r3.getKey();
            return qc.a(r0, this.d.a(r0, (Collection) r3.getValue()));
        }

        @Override // com.applovin.impl.qc.f
        protected Set a() {
            return new a(this);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            if (this.c != f.a(this.d)) goto L5;
            this.d.clear();
            return;
        L5:
            sb.a(new C0120b(this));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object r2) {
            return qc.b(this.c, r2);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean equals(Object r2) {
            if (this != r2) goto L4;
        L7:
            return true;
        L4:
            if (this.c.equals(r2) == true) goto L7;
            return false;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object get(Object r1) {
            return get(r1);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection get(Object r3) {
            Collection r0 = (Collection) qc.c(this.c, r3);
            if (r0 != null) goto L7;
            return null;
        L7:
            return this.d.a(r3, r0);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int hashCode() {
            return this.c.hashCode();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set keySet() {
            return this.d.e();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object remove(Object r1) {
            return remove(r1);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection remove(Object r4) {
            Collection r5 = (Collection) this.c.remove(r4);
            if (r5 != null) goto L6;
            return null;
        L6:
            Collection r0 = this.d.g();
            r0.addAll(r5);
            f.b(this.d, r5.size());
            r5.clear();
            return r0;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.c.size();
        }

        @Override // java.util.AbstractMap
        public String toString() {
            return this.c.toString();
        }
    }

    private abstract class c implements Iterator {
        final Iterator a;
        Object b;
        Collection c;
        Iterator d;
        final /* synthetic */ f f;

        c(f r1) {
            this.f = r1;
            this.a = f.a(r1).entrySet().iterator();
            this.b = null;
            this.c = null;
            this.d = sb.c();
        }

        abstract Object a(Object r1, Object r2);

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
        public Object next() {
            if (this.d.hasNext() == true) goto L6;
            Map.Entry r0 = (Map.Entry) this.a.next();
            this.b = r0.getKey();
            Collection r1 = (Collection) r0.getValue();
            this.c = r1;
            this.d = r1.iterator();
        L6:
            return a(this.b, this.d.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            this.d.remove();
            if (this.c.isEmpty() == false) goto L5;
            this.a.remove();
        L5:
            f.c(this.f);
        }
    }

    private class d extends qc.d {
        final /* synthetic */ f b;

        class a implements Iterator {
            Map.Entry a;
            final /* synthetic */ Iterator b;
            final /* synthetic */ d c;

            a(d r1, Iterator r2) {
                this.c = r1;
                this.b = r2;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.b.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                Map.Entry r0 = (Map.Entry) this.b.next();
                this.a = r0;
                return r0.getKey();
            }

            @Override // java.util.Iterator
            public void remove() {
                if (this.a == null) goto L5;
                boolean r0 = true;
            L6:
                n3.a(r0);
                Collection r1 = (Collection) this.a.getValue();
                this.b.remove();
                f.b(this.c.b, r1.size());
                r1.clear();
                this.a = null;
                return;
            L5:
                r0 = false;
                goto L6
            }
        }

        d(f r1, Map r2) {
            this.b = r1;
            super(r2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            sb.a(iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection r2) {
            return a().keySet().containsAll(r2);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(Object r2) {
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

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new a(this, a().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object r2) {
            Collection r3 = (Collection) a().remove(r2);
            if (r3 == null) goto L7;
            int r0 = r3.size();
            r3.clear();
            f.b(this.b, r0);
            if (r0 <= 0) goto L7;
            return true;
        L7:
            return false;
        }
    }

    class e extends h implements NavigableMap {
        final /* synthetic */ f h;

        e(f r1, NavigableMap r2) {
            this.h = r1;
            super(r1, r2);
        }

        Map.Entry a(Iterator r4) {
            if (r4.hasNext() == true) goto L6;
            return null;
        L6:
            Map.Entry r0 = (Map.Entry) r4.next();
            Collection r1 = this.h.g();
            r1.addAll((Collection) r0.getValue());
            r4.remove();
            return qc.a(r0.getKey(), this.h.c(r1));
        }

        public NavigableMap a(Object r2) {
            return headMap(r2, false);
        }

        public NavigableMap a(Object r3, Object r4) {
            return subMap(r3, true, r4, false);
        }

        public NavigableMap b(Object r2) {
            return tailMap(r2, true);
        }

        @Override // com.applovin.impl.f.h
        /* bridge */ /* synthetic */ SortedSet c() {
            return e();
        }

        @Override // java.util.NavigableMap
        public Map.Entry ceilingEntry(Object r2) {
            Map.Entry r3 = f().ceilingEntry(r2);
            if (r3 != null) goto L6;
            return null;
        L6:
            return a(r3);
        }

        @Override // java.util.NavigableMap
        public Object ceilingKey(Object r2) {
            return f().ceilingKey(r2);
        }

        @Override // com.applovin.impl.f.h
        /* bridge */ /* synthetic */ SortedMap d() {
            return f();
        }

        @Override // java.util.NavigableMap
        public NavigableSet descendingKeySet() {
            return descendingMap().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap descendingMap() {
            return new e(this.h, f().descendingMap());
        }

        NavigableSet e() {
            return new C0121f(this.h, f());
        }

        NavigableMap f() {
            return (NavigableMap) super.d();
        }

        @Override // java.util.NavigableMap
        public Map.Entry firstEntry() {
            Map.Entry r0 = f().firstEntry();
            if (r0 != null) goto L6;
            return null;
        L6:
            return a(r0);
        }

        @Override // java.util.NavigableMap
        public Map.Entry floorEntry(Object r2) {
            Map.Entry r3 = f().floorEntry(r2);
            if (r3 != null) goto L6;
            return null;
        L6:
            return a(r3);
        }

        @Override // java.util.NavigableMap
        public Object floorKey(Object r2) {
            return f().floorKey(r2);
        }

        @Override // java.util.NavigableMap
        public NavigableMap headMap(Object r4, boolean r5) {
            return new e(this.h, f().headMap(r4, r5));
        }

        @Override // com.applovin.impl.f.h, java.util.SortedMap, java.util.NavigableMap
        public /* bridge */ /* synthetic */ SortedMap headMap(Object r1) {
            return a(r1);
        }

        @Override // java.util.NavigableMap
        public Map.Entry higherEntry(Object r2) {
            Map.Entry r3 = f().higherEntry(r2);
            if (r3 != null) goto L6;
            return null;
        L6:
            return a(r3);
        }

        @Override // java.util.NavigableMap
        public Object higherKey(Object r2) {
            return f().higherKey(r2);
        }

        @Override // com.applovin.impl.f.h, com.applovin.impl.f.b, java.util.AbstractMap, java.util.Map
        public NavigableSet keySet() {
            return (NavigableSet) super.keySet();
        }

        @Override // com.applovin.impl.f.h, com.applovin.impl.f.b, java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Set keySet() {
            return keySet();
        }

        @Override // com.applovin.impl.f.h, com.applovin.impl.f.b, java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ SortedSet keySet() {
            return keySet();
        }

        @Override // java.util.NavigableMap
        public Map.Entry lastEntry() {
            Map.Entry r0 = f().lastEntry();
            if (r0 != null) goto L6;
            return null;
        L6:
            return a(r0);
        }

        @Override // java.util.NavigableMap
        public Map.Entry lowerEntry(Object r2) {
            Map.Entry r3 = f().lowerEntry(r2);
            if (r3 != null) goto L6;
            return null;
        L6:
            return a(r3);
        }

        @Override // java.util.NavigableMap
        public Object lowerKey(Object r2) {
            return f().lowerKey(r2);
        }

        @Override // java.util.NavigableMap
        public NavigableSet navigableKeySet() {
            return keySet();
        }

        @Override // java.util.NavigableMap
        public Map.Entry pollFirstEntry() {
            return a(entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public Map.Entry pollLastEntry() {
            return a(descendingMap().entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public NavigableMap subMap(Object r4, boolean r5, Object r6, boolean r7) {
            return new e(this.h, f().subMap(r4, r5, r6, r7));
        }

        @Override // com.applovin.impl.f.h, java.util.SortedMap, java.util.NavigableMap
        public /* bridge */ /* synthetic */ SortedMap subMap(Object r1, Object r2) {
            return a(r1, r2);
        }

        @Override // java.util.NavigableMap
        public NavigableMap tailMap(Object r4, boolean r5) {
            return new e(this.h, f().tailMap(r4, r5));
        }

        @Override // com.applovin.impl.f.h, java.util.SortedMap, java.util.NavigableMap
        public /* bridge */ /* synthetic */ SortedMap tailMap(Object r1) {
            return b(r1);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.f$f, reason: collision with other inner class name */
    class C0121f extends i implements NavigableSet {
        final /* synthetic */ f d;

        C0121f(f r1, NavigableMap r2) {
            this.d = r1;
            super(r1, r2);
        }

        public NavigableSet a(Object r2) {
            return headSet(r2, false);
        }

        public NavigableSet a(Object r3, Object r4) {
            return subSet(r3, true, r4, false);
        }

        public NavigableSet b(Object r2) {
            return tailSet(r2, true);
        }

        @Override // com.applovin.impl.f.i
        /* bridge */ /* synthetic */ SortedMap b() {
            return c();
        }

        NavigableMap c() {
            return (NavigableMap) super.b();
        }

        @Override // java.util.NavigableSet
        public Object ceiling(Object r2) {
            return c().ceilingKey(r2);
        }

        @Override // java.util.NavigableSet
        public Iterator descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet descendingSet() {
            return new C0121f(this.d, c().descendingMap());
        }

        @Override // java.util.NavigableSet
        public Object floor(Object r2) {
            return c().floorKey(r2);
        }

        @Override // java.util.NavigableSet
        public NavigableSet headSet(Object r4, boolean r5) {
            return new C0121f(this.d, c().headMap(r4, r5));
        }

        @Override // com.applovin.impl.f.i, java.util.SortedSet, java.util.NavigableSet
        public /* bridge */ /* synthetic */ SortedSet headSet(Object r1) {
            return a(r1);
        }

        @Override // java.util.NavigableSet
        public Object higher(Object r2) {
            return c().higherKey(r2);
        }

        @Override // java.util.NavigableSet
        public Object lower(Object r2) {
            return c().lowerKey(r2);
        }

        @Override // java.util.NavigableSet
        public Object pollFirst() {
            return sb.c(iterator());
        }

        @Override // java.util.NavigableSet
        public Object pollLast() {
            return sb.c(descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet subSet(Object r4, boolean r5, Object r6, boolean r7) {
            return new C0121f(this.d, c().subMap(r4, r5, r6, r7));
        }

        @Override // com.applovin.impl.f.i, java.util.SortedSet, java.util.NavigableSet
        public /* bridge */ /* synthetic */ SortedSet subSet(Object r1, Object r2) {
            return a(r1, r2);
        }

        @Override // java.util.NavigableSet
        public NavigableSet tailSet(Object r4, boolean r5) {
            return new C0121f(this.d, c().tailMap(r4, r5));
        }

        @Override // com.applovin.impl.f.i, java.util.SortedSet, java.util.NavigableSet
        public /* bridge */ /* synthetic */ SortedSet tailSet(Object r1) {
            return b(r1);
        }
    }

    private class g extends k implements RandomAccess {
        final /* synthetic */ f h;

        g(f r1, Object r2, List r3, j r4) {
            this.h = r1;
            super(r1, r2, r3, r4);
        }
    }

    private class h extends b implements SortedMap {
        SortedSet f;
        final /* synthetic */ f g;

        h(f r1, SortedMap r2) {
            this.g = r1;
            super(r1, r2);
        }

        SortedSet c() {
            return new i(this.g, d());
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return d().comparator();
        }

        SortedMap d() {
            return (SortedMap) this.c;
        }

        @Override // java.util.SortedMap
        public Object firstKey() {
            return d().firstKey();
        }

        public SortedMap headMap(Object r4) {
            return new h(this.g, d().headMap(r4));
        }

        @Override // com.applovin.impl.f.b, java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Set keySet() {
            return keySet();
        }

        @Override // com.applovin.impl.f.b, java.util.AbstractMap, java.util.Map
        public SortedSet keySet() {
            SortedSet r0 = this.f;
            if (r0 != null) goto L6;
            SortedSet r1 = c();
            this.f = r1;
            return r1;
        L6:
            return r0;
        }

        @Override // java.util.SortedMap
        public Object lastKey() {
            return d().lastKey();
        }

        public SortedMap subMap(Object r4, Object r5) {
            return new h(this.g, d().subMap(r4, r5));
        }

        public SortedMap tailMap(Object r4) {
            return new h(this.g, d().tailMap(r4));
        }
    }

    private class i extends d implements SortedSet {
        final /* synthetic */ f c;

        i(f r1, SortedMap r2) {
            this.c = r1;
            super(r1, r2);
        }

        SortedMap b() {
            return (SortedMap) super.a();
        }

        @Override // java.util.SortedSet
        public Comparator comparator() {
            return b().comparator();
        }

        @Override // java.util.SortedSet
        public Object first() {
            return b().firstKey();
        }

        public SortedSet headSet(Object r4) {
            return new i(this.c, b().headMap(r4));
        }

        @Override // java.util.SortedSet
        public Object last() {
            return b().lastKey();
        }

        public SortedSet subSet(Object r4, Object r5) {
            return new i(this.c, b().subMap(r4, r5));
        }

        public SortedSet tailSet(Object r4) {
            return new i(this.c, b().tailMap(r4));
        }
    }

    class j extends AbstractCollection {
        final Object a;
        Collection b;
        final j c;
        final Collection d;
        final /* synthetic */ f f;

        class a implements Iterator {
            final Iterator a;
            final Collection b;
            final /* synthetic */ j c;

            a(j r1) {
                this.c = r1;
                Collection r2 = r1.b;
                this.b = r2;
                this.a = f.a(r2);
            }

            a(j r1, Iterator r2) {
                this.c = r1;
                this.b = r1.b;
                this.a = r2;
            }

            Iterator a() {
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
            public Object next() {
                b();
                return this.a.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.a.remove();
                f.c(this.c.f);
                this.c.f();
            }
        }

        j(f r1, Object r2, Collection r3, j r4) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            if (r4 != null) goto L5;
            Collection r5 = null;
        L6:
            this.d = r5;
            return;
        L5:
            r5 = r4.c();
            goto L6
        }

        void a() {
            j r0 = this.c;
            if (r0 == null) goto L5;
            r0.a();
            return;
        L5:
            f.a(this.f).put(this.a, this.b);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(Object r3) {
            e();
            boolean r0 = this.b.isEmpty();
            boolean r4 = this.b.add(r3);
            if (r4 == false) goto L7;
            f.b(this.f);
            if (r0 == false) goto L7;
            a();
        L7:
            return r4;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection r4) {
            if (r4.isEmpty() == false) goto L6;
            return false;
        L6:
            int r0 = size();
            boolean r5 = this.b.addAll(r4);
            if (r5 == false) goto L11;
            int r1 = this.b.size();
            f.a(this.f, r1 - r0);
            if (r0 != 0) goto L11;
            a();
        L11:
            return r5;
        }

        j b() {
            return this.c;
        }

        Collection c() {
            return this.b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            int r0 = size();
            if (r0 != 0) goto L5;
            return;
        L5:
            this.b.clear();
            f.b(this.f, r0);
            f();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object r2) {
            e();
            return this.b.contains(r2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection r2) {
            e();
            return this.b.containsAll(r2);
        }

        Object d() {
            return this.a;
        }

        void e() {
            j r0 = this.c;
            if (r0 == null) goto L10;
            r0.e();
            if (this.c.c() != this.d) goto L8;
            return;
        L8:
            throw new ConcurrentModificationException();
        L10:
            if (this.b.isEmpty() == false) goto L15;
            Collection r1 = (Collection) f.a(this.f).get(this.a);
            if (r1 == null) goto L16;
            this.b = r1;
            return;
        L16:
            return;
        }

        @Override // java.util.Collection
        public boolean equals(Object r2) {
            if (r2 != this) goto L5;
            return true;
        L5:
            e();
            return this.b.equals(r2);
        }

        void f() {
            j r0 = this.c;
            if (r0 == null) goto L6;
            r0.f();
            return;
        L6:
            if (this.b.isEmpty() == false) goto L10;
            f.a(this.f).remove(this.a);
            return;
        }

        @Override // java.util.Collection
        public int hashCode() {
            e();
            return this.b.hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            e();
            return new a(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object r2) {
            e();
            boolean r3 = this.b.remove(r2);
            if (r3 == false) goto L5;
            f.c(this.f);
            f();
        L5:
            return r3;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection r4) {
            if (r4.isEmpty() == false) goto L6;
            return false;
        L6:
            int r0 = size();
            boolean r5 = this.b.removeAll(r4);
            if (r5 == false) goto L9;
            int r1 = this.b.size();
            f.a(this.f, r1 - r0);
            f();
        L9:
            return r5;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection r4) {
            Preconditions.checkNotNull(r4);
            int r0 = size();
            boolean r5 = this.b.retainAll(r4);
            if (r5 == false) goto L5;
            int r1 = this.b.size();
            f.a(this.f, r1 - r0);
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

    class k extends j implements List {
        final /* synthetic */ f g;

        private class a extends j.a implements ListIterator {
            final /* synthetic */ k d;

            a(k r1) {
                this.d = r1;
                super(r1);
            }

            public a(k r2, int r3) {
                this.d = r2;
                super(r2, r2.g().listIterator(r3));
            }

            private ListIterator c() {
                return (ListIterator) a();
            }

            @Override // java.util.ListIterator
            public void add(Object r3) {
                boolean r0 = this.d.isEmpty();
                c().add(r3);
                f.b(this.d.g);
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
            public Object previous() {
                return c().previous();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return c().previousIndex();
            }

            @Override // java.util.ListIterator
            public void set(Object r2) {
                c().set(r2);
            }
        }

        k(f r1, Object r2, List r3, j r4) {
            this.g = r1;
            super(r1, r2, r3, r4);
        }

        @Override // java.util.List
        public void add(int r3, Object r4) {
            e();
            boolean r0 = c().isEmpty();
            g().add(r3, r4);
            f.b(this.g);
            if (r0 == false) goto L6;
            a();
            return;
        }

        @Override // java.util.List
        public boolean addAll(int r3, Collection r4) {
            if (r4.isEmpty() == false) goto L6;
            return false;
        L6:
            int r0 = size();
            boolean r5 = g().addAll(r3, r4);
            if (r5 == false) goto L11;
            int r6 = c().size();
            f.a(this.g, r6 - r0);
            if (r0 != 0) goto L11;
            a();
        L11:
            return r5;
        }

        List g() {
            return (List) c();
        }

        @Override // java.util.List
        public Object get(int r2) {
            e();
            return g().get(r2);
        }

        @Override // java.util.List
        public int indexOf(Object r2) {
            e();
            return g().indexOf(r2);
        }

        @Override // java.util.List
        public int lastIndexOf(Object r2) {
            e();
            return g().lastIndexOf(r2);
        }

        @Override // java.util.List
        public ListIterator listIterator() {
            e();
            return new a(this);
        }

        @Override // java.util.List
        public ListIterator listIterator(int r2) {
            e();
            return new a(this, r2);
        }

        @Override // java.util.List
        public Object remove(int r2) {
            e();
            Object r3 = g().remove(r2);
            f.c(this.g);
            f();
            return r3;
        }

        @Override // java.util.List
        public Object set(int r2, Object r3) {
            e();
            return g().set(r2, r3);
        }

        @Override // java.util.List
        public List subList(int r4, int r5) {
            e();
            f r0 = this.g;
            Object r1 = d();
            List r6 = g().subList(r4, r5);
            if (b() != null) goto L5;
            j r7 = this;
        L7:
            return r0.a(r1, r6, r7);
        L5:
            r7 = b();
            goto L7
        }
    }

    protected f(Map r2) {
        Preconditions.checkArgument(r2.isEmpty());
        this.d = r2;
    }

    static /* synthetic */ int a(f r1, int r2) {
        int r0 = r1.f + r2;
        r1.f = r0;
        return r0;
    }

    static /* synthetic */ Iterator a(Collection r0) {
        return b(r0);
    }

    static /* synthetic */ Map a(f r0) {
        return r0.d;
    }

    static /* synthetic */ void a(f r0, Object r1) {
        r0.c(r1);
    }

    static /* synthetic */ int b(f r2) {
        int r0 = r2.f;
        r2.f = r0 + 1;
        return r0;
    }

    static /* synthetic */ int b(f r1, int r2) {
        int r0 = r1.f - r2;
        r1.f = r0;
        return r0;
    }

    private static Iterator b(Collection r1) {
        if ((r1 instanceof List) == false) goto L6;
        return ((List) r1).listIterator();
    L6:
        return r1.iterator();
    }

    static /* synthetic */ int c(f r2) {
        int r0 = r2.f;
        r2.f = r0 - 1;
        return r0;
    }

    private void c(Object r2) {
        Collection r3 = (Collection) qc.d(this.d, r2);
        if (r3 == null) goto L6;
        int r0 = r3.size();
        r3.clear();
        this.f -= r0;
        return;
    }

    abstract Collection a(Object r1, Collection r2);

    final List a(Object r2, List r3, j r4) {
        if ((r3 instanceof RandomAccess) == false) goto L6;
        return new g(this, r2, r3, r4);
    L6:
        return new k(this, r2, r3, r4);
    }

    Collection b(Object r1) {
        return g();
    }

    abstract Collection c(Collection r1);

    @Override // com.applovin.impl.pf
    public void clear() {
        Iterator r0 = this.d.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((Collection) r0.next()).clear();
        goto L4
    L6:
        this.d.clear();
        this.f = 0;
    }

    @Override // com.applovin.impl.h
    Collection d() {
        return new com.applovin.impl.h.a(this);
    }

    @Override // com.applovin.impl.h
    Iterator f() {
        return new a(this);
    }

    abstract Collection g();

    final Map h() {
        Map r0 = this.d;
        if ((r0 instanceof NavigableMap) == false) goto L7;
        return new e(this, (NavigableMap) this.d);
    L7:
        if ((r0 instanceof SortedMap) == false) goto L11;
        return new h(this, (SortedMap) this.d);
    L11:
        return new b(this, this.d);
    }

    final Set i() {
        Map r0 = this.d;
        if ((r0 instanceof NavigableMap) == false) goto L7;
        return new C0121f(this, (NavigableMap) this.d);
    L7:
        if ((r0 instanceof SortedMap) == false) goto L11;
        return new i(this, (SortedMap) this.d);
    L11:
        return new d(this, this.d);
    }

    @Override // com.applovin.impl.pf
    public boolean put(Object r3, Object r4) {
        Collection r0 = (Collection) this.d.get(r3);
        if (r0 != null) goto L11;
        Collection r1 = b(r3);
        if (r1.add(r4) == false) goto L9;
        this.f++;
        this.d.put(r3, r1);
        return true;
    L9:
        throw new AssertionError("New Collection violated the Collection spec");
    L11:
        if (r0.add(r4) == false) goto L14;
        this.f++;
        return true;
    L14:
        return false;
    }

    @Override // com.applovin.impl.pf
    public int size() {
        return this.f;
    }

    @Override // com.applovin.impl.h, com.applovin.impl.pf
    public Collection values() {
        return super.values();
    }
}
