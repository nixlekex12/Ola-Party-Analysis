package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.primitives.Ints;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class TreeMultiset<E> extends h<E> implements Serializable {

    @GwtIncompatible
    private static final long serialVersionUID = 1;
    private final transient e<E> header;
    private final transient GeneralRange<E> range;
    private final transient f<e<E>> rootReference;

    private static abstract enum Aggregate extends Enum<Aggregate> {
        private static final /* synthetic */ Aggregate[] $VALUES = null;
        public static final Aggregate DISTINCT = null;
        public static final Aggregate SIZE = null;

        private static /* synthetic */ Aggregate[] $values() {
            return new Aggregate[]{SIZE, DISTINCT};
        }

        static {
            final String r1 = "SIZE";
            final int r2 = 0;
            SIZE = new AnonymousClass1(r1, r2);
            final String r3 = "DISTINCT";
            final int r4 = 1;
            DISTINCT = new AnonymousClass2(r3, r4);
            $VALUES = $values();
        }

        private Aggregate(String r1, int r2) {
            super(r1, r2);
        }

        /* synthetic */ Aggregate(String r1, int r2, a r3) {
            this(r1, r2);
        }

        public static Aggregate valueOf(String r1) {
            return (Aggregate) Enum.valueOf(Aggregate.class, r1);
        }

        public static Aggregate[] values() {
            return (Aggregate[]) $VALUES.clone();
        }

        abstract int nodeAggregate(e<?> r1);

        abstract long treeAggregate(@CheckForNull e<?> r1);
    }

    class a extends Multisets.b<E> {
        final /* synthetic */ e a;
        final /* synthetic */ TreeMultiset b;

        a(TreeMultiset r1, e r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.google.common.collect.k0.a
        public int getCount() {
            int r0 = this.a.w();
            if (r0 == 0) goto L5;
            return r0;
        L5:
            return this.b.count(getElement());
        }

        @Override // com.google.common.collect.k0.a
        @ParametricNullness
        public E getElement() {
            return (E) this.a.x();
        }
    }

    class b implements Iterator<k0.a<E>> {

        @CheckForNull
        e<E> a;

        @CheckForNull
        k0.a<E> b;
        final /* synthetic */ TreeMultiset c;

        b(TreeMultiset r1) {
            this.c = r1;
            this.a = TreeMultiset.access$1300(r1);
        }

        public k0.a<E> a() {
            if (hasNext() == false) goto L11;
            TreeMultiset r0 = this.c;
            e<E> r1 = this.a;
            Objects.requireNonNull(r1);
            k0.a<E> r2 = TreeMultiset.access$1500(r0, r1);
            this.b = r2;
            if (e.l(this.a) != TreeMultiset.access$1600(this.c)) goto L7;
            e<E> r3 = null;
        L8:
            this.a = r3;
            return r2;
        L7:
            r3 = e.l(this.a);
            goto L8
        L11:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.a != null) goto L6;
            return false;
        L6:
            if (TreeMultiset.access$1400(this.c).tooHigh(this.a.x()) == false) goto L9;
            this.a = null;
            return false;
        L9:
            return true;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return a();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.b == null) goto L5;
            boolean r0 = true;
        L6:
            com.google.common.base.o.w(r0, "no calls to next() since the last call to remove()");
            this.c.setCount(this.b.getElement(), 0);
            this.b = null;
            return;
        L5:
            r0 = false;
            goto L6
        }
    }

    class c implements Iterator<k0.a<E>> {

        @CheckForNull
        e<E> a;

        @CheckForNull
        k0.a<E> b;
        final /* synthetic */ TreeMultiset c;

        c(TreeMultiset r1) {
            this.c = r1;
            this.a = TreeMultiset.access$1700(r1);
            this.b = null;
        }

        public k0.a<E> a() {
            if (hasNext() == false) goto L11;
            Objects.requireNonNull(this.a);
            k0.a<E> r0 = TreeMultiset.access$1500(this.c, this.a);
            this.b = r0;
            if (e.c(this.a) != TreeMultiset.access$1600(this.c)) goto L7;
            e<E> r1 = null;
        L8:
            this.a = r1;
            return r0;
        L7:
            r1 = e.c(this.a);
            goto L8
        L11:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.a != null) goto L6;
            return false;
        L6:
            if (TreeMultiset.access$1400(this.c).tooLow(this.a.x()) == false) goto L9;
            this.a = null;
            return false;
        L9:
            return true;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return a();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.b == null) goto L5;
            boolean r0 = true;
        L6:
            com.google.common.base.o.w(r0, "no calls to next() since the last call to remove()");
            this.c.setCount(this.b.getElement(), 0);
            this.b = null;
            return;
        L5:
            r0 = false;
            goto L6
        }
    }

    static /* synthetic */ class d {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[BoundType.values().length];
            a = r0;
            r0[BoundType.OPEN.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            a[BoundType.CLOSED.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    private static final class e<E> {

        @CheckForNull
        private final E a;
        private int b;
        private int c;
        private long d;
        private int e;

        @CheckForNull
        private e<E> f;

        @CheckForNull
        private e<E> g;

        @CheckForNull
        private e<E> h;

        @CheckForNull
        private e<E> i;

        e() {
            this.b = 1;
        }

        e(@ParametricNullness E r3, int r4) {
            if (r4 <= 0) goto L5;
            boolean r1 = true;
        L6:
            com.google.common.base.o.d(r1);
            this.a = r3;
            this.b = r4;
            this.d = r4;
            this.c = 1;
            this.e = 1;
            this.f = null;
            this.g = null;
            return;
        L5:
            r1 = false;
            goto L6
        }

        private e<E> A() {
            int r0 = r();
            if (r0 != (-2)) goto L5;
            Objects.requireNonNull(this.g);
            if (this.g.r() <= 0) goto L17;
            this.g = this.g.I();
        L17:
            return H();
        L5:
            if (r0 == 2) goto L8;
            C();
            return this;
        L8:
            Objects.requireNonNull(this.f);
            if (this.f.r() >= 0) goto L12;
            this.f = this.f.H();
        L12:
            return I();
        }

        private void B() {
            D();
            C();
        }

        private void C() {
            this.e = Math.max(y(this.f), y(this.g)) + 1;
        }

        private void D() {
            this.c = (TreeMultiset.distinctElements(this.f) + 1) + TreeMultiset.distinctElements(this.g);
            this.d = (((long) this.b) + M(this.f)) + M(this.g);
        }

        @CheckForNull
        private e<E> F(e<E> r5) {
            e<E> r0 = this.g;
            if (r0 == null) goto L5;
            this.g = r0.F(r5);
            this.c--;
            this.d -= (long) r5.b;
            return A();
        L5:
            return this.f;
        }

        @CheckForNull
        private e<E> G(e<E> r5) {
            e<E> r0 = this.f;
            if (r0 == null) goto L5;
            this.f = r0.G(r5);
            this.c--;
            this.d -= (long) r5.b;
            return A();
        L5:
            return this.g;
        }

        private e<E> H() {
            if (this.g == null) goto L5;
            boolean r0 = true;
        L6:
            com.google.common.base.o.v(r0);
            e<E> r1 = this.g;
            this.g = r1.f;
            r1.f = this;
            r1.d = this.d;
            r1.c = this.c;
            B();
            r1.C();
            return r1;
        L5:
            r0 = false;
            goto L6
        }

        private e<E> I() {
            if (this.f == null) goto L5;
            boolean r0 = true;
        L6:
            com.google.common.base.o.v(r0);
            e<E> r1 = this.f;
            this.f = r1.g;
            r1.g = this;
            r1.d = this.d;
            r1.c = this.c;
            B();
            r1.C();
            return r1;
        L5:
            r0 = false;
            goto L6
        }

        private e<E> L() {
            e<E> r0 = this.i;
            Objects.requireNonNull(r0);
            return r0;
        }

        private static long M(@CheckForNull e<?> r2) {
            if (r2 != null) goto L5;
            return 0;
        L5:
            return ((e) r2).d;
        }

        static /* synthetic */ e a(e r0, Comparator r1, Object r2) {
            return r0.s(r1, r2);
        }

        static /* synthetic */ e b(e r0, Comparator r1, Object r2) {
            return r0.v(r1, r2);
        }

        static /* synthetic */ e c(e r0) {
            return r0.z();
        }

        static /* synthetic */ int d(e r0) {
            return r0.b;
        }

        static /* synthetic */ int e(e r0, int r1) {
            r0.b = r1;
            return r1;
        }

        static /* synthetic */ long f(e r2) {
            return r2.d;
        }

        static /* synthetic */ int g(e r0) {
            return r0.c;
        }

        static /* synthetic */ e h(e r0) {
            return r0.f;
        }

        static /* synthetic */ e i(e r0, e r1) {
            r0.f = r1;
            return r1;
        }

        static /* synthetic */ e j(e r0) {
            return r0.g;
        }

        static /* synthetic */ e k(e r0, e r1) {
            r0.g = r1;
            return r1;
        }

        static /* synthetic */ e l(e r0) {
            return r0.L();
        }

        static /* synthetic */ e m(e r0, e r1) {
            r0.h = r1;
            return r1;
        }

        static /* synthetic */ e n(e r0, e r1) {
            r0.i = r1;
            return r1;
        }

        private e<E> p(@ParametricNullness E r3, int r4) {
            this.f = new e(r3, r4);
            TreeMultiset.access$1800(z(), this.f, this);
            this.e = Math.max(2, this.e);
            this.c++;
            this.d += (long) r4;
            return this;
        }

        private e<E> q(@ParametricNullness E r3, int r4) {
            e<E> r0 = new e(r3, r4);
            this.g = r0;
            TreeMultiset.access$1800(this, r0, L());
            this.e = Math.max(2, this.e);
            this.c++;
            this.d += (long) r4;
            return this;
        }

        private int r() {
            return y(this.f) - y(this.g);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @CheckForNull
        private e<E> s(Comparator<? super E> r2, @ParametricNullness E r3) {
            int r0 = r2.compare(r3, x());
            if (r0 >= 0) goto L9;
            e<E> r1 = this.f;
            if (r1 != null) goto L8;
            return this;
        L8:
            return (e) com.google.common.base.j.a(r1.s(r2, r3), this);
        L9:
            if (r0 != 0) goto L11;
            return this;
        L11:
            e<E> r4 = this.g;
            if (r4 != null) goto L15;
            return null;
        L15:
            return r4.s(r2, r3);
        }

        @CheckForNull
        private e<E> u() {
            int r0 = this.b;
            this.b = 0;
            TreeMultiset.access$1900(z(), L());
            e<E> r1 = this.f;
            if (r1 == null) goto L5;
            e<E> r2 = this.g;
            if (r2 != null) goto L10;
            return r1;
        L10:
            if (r1.e < r2.e) goto L14;
            e<E> r3 = z();
            r3.f = this.f.F(r3);
            r3.g = this.g;
        L12:
            r3.c = this.c - 1;
            r3.d = this.d - ((long) r0);
            return r3.A();
        L14:
            r3 = L();
            r3.g = this.g.G(r3);
            r3.f = this.f;
            goto L12
        L5:
            return this.g;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @CheckForNull
        private e<E> v(Comparator<? super E> r2, @ParametricNullness E r3) {
            int r0 = r2.compare(r3, x());
            if (r0 <= 0) goto L9;
            e<E> r1 = this.g;
            if (r1 != null) goto L8;
            return this;
        L8:
            return (e) com.google.common.base.j.a(r1.v(r2, r3), this);
        L9:
            if (r0 != 0) goto L11;
            return this;
        L11:
            e<E> r4 = this.f;
            if (r4 != null) goto L15;
            return null;
        L15:
            return r4.v(r2, r3);
        }

        private static int y(@CheckForNull e<?> r0) {
            if (r0 != null) goto L5;
            return 0;
        L5:
            return ((e) r0).e;
        }

        private e<E> z() {
            e<E> r0 = this.h;
            Objects.requireNonNull(r0);
            return r0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @CheckForNull
        e<E> E(Comparator<? super E> r3, @ParametricNullness E r4, int r5, int[] r6) {
            int r0 = r3.compare(r4, x());
            if (r0 >= 0) goto L17;
            e<E> r1 = this.f;
            if (r1 != null) goto L8;
            r6[0] = 0;
            return this;
        L8:
            this.f = r1.E(r3, r4, r5, r6);
            int r7 = r6[0];
            if (r7 <= 0) goto L13;
            if (r5 < r7) goto L12;
            this.c--;
            this.d -= (long) r7;
            goto L13
        L12:
            this.d -= (long) r5;
        L13:
            if (r7 != 0) goto L16;
            return this;
        L16:
            return A();
        L17:
            if (r0 <= 0) goto L29;
            e<E> r2 = this.g;
            if (r2 != null) goto L22;
            r6[0] = 0;
            return this;
        L22:
            this.g = r2.E(r3, r4, r5, r6);
            int r8 = r6[0];
            if (r8 <= 0) goto L28;
            if (r5 < r8) goto L26;
            this.c--;
            this.d -= (long) r8;
            goto L28
        L26:
            this.d -= (long) r5;
        L28:
            return A();
        L29:
            int r9 = this.b;
            r6[0] = r9;
            if (r5 >= r9) goto L32;
            this.b = r9 - r5;
            this.d -= (long) r5;
            return this;
        L32:
            return u();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @CheckForNull
        e<E> J(Comparator<? super E> r9, @ParametricNullness E r10, int r11, int r12, int[] r13) {
            int r0 = r9.compare(r10, x());
            if (r0 >= 0) goto L24;
            e<E> r2 = this.f;
            if (r2 != null) goto L12;
            r13[0] = 0;
            if (r11 != 0) goto L11;
            if (r12 <= 0) goto L11;
            return p(r10, r12);
        L11:
            return this;
        L12:
            this.f = r2.J(r9, r10, r11, r12, r13);
            int r14 = r13[0];
            if (r14 != r11) goto L23;
            if (r12 != 0) goto L18;
            if (r14 == 0) goto L18;
            int r15 = this.c - 1;
        L17:
            this.c = r15;
        L21:
            this.d += (long) (r12 - r14);
        L18:
            if (r12 <= 0) goto L21;
            if (r14 != 0) goto L21;
            r15 = this.c + 1;
        L23:
            return A();
        L24:
            if (r0 <= 0) goto L45;
            e<E> r3 = this.g;
            if (r3 != null) goto L33;
            r13[0] = 0;
            if (r11 != 0) goto L32;
            if (r12 <= 0) goto L32;
            return q(r10, r12);
        L32:
            return this;
        L33:
            this.g = r3.J(r9, r10, r11, r12, r13);
            int r16 = r13[0];
            if (r16 != r11) goto L44;
            if (r12 != 0) goto L39;
            if (r16 == 0) goto L39;
            int r17 = this.c - 1;
        L38:
            this.c = r17;
        L42:
            this.d += (long) (r12 - r16);
        L39:
            if (r12 <= 0) goto L42;
            if (r16 != 0) goto L42;
            r17 = this.c + 1;
        L44:
            return A();
        L45:
            int r18 = this.b;
            r13[0] = r18;
            if (r11 != r18) goto L51;
            if (r12 == 0) goto L49;
            this.d += (long) (r12 - r18);
            this.b = r12;
            goto L51
        L49:
            return u();
        L51:
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @CheckForNull
        e<E> K(Comparator<? super E> r3, @ParametricNullness E r4, int r5, int[] r6) {
            int r0 = r3.compare(r4, x());
            if (r0 >= 0) goto L24;
            e<E> r1 = this.f;
            if (r1 != null) goto L11;
            r6[0] = 0;
            if (r5 <= 0) goto L10;
            return p(r4, r5);
        L10:
            return this;
        L11:
            this.f = r1.K(r3, r4, r5, r6);
            if (r5 == 0) goto L14;
        L17:
            if (r5 > 0) goto L19;
        L21:
            long r7 = this.d;
            int r8 = r6[0];
        L22:
            this.d = r7 + ((long) (r5 - r8));
            return A();
        L19:
            if (r6[0] != 0) goto L21;
            int r9 = this.c + 1;
        L16:
            this.c = r9;
            goto L21
        L14:
            if (r6[0] == 0) goto L17;
            r9 = this.c - 1;
            goto L16
        L24:
            if (r0 <= 0) goto L43;
            e<E> r2 = this.g;
            if (r2 != null) goto L32;
            r6[0] = 0;
            if (r5 <= 0) goto L31;
            return q(r4, r5);
        L31:
            return this;
        L32:
            this.g = r2.K(r3, r4, r5, r6);
            if (r5 == 0) goto L35;
        L38:
            if (r5 > 0) goto L40;
        L42:
            r7 = this.d;
            r8 = r6[0];
            goto L22
        L40:
            if (r6[0] != 0) goto L42;
            int r10 = this.c + 1;
        L37:
            this.c = r10;
            goto L42
        L35:
            if (r6[0] == 0) goto L38;
            r10 = this.c - 1;
            goto L37
        L43:
            int r11 = this.b;
            r6[0] = r11;
            if (r5 == 0) goto L46;
            this.d += (long) (r5 - r11);
            this.b = r5;
            return this;
        L46:
            return u();
        }

        /* JADX WARN: Multi-variable type inference failed */
        e<E> o(Comparator<? super E> r8, @ParametricNullness E r9, int r10, int[] r11) {
            int r0 = r8.compare(r9, x());
            boolean r1 = true;
            if (r0 >= 0) goto L16;
            e<E> r2 = this.f;
            if (r2 != null) goto L8;
            r11[0] = 0;
            return p(r9, r10);
        L8:
            int r3 = r2.e;
            e<E> r12 = r2.o(r8, r9, r10, r11);
            this.f = r12;
            if (r11[0] != 0) goto L11;
            this.c++;
        L11:
            this.d += (long) r10;
            if (r12.e != r3) goto L15;
            return this;
        L15:
            return A();
        L16:
            if (r0 <= 0) goto L29;
            e<E> r4 = this.g;
            if (r4 != null) goto L21;
            r11[0] = 0;
            return q(r9, r10);
        L21:
            int r5 = r4.e;
            e<E> r13 = r4.o(r8, r9, r10, r11);
            this.g = r13;
            if (r11[0] != 0) goto L24;
            this.c++;
        L24:
            this.d += (long) r10;
            if (r13.e != r5) goto L28;
            return this;
        L28:
            return A();
        L29:
            int r14 = this.b;
            r11[0] = r14;
            long r6 = r10;
            if ((((long) r14) + r6) <= 2147483647L) goto L33;
            r1 = false;
        L33:
            com.google.common.base.o.d(r1);
            this.b += r10;
            this.d += r6;
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        int t(Comparator<? super E> r3, @ParametricNullness E r4) {
            int r0 = r3.compare(r4, x());
            if (r0 >= 0) goto L9;
            e<E> r1 = this.f;
            if (r1 != null) goto L8;
            return 0;
        L8:
            return r1.t(r3, r4);
        L9:
            if (r0 <= 0) goto L16;
            e<E> r2 = this.g;
            if (r2 != null) goto L14;
            return 0;
        L14:
            return r2.t(r3, r4);
        L16:
            return this.b;
        }

        public String toString() {
            return Multisets.g(x(), w()).toString();
        }

        int w() {
            return this.b;
        }

        @ParametricNullness
        E x() {
            return (E) l0.a(this.a);
        }
    }

    private static final class f<T> {

        @CheckForNull
        private T a;

        private f() {
        }

        /* synthetic */ f(a r1) {
            this();
        }

        public void a(@CheckForNull T r2, @CheckForNull T r3) {
            if (this.a != r2) goto L7;
            this.a = r3;
            return;
        L7:
            throw new ConcurrentModificationException();
        }

        void b() {
            this.a = null;
        }

        @CheckForNull
        public T c() {
            return this.a;
        }
    }

    TreeMultiset(f<e<E>> r2, GeneralRange<E> r3, e<E> r4) {
        super(r3.comparator());
        this.rootReference = r2;
        this.range = r3;
        this.header = r4;
    }

    TreeMultiset(Comparator<? super E> r2) {
        super(r2);
        this.range = GeneralRange.all(r2);
        e<E> r3 = new e();
        this.header = r3;
        successor(r3, r3);
        this.rootReference = new f(null);
    }

    static /* synthetic */ e access$1300(TreeMultiset r0) {
        return r0.firstNode();
    }

    static /* synthetic */ GeneralRange access$1400(TreeMultiset r0) {
        return r0.range;
    }

    static /* synthetic */ k0.a access$1500(TreeMultiset r0, e r1) {
        return r0.wrapEntry(r1);
    }

    static /* synthetic */ e access$1600(TreeMultiset r0) {
        return r0.header;
    }

    static /* synthetic */ e access$1700(TreeMultiset r0) {
        return r0.lastNode();
    }

    static /* synthetic */ void access$1800(e r0, e r1, e r2) {
        successor(r0, r1, r2);
    }

    static /* synthetic */ void access$1900(e r0, e r1) {
        successor(r0, r1);
    }

    private long aggregateAboveRange(Aggregate r5, @CheckForNull e<E> r6) {
        if (r6 != null) goto L5;
        return 0;
    L5:
        int r0 = comparator().compare(l0.a(this.range.getUpperEndpoint()), r6.x());
        if (r0 > 0) goto L8;
        if (r0 != 0) goto L21;
        int r1 = d.a[this.range.getUpperBoundType().ordinal()];
        if (r1 != 1) goto L13;
        long r2 = r5.nodeAggregate(r6);
        long r7 = r5.treeAggregate(e.j(r6));
    L20:
        return r2 + r7;
    L13:
        if (r1 != 2) goto L17;
        return r5.treeAggregate(e.j(r6));
    L17:
        throw new AssertionError();
    L21:
        r2 = r5.treeAggregate(e.j(r6)) + ((long) r5.nodeAggregate(r6));
        r7 = aggregateAboveRange(r5, e.h(r6));
        goto L20
    L8:
        return aggregateAboveRange(r5, e.j(r6));
    }

    private long aggregateBelowRange(Aggregate r5, @CheckForNull e<E> r6) {
        if (r6 != null) goto L5;
        return 0;
    L5:
        int r0 = comparator().compare(l0.a(this.range.getLowerEndpoint()), r6.x());
        if (r0 < 0) goto L8;
        if (r0 != 0) goto L21;
        int r1 = d.a[this.range.getLowerBoundType().ordinal()];
        if (r1 != 1) goto L13;
        long r2 = r5.nodeAggregate(r6);
        long r7 = r5.treeAggregate(e.h(r6));
    L20:
        return r2 + r7;
    L13:
        if (r1 != 2) goto L17;
        return r5.treeAggregate(e.h(r6));
    L17:
        throw new AssertionError();
    L21:
        r2 = r5.treeAggregate(e.h(r6)) + ((long) r5.nodeAggregate(r6));
        r7 = aggregateBelowRange(r5, e.j(r6));
        goto L20
    L8:
        return aggregateBelowRange(r5, e.h(r6));
    }

    private long aggregateForEntries(Aggregate r6) {
        e<E> r0 = this.rootReference.c();
        long r1 = r6.treeAggregate(r0);
        if (this.range.hasLowerBound() == false) goto L6;
        r1 = r1 - aggregateBelowRange(r6, r0);
    L6:
        if (this.range.hasUpperBound() == true) goto L8;
        return r1;
    L8:
        return r1 - aggregateAboveRange(r6, r0);
    }

    public static <E extends Comparable> TreeMultiset<E> create() {
        return new TreeMultiset(Ordering.natural());
    }

    public static <E extends Comparable> TreeMultiset<E> create(Iterable<? extends E> r1) {
        TreeMultiset<E> r0 = create();
        g0.a(r0, r1);
        return r0;
    }

    public static <E> TreeMultiset<E> create(@CheckForNull Comparator<? super E> r1) {
        if (r1 != null) goto L5;
        return new TreeMultiset(Ordering.natural());
    L5:
        return new TreeMultiset(r1);
    }

    static int distinctElements(@CheckForNull e<?> r0) {
        if (r0 != null) goto L5;
        return 0;
    L5:
        return e.g(r0);
    }

    @CheckForNull
    private e<E> firstNode() {
        e<E> r0 = this.rootReference.c();
        if (r0 != null) goto L6;
        return null;
    L6:
        if (this.range.hasLowerBound() == false) goto L15;
        Object r2 = l0.a(this.range.getLowerEndpoint());
        e<E> r1 = e.a(r0, comparator(), r2);
        if (r1 != null) goto L11;
        return null;
    L11:
        if (this.range.getLowerBoundType() != BoundType.OPEN) goto L18;
        if (comparator().compare(r2, r1.x()) != 0) goto L18;
    L16:
        r1 = e.l(r1);
    L18:
        if (r1 != this.header) goto L20;
        return null;
    L20:
        if (this.range.contains(r1.x()) == true) goto L23;
        return null;
    L23:
        return r1;
    L15:
        r1 = this.header;
        goto L16
    }

    @CheckForNull
    private e<E> lastNode() {
        e<E> r0 = this.rootReference.c();
        if (r0 != null) goto L6;
        return null;
    L6:
        if (this.range.hasUpperBound() == false) goto L15;
        Object r2 = l0.a(this.range.getUpperEndpoint());
        e<E> r1 = e.b(r0, comparator(), r2);
        if (r1 != null) goto L11;
        return null;
    L11:
        if (this.range.getUpperBoundType() != BoundType.OPEN) goto L18;
        if (comparator().compare(r2, r1.x()) != 0) goto L18;
    L16:
        r1 = e.c(r1);
    L18:
        if (r1 != this.header) goto L20;
        return null;
    L20:
        if (this.range.contains(r1.x()) == true) goto L23;
        return null;
    L23:
        return r1;
    L15:
        r1 = this.header;
        goto L16
    }

    @GwtIncompatible
    private void readObject(ObjectInputStream r4) throws IOException, ClassNotFoundException {
        r4.defaultReadObject();
        Comparator r0 = (Comparator) r4.readObject();
        v0.a(h.class, "comparator").b(this, r0);
        v0.a(TreeMultiset.class, "range").b(this, GeneralRange.all(r0));
        v0.a(TreeMultiset.class, "rootReference").b(this, new f(null));
        e r1 = new e();
        v0.a(TreeMultiset.class, "header").b(this, r1);
        successor(r1, r1);
        v0.f(this, r4);
    }

    private static <T> void successor(e<T> r0, e<T> r1) {
        e.n(r0, r1);
        e.m(r1, r0);
    }

    private static <T> void successor(e<T> r0, e<T> r1, e<T> r2) {
        successor(r0, r1);
        successor(r1, r2);
    }

    private k0.a<E> wrapEntry(e<E> r2) {
        return new a(this, r2);
    }

    @GwtIncompatible
    private void writeObject(ObjectOutputStream r2) throws IOException {
        r2.defaultWriteObject();
        r2.writeObject(elementSet().comparator());
        v0.k(this, r2);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.k0
    @CanIgnoreReturnValue
    public int add(@ParametricNullness E r5, int r6) {
        m.b(r6, "occurrences");
        if (r6 == 0) goto L5;
        com.google.common.base.o.d(this.range.contains(r5));
        e<E> r0 = this.rootReference.c();
        if (r0 != null) goto L10;
        comparator().compare(r5, r5);
        e<E> r2 = new e(r5, r6);
        e<E> r7 = this.header;
        successor(r7, r2, r7);
        this.rootReference.a(r0, r2);
        return 0;
    L10:
        int[] r3 = new int[1];
        e<E> r8 = r0.o(comparator(), r5, r6, r3);
        this.rootReference.a(r0, r8);
        return r3[0];
    L5:
        return count(r5);
    }

    @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        if (this.range.hasLowerBound() == false) goto L5;
    L11:
        Iterators.d(entryIterator());
        return;
    L5:
        if (this.range.hasUpperBound() == true) goto L11;
        e<E> r0 = e.l(this.header);
    L7:
        e<E> r1 = this.header;
        if (r0 == r1) goto L10;
        e<E> r2 = e.l(r0);
        e.e(r0, 0);
        e.i(r0, null);
        e.k(r0, null);
        e.m(r0, null);
        e.n(r0, null);
        r0 = r2;
        goto L7
    L10:
        successor(r1, r1);
        this.rootReference.b();
    }

    @Override // com.google.common.collect.h, com.google.common.collect.z0, com.google.common.collect.x0
    public /* bridge */ /* synthetic */ Comparator comparator() {
        return super.comparator();
    }

    @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.k0
    public /* bridge */ /* synthetic */ boolean contains(@CheckForNull Object r1) {
        return super.contains(r1);
    }

    @Override // com.google.common.collect.k0
    public int count(@CheckForNull Object r4) {
        e<E> r1 = this.rootReference.c();     // Catch: Throwable -> L10
        if (this.range.contains(r4) == false) goto L9;
        if (r1 == null) goto L9;
        return r1.t(comparator(), r4);
    L9:
        return 0;
    }

    @Override // com.google.common.collect.h
    Iterator<k0.a<E>> descendingEntryIterator() {
        return new c(this);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.z0
    public /* bridge */ /* synthetic */ z0 descendingMultiset() {
        return super.descendingMultiset();
    }

    @Override // com.google.common.collect.d
    int distinctElements() {
        return Ints.k(aggregateForEntries(Aggregate.DISTINCT));
    }

    @Override // com.google.common.collect.d
    Iterator<E> elementIterator() {
        return Multisets.e(entryIterator());
    }

    @Override // com.google.common.collect.h, com.google.common.collect.d, com.google.common.collect.k0
    public /* bridge */ /* synthetic */ NavigableSet elementSet() {
        return super.elementSet();
    }

    @Override // com.google.common.collect.d
    Iterator<k0.a<E>> entryIterator() {
        return new b(this);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.k0
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.h, com.google.common.collect.z0
    @CheckForNull
    public /* bridge */ /* synthetic */ k0.a firstEntry() {
        return super.firstEntry();
    }

    @Override // com.google.common.collect.z0
    public z0<E> headMultiset(@ParametricNullness E r5, BoundType r6) {
        return new TreeMultiset(this.rootReference, this.range.intersect(GeneralRange.upTo(comparator(), r5, r6)), this.header);
    }

    @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.k0
    public Iterator<E> iterator() {
        return Multisets.i(this);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.z0
    @CheckForNull
    public /* bridge */ /* synthetic */ k0.a lastEntry() {
        return super.lastEntry();
    }

    @Override // com.google.common.collect.h, com.google.common.collect.z0
    @CheckForNull
    public /* bridge */ /* synthetic */ k0.a pollFirstEntry() {
        return super.pollFirstEntry();
    }

    @Override // com.google.common.collect.h, com.google.common.collect.z0
    @CheckForNull
    public /* bridge */ /* synthetic */ k0.a pollLastEntry() {
        return super.pollLastEntry();
    }

    @Override // com.google.common.collect.d, com.google.common.collect.k0
    @CanIgnoreReturnValue
    public int remove(@CheckForNull Object r5, int r6) {
        m.b(r6, "occurrences");
        if (r6 == 0) goto L5;
        e<E> r0 = this.rootReference.c();
        int[] r1 = new int[1];
        if (this.range.contains(r5) == false) goto L14;
        if (r0 == null) goto L14;
        e<E> r7 = r0.E(comparator(), r5, r6, r1);     // Catch: Throwable -> L15
        this.rootReference.a(r0, r7);
        return r1[0];
    L14:
        return 0;
    L5:
        return count(r5);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.k0
    @CanIgnoreReturnValue
    public int setCount(@ParametricNullness E r5, int r6) {
        m.b(r6, "count");
        boolean r1 = true;
        if (this.range.contains(r5) == true) goto L9;
        if (r6 == 0) goto L7;
        r1 = false;
    L7:
        com.google.common.base.o.d(r1);
        return 0;
    L9:
        e<E> r0 = this.rootReference.c();
        if (r0 != null) goto L14;
        if (r6 <= 0) goto L13;
        add(r5, r6);
    L13:
        return 0;
    L14:
        int[] r2 = new int[1];
        e<E> r7 = r0.K(comparator(), r5, r6, r2);
        this.rootReference.a(r0, r7);
        return r2[0];
    }

    @Override // com.google.common.collect.d, com.google.common.collect.k0
    @CanIgnoreReturnValue
    public boolean setCount(@ParametricNullness E r11, int r12, int r13) {
        m.b(r13, "newCount");
        m.b(r12, "oldCount");
        com.google.common.base.o.d(this.range.contains(r11));
        e<E> r0 = this.rootReference.c();
        if (r0 != null) goto L9;
        if (r12 != 0) goto L8;
        if (r13 <= 0) goto L7;
        add(r11, r13);
    L7:
        return true;
    L8:
        return false;
    L9:
        int[] r9 = new int[1];
        e<E> r14 = r0.J(comparator(), r11, r12, r13, r9);
        this.rootReference.a(r0, r14);
        if (r9[0] != r12) goto L13;
        return true;
    L13:
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.k0
    public int size() {
        return Ints.k(aggregateForEntries(Aggregate.SIZE));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.h, com.google.common.collect.z0
    public /* bridge */ /* synthetic */ z0 subMultiset(@ParametricNullness Object r1, BoundType r2, @ParametricNullness Object r3, BoundType r4) {
        return super.subMultiset(r1, r2, r3, r4);
    }

    @Override // com.google.common.collect.z0
    public z0<E> tailMultiset(@ParametricNullness E r5, BoundType r6) {
        return new TreeMultiset(this.rootReference, this.range.intersect(GeneralRange.downTo(comparator(), r5, r6)), this.header);
    }
}
