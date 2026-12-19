package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotCall;
import com.google.errorprone.annotations.DoNotMock;
import com.google.errorprone.annotations.concurrent.LazyInit;
import com.google.j2objc.annotations.RetainedWith;
import com.huawei.hms.framework.common.ContainerUtils;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@DoNotMock
@ElementTypesAreNonnullByDefault
public abstract class ImmutableMap<K, V> implements Map<K, V>, Serializable {
    static final Map.Entry<?, ?>[] EMPTY_ENTRY_ARRAY = null;

    @RetainedWith
    @CheckForNull
    @LazyInit
    private transient ImmutableSet<Map.Entry<K, V>> entrySet;

    @RetainedWith
    @CheckForNull
    @LazyInit
    private transient ImmutableSet<K> keySet;

    @CheckForNull
    @LazyInit
    private transient ImmutableSetMultimap<K, V> multimapView;

    @RetainedWith
    @CheckForNull
    @LazyInit
    private transient ImmutableCollection<V> values;

    static abstract class IteratorBasedImmutableMap<K, V> extends ImmutableMap<K, V> {
        IteratorBasedImmutableMap() {
        }

        @Override // com.google.common.collect.ImmutableMap
        ImmutableSet<Map.Entry<K, V>> createEntrySet() {
            return new C1EntrySetImpl(this);
        }

        @Override // com.google.common.collect.ImmutableMap
        ImmutableSet<K> createKeySet() {
            return new ImmutableMapKeySet(this);
        }

        @Override // com.google.common.collect.ImmutableMap
        ImmutableCollection<V> createValues() {
            return new ImmutableMapValues(this);
        }

