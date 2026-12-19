package com.hiyo.grace;

import com.hago.kmmbase.PlatformUtils;
import com.hiyo.grace.exception.CancelException;
import com.hiyo.grace.exception.GraceCodeException;
import com.hiyo.grace.exception.NetworkMissException;
import com.hiyo.grace.exception.NoneCallbackExecutorException;
import com.hiyo.grace.exception.UnknownException;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class RequestAdapter<T> implements g<T> {

    @NotNull
    public static final a A = null;

    @NotNull
    private static final kotlinx.atomicfu.c B = null;

    @NotNull
    private final Grace a;

    @NotNull
    private Request<T> b;

    @NotNull
    private final List<s0.a> c;

    @Nullable
    private final t0 d;

    @Nullable
    private final List<q1> e;

    @Nullable
    private final c0 f;

    @Nullable
    private final List<j.a> g;

    @Nullable
    private Request<T> h;

    @NotNull
    private final kotlinx.atomicfu.a i;

    @NotNull
    private final com.hago.kmmbase.k j;

    @Nullable
    private m0<T> k;

    @Nullable
    private Throwable l;
    private boolean m;
    private boolean n;

    @Nullable
    private final Request.c o;

    @Nullable
    private final o1 p;
    private final int q;

    @NotNull
    private final String r;

    @Nullable
    private String s;

    @Nullable
    private Map<String, String> t;

    @Nullable
    private final v1 u;

    @Nullable
    private final com.hiyo.grace.singlerequest.strategy.b v;
    private int w;

    @Nullable
    private com.hiyo.grace.singlerequest.a x;

    @NotNull
    private final kotlinx.atomicfu.a y;

    @Nullable
    private String z;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ int a(a r0) {
            return r0.b();
        }

        private final int b() {
            return RequestAdapter.n().f();
        }
    }

    @Metadata
    public interface b<T> {
        void a(@Nullable r1<T> r1);

        void onError(@NotNull Throwable r1);
    }

    @Metadata
    public static final class c implements b<T> {
        final /* synthetic */ RequestAdapter<T> a;

        c(RequestAdapter<T> r1) {
            this.a = r1;
        }

        @Override // com.hiyo.grace.RequestAdapter.b
        public void a(@Nullable r1<T> r2) {
            RequestAdapter.o(this.a);
            this.a.t(r2);
        }

        @Override // com.hiyo.grace.RequestAdapter.b
        public void onError(@NotNull Throwable r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
            RequestAdapter.o(this.a);
            this.a.r(r2);
        }
    }

    @Metadata
    public static final class d implements m0.a {
        final /* synthetic */ RequestAdapter<T> a;
        final /* synthetic */ h<T> b;
        final /* synthetic */ Request<T> c;
        final /* synthetic */ b<T> d;

        d(RequestAdapter<T> r1, h<T> r2, Request<T> r3, b<T> r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.hiyo.grace.m0.a
        public void a(@NotNull IOException r2) {
            Intrinsics.checkNotNullParameter(r2, "ex");
            b<T> r0 = this.d;
            if (r0 == null) goto L6;
            r0.onError(r2);
            return;
        }

        @Override // com.hiyo.grace.m0.a
        public void b(@NotNull com.hiyo.grace.a r3) {
            Intrinsics.checkNotNullParameter(r3, "abstractResponse");
            r1<T> r4 = this.a.Y(r3, this.b);     // Catch: IOException -> L11
            if (r4 == null) goto L7;
            r4.l(this.c);     // Catch: IOException -> L11
        L7:
            b<T> r0 = this.d;     // Catch: IOException -> L11
            if (r0 == null) goto L18;
            r0.a(r4);     // Catch: IOException -> L11
            return;
        L18:
            return;
        L11:
            e = move-exception;
            b<T> r1 = this.d;
            if (r1 == null) goto L19;
            r1.onError(e);
            return;
        }
    }

    @Metadata
    public static final class e implements b<T> {
        final /* synthetic */ RequestAdapter<T> a;
        final /* synthetic */ Request<T> b;
        final /* synthetic */ h<T> c;
        final /* synthetic */ b<T> d;

        e(RequestAdapter<T> r1, Request<T> r2, h<T> r3, b<T> r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.hiyo.grace.RequestAdapter.b
        public void a(@Nullable r1<T> r5) {
            RequestAdapter.j(this.a, r5, this.b, this.c, this.d);
        }

        @Override // com.hiyo.grace.RequestAdapter.b
        public void onError(@NotNull Throwable r5) {
            Intrinsics.checkNotNullParameter(r5, "e");
            RequestAdapter.i(this.a, r5, this.b, this.c, this.d);
        }
    }

    static {
        A = new a(null);
        B = kotlinx.atomicfu.b.c(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RequestAdapter(@NotNull Grace r2, @NotNull Request<T> r3, @NotNull List<? extends s0.a> r4, @Nullable t0 r5, @Nullable List<? extends q1> r6, @Nullable c0 r7, @Nullable List<? extends j.a> r8) {
        Intrinsics.checkNotNullParameter(r2, "grace");
        Intrinsics.checkNotNullParameter(r3, "request");
        Intrinsics.checkNotNullParameter(r4, "mNetworkFactories");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.g = r8;
        this.i = kotlinx.atomicfu.b.a(false);
        this.j = new com.hago.kmmbase.k();
        this.o = this.b.u();
        o1 r9 = r2.H();
        this.p = r9;
        this.q = a.a(A);
        this.r = this.b.A();
        this.y = kotlinx.atomicfu.b.a(false);
        if (r9 == null) goto L5;
        Map<String, String> r10 = com.hiyo.grace.common.a.e(this.b.m().f());
    L6:
        this.t = r10;
        if (this.b.v() == null) goto L9;
        v1 r11 = this.b.v();
    L10:
        this.u = r11;
        if (this.b.z() == null) goto L13;
        com.hiyo.grace.singlerequest.strategy.b r12 = this.b.z();
    L14:
        this.v = r12;
        return;
    L13:
        r12 = r2.O();
        goto L14
    L9:
        r11 = r2.B();
        goto L10
    L5:
        r10 = null;
        goto L6
    }

    private static final void A(RequestAdapter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.r(new NoneCallbackExecutorException());
    }

    private final r0<?> E(t0.a<T> r2) throws IOException {
        return this.a.o(r2.a());
    }

    private final long G() {
        long r0 = this.b.L();
        if (r0 > 0) goto L6;
        r0 = this.a.w().b();
    L6:
        if (r0 <= 0) goto L8;
        return r0;
    L8:
        return this.a.K();
    }

    private final boolean I(Throwable r10, Request<?> r11) {
        v1 r0 = this.u;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (this.w < r0.retryTimes()) goto L7;
        return false;
    L7:
        boolean r1 = this.u.enableRetry(this.a, o0.a.c(r10), r10, this.o);
        if (this.a.P() == true) goto L10;
        if (r1 == true) goto L10;
    L18:
        if (r1 == true) goto L21;
        return false;
    L21:
        if (this.w != (this.u.retryTimes() - 1)) goto L28;
        String r12 = this.u.getBackUpUrl(this.b.A(), this.o);
        if (r12 == null) goto L28;
        if (Intrinsics.c("", r12) == true) goto L28;
        this.b = this.b.H().url(r12).build();
    L28:
        return r1;
    L10:
        com.hago.kmmbase.g r2 = this.a.r();
        if (r2 == null) goto L18;
        StringBuilder r4 = new StringBuilder();
        r4.append("enableRetry = ");
        r4.append(r1);
        r4.append(", curRetryTimes = ");
        r4.append(this.w);
        r4.append(", maxRetryTimes = ");
        r4.append(this.u.retryTimes());
        r4.append(", e = ");
        Intrinsics.e(r10);
        r4.append(r10.getMessage());
        r4.append(", url ");
        if (r11 == null) goto L16;
        String r13 = r11.A();
        if (r13 == null) goto L16;
    L17:
        r4.append(r13);
        r2.e("RequestAdapter", r4.toString(), null);
    L16:
        r13 = "";
        goto L17
    }

    private final void K() {
        if (this.a.P() == false) goto L11;
        StringBuilder r0 = new StringBuilder();
        r0.append("request before: [\n");
        r0.append("url--> ");
        r0.append(this.b.M());
        r0.append("\n");
        r0.append("header--> \n");
        r0.append(this.b.m().toString());
        r0.append("\n]\n");
        r0.append("request after: [\n");
        if (this.h == null) goto L7;
        r0.append("url--> ");
        Request<T> r1 = this.h;
        Intrinsics.e(r1);
        r0.append(r1.M());
        r0.append("\n");
        r0.append("header--> \n");
        Request<T> r2 = this.h;
        Intrinsics.e(r2);
        r0.append(r2.m().toString());
        r0.append("\n]");
    L7:
        com.hago.kmmbase.g r3 = this.a.r();
        if (r3 == null) goto L12;
        String r4 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r4, "logBuilder.toString()");
        r3.i("RequestAdapter", r4);
        return;
    L12:
        return;
    }

    private final void L(String r3, boolean r4) {
        if (r4 == false) goto L4;
    L5:
        String r5 = this.b.M();
        Request.c r0 = this.b.D();
        StringBuilder r1 = new StringBuilder(r3);
        r1.append(", group: ");
        r1.append(r0);
        r1.append(", url: ");
        r1.append(r5);
        if (r0 != null) goto L8;
    L12:
        com.hago.kmmbase.g r6 = this.a.r();
        if (r6 == null) goto L17;
        String r7 = r1.toString();
        Intrinsics.checkNotNullExpressionValue(r7, "logBuilder.toString()");
        r6.i("RequestAdapter", r7);
        return;
    L17:
        return;
    L8:
        if (r0.group() != 7) goto L12;
        r1.append(", ymicro service: ");
        r1.append(this.b.E("X-Ymicro-Api-Service-Name"));
        r1.append(", ymicro method: ");
        r1.append(this.b.E("X-Ymicro-Api-Method-Name"));
        String r8 = this.z;
        if (r8 == null) goto L12;
        r1.append(", request trace Id: ");
        r1.append(r8);
        goto L12
    L4:
        if (this.a.P() == true) goto L5;
    }

    static /* synthetic */ void M(RequestAdapter r0, String r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        r0.L(r1, r2);
    }

    private final void P(Throwable r4) {
        if (isCanceled() == false) goto L5;
    L20:
        S(r4);
        return;
    L5:
        if (this.w <= 0) goto L20;
        if (this.a.I() == null) goto L20;
        String r0 = this.b.A();
        if ((r4 instanceof Exception) == false) goto L11;
        Exception r1 = (Exception) r4;
    L12:
        u1 r2 = this.a.I();
        if (r2 == null) goto L16;
        r2.a(r0, r1);
    L16:
        if (Intrinsics.c(this.r, r0) == true) goto L20;
        u1 r3 = this.a.I();
        if (r3 == null) goto L20;
        r3.b(r0, r1);
        goto L20
    L11:
        r1 = new UnknownException(r4);
        goto L12
    }

    private final void Q() {
        if (this.n == true) goto L5;
        return;
    L5:
        if (this.p == null) goto L10;
        final String r0 = this.b.A();
        this.a.X(new b1(this, r0));
        return;
    }

    private static final void R(RequestAdapter r7, String r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        Intrinsics.checkNotNullParameter(r8, "$url");
        r7.p.b(r7.o, r7.q, r8, r8, r7.t);
    }

    private final void S(final Throwable r3) {
        if (this.n == true) goto L5;
        return;
    L5:
        if (this.p == null) goto L10;
        this.a.X(new a1(this, r3));
        return;
    }

    private static final void T(RequestAdapter r8, Throwable r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        r8.p.d(r8.o, r8.q, r8.r, r8.s, r9, r8.t);
    }

    private final void U(final long r4) {
        if (this.n == true) goto L5;
        return;
    L5:
        if (this.p == null) goto L10;
        final String r0 = this.b.A();
        this.a.X(new f1(this, r0, r4));
        return;
    }

    private static final void V(RequestAdapter r9, String r10, long r11) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        Intrinsics.checkNotNullParameter(r10, "$url");
        r9.p.a(r9.o, r9.q, r10, r10, r11, r9.t);
    }

    private final void W() {
        if (this.n == true) goto L5;
        return;
    L5:
        if (this.p == null) goto L10;
        final String r0 = this.b.A();
        this.a.X(new d1(this, r0));
        return;
    }

    private static final void X(RequestAdapter r7, String r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        Intrinsics.checkNotNullParameter(r8, "$url");
        r7.p.c(r7.o, r7.q, r8, r8, r7.t);
    }

    private final r1<T> Z(h<T> r7, Request<T> r8, t0.a<T> r9) throws IOException {
        r0<?> r0 = E(r9);
        if (r0 == null) goto L20;
        Iterator<s0.a> r1 = this.c.iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        s0<T, ? extends r0<?>> r2 = r1.next().a(this.a.k(), r0);
        if (r2 == null) goto L6;
        this.k = new x0(this.a.k(), r2.b(this.a.k(), r0, r8.J()), r0.name());
    L10:
        m0<T> r3 = this.k;
        if (r3 == null) goto L18;
        Intrinsics.e(r3);
        r1<T> r10 = Y(r3.b(r9.b()), r7);
        if (r10 == null) goto L16;
        r10.l(r8);
    L16:
        return r10;
    L18:
        throw new NetworkMissException();
    L20:
        throw new NetworkMissException();
    }

    public static /* synthetic */ void a(RequestAdapter r0, String r1) {
        X(r0, r1);
    }

    private final void a0(h<T> r5, b<T> r6, Request<T> r7, t0.a<T> r8) throws IOException {
        r0<?> r0 = E(r8);
        if (r0 == null) goto L17;
        Iterator<s0.a> r1 = this.c.iterator();
    L6:
        if (r1.hasNext() == false) goto L11;
        s0<T, ? extends r0<?>> r2 = r1.next().a(this.a.k(), r0);
        if (r2 == null) goto L6;
        this.k = r2.b(this.a.k(), r0, r7.J());
    L11:
        if (this.k == null) goto L15;
        u r3 = this.a.k();
        m0<T> r4 = this.k;
        Intrinsics.e(r4);
        x0 r9 = new x0(r3, r4, r0.name());
        this.k = r9;
        r9.c(r8.b(), new d(this, r5, r7, r6));
        return;
    L15:
        throw new NetworkMissException();
    L17:
        throw new NetworkMissException();
    }

    public static /* synthetic */ void b(RequestAdapter r0, String r1) {
        R(r0, r1);
    }

    private final y1 b0(z1 r7, t0.a<T> r8) throws IOException {
        r0<?> r0 = E(r8);
        if (r0 == null) goto L17;
        Iterator<s0.a> r1 = this.c.iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        s0<T, ? extends r0<?>> r2 = r1.next().a(this.a.k(), r0);
        if (r2 == null) goto L6;
        this.k = new x0(this.a.k(), r2.b(this.a.k(), r0, this.b.J()), r0.name());
    L10:
        m0<T> r3 = this.k;
        if (r3 == null) goto L15;
        Intrinsics.e(r3);
        return r3.a(r8.b(), r7);
    L15:
        throw new NetworkMissException();
    L17:
        throw new NetworkMissException();
    }

    public static /* synthetic */ void c(RequestAdapter r0, h r1) {
        z(r0, r1);
    }

    public static /* synthetic */ void d(h r0, RequestAdapter r1, r1 r2) {
        u(r0, r1, r2);
    }

    private final Request<T> d0() throws IOException {
        Request<T> r0 = this.b;
        List<q1> r1 = this.e;
        if (r1 == null) goto L8;
        Iterator<T> r2 = r1.iterator();
    L6:
        if (r2.hasNext() == false) goto L8;
        r0 = ((q1) r2.next()).intercept(r0);
    L8:
        List<j.a> r3 = this.g;
        if (r3 == null) goto L21;
        Iterator<T> r4 = r3.iterator();
    L12:
        if (r4.hasNext() == false) goto L21;
        n1<T> r5 = ((j.a) r4.next()).c(r0.y());
        if (r5 == null) goto L12;
        r0 = r5.a(this.a, r0, this, null);
        if (r0 != null) goto L12;
        throw new GraceCodeException(37, "request converter convert null", null, 4, null);
    L21:
        if (r0.p() == null) goto L47;
        List<j.a> r6 = this.g;
        if (r6 == null) goto L43;
        Iterator<T> r7 = r6.iterator();
        boolean r8 = false;
    L26:
        if (r7.hasNext() == false) goto L43;
        j.a r9 = (j.a) r7.next();
        if (r8 == true) goto L26;
        j r10 = r9.a(r0.s());
        if (r10 == null) goto L26;
        Grace r11 = this.a;
        Object r12 = r0.p();
        Intrinsics.e(r12);
        com.hiyo.grace.d r13 = (com.hiyo.grace.d) r10.a(r11, r12, null, null, null);
        r0 = r0.H().requestBody$grace_release(r13).build();
        if (r13 == null) goto L41;
        String r14 = r13.c();
        if (r14 == null) goto L41;
        if (r14.length() <= 0) goto L38;
        boolean r15 = true;
    L39:
        if (r15 == false) goto L41;
        r0 = r0.H().removeHeader("Content-Type").addHeader("Content-Type", r14).build();
        goto L41
    L38:
        r15 = false;
    L41:
        r8 = true;
    L43:
        if (r0.r() != null) goto L47;
        throw new GraceCodeException(37, this.b.p() + " not find parse factory " + r0.s(), null, 4, null);
    L47:
        return r0;
    }

    public static /* synthetic */ void e(RequestAdapter r0, String r1, long r2) {
        V(r0, r1, r2);
    }

    public static /* synthetic */ void f(h r0, RequestAdapter r1, Throwable r2) {
        s(r0, r1, r2);
    }

    private final r1<T> f0(h<T> r7) throws IOException {
        r1<T> r1 = null;
    L3:
        boolean r2 = false;
        Request<T> r3 = d0();     // Catch: Throwable -> L16
        t0.a<T> r4 = y(r3);     // Catch: Throwable -> L16
        Request<T> r5 = r4.b();     // Catch: Throwable -> L16
        this.h = r5;     // Catch: Throwable -> L16
        if (r5 == null) goto L7;
        String r6 = r5.A();     // Catch: Throwable -> L16
    L8:
        this.s = r6;     // Catch: Throwable -> L16
        r1 = Z(r7, r3, r4);     // Catch: Throwable -> L16
        if (r1 == null) goto L11;
        IOException r8 = r1.d();     // Catch: Throwable -> L16
    L12:
        if (r8 == null) goto L20;
        IOException r9 = r1.d();     // Catch: Throwable -> L16
        Intrinsics.e(r9);     // Catch: Throwable -> L16
        throw r9;     // Catch: Throwable -> L16
    L20:
        if (r2 == true) goto L3;
        K();
        if (r1 == null) goto L25;
        return r1;
    L25:
        throw new IOException("response is null");
    L11:
        r8 = null;
        goto L12
    L7:
        r6 = null;
    L16:
        th = move-exception;
        boolean r10 = I(th, this.h);
        if (r10 == false) goto L26;
        this.w++;
        r2 = r10;
        goto L20
    L26:
        throw th;
    }

    public static /* synthetic */ void g(RequestAdapter r0) {
        A(r0);
    }

    private final void g0(h<T> r5, b<T> r6) {
        Request<T> r0 = d0();     // Catch: Throwable -> L8 GraceCodeException -> L10
        t0.a<T> r1 = y(r0);     // Catch: Throwable -> L8 GraceCodeException -> L10
        Request<T> r2 = r1.b();     // Catch: Throwable -> L8 GraceCodeException -> L10
        this.h = r2;     // Catch: Throwable -> L8 GraceCodeException -> L10
        if (r2 == null) goto L5;
        String r3 = r2.A();     // Catch: Throwable -> L8 GraceCodeException -> L10
    L6:
        this.s = r3;     // Catch: Throwable -> L8 GraceCodeException -> L10
        a0(r5, new e(this, this.h, r5, r6), r0, r1);     // Catch: Throwable -> L8 GraceCodeException -> L10
    L16:
        return;
    L5:
        r3 = null;
    L10:
        e = move-exception;
        v(e, this.h, r5, r6);
        return;
    L8:
        th = move-exception;
        v(new UnknownException(th), this.h, r5, r6);
    }

    public static /* synthetic */ void h(RequestAdapter r0, Throwable r1) {
        T(r0, r1);
    }

    private final y1 h0(z1 r6) throws IOException {
        Request<?> r0 = null;
        y1 r1 = null;
    L3:
        boolean r2 = false;
        r0 = d0();     // Catch: Throwable -> L6
        t0.a<T> r3 = y(r0);     // Catch: Throwable -> L6
        this.h = r3.b();     // Catch: Throwable -> L6
        r1 = b0(r6, r3);     // Catch: Throwable -> L6
    L10:
        if (r2 == true) goto L3;
        K();
        return r1;
    L6:
        th = move-exception;
        boolean r4 = I(th, r0);
        if (r4 == false) goto L13;
        this.w++;
        r2 = r4;
        goto L10
    L13:
        throw th;
    }

    public static final /* synthetic */ void i(RequestAdapter r0, Throwable r1, Request r2, h r3, b r4) {
        r0.v(r1, r2, r3, r4);
    }

    public static final /* synthetic */ void j(RequestAdapter r0, r1 r1, Request r2, h r3, b r4) {
        r0.w(r1, r2, r3, r4);
    }

    public static final /* synthetic */ Throwable k(RequestAdapter r0) {
        return r0.l;
    }

    public static final /* synthetic */ boolean l(RequestAdapter r0) {
        return r0.m;
    }

    public static final /* synthetic */ m0 m(RequestAdapter r0) {
        return r0.k;
    }

    public static final /* synthetic */ kotlinx.atomicfu.c n() {
        return B;
    }

    public static final /* synthetic */ void o(RequestAdapter r0) {
        r0.K();
    }

    public static final /* synthetic */ void p(RequestAdapter r0, Throwable r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void q(RequestAdapter r0, boolean r1) {
        r0.m = r1;
    }

    private static final void s(h r1, RequestAdapter r2, Throwable r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r1.onFailure(r2, r3);     // Catch: Throwable -> L5
        return;
    }

    private static final void u(h r1, RequestAdapter r2, r1 r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r1.onResponse(r2, r3);
    }

    private final void v(Throwable r1, Request<T> r2, h<T> r3, b<T> r4) {
        if (I(r1, r2) == false) goto L5;
        this.w++;
        g0(r3, r4);
        return;
    L5:
        if (r4 == null) goto L9;
        r4.onError(r1);
        return;
    }

    private final void w(r1<T> r4, Request<T> r5, h<T> r6, b<T> r7) {
        boolean r0 = false;
        if (r4 != null) goto L5;
    L7:
        if (r0 == false) goto L10;
        if (r7 == null) goto L18;
    L9:
        r7.a(r4);
        return;
    L18:
        return;
    L10:
        if (r4 == null) goto L12;
        IOException r1 = r4.d();
    L14:
        if (I(r1, r5) == false) goto L16;
        this.w++;
        g0(r6, r7);
        return;
    L16:
        if (r7 != null) goto L9;
        return;
    L12:
        r1 = null;
        goto L14
    L5:
        if (r4.h() != true) goto L7;
        r0 = true;
        goto L7
    }

    private final t0.a<T> y(Request<T> r4) {
        if (this.d != null) goto L5;
    L7:
        t0.a<T> r0 = null;
    L8:
        if (r0 == null) goto L10;
        return r0;
    L10:
        return new t0.a(r4, this.a.u());
    L5:
        if (r4.j() == false) goto L7;
        r0 = this.d.i(this.a.k(), r4, this.w);
        goto L8
    }

    private static final void z(RequestAdapter r4, h r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$callback");
        M(r4, "call request begin", false, 2, null);
        if (r4.i.c() == false) goto L9;
        m0<T> r6 = r4.k;
        if (r6 == null) goto L7;
        r6.cancel();
    L7:
        r4.r(new CancelException(null, 1, null));
        return;
    L9:
        r4.g0(r5, new c(r4));
        M(r4, "call request end", false, 2, null);
    }

    public final void B() {
        h<T> r0 = this.b.h();
        Intrinsics.e(r0);
        enqueue(r0);
    }

    @Nullable
    public final r1<T> C(@NotNull com.hiyo.grace.a r2) throws IOException {
        Intrinsics.checkNotNullParameter(r2, "abstractResponse");
        r1<T> r3 = Y(r2, this.b.h());
        if (r3 == null) goto L6;
        r3.l(this.b);
    L6:
        return r3;
    }

    @NotNull
    public final Grace D() {
        return this.a;
    }

    @NotNull
    public final String F() {
        return this.r;
    }

    @Nullable
    public final com.hiyo.grace.singlerequest.strategy.b H() {
        com.hiyo.grace.singlerequest.strategy.b r0 = this.v;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return this.a.O();
    }

    public final boolean J() {
        return this.y.c();
    }

    public final void N() {
        this.y.d(true);
    }

    @Nullable
    public final y1 O(@NotNull z1 r12) {
        Intrinsics.checkNotNullParameter(r12, "listener");
        this.n = false;
        final Ref$ObjectRef r0 = new Ref$ObjectRef();
        com.hago.kmmbase.l.b(this.j, null, new RequestAdapter$newWebSocket$1(this, r0), 1, null);
        T r1 = r0.element;
        if (r1 == null) goto L7;
        r12.c(null, 37, (Throwable) r1);
        return null;
    L7:
        if (this.b.c() == true) goto L15;
        r12.c(null, 35, new GraceCodeException(35, "request param is illegal", null, 4, null));
        return null;
    L15:
        return h0(r12);
    L12:
        th = move-exception;
        r12.c(null, o0.a.c(th), th);
        return null;
    }

    @Nullable
    public final r1<T> Y(@NotNull com.hiyo.grace.a r11, @Nullable h<T> r12) throws IOException {
        Intrinsics.checkNotNullParameter(r11, "response");
        this.z = r11.e("X-Request-Id");
        int r0 = r11.c();
        s1 r1 = r11.a();
        if (r0 >= 200) goto L5;
    L47:
        r1<T> r13 = r1.g.a(r1, r11);     // Catch: Throwable -> L44
        r11.b();
        return r13;
    L44:
        th = move-exception;
        r11.b();
        throw th;
    L5:
        if (r0 >= 300) goto L47;
        T r3 = null;
        if (r0 != 204) goto L10;
    L12:
        r11.b();
        return r1.g.b(null, r11);
    L10:
        if (r0 == 205) goto L12;
        if (r1 == null) goto L12;
        if (PlatformUtils.a.c() == false) goto L49;
        w r2 = new w(r1);
        r2.h(this.x);
        r1 = r2;
    L49:
        List<j.a> r4 = this.a.t();     // Catch: Throwable -> L31 GraceCodeException -> L34
        if (r4 == null) goto L26;
        Iterator<T> r5 = r4.iterator();     // Catch: Throwable -> L31 GraceCodeException -> L34
    L21:
        if (r5.hasNext() == false) goto L26;
        j<s1, T> r6 = ((j.a) r5.next()).b(this.b.y());     // Catch: Throwable -> L31 GraceCodeException -> L34
        if (r6 == null) goto L21;
        if (r3 != null) goto L21;
        r3 = r6.a(this.a, r1, this, r12, r11);     // Catch: Throwable -> L31 GraceCodeException -> L34
    L26:
        r1<T> r14 = r1.g.b(r3, r11);     // Catch: Throwable -> L31 GraceCodeException -> L34
    L28:
        if ((r3 instanceof s1) == true) goto L30;
        com.hiyo.grace.common.a.d(r1);
    L30:
        return r14;
    L36:
        th = move-exception;
        if ((r3 instanceof s1) == true) goto L40;
        com.hiyo.grace.common.a.d(r1);
    L40:
        throw th;
    L34:
        e = move-exception;
        throw e;     // Catch: Throwable -> L36
    L31:
        th = move-exception;
        throw new UnknownException(th);     // Catch: Throwable -> L36
    }

    public final void c0(@Nullable com.hiyo.grace.singlerequest.a r1) {
        this.x = r1;
    }

    @Override // com.hiyo.grace.g
    public void cancel() {
        com.hago.kmmbase.g r0 = this.a.r();
        if (r0 == null) goto L5;
        r0.d("RequestAdapter", "cancel and the url: " + this.b.A());
    L5:
        N();
        this.i.d(true);
        final Ref$ObjectRef r1 = new Ref$ObjectRef();
        com.hago.kmmbase.l.b(this.j, null, new AnonymousClass1(r1, this), 1, null);
        m0 r2 = (m0) r1.element;
        if (r2 == null) goto L8;
        r2.cancel();
    L8:
        Q();
    }

    @Override // com.hiyo.grace.g
    public void disconnect() {
        N();
        this.i.d(true);
        m0<T> r0 = this.k;
        if (r0 == null) goto L6;
        r0.disconnect();
        return;
    }

    public final void e0(@Nullable h<T> r2) {
        this.b = this.b.H().callback$grace_release(r2).build();
    }

    @Override // com.hiyo.grace.g
    public void enqueue(@NotNull final h<T> r9) {
        Intrinsics.checkNotNullParameter(r9, "callback");
        this.b = this.b.H().callback$grace_release(r9).build();
        M(this, "call request before executor", false, 2, null);
        this.n = true;
        W();
        final Ref$ObjectRef r1 = new Ref$ObjectRef();
        com.hago.kmmbase.l.b(this.j, null, new C39691(this, r1), 1, null);
        T r0 = r1.element;
        if (r0 == null) goto L7;
        r((Throwable) r0);
        return;
    L7:
        if (this.b.c() == true) goto L10;
        r(new GraceCodeException(35, "request param is illegal", null, 4, null));
        return;
    L10:
        this.a.l(G(), new y0(this, r9), new z0(this));
    }

    @Override // com.hiyo.grace.g
    @NotNull
    public r1<T> execute() throws IOException {
        this.n = false;
        com.hago.kmmbase.l.b(this.j, null, new C39701(this), 1, null);
        if (this.i.c() == false) goto L10;
        m0<T> r0 = this.k;
        if (r0 == null) goto L8;
        r0.cancel();
    L8:
        throw new CancelException(null, 1, null);
    L10:
        if (this.b.c() == false) goto L20;
        return f0(this.b.h());
    L13:
        th = move-exception;
        P(th);
        if ((th instanceof IOException) == false) goto L18;
        throw th;
    L18:
        throw new UnknownException(th);
    L20:
        throw new GraceCodeException(35, "request param is illegal", null, 4, null);
    }

    @Override // com.hiyo.grace.g
    @NotNull
    public p1 getFinalRequestInfo() {
        return new p1(this.h, this.w);
    }

    @Override // com.hiyo.grace.g
    public boolean isCanceled() {
        return this.i.c();
    }

    public final void r(@Nullable final Throwable r5) {
        String r0 = "call request failure: " + r5;
        final h<T> r1 = this.b.h();
        if (r1 != null) goto L5;
    L13:
        StringBuilder r6 = new StringBuilder();
        r6.append(r0);
        r6.append(", but callback is null: ");
        if (r1 != null) goto L16;
        boolean r2 = true;
    L17:
        r6.append(r2);
        r6.append(" or markCancel: ");
        r6.append(this.y.c());
        L(r6.toString(), true);
        return;
    L16:
        r2 = false;
        goto L17
    L5:
        if (this.y.c() == true) goto L13;
        L(r0, true);
        Runnable r3 = new c1(r1, this, r5);
        c0 r4 = this.f;
        if (r4 == null) goto L10;
        r4.execute(r3);
    L11:
        P(r5);
        return;
    L10:
        r3.run();
        goto L11
    }

    @Override // com.hiyo.grace.g
    @NotNull
    public Request<T> request() {
        return this.b;
    }

    public final void t(@Nullable final r1<T> r5) {
        IOException r3 = null;
        M(this, "call request response", false, 2, null);
        final h<T> r0 = this.b.h();
        if (r5 == null) goto L5;
        T r1 = r5.c();
    L7:
        if ((r1 instanceof s1) == false) goto L10;
        if (r0 == null) goto L14;
    L9:
        r0.onResponse(this, r5);
    L14:
        if (r5 == null) goto L16;
        r3 = r5.d();
    L16:
        if (r3 != null) goto L31;
        if (r5 == null) goto L23;
        com.hiyo.grace.a r6 = r5.j();
        if (r6 == null) goto L23;
        s1 r7 = r6.a();
        if (r7 == null) goto L23;
        long r2 = r7.d();
    L24:
        U(r2);
        if (this.w > 0) goto L27;
        return;
    L27:
        if (this.a.I() == null) goto L34;
        u1 r8 = this.a.I();
        if (r8 == null) goto L35;
        r8.c(this.b.A());
        return;
    L35:
        return;
    L34:
        return;
    L23:
        r2 = -1;
        goto L24
    L31:
        P(r5.d());
        return;
    L10:
        if (r0 == null) goto L14;
        c0 r4 = this.f;
        if (r4 == null) goto L9;
        r4.execute(new e1(r0, this, r5));
        goto L14
    L5:
        r1 = null;
        goto L7
    }

    @NotNull
    public RequestAdapter<T> x() {
        return new RequestAdapter(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
    }
}
