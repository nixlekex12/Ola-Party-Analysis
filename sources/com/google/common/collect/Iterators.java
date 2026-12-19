package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.primitives.Ints;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Comparator;
import java.util.Deque;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import java.util.Queue;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Iterators {

    private static final enum EmptyModifiableIterator extends Enum<EmptyModifiableIterator> implements Iterator<Object> {
        private static final /* synthetic */ EmptyModifiableIterator[] $VALUES = null;
        public static final EmptyModifiableIterator INSTANCE = null;

        private static /* synthetic */ EmptyModifiableIterator[] $values() {
            return new EmptyModifiableIterator[]{INSTANCE};
        }

        static {
            INSTANCE = new EmptyModifiableIterator("INSTANCE", 0);
            $VALUES = $values();
        }

        private EmptyModifiableIterator(String r1, int r2) {
            super(r1, r2);
        }

        public static EmptyModifiableIterator valueOf(String r1) {
            return (EmptyModifiableIterator) Enum.valueOf(EmptyModifiableIterator.class, r1);
        }

        public static EmptyModifiableIterator[] values() {
            return (EmptyModifiableIterator[]) $VALUES.clone();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            m.e(false);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class a<T> extends h1<T> {
        final /* synthetic */ Iterator a;

        a(Iterator r1) {
            this.a = r1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        @ParametricNullness
        public T next() {
            return (T) this.a.next();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class b<T> extends AbstractIterator<T> {
        final /* synthetic */ Iterator c;
        final /* synthetic */ com.google.common.base.p d;

        b(Iterator r1, com.google.common.base.p r2) {
            this.c = r1;
            this.d = r2;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.google.common.collect.AbstractIterator
        @CheckForNull
        protected T a() {
        L3:
            if (this.c.hasNext() == false) goto L8;
            T r0 = (T) this.c.next();
            if (this.d.apply(r0) == false) goto L3;
            return r0;
        L8:
            return b();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T, F] */
    class c<F, T> extends e1<F, T> {
        final /* synthetic */ com.google.common.base.g b;

        c(Iterator r1, com.google.common.base.g r2) {
            this.b = r2;
            super(r1);
        }

        @Override // com.google.common.collect.e1
        @ParametricNullness
        T a(@ParametricNullness F r2) {
            return (T) this.b.apply(r2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class d<T> extends h1<T> {
        boolean a;
        final /* synthetic */ Object b;

        d(Object r1) {
            this.b = r1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.a;
        }

        @Override // java.util.Iterator
        @ParametricNullness
        public T next() {
            if (this.a == true) goto L7;
            this.a = true;
            return (T) this.b;
        L7:
            throw new NoSuchElementException();
        }
    }

    private static final class e<T> extends com.google.common.collect.a<T> {
        static final i1<Object> f = null;
        private final T[] c;
        private final int d;

        static {
            f = new e(new Object[0], 0, 0, 0);
        }

        e(T[] r1, int r2, int r3, int r4) {
            super(r3, r4);
            this.c = r1;
            this.d = r2;
        }

        @Override // com.google.common.collect.a
        @ParametricNullness
        protected T a(int r3) {
            return this.c[this.d + r3];
        }
    }

    private static class f<T> implements Iterator<T> {

        @CheckForNull
        private Iterator<? extends T> a;
        private Iterator<? extends T> b;

        @CheckForNull
        private Iterator<? extends Iterator<? extends T>> c;

        @CheckForNull
        private Deque<Iterator<? extends Iterator<? extends T>>> d;

        f(Iterator<? extends Iterator<? extends T>> r2) {
            this.b = Iterators.h();
            this.c = (Iterator) com.google.common.base.o.p(r2);
        }

        @CheckForNull
        private Iterator<? extends Iterator<? extends T>> a() {
        L2:
            Iterator<? extends Iterator<? extends T>> r0 = this.c;
            if (r0 != null) goto L5;
        L9:
            Deque<Iterator<? extends Iterator<? extends T>>> r1 = this.d;
            if (r1 == null) goto L14;
            if (r1.isEmpty() == true) goto L19;
            this.c = this.d.removeFirst();
            goto L2
        L19:
            return null;
        L14:
            return null;
        L5:
            if (r0.hasNext() == false) goto L9;
            return this.c;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
        L3:
            if (((Iterator) com.google.common.base.o.p(this.b)).hasNext() == true) goto L19;
            Iterator<? extends Iterator<? extends T>> r0 = a();
            this.c = r0;
            if (r0 == null) goto L6;
            Iterator<? extends T> r1 = r0.next();
            this.b = r1;
            if ((r1 instanceof f) == false) goto L3;
            f r2 = (f) r1;
            this.b = r2.b;
            if (this.d != null) goto L13;
            this.d = new ArrayDeque();
        L13:
            this.d.addFirst(this.c);
            if (r2.d != null) goto L16;
        L18:
            this.c = r2.c;
        L16:
            if (r2.d.isEmpty() == true) goto L18;
            this.d.addFirst(r2.d.removeLast());
            goto L16
        L6:
            return false;
        L19:
            return true;
        }

        @Override // java.util.Iterator
        @ParametricNullness
        public T next() {
            if (hasNext() == false) goto L7;
            Iterator<? extends T> r0 = this.b;
            this.a = r0;
            return r0.next();
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            Iterator<? extends T> r0 = this.a;
            if (r0 == null) goto L7;
            r0.remove();
            this.a = null;
            return;
        L7:
            throw new IllegalStateException("no calls to next() since the last call to remove()");
        }
    }

    private static class g<T> extends h1<T> {
        final Queue<p0<T>> a;

        public g(Iterable<? extends Iterator<? extends T>> r3, final Comparator<? super T> r4) {
            this.a = new PriorityQueue(2, new h0(r4));
            Iterator<? extends Iterator<? extends T>> r5 = r3.iterator();
        L4:
            if (r5.hasNext() == false) goto L8;
            Iterator<? extends T> r6 = r5.next();
            if (r6.hasNext() == false) goto L4;
            this.a.add(Iterators.p(r6));
            goto L4
        }

        public static /* synthetic */ int a(Comparator r0, p0 r1, p0 r2) {
            return b(r0, r1, r2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private static /* synthetic */ int b(Comparator r0, p0 r1, p0 r2) {
            return r0.compare(r1.peek(), r2.peek());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.a.isEmpty();
        }

        @Override // java.util.Iterator
        @ParametricNullness
        public T next() {
            p0<T> r0 = this.a.remove();
            T r1 = r0.next();
            if (r0.hasNext() == false) goto L5;
            this.a.add(r0);
        L5:
            return r1;
        }
    }

    private static class h<E> implements p0<E> {
        private final Iterator<? extends E> a;
        private boolean b;

        @CheckForNull
        private E c;

        public h(Iterator<? extends E> r1) {
            this.a = (Iterator) com.google.common.base.o.p(r1);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.b == false) goto L5;
        L8:
            return true;
        L5:
            if (this.a.hasNext() == true) goto L8;
            return false;
        }

        @Override // com.google.common.collect.p0, java.util.Iterator
        @ParametricNullness
        public E next() {
            if (this.b == false) goto L5;
            E r0 = (E) l0.a(this.c);
            this.b = false;
            this.c = null;
            return r0;
        L5:
            return this.a.next();
        }

        @Override // com.google.common.collect.p0
        @ParametricNullness
        public E peek() {
            if (this.b == true) goto L6;
            this.c = this.a.next();
            this.b = true;
        L6:
            return (E) l0.a(this.c);
        }

        @Override // java.util.Iterator
        public void remove() {
            com.google.common.base.o.w(!this.b, "Can't remove after you've peeked at next");
            this.a.remove();
        }
    }

    @CanIgnoreReturnValue
    public static <T> boolean a(Collection<T> r2, Iterator<? extends T> r3) {
        com.google.common.base.o.p(r2);
        com.google.common.base.o.p(r3);
        boolean r0 = false;
    L4:
        if (r3.hasNext() == false) goto L6;
        r0 = r0 | r2.add(r3.next());
        goto L4
    L6:
        return r0;
    }

    @CanIgnoreReturnValue
    public static int b(Iterator<?> r3, int r4) {
        com.google.common.base.o.p(r3);
        int r0 = 0;
        if (r4 < 0) goto L5;
        boolean r1 = true;
    L6:
        com.google.common.base.o.e(r1, "numberToAdvance must be nonnegative");
    L7:
        if (r0 >= r4) goto L11;
        if (r3.hasNext() == false) goto L11;
        r3.next();
        r0 = r0 + 1;
    L11:
        return r0;
    L5:
        r1 = false;
        goto L6
    }

    static <T> ListIterator<T> c(Iterator<T> r0) {
        return (ListIterator) r0;
    }

    static void d(Iterator<?> r1) {
        com.google.common.base.o.p(r1);
    L4:
        if (r1.hasNext() == false) goto L6;
        r1.next();
        r1.remove();
        goto L4
    }

    public static <T> Iterator<T> e(Iterator<? extends Iterator<? extends T>> r1) {
        return new f(r1);
    }

    public static boolean f(Iterator<?> r2, @CheckForNull Object r3) {
        if (r3 != null) goto L10;
    L5:
        if (r2.hasNext() == false) goto L14;
        if (r2.next() != null) goto L5;
        return true;
    L14:
        return false;
    L10:
        if (r2.hasNext() == false) goto L22;
        if (r3.equals(r2.next()) == false) goto L10;
        return true;
    L22:
        return false;
    }

    public static boolean g(Iterator<?> r3, Iterator<?> r4) {
    L3:
        if (r3.hasNext() == false) goto L11;
        if (r4.hasNext() == false) goto L6;
        if (com.google.common.base.l.a(r3.next(), r4.next()) == true) goto L3;
        return false;
    L6:
        return false;
    L11:
        return !r4.hasNext();
    }

    static <T> h1<T> h() {
        return i();
    }

    static <T> i1<T> i() {
        return (i1<T>) e.f;
    }

    static <T> Iterator<T> j() {
        return EmptyModifiableIterator.INSTANCE;
    }

    public static <T> h1<T> k(Iterator<T> r1, com.google.common.base.p<? super T> r2) {
        com.google.common.base.o.p(r1);
        com.google.common.base.o.p(r2);
        return new b(r1, r2);
    }

    @ParametricNullness
    public static <T> T l(Iterator<T> r2) {
    L2:
        T r0 = r2.next();
        if (r2.hasNext() == true) goto L2;
        return r0;
    }

    @ParametricNullness
    public static <T> T m(Iterator<? extends T> r1, @ParametricNullness T r2) {
        if (r1.hasNext() == true) goto L5;
        return r2;
    L5:
        return r1.next();
    }

    @ParametricNullness
    public static <T> T n(Iterator<T> r3) {
        T r0 = r3.next();
        if (r3.hasNext() == true) goto L5;
        return r0;
    L5:
        StringBuilder r1 = new StringBuilder();
        r1.append("expected one element but was: <");
        r1.append(r0);
        int r2 = 0;
    L7:
        if (r2 >= 4) goto L12;
        if (r3.hasNext() == false) goto L12;
        r1.append(", ");
        r1.append(r3.next());
        r2 = r2 + 1;
    L12:
        if (r3.hasNext() == false) goto L14;
        r1.append(", ...");
    L14:
        r1.append('>');
        throw new IllegalArgumentException(r1.toString());
    }

    @Beta
    public static <T> h1<T> o(Iterable<? extends Iterator<? extends T>> r1, Comparator<? super T> r2) {
        com.google.common.base.o.q(r1, "iterators");
        com.google.common.base.o.q(r2, "comparator");
        return new g(r1, r2);
    }

    public static <T> p0<T> p(Iterator<? extends T> r1) {
        if ((r1 instanceof h) == false) goto L7;
        return (h) r1;
    L7:
        return new h(r1);
    }

    @CheckForNull
    static <T> T q(Iterator<T> r1) {
        if (r1.hasNext() == false) goto L6;
        T r0 = r1.next();
        r1.remove();
        return r0;
    L6:
        return null;
    }

    @CanIgnoreReturnValue
    public static boolean r(Iterator<?> r2, Collection<?> r3) {
        com.google.common.base.o.p(r3);
        boolean r0 = false;
    L4:
        if (r2.hasNext() == false) goto L8;
        if (r3.contains(r2.next()) == false) goto L4;
        r2.remove();
        r0 = true;
        goto L4
    L8:
        return r0;
    }

    @CanIgnoreReturnValue
    public static boolean s(Iterator<?> r2, Collection<?> r3) {
        com.google.common.base.o.p(r3);
        boolean r0 = false;
    L4:
        if (r2.hasNext() == false) goto L8;
        if (r3.contains(r2.next()) == true) goto L4;
        r2.remove();
        r0 = true;
        goto L4
    L8:
        return r0;
    }

    public static <T> h1<T> t(@ParametricNullness T r1) {
        return new d(r1);
    }

    public static int u(Iterator<?> r4) {
        long r0 = 0;
    L4:
        if (r4.hasNext() == false) goto L7;
        r4.next();
        r0 = r0 + 1;
        goto L4
    L7:
        return Ints.k(r0);
    }

    public static String v(Iterator<?> r3) {
        StringBuilder r0 = new StringBuilder();
        r0.append('[');
        boolean r1 = true;
    L4:
        if (r3.hasNext() == false) goto L8;
        if (r1 == true) goto L7;
        r0.append(", ");
    L7:
        r1 = false;
        r0.append(r3.next());
        goto L4
    L8:
        r0.append(']');
        return r0.toString();
    }

    public static <F, T> Iterator<T> w(Iterator<F> r1, com.google.common.base.g<? super F, ? extends T> r2) {
        com.google.common.base.o.p(r2);
        return new c(r1, r2);
    }

    public static <T> h1<T> x(Iterator<? extends T> r1) {
        com.google.common.base.o.p(r1);
        if ((r1 instanceof h1) == false) goto L7;
        return (h1) r1;
    L7:
        return new a(r1);
    }
}
