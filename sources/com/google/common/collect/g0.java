package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class g0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    class a<T> extends r<T> {
        final /* synthetic */ Iterable b;
        final /* synthetic */ com.google.common.base.p c;

        a(Iterable r1, com.google.common.base.p r2) {
            this.b = r1;
            this.c = r2;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return Iterators.k(this.b.iterator(), this.c);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class b<T> extends r<T> {
        final /* synthetic */ Iterable b;
        final /* synthetic */ com.google.common.base.g c;

        b(Iterable r1, com.google.common.base.g r2) {
            this.b = r1;
            this.c = r2;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return Iterators.w(this.b.iterator(), this.c);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class c<T> extends r<T> {
        final /* synthetic */ Iterable b;
        final /* synthetic */ int c;

        class a implements Iterator<T> {
            boolean a;
            final /* synthetic */ Iterator b;

            a(c r1, Iterator r2) {
                this.b = r2;
                this.a = true;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.b.hasNext();
            }

            @Override // java.util.Iterator
            @ParametricNullness
            public T next() {
                T r0 = (T) this.b.next();
                this.a = false;
                return r0;
            }

            @Override // java.util.Iterator
            public void remove() {
                m.e(!this.a);
                this.b.remove();
            }
        }

        c(Iterable r1, int r2) {
            this.b = r1;
            this.c = r2;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            Iterable r0 = this.b;
            if ((r0 instanceof List) == false) goto L6;
            List r1 = (List) r0;
            return r1.subList(Math.min(r1.size(), this.c), r1.size()).iterator();
        L6:
            Iterator<T> r2 = r0.iterator();
            Iterators.b(r2, this.c);
            return new a(this, r2);
        }
    }

    @CanIgnoreReturnValue
    public static <T> boolean a(Collection<T> r1, Iterable<? extends T> r2) {
        if ((r2 instanceof Collection) == false) goto L7;
        return r1.addAll((Collection) r2);
    L7:
        return Iterators.a(r1, ((Iterable) com.google.common.base.o.p(r2)).iterator());
    }

    private static <E> Collection<E> b(Iterable<E> r1) {
        if ((r1 instanceof Collection) == false) goto L6;
        return (Collection) r1;
    L6:
        return Lists.k(r1.iterator());
    }

    public static <T> Iterable<T> c(Iterable<? extends T> r0, Iterable<? extends T> r1) {
        return r.a(r0, r1);
    }

    public static <T> Iterable<T> d(Iterable<T> r1, com.google.common.base.p<? super T> r2) {
        com.google.common.base.o.p(r1);
        com.google.common.base.o.p(r2);
        return new a(r1, r2);
    }

    @ParametricNullness
    public static <T> T e(Iterable<? extends T> r0, @ParametricNullness T r1) {
        return (T) Iterators.m(r0.iterator(), r1);
    }

    @ParametricNullness
    public static <T> T f(Iterable<T> r1) {
        if ((r1 instanceof List) == false) goto L11;
        List r2 = (List) r1;
        if (r2.isEmpty() == true) goto L9;
        return (T) g(r2);
    L9:
        throw new NoSuchElementException();
    L11:
        return (T) Iterators.l(r1.iterator());
    }

    @ParametricNullness
    private static <T> T g(List<T> r1) {
        return r1.get(r1.size() - 1);
    }

    @ParametricNullness
    public static <T> T h(Iterable<T> r0) {
        return (T) Iterators.n(r0.iterator());
    }

    public static boolean i(Iterable<?> r1) {
        if ((r1 instanceof Collection) == false) goto L7;
        return ((Collection) r1).isEmpty();
    L7:
        return !r1.iterator().hasNext();
    }

    public static <T> Iterable<T> j(Iterable<T> r2, int r3) {
        com.google.common.base.o.p(r2);
        if (r3 < 0) goto L5;
        boolean r0 = true;
    L6:
        com.google.common.base.o.e(r0, "number to skip cannot be negative");
        return new c(r2, r3);
    L5:
        r0 = false;
        goto L6
    }

    static Object[] k(Iterable<?> r0) {
        return b(r0).toArray();
    }

    static <T> T[] l(Iterable<? extends T> r0, T[] r1) {
        return (T[]) b(r0).toArray(r1);
    }

    public static String m(Iterable<?> r0) {
        return Iterators.v(r0.iterator());
    }

    public static <F, T> Iterable<T> n(Iterable<F> r1, com.google.common.base.g<? super F, ? extends T> r2) {
        com.google.common.base.o.p(r1);
        com.google.common.base.o.p(r2);
        return new b(r1, r2);
    }
}
