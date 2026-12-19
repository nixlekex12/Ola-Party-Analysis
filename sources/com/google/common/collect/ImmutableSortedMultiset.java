package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.CompatibleWith;
import com.google.errorprone.annotations.DoNotCall;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
public abstract class ImmutableSortedMultiset<E> extends ImmutableSortedMultisetFauxverideShim<E> implements z0<E> {

    @CheckForNull
    @LazyInit
    transient ImmutableSortedMultiset<E> descendingMultiset;

    private static final class SerializedForm<E> implements Serializable {
        final Comparator<? super E> comparator;
        final int[] counts;
        final E[] elements;

        SerializedForm(z0<E> r5) {
            this.comparator = r5.comparator();
            int r0 = r5.entrySet().size();
            this.elements = (E[]) new Object[r0];
            this.counts = new int[r0];
            Iterator<k0.a<E>> r6 = r5.entrySet().iterator();
            int r1 = 0;
        L4:
            if (r6.hasNext() == false) goto L6;
            k0.a<E> r2 = r6.next();
            this.elements[r1] = r2.getElement();
            this.counts[r1] = r2.getCount();
            r1 = r1 + 1;
            goto L4
        }

        Object readResolve() {
            int r0 = this.elements.length;
            a r1 = new a(this.comparator);
            int r2 = 0;
        L3:
            if (r2 >= r0) goto L6;
            r1.q(this.elements[r2], this.counts[r2]);
            r2 = r2 + 1;
            goto L3
        L6:
            return r1.r();
        }
    }

    public static class a<E> extends ImmutableMultiset.b<E> {
        private final Comparator<? super E> d;

        @VisibleForTesting
        E[] e;
        private int[] f;
        private int g;
        private boolean h;

        public a(Comparator<? super E> r2) {
            super(true);
            this.d = (Comparator) com.google.common.base.o.p(r2);
            this.e = (E[]) new Object[4];
            this.f = new int[4];
        }

        private void s(boolean r8) {
            int r0 = this.g;
            if (r0 != 0) goto L5;
            return;
        L5:
            Object[] r1 = (E[]) Arrays.copyOf(this.e, r0);
            Arrays.sort(r1, this.d);
            int r2 = 1;
            int r3 = 1;
        L7:
            if (r2 >= r1.length) goto L12;
            if (this.d.compare((Object) r1[r3 - 1], (Object) r1[r2]) >= 0) goto L11;
            r1[r3] = r1[r2];
            r3 = r3 + 1;
        L11:
            r2 = r2 + 1;
            goto L7
        L12:
            Arrays.fill(r1, r3, this.g, null);
            if (r8 == false) goto L17;
            int r9 = r3 * 4;
            int r4 = this.g;
            if (r9 <= (r4 * 3)) goto L17;
            r1 = (E[]) Arrays.copyOf(r1, com.google.common.math.c.f(r4, (r4 / 2) + 1));
        L17:
            int[] r10 = new int[r1.length];
            int r5 = 0;
        L19:
            if (r5 >= this.g) goto L25;
            int r6 = Arrays.binarySearch(r1, 0, r3, this.e[r5], this.d);
            int r7 = this.f[r5];
            if (r7 < 0) goto L23;
            r10[r6] = r10[r6] + r7;
        L24:
            r5 = r5 + 1;
            goto L19
        L23:
            r10[r6] = ~r7;
            goto L24
        L25:
            this.e = (E[]) r1;
            this.f = r10;
            this.g = r3;
        }

        private void t() {
            s(false);
            int r1 = 0;
            int r2 = 0;
        L3:
            int r3 = this.g;
            if (r1 >= r3) goto L9;
            int[] r4 = this.f;
            int r5 = r4[r1];
            if (r5 <= 0) goto L8;
            E[] r6 = this.e;
            r6[r2] = r6[r1];
            r4[r2] = r5;
            r2 = r2 + 1;
        L8:
            r1 = r1 + 1;
            goto L3
        L9:
            Arrays.fill(this.e, r2, r3, null);
            Arrays.fill(this.f, r2, this.g, 0);
            this.g = r2;
        }

