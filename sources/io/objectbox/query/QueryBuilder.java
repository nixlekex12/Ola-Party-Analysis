package io.objectbox.query;

import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;
import io.objectbox.exception.DbException;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class QueryBuilder<T> {
    private final io.objectbox.a<T> a;
    private final long b;
    private long c;
    private long d;
    private long e;
    private Operator f;

    @Nullable
    private List<a<T, ?>> g;

    @Nullable
    private i<T> h;

    @Nullable
    private Comparator<T> i;
    private final boolean j;

    static final enum Operator extends Enum<Operator> {
        private static final /* synthetic */ Operator[] $VALUES = null;
        public static final Operator AND = null;
        public static final Operator NONE = null;
        public static final Operator OR = null;

        static {
            Operator r0 = new Operator("NONE", 0);
            NONE = r0;
            Operator r1 = new Operator("AND", 1);
            AND = r1;
            Operator r3 = new Operator("OR", 2);
            OR = r3;
            $VALUES = new Operator[]{r0, r1, r3};
        }

        private Operator(String r1, int r2) {
            super(r1, r2);
        }

        public static Operator valueOf(String r1) {
            return (Operator) Enum.valueOf(Operator.class, r1);
        }

        public static Operator[] values() {
            return (Operator[]) $VALUES.clone();
        }
    }

    public static final enum StringOrder extends Enum<StringOrder> {
        private static final /* synthetic */ StringOrder[] $VALUES = null;
        public static final StringOrder CASE_INSENSITIVE = null;
        public static final StringOrder CASE_SENSITIVE = null;

        static {
            StringOrder r0 = new StringOrder("CASE_INSENSITIVE", 0);
            CASE_INSENSITIVE = r0;
            StringOrder r1 = new StringOrder("CASE_SENSITIVE", 1);
            CASE_SENSITIVE = r1;
            $VALUES = new StringOrder[]{r0, r1};
        }

        private StringOrder(String r1, int r2) {
            super(r1, r2);
        }

        public static StringOrder valueOf(String r1) {
            return (StringOrder) Enum.valueOf(StringOrder.class, r1);
        }

        public static StringOrder[] values() {
            return (StringOrder[]) $VALUES.clone();
        }
    }

    @Internal
    public QueryBuilder(io.objectbox.a<T> r2, long r3, String r5) {
        this.f = Operator.NONE;
        this.a = r2;
        this.b = r3;
        long r4 = nativeCreate(r3, r5);
        this.c = r4;
        if (r4 == 0) goto L7;
        this.j = false;
        return;
    L7:
        throw new DbException("Could not create native query builder");
    }

    private void c(long r11) {
        Operator r0 = this.f;
        Operator r1 = Operator.NONE;
        if (r0 != r1) goto L5;
        this.d = r11;
    L10:
        this.e = r11;
        return;
    L5:
        if (r0 != Operator.OR) goto L7;
        boolean r9 = true;
    L8:
        this.d = nativeCombine(this.c, this.d, r11, r9);
        this.f = r1;
        goto L10
    L7:
        r9 = false;
        goto L8
    }

    private native long nativeBetween(long r1, int r3, double r4, double r6);

    private native long nativeBetween(long r1, int r3, long r4, long r6);

    private native long nativeBuild(long r1);

    private native long nativeCombine(long r1, long r3, long r5, boolean r7);

    private native long nativeContains(long r1, int r3, String r4, boolean r5);

    private native long nativeContainsElement(long r1, int r3, String r4, boolean r5);

    private native long nativeContainsKeyValue(long r1, int r3, String r4, String r5, boolean r6);

    private native long nativeCreate(long r1, String r3);

    private native void nativeDestroy(long r1);

    private native long nativeEndsWith(long r1, int r3, String r4, boolean r5);

    private native long nativeEqual(long r1, int r3, long r4);

    private native long nativeEqual(long r1, int r3, String r4, boolean r5);

    private native long nativeEqual(long r1, int r3, byte[] r4);

    private native long nativeGreater(long r1, int r3, double r4, boolean r6);

    private native long nativeGreater(long r1, int r3, long r4, boolean r6);

    private native long nativeGreater(long r1, int r3, String r4, boolean r5, boolean r6);

    private native long nativeGreater(long r1, int r3, byte[] r4, boolean r5);

    private native long nativeIn(long r1, int r3, int[] r4, boolean r5);

    private native long nativeIn(long r1, int r3, long[] r4, boolean r5);

    private native long nativeIn(long r1, int r3, String[] r4, boolean r5);

    private native long nativeLess(long r1, int r3, double r4, boolean r6);

    private native long nativeLess(long r1, int r3, long r4, boolean r6);

    private native long nativeLess(long r1, int r3, String r4, boolean r5, boolean r6);

    private native long nativeLess(long r1, int r3, byte[] r4, boolean r5);

    private native long nativeLink(long r1, long r3, int r5, int r6, int r7, int r8, boolean r9);

    private native long nativeNotEqual(long r1, int r3, long r4);

    private native long nativeNotEqual(long r1, int r3, String r4, boolean r5);

    private native long nativeNotNull(long r1, int r3);

    private native long nativeNull(long r1, int r3);

    private native void nativeOrder(long r1, int r3, int r4);

    private native long nativeRelationCount(long r1, long r3, int r5, int r6, int r7);

    private native void nativeSetParameterAlias(long r1, String r3);

    private native long nativeStartsWith(long r1, int r3, String r4, boolean r5);

    private void y() {
        if (this.c == 0) goto L6;
        return;
    L6:
        throw new IllegalStateException("This QueryBuilder has already been closed. Please use a new instance.");
    }

    private void z() {
        if (this.j == true) goto L6;
        return;
    L6:
        throw new IllegalStateException("This call is not supported on sub query builders (links)");
    }

    public QueryBuilder<T> a(Property<T> r9, double r10, double r12) {
        y();
        c(nativeBetween(this.c, r9.getId(), r10, r12));
        return this;
    }

    public Query<T> b() {
        z();
        y();
        if (this.f != Operator.NONE) goto L11;
        long r4 = nativeBuild(this.c);
        if (r4 == 0) goto L9;
        Query<T> r0 = new Query(this.a, r4, this.g, this.h, this.i);
        d();
        return r0;
    L9:
        throw new DbException("Could not create native query");
    L11:
        throw new IllegalStateException("Incomplete logic condition. Use or()/and() between two conditions only.");
    }

    public synchronized void d() {
        monitor-enter(this);
        long r0 = this.c;     // Catch: Throwable -> L10
        if (r0 == 0) goto L8;
        this.c = 0;     // Catch: Throwable -> L10
        if (this.j == true) goto L8;
        nativeDestroy(r0);     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public QueryBuilder<T> e(Property<T> r7, double r8, double r10) {
        return a(r7, r8 - r10, r8 + r10);
    }

    public QueryBuilder<T> f(Property<T> r7, long r8) {
        y();
        c(nativeEqual(this.c, r7.getId(), r8));
        return this;
    }

    protected void finalize() throws Throwable {
        d();
        super.finalize();
    }

    public QueryBuilder<T> g(Property<T> r7, String r8, StringOrder r9) {
        y();
        long r1 = this.c;
        int r3 = r7.getId();
        if (r9 != StringOrder.CASE_SENSITIVE) goto L5;
        boolean r5 = true;
    L6:
        c(nativeEqual(r1, r3, r8, r5));
        return this;
    L5:
        r5 = false;
        goto L6
    }

    public QueryBuilder<T> h(Property<T> r7, Date r8) {
        y();
        c(nativeEqual(this.c, r7.getId(), r8.getTime()));
        return this;
    }

    public QueryBuilder<T> i(Property<T> r7, boolean r8) {
        y();
        long r1 = this.c;
        int r3 = r7.getId();
        if (r8 == false) goto L5;
        long r9 = 1;
    L6:
        c(nativeEqual(r1, r3, r9));
        return this;
    L5:
        r9 = 0;
        goto L6
    }

    public QueryBuilder<T> j(Property<T> r3, byte[] r4) {
        y();
        c(nativeEqual(this.c, r3.getId(), r4));
        return this;
    }

    public QueryBuilder<T> k(Property<T> r8, double r9) {
        y();
        c(nativeGreater(this.c, r8.getId(), r9, false));
        return this;
    }

    public QueryBuilder<T> l(Property<T> r8, long r9) {
        y();
        c(nativeGreater(this.c, r8.getId(), r9, false));
        return this;
    }

    public QueryBuilder<T> m(Property<T> r8, String r9, StringOrder r10) {
        y();
        long r1 = this.c;
        int r3 = r8.getId();
        if (r10 != StringOrder.CASE_SENSITIVE) goto L5;
        boolean r5 = true;
    L6:
        c(nativeGreater(r1, r3, r9, r5, false));
        return this;
    L5:
        r5 = false;
        goto L6
    }

    public QueryBuilder<T> n(Property<T> r8, Date r9) {
        y();
        c(nativeGreater(this.c, r8.getId(), r9.getTime(), false));
        return this;
    }

    public QueryBuilder<T> o(Property<T> r7, byte[] r8) {
        y();
        c(nativeGreater(this.c, r7.getId(), r8, false));
        return this;
    }

    public QueryBuilder<T> p(Property<T> r8, double r9) {
        y();
        c(nativeLess(this.c, r8.getId(), r9, false));
        return this;
    }

    public QueryBuilder<T> q(Property<T> r8, long r9) {
        y();
        c(nativeLess(this.c, r8.getId(), r9, false));
        return this;
    }

    public QueryBuilder<T> r(Property<T> r8, String r9, StringOrder r10) {
        y();
        long r1 = this.c;
        int r3 = r8.getId();
        if (r10 != StringOrder.CASE_SENSITIVE) goto L5;
        boolean r5 = true;
    L6:
        c(nativeLess(r1, r3, r9, r5, false));
        return this;
    L5:
        r5 = false;
        goto L6
    }

    public QueryBuilder<T> s(Property<T> r8, Date r9) {
        y();
        c(nativeLess(this.c, r8.getId(), r9.getTime(), false));
        return this;
    }

    public QueryBuilder<T> t(Property<T> r7, byte[] r8) {
        y();
        c(nativeLess(this.c, r7.getId(), r8, false));
        return this;
    }

    public QueryBuilder<T> u(Property<T> r7, long r8) {
        y();
        c(nativeNotEqual(this.c, r7.getId(), r8));
        return this;
    }

    public QueryBuilder<T> v(Property<T> r7, String r8, StringOrder r9) {
        y();
        long r1 = this.c;
        int r3 = r7.getId();
        if (r9 != StringOrder.CASE_SENSITIVE) goto L5;
        boolean r5 = true;
    L6:
        c(nativeNotEqual(r1, r3, r8, r5));
        return this;
    L5:
        r5 = false;
        goto L6
    }

    public QueryBuilder<T> w(Property<T> r7, Date r8) {
        y();
        c(nativeNotEqual(this.c, r7.getId(), r8.getTime()));
        return this;
    }

    public QueryBuilder<T> x(Property<T> r7, boolean r8) {
        y();
        long r1 = this.c;
        int r3 = r7.getId();
        if (r8 == false) goto L5;
        long r9 = 1;
    L6:
        c(nativeNotEqual(r1, r3, r9));
        return this;
    L5:
        r9 = 0;
        goto L6
    }
}
