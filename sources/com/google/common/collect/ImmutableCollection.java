package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotCall;
import com.google.errorprone.annotations.DoNotMock;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@DoNotMock
@ElementTypesAreNonnullByDefault
public abstract class ImmutableCollection<E> extends AbstractCollection<E> implements Serializable {
    private static final Object[] EMPTY_ARRAY = null;

    static abstract class a<E> extends b<E> {
        Object[] a;
        int b;
        boolean c;

        a(int r2) {
            m.b(r2, "initialCapacity");
            this.a = new Object[r2];
            this.b = 0;
        }

        private void h(int r4) {
            Object[] r0 = this.a;
            if (r0.length >= r4) goto L7;
            this.a = Arrays.copyOf(r0, b.e(r0.length, r4));
        L5:
            this.c = false;
            return;
        L7:
            if (this.c == false) goto L10;
            this.a = (Object[]) r0.clone();
            goto L5
        }

        @Override // com.google.common.collect.ImmutableCollection.b
        @CanIgnoreReturnValue
        public b<E> b(E... r2) {
            g(r2, r2.length);
            return this;
        }

        @CanIgnoreReturnValue
        public a<E> f(E r4) {
            com.google.common.base.o.p(r4);
            h(this.b + 1);
            Object[] r0 = this.a;
            int r1 = this.b;
            this.b = r1 + 1;
            r0[r1] = r4;
            return this;
        }

        final void g(Object[] r4, int r5) {
            m0.c(r4, r5);
            h(this.b + r5);
            System.arraycopy(r4, 0, this.a, this.b, r5);
            this.b += r5;
        }
    }

    @DoNotMock
    public static abstract class b<E> {
        b() {
        }

        static int e(int r1, int r2) {
            if (r2 < 0) goto L10;
            int r3 = (r1 + (r1 >> 1)) + 1;
            if (r3 >= r2) goto L6;
            r3 = Integer.highestOneBit(r2 - 1) << 1;
        L6:
            if (r3 >= 0) goto L11;
            return Integer.MAX_VALUE;
        L11:
            return r3;
        L10:
            throw new AssertionError("cannot store more than MAX_VALUE elements");
        }

        @CanIgnoreReturnValue
        public abstract b<E> a(E r1);

        @CanIgnoreReturnValue
        public b<E> b(E... r4) {
            int r0 = r4.length;
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L5;
            a(r4[r1]);
            r1 = r1 + 1;
            goto L3
        L5:
            return this;
        }

        @CanIgnoreReturnValue
        public b<E> c(Iterable<? extends E> r2) {
            Iterator<? extends E> r3 = r2.iterator();
        L4:
            if (r3.hasNext() == false) goto L6;
            a(r3.next());
            goto L4
        L6:
            return this;
        }

        @CanIgnoreReturnValue
        public b<E> d(Iterator<? extends E> r2) {
        L3:
            if (r2.hasNext() == false) goto L5;
            a(r2.next());
            goto L3
        L5:
            return this;
        }
    }

    static {
        EMPTY_ARRAY = new Object[0];
    }

    ImmutableCollection() {
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final boolean add(E r1) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final boolean addAll(Collection<? extends E> r1) {
        throw new UnsupportedOperationException();
    }

    public ImmutableList<E> asList() {
        if (isEmpty() == false) goto L6;
        return ImmutableList.of();
    L6:
        return ImmutableList.asImmutableList(toArray());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @DoNotCall
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public abstract boolean contains(@CheckForNull Object r1);

    @CanIgnoreReturnValue
    int copyIntoArray(Object[] r4, int r5) {
        h1<E> r0 = iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r4[r5] = r0.next();
        r5 = r5 + 1;
        goto L4
    L6:
        return r5;
    }

    @CheckForNull
    Object[] internalArray() {
        return null;
    }

    int internalArrayEnd() {
        throw new UnsupportedOperationException();
    }

    int internalArrayStart() {
        throw new UnsupportedOperationException();
    }

    abstract boolean isPartialView();

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public abstract h1<E> iterator();

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final boolean remove(@CheckForNull Object r1) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final boolean removeAll(Collection<?> r1) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final boolean retainAll(Collection<?> r1) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(EMPTY_ARRAY);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    public final <T> T[] toArray(T[] r4) {
        com.google.common.base.o.p(r4);
        int r0 = size();
        if (r4.length >= r0) goto L10;
        Object[] r1 = internalArray();
        if (r1 != null) goto L7;
        r4 = (T[]) m0.e(r4, r0);
    L12:
        copyIntoArray(r4, 0);
        return r4;
    L7:
        return (T[]) q0.a(r1, internalArrayStart(), internalArrayEnd(), r4);
    L10:
        if (r4.length <= r0) goto L12;
        r4[r0] = null;
        goto L12
    }

    Object writeReplace() {
        return new ImmutableList.SerializedForm(toArray());
    }
}