        private void u() {
            int r0 = this.g;
            E[] r1 = this.e;
            if (r0 != r1.length) goto L6;
            s(true);
        L8:
            this.h = false;
            return;
        L6:
            if (this.h == false) goto L8;
            this.e = (E[]) Arrays.copyOf(r1, r1.length);
            goto L8
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableMultiset.b, com.google.common.collect.ImmutableCollection.b
        @CanIgnoreReturnValue
        public /* bridge */ /* synthetic */ ImmutableCollection.b a(Object r1) {
            return m(r1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableMultiset.b
        @CanIgnoreReturnValue
        public /* bridge */ /* synthetic */ ImmutableMultiset.b f(Object r1) {
            return m(r1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableMultiset.b
        @CanIgnoreReturnValue
        public /* bridge */ /* synthetic */ ImmutableMultiset.b g(Object[] r1) {
            return n(r1);
        }

        @Override // com.google.common.collect.ImmutableMultiset.b
        @CanIgnoreReturnValue
        public /* bridge */ /* synthetic */ ImmutableMultiset.b h(Iterable r1) {
            return o(r1);
        }

        @Override // com.google.common.collect.ImmutableMultiset.b
        @CanIgnoreReturnValue
        public /* bridge */ /* synthetic */ ImmutableMultiset.b i(Iterator r1) {
            return p(r1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableMultiset.b
        @CanIgnoreReturnValue
        public /* bridge */ /* synthetic */ ImmutableMultiset.b j(Object r1, int r2) {
            return q(r1, r2);
        }

        @Override // com.google.common.collect.ImmutableMultiset.b
        public /* bridge */ /* synthetic */ ImmutableMultiset k() {
            return r();
        }

        @CanIgnoreReturnValue
        public a<E> m(E r2) {
            return q(r2, 1);
        }

        @CanIgnoreReturnValue
        public a<E> n(E... r4) {
            int r0 = r4.length;
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L5;
            m(r4[r1]);
            r1 = r1 + 1;
            goto L3
        L5:
            return this;
        }

        @CanIgnoreReturnValue
        public a<E> o(Iterable<? extends E> r3) {
            if ((r3 instanceof k0) == false) goto L8;
            Iterator<k0.a<E>> r4 = ((k0) r3).entrySet().iterator();
        L6:
            if (r4.hasNext() == false) goto L12;
            k0.a<E> r0 = r4.next();
            q(r0.getElement(), r0.getCount());
        L12:
            return this;
        L8:
            Iterator<? extends E> r5 = r3.iterator();
        L10:
            if (r5.hasNext() == false) goto L12;
            m(r5.next());
            goto L10
        }

        @CanIgnoreReturnValue
        public a<E> p(Iterator<? extends E> r2) {
        L3:
            if (r2.hasNext() == false) goto L5;
            m(r2.next());
            goto L3
        L5:
            return this;
        }

        @CanIgnoreReturnValue
        public a<E> q(E r3, int r4) {
            com.google.common.base.o.p(r3);
            m.b(r4, "occurrences");
            if (r4 != 0) goto L5;
            return this;
        L5:
            u();
            E[] r0 = this.e;
            int r1 = this.g;
            r0[r1] = r3;
            this.f[r1] = r4;
            this.g = r1 + 1;
            return this;
        }

        public ImmutableSortedMultiset<E> r() {
            t();
            int r0 = this.g;
            if (r0 == 0) goto L5;
            RegularImmutableSortedSet r1 = (RegularImmutableSortedSet) ImmutableSortedSet.construct(this.d, r0, this.e);
            long[] r2 = new long[this.g + 1];
            int r4 = 0;
        L8:
            if (r4 >= this.g) goto L10;
            int r5 = r4 + 1;
            r2[r5] = r2[r4] + ((long) this.f[r4]);
            r4 = r5;
            goto L8
        L10:
            this.h = true;
            return new RegularImmutableSortedMultiset(r1, r2, 0, this.g);
        L5:
            return ImmutableSortedMultiset.emptyMultiset(this.d);
        }
    }

    ImmutableSortedMultiset() {
    }

    public static <E> ImmutableSortedMultiset<E> copyOf(Iterable<? extends E> r1) {
        return copyOf(Ordering.natural(), r1);
    }

    public static <E> ImmutableSortedMultiset<E> copyOf(Comparator<? super E> r2, Iterable<? extends E> r3) {
        if ((r3 instanceof ImmutableSortedMultiset) == false) goto L12;
        ImmutableSortedMultiset<E> r0 = (ImmutableSortedMultiset) r3;
        if (r2.equals(r0.comparator()) == false) goto L12;
        if (r0.isPartialView() == true) goto L9;
        return r0;
    L9:
        return copyOfSortedEntries(r2, r0.entrySet().asList());
    L12:
        return new a(r2).o(r3).r();
    }

    public static <E> ImmutableSortedMultiset<E> copyOf(Comparator<? super E> r1, Iterator<? extends E> r2) {
        com.google.common.base.o.p(r1);
        return new a(r1).p(r2).r();
    }

    public static <E> ImmutableSortedMultiset<E> copyOf(Iterator<? extends E> r1) {
        return copyOf(Ordering.natural(), r1);
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>([TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    public static ImmutableSortedMultiset copyOf(Comparable[] r1) {
        return copyOf(Ordering.natural(), Arrays.asList(r1));
    }

    public static <E> ImmutableSortedMultiset<E> copyOfSorted(z0<E> r1) {
        return copyOfSortedEntries(r1.comparator(), Lists.j(r1.entrySet()));
    }

    private static <E> ImmutableSortedMultiset<E> copyOfSortedEntries(Comparator<? super E> r9, Collection<k0.a<E>> r10) {
        if (r10.isEmpty() == true) goto L5;
        ImmutableList.a r0 = new ImmutableList.a(r10.size());
        long[] r1 = new long[r10.size() + 1];
        Iterator<k0.a<E>> r2 = r10.iterator();
        int r4 = 0;
    L8:
        if (r2.hasNext() == false) goto L11;
        k0.a<E> r5 = r2.next();
        r0.i(r5.getElement());
        int r6 = r4 + 1;
        r1[r6] = r1[r4] + ((long) r5.getCount());
        r4 = r6;
        goto L8
    L11:
        return new RegularImmutableSortedMultiset(new RegularImmutableSortedSet(r0.k(), r9), r1, 0, r10.size());
    L5:
        return emptyMultiset(r9);
    }

    static <E> ImmutableSortedMultiset<E> emptyMultiset(Comparator<? super E> r1) {
        if (Ordering.natural().equals(r1) == false) goto L7;
        return (ImmutableSortedMultiset<E>) RegularImmutableSortedMultiset.NATURAL_EMPTY_MULTISET;
    L7:
        return new RegularImmutableSortedMultiset(r1);
    }

    public static <E extends Comparable<?>> a<E> naturalOrder() {
        return new a(Ordering.natural());
    }

    public static <E> ImmutableSortedMultiset<E> of() {
        return (ImmutableSortedMultiset<E>) RegularImmutableSortedMultiset.NATURAL_EMPTY_MULTISET;
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    public static ImmutableSortedMultiset of(Comparable r4) {
        return new RegularImmutableSortedMultiset((RegularImmutableSortedSet) ImmutableSortedSet.of(r4), new long[]{0, 1}, 0, 1);
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    public static ImmutableSortedMultiset of(Comparable r3, Comparable r4) {
        return copyOf(Ordering.natural(), Arrays.asList(new Comparable[]{r3, r4}));
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    public static ImmutableSortedMultiset of(Comparable r3, Comparable r4, Comparable r5) {
        return copyOf(Ordering.natural(), Arrays.asList(new Comparable[]{r3, r4, r5}));
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    public static ImmutableSortedMultiset of(Comparable r3, Comparable r4, Comparable r5, Comparable r6) {
        return copyOf(Ordering.natural(), Arrays.asList(new Comparable[]{r3, r4, r5, r6}));
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    public static ImmutableSortedMultiset of(Comparable r3, Comparable r4, Comparable r5, Comparable r6, Comparable r7) {
        return copyOf(Ordering.natural(), Arrays.asList(new Comparable[]{r3, r4, r5, r6, r7}));
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;TE;TE;[TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    public static ImmutableSortedMultiset of(Comparable r3, Comparable r4, Comparable r5, Comparable r6, Comparable r7, Comparable r8, Comparable... r9) {
        ArrayList r0 = Lists.l(r9.length + 6);
        Collections.addAll(r0, new Comparable[]{r3, r4, r5, r6, r7, r8});
        Collections.addAll(r0, r9);
        return copyOf(Ordering.natural(), r0);
    }

    public static <E> a<E> orderedBy(Comparator<E> r1) {
        return new a(r1);
    }

    public static <E extends Comparable<?>> a<E> reverseOrder() {
        return new a(Ordering.natural().reverse());
    }

    @Override // com.google.common.collect.z0, com.google.common.collect.x0
    public final Comparator<? super E> comparator() {
        return elementSet().comparator();
    }

    @Override // com.google.common.collect.ImmutableSortedMultisetFauxverideShim, com.google.common.collect.ImmutableMultiset, com.google.common.collect.k0
    public abstract /* synthetic */ int count(@CheckForNull @CompatibleWith Object r1);

    public ImmutableSortedMultiset<E> descendingMultiset() {
        ImmutableSortedMultiset<E> r0 = this.descendingMultiset;
        if (r0 == null) goto L5;
    L9:
        return r0;
    L5:
        if (isEmpty() == false) goto L7;
        r0 = emptyMultiset(Ordering.from(comparator()).reverse());
    L8:
        this.descendingMultiset = r0;
        goto L9
    L7:
        r0 = new DescendingImmutableSortedMultiset(this);
        goto L8
    }

    public /* bridge */ /* synthetic */ z0 descendingMultiset() {
        return descendingMultiset();
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.k0
    public /* bridge */ /* synthetic */ ImmutableSet elementSet() {
        return elementSet();
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.k0
    public abstract ImmutableSortedSet<E> elementSet();

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.k0
    public /* bridge */ /* synthetic */ NavigableSet elementSet() {
        return elementSet();
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.k0
    public /* bridge */ /* synthetic */ Set elementSet() {
        return elementSet();
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.k0
    public /* bridge */ /* synthetic */ SortedSet elementSet() {
        return elementSet();
    }

    @CheckForNull
    public abstract /* synthetic */ k0.a<E> firstEntry();

    public abstract ImmutableSortedMultiset<E> headMultiset(E r1, BoundType r2);

    /* JADX WARN: Multi-variable type inference failed */
    public /* bridge */ /* synthetic */ z0 headMultiset(Object r1, BoundType r2) {
        return headMultiset(r1, r2);
    }

    @CheckForNull
    public abstract /* synthetic */ k0.a<E> lastEntry();

    @Override // com.google.common.collect.z0
    @CheckForNull
    @DoNotCall
    @Deprecated
    @CanIgnoreReturnValue
    public final k0.a<E> pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.z0
    @CheckForNull
    @DoNotCall
    @Deprecated
    @CanIgnoreReturnValue
    public final k0.a<E> pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.z0
    public ImmutableSortedMultiset<E> subMultiset(E r3, BoundType r4, E r5, BoundType r6) {
        if (comparator().compare(r3, r5) > 0) goto L5;
        boolean r0 = true;
    L6:
        com.google.common.base.o.l(r0, "Expected lowerBound <= upperBound but %s > %s", r3, r5);
        return tailMultiset(r3, r4).headMultiset(r5, r6);
    L5:
        r0 = false;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.z0
    public /* bridge */ /* synthetic */ z0 subMultiset(Object r1, BoundType r2, Object r3, BoundType r4) {
        return subMultiset(r1, r2, r3, r4);
    }

    public abstract ImmutableSortedMultiset<E> tailMultiset(E r1, BoundType r2);

    /* JADX WARN: Multi-variable type inference failed */
    public /* bridge */ /* synthetic */ z0 tailMultiset(Object r1, BoundType r2) {
        return tailMultiset(r1, r2);
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection
    Object writeReplace() {
        return new SerializedForm(this);
    }
}
