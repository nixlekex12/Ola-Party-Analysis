package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotCall;
import com.google.errorprone.annotations.concurrent.LazyInit;
import com.google.j2objc.annotations.RetainedWith;
import com.google.j2objc.annotations.Weak;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public class ImmutableSetMultimap<K, V> extends ImmutableMultimap<K, V> implements w0<K, V> {

    @GwtIncompatible
    private static final long serialVersionUID = 0;
    private final transient ImmutableSet<V> emptySet;

    @RetainedWith
    @CheckForNull
    @LazyInit
    private transient ImmutableSet<Map.Entry<K, V>> entries;

    @RetainedWith
    @CheckForNull
    @LazyInit
    private transient ImmutableSetMultimap<V, K> inverse;

    private static final class EntrySet<K, V> extends ImmutableSet<Map.Entry<K, V>> {

        @Weak
        private final transient ImmutableSetMultimap<K, V> multimap;

        EntrySet(ImmutableSetMultimap<K, V> r1) {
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
            return false;
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public h1<Map.Entry<K, V>> iterator() {
            return this.multimap.entryIterator();
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.multimap.size();
        }
    }

    public static final class a<K, V> extends ImmutableMultimap.c<K, V> {
        public a() {
        }

        @Override // com.google.common.collect.ImmutableMultimap.c
        Collection<V> b() {
            return q0.g();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableMultimap.c
        @CanIgnoreReturnValue
        public /* bridge */ /* synthetic */ ImmutableMultimap.c c(Object r1, Object r2) {
            return g(r1, r2);
        }

        @Override // com.google.common.collect.ImmutableMultimap.c
        @CanIgnoreReturnValue
        public /* bridge */ /* synthetic */ ImmutableMultimap.c d(Map.Entry r1) {
            return h(r1);
        }

        public ImmutableSetMultimap<K, V> f() {
            Collection r0 = this.a.entrySet();
            Comparator<? super K> r1 = this.b;
            if (r1 == null) goto L6;
            r0 = Ordering.from(r1).onKeys().immutableSortedCopy(r0);
        L6:
            return ImmutableSetMultimap.fromMapEntries(r0, this.c);
        }

        @CanIgnoreReturnValue
        public a<K, V> g(K r1, V r2) {
            super.c(r1, r2);
            return this;
        }

        @CanIgnoreReturnValue
        public a<K, V> h(Map.Entry<? extends K, ? extends V> r1) {
            super.d(r1);
            return this;
        }

        @CanIgnoreReturnValue
        @Beta
        public a<K, V> i(Iterable<? extends Map.Entry<? extends K, ? extends V>> r1) {
            super.e(r1);
            return this;
        }
    }

    @GwtIncompatible
    private static final class b {
        static final v0.b<ImmutableSetMultimap> a = null;

        static {
            a = v0.a(ImmutableSetMultimap.class, "emptySet");
        }
    }

    ImmutableSetMultimap(ImmutableMap<K, ImmutableSet<V>> r1, int r2, @CheckForNull Comparator<? super V> r3) {
        super(r1, r2);
        this.emptySet = emptySet(r3);
    }

    public static <K, V> a<K, V> builder() {
        return new a();
    }

    public static <K, V> ImmutableSetMultimap<K, V> copyOf(j0<? extends K, ? extends V> r1) {
        return copyOf(r1, null);
    }

    private static <K, V> ImmutableSetMultimap<K, V> copyOf(j0<? extends K, ? extends V> r2, @CheckForNull Comparator<? super V> r3) {
        com.google.common.base.o.p(r2);
        if (r2.isEmpty() == false) goto L8;
        if (r3 != null) goto L8;
        return of();
    L8:
        if ((r2 instanceof ImmutableSetMultimap) == false) goto L13;
        ImmutableSetMultimap<K, V> r0 = (ImmutableSetMultimap) r2;
        if (r0.isPartialView() == true) goto L13;
        return r0;
    L13:
        return fromMapEntries(r2.asMap().entrySet(), r3);
    }

    @Beta
    public static <K, V> ImmutableSetMultimap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> r1) {
        return new a().i(r1).f();
    }

    private static <V> ImmutableSet<V> emptySet(@CheckForNull Comparator<? super V> r0) {
        if (r0 != null) goto L5;
        return ImmutableSet.of();
    L5:
        return ImmutableSortedSet.emptySet(r0);
    }

    static <K, V> ImmutableSetMultimap<K, V> fromMapEntries(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> r5, @CheckForNull Comparator<? super V> r6) {
        if (r5.isEmpty() == true) goto L5;
        ImmutableMap.b r0 = new ImmutableMap.b(r5.size());
        int r1 = 0;
        Iterator<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> r7 = r5.iterator();
    L8:
        if (r7.hasNext() == false) goto L13;
        Map.Entry<? extends K, ? extends Collection<? extends V>> r2 = r7.next();
        K r3 = r2.getKey();
        ImmutableSet r4 = valueSet(r6, r2.getValue());
        if (r4.isEmpty() == true) goto L8;
        r0.g(r3, r4);
        r1 = r1 + r4.size();
        goto L8
    L13:
        return new ImmutableSetMultimap(r0.d(), r1, r6);
    L5:
        return of();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ImmutableSetMultimap<V, K> invert() {
        a r0 = builder();
        h1 r1 = entries().iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        Map.Entry r2 = (Map.Entry) r1.next();
        r0.g(r2.getValue(), r2.getKey());
        goto L4
    L6:
        ImmutableSetMultimap<V, K> r3 = r0.f();
        r3.inverse = this;
        return r3;
    }

    public static <K, V> ImmutableSetMultimap<K, V> of() {
        return EmptyImmutableSetMultimap.INSTANCE;
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K r1, V r2) {
        a r0 = builder();
        r0.g(r1, r2);
        return r0.f();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K r1, V r2, K r3, V r4) {
        a r0 = builder();
        r0.g(r1, r2);
        r0.g(r3, r4);
        return r0.f();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K r1, V r2, K r3, V r4, K r5, V r6) {
        a r0 = builder();
        r0.g(r1, r2);
        r0.g(r3, r4);
        r0.g(r5, r6);
        return r0.f();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K r1, V r2, K r3, V r4, K r5, V r6, K r7, V r8) {
        a r0 = builder();
        r0.g(r1, r2);
        r0.g(r3, r4);
        r0.g(r5, r6);
        r0.g(r7, r8);
        return r0.f();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K r1, V r2, K r3, V r4, K r5, V r6, K r7, V r8, K r9, V r10) {
        a r0 = builder();
        r0.g(r1, r2);
        r0.g(r3, r4);
        r0.g(r5, r6);
        r0.g(r7, r8);
        r0.g(r9, r10);
        return r0.f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @GwtIncompatible
    private void readObject(ObjectInputStream r12) throws IOException, ClassNotFoundException {
        r12.defaultReadObject();
        Comparator r0 = (Comparator) r12.readObject();
        int r1 = r12.readInt();
        if (r1 < 0) goto L24;
        ImmutableMap.b r2 = ImmutableMap.builder();
        int r4 = 0;
        int r5 = 0;
    L5:
        if (r4 >= r1) goto L26;
        Object r6 = r12.readObject();
        int r7 = r12.readInt();
        if (r7 <= 0) goto L16;
        ImmutableSet.a r8 = valuesBuilder(r0);
        int r9 = 0;
    L9:
        if (r9 >= r7) goto L11;
        r8.i(r12.readObject());
        r9 = r9 + 1;
        goto L9
    L11:
        ImmutableSet r10 = r8.m();
        if (r10.size() != r7) goto L14;
        r2.g(r6, r10);
        r5 = r5 + r7;
        r4 = r4 + 1;
        goto L5
    L14:
        String r3 = String.valueOf(r6);
        StringBuilder r11 = new StringBuilder(r3.length() + 40);
        r11.append("Duplicate key-value pairs exist for key ");
        r11.append(r3);
        throw new InvalidObjectException(r11.toString());
    L16:
        StringBuilder r13 = new StringBuilder(31);
        r13.append("Invalid value count ");
        r13.append(r7);
        throw new InvalidObjectException(r13.toString());
    L26:
        ImmutableMap r14 = r2.d();     // Catch: IllegalArgumentException -> L21
        ImmutableMultimap.d.a.b(this, r14);
        ImmutableMultimap.d.b.a(this, r5);
        b.a.b(this, emptySet(r0));
        return;
    L21:
        e = move-exception;
        throw ((InvalidObjectException) new InvalidObjectException(e.getMessage()).initCause(e));
    L24:
        StringBuilder r15 = new StringBuilder(29);
        r15.append("Invalid key count ");
        r15.append(r1);
        throw new InvalidObjectException(r15.toString());
    }

    private static <V> ImmutableSet<V> valueSet(@CheckForNull Comparator<? super V> r0, Collection<? extends V> r1) {
        if (r0 != null) goto L5;
        return ImmutableSet.copyOf(r1);
    L5:
        return ImmutableSortedSet.copyOf(r0, r1);
    }

    private static <V> ImmutableSet.a<V> valuesBuilder(@CheckForNull Comparator<? super V> r1) {
        if (r1 != null) goto L5;
        return new ImmutableSet.a();
    L5:
        return new ImmutableSortedSet.a(r1);
    }

    @GwtIncompatible
    private void writeObject(ObjectOutputStream r2) throws IOException {
        r2.defaultWriteObject();
        r2.writeObject(valueComparator());
        v0.j(this, r2);
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.c, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ ImmutableCollection entries() {
        return entries();
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.c, com.google.common.collect.j0
    public ImmutableSet<Map.Entry<K, V>> entries() {
        ImmutableSet<Map.Entry<K, V>> r0 = this.entries;
        if (r0 != null) goto L6;
        EntrySet r1 = new EntrySet(this);
        this.entries = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.c, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ Collection entries() {
        return entries();
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.c, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ Set entries() {
        return entries();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ ImmutableCollection get(Object r1) {
        return get(r1);
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.j0
    public ImmutableSet<V> get(K r2) {
        return (ImmutableSet) com.google.common.base.j.a((ImmutableSet) this.map.get(r2), this.emptySet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ Collection get(Object r1) {
        return get(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.j0
    public /* bridge */ /* synthetic */ Set get(Object r1) {
        return get(r1);
    }

    @Override // com.google.common.collect.ImmutableMultimap
    public /* bridge */ /* synthetic */ ImmutableMultimap inverse() {
        return inverse();
    }

    @Override // com.google.common.collect.ImmutableMultimap
    public ImmutableSetMultimap<V, K> inverse() {
        ImmutableSetMultimap<V, K> r0 = this.inverse;
        if (r0 != null) goto L6;
        ImmutableSetMultimap<V, K> r1 = invert();
        this.inverse = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.j0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public /* bridge */ /* synthetic */ ImmutableCollection removeAll(@CheckForNull Object r1) {
        return removeAll(r1);
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.j0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final ImmutableSet<V> removeAll(@CheckForNull Object r1) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.j0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public /* bridge */ /* synthetic */ Collection removeAll(@CheckForNull Object r1) {
        return removeAll(r1);
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.j0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public /* bridge */ /* synthetic */ Set removeAll(@CheckForNull Object r1) {
        return removeAll(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.c, com.google.common.collect.j0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public /* bridge */ /* synthetic */ ImmutableCollection replaceValues(Object r1, Iterable r2) {
        return replaceValues(r1, r2);
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.c, com.google.common.collect.j0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final ImmutableSet<V> replaceValues(K r1, Iterable<? extends V> r2) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.c, com.google.common.collect.j0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public /* bridge */ /* synthetic */ Collection replaceValues(Object r1, Iterable r2) {
        return replaceValues(r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.c, com.google.common.collect.j0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public /* bridge */ /* synthetic */ Set replaceValues(Object r1, Iterable r2) {
        return replaceValues(r1, r2);
    }

    @CheckForNull
    Comparator<? super V> valueComparator() {
        ImmutableSet<V> r0 = this.emptySet;
        if ((r0 instanceof ImmutableSortedSet) == true) goto L7;
        return null;
    L7:
        return ((ImmutableSortedSet) r0).comparator();
    }
}
