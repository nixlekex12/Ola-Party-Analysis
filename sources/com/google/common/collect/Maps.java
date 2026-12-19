package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Converter;
import com.google.common.base.Predicates;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.j2objc.annotations.RetainedWith;
import com.google.j2objc.annotations.Weak;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Maps {

    private static final class BiMapConverter<A, B> extends Converter<A, B> implements Serializable {
        private static final long serialVersionUID = 0;
        private final com.google.common.collect.k<A, B> bimap;

        BiMapConverter(com.google.common.collect.k<A, B> r1) {
            this.bimap = (com.google.common.collect.k) com.google.common.base.o.p(r1);
        }

        private static <X, Y> Y convert(com.google.common.collect.k<X, Y> r2, X r3) {
            Y r4 = r2.get(r3);
            if (r4 == null) goto L5;
            boolean r0 = true;
        L6:
            com.google.common.base.o.k(r0, "No non-null mapping present for input: %s", r3);
            return r4;
        L5:
            r0 = false;
            goto L6
        }

        @Override // com.google.common.base.Converter
        protected A doBackward(B r2) {
            return (A) convert(this.bimap.inverse(), r2);
        }

        @Override // com.google.common.base.Converter
        protected B doForward(A r2) {
            return (B) convert(this.bimap, r2);
        }

        @Override // com.google.common.base.Converter, com.google.common.base.g
        public boolean equals(@CheckForNull Object r2) {
            if ((r2 instanceof BiMapConverter) == true) goto L5;
            return false;
        L5:
            return this.bimap.equals(((BiMapConverter) r2).bimap);
        }

        public int hashCode() {
            return this.bimap.hashCode();
        }

        public String toString() {
            String r0 = String.valueOf(this.bimap);
            StringBuilder r2 = new StringBuilder(r0.length() + 18);
            r2.append("Maps.asConverter(");
            r2.append(r0);
            r2.append(")");
            return r2.toString();
        }
    }

    private static abstract enum EntryFunction extends Enum<EntryFunction> implements com.google.common.base.g<Map.Entry<?, ?>, Object> {
        private static final /* synthetic */ EntryFunction[] $VALUES = null;
        public static final EntryFunction KEY = null;
        public static final EntryFunction VALUE = null;

        private static /* synthetic */ EntryFunction[] $values() {
            return new EntryFunction[]{KEY, VALUE};
        }

        static {
            final String r1 = "KEY";
            final int r2 = 0;
            KEY = new AnonymousClass1(r1, r2);
            final String r3 = "VALUE";
            final int r4 = 1;
            VALUE = new AnonymousClass2(r3, r4);
            $VALUES = $values();
        }

        private EntryFunction(String r1, int r2) {
            super(r1, r2);
        }

        /* synthetic */ EntryFunction(String r1, int r2, c r3) {
            this(r1, r2);
        }

        public static EntryFunction valueOf(String r1) {
            return (EntryFunction) Enum.valueOf(EntryFunction.class, r1);
        }

        public static EntryFunction[] values() {
            return (EntryFunction[]) $VALUES.clone();
        }

        @Override // com.google.common.base.g
        @CanIgnoreReturnValue
        @com.google.common.base.ParametricNullness
        public abstract /* synthetic */ Object apply(@com.google.common.base.ParametricNullness Map.Entry<?, ?> r1);
    }

    private static class UnmodifiableBiMap<K, V> extends v<K, V> implements com.google.common.collect.k<K, V>, Serializable {
        private static final long serialVersionUID = 0;
        final com.google.common.collect.k<? extends K, ? extends V> delegate;

        @RetainedWith
        @CheckForNull
        com.google.common.collect.k<V, K> inverse;
        final Map<K, V> unmodifiableMap;

        @CheckForNull
        transient Set<V> values;

        UnmodifiableBiMap(com.google.common.collect.k<? extends K, ? extends V> r2, @CheckForNull com.google.common.collect.k<V, K> r3) {
            this.unmodifiableMap = Collections.unmodifiableMap(r2);
            this.delegate = r2;
            this.inverse = r3;
        }

        @Override // com.google.common.collect.v, com.google.common.collect.z
        protected /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.v, com.google.common.collect.z
        protected Map<K, V> delegate() {
            return this.unmodifiableMap;
        }

        @Override // com.google.common.collect.k
        @CheckForNull
        public V forcePut(@ParametricNullness K r1, @ParametricNullness V r2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.k
        public com.google.common.collect.k<V, K> inverse() {
            com.google.common.collect.k<V, K> r0 = this.inverse;
            if (r0 != null) goto L6;
            UnmodifiableBiMap r1 = new UnmodifiableBiMap(this.delegate.inverse(), this);
            this.inverse = r1;
            return r1;
        L6:
            return r0;
        }

        @Override // com.google.common.collect.v, java.util.Map
        public /* bridge */ /* synthetic */ Collection values() {
            return values();
        }

        @Override // com.google.common.collect.v, java.util.Map
        public Set<V> values() {
            Set<V> r0 = this.values;
            if (r0 != null) goto L6;
            Set<V> r1 = Collections.unmodifiableSet(this.delegate.values());
            this.values = r1;
            return r1;
        L6:
            return r0;
        }
    }

    @GwtIncompatible
    static class UnmodifiableNavigableMap<K, V> extends c0<K, V> implements NavigableMap<K, V>, Serializable {
        private final NavigableMap<K, ? extends V> delegate;

        @CheckForNull
        private transient UnmodifiableNavigableMap<K, V> descendingMap;

        UnmodifiableNavigableMap(NavigableMap<K, ? extends V> r1) {
            this.delegate = r1;
        }

        UnmodifiableNavigableMap(NavigableMap<K, ? extends V> r1, UnmodifiableNavigableMap<K, V> r2) {
            this.delegate = r1;
            this.descendingMap = r2;
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, V> ceilingEntry(@ParametricNullness K r2) {
            return Maps.a(this.delegate.ceilingEntry(r2));
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public K ceilingKey(@ParametricNullness K r2) {
            return this.delegate.ceilingKey(r2);
        }

        @Override // com.google.common.collect.c0, com.google.common.collect.v, com.google.common.collect.z
        protected /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.c0, com.google.common.collect.v, com.google.common.collect.z
        protected /* bridge */ /* synthetic */ Map delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.c0, com.google.common.collect.v, com.google.common.collect.z
        protected SortedMap<K, V> delegate() {
            return Collections.unmodifiableSortedMap(this.delegate);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            return Sets.i(this.delegate.descendingKeySet());
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> descendingMap() {
            UnmodifiableNavigableMap<K, V> r0 = this.descendingMap;
            if (r0 != null) goto L6;
            UnmodifiableNavigableMap<K, V> r1 = new UnmodifiableNavigableMap(this.delegate.descendingMap(), this);
            this.descendingMap = r1;
            return r1;
        L6:
            return r0;
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, V> firstEntry() {
            return Maps.a(this.delegate.firstEntry());
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, V> floorEntry(@ParametricNullness K r2) {
            return Maps.a(this.delegate.floorEntry(r2));
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public K floorKey(@ParametricNullness K r2) {
            return this.delegate.floorKey(r2);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> headMap(@ParametricNullness K r2, boolean r3) {
            return Maps.I(this.delegate.headMap(r2, r3));
        }

        @Override // com.google.common.collect.c0, java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> headMap(@ParametricNullness K r2) {
            return headMap(r2, false);
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, V> higherEntry(@ParametricNullness K r2) {
            return Maps.a(this.delegate.higherEntry(r2));
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public K higherKey(@ParametricNullness K r2) {
            return this.delegate.higherKey(r2);
        }

        @Override // com.google.common.collect.v, java.util.Map
        public Set<K> keySet() {
            return navigableKeySet();
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, V> lastEntry() {
            return Maps.a(this.delegate.lastEntry());
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, V> lowerEntry(@ParametricNullness K r2) {
            return Maps.a(this.delegate.lowerEntry(r2));
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public K lowerKey(@ParametricNullness K r2) {
            return this.delegate.lowerKey(r2);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            return Sets.i(this.delegate.navigableKeySet());
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public final Map.Entry<K, V> pollFirstEntry() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public final Map.Entry<K, V> pollLastEntry() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> subMap(@ParametricNullness K r2, boolean r3, @ParametricNullness K r4, boolean r5) {
            return Maps.I(this.delegate.subMap(r2, r3, r4, r5));
        }

        @Override // com.google.common.collect.c0, java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> subMap(@ParametricNullness K r3, @ParametricNullness K r4) {
            return subMap(r3, true, r4, false);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> tailMap(@ParametricNullness K r2, boolean r3) {
            return Maps.I(this.delegate.tailMap(r2, r3));
        }

        @Override // com.google.common.collect.c0, java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> tailMap(@ParametricNullness K r2) {
            return tailMap(r2, true);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [K, V2] */
    class a<K, V2> extends com.google.common.collect.b<K, V2> {
        final /* synthetic */ Map.Entry a;
        final /* synthetic */ k b;

        a(Map.Entry r1, k r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        @ParametricNullness
        public K getKey() {
            return (K) this.a.getKey();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.b, java.util.Map.Entry
        @ParametricNullness
        public V2 getValue() {
            return (V2) this.b.a(this.a.getKey(), this.a.getValue());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [K, V1, V2] */
    class b<K, V1, V2> implements com.google.common.base.g<Map.Entry<K, V1>, Map.Entry<K, V2>> {
        final /* synthetic */ k a;

        b(k r1) {
            this.a = r1;
        }

        public Map.Entry<K, V2> a(Map.Entry<K, V1> r2) {
            return Maps.C(this.a, r2);
        }

        @Override // com.google.common.base.g
        public /* bridge */ /* synthetic */ Object apply(Object r1) {
            return a((Map.Entry) r1);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    class c<K, V> extends e1<Map.Entry<K, V>, K> {
        c(Iterator r1) {
            super(r1);
        }

        @Override // com.google.common.collect.e1
        @ParametricNullness
        /* bridge */ /* synthetic */ Object a(Object r1) {
            return b((Map.Entry) r1);
        }

        @ParametricNullness
        K b(Map.Entry<K, V> r1) {
            return r1.getKey();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    class d<K, V> extends e1<Map.Entry<K, V>, V> {
        d(Iterator r1) {
            super(r1);
        }

        @Override // com.google.common.collect.e1
        @ParametricNullness
        /* bridge */ /* synthetic */ Object a(Object r1) {
            return b((Map.Entry) r1);
        }

        @ParametricNullness
        V b(Map.Entry<K, V> r1) {
            return r1.getValue();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    class e<K, V> extends e1<K, Map.Entry<K, V>> {
        final /* synthetic */ com.google.common.base.g b;

        e(Iterator r1, com.google.common.base.g r2) {
            this.b = r2;
            super(r1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.e1
        /* bridge */ /* synthetic */ Object a(@ParametricNullness Object r1) {
            return b(r1);
        }

        Map.Entry<K, V> b(@ParametricNullness K r2) {
            return Maps.j(r2, this.b.apply(r2));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    class f<K, V> extends com.google.common.collect.b<K, V> {
        final /* synthetic */ Map.Entry a;

        f(Map.Entry r1) {
            this.a = r1;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        @ParametricNullness
        public K getKey() {
            return (K) this.a.getKey();
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        @ParametricNullness
        public V getValue() {
            return (V) this.a.getValue();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    class g<K, V> extends h1<Map.Entry<K, V>> {
        final /* synthetic */ Iterator a;

        g(Iterator r1) {
            this.a = r1;
        }

        public Map.Entry<K, V> a() {
            return Maps.F((Map.Entry) this.a.next());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return a();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [K, V1, V2] */
    class h<K, V1, V2> implements k<K, V1, V2> {
        final /* synthetic */ com.google.common.base.g a;

        h(com.google.common.base.g r1) {
            this.a = r1;
        }

        @Override // com.google.common.collect.Maps.k
        @ParametricNullness
        public V2 a(@ParametricNullness K r1, @ParametricNullness V1 r2) {
            return (V2) this.a.apply(r2);
        }
    }

    @GwtIncompatible
    static abstract class i<K, V> extends v<K, V> implements NavigableMap<K, V> {

        @CheckForNull
        private transient Comparator<? super K> a;

        @CheckForNull
        private transient Set<Map.Entry<K, V>> b;

        @CheckForNull
        private transient NavigableSet<K> c;

        class a extends j<K, V> {
            final /* synthetic */ i a;

            a(i r1) {
                this.a = r1;
            }

            @Override // com.google.common.collect.Maps.j
            Map<K, V> a() {
                return this.a;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, V>> iterator() {
                return this.a.d();
            }
        }

        i() {
        }

        private static <T> Ordering<T> g(Comparator<T> r0) {
            return Ordering.from(r0).reverse();
        }

        Set<Map.Entry<K, V>> a() {
            return new a(this);
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, V> ceilingEntry(@ParametricNullness K r2) {
            return f().floorEntry(r2);
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public K ceilingKey(@ParametricNullness K r2) {
            return f().floorKey(r2);
        }

        @Override // java.util.SortedMap
        public Comparator<? super K> comparator() {
            Comparator<? super K> r0 = this.a;
            if (r0 != null) goto L9;
            Comparator<? super K> r1 = f().comparator();
            if (r1 != null) goto L7;
            r1 = Ordering.natural();
        L7:
            Ordering r2 = g(r1);
            this.a = r2;
            return r2;
        L9:
            return r0;
        }

        abstract Iterator<Map.Entry<K, V>> d();

        @Override // com.google.common.collect.v, com.google.common.collect.z
        protected /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.v, com.google.common.collect.z
        protected final Map<K, V> delegate() {
            return f();
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            return f().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> descendingMap() {
            return f();
        }

        @Override // com.google.common.collect.v, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            Set<Map.Entry<K, V>> r0 = this.b;
            if (r0 != null) goto L6;
            Set<Map.Entry<K, V>> r1 = a();
            this.b = r1;
            return r1;
        L6:
            return r0;
        }

        abstract NavigableMap<K, V> f();

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, V> firstEntry() {
            return f().lastEntry();
        }

        @Override // java.util.SortedMap
        @ParametricNullness
        public K firstKey() {
            return f().lastKey();
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, V> floorEntry(@ParametricNullness K r2) {
            return f().ceilingEntry(r2);
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public K floorKey(@ParametricNullness K r2) {
            return f().ceilingKey(r2);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> headMap(@ParametricNullness K r2, boolean r3) {
            return f().tailMap(r2, r3).descendingMap();
        }

        @Override // java.util.NavigableMap, java.util.SortedMap
        public SortedMap<K, V> headMap(@ParametricNullness K r2) {
            return headMap(r2, false);
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, V> higherEntry(@ParametricNullness K r2) {
            return f().lowerEntry(r2);
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public K higherKey(@ParametricNullness K r2) {
            return f().lowerKey(r2);
        }

        @Override // com.google.common.collect.v, java.util.Map
        public Set<K> keySet() {
            return navigableKeySet();
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, V> lastEntry() {
            return f().firstEntry();
        }

        @Override // java.util.SortedMap
        @ParametricNullness
        public K lastKey() {
            return f().firstKey();
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, V> lowerEntry(@ParametricNullness K r2) {
            return f().higherEntry(r2);
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public K lowerKey(@ParametricNullness K r2) {
            return f().higherKey(r2);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            NavigableSet<K> r0 = this.c;
            if (r0 != null) goto L6;
            n r1 = new n(this);
            this.c = r1;
            return r1;
        L6:
            return r0;
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, V> pollFirstEntry() {
            return f().pollLastEntry();
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, V> pollLastEntry() {
            return f().pollFirstEntry();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> subMap(@ParametricNullness K r2, boolean r3, @ParametricNullness K r4, boolean r5) {
            return f().subMap(r4, r5, r2, r3).descendingMap();
        }

        @Override // java.util.NavigableMap, java.util.SortedMap
        public SortedMap<K, V> subMap(@ParametricNullness K r3, @ParametricNullness K r4) {
            return subMap(r3, true, r4, false);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> tailMap(@ParametricNullness K r2, boolean r3) {
            return f().headMap(r2, r3).descendingMap();
        }

        @Override // java.util.NavigableMap, java.util.SortedMap
        public SortedMap<K, V> tailMap(@ParametricNullness K r2) {
            return tailMap(r2, true);
        }

        @Override // com.google.common.collect.z
        public String toString() {
            return standardToString();
        }

        @Override // com.google.common.collect.v, java.util.Map
        public Collection<V> values() {
            return new t(this);
        }
    }

    static abstract class j<K, V> extends Sets.a<Map.Entry<K, V>> {
        j() {
        }

        abstract Map<K, V> a();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object r4) {
            if ((r4 instanceof Map.Entry) == false) goto L11;
            Map.Entry r5 = (Map.Entry) r4;
            Object r0 = r5.getKey();
            Object r2 = Maps.x(a(), r0);
            if (com.google.common.base.l.a(r2, r5.getValue()) == false) goto L12;
            if (r2 == null) goto L8;
        L9:
            return true;
        L8:
            if (a().containsKey(r0) == true) goto L9;
            return false;
        L12:
            return false;
        L11:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return a().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@CheckForNull Object r2) {
            if (contains(r2) == true) goto L5;
            return false;
        L5:
            if ((r2 instanceof Map.Entry) == true) goto L7;
            return false;
        L7:
            return a().keySet().remove(((Map.Entry) r2).getKey());
        }

        @Override // com.google.common.collect.Sets.a, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> r2) {
            return super.removeAll((Collection) com.google.common.base.o.p(r2));
        L5:
            return Sets.h(this, r2.iterator());
        }

        @Override // com.google.common.collect.Sets.a, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> r4) {
            return super.retainAll((Collection) com.google.common.base.o.p(r4));
        L4:
            HashSet r0 = Sets.d(r4.size());
            Iterator<?> r5 = r4.iterator();
        L6:
            if (r5.hasNext() == false) goto L13;
            Object r1 = r5.next();
            if (contains(r1) == false) goto L6;
            if ((r1 instanceof Map.Entry) == false) goto L6;
            r0.add(((Map.Entry) r1).getKey());
            goto L6
        L13:
            return a().keySet().retainAll(r0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return a().size();
        }
    }

    public interface k<K, V1, V2> {
        V2 a(@ParametricNullness K r1, @ParametricNullness V1 r2);
    }

    static abstract class l<K, V> extends AbstractMap<K, V> {

        class a extends j<K, V> {
            final /* synthetic */ l a;

            a(l r1) {
                this.a = r1;
            }

            @Override // com.google.common.collect.Maps.j
            Map<K, V> a() {
                return this.a;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, V>> iterator() {
                return this.a.a();
            }
        }

        l() {
        }

        abstract Iterator<Map.Entry<K, V>> a();

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            Iterators.d(a());
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            return new a(this);
        }
    }

    static class m<K, V> extends Sets.a<K> {

        @Weak
        final Map<K, V> a;

        m(Map<K, V> r1) {
            this.a = (Map) com.google.common.base.o.p(r1);
        }

        Map<K, V> a() {
            return this.a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object r2) {
            return a().containsKey(r2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return a().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return Maps.m(a().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@CheckForNull Object r2) {
            if (contains(r2) == false) goto L6;
            a().remove(r2);
            return true;
        L6:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return a().size();
        }
    }

    @GwtIncompatible
    static class n<K, V> extends o<K, V> implements NavigableSet<K> {
        n(NavigableMap<K, V> r1) {
            super(r1);
        }

        @Override // com.google.common.collect.Maps.o, com.google.common.collect.Maps.m
        /* bridge */ /* synthetic */ Map a() {
            return c();
        }

        @Override // com.google.common.collect.Maps.o
        /* bridge */ /* synthetic */ SortedMap b() {
            return c();
        }

        NavigableMap<K, V> c() {
            return (NavigableMap) this.a;
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public K ceiling(@ParametricNullness K r2) {
            return c().ceilingKey(r2);
        }

        @Override // java.util.NavigableSet
        public Iterator<K> descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> descendingSet() {
            return c().descendingKeySet();
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public K floor(@ParametricNullness K r2) {
            return c().floorKey(r2);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> headSet(@ParametricNullness K r2, boolean r3) {
            return c().headMap(r2, r3).navigableKeySet();
        }

        @Override // com.google.common.collect.Maps.o, java.util.SortedSet, java.util.NavigableSet
        public SortedSet<K> headSet(@ParametricNullness K r2) {
            return headSet(r2, false);
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public K higher(@ParametricNullness K r2) {
            return c().higherKey(r2);
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public K lower(@ParametricNullness K r2) {
            return c().lowerKey(r2);
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public K pollFirst() {
            return (K) Maps.n(c().pollFirstEntry());
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public K pollLast() {
            return (K) Maps.n(c().pollLastEntry());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> subSet(@ParametricNullness K r2, boolean r3, @ParametricNullness K r4, boolean r5) {
            return c().subMap(r2, r3, r4, r5).navigableKeySet();
        }

        @Override // com.google.common.collect.Maps.o, java.util.SortedSet, java.util.NavigableSet
        public SortedSet<K> subSet(@ParametricNullness K r3, @ParametricNullness K r4) {
            return subSet(r3, true, r4, false);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> tailSet(@ParametricNullness K r2, boolean r3) {
            return c().tailMap(r2, r3).navigableKeySet();
        }

        @Override // com.google.common.collect.Maps.o, java.util.SortedSet, java.util.NavigableSet
        public SortedSet<K> tailSet(@ParametricNullness K r2) {
            return tailSet(r2, true);
        }
    }

    static class o<K, V> extends m<K, V> implements SortedSet<K> {
        o(SortedMap<K, V> r1) {
            super(r1);
        }

        @Override // com.google.common.collect.Maps.m
        /* bridge */ /* synthetic */ Map a() {
            return b();
        }

        SortedMap<K, V> b() {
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

        public SortedSet<K> headSet(@ParametricNullness K r3) {
            return new o(b().headMap(r3));
        }

        @Override // java.util.SortedSet
        @ParametricNullness
        public K last() {
            return b().lastKey();
        }

        public SortedSet<K> subSet(@ParametricNullness K r3, @ParametricNullness K r4) {
            return new o(b().subMap(r3, r4));
        }

        public SortedSet<K> tailSet(@ParametricNullness K r3) {
            return new o(b().tailMap(r3));
        }
    }

    static class p<K, V1, V2> extends l<K, V2> {
        final Map<K, V1> a;
        final k<? super K, ? super V1, V2> b;

        p(Map<K, V1> r1, k<? super K, ? super V1, V2> r2) {
            this.a = (Map) com.google.common.base.o.p(r1);
            this.b = (k) com.google.common.base.o.p(r2);
        }

        @Override // com.google.common.collect.Maps.l
        Iterator<Map.Entry<K, V2>> a() {
            return Iterators.w(this.a.entrySet().iterator(), Maps.b(this.b));
        }

        @Override // com.google.common.collect.Maps.l, java.util.AbstractMap, java.util.Map
        public void clear() {
            this.a.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@CheckForNull Object r2) {
            return this.a.containsKey(r2);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @CheckForNull
        public V2 get(@CheckForNull Object r3) {
            V1 r0 = this.a.get(r3);
            if (r0 != null) goto L10;
            if (this.a.containsKey(r3) == true) goto L10;
            return null;
        L10:
            return this.b.a(r3, (Object) l0.a(r0));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<K> keySet() {
            return this.a.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        @CheckForNull
        public V2 remove(@CheckForNull Object r3) {
            if (this.a.containsKey(r3) == true) goto L7;
            return null;
        L7:
            return this.b.a(r3, (Object) l0.a(this.a.remove(r3)));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.a.size();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection<V2> values() {
            return new t(this);
        }
    }

    static class q<K, V1, V2> extends p<K, V1, V2> implements SortedMap<K, V2> {
        q(SortedMap<K, V1> r1, k<? super K, ? super V1, V2> r2) {
            super(r1, r2);
        }

        @Override // java.util.SortedMap
        @CheckForNull
        public Comparator<? super K> comparator() {
            return d().comparator();
        }

        protected SortedMap<K, V1> d() {
            return (SortedMap) this.a;
        }

        @Override // java.util.SortedMap
        @ParametricNullness
        public K firstKey() {
            return d().firstKey();
        }

        @Override // java.util.SortedMap
        public SortedMap<K, V2> headMap(@ParametricNullness K r2) {
            return Maps.B(d().headMap(r2), this.b);
        }

        @Override // java.util.SortedMap
        @ParametricNullness
        public K lastKey() {
            return d().lastKey();
        }

        @Override // java.util.SortedMap
        public SortedMap<K, V2> subMap(@ParametricNullness K r2, @ParametricNullness K r3) {
            return Maps.B(d().subMap(r2, r3), this.b);
        }

        @Override // java.util.SortedMap
        public SortedMap<K, V2> tailMap(@ParametricNullness K r2) {
            return Maps.B(d().tailMap(r2), this.b);
        }
    }

    static class r<K, V> extends com.google.common.collect.s<Map.Entry<K, V>> {
        private final Collection<Map.Entry<K, V>> a;

        r(Collection<Map.Entry<K, V>> r1) {
            this.a = r1;
        }

        @Override // com.google.common.collect.s, com.google.common.collect.z
        protected /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.s, com.google.common.collect.z
        protected Collection<Map.Entry<K, V>> delegate() {
            return this.a;
        }

        @Override // com.google.common.collect.s, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return Maps.G(this.a.iterator());
        }

        @Override // com.google.common.collect.s, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return standardToArray();
        }

        @Override // com.google.common.collect.s, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] r1) {
            return (T[]) standardToArray(r1);
        }
    }

    static class s<K, V> extends r<K, V> implements Set<Map.Entry<K, V>> {
        s(Set<Map.Entry<K, V>> r1) {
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

    static class t<K, V> extends AbstractCollection<V> {

        @Weak
        final Map<K, V> a;

        t(Map<K, V> r1) {
            this.a = (Map) com.google.common.base.o.p(r1);
        }

        final Map<K, V> a() {
            return this.a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(@CheckForNull Object r2) {
            return a().containsValue(r2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return a().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return Maps.L(a().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(@CheckForNull Object r4) {
            return super.remove(r4);
        L4:
            Iterator<Map.Entry<K, V>> r0 = a().entrySet().iterator();
        L6:
            if (r0.hasNext() == false) goto L11;
            Map.Entry<K, V> r1 = r0.next();
            if (com.google.common.base.l.a(r4, r1.getValue()) == false) goto L6;
            a().remove(r1.getKey());
            return true;
        L11:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> r5) {
            return super.removeAll((Collection) com.google.common.base.o.p(r5));
        L4:
            HashSet r0 = Sets.c();
            Iterator<Map.Entry<K, V>> r1 = a().entrySet().iterator();
        L6:
            if (r1.hasNext() == false) goto L11;
            Map.Entry<K, V> r2 = r1.next();
            if (r5.contains(r2.getValue()) == false) goto L6;
            r0.add(r2.getKey());
            goto L6
        L11:
            return a().keySet().removeAll(r0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> r5) {
            return super.retainAll((Collection) com.google.common.base.o.p(r5));
        L4:
            HashSet r0 = Sets.c();
            Iterator<Map.Entry<K, V>> r1 = a().entrySet().iterator();
        L6:
            if (r1.hasNext() == false) goto L11;
            Map.Entry<K, V> r2 = r1.next();
            if (r5.contains(r2.getValue()) == false) goto L6;
            r0.add(r2.getKey());
            goto L6
        L11:
            return a().keySet().retainAll(r0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return a().size();
        }
    }

    @GwtCompatible
    static abstract class u<K, V> extends AbstractMap<K, V> {

        @CheckForNull
        private transient Set<Map.Entry<K, V>> a;

        @CheckForNull
        private transient Set<K> b;

        @CheckForNull
        private transient Collection<V> c;

        u() {
        }

        abstract Set<Map.Entry<K, V>> a();

        Set<K> d() {
            return new m(this);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            Set<Map.Entry<K, V>> r0 = this.a;
            if (r0 != null) goto L6;
            Set<Map.Entry<K, V>> r1 = a();
            this.a = r1;
            return r1;
        L6:
            return r0;
        }

        Collection<V> f() {
            return new t(this);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<K> keySet() {
            Set<K> r0 = this.b;
            if (r0 != null) goto L6;
            Set<K> r1 = d();
            this.b = r1;
            return r1;
        L6:
            return r0;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection<V> values() {
            Collection<V> r0 = this.c;
            if (r0 != null) goto L6;
            Collection<V> r1 = f();
            this.c = r1;
            return r1;
        L6:
            return r0;
        }
    }

    public static <K, V1, V2> Map<K, V2> A(Map<K, V1> r1, k<? super K, ? super V1, V2> r2) {
        return new p(r1, r2);
    }

    public static <K, V1, V2> SortedMap<K, V2> B(SortedMap<K, V1> r1, k<? super K, ? super V1, V2> r2) {
        return new q(r1, r2);
    }

    static <V2, K, V1> Map.Entry<K, V2> C(k<? super K, ? super V1, V2> r1, Map.Entry<K, V1> r2) {
        com.google.common.base.o.p(r1);
        com.google.common.base.o.p(r2);
        return new a(r2, r1);
    }

    public static <K, V1, V2> Map<K, V2> D(Map<K, V1> r0, com.google.common.base.g<? super V1, V2> r1) {
        return A(r0, c(r1));
    }

    public static <K, V1, V2> SortedMap<K, V2> E(SortedMap<K, V1> r0, com.google.common.base.g<? super V1, V2> r1) {
        return B(r0, c(r1));
    }

    static <K, V> Map.Entry<K, V> F(Map.Entry<? extends K, ? extends V> r1) {
        com.google.common.base.o.p(r1);
        return new f(r1);
    }

    static <K, V> h1<Map.Entry<K, V>> G(Iterator<Map.Entry<K, V>> r1) {
        return new g(r1);
    }

    static <K, V> Set<Map.Entry<K, V>> H(Set<Map.Entry<K, V>> r1) {
        return new s(Collections.unmodifiableSet(r1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @GwtIncompatible
    public static <K, V> NavigableMap<K, V> I(NavigableMap<K, ? extends V> r1) {
        com.google.common.base.o.p(r1);
        if ((r1 instanceof UnmodifiableNavigableMap) == false) goto L6;
        return r1;
    L6:
        return new UnmodifiableNavigableMap(r1);
    }

    @CheckForNull
    private static <K, V> Map.Entry<K, V> J(@CheckForNull Map.Entry<K, ? extends V> r0) {
        if (r0 != null) goto L5;
        return null;
    L5:
        return F(r0);
    }

    static <V> com.google.common.base.g<Map.Entry<?, V>, V> K() {
        return EntryFunction.VALUE;
    }

    static <K, V> Iterator<V> L(Iterator<Map.Entry<K, V>> r1) {
        return new d(r1);
    }

    @CheckForNull
    static <V> V M(@CheckForNull Map.Entry<?, V> r0) {
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.getValue();
    }

    static <V> com.google.common.base.p<Map.Entry<?, V>> N(com.google.common.base.p<? super V> r1) {
        return Predicates.c(r1, K());
    }

    static /* synthetic */ Map.Entry a(Map.Entry r0) {
        return J(r0);
    }

    static <K, V1, V2> com.google.common.base.g<Map.Entry<K, V1>, Map.Entry<K, V2>> b(k<? super K, ? super V1, V2> r1) {
        com.google.common.base.o.p(r1);
        return new b(r1);
    }

    static <K, V1, V2> k<K, V1, V2> c(com.google.common.base.g<? super V1, V2> r1) {
        com.google.common.base.o.p(r1);
        return new h(r1);
    }

    static <K, V> Iterator<Map.Entry<K, V>> d(Set<K> r1, com.google.common.base.g<? super K, V> r2) {
        return new e(r1.iterator(), r2);
    }

    static int e(int r1) {
        if (r1 >= 3) goto L7;
        com.google.common.collect.m.b(r1, "expectedSize");
        return r1 + 1;
    L7:
        if (r1 < 1073741824) goto L9;
        return Integer.MAX_VALUE;
    L9:
        return (int) ((r1 / 0.75f) + 1.0f);
    }

    static <K, V> boolean f(Collection<Map.Entry<K, V>> r1, @CheckForNull Object r2) {
        if ((r2 instanceof Map.Entry) == true) goto L7;
        return false;
    L7:
        return r1.contains(F((Map.Entry) r2));
    }

    static boolean g(Map<?, ?> r0, @CheckForNull Object r1) {
        return Iterators.f(m(r0.entrySet().iterator()), r1);
    }

    static boolean h(Map<?, ?> r0, @CheckForNull Object r1) {
        return Iterators.f(L(r0.entrySet().iterator()), r1);
    }

    static boolean i(Map<?, ?> r1, @CheckForNull Object r2) {
        if (r1 != r2) goto L6;
        return true;
    L6:
        if ((r2 instanceof Map) == true) goto L8;
        return false;
    L8:
        return r1.entrySet().equals(((Map) r2).entrySet());
    }

    @GwtCompatible
    public static <K, V> Map.Entry<K, V> j(@ParametricNullness K r1, @ParametricNullness V r2) {
        return new ImmutableEntry(r1, r2);
    }

    static <E> ImmutableMap<E, Integer> k(Collection<E> r4) {
        ImmutableMap.b r0 = new ImmutableMap.b(r4.size());
        Iterator<E> r5 = r4.iterator();
        int r1 = 0;
    L4:
        if (r5.hasNext() == false) goto L7;
        int r3 = r1 + 1;
        r0.g(r5.next(), Integer.valueOf(r1));
        r1 = r3;
        goto L4
    L7:
        return r0.d();
    }

    static <K> com.google.common.base.g<Map.Entry<K, ?>, K> l() {
        return EntryFunction.KEY;
    }

    static <K, V> Iterator<K> m(Iterator<Map.Entry<K, V>> r1) {
        return new c(r1);
    }

    @CheckForNull
    static <K> K n(@CheckForNull Map.Entry<K, ?> r0) {
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.getKey();
    }

    static <K> com.google.common.base.p<Map.Entry<K, ?>> o(com.google.common.base.p<? super K> r1) {
        return Predicates.c(r1, l());
    }

    public static <K, V> HashMap<K, V> p() {
        return new HashMap();
    }

    public static <K, V> HashMap<K, V> q(int r1) {
        return new HashMap(e(r1));
    }

    public static <K, V> IdentityHashMap<K, V> r() {
        return new IdentityHashMap();
    }

    public static <K, V> LinkedHashMap<K, V> s() {
        return new LinkedHashMap();
    }

    public static <K, V> LinkedHashMap<K, V> t(int r1) {
        return new LinkedHashMap(e(r1));
    }

    static <K, V> void u(Map<K, V> r2, Map<? extends K, ? extends V> r3) {
        Iterator<Map.Entry<? extends K, ? extends V>> r4 = r3.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        Map.Entry<? extends K, ? extends V> r0 = r4.next();
        r2.put(r0.getKey(), r0.getValue());
        goto L4
    }

    static <K, V> boolean v(Collection<Map.Entry<K, V>> r1, @CheckForNull Object r2) {
        if ((r2 instanceof Map.Entry) == true) goto L7;
        return false;
    L7:
        return r1.remove(F((Map.Entry) r2));
    }

    static boolean w(Map<?, ?> r0, @CheckForNull Object r1) {
        com.google.common.base.o.p(r0);
        return r0.containsKey(r1);
    L5:
        return false;
    }

    @CheckForNull
    static <V> V x(Map<?, V> r0, @CheckForNull Object r1) {
        com.google.common.base.o.p(r0);
        return r0.get(r1);
    L5:
        return null;
    }

    @CheckForNull
    static <V> V y(Map<?, V> r0, @CheckForNull Object r1) {
        com.google.common.base.o.p(r0);
        return r0.remove(r1);
    L5:
        return null;
    }

    static String z(Map<?, ?> r4) {
        StringBuilder r0 = com.google.common.collect.n.b(r4.size());
        r0.append('{');
        Iterator<Map.Entry<?, ?>> r5 = r4.entrySet().iterator();
        boolean r1 = true;
    L4:
        if (r5.hasNext() == false) goto L9;
        Map.Entry<?, ?> r2 = r5.next();
        if (r1 == true) goto L8;
        r0.append(", ");
    L8:
        r1 = false;
        r0.append(r2.getKey());
        r0.append('=');
        r0.append(r2.getValue());
        goto L4
    L9:
        r0.append('}');
        return r0.toString();
    }
}
