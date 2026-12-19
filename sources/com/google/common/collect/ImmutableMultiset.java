package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.CompatibleWith;
import com.google.errorprone.annotations.DoNotCall;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ImmutableMultiset<E> extends ImmutableMultisetGwtSerializationDependencies<E> implements k0<E> {

    @CheckForNull
    @LazyInit
    private transient ImmutableList<E> asList;

    @CheckForNull
    @LazyInit
    private transient ImmutableSet<k0.a<E>> entrySet;

    private final class EntrySet extends IndexedImmutableSet<k0.a<E>> {
        private static final long serialVersionUID = 0;
        final /* synthetic */ ImmutableMultiset this$0;

        private EntrySet(ImmutableMultiset r1) {
            this.this$0 = r1;
        }

        /* synthetic */ EntrySet(ImmutableMultiset r1, a r2) {
            this(r1);
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object r4) {
            if ((r4 instanceof k0.a) == false) goto L11;
            k0.a r5 = (k0.a) r4;
            if (r5.getCount() > 0) goto L8;
            return false;
        L8:
            if (this.this$0.count(r5.getElement()) != r5.getCount()) goto L12;
            return true;
        L12:
            return false;
        L11:
            return false;
        }

        @Override // com.google.common.collect.IndexedImmutableSet
        k0.a<E> get(int r2) {
            return this.this$0.getEntry(r2);
        }

        @Override // com.google.common.collect.IndexedImmutableSet
        /* bridge */ /* synthetic */ Object get(int r1) {
            return get(r1);
        }

        @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return this.this$0.hashCode();
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return this.this$0.isPartialView();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.this$0.elementSet().size();
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        @GwtIncompatible
        Object writeReplace() {
            return new EntrySetSerializedForm(this.this$0);
        }
    }

    @GwtIncompatible
    static class EntrySetSerializedForm<E> implements Serializable {
        final ImmutableMultiset<E> multiset;

        EntrySetSerializedForm(ImmutableMultiset<E> r1) {
            this.multiset = r1;
        }

        Object readResolve() {
            return this.multiset.entrySet();
        }
    }

    class a extends h1<E> {
        int a;

        @CheckForNull
        E b;
        final /* synthetic */ Iterator c;

        a(ImmutableMultiset r1, Iterator r2) {
            this.c = r2;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.a <= 0) goto L5;
        L8:
            return true;
        L5:
            if (this.c.hasNext() == true) goto L8;
            return false;
        }

        @Override // java.util.Iterator
        public E next() {
            if (this.a > 0) goto L5;
            k0.a r0 = (k0.a) this.c.next();
            this.b = (E) r0.getElement();
            this.a = r0.getCount();
        L5:
            this.a--;
            E r1 = this.b;
            Objects.requireNonNull(r1);
            return r1;
        }
    }

    public static class b<E> extends ImmutableCollection.b<E> {

        @CheckForNull
        n0<E> a;
        boolean b;
        boolean c;

        public b() {
            this(4);
        }

        b(int r1) {
            this.a = n0.c(r1);
        }

        b(boolean r1) {
        }

        @CheckForNull
        static <T> n0<T> l(Iterable<T> r1) {
            if ((r1 instanceof RegularImmutableMultiset) == false) goto L7;
            return ((RegularImmutableMultiset) r1).contents;
        L7:
            if ((r1 instanceof AbstractMapBasedMultiset) == true) goto L9;
            return null;
        L9:
            return ((AbstractMapBasedMultiset) r1).backingMap;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableCollection.b
        @CanIgnoreReturnValue
        public /* bridge */ /* synthetic */ ImmutableCollection.b a(Object r1) {
            return f(r1);
        }

        @CanIgnoreReturnValue
        public b<E> f(E r2) {
            return j(r2, 1);
        }

        @CanIgnoreReturnValue
        public b<E> g(E... r1) {
            super.b(r1);
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @CanIgnoreReturnValue
        public b<E> h(Iterable<? extends E> r4) {
            Objects.requireNonNull(this.a);
            if ((r4 instanceof k0) == false) goto L13;
            k0 r5 = Multisets.d(r4);
            n0 r0 = l(r5);
            if (r0 == null) goto L9;
            n0<E> r6 = this.a;
            r6.d(Math.max(r6.C(), r0.C()));
            int r7 = r0.e();
        L7:
            if (r7 < 0) goto L14;
            j(r0.i(r7), r0.k(r7));
            r7 = r0.s(r7);
        L14:
            return this;
        L9:
            Set<k0.a<E>> r1 = r5.entrySet();
            n0<E> r2 = this.a;
            r2.d(Math.max(r2.C(), r1.size()));
            Iterator<k0.a<E>> r8 = r5.entrySet().iterator();
        L11:
            if (r8.hasNext() == false) goto L14;
            k0.a<E> r3 = r8.next();
            j(r3.getElement(), r3.getCount());
            goto L11
        L13:
            super.c(r4);
            goto L14
        }

        @CanIgnoreReturnValue
        public b<E> i(Iterator<? extends E> r1) {
            super.d(r1);
            return this;
        }

        @CanIgnoreReturnValue
        public b<E> j(E r4, int r5) {
            Objects.requireNonNull(this.a);
            if (r5 != 0) goto L6;
            return this;
        L6:
            if (this.b == false) goto L8;
            this.a = new n0(this.a);
            this.c = false;
        L8:
            this.b = false;
            com.google.common.base.o.p(r4);
            n0<E> r0 = this.a;
            r0.u(r4, r5 + r0.f(r4));
            return this;
        }

        public ImmutableMultiset<E> k() {
            Objects.requireNonNull(this.a);
            if (this.a.C() != 0) goto L7;
            return ImmutableMultiset.of();
        L7:
            if (this.c == false) goto L9;
            this.a = new n0(this.a);
            this.c = false;
        L9:
            this.b = true;
            return new RegularImmutableMultiset(this.a);
        }
    }

    ImmutableMultiset() {
    }

    public static <E> b<E> builder() {
        return new b();
    }

    private static <E> ImmutableMultiset<E> copyFromElements(E... r1) {
        return new b().g(r1).k();
    }

    static <E> ImmutableMultiset<E> copyFromEntries(Collection<? extends k0.a<? extends E>> r3) {
        b r0 = new b(r3.size());
        Iterator<? extends k0.a<? extends E>> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L7;
        k0.a<? extends E> r1 = r4.next();
        r0.j(r1.getElement(), r1.getCount());
        goto L4
    L7:
        return r0.k();
    }

    public static <E> ImmutableMultiset<E> copyOf(Iterable<? extends E> r2) {
        if ((r2 instanceof ImmutableMultiset) == false) goto L7;
        ImmutableMultiset<E> r0 = (ImmutableMultiset) r2;
        if (r0.isPartialView() == true) goto L7;
        return r0;
    L7:
        b r1 = new b(Multisets.h(r2));
        r1.h(r2);
        return r1.k();
    }

    public static <E> ImmutableMultiset<E> copyOf(Iterator<? extends E> r1) {
        return new b().i(r1).k();
    }

    public static <E> ImmutableMultiset<E> copyOf(E[] r0) {
        return copyFromElements(r0);
    }

    private ImmutableSet<k0.a<E>> createEntrySet() {
        if (isEmpty() == false) goto L6;
        return ImmutableSet.of();
    L6:
        return new EntrySet(this, null);
    }

    public static <E> ImmutableMultiset<E> of() {
        return RegularImmutableMultiset.EMPTY;
    }

    public static <E> ImmutableMultiset<E> of(E r2) {
        return copyFromElements(new Object[]{r2});
    }

    public static <E> ImmutableMultiset<E> of(E r2, E r3) {
        return copyFromElements(new Object[]{r2, r3});
    }

    public static <E> ImmutableMultiset<E> of(E r2, E r3, E r4) {
        return copyFromElements(new Object[]{r2, r3, r4});
    }

    public static <E> ImmutableMultiset<E> of(E r2, E r3, E r4, E r5) {
        return copyFromElements(new Object[]{r2, r3, r4, r5});
    }

    public static <E> ImmutableMultiset<E> of(E r2, E r3, E r4, E r5, E r6) {
        return copyFromElements(new Object[]{r2, r3, r4, r5, r6});
    }

    public static <E> ImmutableMultiset<E> of(E r1, E r2, E r3, E r4, E r5, E r6, E... r7) {
        return new b().f(r1).f(r2).f(r3).f(r4).f(r5).f(r6).g(r7).k();
    }

    @Override // com.google.common.collect.k0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final int add(E r1, int r2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableCollection
    public ImmutableList<E> asList() {
        ImmutableList<E> r0 = this.asList;
        if (r0 != null) goto L6;
        ImmutableList<E> r1 = super.asList();
        this.asList = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object r1) {
        if (count(r1) <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.google.common.collect.ImmutableCollection
    @GwtIncompatible
    int copyIntoArray(Object[] r5, int r6) {
        h1<k0.a<E>> r0 = entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        k0.a<E> r1 = r0.next();
        Arrays.fill(r5, r6, r1.getCount() + r6, r1.getElement());
        r6 = r6 + r1.getCount();
        goto L4
    L6:
        return r6;
    }

    public abstract /* synthetic */ int count(@CheckForNull @CompatibleWith Object r1);

    public abstract ImmutableSet<E> elementSet();

    public /* bridge */ /* synthetic */ Set elementSet() {
        return elementSet();
    }

    @Override // com.google.common.collect.k0
    public ImmutableSet<k0.a<E>> entrySet() {
        ImmutableSet<k0.a<E>> r0 = this.entrySet;
        if (r0 != null) goto L6;
        ImmutableSet<k0.a<E>> r1 = createEntrySet();
        this.entrySet = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.google.common.collect.k0
    public /* bridge */ /* synthetic */ Set entrySet() {
        return entrySet();
    }

    @Override // java.util.Collection, com.google.common.collect.k0
    public boolean equals(@CheckForNull Object r1) {
        return Multisets.f(this, r1);
    }

    abstract k0.a<E> getEntry(int r1);

    @Override // java.util.Collection, com.google.common.collect.k0
    public int hashCode() {
        return Sets.b(entrySet());
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public h1<E> iterator() {
        return new a(this, entrySet().iterator());
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }

    @Override // com.google.common.collect.k0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final int remove(@CheckForNull Object r1, int r2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.k0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final int setCount(E r1, int r2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.k0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final boolean setCount(E r1, int r2, int r3) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return entrySet().toString();
    }

    @Override // com.google.common.collect.ImmutableCollection
    @GwtIncompatible
    abstract Object writeReplace();
}
