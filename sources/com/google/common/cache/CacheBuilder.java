package com.google.common.cache;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Equivalence;
import com.google.common.base.Suppliers;
import com.google.common.base.o;
import com.google.common.base.s;
import com.google.common.base.u;
import com.google.errorprone.annotations.CheckReturnValue;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class CacheBuilder<K, V> {
    static final s<? extends com.google.common.cache.b> q = null;
    static final d r = null;
    static final s<com.google.common.cache.b> s = null;
    static final u t = null;
    private static final Logger u = null;
    boolean a;
    int b;
    int c;
    long d;
    long e;
    j<? super K, ? super V> f;
    LocalCache.Strength g;
    LocalCache.Strength h;
    long i;
    long j;
    long k;
    Equivalence<Object> l;
    Equivalence<Object> m;
    i<? super K, ? super V> n;
    u o;
    s<? extends com.google.common.cache.b> p;

    static final enum NullListener extends Enum<NullListener> implements i<Object, Object> {
        private static final /* synthetic */ NullListener[] $VALUES = null;
        public static final NullListener INSTANCE = null;

        private static /* synthetic */ NullListener[] $values() {
            return new NullListener[]{INSTANCE};
        }

        static {
            INSTANCE = new NullListener("INSTANCE", 0);
            $VALUES = $values();
        }

        private NullListener(String r1, int r2) {
            super(r1, r2);
        }

        public static NullListener valueOf(String r1) {
            return (NullListener) Enum.valueOf(NullListener.class, r1);
        }

        public static NullListener[] values() {
            return (NullListener[]) $VALUES.clone();
        }

        @Override // com.google.common.cache.i
        public void onRemoval(RemovalNotification<Object, Object> r1) {
        }
    }

    static final enum OneWeigher extends Enum<OneWeigher> implements j<Object, Object> {
        private static final /* synthetic */ OneWeigher[] $VALUES = null;
        public static final OneWeigher INSTANCE = null;

        private static /* synthetic */ OneWeigher[] $values() {
            return new OneWeigher[]{INSTANCE};
        }

        static {
            INSTANCE = new OneWeigher("INSTANCE", 0);
            $VALUES = $values();
        }

        private OneWeigher(String r1, int r2) {
            super(r1, r2);
        }

        public static OneWeigher valueOf(String r1) {
            return (OneWeigher) Enum.valueOf(OneWeigher.class, r1);
        }

        public static OneWeigher[] values() {
            return (OneWeigher[]) $VALUES.clone();
        }

        @Override // com.google.common.cache.j
        public int weigh(Object r1, Object r2) {
            return 1;
        }
    }

    class a implements com.google.common.cache.b {
        a() {
        }

        @Override // com.google.common.cache.b
        public void a(int r1) {
        }

        @Override // com.google.common.cache.b
        public void b() {
        }

        @Override // com.google.common.cache.b
        public void c(long r1) {
        }

        @Override // com.google.common.cache.b
        public void d(int r1) {
        }

        @Override // com.google.common.cache.b
        public void e(long r1) {
        }

        @Override // com.google.common.cache.b
        public d f() {
            return CacheBuilder.r;
        }
    }

    class b implements s<com.google.common.cache.b> {
        b() {
        }

        public com.google.common.cache.b a() {
            return new com.google.common.cache.a();
        }

        @Override // com.google.common.base.s
        public /* bridge */ /* synthetic */ com.google.common.cache.b get() {
            return a();
        }
    }

    class c extends u {
        c() {
        }

        @Override // com.google.common.base.u
        public long a() {
            return 0;
        }
    }

    static {
        q = Suppliers.a(new a());
        r = new d(0, 0, 0, 0, 0, 0);
        s = new b();
        t = new c();
        u = Logger.getLogger(CacheBuilder.class.getName());
    }

    private CacheBuilder() {
        this.a = true;
        this.b = -1;
        this.c = -1;
        this.d = -1;
        this.e = -1;
        this.i = -1;
        this.j = -1;
        this.k = -1;
        this.p = q;
    }

    private void c() {
        if (this.k != (-1)) goto L5;
        boolean r0 = true;
    L6:
        o.w(r0, "refreshAfterWrite requires a LoadingCache");
        return;
    L5:
        r0 = false;
        goto L6
    }

    private void d() {
        boolean r1 = true;
        if (this.f != null) goto L11;
        if (this.e == (-1)) goto L8;
        r1 = false;
    L8:
        String r0 = "maximumWeight requires weigher";
    L9:
        o.w(r1, r0);
        return;
    L11:
        if (this.a == false) goto L18;
        if (this.e != (-1)) goto L16;
        r1 = false;
    L16:
        r0 = "weigher requires maximumWeight";
        goto L9
    L18:
        if (this.e != (-1)) goto L22;
        u.log(Level.WARNING, "ignoring weigher specified without maximumWeight");
        return;
    }

    @CheckReturnValue
    public static CacheBuilder<Object, Object> y() {
        return new CacheBuilder();
    }

    CacheBuilder<K, V> A(LocalCache.Strength r4) {
        LocalCache.Strength r0 = this.g;
        if (r0 != null) goto L5;
        boolean r1 = true;
    L6:
        o.z(r1, "Key strength was already set to %s", r0);
        this.g = (LocalCache.Strength) o.p(r4);
        return this;
    L5:
        r1 = false;
        goto L6
    }

    CacheBuilder<K, V> B(LocalCache.Strength r4) {
        LocalCache.Strength r0 = this.h;
        if (r0 != null) goto L5;
        boolean r1 = true;
    L6:
        o.z(r1, "Value strength was already set to %s", r0);
        this.h = (LocalCache.Strength) o.p(r4);
        return this;
    L5:
        r1 = false;
        goto L6
    }

    public CacheBuilder<K, V> C(u r2) {
        if (this.o != null) goto L5;
        boolean r0 = true;
    L6:
        o.v(r0);
        this.o = (u) o.p(r2);
        return this;
    L5:
        r0 = false;
        goto L6
    }

    @GwtIncompatible
    CacheBuilder<K, V> D(Equivalence<Object> r4) {
        Equivalence<Object> r0 = this.m;
        if (r0 != null) goto L5;
        boolean r1 = true;
    L6:
        o.z(r1, "value equivalence was already set to %s", r0);
        this.m = (Equivalence) o.p(r4);
        return this;
    L5:
        r1 = false;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    @GwtIncompatible
    public <K1 extends K, V1 extends V> CacheBuilder<K1, V1> E(j<? super K1, ? super V1> r8) {
        boolean r1 = true;
        if (this.f != null) goto L5;
        boolean r0 = true;
    L6:
        o.v(r0);
        if (this.a == false) goto L13;
        long r3 = this.d;
        if (r3 == (-1)) goto L12;
        r1 = false;
    L12:
        o.y(r1, "weigher can not be combined with maximum size", r3);
    L13:
        this.f = (j) o.p(r8);
        return this;
    L5:
        r0 = false;
        goto L6
    }

    @CheckReturnValue
    public <K1 extends K, V1 extends V> com.google.common.cache.c<K1, V1> a() {
        d();
        c();
        return new LocalCache.LocalManualCache(this);
    }

    @CheckReturnValue
    public <K1 extends K, V1 extends V> f<K1, V1> b(CacheLoader<? super K1, V1> r2) {
        d();
        return new LocalCache.LocalLoadingCache(this, r2);
    }

    public CacheBuilder<K, V> e(int r6) {
        int r0 = this.c;
        boolean r1 = true;
        if (r0 != (-1)) goto L5;
        boolean r3 = true;
    L6:
        o.x(r3, "concurrency level was already set to %s", r0);
        if (r6 > 0) goto L10;
        r1 = false;
    L10:
        o.d(r1);
        this.c = r6;
        return this;
    L5:
        r3 = false;
        goto L6
    }

    public CacheBuilder<K, V> f(long r8, TimeUnit r10) {
        long r0 = this.j;
        boolean r2 = true;
        if (r0 != (-1)) goto L5;
        boolean r4 = true;
    L6:
        o.y(r4, "expireAfterAccess was already set to %s ns", r0);
        if (r8 >= 0) goto L10;
        r2 = false;
    L10:
        o.j(r2, "duration cannot be negative: %s %s", r8, r10);
        this.j = r10.toNanos(r8);
        return this;
    L5:
        r4 = false;
        goto L6
    }

    public CacheBuilder<K, V> g(long r8, TimeUnit r10) {
        long r0 = this.i;
        boolean r2 = true;
        if (r0 != (-1)) goto L5;
        boolean r4 = true;
    L6:
        o.y(r4, "expireAfterWrite was already set to %s ns", r0);
        if (r8 >= 0) goto L10;
        r2 = false;
    L10:
        o.j(r2, "duration cannot be negative: %s %s", r8, r10);
        this.i = r10.toNanos(r8);
        return this;
    L5:
        r4 = false;
        goto L6
    }

    int h() {
        int r0 = this.c;
        if (r0 != (-1)) goto L6;
        return 4;
    L6:
        return r0;
    }

    long i() {
        long r0 = this.j;
        if (r0 != (-1)) goto L6;
        return 0;
    L6:
        return r0;
    }

    long j() {
        long r0 = this.i;
        if (r0 != (-1)) goto L6;
        return 0;
    L6:
        return r0;
    }

    int k() {
        int r0 = this.b;
        if (r0 != (-1)) goto L6;
        return 16;
    L6:
        return r0;
    }

    Equivalence<Object> l() {
        return (Equivalence) com.google.common.base.j.a(this.l, m().defaultEquivalence());
    }

    LocalCache.Strength m() {
        return (LocalCache.Strength) com.google.common.base.j.a(this.g, LocalCache.Strength.STRONG);
    }

    long n() {
        if (this.i != 0) goto L5;
    L12:
        return 0;
    L5:
        if (this.j == 0) goto L12;
        if (this.f != null) goto L11;
        return this.d;
    L11:
        return this.e;
    }

    long o() {
        long r0 = this.k;
        if (r0 != (-1)) goto L6;
        return 0;
    L6:
        return r0;
    }

    <K1 extends K, V1 extends V> i<K1, V1> p() {
        return (i) com.google.common.base.j.a(this.n, NullListener.INSTANCE);
    }

    s<? extends com.google.common.cache.b> q() {
        return this.p;
    }

    u r(boolean r2) {
        u r0 = this.o;
        if (r0 == null) goto L5;
        return r0;
    L5:
        if (r2 == false) goto L8;
        return u.b();
    L8:
        return t;
    }

    Equivalence<Object> s() {
        return (Equivalence) com.google.common.base.j.a(this.m, t().defaultEquivalence());
    }

    LocalCache.Strength t() {
        return (LocalCache.Strength) com.google.common.base.j.a(this.h, LocalCache.Strength.STRONG);
    }

    public String toString() {
        com.google.common.base.j.b r0 = com.google.common.base.j.b(this);
        int r1 = this.b;
        if (r1 == (-1)) goto L5;
        r0.b("initialCapacity", r1);
    L5:
        int r2 = this.c;
        if (r2 == (-1)) goto L8;
        r0.b("concurrencyLevel", r2);
    L8:
        long r3 = this.d;
        if (r3 == (-1)) goto L11;
        r0.c("maximumSize", r3);
    L11:
        long r4 = this.e;
        if (r4 == (-1)) goto L14;
        r0.c("maximumWeight", r4);
    L14:
        long r5 = this.i;
        if (r5 == (-1)) goto L17;
        StringBuilder r7 = new StringBuilder(22);
        r7.append(r5);
        r7.append("ns");
        r0.d("expireAfterWrite", r7.toString());
    L17:
        long r6 = this.j;
        if (r6 == (-1)) goto L20;
        StringBuilder r8 = new StringBuilder(22);
        r8.append(r6);
        r8.append("ns");
        r0.d("expireAfterAccess", r8.toString());
    L20:
        LocalCache.Strength r9 = this.g;
        if (r9 == null) goto L23;
        r0.d("keyStrength", com.google.common.base.a.c(r9.toString()));
    L23:
        LocalCache.Strength r10 = this.h;
        if (r10 == null) goto L27;
        r0.d("valueStrength", com.google.common.base.a.c(r10.toString()));
    L27:
        if (this.l == null) goto L30;
        r0.j("keyEquivalence");
    L30:
        if (this.m == null) goto L33;
        r0.j("valueEquivalence");
    L33:
        if (this.n == null) goto L36;
        r0.j("removalListener");
    L36:
        return r0.toString();
    }

    <K1 extends K, V1 extends V> j<K1, V1> u() {
        return (j) com.google.common.base.j.a(this.f, OneWeigher.INSTANCE);
    }

    @GwtIncompatible
    CacheBuilder<K, V> v(Equivalence<Object> r4) {
        Equivalence<Object> r0 = this.l;
        if (r0 != null) goto L5;
        boolean r1 = true;
    L6:
        o.z(r1, "key equivalence was already set to %s", r0);
        this.l = (Equivalence) o.p(r4);
        return this;
    L5:
        r1 = false;
        goto L6
    }

    public CacheBuilder<K, V> w(long r9) {
        long r0 = this.d;
        boolean r4 = true;
        if (r0 != (-1)) goto L5;
        boolean r6 = true;
    L6:
        o.y(r6, "maximum size was already set to %s", r0);
        long r1 = this.e;
        if (r1 != (-1)) goto L9;
        boolean r2 = true;
    L10:
        o.y(r2, "maximum weight was already set to %s", r1);
        if (this.f != null) goto L13;
        boolean r3 = true;
    L14:
        o.w(r3, "maximum size can not be combined with weigher");
        if (r9 >= 0) goto L18;
        r4 = false;
    L18:
        o.e(r4, "maximum size must not be negative");
        this.d = r9;
        return this;
    L13:
        r3 = false;
        goto L14
    L9:
        r2 = false;
        goto L10
    L5:
        r6 = false;
        goto L6
    }

    @GwtIncompatible
    public CacheBuilder<K, V> x(long r9) {
        long r0 = this.e;
        boolean r4 = true;
        if (r0 != (-1)) goto L5;
        boolean r6 = true;
    L6:
        o.y(r6, "maximum weight was already set to %s", r0);
        long r1 = this.d;
        if (r1 != (-1)) goto L9;
        boolean r2 = true;
    L10:
        o.y(r2, "maximum size was already set to %s", r1);
        if (r9 >= 0) goto L14;
        r4 = false;
    L14:
        o.e(r4, "maximum weight must not be negative");
        this.e = r9;
        return this;
    L9:
        r2 = false;
        goto L10
    L5:
        r6 = false;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    @CheckReturnValue
    public <K1 extends K, V1 extends V> CacheBuilder<K1, V1> z(i<? super K1, ? super V1> r2) {
        if (this.n != null) goto L5;
        boolean r0 = true;
    L6:
        o.v(r0);
        this.n = (i) o.p(r2);
        return this;
    L5:
        r0 = false;
        goto L6
    }
}
