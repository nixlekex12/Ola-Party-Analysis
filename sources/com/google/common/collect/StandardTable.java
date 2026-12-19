package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Predicates;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
class StandardTable<R, C, V> extends com.google.common.collect.i<R, C, V> implements Serializable {
    private static final long serialVersionUID = 0;

    @GwtTransient
    final Map<R, Map<C, V>> backingMap;

    @CheckForNull
    private transient Set<C> columnKeySet;

    @CheckForNull
    private transient StandardTable<R, C, V>.f columnMap;

    @GwtTransient
    final com.google.common.base.s<? extends Map<C, V>> factory;

    @CheckForNull
    private transient Map<R, Map<C, V>> rowMap;

    static /* synthetic */ class a {
    }

    private class b implements Iterator<c1.a<R, C, V>> {
        final Iterator<Map.Entry<R, Map<C, V>>> a;

        @CheckForNull
        Map.Entry<R, Map<C, V>> b;
        Iterator<Map.Entry<C, V>> c;
        final /* synthetic */ StandardTable d;

        private b(StandardTable r1) {
            this.d = r1;
            this.a = r1.backingMap.entrySet().iterator();
            this.c = Iterators.j();
        }

        /* synthetic */ b(StandardTable r1, a r2) {
            this(r1);
        }

