package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Multisets {

    static class ImmutableEntry<E> extends b<E> implements Serializable {
        private static final long serialVersionUID = 0;
        private final int count;

        @ParametricNullness
        private final E element;

        ImmutableEntry(@ParametricNullness E r1, int r2) {
            this.element = r1;
            this.count = r2;
            m.b(r2, "count");
        }

        @Override // com.google.common.collect.k0.a
        public final int getCount() {
            return this.count;
        }

        @Override // com.google.common.collect.k0.a
        @ParametricNullness
        public final E getElement() {
            return this.element;
        }

        @CheckForNull
        public ImmutableEntry<E> nextInBucket() {
            return null;
        }
    }

    static class UnmodifiableMultiset<E> extends y<E> implements Serializable {
        private static final long serialVersionUID = 0;
        final k0<? extends E> delegate;

        @CheckForNull
        transient Set<E> elementSet;

        @CheckForNull
        transient Set<k0.a<E>> entrySet;

        UnmodifiableMultiset(k0<? extends E> r1) {
            this.delegate = r1;
        }

        @Override // com.google.common.collect.y, com.google.common.collect.k0
        public int add(@ParametricNullness E r1, int r2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.s, java.util.Collection, java.util.Queue
        public boolean add(@ParametricNullness E r1) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.s, java.util.Collection
        public boolean addAll(Collection<? extends E> r1) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.s, java.util.Collection, java.util.Set
        public void clear() {
            throw new UnsupportedOperationException();
        }

        Set<E> createElementSet() {
            return Collections.unmodifiableSet(this.delegate.elementSet());
        }

        @Override // com.google.common.collect.y, com.google.common.collect.s, com.google.common.collect.z
        protected k0<E> delegate() {
            return this.delegate;
        }

        @Override // com.google.common.collect.y, com.google.common.collect.s, com.google.common.collect.z
        protected /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.y, com.google.common.collect.s, com.google.common.collect.z
        protected /* bridge */ /* synthetic */ Collection delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.y, com.google.common.collect.k0
        public Set<E> elementSet() {
            Set<E> r0 = this.elementSet;
            if (r0 != null) goto L6;
            Set<E> r1 = createElementSet();
            this.elementSet = r1;
            return r1;
        L6:
            return r0;
        }

        @Override // com.google.common.collect.y, com.google.common.collect.k0
        public Set<k0.a<E>> entrySet() {
            Set<k0.a<E>> r0 = this.entrySet;
            if (r0 != null) goto L6;
            Set<k0.a<E>> r1 = Collections.unmodifiableSet(this.delegate.entrySet());
            this.entrySet = r1;
            return r1;
        L6:
            return r0;
        }

        @Override // com.google.common.collect.s, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return Iterators.x(this.delegate.iterator());
        }

        @Override // com.google.common.collect.y, com.google.common.collect.k0
        public int remove(@CheckForNull Object r1, int r2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.s, java.util.Collection, java.util.Set
        public boolean remove(@CheckForNull Object r1) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.s, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> r1) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.s, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> r1) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.y, com.google.common.collect.k0
        public int setCount(@ParametricNullness E r1, int r2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.y, com.google.common.collect.k0
        public boolean setCount(@ParametricNullness E r1, int r2, int r3) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    class a<E> extends e1<k0.a<E>, E> {
        a(Iterator r1) {
            super(r1);
        }

        @Override // com.google.common.collect.e1
        @ParametricNullness
        /* bridge */ /* synthetic */ Object a(Object r1) {
            return b((k0.a) r1);
        }

        @ParametricNullness
        E b(k0.a<E> r1) {
            return r1.getElement();
        }
    }

    static abstract class b<E> implements k0.a<E> {
        b() {
        }

        public boolean equals(@CheckForNull Object r4) {
            if ((r4 instanceof k0.a) == false) goto L10;
            k0.a r5 = (k0.a) r4;
            if (getCount() == r5.getCount()) goto L7;
            return false;
        L7:
            if (com.google.common.base.l.a(getElement(), r5.getElement()) == false) goto L12;
            return true;
        L12:
            return false;
        L10:
            return false;
        }

        public int hashCode() {
            E r0 = getElement();
            if (r0 != null) goto L5;
            int r1 = 0;
        L7:
            return r1 ^ getCount();
        L5:
            r1 = r0.hashCode();
            goto L7
        }

        @Override // com.google.common.collect.k0.a
        public String toString() {
            String r0 = String.valueOf(getElement());
            int r1 = getCount();
            if (r1 == 1) goto L7;
            StringBuilder r3 = new StringBuilder(r0.length() + 14);
            r3.append(r0);
            r3.append(" x ");
            r3.append(r1);
            return r3.toString();
        L7:
            return r0;
        }
    }

    static abstract class c<E> extends Sets.a<E> {
        c() {
        }

        abstract k0<E> a();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object r2) {
            return a().contains(r2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> r2) {
            return a().containsAll(r2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return a().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@CheckForNull Object r3) {
            if (a().remove(r3, Integer.MAX_VALUE) <= 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return a().entrySet().size();
        }
    }

    static abstract class d<E> extends Sets.a<k0.a<E>> {
        d() {
        }

        abstract k0<E> a();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object r4) {
            if ((r4 instanceof k0.a) == false) goto L11;
            k0.a r5 = (k0.a) r4;
            if (r5.getCount() > 0) goto L8;
            return false;
        L8:
            if (a().count(r5.getElement()) != r5.getCount()) goto L12;
            return true;
        L12:
            return false;
        L11:
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@CheckForNull Object r4) {
            if ((r4 instanceof k0.a) == false) goto L8;
            k0.a r5 = (k0.a) r4;
            Object r0 = r5.getElement();
            int r6 = r5.getCount();
            if (r6 == 0) goto L8;
            return a().setCount(r0, r6, 0);
        L8:
            return false;
        }
    }

    static final class e<E> implements Iterator<E> {
        private final k0<E> a;
        private final Iterator<k0.a<E>> b;

        @CheckForNull
        private k0.a<E> c;
        private int d;
        private int f;
        private boolean g;

        e(k0<E> r1, Iterator<k0.a<E>> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.d <= 0) goto L5;
        L8:
            return true;
        L5:
            if (this.b.hasNext() == true) goto L8;
            return false;
        }

        @Override // java.util.Iterator
        @ParametricNullness
        public E next() {
            if (hasNext() == false) goto L10;
            if (this.d != 0) goto L7;
            k0.a<E> r0 = this.b.next();
            this.c = r0;
            int r1 = r0.getCount();
            this.d = r1;
            this.f = r1;
        L7:
            this.d--;
            this.g = true;
            k0.a<E> r2 = this.c;
            Objects.requireNonNull(r2);
            return r2.getElement();
        L10:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            m.e(this.g);
            if (this.f != 1) goto L5;
            this.b.remove();
        L6:
            this.f--;
            this.g = false;
            return;
        L5:
            k0<E> r0 = this.a;
            k0.a<E> r2 = this.c;
            Objects.requireNonNull(r2);
            r0.remove(r2.getElement());
            goto L6
        }
    }

    private static <E> boolean a(k0<E> r1, AbstractMapBasedMultiset<? extends E> r2) {
        if (r2.isEmpty() == false) goto L6;
        return false;
    L6:
        r2.addTo(r1);
        return true;
    }

    private static <E> boolean b(k0<E> r2, k0<? extends E> r3) {
        if ((r3 instanceof AbstractMapBasedMultiset) == false) goto L7;
        return a(r2, (AbstractMapBasedMultiset) r3);
    L7:
        if (r3.isEmpty() == false) goto L10;
        return false;
    L10:
        Iterator<k0.a<? extends E>> r4 = r3.entrySet().iterator();
    L12:
        if (r4.hasNext() == false) goto L14;
        k0.a<? extends E> r0 = r4.next();
        r2.add(r0.getElement(), r0.getCount());
        goto L12
    L14:
        return true;
    }

    static <E> boolean c(k0<E> r1, Collection<? extends E> r2) {
        com.google.common.base.o.p(r1);
        com.google.common.base.o.p(r2);
        if ((r2 instanceof k0) == false) goto L7;
        return b(r1, d(r2));
    L7:
        if (r2.isEmpty() == false) goto L11;
        return false;
    L11:
        return Iterators.a(r1, r2.iterator());
    }

    static <T> k0<T> d(Iterable<T> r0) {
        return (k0) r0;
    }

    static <E> Iterator<E> e(Iterator<k0.a<E>> r1) {
        return new a(r1);
    }

    static boolean f(k0<?> r4, @CheckForNull Object r5) {
        if (r5 != r4) goto L6;
        return true;
    L6:
        if ((r5 instanceof k0) == false) goto L19;
        k0 r6 = (k0) r5;
        if (r4.size() != r6.size()) goto L19;
        if (r4.entrySet().size() != r6.entrySet().size()) goto L19;
        Iterator r7 = r6.entrySet().iterator();
    L14:
        if (r7.hasNext() == false) goto L18;
        k0.a r1 = (k0.a) r7.next();
        if (r4.count(r1.getElement()) == r1.getCount()) goto L14;
        return false;
    L18:
        return true;
    L19:
        return false;
    }

    public static <E> k0.a<E> g(@ParametricNullness E r1, int r2) {
        return new ImmutableEntry(r1, r2);
    }

    static int h(Iterable<?> r1) {
        if ((r1 instanceof k0) == true) goto L5;
        return 11;
    L5:
        return ((k0) r1).elementSet().size();
    }

    static <E> Iterator<E> i(k0<E> r2) {
        return new e(r2, r2.entrySet().iterator());
    }

    static int j(k0<?> r4) {
        Iterator<k0.a<?>> r5 = r4.entrySet().iterator();
        long r0 = 0;
    L4:
        if (r5.hasNext() == false) goto L7;
        r0 = r0 + ((long) r5.next().getCount());
        goto L4
    L7:
        return Ints.k(r0);
    }

    static boolean k(k0<?> r1, Collection<?> r2) {
        if ((r2 instanceof k0) == false) goto L6;
        r2 = ((k0) r2).elementSet();
    L6:
        return r1.elementSet().removeAll(r2);
    }

    static boolean l(k0<?> r1, Collection<?> r2) {
        com.google.common.base.o.p(r2);
        if ((r2 instanceof k0) == false) goto L6;
        r2 = ((k0) r2).elementSet();
    L6:
        return r1.elementSet().retainAll(r2);
    }

    static <E> int m(k0<E> r1, @ParametricNullness E r2, int r3) {
        m.b(r3, "count");
        int r0 = r1.count(r2);
        int r4 = r3 - r0;
        if (r4 <= 0) goto L5;
        r1.add(r2, r4);
    L7:
        return r0;
    L5:
        if (r4 >= 0) goto L7;
        r1.remove(r2, -r4);
        goto L7
    }

    static <E> boolean n(k0<E> r1, @ParametricNullness E r2, int r3, int r4) {
        m.b(r3, "oldCount");
        m.b(r4, "newCount");
        if (r1.count(r2) != r3) goto L6;
        r1.setCount(r2, r4);
        return true;
    L6:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <E> k0<E> o(k0<? extends E> r1) {
        if ((r1 instanceof UnmodifiableMultiset) == false) goto L5;
    L9:
        return r1;
    L5:
        if ((r1 instanceof ImmutableMultiset) == true) goto L9;
        return new UnmodifiableMultiset((k0) com.google.common.base.o.p(r1));
    }

    @Beta
    public static <E> z0<E> p(z0<E> r1) {
        return new UnmodifiableSortedMultiset((z0) com.google.common.base.o.p(r1));
    }
}
