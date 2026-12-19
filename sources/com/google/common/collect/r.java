package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Optional;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class r<E> implements Iterable<E> {
    private final Optional<Iterable<E>> a;

    class a extends r<E> {
        final /* synthetic */ Iterable b;

        a(Iterable r1, Iterable r2) {
            this.b = r2;
            super(r1);
        }

        @Override // java.lang.Iterable
        public Iterator<E> iterator() {
            return this.b.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class b<T> extends r<T> {
        final /* synthetic */ Iterable[] b;

        class a extends com.google.common.collect.a<Iterator<? extends T>> {
            final /* synthetic */ b c;

            a(b r1, int r2) {
                this.c = r1;
                super(r2);
            }

            @Override // com.google.common.collect.a
            public /* bridge */ /* synthetic */ Object a(int r1) {
                return b(r1);
            }

            public Iterator<? extends T> b(int r2) {
                return this.c.b[r2].iterator();
            }
        }

        b(Iterable[] r1) {
            this.b = r1;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return Iterators.e(new a(this, this.b.length));
        }
    }

    protected r() {
        this.a = Optional.absent();
    }

    r(Iterable<E> r1) {
        this.a = Optional.of(r1);
    }

    @Beta
    public static <T> r<T> a(Iterable<? extends T> r2, Iterable<? extends T> r3) {
        return b(new Iterable[]{r2, r3});
    }

    private static <T> r<T> b(Iterable<? extends T>... r3) {
        int r0 = r3.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L6;
        com.google.common.base.o.p(r3[r1]);
        r1 = r1 + 1;
        goto L3
    L6:
        return new b(r3);
    }

    public static <E> r<E> d(Iterable<E> r1) {
        if ((r1 instanceof r) == false) goto L6;
        return (r) r1;
    L6:
        return new a(r1, r1);
    }

    private Iterable<E> e() {
        return this.a.or(this);
    }

    public final r<E> c(com.google.common.base.p<? super E> r2) {
        return d(g0.d(e(), r2));
    }

    public final ImmutableSet<E> f() {
        return ImmutableSet.copyOf(e());
    }

    public String toString() {
        return g0.m(e());
    }
}