        abstract h1<Map.Entry<K, V>> entryIterator();

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public /* bridge */ /* synthetic */ Set entrySet() {
            return super.entrySet();
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public /* bridge */ /* synthetic */ Set keySet() {
            return super.keySet();
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public /* bridge */ /* synthetic */ Collection values() {
            return super.values();
        }
    }

    private final class MapViewOfValuesAsSingletonSets extends IteratorBasedImmutableMap<K, ImmutableSet<V>> {
        final /* synthetic */ ImmutableMap this$0;

        class a extends h1<Map.Entry<K, ImmutableSet<V>>> {
            final /* synthetic */ Iterator a;

            /* JADX INFO: renamed from: com.google.common.collect.ImmutableMap$MapViewOfValuesAsSingletonSets$a$a, reason: collision with other inner class name */
            class C0365a extends com.google.common.collect.b<K, ImmutableSet<V>> {
                final /* synthetic */ Map.Entry a;

                C0365a(a r1, Map.Entry r2) {
                    this.a = r2;
                }

                public ImmutableSet<V> a() {
                    return ImmutableSet.of(this.a.getValue());
                }

                @Override // com.google.common.collect.b, java.util.Map.Entry
                public K getKey() {
                    return (K) this.a.getKey();
                }

                @Override // com.google.common.collect.b, java.util.Map.Entry
                public /* bridge */ /* synthetic */ Object getValue() {
                    return a();
                }
            }

            a(MapViewOfValuesAsSingletonSets r1, Iterator r2) {
                this.a = r2;
            }

            public Map.Entry<K, ImmutableSet<V>> a() {
                return new C0365a(this, (Map.Entry) this.a.next());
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

        private MapViewOfValuesAsSingletonSets(ImmutableMap r1) {
            this.this$0 = r1;
        }

        /* synthetic */ MapViewOfValuesAsSingletonSets(ImmutableMap r1, a r2) {
            this(r1);
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public boolean containsKey(@CheckForNull Object r2) {
            return this.this$0.containsKey(r2);
        }

        @Override // com.google.common.collect.ImmutableMap.IteratorBasedImmutableMap, com.google.common.collect.ImmutableMap
        ImmutableSet<K> createKeySet() {
            return this.this$0.keySet();
        }

        @Override // com.google.common.collect.ImmutableMap.IteratorBasedImmutableMap
        h1<Map.Entry<K, ImmutableSet<V>>> entryIterator() {
            return new a(this, this.this$0.entrySet().iterator());
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        @CheckForNull
        public ImmutableSet<V> get(@CheckForNull Object r2) {
            Object r3 = this.this$0.get(r2);
            if (r3 != null) goto L6;
            return null;
        L6:
            return ImmutableSet.of(r3);
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        @CheckForNull
        public /* bridge */ /* synthetic */ Object get(@CheckForNull Object r1) {
            return get(r1);
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public int hashCode() {
            return this.this$0.hashCode();
        }

        @Override // com.google.common.collect.ImmutableMap
        boolean isHashCodeFast() {
            return this.this$0.isHashCodeFast();
        }

        @Override // com.google.common.collect.ImmutableMap
        boolean isPartialView() {
            return this.this$0.isPartialView();
        }

        @Override // java.util.Map
        public int size() {
            return this.this$0.size();
        }
    }

    static class SerializedForm<K, V> implements Serializable {
        private static final long serialVersionUID = 0;
        private final Object keys;
        private final Object values;

        SerializedForm(ImmutableMap<K, V> r6) {
            Object[] r0 = new Object[r6.size()];
            Object[] r1 = new Object[r6.size()];
            h1<Map.Entry<K, V>> r7 = r6.entrySet().iterator();
            int r2 = 0;
        L4:
            if (r7.hasNext() == false) goto L6;
            Map.Entry<K, V> r3 = r7.next();
            r0[r2] = r3.getKey();
            r1[r2] = r3.getValue();
            r2 = r2 + 1;
            goto L4
        L6:
            this.keys = r0;
            this.values = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        final Object legacyReadResolve() {
            Object[] r0 = (Object[]) this.keys;
            Object[] r1 = (Object[]) this.values;
            b<K, V> r2 = makeBuilder(r0.length);
            int r3 = 0;
        L4:
            if (r3 >= r0.length) goto L7;
            r2.g(r0[r3], r1[r3]);
            r3 = r3 + 1;
            goto L4
        L7:
            return r2.d();
        }

        b<K, V> makeBuilder(int r2) {
            return new b(r2);
        }

        final Object readResolve() {
            Object r0 = this.keys;
            if ((r0 instanceof ImmutableSet) == false) goto L5;
            ImmutableSet r1 = (ImmutableSet) r0;
            ImmutableCollection r2 = (ImmutableCollection) this.values;
            b<K, V> r3 = makeBuilder(r1.size());
            h1 r4 = r1.iterator();
            h1 r5 = r2.iterator();
        L8:
            if (r4.hasNext() == false) goto L11;
            r3.g(r4.next(), r5.next());
            goto L8
        L11:
            return r3.d();
        L5:
            return legacyReadResolve();
        }
    }

    class a extends h1<K> {
        final /* synthetic */ h1 a;

        a(ImmutableMap r1, h1 r2) {
            this.a = r2;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public K next() {
            return (K) ((Map.Entry) this.a.next()).getKey();
        }
    }

    @DoNotMock
    public static class b<K, V> {

        @CheckForNull
        Comparator<? super V> a;
        Object[] b;
        int c;
        boolean d;
        a e;

        static final class a {
            private final Object a;
            private final Object b;
            private final Object c;

            a(Object r1, Object r2, Object r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            IllegalArgumentException a() {
                String r1 = String.valueOf(this.a);
                String r2 = String.valueOf(this.b);
                String r3 = String.valueOf(this.a);
                String r4 = String.valueOf(this.c);
                StringBuilder r6 = new StringBuilder((((r1.length() + 39) + r2.length()) + r3.length()) + r4.length());
                r6.append("Multiple entries with same key: ");
                r6.append(r1);
                r6.append(ContainerUtils.KEY_VALUE_DELIMITER);
                r6.append(r2);
                r6.append(" and ");
                r6.append(r3);
                r6.append(ContainerUtils.KEY_VALUE_DELIMITER);
                r6.append(r4);
                return new IllegalArgumentException(r6.toString());
            }
        }

        public b() {
            this(4);
        }

        b(int r1) {
            this.b = new Object[r1 * 2];
        }

        private ImmutableMap<K, V> b(boolean r6) {
            if (r6 == false) goto L8;
            a r0 = this.e;
            if (r0 == null) goto L8;
            throw r0.a();
        L8:
            int r1 = this.c;
            if (this.a != null) goto L12;
            Object[] r2 = this.b;
        L20:
            this.d = true;
            RegularImmutableMap r3 = RegularImmutableMap.create(r1, r2, this);
            if (r6 == false) goto L27;
            a r7 = this.e;
            if (r7 == null) goto L27;
            throw r7.a();
        L27:
            return r3;
        L12:
            if (this.d == false) goto L14;
            this.b = Arrays.copyOf(this.b, r1 * 2);
        L14:
            r2 = this.b;
            if (r6 == true) goto L19;
            r2 = f(r2, this.c);
            if (r2.length >= this.b.length) goto L19;
            r1 = r2.length >>> 1;
        L19:
            k(r2, r1, this.a);
            goto L20
        }

        private void e(int r3) {
            int r4 = r3 * 2;
            Object[] r0 = this.b;
            if (r4 <= r0.length) goto L6;
            this.b = Arrays.copyOf(r0, ImmutableCollection.b.e(r0.length, r4));
            this.d = false;
            return;
        }

        private Object[] f(Object[] r7, int r8) {
            HashSet r0 = new HashSet();
            BitSet r1 = new BitSet();
            int r2 = r8 - 1;
        L3:
            if (r2 < 0) goto L9;
            Object r3 = r7[r2 * 2];
            Objects.requireNonNull(r3);
            if (r0.add(r3) == true) goto L7;
            r1.set(r2);
        L7:
            r2 = r2 - 1;
            goto L3
        L9:
            if (r1.isEmpty() == false) goto L11;
            return r7;
        L11:
            Object[] r4 = new Object[(r8 - r1.cardinality()) * 2];
            int r5 = 0;
            int r6 = 0;
        L13:
            if (r5 >= (r8 * 2)) goto L18;
            if (r1.get(r5 >>> 1) == true) goto L16;
            int r9 = r6 + 1;
            int r10 = r5 + 1;
            Object r11 = r7[r5];
            Objects.requireNonNull(r11);
            r4[r6] = r11;
            r6 = r9 + 1;
            r5 = r10 + 1;
            Object r12 = r7[r10];
            Objects.requireNonNull(r12);
            r4[r9] = r12;
            goto L13
        L16:
            r5 = r5 + 2;
            goto L13
        L18:
            return r4;
        }

        static <V> void k(Object[] r6, int r7, Comparator<? super V> r8) {
            Map.Entry[] r0 = new Map.Entry[r7];
            int r1 = 0;
            int r2 = 0;
        L3:
            if (r2 >= r7) goto L5;
            int r3 = r2 * 2;
            Object r4 = r6[r3];
            Objects.requireNonNull(r4);
            Object r5 = r6[r3 + 1];
            Objects.requireNonNull(r5);
            r0[r2] = new AbstractMap.SimpleImmutableEntry(r4, r5);
            r2 = r2 + 1;
            goto L3
        L5:
            Arrays.sort(r0, 0, r7, Ordering.from(r8).onResultOf(Maps.K()));
        L6:
            if (r1 >= r7) goto L8;
            int r9 = r1 * 2;
            r6[r9] = r0[r1].getKey();
            r6[r9 + 1] = r0[r1].getValue();
            r1 = r1 + 1;
            goto L6
        }

        public ImmutableMap<K, V> a() {
            return d();
        }

        public ImmutableMap<K, V> c() {
            return b(false);
        }

        public ImmutableMap<K, V> d() {
            return b(true);
        }

        @CanIgnoreReturnValue
        public b<K, V> g(K r4, V r5) {
            e(this.c + 1);
            m.a(r4, r5);
            Object[] r0 = this.b;
            int r1 = this.c;
            r0[r1 * 2] = r4;
            r0[(r1 * 2) + 1] = r5;
            this.c = r1 + 1;
            return this;
        }

        @CanIgnoreReturnValue
        public b<K, V> h(Map.Entry<? extends K, ? extends V> r2) {
            return g(r2.getKey(), r2.getValue());
        }

        @CanIgnoreReturnValue
        @Beta
        public b<K, V> i(Iterable<? extends Map.Entry<? extends K, ? extends V>> r3) {
            if ((r3 instanceof Collection) == false) goto L5;
            e(this.c + ((Collection) r3).size());
        L5:
            Iterator<? extends Map.Entry<? extends K, ? extends V>> r4 = r3.iterator();
        L7:
            if (r4.hasNext() == false) goto L9;
            h(r4.next());
            goto L7
        L9:
            return this;
        }

        @CanIgnoreReturnValue
        public b<K, V> j(Map<? extends K, ? extends V> r1) {
            return i(r1.entrySet());
        }
    }

    static {
        EMPTY_ENTRY_ARRAY = new Map.Entry[0];
    }

    ImmutableMap() {
    }

    public static <K, V> b<K, V> builder() {
        return new b();
    }

    @Beta
    public static <K, V> b<K, V> builderWithExpectedSize(int r1) {
        m.b(r1, "expectedSize");
        return new b(r1);
    }

    static void checkNoConflict(boolean r0, String r1, Object r2, Object r3) {
        if (r0 == false) goto L5;
        return;
    L5:
        throw conflictException(r1, r2, r3);
    }

    static IllegalArgumentException conflictException(String r3, Object r4, Object r5) {
        String r6 = String.valueOf(r4);
        String r7 = String.valueOf(r5);
        StringBuilder r2 = new StringBuilder(((String.valueOf(r3).length() + 34) + r6.length()) + r7.length());
        r2.append("Multiple entries with same ");
        r2.append(r3);
        r2.append(": ");
        r2.append(r6);
        r2.append(" and ");
        r2.append(r7);
        return new IllegalArgumentException(r2.toString());
    }

    @Beta
    public static <K, V> ImmutableMap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> r2) {
        if ((r2 instanceof Collection) == false) goto L5;
        int r0 = ((Collection) r2).size();
    L6:
        b r1 = new b(r0);
        r1.i(r2);
        return r1.a();
    L5:
        r0 = 4;
        goto L6
    }

    public static <K, V> ImmutableMap<K, V> copyOf(Map<? extends K, ? extends V> r2) {
        if ((r2 instanceof ImmutableMap) == false) goto L10;
        if ((r2 instanceof SortedMap) == true) goto L10;
        ImmutableMap<K, V> r0 = (ImmutableMap) r2;
        if (r0.isPartialView() == true) goto L10;
        return r0;
    L10:
        return copyOf(r2.entrySet());
    }

    static <K, V> Map.Entry<K, V> entryOf(K r1, V r2) {
        m.a(r1, r2);
        return new AbstractMap.SimpleImmutableEntry(r1, r2);
    }

    public static <K, V> ImmutableMap<K, V> of() {
        return (ImmutableMap<K, V>) RegularImmutableMap.EMPTY;
    }

    public static <K, V> ImmutableMap<K, V> of(K r2, V r3) {
        m.a(r2, r3);
        return RegularImmutableMap.create(1, new Object[]{r2, r3});
    }

    public static <K, V> ImmutableMap<K, V> of(K r2, V r3, K r4, V r5) {
        m.a(r2, r3);
        m.a(r4, r5);
        return RegularImmutableMap.create(2, new Object[]{r2, r3, r4, r5});
    }

    public static <K, V> ImmutableMap<K, V> of(K r2, V r3, K r4, V r5, K r6, V r7) {
        m.a(r2, r3);
        m.a(r4, r5);
        m.a(r6, r7);
        return RegularImmutableMap.create(3, new Object[]{r2, r3, r4, r5, r6, r7});
    }

    public static <K, V> ImmutableMap<K, V> of(K r2, V r3, K r4, V r5, K r6, V r7, K r8, V r9) {
        m.a(r2, r3);
        m.a(r4, r5);
        m.a(r6, r7);
        m.a(r8, r9);
        return RegularImmutableMap.create(4, new Object[]{r2, r3, r4, r5, r6, r7, r8, r9});
    }

    public static <K, V> ImmutableMap<K, V> of(K r2, V r3, K r4, V r5, K r6, V r7, K r8, V r9, K r10, V r11) {
        m.a(r2, r3);
        m.a(r4, r5);
        m.a(r6, r7);
        m.a(r8, r9);
        m.a(r10, r11);
        return RegularImmutableMap.create(5, new Object[]{r2, r3, r4, r5, r6, r7, r8, r9, r10, r11});
    }

    public static <K, V> ImmutableMap<K, V> of(K r2, V r3, K r4, V r5, K r6, V r7, K r8, V r9, K r10, V r11, K r12, V r13) {
        m.a(r2, r3);
        m.a(r4, r5);
        m.a(r6, r7);
        m.a(r8, r9);
        m.a(r10, r11);
        m.a(r12, r13);
        return RegularImmutableMap.create(6, new Object[]{r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13});
    }

    public static <K, V> ImmutableMap<K, V> of(K r2, V r3, K r4, V r5, K r6, V r7, K r8, V r9, K r10, V r11, K r12, V r13, K r14, V r15) {
        m.a(r2, r3);
        m.a(r4, r5);
        m.a(r6, r7);
        m.a(r8, r9);
        m.a(r10, r11);
        m.a(r12, r13);
        m.a(r14, r15);
        return RegularImmutableMap.create(7, new Object[]{r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15});
    }

    public static <K, V> ImmutableMap<K, V> of(K r3, V r4, K r5, V r6, K r7, V r8, K r9, V r10, K r11, V r12, K r13, V r14, K r15, V r16, K r17, V r18) {
        m.a(r3, r4);
        m.a(r5, r6);
        m.a(r7, r8);
        m.a(r9, r10);
        m.a(r11, r12);
        m.a(r13, r14);
        m.a(r15, r16);
        m.a(r17, r18);
        return RegularImmutableMap.create(8, new Object[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18});
    }

    public static <K, V> ImmutableMap<K, V> of(K r3, V r4, K r5, V r6, K r7, V r8, K r9, V r10, K r11, V r12, K r13, V r14, K r15, V r16, K r17, V r18, K r19, V r20) {
        m.a(r3, r4);
        m.a(r5, r6);
        m.a(r7, r8);
        m.a(r9, r10);
        m.a(r11, r12);
        m.a(r13, r14);
        m.a(r15, r16);
        m.a(r17, r18);
        m.a(r19, r20);
        return RegularImmutableMap.create(9, new Object[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20});
    }

    public static <K, V> ImmutableMap<K, V> of(K r3, V r4, K r5, V r6, K r7, V r8, K r9, V r10, K r11, V r12, K r13, V r14, K r15, V r16, K r17, V r18, K r19, V r20, K r21, V r22) {
        m.a(r3, r4);
        m.a(r5, r6);
        m.a(r7, r8);
        m.a(r9, r10);
        m.a(r11, r12);
        m.a(r13, r14);
        m.a(r15, r16);
        m.a(r17, r18);
        m.a(r19, r20);
        m.a(r21, r22);
        return RegularImmutableMap.create(10, new Object[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22});
    }

    @SafeVarargs
    public static <K, V> ImmutableMap<K, V> ofEntries(Map.Entry<? extends K, ? extends V>... r0) {
        return copyOf(Arrays.asList(r0));
    }

    public ImmutableSetMultimap<K, V> asMultimap() {
        if (isEmpty() == true) goto L5;
        ImmutableSetMultimap<K, V> r0 = this.multimapView;
        if (r0 != null) goto L10;
        ImmutableSetMultimap<K, V> r1 = new ImmutableSetMultimap(new MapViewOfValuesAsSingletonSets(this, null), size(), null);
        this.multimapView = r1;
        return r1;
    L10:
        return r0;
    L5:
        return ImmutableSetMultimap.of();
    }

    @Override // java.util.Map
    @DoNotCall
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(@CheckForNull Object r1) {
        if (get(r1) == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.Map
    public boolean containsValue(@CheckForNull Object r2) {
        return values().contains(r2);
    }

    abstract ImmutableSet<Map.Entry<K, V>> createEntrySet();

    abstract ImmutableSet<K> createKeySet();

    abstract ImmutableCollection<V> createValues();

    @Override // java.util.Map
    public ImmutableSet<Map.Entry<K, V>> entrySet() {
        ImmutableSet<Map.Entry<K, V>> r0 = this.entrySet;
        if (r0 != null) goto L6;
        ImmutableSet<Map.Entry<K, V>> r1 = createEntrySet();
        this.entrySet = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Set entrySet() {
        return entrySet();
    }

    @Override // java.util.Map
    public boolean equals(@CheckForNull Object r1) {
        return Maps.i(this, r1);
    }

    @Override // java.util.Map
    @CheckForNull
    public abstract V get(@CheckForNull Object r1);

    @Override // java.util.Map
    @CheckForNull
    public final V getOrDefault(@CheckForNull Object r1, @CheckForNull V r2) {
        V r3 = get(r1);
        if (r3 == null) goto L5;
        return r3;
    L5:
        return r2;
    }

    @Override // java.util.Map
    public int hashCode() {
        return Sets.b(entrySet());
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        if (size() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    boolean isHashCodeFast() {
        return false;
    }

    abstract boolean isPartialView();

    h1<K> keyIterator() {
        return new a(this, entrySet().iterator());
    }

    @Override // java.util.Map
    public ImmutableSet<K> keySet() {
        ImmutableSet<K> r0 = this.keySet;
        if (r0 != null) goto L6;
        ImmutableSet<K> r1 = createKeySet();
        this.keySet = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Set keySet() {
        return keySet();
    }

    @Override // java.util.Map
    @CheckForNull
    @DoNotCall
    @Deprecated
    @CanIgnoreReturnValue
    public final V put(K r1, V r2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @DoNotCall
    @Deprecated
    public final void putAll(Map<? extends K, ? extends V> r1) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @CanIgnoreReturnValue
    @CheckForNull
    @Deprecated
    public final V remove(@CheckForNull Object r1) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return Maps.z(this);
    }

    @Override // java.util.Map
    public ImmutableCollection<V> values() {
        ImmutableCollection<V> r0 = this.values;
        if (r0 != null) goto L6;
        ImmutableCollection<V> r1 = createValues();
        this.values = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Collection values() {
        return values();
    }

    Object writeReplace() {
        return new SerializedForm(this);
    }
}
