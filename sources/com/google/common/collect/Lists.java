package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.AbstractSequentialList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Lists {

    private static class OnePlusArrayList<E> extends AbstractList<E> implements Serializable, RandomAccess {
        private static final long serialVersionUID = 0;

        @ParametricNullness
        final E first;
        final E[] rest;

        OnePlusArrayList(@ParametricNullness E r1, E[] r2) {
            this.first = r1;
            this.rest = (E[]) ((Object[]) com.google.common.base.o.p(r2));
        }

        @Override // java.util.AbstractList, java.util.List
        @ParametricNullness
        public E get(int r2) {
            com.google.common.base.o.n(r2, size());
            if (r2 != 0) goto L6;
            return this.first;
        L6:
            return this.rest[r2 - 1];
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return com.google.common.math.c.f(this.rest.length, 1);
        }
    }

    private static final class StringAsImmutableList extends ImmutableList<Character> {
        private final String string;

        StringAsImmutableList(String r1) {
            this.string = r1;
        }

        @Override // java.util.List
        public Character get(int r2) {
            com.google.common.base.o.n(r2, size());
            return Character.valueOf(this.string.charAt(r2));
        }

        @Override // java.util.List
        public /* bridge */ /* synthetic */ Object get(int r1) {
            return get(r1);
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public int indexOf(@CheckForNull Object r2) {
            if ((r2 instanceof Character) == true) goto L7;
            return -1;
        L7:
            return this.string.indexOf(((Character) r2).charValue());
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return false;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public int lastIndexOf(@CheckForNull Object r2) {
            if ((r2 instanceof Character) == true) goto L7;
            return -1;
        L7:
            return this.string.lastIndexOf(((Character) r2).charValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.string.length();
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public ImmutableList<Character> subList(int r2, int r3) {
            com.google.common.base.o.u(r2, r3, size());
            return Lists.b(this.string.substring(r2, r3));
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ List subList(int r1, int r2) {
            return subList(r1, r2);
        }
    }

    private static class TransformingRandomAccessList<F, T> extends AbstractList<T> implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;
        final List<F> fromList;
        final com.google.common.base.g<? super F, ? extends T> function;

        class a extends f1<F, T> {
            final /* synthetic */ TransformingRandomAccessList b;

            a(TransformingRandomAccessList r1, ListIterator r2) {
                this.b = r1;
                super(r2);
            }

            @Override // com.google.common.collect.e1
            T a(F r2) {
                return this.b.function.apply(r2);
            }
        }

        TransformingRandomAccessList(List<F> r1, com.google.common.base.g<? super F, ? extends T> r2) {
            this.fromList = (List) com.google.common.base.o.p(r1);
            this.function = (com.google.common.base.g) com.google.common.base.o.p(r2);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            this.fromList.clear();
        }

        @Override // java.util.AbstractList, java.util.List
        @ParametricNullness
        public T get(int r3) {
            return this.function.apply(this.fromList.get(r3));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.fromList.isEmpty();
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator<T> iterator() {
            return listIterator();
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<T> listIterator(int r3) {
            return new a(this, this.fromList.listIterator(r3));
        }

        @Override // java.util.AbstractList, java.util.List
        public T remove(int r3) {
            return this.function.apply(this.fromList.remove(r3));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.fromList.size();
        }
    }

    private static class TransformingSequentialList<F, T> extends AbstractSequentialList<T> implements Serializable {
        private static final long serialVersionUID = 0;
        final List<F> fromList;
        final com.google.common.base.g<? super F, ? extends T> function;

        class a extends f1<F, T> {
            final /* synthetic */ TransformingSequentialList b;

            a(TransformingSequentialList r1, ListIterator r2) {
                this.b = r1;
                super(r2);
            }

            @Override // com.google.common.collect.e1
            @ParametricNullness
            T a(@ParametricNullness F r2) {
                return this.b.function.apply(r2);
            }
        }

        TransformingSequentialList(List<F> r1, com.google.common.base.g<? super F, ? extends T> r2) {
            this.fromList = (List) com.google.common.base.o.p(r1);
            this.function = (com.google.common.base.g) com.google.common.base.o.p(r2);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            this.fromList.clear();
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<T> listIterator(int r3) {
            return new a(this, this.fromList.listIterator(r3));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.fromList.size();
        }
    }

    private static class TwoPlusArrayList<E> extends AbstractList<E> implements Serializable, RandomAccess {
        private static final long serialVersionUID = 0;

        @ParametricNullness
        final E first;
        final E[] rest;

        @ParametricNullness
        final E second;

        TwoPlusArrayList(@ParametricNullness E r1, @ParametricNullness E r2, E[] r3) {
            this.first = r1;
            this.second = r2;
            this.rest = (E[]) ((Object[]) com.google.common.base.o.p(r3));
        }

        @Override // java.util.AbstractList, java.util.List
        @ParametricNullness
        public E get(int r2) {
            if (r2 == 0) goto L10;
            if (r2 == 1) goto L8;
            com.google.common.base.o.n(r2, size());
            return this.rest[r2 - 2];
        L8:
            return this.second;
        L10:
            return this.first;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return com.google.common.math.c.f(this.rest.length, 2);
        }
    }

    public static <E> List<E> a(@ParametricNullness E r1, E[] r2) {
        return new OnePlusArrayList(r1, r2);
    }

    public static ImmutableList<Character> b(String r1) {
        return new StringAsImmutableList((String) com.google.common.base.o.p(r1));
    }

    @VisibleForTesting
    static int c(int r4) {
        m.b(r4, "arraySize");
        return Ints.k((((long) r4) + 5) + ((long) (r4 / 10)));
    }

    static boolean d(List<?> r6, @CheckForNull Object r7) {
        if (r7 != com.google.common.base.o.p(r6)) goto L6;
        return true;
    L6:
        if ((r7 instanceof List) == true) goto L8;
        return false;
    L8:
        List r8 = (List) r7;
        int r0 = r6.size();
        if (r0 == r8.size()) goto L12;
        return false;
    L12:
        if ((r6 instanceof RandomAccess) == false) goto L23;
        if ((r8 instanceof RandomAccess) == false) goto L23;
        int r3 = 0;
    L16:
        if (r3 >= r0) goto L21;
        if (com.google.common.base.l.a(r6.get(r3), r8.get(r3)) == false) goto L19;
        r3 = r3 + 1;
        goto L16
    L19:
        return false;
    L21:
        return true;
    L23:
        return Iterators.g(r6.iterator(), r8.iterator());
    }

    static int e(List<?> r1, @CheckForNull Object r2) {
        if ((r1 instanceof RandomAccess) == true) goto L5;
        ListIterator<?> r3 = r1.listIterator();
    L8:
        if (r3.hasNext() == false) goto L13;
        if (com.google.common.base.l.a(r2, r3.next()) == false) goto L8;
        return r3.previousIndex();
    L13:
        return -1;
    L5:
        return f(r1, r2);
    }

    private static int f(List<?> r3, @CheckForNull Object r4) {
        int r0 = r3.size();
        int r1 = 0;
        if (r4 != null) goto L9;
    L4:
        if (r1 >= r0) goto L14;
        if (r3.get(r1) == null) goto L7;
        r1 = r1 + 1;
        goto L4
    L7:
        return r1;
    L14:
        return -1;
    L9:
        if (r1 >= r0) goto L20;
        if (r4.equals(r3.get(r1)) == true) goto L12;
        r1 = r1 + 1;
        goto L9
    L12:
        return r1;
    L20:
        return -1;
    }

    static int g(List<?> r1, @CheckForNull Object r2) {
        if ((r1 instanceof RandomAccess) == true) goto L5;
        ListIterator<?> r3 = r1.listIterator(r1.size());
    L8:
        if (r3.hasPrevious() == false) goto L13;
        if (com.google.common.base.l.a(r2, r3.previous()) == false) goto L8;
        return r3.nextIndex();
    L13:
        return -1;
    L5:
        return h(r1, r2);
    }

    private static int h(List<?> r2, @CheckForNull Object r3) {
        if (r3 != null) goto L9;
        int r4 = r2.size() - 1;
    L4:
        if (r4 < 0) goto L15;
        if (r2.get(r4) == null) goto L7;
        r4 = r4 - 1;
        goto L4
    L7:
        return r4;
    L15:
        return -1;
    L9:
        int r0 = r2.size() - 1;
    L10:
        if (r0 < 0) goto L21;
        if (r3.equals(r2.get(r0)) == true) goto L13;
        r0 = r0 - 1;
        goto L10
    L13:
        return r0;
    L21:
        return -1;
    }

    @GwtCompatible
    public static <E> ArrayList<E> i() {
        return new ArrayList();
    }

    @GwtCompatible
    public static <E> ArrayList<E> j(Iterable<? extends E> r1) {
        com.google.common.base.o.p(r1);
        if ((r1 instanceof Collection) == false) goto L6;
        return new ArrayList((Collection) r1);
    L6:
        return k(r1.iterator());
    }

    @GwtCompatible
    public static <E> ArrayList<E> k(Iterator<? extends E> r1) {
        ArrayList<E> r0 = i();
        Iterators.a(r0, r1);
        return r0;
    }

    @GwtCompatible
    public static <E> ArrayList<E> l(int r1) {
        m.b(r1, "initialArraySize");
        return new ArrayList(r1);
    }

    @GwtCompatible
    public static <E> ArrayList<E> m(int r1) {
        return new ArrayList(c(r1));
    }

    public static <F, T> List<T> n(List<F> r1, com.google.common.base.g<? super F, ? extends T> r2) {
        if ((r1 instanceof RandomAccess) == false) goto L6;
        return new TransformingRandomAccessList(r1, r2);
    L6:
        return new TransformingSequentialList(r1, r2);
    }
}