        public c1.a<R, C, V> a() {
            if (this.c.hasNext() == true) goto L5;
            Map.Entry<R, Map<C, V>> r0 = this.a.next();
            this.b = r0;
            this.c = r0.getValue().entrySet().iterator();
        L5:
            Objects.requireNonNull(this.b);
            Map.Entry<C, V> r1 = this.c.next();
            return Tables.c(this.b.getKey(), r1.getKey(), r1.getValue());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.a.hasNext() == false) goto L5;
        L8:
            return true;
        L5:
            if (this.c.hasNext() == true) goto L8;
            return false;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return a();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.c.remove();
            Map.Entry<R, Map<C, V>> r0 = this.b;
            Objects.requireNonNull(r0);
            if (r0.getValue().isEmpty() == false) goto L6;
            this.a.remove();
            this.b = null;
            return;
        }
    }

    private class c extends Maps.u<R, V> {
        final C d;
        final /* synthetic */ StandardTable f;

        private class a extends Sets.a<Map.Entry<R, V>> {
            final /* synthetic */ c a;

            private a(c r1) {
                this.a = r1;
            }

            /* synthetic */ a(c r1, a r2) {
                this(r1);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public void clear() {
                this.a.g(Predicates.b());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(@CheckForNull Object r4) {
                if ((r4 instanceof Map.Entry) == false) goto L6;
                Map.Entry r5 = (Map.Entry) r4;
                return StandardTable.access$300(this.a.f, r5.getKey(), this.a.d, r5.getValue());
            L6:
                return false;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean isEmpty() {
                c r0 = this.a;
                return !r0.f.containsColumn(r0.d);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<R, V>> iterator() {
                return new b(this.a, null);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(@CheckForNull Object r4) {
                if ((r4 instanceof Map.Entry) == false) goto L6;
                Map.Entry r5 = (Map.Entry) r4;
                return StandardTable.access$400(this.a.f, r5.getKey(), this.a.d, r5.getValue());
            L6:
                return false;
            }

            @Override // com.google.common.collect.Sets.a, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection<?> r2) {
                return this.a.g(Predicates.g(Predicates.e(r2)));
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                Iterator<Map<C, V>> r0 = this.a.f.backingMap.values().iterator();
                int r1 = 0;
            L4:
                if (r0.hasNext() == false) goto L8;
                if (r0.next().containsKey(this.a.d) == false) goto L4;
                r1 = r1 + 1;
                goto L4
            L8:
                return r1;
            }
        }

        private class b extends AbstractIterator<Map.Entry<R, V>> {
            final Iterator<Map.Entry<R, Map<C, V>>> c;
            final /* synthetic */ c d;

            class a extends com.google.common.collect.b<R, V> {
                final /* synthetic */ Map.Entry a;
                final /* synthetic */ b b;

                a(b r1, Map.Entry r2) {
                    this.b = r1;
                    this.a = r2;
                }

                @Override // com.google.common.collect.b, java.util.Map.Entry
                public R getKey() {
                    return (R) this.a.getKey();
                }

                @Override // com.google.common.collect.b, java.util.Map.Entry
                public V getValue() {
                    return (V) ((Map) this.a.getValue()).get(this.b.d.d);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.google.common.collect.b, java.util.Map.Entry
                public V setValue(V r3) {
                    return (V) l0.a(((Map) this.a.getValue()).put(this.b.d.d, com.google.common.base.o.p(r3)));
                }
            }

            private b(c r1) {
                this.d = r1;
                this.c = r1.f.backingMap.entrySet().iterator();
            }

            /* synthetic */ b(c r1, a r2) {
                this(r1);
            }

            @Override // com.google.common.collect.AbstractIterator
            @CheckForNull
            protected /* bridge */ /* synthetic */ Object a() {
                return d();
            }

            @CheckForNull
            protected Map.Entry<R, V> d() {
            L3:
                if (this.c.hasNext() == false) goto L9;
                Map.Entry<R, Map<C, V>> r0 = this.c.next();
                if (r0.getValue().containsKey(this.d.d) == false) goto L3;
                return new a(this, r0);
            L9:
                return b();
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.StandardTable$c$c, reason: collision with other inner class name */
        private class C0370c extends Maps.m<R, V> {
            final /* synthetic */ c b;

            C0370c(c r1) {
                this.b = r1;
                super(r1);
            }

            @Override // com.google.common.collect.Maps.m, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(@CheckForNull Object r3) {
                c r0 = this.b;
                return r0.f.contains(r3, r0.d);
            }

            @Override // com.google.common.collect.Maps.m, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(@CheckForNull Object r3) {
                c r0 = this.b;
                if (r0.f.remove(r3, r0.d) == null) goto L5;
                return true;
            L5:
                return false;
            }

            @Override // com.google.common.collect.Sets.a, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection<?> r2) {
                return this.b.g(Maps.o(Predicates.g(Predicates.e(r2))));
            }
        }

        private class d extends Maps.t<R, V> {
            final /* synthetic */ c b;

            d(c r1) {
                this.b = r1;
                super(r1);
            }

            @Override // com.google.common.collect.Maps.t, java.util.AbstractCollection, java.util.Collection
            public boolean remove(@CheckForNull Object r2) {
                if (r2 != null) goto L4;
            L6:
                return false;
            L4:
                if (this.b.g(Maps.N(Predicates.d(r2))) == false) goto L6;
                return true;
            }

            @Override // com.google.common.collect.Maps.t, java.util.AbstractCollection, java.util.Collection
            public boolean removeAll(Collection<?> r2) {
                return this.b.g(Maps.N(Predicates.e(r2)));
            }

            @Override // com.google.common.collect.Maps.t, java.util.AbstractCollection, java.util.Collection
            public boolean retainAll(Collection<?> r2) {
                return this.b.g(Maps.N(Predicates.g(Predicates.e(r2))));
            }
        }

        c(StandardTable r1, C r2) {
            this.f = r1;
            this.d = (C) com.google.common.base.o.p(r2);
        }

        @Override // com.google.common.collect.Maps.u
        Set<Map.Entry<R, V>> a() {
            return new a(this, null);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@CheckForNull Object r3) {
            return this.f.contains(r3, this.d);
        }

        @Override // com.google.common.collect.Maps.u
        Set<R> d() {
            return new C0370c(this);
        }

        @Override // com.google.common.collect.Maps.u
        Collection<V> f() {
            return new d(this);
        }

        @CanIgnoreReturnValue
        boolean g(com.google.common.base.p<? super Map.Entry<R, V>> r6) {
            Iterator<Map.Entry<R, Map<C, V>>> r0 = this.f.backingMap.entrySet().iterator();
            boolean r1 = false;
        L4:
            if (r0.hasNext() == false) goto L12;
            Map.Entry<R, Map<C, V>> r2 = r0.next();
            Map<C, V> r3 = r2.getValue();
            V r4 = r3.get(this.d);
            if (r4 == null) goto L4;
            if (r6.apply(Maps.j(r2.getKey(), r4)) == false) goto L4;
            r3.remove(this.d);
            r1 = true;
            if (r3.isEmpty() == false) goto L4;
            r0.remove();
            goto L4
        L12:
            return r1;
        }

        @Override // java.util.AbstractMap, java.util.Map
        @CheckForNull
        public V get(@CheckForNull Object r3) {
            return (V) this.f.get(r3, this.d);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @CheckForNull
        public V put(R r3, V r4) {
            return (V) this.f.put(r3, this.d, r4);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @CheckForNull
        public V remove(@CheckForNull Object r3) {
            return (V) this.f.remove(r3, this.d);
        }
    }

    private class d extends AbstractIterator<C> {
        final Map<C, V> c;
        final Iterator<Map<C, V>> d;
        Iterator<Map.Entry<C, V>> f;
        final /* synthetic */ StandardTable g;

        private d(StandardTable r2) {
            this.g = r2;
            this.c = r2.factory.get();
            this.d = r2.backingMap.values().iterator();
            this.f = Iterators.h();
        }

        /* synthetic */ d(StandardTable r1, a r2) {
            this(r1);
        }

        @Override // com.google.common.collect.AbstractIterator
        @CheckForNull
        protected C a() {
        L3:
            if (this.f.hasNext() == true) goto L4;
            if (this.d.hasNext() == false) goto L12;
            this.f = this.d.next().entrySet().iterator();
            goto L3
        L12:
            return b();
        L4:
            Map.Entry<C, V> r0 = this.f.next();
            if (this.c.containsKey(r0.getKey()) == true) goto L3;
            this.c.put(r0.getKey(), r0.getValue());
            return r0.getKey();
        }
    }

    private class e extends StandardTable<R, C, V>.i<C> {
        final /* synthetic */ StandardTable b;

        private e(StandardTable r2) {
            this.b = r2;
            super(r2, null);
        }

        /* synthetic */ e(StandardTable r1, a r2) {
            this(r1);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object r2) {
            return this.b.containsColumn(r2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<C> iterator() {
            return this.b.createColumnKeyIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@CheckForNull Object r5) {
            boolean r0 = false;
            if (r5 != null) goto L5;
            return false;
        L5:
            Iterator<Map<C, V>> r1 = this.b.backingMap.values().iterator();
        L7:
            if (r1.hasNext() == false) goto L13;
            Map<C, V> r2 = r1.next();
            if (r2.keySet().remove(r5) == false) goto L7;
            r0 = true;
            if (r2.isEmpty() == false) goto L7;
            r1.remove();
            goto L7
        L13:
            return r0;
        }

        @Override // com.google.common.collect.Sets.a, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> r5) {
            com.google.common.base.o.p(r5);
            Iterator<Map<C, V>> r0 = this.b.backingMap.values().iterator();
            boolean r1 = false;
        L4:
            if (r0.hasNext() == false) goto L10;
            Map<C, V> r2 = r0.next();
            if (Iterators.r(r2.keySet().iterator(), r5) == false) goto L4;
            r1 = true;
            if (r2.isEmpty() == false) goto L4;
            r0.remove();
            goto L4
        L10:
            return r1;
        }

        @Override // com.google.common.collect.Sets.a, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> r5) {
            com.google.common.base.o.p(r5);
            Iterator<Map<C, V>> r0 = this.b.backingMap.values().iterator();
            boolean r1 = false;
        L4:
            if (r0.hasNext() == false) goto L10;
            Map<C, V> r2 = r0.next();
            if (r2.keySet().retainAll(r5) == false) goto L4;
            r1 = true;
            if (r2.isEmpty() == false) goto L4;
            r0.remove();
            goto L4
        L10:
            return r1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return Iterators.u(iterator());
        }
    }

    private class f extends Maps.u<C, Map<R, V>> {
        final /* synthetic */ StandardTable d;

        class a extends StandardTable<R, C, V>.i<Map.Entry<C, Map<R, V>>> {
            final /* synthetic */ f b;

            /* JADX INFO: renamed from: com.google.common.collect.StandardTable$f$a$a, reason: collision with other inner class name */
            class C0371a implements com.google.common.base.g<C, Map<R, V>> {
                final /* synthetic */ a a;

                C0371a(a r1) {
                    this.a = r1;
                }

                public Map<R, V> a(C r2) {
                    return this.a.b.d.column(r2);
                }

                @Override // com.google.common.base.g
                public /* bridge */ /* synthetic */ Object apply(Object r1) {
                    return a(r1);
                }
            }

            a(f r2) {
                this.b = r2;
                super(r2.d, null);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(@CheckForNull Object r3) {
                if ((r3 instanceof Map.Entry) == false) goto L8;
                Map.Entry r4 = (Map.Entry) r3;
                if (this.b.d.containsColumn(r4.getKey()) == false) goto L10;
                Map<R, V> r0 = this.b.g(r4.getKey());
                Objects.requireNonNull(r0);
                return r0.equals(r4.getValue());
            L10:
                return false;
            L8:
                return false;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<C, Map<R, V>>> iterator() {
                return Maps.d(this.b.d.columnKeySet(), new C0371a(this));
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(@CheckForNull Object r2) {
                if (contains(r2) == true) goto L5;
                return false;
            L5:
                if ((r2 instanceof Map.Entry) == false) goto L10;
                StandardTable.access$900(this.b.d, ((Map.Entry) r2).getKey());
                return true;
            L10:
                return false;
            }

            @Override // com.google.common.collect.Sets.a, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean removeAll(Collection<?> r1) {
                com.google.common.base.o.p(r1);
                return Sets.h(this, r1.iterator());
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.Sets.a, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection<?> r5) {
                com.google.common.base.o.p(r5);
                Iterator r0 = Lists.k(this.b.d.columnKeySet().iterator()).iterator();
                boolean r1 = false;
            L4:
                if (r0.hasNext() == false) goto L8;
                Object r2 = r0.next();
                if (r5.contains(Maps.j(r2, this.b.d.column(r2))) == true) goto L4;
                StandardTable.access$900(this.b.d, r2);
                r1 = true;
                goto L4
            L8:
                return r1;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return this.b.d.columnKeySet().size();
            }
        }

        private class b extends Maps.t<C, Map<R, V>> {
            final /* synthetic */ f b;

            b(f r1) {
                this.b = r1;
                super(r1);
            }

            @Override // com.google.common.collect.Maps.t, java.util.AbstractCollection, java.util.Collection
            public boolean remove(@CheckForNull Object r4) {
                Iterator<Map.Entry<C, Map<R, V>>> r0 = this.b.entrySet().iterator();
            L4:
                if (r0.hasNext() == false) goto L9;
                Map.Entry<C, Map<R, V>> r1 = r0.next();
                if (r1.getValue().equals(r4) == false) goto L4;
                StandardTable.access$900(this.b.d, r1.getKey());
                return true;
            L9:
                return false;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.Maps.t, java.util.AbstractCollection, java.util.Collection
            public boolean removeAll(Collection<?> r5) {
                com.google.common.base.o.p(r5);
                Iterator r0 = Lists.k(this.b.d.columnKeySet().iterator()).iterator();
                boolean r1 = false;
            L4:
                if (r0.hasNext() == false) goto L8;
                Object r2 = r0.next();
                if (r5.contains(this.b.d.column(r2)) == false) goto L4;
                StandardTable.access$900(this.b.d, r2);
                r1 = true;
                goto L4
            L8:
                return r1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.Maps.t, java.util.AbstractCollection, java.util.Collection
            public boolean retainAll(Collection<?> r5) {
                com.google.common.base.o.p(r5);
                Iterator r0 = Lists.k(this.b.d.columnKeySet().iterator()).iterator();
                boolean r1 = false;
            L4:
                if (r0.hasNext() == false) goto L8;
                Object r2 = r0.next();
                if (r5.contains(this.b.d.column(r2)) == true) goto L4;
                StandardTable.access$900(this.b.d, r2);
                r1 = true;
                goto L4
            L8:
                return r1;
            }
        }

        private f(StandardTable r1) {
            this.d = r1;
        }

        /* synthetic */ f(StandardTable r1, a r2) {
            this(r1);
        }

        @Override // com.google.common.collect.Maps.u
        public Set<Map.Entry<C, Map<R, V>>> a() {
            return new a(this);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@CheckForNull Object r2) {
            return this.d.containsColumn(r2);
        }

        @Override // com.google.common.collect.Maps.u
        Collection<Map<R, V>> f() {
            return new b(this);
        }

        @CheckForNull
        public Map<R, V> g(@CheckForNull Object r2) {
            if (this.d.containsColumn(r2) == false) goto L5;
            StandardTable r0 = this.d;
            Objects.requireNonNull(r2);
            return r0.column(r2);
        L5:
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        @CheckForNull
        public /* bridge */ /* synthetic */ Object get(@CheckForNull Object r1) {
            return g(r1);
        }

        @CheckForNull
        public Map<R, V> h(@CheckForNull Object r2) {
            if (this.d.containsColumn(r2) == true) goto L7;
            return null;
        L7:
            return StandardTable.access$900(this.d, r2);
        }

        @Override // com.google.common.collect.Maps.u, java.util.AbstractMap, java.util.Map
        public Set<C> keySet() {
            return this.d.columnKeySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        @CheckForNull
        public /* bridge */ /* synthetic */ Object remove(@CheckForNull Object r1) {
            return h(r1);
        }
    }

    class g extends Maps.l<C, V> {
        final R a;

        @CheckForNull
        Map<C, V> b;
        final /* synthetic */ StandardTable c;

        class a implements Iterator<Map.Entry<C, V>> {
            final /* synthetic */ Iterator a;
            final /* synthetic */ g b;

            a(g r1, Iterator r2) {
                this.b = r1;
                this.a = r2;
            }

            public Map.Entry<C, V> a() {
                return this.b.h((Map.Entry) this.a.next());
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
                this.a.remove();
                this.b.f();
            }
        }

        class b extends w<C, V> {
            final /* synthetic */ Map.Entry a;

            b(g r1, Map.Entry r2) {
                this.a = r2;
            }

            @Override // com.google.common.collect.w
            protected Map.Entry<C, V> a() {
                return this.a;
            }

            @Override // com.google.common.collect.z
            protected /* bridge */ /* synthetic */ Object delegate() {
                return a();
            }

            @Override // com.google.common.collect.w, java.util.Map.Entry
            public boolean equals(@CheckForNull Object r1) {
                return standardEquals(r1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.w, java.util.Map.Entry
            public V setValue(V r1) {
                return (V) super.setValue(com.google.common.base.o.p(r1));
            }
        }

        g(StandardTable r1, R r2) {
            this.c = r1;
            this.a = (R) com.google.common.base.o.p(r2);
        }

        @Override // com.google.common.collect.Maps.l
        Iterator<Map.Entry<C, V>> a() {
            g();
            Map<C, V> r0 = this.b;
            if (r0 != null) goto L7;
            return Iterators.j();
        L7:
            return new a(this, r0.entrySet().iterator());
        }

        @Override // com.google.common.collect.Maps.l, java.util.AbstractMap, java.util.Map
        public void clear() {
            g();
            Map<C, V> r0 = this.b;
            if (r0 == null) goto L5;
            r0.clear();
        L5:
            f();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@CheckForNull Object r2) {
            g();
            if (r2 == null) goto L9;
            Map<C, V> r0 = this.b;
            if (r0 == null) goto L9;
            if (Maps.w(r0, r2) == false) goto L9;
            return true;
        L9:
            return false;
        }

        @CheckForNull
        Map<C, V> d() {
            return this.c.backingMap.get(this.a);
        }

        void f() {
            g();
            Map<C, V> r0 = this.b;
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.isEmpty() == false) goto L9;
            this.c.backingMap.remove(this.a);
            this.b = null;
            return;
        }

        final void g() {
            Map<C, V> r0 = this.b;
            if (r0 != null) goto L5;
        L8:
            this.b = d();
            return;
        L5:
            if (r0.isEmpty() == true) goto L7;
            return;
        L7:
            if (this.c.backingMap.containsKey(this.a) == true) goto L8;
        }

        @Override // java.util.AbstractMap, java.util.Map
        @CheckForNull
        public V get(@CheckForNull Object r2) {
            g();
            if (r2 == null) goto L7;
            Map<C, V> r0 = this.b;
            if (r0 == null) goto L7;
            return (V) Maps.x(r0, r2);
        L7:
            return null;
        }

        Map.Entry<C, V> h(Map.Entry<C, V> r2) {
            return new b(this, r2);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @CheckForNull
        public V put(C r3, V r4) {
            com.google.common.base.o.p(r3);
            com.google.common.base.o.p(r4);
            Map<C, V> r0 = this.b;
            if (r0 == null) goto L9;
            if (r0.isEmpty() == true) goto L9;
            return this.b.put(r3, r4);
        L9:
            return (V) this.c.put(this.a, r3, r4);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @CheckForNull
        public V remove(@CheckForNull Object r2) {
            g();
            Map<C, V> r0 = this.b;
            if (r0 != null) goto L6;
            return null;
        L6:
            V r3 = (V) Maps.y(r0, r2);
            f();
            return r3;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            g();
            Map<C, V> r0 = this.b;
            if (r0 != null) goto L6;
            return 0;
        L6:
            return r0.size();
        }
    }

    class h extends Maps.u<R, Map<C, V>> {
        final /* synthetic */ StandardTable d;

        class a extends StandardTable<R, C, V>.i<Map.Entry<R, Map<C, V>>> {
            final /* synthetic */ h b;

            /* JADX INFO: renamed from: com.google.common.collect.StandardTable$h$a$a, reason: collision with other inner class name */
            class C0372a implements com.google.common.base.g<R, Map<C, V>> {
                final /* synthetic */ a a;

                C0372a(a r1) {
                    this.a = r1;
                }

                public Map<C, V> a(R r2) {
                    return this.a.b.d.row(r2);
                }

                @Override // com.google.common.base.g
                public /* bridge */ /* synthetic */ Object apply(Object r1) {
                    return a(r1);
                }
            }

            a(h r2) {
                this.b = r2;
                super(r2.d, null);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(@CheckForNull Object r3) {
                if ((r3 instanceof Map.Entry) == false) goto L12;
                Map.Entry r4 = (Map.Entry) r3;
                if (r4.getKey() != null) goto L7;
                return false;
            L7:
                if ((r4.getValue() instanceof Map) == true) goto L9;
                return false;
            L9:
                if (n.c(this.b.d.backingMap.entrySet(), r4) == false) goto L15;
                return true;
            L15:
                return false;
            L12:
                return false;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<R, Map<C, V>>> iterator() {
                return Maps.d(this.b.d.backingMap.keySet(), new C0372a(this));
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(@CheckForNull Object r3) {
                if ((r3 instanceof Map.Entry) == false) goto L12;
                Map.Entry r4 = (Map.Entry) r3;
                if (r4.getKey() != null) goto L7;
                return false;
            L7:
                if ((r4.getValue() instanceof Map) == true) goto L9;
                return false;
            L9:
                if (this.b.d.backingMap.entrySet().remove(r4) == false) goto L15;
                return true;
            L15:
                return false;
            L12:
                return false;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return this.b.d.backingMap.size();
            }
        }

        h(StandardTable r1) {
            this.d = r1;
        }

        @Override // com.google.common.collect.Maps.u
        protected Set<Map.Entry<R, Map<C, V>>> a() {
            return new a(this);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@CheckForNull Object r2) {
            return this.d.containsRow(r2);
        }

        @CheckForNull
        public Map<C, V> g(@CheckForNull Object r2) {
            if (this.d.containsRow(r2) == false) goto L5;
            StandardTable r0 = this.d;
            Objects.requireNonNull(r2);
            return r0.row(r2);
        L5:
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        @CheckForNull
        public /* bridge */ /* synthetic */ Object get(@CheckForNull Object r1) {
            return g(r1);
        }

        @CheckForNull
        public Map<C, V> h(@CheckForNull Object r2) {
            if (r2 != null) goto L5;
            return null;
        L5:
            return this.d.backingMap.remove(r2);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @CheckForNull
        public /* bridge */ /* synthetic */ Object remove(@CheckForNull Object r1) {
            return h(r1);
        }
    }

    private abstract class i<T> extends Sets.a<T> {
        final /* synthetic */ StandardTable a;

        private i(StandardTable r1) {
            this.a = r1;
        }

        /* synthetic */ i(StandardTable r1, a r2) {
            this(r1);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.a.backingMap.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.a.backingMap.isEmpty();
        }
    }

    StandardTable(Map<R, Map<C, V>> r1, com.google.common.base.s<? extends Map<C, V>> r2) {
        this.backingMap = r1;
        this.factory = r2;
    }

    static /* synthetic */ boolean access$300(StandardTable r0, Object r1, Object r2, Object r3) {
        return r0.containsMapping(r1, r2, r3);
    }

    static /* synthetic */ boolean access$400(StandardTable r0, Object r1, Object r2, Object r3) {
        return r0.removeMapping(r1, r2, r3);
    }

    static /* synthetic */ Map access$900(StandardTable r0, Object r1) {
        return r0.removeColumn(r1);
    }

    private boolean containsMapping(@CheckForNull Object r1, @CheckForNull Object r2, @CheckForNull Object r3) {
        if (r3 != null) goto L4;
    L6:
        return false;
    L4:
        if (r3.equals(get(r1, r2)) == false) goto L6;
        return true;
    }

    private Map<C, V> getOrCreate(R r3) {
        Map<C, V> r0 = this.backingMap.get(r3);
        if (r0 != null) goto L6;
        Map<C, V> r1 = this.factory.get();
        this.backingMap.put(r3, r1);
        return r1;
    L6:
        return r0;
    }

    @CanIgnoreReturnValue
    private Map<R, V> removeColumn(@CheckForNull Object r6) {
        LinkedHashMap r0 = new LinkedHashMap();
        Iterator<Map.Entry<R, Map<C, V>>> r1 = this.backingMap.entrySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L10;
        Map.Entry<R, Map<C, V>> r2 = r1.next();
        V r3 = r2.getValue().remove(r6);
        if (r3 == null) goto L4;
        r0.put(r2.getKey(), r3);
        if (r2.getValue().isEmpty() == false) goto L4;
        r1.remove();
        goto L4
    L10:
        return r0;
    }

    private boolean removeMapping(@CheckForNull Object r1, @CheckForNull Object r2, @CheckForNull Object r3) {
        if (containsMapping(r1, r2, r3) == false) goto L6;
        remove(r1, r2);
        return true;
    L6:
        return false;
    }

    @Override // com.google.common.collect.i
    Iterator<c1.a<R, C, V>> cellIterator() {
        return new b(this, null);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public Set<c1.a<R, C, V>> cellSet() {
        return super.cellSet();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public void clear() {
        this.backingMap.clear();
    }

    @Override // com.google.common.collect.c1
    public Map<R, V> column(C r2) {
        return new c(this, r2);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public Set<C> columnKeySet() {
        Set<C> r0 = this.columnKeySet;
        if (r0 != null) goto L6;
        e r1 = new e(this, null);
        this.columnKeySet = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.google.common.collect.c1
    public Map<C, Map<R, V>> columnMap() {
        StandardTable<R, C, V>.f r0 = this.columnMap;
        if (r0 != null) goto L6;
        StandardTable<R, C, V>.f r1 = new f(this, null);
        this.columnMap = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public boolean contains(@CheckForNull Object r1, @CheckForNull Object r2) {
        if (r1 == null) goto L7;
        if (r2 == null) goto L7;
        if (super.contains(r1, r2) == false) goto L7;
        return true;
    L7:
        return false;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public boolean containsColumn(@CheckForNull Object r4) {
        if (r4 != null) goto L5;
        return false;
    L5:
        Iterator<Map<C, V>> r1 = this.backingMap.values().iterator();
    L7:
        if (r1.hasNext() == false) goto L12;
        if (Maps.w(r1.next(), r4) == false) goto L7;
        return true;
    L12:
        return false;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public boolean containsRow(@CheckForNull Object r2) {
        if (r2 != null) goto L4;
    L6:
        return false;
    L4:
        if (Maps.w(this.backingMap, r2) == false) goto L6;
        return true;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public boolean containsValue(@CheckForNull Object r1) {
        if (r1 != null) goto L4;
    L6:
        return false;
    L4:
        if (super.containsValue(r1) == false) goto L6;
        return true;
    }

    Iterator<C> createColumnKeyIterator() {
        return new d(this, null);
    }

    Map<R, Map<C, V>> createRowMap() {
        return new h(this);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    @CheckForNull
    public V get(@CheckForNull Object r1, @CheckForNull Object r2) {
        if (r1 == null) goto L6;
        if (r2 == null) goto L6;
        return (V) super.get(r1, r2);
    L6:
        return null;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public boolean isEmpty() {
        return this.backingMap.isEmpty();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    @CanIgnoreReturnValue
    @CheckForNull
    public V put(R r1, C r2, V r3) {
        com.google.common.base.o.p(r1);
        com.google.common.base.o.p(r2);
        com.google.common.base.o.p(r3);
        return getOrCreate(r1).put(r2, r3);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    @CanIgnoreReturnValue
    @CheckForNull
    public V remove(@CheckForNull Object r3, @CheckForNull Object r4) {
        if (r3 == null) goto L13;
        if (r4 == null) goto L13;
        Map r1 = (Map) Maps.x(this.backingMap, r3);
        if (r1 != null) goto L9;
        return null;
    L9:
        V r5 = (V) r1.remove(r4);
        if (r1.isEmpty() == false) goto L12;
        this.backingMap.remove(r3);
    L12:
        return r5;
    L13:
        return null;
    }

    @Override // com.google.common.collect.c1
    public Map<C, V> row(R r2) {
        return new g(this, r2);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public Set<R> rowKeySet() {
        return rowMap().keySet();
    }

    @Override // com.google.common.collect.c1
    public Map<R, Map<C, V>> rowMap() {
        Map<R, Map<C, V>> r0 = this.rowMap;
        if (r0 != null) goto L6;
        Map<R, Map<C, V>> r1 = createRowMap();
        this.rowMap = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.google.common.collect.c1
    public int size() {
        Iterator<Map<C, V>> r0 = this.backingMap.values().iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L6;
        r1 = r1 + r0.next().size();
        goto L4
    L6:
        return r1;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public Collection<V> values() {
        return super.values();
    }
}
