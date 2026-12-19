package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotCall;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class ImmutableSortedMap<K, V> extends ImmutableSortedMapFauxverideShim<K, V> implements NavigableMap<K, V> {
    private static final ImmutableSortedMap<Comparable, Object> NATURAL_EMPTY_MAP = null;
    private static final Comparator<Comparable> NATURAL_ORDER = null;
    private static final long serialVersionUID = 0;

    @CheckForNull
    private transient ImmutableSortedMap<K, V> descendingMap;
    private final transient RegularImmutableSortedSet<K> keySet;
    private final transient ImmutableList<V> valueList;

    private static class SerializedForm<K, V> extends ImmutableMap.SerializedForm<K, V> {
        private static final long serialVersionUID = 0;
        private final Comparator<? super K> comparator;

        SerializedForm(ImmutableSortedMap<K, V> r1) {
            super(r1);
            this.comparator = r1.comparator();
        }

        @Override // com.google.common.collect.ImmutableMap.SerializedForm
        /* bridge */ /* synthetic */ ImmutableMap.b makeBuilder(int r1) {
            return makeBuilder(r1);
        }

        @Override // com.google.common.collect.ImmutableMap.SerializedForm
        b<K, V> makeBuilder(int r2) {
            return new b(this.comparator);
        }
    }

    class a implements Comparator<Map.Entry<K, V>> {
        final /* synthetic */ Comparator a;

        a(Comparator r1) {
            this.a = r1;
        }

        public int a(@CheckForNull Map.Entry<K, V> r2, @CheckForNull Map.Entry<K, V> r3) {
            Objects.requireNonNull(r2);
            Objects.requireNonNull(r3);
            return this.a.compare(r2.getKey(), r3.getKey());
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(@CheckForNull Object r1, @CheckForNull Object r2) {
            return a((Map.Entry) r1, (Map.Entry) r2);
        }
    }

    public static class b<K, V> extends ImmutableMap.b<K, V> {
        private transient Object[] f;
        private transient Object[] g;
        private final Comparator<? super K> h;

        public b(Comparator<? super K> r2) {
            this(r2, 4);
        }

        private b(Comparator<? super K> r1, int r2) {
            this.h = (Comparator) com.google.common.base.o.p(r1);
            this.f = new Object[r2];
            this.g = new Object[r2];
        }

        private void e(int r3) {
            Object[] r0 = this.f;
            if (r3 <= r0.length) goto L6;
            int r4 = ImmutableCollection.b.e(r0.length, r3);
            this.f = Arrays.copyOf(this.f, r4);
            this.g = Arrays.copyOf(this.g, r4);
            return;
        }

        @Override // com.google.common.collect.ImmutableMap.b
        public /* bridge */ /* synthetic */ ImmutableMap a() {
            return l();
        }

        @Override // com.google.common.collect.ImmutableMap.b
        @DoNotCall
        @Deprecated
        public /* bridge */ /* synthetic */ ImmutableMap c() {
            return m();
        }

        @Override // com.google.common.collect.ImmutableMap.b
        public /* bridge */ /* synthetic */ ImmutableMap d() {
            return n();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableMap.b
        @CanIgnoreReturnValue
        public /* bridge */ /* synthetic */ ImmutableMap.b g(Object r1, Object r2) {
            return o(r1, r2);
        }

        @Override // com.google.common.collect.ImmutableMap.b
        @CanIgnoreReturnValue
        public /* bridge */ /* synthetic */ ImmutableMap.b h(Map.Entry r1) {
            return p(r1);
        }

        @Override // com.google.common.collect.ImmutableMap.b
        @CanIgnoreReturnValue
        @Beta
        public /* bridge */ /* synthetic */ ImmutableMap.b i(Iterable r1) {
            return q(r1);
        }

        @Override // com.google.common.collect.ImmutableMap.b
        @CanIgnoreReturnValue
        public /* bridge */ /* synthetic */ ImmutableMap.b j(Map r1) {
            return r(r1);
        }

        public ImmutableSortedMap<K, V> l() {
            return n();
        }

        @DoNotCall
        @Deprecated
        public final ImmutableSortedMap<K, V> m() {
            throw new UnsupportedOperationException("ImmutableSortedMap.Builder does not yet implement buildKeepingLast()");
        }

        public ImmutableSortedMap<K, V> n() {
            int r0 = this.c;
            if (r0 == 0) goto L21;
            int r1 = 0;
            if (r0 == 1) goto L18;
            Object[] r2 = Arrays.copyOf(this.f, r0);
            Arrays.sort(r2, this.h);
            Object[] r3 = new Object[this.c];
        L8:
            if (r1 >= this.c) goto L17;
            if (r1 <= 0) goto L15;
            int r4 = r1 - 1;
            if (this.h.compare(r2[r4], r2[r1]) != 0) goto L15;
            String r5 = String.valueOf(r2[r4]);
            String r6 = String.valueOf(r2[r1]);
            StringBuilder r7 = new StringBuilder((r5.length() + 57) + r6.length());
            r7.append("keys required to be distinct but compared as equal: ");
            r7.append(r5);
            r7.append(" and ");
            r7.append(r6);
            throw new IllegalArgumentException(r7.toString());
        L15:
            Object r8 = this.f[r1];
            Objects.requireNonNull(r8);
            int r9 = Arrays.binarySearch(r2, r8, this.h);
            Object r10 = this.g[r1];
            Objects.requireNonNull(r10);
            r3[r9] = r10;
            r1 = r1 + 1;
            goto L8
        L17:
            return new ImmutableSortedMap(new RegularImmutableSortedSet(ImmutableList.asImmutableList(r2), this.h), ImmutableList.asImmutableList(r3));
        L18:
            Comparator<? super K> r11 = this.h;
            Object r12 = this.f[0];
            Objects.requireNonNull(r12);
            Object r13 = this.g[0];
            Objects.requireNonNull(r13);
            return ImmutableSortedMap.access$000(r11, r12, r13);
        L21:
            return ImmutableSortedMap.emptyMap(this.h);
        }

        @CanIgnoreReturnValue
        public b<K, V> o(K r3, V r4) {
            e(this.c + 1);
            m.a(r3, r4);
            Object[] r0 = this.f;
            int r1 = this.c;
            r0[r1] = r3;
            this.g[r1] = r4;
            this.c = r1 + 1;
            return this;
        }

        @CanIgnoreReturnValue
        public b<K, V> p(Map.Entry<? extends K, ? extends V> r1) {
            super.h(r1);
            return this;
        }

        @CanIgnoreReturnValue
        @Beta
        public b<K, V> q(Iterable<? extends Map.Entry<? extends K, ? extends V>> r1) {
            super.i(r1);
            return this;
        }

        @CanIgnoreReturnValue
        public b<K, V> r(Map<? extends K, ? extends V> r1) {
            super.j(r1);
            return this;
        }
    }

    static {
        NATURAL_ORDER = Ordering.natural();
        NATURAL_EMPTY_MAP = new ImmutableSortedMap(ImmutableSortedSet.emptySet(Ordering.natural()), ImmutableList.of());
    }

    ImmutableSortedMap(RegularImmutableSortedSet<K> r2, ImmutableList<V> r3) {
        this(r2, r3, null);
    }

    ImmutableSortedMap(RegularImmutableSortedSet<K> r1, ImmutableList<V> r2, @CheckForNull ImmutableSortedMap<K, V> r3) {
        this.keySet = r1;
        this.valueList = r2;
        this.descendingMap = r3;
    }

    static /* synthetic */ ImmutableSortedMap access$000(Comparator r0, Object r1, Object r2) {
        return of(r0, r1, r2);
    }

    static /* synthetic */ RegularImmutableSortedSet access$100(ImmutableSortedMap r0) {
        return r0.keySet;
    }

    static /* synthetic */ ImmutableList access$200(ImmutableSortedMap r0) {
        return r0.valueList;
    }

    @Beta
    public static <K, V> ImmutableSortedMap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> r1) {
        return copyOf(r1, (Ordering) NATURAL_ORDER);
    }

    @Beta
    public static <K, V> ImmutableSortedMap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> r1, Comparator<? super K> r2) {
        return fromEntries((Comparator) com.google.common.base.o.p(r2), false, r1);
    }

    public static <K, V> ImmutableSortedMap<K, V> copyOf(Map<? extends K, ? extends V> r1) {
        return copyOfInternal(r1, (Ordering) NATURAL_ORDER);
    }

    public static <K, V> ImmutableSortedMap<K, V> copyOf(Map<? extends K, ? extends V> r0, Comparator<? super K> r1) {
        return copyOfInternal(r0, (Comparator) com.google.common.base.o.p(r1));
    }

    private static <K, V> ImmutableSortedMap<K, V> copyOfInternal(Map<? extends K, ? extends V> r3, Comparator<? super K> r4) {
        boolean r1 = false;
        if ((r3 instanceof SortedMap) == false) goto L10;
        Comparator<? super K> r0 = ((SortedMap) r3).comparator();
        if (r0 == null) goto L7;
        r1 = r4.equals(r0);
        goto L10
    L7:
        if (r4 != NATURAL_ORDER) goto L10;
        r1 = true;
    L10:
        if (r1 == false) goto L17;
        if ((r3 instanceof ImmutableSortedMap) == false) goto L17;
        ImmutableSortedMap<K, V> r2 = (ImmutableSortedMap) r3;
        if (r2.isPartialView() == true) goto L17;
        return r2;
    L17:
        return fromEntries(r4, r1, r3.entrySet());
    }

    public static <K, V> ImmutableSortedMap<K, V> copyOfSorted(SortedMap<K, ? extends V> r3) {
        Comparator<? super K> r0 = r3.comparator();
        if (r0 != null) goto L6;
        r0 = NATURAL_ORDER;
    L6:
        if ((r3 instanceof ImmutableSortedMap) == false) goto L11;
        ImmutableSortedMap<K, V> r1 = (ImmutableSortedMap) r3;
        if (r1.isPartialView() == true) goto L11;
        return r1;
    L11:
        return fromEntries(r0, true, r3.entrySet());
    }

    static <K, V> ImmutableSortedMap<K, V> emptyMap(Comparator<? super K> r2) {
        if (Ordering.natural().equals(r2) == false) goto L7;
        return of();
    L7:
        return new ImmutableSortedMap(ImmutableSortedSet.emptySet(r2), ImmutableList.of());
    }

    private static <K, V> ImmutableSortedMap<K, V> fromEntries(Comparator<? super K> r1, boolean r2, Iterable<? extends Map.Entry<? extends K, ? extends V>> r3) {
        Map.Entry[] r4 = (Map.Entry[]) g0.l(r3, ImmutableMap.EMPTY_ENTRY_ARRAY);
        return fromEntries(r1, r2, r4, r4.length);
    }

    private static <K, V> ImmutableSortedMap<K, V> fromEntries(Comparator<? super K> r9, boolean r10, Map.Entry<K, V>[] r11, int r12) {
        if (r12 == 0) goto L21;
        int r1 = 0;
        if (r12 == 1) goto L18;
        Object[] r2 = new Object[r12];
        Object[] r3 = new Object[r12];
        if (r10 == false) goto L9;
    L7:
        if (r1 >= r12) goto L17;
        Map.Entry<K, V> r13 = r11[r1];
        Objects.requireNonNull(r13);
        Map.Entry<K, V> r14 = r13;
        K r0 = r14.getKey();
        V r15 = r14.getValue();
        m.a(r0, r15);
        r2[r1] = r0;
        r3[r1] = r15;
        r1 = r1 + 1;
    L17:
        return new ImmutableSortedMap(new RegularImmutableSortedSet(ImmutableList.asImmutableList(r2), r9), ImmutableList.asImmutableList(r3));
    L9:
        Arrays.sort(r11, 0, r12, new a(r9));
        Map.Entry<K, V> r16 = r11[0];
        Objects.requireNonNull(r16);
        Map.Entry<K, V> r17 = r16;
        Object r4 = r17.getKey();
        r2[0] = r4;
        V r18 = r17.getValue();
        r3[0] = r18;
        m.a(r2[0], r18);
        int r19 = 1;
    L10:
        if (r19 >= r12) goto L17;
        Map.Entry<K, V> r5 = r11[r19 - 1];
        Objects.requireNonNull(r5);
        Map.Entry<K, V> r6 = r5;
        Map.Entry<K, V> r7 = r11[r19];
        Objects.requireNonNull(r7);
        Map.Entry<K, V> r8 = r7;
        Object r20 = r8.getKey();
        V r21 = r8.getValue();
        m.a(r20, r21);
        r2[r19] = r20;
        r3[r19] = r21;
        if (r9.compare(r4, r20) == 0) goto L14;
        boolean r22 = true;
    L15:
        ImmutableMap.checkNoConflict(r22, "key", r6, r8);
        r19 = r19 + 1;
        r4 = r20;
        goto L10
    L14:
        r22 = false;
        goto L15
    L18:
        Map.Entry<K, V> r110 = r11[0];
        Objects.requireNonNull(r110);
        Map.Entry<K, V> r111 = r110;
        return of(r9, r111.getKey(), r111.getValue());
    L21:
        return emptyMap(r9);
    }

    private static <K extends Comparable<? super K>, V> ImmutableSortedMap<K, V> fromEntries(Map.Entry<K, V>... r3) {
        return fromEntries(Ordering.natural(), false, r3, r3.length);
    }

    private ImmutableSortedMap<K, V> getSubMap(int r4, int r5) {
        if (r4 == 0) goto L4;
    L6:
        if (r4 != r5) goto L10;
        return emptyMap(comparator());
    L10:
        return new ImmutableSortedMap(this.keySet.getSubSet(r4, r5), this.valueList.subList(r4, r5));
    L4:
        if (r5 != size()) goto L6;
        return this;
    }

    public static <K extends Comparable<?>, V> b<K, V> naturalOrder() {
        return new b(Ordering.natural());
    }

    public static <K, V> ImmutableSortedMap<K, V> of() {
        return (ImmutableSortedMap<K, V>) NATURAL_EMPTY_MAP;
    }

    /* JADX WARN: Incorrect types in method signature: <K::Ljava/lang/Comparable<-TK;>;V:Ljava/lang/Object;>(TK;TV;)Lcom/google/common/collect/ImmutableSortedMap<TK;TV;>; */
    public static ImmutableSortedMap of(Comparable r1, Object r2) {
        return of(Ordering.natural(), r1, r2);
    }

    /* JADX WARN: Incorrect types in method signature: <K::Ljava/lang/Comparable<-TK;>;V:Ljava/lang/Object;>(TK;TV;TK;TV;)Lcom/google/common/collect/ImmutableSortedMap<TK;TV;>; */
    public static ImmutableSortedMap of(Comparable r1, Object r2, Comparable r3, Object r4) {
        return fromEntries(new Map.Entry[]{ImmutableMap.entryOf(r1, r2), ImmutableMap.entryOf(r3, r4)});
    }

    /* JADX WARN: Incorrect types in method signature: <K::Ljava/lang/Comparable<-TK;>;V:Ljava/lang/Object;>(TK;TV;TK;TV;TK;TV;)Lcom/google/common/collect/ImmutableSortedMap<TK;TV;>; */
    public static ImmutableSortedMap of(Comparable r1, Object r2, Comparable r3, Object r4, Comparable r5, Object r6) {
        return fromEntries(new Map.Entry[]{ImmutableMap.entryOf(r1, r2), ImmutableMap.entryOf(r3, r4), ImmutableMap.entryOf(r5, r6)});
    }

    /* JADX WARN: Incorrect types in method signature: <K::Ljava/lang/Comparable<-TK;>;V:Ljava/lang/Object;>(TK;TV;TK;TV;TK;TV;TK;TV;)Lcom/google/common/collect/ImmutableSortedMap<TK;TV;>; */
    public static ImmutableSortedMap of(Comparable r1, Object r2, Comparable r3, Object r4, Comparable r5, Object r6, Comparable r7, Object r8) {
        return fromEntries(new Map.Entry[]{ImmutableMap.entryOf(r1, r2), ImmutableMap.entryOf(r3, r4), ImmutableMap.entryOf(r5, r6), ImmutableMap.entryOf(r7, r8)});
    }

    /* JADX WARN: Incorrect types in method signature: <K::Ljava/lang/Comparable<-TK;>;V:Ljava/lang/Object;>(TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;)Lcom/google/common/collect/ImmutableSortedMap<TK;TV;>; */
    public static ImmutableSortedMap of(Comparable r1, Object r2, Comparable r3, Object r4, Comparable r5, Object r6, Comparable r7, Object r8, Comparable r9, Object r10) {
        return fromEntries(new Map.Entry[]{ImmutableMap.entryOf(r1, r2), ImmutableMap.entryOf(r3, r4), ImmutableMap.entryOf(r5, r6), ImmutableMap.entryOf(r7, r8), ImmutableMap.entryOf(r9, r10)});
    }

    /* JADX WARN: Incorrect types in method signature: <K::Ljava/lang/Comparable<-TK;>;V:Ljava/lang/Object;>(TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;)Lcom/google/common/collect/ImmutableSortedMap<TK;TV;>; */
    public static ImmutableSortedMap of(Comparable r1, Object r2, Comparable r3, Object r4, Comparable r5, Object r6, Comparable r7, Object r8, Comparable r9, Object r10, Comparable r11, Object r12) {
        return fromEntries(new Map.Entry[]{ImmutableMap.entryOf(r1, r2), ImmutableMap.entryOf(r3, r4), ImmutableMap.entryOf(r5, r6), ImmutableMap.entryOf(r7, r8), ImmutableMap.entryOf(r9, r10), ImmutableMap.entryOf(r11, r12)});
    }

    /* JADX WARN: Incorrect types in method signature: <K::Ljava/lang/Comparable<-TK;>;V:Ljava/lang/Object;>(TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;)Lcom/google/common/collect/ImmutableSortedMap<TK;TV;>; */
    public static ImmutableSortedMap of(Comparable r1, Object r2, Comparable r3, Object r4, Comparable r5, Object r6, Comparable r7, Object r8, Comparable r9, Object r10, Comparable r11, Object r12, Comparable r13, Object r14) {
        return fromEntries(new Map.Entry[]{ImmutableMap.entryOf(r1, r2), ImmutableMap.entryOf(r3, r4), ImmutableMap.entryOf(r5, r6), ImmutableMap.entryOf(r7, r8), ImmutableMap.entryOf(r9, r10), ImmutableMap.entryOf(r11, r12), ImmutableMap.entryOf(r13, r14)});
    }

    /* JADX WARN: Incorrect types in method signature: <K::Ljava/lang/Comparable<-TK;>;V:Ljava/lang/Object;>(TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;)Lcom/google/common/collect/ImmutableSortedMap<TK;TV;>; */
    public static ImmutableSortedMap of(Comparable r3, Object r4, Comparable r5, Object r6, Comparable r7, Object r8, Comparable r9, Object r10, Comparable r11, Object r12, Comparable r13, Object r14, Comparable r15, Object r16, Comparable r17, Object r18) {
        return fromEntries(new Map.Entry[]{ImmutableMap.entryOf(r3, r4), ImmutableMap.entryOf(r5, r6), ImmutableMap.entryOf(r7, r8), ImmutableMap.entryOf(r9, r10), ImmutableMap.entryOf(r11, r12), ImmutableMap.entryOf(r13, r14), ImmutableMap.entryOf(r15, r16), ImmutableMap.entryOf(r17, r18)});
    }

    /* JADX WARN: Incorrect types in method signature: <K::Ljava/lang/Comparable<-TK;>;V:Ljava/lang/Object;>(TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;)Lcom/google/common/collect/ImmutableSortedMap<TK;TV;>; */
    public static ImmutableSortedMap of(Comparable r3, Object r4, Comparable r5, Object r6, Comparable r7, Object r8, Comparable r9, Object r10, Comparable r11, Object r12, Comparable r13, Object r14, Comparable r15, Object r16, Comparable r17, Object r18, Comparable r19, Object r20) {
        return fromEntries(new Map.Entry[]{ImmutableMap.entryOf(r3, r4), ImmutableMap.entryOf(r5, r6), ImmutableMap.entryOf(r7, r8), ImmutableMap.entryOf(r9, r10), ImmutableMap.entryOf(r11, r12), ImmutableMap.entryOf(r13, r14), ImmutableMap.entryOf(r15, r16), ImmutableMap.entryOf(r17, r18), ImmutableMap.entryOf(r19, r20)});
    }

    /* JADX WARN: Incorrect types in method signature: <K::Ljava/lang/Comparable<-TK;>;V:Ljava/lang/Object;>(TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;)Lcom/google/common/collect/ImmutableSortedMap<TK;TV;>; */
    public static ImmutableSortedMap of(Comparable r3, Object r4, Comparable r5, Object r6, Comparable r7, Object r8, Comparable r9, Object r10, Comparable r11, Object r12, Comparable r13, Object r14, Comparable r15, Object r16, Comparable r17, Object r18, Comparable r19, Object r20, Comparable r21, Object r22) {
        return fromEntries(new Map.Entry[]{ImmutableMap.entryOf(r3, r4), ImmutableMap.entryOf(r5, r6), ImmutableMap.entryOf(r7, r8), ImmutableMap.entryOf(r9, r10), ImmutableMap.entryOf(r11, r12), ImmutableMap.entryOf(r13, r14), ImmutableMap.entryOf(r15, r16), ImmutableMap.entryOf(r17, r18), ImmutableMap.entryOf(r19, r20), ImmutableMap.entryOf(r21, r22)});
    }

    private static <K, V> ImmutableSortedMap<K, V> of(Comparator<? super K> r2, K r3, V r4) {
        return new ImmutableSortedMap(new RegularImmutableSortedSet(ImmutableList.of(r3), (Comparator) com.google.common.base.o.p(r2)), ImmutableList.of(r4));
    }

    public static <K, V> b<K, V> orderedBy(Comparator<K> r1) {
        return new b(r1);
    }

    public static <K extends Comparable<?>, V> b<K, V> reverseOrder() {
        return new b(Ordering.natural().reverse());
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public Map.Entry<K, V> ceilingEntry(K r2) {
        return tailMap(r2, true).firstEntry();
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public K ceilingKey(K r1) {
        return (K) Maps.n(ceilingEntry(r1));
    }

    @Override // java.util.SortedMap
    public Comparator<? super K> comparator() {
        return keySet().comparator();
    }

    @Override // com.google.common.collect.ImmutableMap
    ImmutableSet<Map.Entry<K, V>> createEntrySet() {
        if (isEmpty() == false) goto L6;
        return ImmutableSet.of();
    L6:
        return new C1EntrySet(this);
    }

    @Override // com.google.common.collect.ImmutableMap
    ImmutableSet<K> createKeySet() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.ImmutableMap
    ImmutableCollection<V> createValues() {
        throw new AssertionError("should never be called");
    }

    @Override // java.util.NavigableMap
    public ImmutableSortedSet<K> descendingKeySet() {
        return this.keySet.descendingSet();
    }

    @Override // java.util.NavigableMap
    public /* bridge */ /* synthetic */ NavigableSet descendingKeySet() {
        return descendingKeySet();
    }

    @Override // java.util.NavigableMap
    public ImmutableSortedMap<K, V> descendingMap() {
        ImmutableSortedMap<K, V> r0 = this.descendingMap;
        if (r0 == null) goto L5;
        return r0;
    L5:
        if (isEmpty() == false) goto L9;
        return emptyMap(Ordering.from(comparator()).reverse());
    L9:
        return new ImmutableSortedMap((RegularImmutableSortedSet) this.keySet.descendingSet(), this.valueList.reverse(), this);
    }

    @Override // java.util.NavigableMap
    public /* bridge */ /* synthetic */ NavigableMap descendingMap() {
        return descendingMap();
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public ImmutableSet<Map.Entry<K, V>> entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public /* bridge */ /* synthetic */ Set entrySet() {
        return entrySet();
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public Map.Entry<K, V> firstEntry() {
        if (isEmpty() == false) goto L6;
        return null;
    L6:
        return entrySet().asList().get(0);
    }

    @Override // java.util.SortedMap
    public K firstKey() {
        return keySet().first();
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public Map.Entry<K, V> floorEntry(K r2) {
        return headMap(r2, true).lastEntry();
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public K floorKey(K r1) {
        return (K) Maps.n(floorEntry(r1));
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    @CheckForNull
    public V get(@CheckForNull Object r2) {
        int r3 = this.keySet.indexOf(r2);
        if (r3 != (-1)) goto L6;
        return null;
    L6:
        return this.valueList.get(r3);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public ImmutableSortedMap<K, V> headMap(K r2) {
        return headMap(r2, false);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.util.NavigableMap
    public ImmutableSortedMap<K, V> headMap(K r2, boolean r3) {
        return getSubMap(0, this.keySet.headIndex((K) com.google.common.base.o.p(r2), r3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableMap
    public /* bridge */ /* synthetic */ NavigableMap headMap(Object r1, boolean r2) {
        return headMap(r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableMap, java.util.SortedMap
    public /* bridge */ /* synthetic */ SortedMap headMap(Object r1) {
        return headMap(r1);
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public Map.Entry<K, V> higherEntry(K r2) {
        return tailMap(r2, false).firstEntry();
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public K higherKey(K r1) {
        return (K) Maps.n(higherEntry(r1));
    }

    @Override // com.google.common.collect.ImmutableMap
    boolean isPartialView() {
        if (this.keySet.isPartialView() == false) goto L5;
    L8:
        return true;
    L5:
        if (this.valueList.isPartialView() == true) goto L8;
        return false;
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public /* bridge */ /* synthetic */ ImmutableSet keySet() {
        return keySet();
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public ImmutableSortedSet<K> keySet() {
        return this.keySet;
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public /* bridge */ /* synthetic */ Set keySet() {
        return keySet();
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public Map.Entry<K, V> lastEntry() {
        if (isEmpty() == false) goto L6;
        return null;
    L6:
        return entrySet().asList().get(size() - 1);
    }

    @Override // java.util.SortedMap
    public K lastKey() {
        return keySet().last();
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public Map.Entry<K, V> lowerEntry(K r2) {
        return headMap(r2, false).lastEntry();
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public K lowerKey(K r1) {
        return (K) Maps.n(lowerEntry(r1));
    }

    @Override // java.util.NavigableMap
    public ImmutableSortedSet<K> navigableKeySet() {
        return this.keySet;
    }

    @Override // java.util.NavigableMap
    public /* bridge */ /* synthetic */ NavigableSet navigableKeySet() {
        return navigableKeySet();
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    @DoNotCall
    @Deprecated
    @CanIgnoreReturnValue
    public final Map.Entry<K, V> pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    @DoNotCall
    @Deprecated
    @CanIgnoreReturnValue
    public final Map.Entry<K, V> pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public int size() {
        return this.valueList.size();
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public ImmutableSortedMap<K, V> subMap(K r3, K r4) {
        return subMap(r3, true, r4, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableMap
    public ImmutableSortedMap<K, V> subMap(K r3, boolean r4, K r5, boolean r6) {
        com.google.common.base.o.p(r3);
        com.google.common.base.o.p(r5);
        if (comparator().compare(r3, r5) > 0) goto L5;
        boolean r0 = true;
    L6:
        com.google.common.base.o.l(r0, "expected fromKey <= toKey but %s > %s", r3, r5);
        return headMap(r5, r6).tailMap(r3, r4);
    L5:
        r0 = false;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableMap
    public /* bridge */ /* synthetic */ NavigableMap subMap(Object r1, boolean r2, Object r3, boolean r4) {
        return subMap(r1, r2, r3, r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableMap, java.util.SortedMap
    public /* bridge */ /* synthetic */ SortedMap subMap(Object r1, Object r2) {
        return subMap(r1, r2);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public ImmutableSortedMap<K, V> tailMap(K r2) {
        return tailMap(r2, true);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.util.NavigableMap
    public ImmutableSortedMap<K, V> tailMap(K r2, boolean r3) {
        return getSubMap(this.keySet.tailIndex((K) com.google.common.base.o.p(r2), r3), size());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableMap
    public /* bridge */ /* synthetic */ NavigableMap tailMap(Object r1, boolean r2) {
        return tailMap(r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableMap, java.util.SortedMap
    public /* bridge */ /* synthetic */ SortedMap tailMap(Object r1) {
        return tailMap(r1);
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public ImmutableCollection<V> values() {
        return this.valueList;
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public /* bridge */ /* synthetic */ Collection values() {
        return values();
    }

    @Override // com.google.common.collect.ImmutableMap
    Object writeReplace() {
        return new SerializedForm(this);
    }
}
