package com.hiyo.grace;

import com.hiyo.grace.task.GraceRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class Grace {

    @NotNull
    public static final Companion n = null;

    @NotNull
    private static final List<com.hago.kmmbase.p<Grace>> o = null;
    private static final boolean p = false;

    @NotNull
    private static final com.hago.kmmbase.k q = null;
    private final int a;

    @Nullable
    private final t0 b;

    @NotNull
    private final t c;

    @NotNull
    private final u0 d;

    @NotNull
    private final List<s0.a> e;

    @Nullable
    private final List<j.a> f;

    @Nullable
    private final List<q1> g;

    @Nullable
    private final List<i0> h;

    @Nullable
    private final String i;

    @Nullable
    private final v1 j;

    @Nullable
    private final com.hiyo.grace.singlerequest.strategy.b k;

    @Nullable
    private final List<b0> l;

    @NotNull
    private final u m;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ void a(Companion r0, Grace r1) {
            r0.b(r1);
        }

        private final void b(final Grace r4) {
            com.hago.kmmbase.l.b(Grace.e(), null, new Grace$Companion$addClient$1(r4), 1, null);
        }

        public final boolean c() {
            com.hago.kmmbase.k.b(Grace.e(), null, 1, null);     // Catch: Throwable -> L14
            Iterator r2 = Grace.c().iterator();     // Catch: Throwable -> L14
        L5:
            if (r2.hasNext() == false) goto L12;
            Grace r3 = (Grace) ((com.hago.kmmbase.p) r2.next()).a();     // Catch: Throwable -> L14
            if (r3 == null) goto L5;
            if (r3.P() == false) goto L5;
            com.hago.kmmbase.k.d(Grace.e(), null, 1, null);
            return true;
        L12:
            com.hago.kmmbase.k.d(Grace.e(), null, 1, null);
            return Grace.d();
        L14:
            th = move-exception;
            com.hago.kmmbase.k.d(Grace.e(), null, 1, null);
            throw th;
        }

        public final void d() {
            com.hiyo.grace.singlerequest.j.a.f();
        }
    }

    @Metadata
    public static class a {

        @Nullable
        private Object a;

        @Nullable
        private t0 b;

        @NotNull
        private final List<s0.a> c;

        @Nullable
        private List<? extends j.a> d;

        @NotNull
        private final List<q1> e;

        @Nullable
        private String f;

        @Nullable
        private v1 g;

        @Nullable
        private com.hiyo.grace.singlerequest.strategy.b h;

        @NotNull
        private u0.a i;

        @NotNull
        private t.a j;

        @Nullable
        private List<i0> k;
        private boolean l;

        @Nullable
        private com.hago.kmmbase.g m;

        @Nullable
        private w1 n;

        @Nullable
        private q0 o;

        @Nullable
        private n0 p;
        private int q;

        @NotNull
        private final ArrayList<b0> r;

        public a() {
            this.c = new ArrayList();
            this.e = new ArrayList();
            this.i = new u0.a();
            this.j = new t.a();
            this.q = 2;
            this.r = new ArrayList();
        }

        public a(@NotNull Grace r6) {
            Intrinsics.checkNotNullParameter(r6, "grace");
            ArrayList r0 = new ArrayList();
            this.c = r0;
            ArrayList r1 = new ArrayList();
            this.e = r1;
            this.i = new u0.a();
            this.j = new t.a();
            this.q = 2;
            ArrayList<b0> r2 = new ArrayList();
            this.r = r2;
            this.a = r6.f();
            r0.addAll(r6.y());
            this.d = r6.t();
            List<q1> r3 = r6.A();
            boolean r4 = false;
            if (r3 != null) goto L5;
        L8:
            boolean r5 = true;
        L9:
            if (r5 == true) goto L11;
            r1.addAll(r6.A());
        L11:
            List<b0> r7 = r6.s();
            if (r7 != null) goto L14;
        L17:
            boolean r8 = true;
        L18:
            if (r8 == true) goto L20;
            r2.addAll(r6.s());
        L20:
            this.b = r6.z();
            this.g = r6.B();
            this.h = r6.D();
            this.f = r6.u();
            List<i0> r9 = r6.C();
            if (r9 != null) goto L23;
        L24:
            r4 = true;
        L25:
            if (r4 == true) goto L27;
            ArrayList r10 = new ArrayList();
            this.k = r10;
            r10.addAll(r9);
        L27:
            this.i = r6.w().p();
            this.j = r6.v().d();
            this.o = r6.k().s();
            this.p = r6.k().q();
            this.q = r6.x();
            this.n = r6.L();
            this.m = r6.r();
            this.l = r6.P();
            return;
        L23:
            if (r9.isEmpty() == false) goto L25;
        L14:
            if (r7.isEmpty() == true) goto L17;
            r8 = false;
            goto L18
        L5:
            if (r3.isEmpty() == true) goto L8;
            r5 = false;
            goto L9
        }

        @NotNull
        public final a A(long r2) {
            this.i.k(r2);
            return this;
        }

        @NotNull
        public final a a(@Nullable b0 r2) {
            if (r2 != null) goto L4;
        L6:
            return this;
        L4:
            if (this.r.contains(r2) == true) goto L6;
            this.r.add(r2);
            goto L6
        }

        @NotNull
        public final a b(@NotNull s0.a r2) {
            Intrinsics.checkNotNullParameter(r2, "factory");
            this.c.add(r2);
            return this;
        }

        @NotNull
        public final a c(@Nullable i0 r2) {
            if (r2 != null) goto L4;
        L9:
            return this;
        L4:
            if (this.k != null) goto L6;
            this.k = new ArrayList();
        L6:
            List<i0> r0 = this.k;
            if (r0 == null) goto L9;
            r0.add(r2);
            goto L9
        }

        @NotNull
        public final a d(@NotNull q1 r2) {
            Intrinsics.checkNotNullParameter(r2, "requestInterceptor");
            this.e.add(r2);
            return this;
        }

        @NotNull
        public final a e(@Nullable Object r1) {
            this.a = r1;
            return this;
        }

        @NotNull
        public final Grace f() {
            n0 r5 = this.p;
            q0 r1 = this.o;
            boolean r2 = false;
            if (r1 != null) goto L5;
        L7:
            if (r2 == true) goto L9;
            q0 r3 = null;
        L10:
            q0 r6 = r3;
            return new Grace(com.hiyo.grace.bridge.f.b(this.a, this.l, this.m, this.n, r5, r6, this.q), this.q, this.b, this.j.a(), this.i.a(), this.c, this.d, this.e, this.k, this.f, this.g, this.h, this.r);
        L9:
            r3 = this.o;
            goto L10
        L5:
            if (this.q != r1.e()) goto L7;
            r2 = true;
            goto L7
        }

        @NotNull
        public final a g(@NotNull c0 r2) {
            Intrinsics.checkNotNullParameter(r2, "executor");
            this.i.b(r2);
            return this;
        }

        @NotNull
        public final a h(long r2) {
            this.i.c(r2);
            return this;
        }

        @NotNull
        public final a i(int r2, int r3) {
            this.i.d(r2, r3);
            return this;
        }

        @NotNull
        public final a j(@NotNull List<? extends j.a> r2) {
            Intrinsics.checkNotNullParameter(r2, "factory");
            this.d = r2;
            return this;
        }

        @NotNull
        public final a k(boolean r1) {
            this.l = r1;
            return this;
        }

        @NotNull
        public final a l(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "networkName");
            this.f = r2;
            return this;
        }

        @NotNull
        public final a m(@Nullable v r2) {
            this.i.e(r2);
            return this;
        }

        @NotNull
        public final a n(boolean r2) {
            this.i.f(r2);
            return this;
        }

        @NotNull
        public final a o(@Nullable com.hago.kmmbase.g r2) {
            this.m = new j0(r2);
            return this;
        }

        @NotNull
        public final a p(int r1) {
            this.q = r1;
            return this;
        }

        @NotNull
        public final a q(@Nullable t0 r1) {
            this.b = r1;
            a(r1);
            return this;
        }

        @NotNull
        public final a r(@Nullable o1 r2) {
            this.j.b(r2);
            return this;
        }

        @NotNull
        public final a s(@Nullable u1 r2) {
            this.j.c(r2);
            return this;
        }

        @NotNull
        public final a t(@Nullable w1 r1) {
            this.n = r1;
            return this;
        }

        @NotNull
        public final a u(@Nullable com.hiyo.grace.singlerequest.metric.a r2) {
            this.j.d(r2);
            return this;
        }

        @NotNull
        public final a v(long r2) {
            this.i.g(r2);
            return this;
        }

        @NotNull
        public final a w(@Nullable c0 r2) {
            this.i.h(r2);
            return this;
        }

        @NotNull
        public final a x(@Nullable c0 r2) {
            this.i.i(r2);
            return this;
        }

        @NotNull
        public final a y(long r2) {
            this.i.j(r2);
            return this;
        }

        @NotNull
        public final a z(@Nullable v1 r1) {
            this.g = r1;
            return this;
        }
    }

    static {
        n = new Companion(null);
        o = new ArrayList();
        p = com.hiyo.grace.common.k.a();
        q = new com.hago.kmmbase.k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Grace(@NotNull a0 r2, int r3, @Nullable t0 r4, @NotNull t r5, @NotNull u0 r6, @NotNull List<? extends s0.a> r7, @Nullable List<? extends j.a> r8, @Nullable List<? extends q1> r9, @Nullable List<? extends i0> r10, @Nullable String r11, @Nullable v1 r12, @Nullable com.hiyo.grace.singlerequest.strategy.b r13, @Nullable List<? extends b0> r14) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r5, "mDevelopConfig");
        Intrinsics.checkNotNullParameter(r6, "mGeneralConfig");
        Intrinsics.checkNotNullParameter(r7, "mNetworkAdapterFactories");
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.e = r7;
        this.f = r8;
        this.g = r9;
        this.h = r10;
        this.i = r11;
        this.j = r12;
        this.k = r13;
        this.l = r14;
        DefaultDispatchContext r15 = new DefaultDispatchContext(this, r2);
        this.m = r15;
        com.hiyo.grace.bridge.f.a(r2.appContext());
        c0 r16 = r15.pool();
        if (r16 == null) goto L5;
        r16.execute(new z(this));
    L5:
        Companion.a(n, this);
        r15.i("Grace", "new instance");
    }

    public static /* synthetic */ void a(Grace r0) {
        b(r0);
    }

    private static final void b(Grace r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        List<b0> r0 = r3.l;
        if (r0 == null) goto L8;
        Iterator<T> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        ((b0) r1.next()).a(r3.m);
        goto L6
    L10:
        return;
    }

    public static final /* synthetic */ List c() {
        return o;
    }

    public static final /* synthetic */ boolean d() {
        return p;
    }

    public static final /* synthetic */ com.hago.kmmbase.k e() {
        return q;
    }

    @Nullable
    public final List<q1> A() {
        return this.g;
    }

    @Nullable
    public final v1 B() {
        return this.j;
    }

    @Nullable
    public final List<i0> C() {
        return this.h;
    }

    @Nullable
    public final com.hiyo.grace.singlerequest.strategy.b D() {
        return this.k;
    }

    @Nullable
    public final t0 E() {
        return this.b;
    }

    @NotNull
    public final c0 F() {
        return this.d.k();
    }

    @NotNull
    public final c0 G() {
        return this.d.l();
    }

    @Nullable
    public final o1 H() {
        return this.c.a();
    }

    @Nullable
    public final u1 I() {
        return this.c.b();
    }

    @Nullable
    public final List<i0> J() {
        return this.h;
    }

    public final long K() {
        return this.d.e();
    }

    @Nullable
    public final w1 L() {
        return this.m.getStatListener();
    }

    @NotNull
    public final c0 M() {
        return this.d.g();
    }

    @Nullable
    public final com.hiyo.grace.singlerequest.metric.a N() {
        return this.c.c();
    }

    @Nullable
    public final com.hiyo.grace.singlerequest.strategy.b O() {
        return this.k;
    }

    public final boolean P() {
        return this.m.isDebuggable();
    }

    public final boolean Q() {
        return this.d.o();
    }

    @NotNull
    public final a R() {
        return new a(this);
    }

    @NotNull
    public final <T> g<T> S(@NotNull Request<T> r10) {
        Intrinsics.checkNotNullParameter(r10, "request");
        return new h1(new RequestAdapter(this, r10, this.e, this.b, this.g, q(), this.f));
    }

    @Nullable
    public final <T> y1 T(@NotNull Request<T> r10, @Nullable z1 r11) {
        Intrinsics.checkNotNullParameter(r10, "request");
        RequestAdapter r0 = new RequestAdapter(this, r10, this.e, this.b, this.g, q(), this.f);
        Intrinsics.e(r11);
        return r0.O(r11);
    }

    public final void U(int r5, @NotNull List<s0.a.C0498a> r6) {
        Intrinsics.checkNotNullParameter(r6, "hosts");
        new m1(this.m, this.e, this.b).p(r5, r6);
    }

    public final void V(@NotNull List<s0.a.C0498a> r2) {
        Intrinsics.checkNotNullParameter(r2, "hosts");
        U(1, r2);
    }

    public final void W(long r2, @NotNull Runnable r4) {
        Intrinsics.checkNotNullParameter(r4, "task");
        this.d.l().execute(r2, r4);
    }

    public final void X(@NotNull Runnable r2) {
        Intrinsics.checkNotNullParameter(r2, "task");
        this.d.l().execute(r2);
    }

    @Nullable
    public final Object f() {
        return this.m.appContext();
    }

    public final void g(@NotNull Runnable r2) {
        Intrinsics.checkNotNullParameter(r2, "task");
        this.d.l().cancel(r2);
    }

    public final void h(@Nullable Object r5) {
        new m1(this.m, this.e, this.b).e(r5);
    }

    public final void i(@Nullable String r5) {
        new m1(this.m, this.e, this.b).h(r5);
    }

    public final void j(@Nullable String r5, @NotNull String... r6) {
        Intrinsics.checkNotNullParameter(r6, "hosts");
        new m1(this.m, this.e, this.b).i(r5, r6);
    }

    @NotNull
    public final u k() {
        return this.m;
    }

    public final void l(long r8, @NotNull Runnable r10, @Nullable Runnable r11) {
        Intrinsics.checkNotNullParameter(r10, "successTask");
        new GraceRunnable(this, r8, r10, r11).h();
    }

    public final void m(@NotNull Runnable r2) {
        Intrinsics.checkNotNullParameter(r2, "task");
        this.d.k().execute(r2);
    }

    @Nullable
    public final r0<?> n() {
        String r0 = this.i;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L16;
        Iterator<s0.a> r2 = this.e.iterator();
    L12:
        if (r2.hasNext() == false) goto L21;
        r0<?> r3 = r2.next().c(this.m, this.i);
        if (r3 == null) goto L12;
        return r3;
    L21:
        return null;
    L16:
        return null;
    L5:
        if (r0.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    @Nullable
    public final r0<?> o(@Nullable String r4) {
        if (r4 != null) goto L4;
    L7:
        boolean r0 = true;
    L8:
        if (r0 == true) goto L15;
        Iterator<s0.a> r1 = this.e.iterator();
    L11:
        if (r1.hasNext() == false) goto L20;
        r0<?> r2 = r1.next().c(this.m, r4);
        if (r2 == null) goto L11;
        return r2;
    L20:
        return null;
    L15:
        return null;
    L4:
        if (r4.length() == 0) goto L7;
        r0 = false;
        goto L8
    }

    @NotNull
    public final List<r0<?>> p() {
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = this.e.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r0.addAll(((s0.a) r1.next()).b(this.m));
        goto L4
    L6:
        return r0;
    }

    @Nullable
    public final c0 q() {
        return this.d.a();
    }

    @Nullable
    public final com.hago.kmmbase.g r() {
        return this.m.logger();
    }

    @Nullable
    public final List<b0> s() {
        return this.l;
    }

    @Nullable
    public final List<j.a> t() {
        return this.f;
    }

    @Nullable
    public final String u() {
        return this.i;
    }

    @NotNull
    public final t v() {
        return this.c;
    }

    @NotNull
    public final u0 w() {
        return this.d;
    }

    public final int x() {
        return this.a;
    }

    @NotNull
    public final List<s0.a> y() {
        return this.e;
    }

    @Nullable
    public final t0 z() {
        return this.b;
    }
}
