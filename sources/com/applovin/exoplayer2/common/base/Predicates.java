package com.applovin.exoplayer2.common.base;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public final class Predicates {

    static /* synthetic */ class a {
    }

    private static class b implements Predicate, Serializable {
        private final List a;

        private b(List r1) {
            this.a = r1;
        }

        /* synthetic */ b(List r1, a r2) {
            this(r1);
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean apply(Object r4) {
            int r1 = 0;
        L4:
            if (r1 >= this.a.size()) goto L9;
            if (((Predicate) this.a.get(r1)).apply(r4) == false) goto L7;
            r1 = r1 + 1;
            goto L4
        L7:
            return false;
        L9:
            return true;
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean equals(Object r2) {
            if ((r2 instanceof b) == true) goto L5;
            return false;
        L5:
            return this.a.equals(((b) r2).a);
        }

        public int hashCode() {
            return this.a.hashCode() + 306654252;
        }

        public String toString() {
            return Predicates.access$800("and", this.a);
        }
    }

    private static class c implements Predicate, Serializable {
        final Predicate a;
        final Function b;

        private c(Predicate r1, Function r2) {
            this.a = (Predicate) Preconditions.checkNotNull(r1);
            this.b = (Function) Preconditions.checkNotNull(r2);
        }

        /* synthetic */ c(Predicate r1, Function r2, a r3) {
            this(r1, r2);
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean apply(Object r3) {
            return this.a.apply(this.b.apply(r3));
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean equals(Object r4) {
            if ((r4 instanceof c) == false) goto L10;
            c r5 = (c) r4;
            if (this.b.equals(r5.b) == true) goto L7;
            return false;
        L7:
            if (this.a.equals(r5.a) == false) goto L12;
            return true;
        L12:
            return false;
        L10:
            return false;
        }

        public int hashCode() {
            return this.b.hashCode() ^ this.a.hashCode();
        }

        public String toString() {
            return this.a + "(" + this.b + ")";
        }
    }

    private static class d implements Predicate, Serializable {
        private final Collection a;

        private d(Collection r1) {
            this.a = (Collection) Preconditions.checkNotNull(r1);
        }

        /* synthetic */ d(Collection r1, a r2) {
            this(r1);
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean apply(Object r2) {
            return this.a.contains(r2);
        L4:
            return false;
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean equals(Object r2) {
            if ((r2 instanceof d) == true) goto L5;
            return false;
        L5:
            return this.a.equals(((d) r2).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return "Predicates.in(" + this.a + ")";
        }
    }

    private static class e implements Predicate, Serializable {
        private final Class a;

        private e(Class r1) {
            this.a = (Class) Preconditions.checkNotNull(r1);
        }

        /* synthetic */ e(Class r1, a r2) {
            this(r1);
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean apply(Object r2) {
            return this.a.isInstance(r2);
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean equals(Object r3) {
            if ((r3 instanceof e) == true) goto L5;
            return false;
        L5:
            if (this.a != ((e) r3).a) goto L9;
            return true;
        L9:
            return false;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return "Predicates.instanceOf(" + this.a.getName() + ")";
        }
    }

    private static class f implements Predicate, Serializable {
        private final Object a;

        private f(Object r1) {
            this.a = r1;
        }

        /* synthetic */ f(Object r1, a r2) {
            this(r1);
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean apply(Object r2) {
            return this.a.equals(r2);
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean equals(Object r2) {
            if ((r2 instanceof f) == true) goto L5;
            return false;
        L5:
            return this.a.equals(((f) r2).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return "Predicates.equalTo(" + this.a + ")";
        }
    }

    private static class g implements Predicate, Serializable {
        final Predicate a;

        g(Predicate r1) {
            this.a = (Predicate) Preconditions.checkNotNull(r1);
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean apply(Object r2) {
            return !this.a.apply(r2);
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean equals(Object r2) {
            if ((r2 instanceof g) == true) goto L5;
            return false;
        L5:
            return this.a.equals(((g) r2).a);
        }

        public int hashCode() {
            return ~this.a.hashCode();
        }

        public String toString() {
            return "Predicates.not(" + this.a + ")";
        }
    }

    static abstract enum h extends Enum implements Predicate {
        public static final h a = null;
        public static final h b = null;
        public static final h c = null;
        public static final h d = null;
        private static final /* synthetic */ h[] f = null;

        final enum a extends h {
            a(String r2, int r3) {
                super(r2, r3, null);
            }

            @Override // com.applovin.exoplayer2.common.base.Predicate
            public boolean apply(Object r1) {
                return true;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysTrue()";
            }
        }

        final enum b extends h {
            b(String r2, int r3) {
                super(r2, r3, null);
            }

            @Override // com.applovin.exoplayer2.common.base.Predicate
            public boolean apply(Object r1) {
                return false;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysFalse()";
            }
        }

        final enum c extends h {
            c(String r2, int r3) {
                super(r2, r3, null);
            }

            @Override // com.applovin.exoplayer2.common.base.Predicate
            public boolean apply(Object r1) {
                if (r1 != null) goto L4;
                return true;
            L4:
                return false;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.isNull()";
            }
        }

        final enum d extends h {
            d(String r2, int r3) {
                super(r2, r3, null);
            }

            @Override // com.applovin.exoplayer2.common.base.Predicate
            public boolean apply(Object r1) {
                if (r1 == null) goto L4;
                return true;
            L4:
                return false;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.notNull()";
            }
        }

        static {
            a = new a("ALWAYS_TRUE", 0);
            b = new b("ALWAYS_FALSE", 1);
            c = new c("IS_NULL", 2);
            d = new d("NOT_NULL", 3);
            f = a();
        }

        private h(String r1, int r2) {
            super(r1, r2);
        }

        /* synthetic */ h(String r1, int r2, a r3) {
            this(r1, r2);
        }

        private static /* synthetic */ h[] a() {
            return new h[]{a, b, c, d};
        }

        public static h valueOf(String r1) {
            return (h) Enum.valueOf(h.class, r1);
        }

        public static h[] values() {
            return (h[]) f.clone();
        }

        Predicate b() {
            return this;
        }
    }

    private static class i implements Predicate, Serializable {
        private final List a;

        private i(List r1) {
            this.a = r1;
        }

        /* synthetic */ i(List r1, a r2) {
            this(r1);
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean apply(Object r4) {
            int r1 = 0;
        L4:
            if (r1 >= this.a.size()) goto L10;
            if (((Predicate) this.a.get(r1)).apply(r4) == true) goto L7;
            r1 = r1 + 1;
            goto L4
        L7:
            return true;
        L10:
            return false;
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean equals(Object r2) {
            if ((r2 instanceof i) == true) goto L5;
            return false;
        L5:
            return this.a.equals(((i) r2).a);
        }

        public int hashCode() {
            return this.a.hashCode() + 87855567;
        }

        public String toString() {
            return Predicates.access$800("or", this.a);
        }
    }

    private static class j implements Predicate, Serializable {
        private final Class a;

        private j(Class r1) {
            this.a = (Class) Preconditions.checkNotNull(r1);
        }

        /* synthetic */ j(Class r1, a r2) {
            this(r1);
        }

        public boolean apply(Class r2) {
            return this.a.isAssignableFrom(r2);
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Object r1) {
            return apply((Class) r1);
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean equals(Object r3) {
            if ((r3 instanceof j) == true) goto L5;
            return false;
        L5:
            if (this.a != ((j) r3).a) goto L9;
            return true;
        L9:
            return false;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return "Predicates.subtypeOf(" + this.a.getName() + ")";
        }
    }

    private Predicates() {
    }

    static /* synthetic */ String access$800(String r0, Iterable r1) {
        return toStringHelper(r0, r1);
    }

    public static <T> Predicate<T> alwaysFalse() {
        return h.b.b();
    }

    public static <T> Predicate<T> alwaysTrue() {
        return h.a.b();
    }

    public static <T> Predicate<T> and(Predicate<? super T> r1, Predicate<? super T> r2) {
        return new b(asList((Predicate) Preconditions.checkNotNull(r1), (Predicate) Preconditions.checkNotNull(r2)), null);
    }

    public static <T> Predicate<T> and(Iterable<? extends Predicate<? super T>> r2) {
        return new b(defensiveCopy(r2), null);
    }

    @SafeVarargs
    public static <T> Predicate<T> and(Predicate<? super T>... r2) {
        return new b(defensiveCopy(r2), null);
    }

    private static <T> List<Predicate<? super T>> asList(Predicate<? super T> r2, Predicate<? super T> r3) {
        return Arrays.asList(new Predicate[]{r2, r3});
    }

    public static <A, B> Predicate<A> compose(Predicate<B> r2, Function<A, ? extends B> r3) {
        return new c(r2, r3, null);
    }

    static <T> List<T> defensiveCopy(Iterable<T> r2) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r0.add(Preconditions.checkNotNull(r3.next()));
        goto L4
    L6:
        return r0;
    }

    private static <T> List<T> defensiveCopy(T... r0) {
        return defensiveCopy(Arrays.asList(r0));
    }

    public static <T> Predicate<T> equalTo(@NullableDecl T r2) {
        if (r2 != null) goto L5;
        return isNull();
    L5:
        return new f(r2, null);
    }

    public static <T> Predicate<T> in(Collection<? extends T> r2) {
        return new d(r2, null);
    }

    public static Predicate<Object> instanceOf(Class<?> r2) {
        return new e(r2, null);
    }

    public static <T> Predicate<T> isNull() {
        return h.c.b();
    }

    public static <T> Predicate<T> not(Predicate<T> r1) {
        return new g(r1);
    }

    public static <T> Predicate<T> notNull() {
        return h.d.b();
    }

    public static <T> Predicate<T> or(Predicate<? super T> r1, Predicate<? super T> r2) {
        return new i(asList((Predicate) Preconditions.checkNotNull(r1), (Predicate) Preconditions.checkNotNull(r2)), null);
    }

    public static <T> Predicate<T> or(Iterable<? extends Predicate<? super T>> r2) {
        return new i(defensiveCopy(r2), null);
    }

    @SafeVarargs
    public static <T> Predicate<T> or(Predicate<? super T>... r2) {
        return new i(defensiveCopy(r2), null);
    }

    public static Predicate<Class<?>> subtypeOf(Class<?> r2) {
        return new j(r2, null);
    }

    private static String toStringHelper(String r2, Iterable<?> r3) {
        StringBuilder r0 = new StringBuilder("Predicates.");
        r0.append(r2);
        r0.append('(');
        Iterator<?> r4 = r3.iterator();
        boolean r5 = true;
    L4:
        if (r4.hasNext() == false) goto L9;
        Object r1 = r4.next();
        if (r5 == true) goto L8;
        r0.append(',');
    L8:
        r0.append(r1);
        r5 = false;
        goto L4
    L9:
        r0.append(')');
        return r0.toString();
    }
}
