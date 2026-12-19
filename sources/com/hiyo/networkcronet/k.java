package com.hiyo.networkcronet;

import android.content.Context;
import com.hiyo.grace.Grace;
import com.hiyo.grace.e0;
import com.hiyo.grace.exception.GraceContextNullException;
import com.hiyo.grace.i0;
import com.hiyo.grace.o0;
import com.hiyo.grace.p0;
import com.hiyo.grace.q;
import com.hiyo.grace.r0;
import com.hiyo.grace.u0;
import com.hiyo.grace.v;
import com.hiyo.networkcronet.stat.CronetStat;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class k implements r0<org.chromium.net.d> {

    @NotNull
    public static final a d = null;

    @NotNull
    private final com.yy.hago.cronet.d a;

    @NotNull
    private final r0.a b;

    @NotNull
    private final c c;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final c a() {
            return new c(null, null);
        }
    }

    @Metadata
    public static final class b extends com.hiyo.netlibbase.dns.a implements org.chromium.net.i {
        public b(@NotNull r0.a r2) {
            Intrinsics.checkNotNullParameter(r2, "mContext");
            super(r2);
        }

        @Override // org.chromium.net.i
        @NotNull
        public List<InetAddress> resolve(@NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "host");
            List<InetAddress> r0 = e0.a.l(b(r5));
            if (r0 != null) goto L7;
            com.hago.kmmbase.g r1 = a().logger();
            if (r1 == null) goto L7;
            r1.e("BaseNetworkDns", "host: " + r5 + " ip2InetList fail", null);
        L7:
            if (r0 == null) goto L9;
            return r0;
        L9:
            return r.m();
        }
    }

    @Metadata
    public static final class c {
        private long a;
        private long b;
        private long c;

        @Nullable
        private v d;
        private boolean e;
        private boolean f;
        private boolean g;

        @Nullable
        private com.hiyo.netlibbase.config.e h;
        private boolean i;

        @Nullable
        private ExecutorService j;
        private boolean k;
        private int l;
        private int m;
        private int n;

        @Nullable
        private com.yy.hago.cronet.d o;
        private boolean p;

        @Nullable
        private List<String> q;

        @Metadata
        public static final class a implements com.hiyo.netlibbase.stat.d {
            final /* synthetic */ c a;

            a(c r1) {
                this.a = r1;
            }

            @Override // com.hiyo.netlibbase.stat.d
            public void a(@NotNull String r2) {
                Intrinsics.checkNotNullParameter(r2, "host");
            }

            @Override // com.hiyo.netlibbase.stat.d
            public void b(@NotNull String r2, @Nullable String r3) {
                Intrinsics.checkNotNullParameter(r2, "host");
                v r0 = c.b(this.a);
                if (r0 == null) goto L6;
                r0.a(r2, r3);
                return;
            }

            @Override // com.hiyo.netlibbase.stat.d
            public void onError(@NotNull String r2, @Nullable String r3) {
                Intrinsics.checkNotNullParameter(r2, "host");
                v r0 = c.b(this.a);
                if (r0 == null) goto L6;
                r0.c(r2, r3);
                return;
            }
        }

        public c(@Nullable com.yy.hago.cronet.d r3, @Nullable c r4) {
            this.l = 64;
            this.m = 5;
            this.o = r3;
            if (r4 == null) goto L5;
            this.a = r4.a;
            this.b = r4.b;
            this.c = r4.c;
            this.n = r4.n;
            this.d = r4.d;
            this.e = r4.e;
            this.f = r4.f;
            this.h = r4.h;
            this.g = r4.g;
            this.j = r4.j;
            this.l = r4.l;
            this.m = r4.m;
            this.p = r4.p;
            this.q = r4.q;
            return;
        L5:
            this.f = true;
            this.e = true;
            this.g = false;
        }

        public static /* synthetic */ x.a a(r0.a r0, c r1, com.yy.hago.cronet.a r2) {
            return m(r0, r1, r2);
        }

        public static final /* synthetic */ v b(c r0) {
            return r0.d;
        }

        private final com.yy.hago.cronet.d l(p0 r10, final r0.a r11) {
            Grace r0 = r10.b();
            Object r1 = r10.appContext();
            String r3 = null;
            if ((r1 instanceof Context) == false) goto L5;
            Context r2 = (Context) r1;
        L6:
            if (r2 == null) goto L68;
            com.yy.hago.cronet.d r4 = this.o;
            if (r4 != null) goto L10;
            com.yy.hago.cronet.d.a r5 = new com.yy.hago.cronet.d.a(r2);
        L11:
            com.yy.hago.cronet.d.a r6 = r5.c(this.f).g(new l(r11, this)).e(this.g);
            long r7 = this.a;
            TimeUnit r8 = TimeUnit.MILLISECONDS;
            com.yy.hago.cronet.d.a r9 = r6.b(r7, r8).l(this.b, r8).p(this.n);
            com.hiyo.netlibbase.config.e r12 = this.h;
            if (r12 == null) goto L14;
            boolean r13 = r12.a();
        L15:
            r9.f(r13).d(this.e).i(r0.P()).h(new b(r11)).n(this.p).o(new d(r10, this.q));
            if (this.i == false) goto L56;
            com.hiyo.netlibbase.config.e r14 = this.h;     // Catch: Throwable -> L47
            if (r14 == null) goto L20;
            List<com.hiyo.netlibbase.config.f> r15 = r14.b();     // Catch: Throwable -> L47
        L21:
            boolean r16 = true;
            if (r15 == null) goto L36;
            ArrayList r17 = new ArrayList();     // Catch: Throwable -> L47
            Iterator<com.hiyo.netlibbase.config.f> r18 = r15.iterator();     // Catch: Throwable -> L47
        L25:
            if (r18.hasNext() == false) goto L35;
            com.hiyo.netlibbase.config.f r19 = r18.next();     // Catch: Throwable -> L47
            String r20 = r19.b();     // Catch: Throwable -> L47
            if (r20 != null) goto L29;
        L32:
            boolean r21 = true;
        L33:
            if (r21 == true) goto L25;
            com.yy.hago.config.a r22 = new com.yy.hago.config.a();     // Catch: Throwable -> L47
            r22.a = r19.b();     // Catch: Throwable -> L47
            r22.b = r19.c();     // Catch: Throwable -> L47
            r22.c = r19.a();     // Catch: Throwable -> L47
            r17.add(r22);     // Catch: Throwable -> L47
            goto L25
        L29:
            if (r20.length() == 0) goto L32;
            r21 = false;
            goto L33
        L35:
            r5.j(r17);     // Catch: Throwable -> L47
        L36:
            com.hiyo.netlibbase.config.e r110 = this.h;     // Catch: Throwable -> L47
            if (r110 == null) goto L39;
            r3 = r110.c();     // Catch: Throwable -> L47
        L39:
            if (r3 != null) goto L41;
        L44:
            if (r16 == true) goto L51;
            r5.k(new JSONObject(r3));     // Catch: Throwable -> L47
        L51:
            this.i = false;
            goto L56
        L41:
            if (r3.length() == 0) goto L44;
            r16 = false;
            goto L44
        L20:
            r15 = null;
        L47:
            th = move-exception;
            com.hago.kmmbase.g r23 = r0.r();     // Catch: Throwable -> L52
            if (r23 == null) goto L51;
            r23.e("NetworkCronet", "apply quic config fail", th);     // Catch: Throwable -> L52
        L52:
            th = move-exception;
            this.i = false;
            throw th;
        L56:
            if (this.k == false) goto L65;
            com.hago.kmmbase.g r111 = r0.r();
            if (r111 == null) goto L60;
            r111.d("NetworkCronet", "set new dispatcher");
        L60:
            ExecutorService r112 = this.j;
            if (r112 == null) goto L63;
            com.yy.hago.cronet.g r113 = new com.yy.hago.cronet.g(r112);
        L64:
            r5.m(r113);
            this.k = false;
            goto L65
        L63:
            r113 = new com.yy.hago.cronet.g();
        L65:
            com.yy.hago.cronet.d r114 = r5.a();
            Intrinsics.checkNotNullExpressionValue(r114, "builder.build()");
            return r114;
        L14:
            r13 = false;
            goto L15
        L10:
            r5 = new com.yy.hago.cronet.d.a(r4);
            goto L11
        L68:
            throw new GraceContextNullException();
        L5:
            r2 = null;
            goto L6
        }

        private static final x.a m(r0.a r2, c r3, com.yy.hago.cronet.a r4) {
            Intrinsics.checkNotNullParameter(r2, "$networkContext");
            Intrinsics.checkNotNullParameter(r3, "this$0");
            Intrinsics.checkNotNullParameter(r4, "call");
            return new CronetStat(r2, r4, new a(r3));
        }

        @NotNull
        public final c c(@Nullable Grace r4) {
            if (r4 == null) goto L4;
            u0 r0 = r4.w();
            h(r0.d());
            f(r0.b());
            o(r0.m());
            u(r0.n());
            g(new i(r4.F()));
        L4:
            return this;
        }

        @NotNull
        public final k d(@NotNull p0 r7) {
            Intrinsics.checkNotNullParameter(r7, "context");
            c(r7.b());
            q r0 = new q(r7, this.d, this.a);
            com.yy.hago.cronet.d r1 = l(r7, r0);
            com.yy.hago.cronet.g r2 = r1.x();
            Intrinsics.checkNotNullExpressionValue(r2, "client.dispatcher");
            int r3 = r2.i();
            int r4 = this.l;
            if (r3 == r4) goto L5;
            r2.q(r4);
        L5:
            int r5 = r2.j();
            int r6 = this.m;
            if (r5 == r6) goto L8;
            r2.r(r6);
        L8:
            List<i0> r8 = r7.b().J();
            if (r8 == null) goto L15;
            Iterator<i0> r9 = r8.iterator();
        L12:
            if (r9.hasNext() == false) goto L15;
            i0 r10 = r9.next();
            org.chromium.net.d r11 = r1.w();
            Intrinsics.f(r11, "null cannot be cast to non-null type org.chromium.net.ExperimentalCronetEngine");
            ((org.chromium.net.g) r11).g(new com.hiyo.networkcronet.ext.b(r7, r10));
        L15:
            return new k(r1, r0, this, null);
        }

        public final long e() {
            return this.a;
        }

        @NotNull
        public final c f(long r4) {
            if (r4 <= 0) goto L5;
            this.a = r4;
        L5:
            return this;
        }

        @NotNull
        public final c g(@Nullable ExecutorService r2) {
            if (Intrinsics.c(this.j, r2) == true) goto L5;
            this.j = r2;
            this.k = true;
        L5:
            return this;
        }

        @NotNull
        public final c h(@Nullable v r2) {
            if (Intrinsics.c(this.d, r2) == true) goto L5;
            this.d = r2;
        L5:
            return this;
        }

        @NotNull
        public final c i(boolean r2) {
            if (this.f == r2) goto L5;
            this.f = r2;
        L5:
            return this;
        }

        @NotNull
        public final c j(boolean r2) {
            if (this.e == r2) goto L5;
            this.e = r2;
        L5:
            return this;
        }

        @NotNull
        public final c k(boolean r2) {
            if (r2 == this.g) goto L5;
            this.g = r2;
        L5:
            return this;
        }

        @NotNull
        public final c n(@Nullable com.hiyo.netlibbase.config.e r2) {
            if (Intrinsics.c(this.h, r2) == true) goto L5;
            this.h = r2;
            this.i = true;
        L5:
            return this;
        }

        @NotNull
        public final c o(long r4) {
            if (r4 <= 0) goto L5;
            this.b = r4;
        L5:
            return this;
        }

        @NotNull
        public final c p(int r1) {
            this.l = r1;
            return this;
        }

        @NotNull
        public final c q(int r1) {
            this.m = r1;
            return this;
        }

        @NotNull
        public final c r(boolean r2) {
            if (this.p == r2) goto L5;
            this.p = r2;
        L5:
            return this;
        }

        @NotNull
        public final c s(@Nullable List<String> r2) {
            if (Intrinsics.c(this.q, r2) == true) goto L5;
            this.q = r2;
        L5:
            return this;
        }

        @NotNull
        public final c t(int r2) {
            if (this.n == r2) goto L5;
            this.n = r2;
        L5:
            return this;
        }

        @NotNull
        public final c u(long r4) {
            if (r4 <= 0) goto L5;
            this.c = r4;
        L5:
            return this;
        }
    }

    @Metadata
    private static final class d extends com.hiyo.netlibbase.dns.b implements org.chromium.net.j {

        @NotNull
        private final p0 c;

        @Nullable
        private final List<String> d;

        public d(@NotNull p0 r2, @Nullable List<String> r3) {
            Intrinsics.checkNotNullParameter(r2, "context");
            this.c = r2;
            this.d = r3;
        }

        @Override // org.chromium.net.j
        public int a(@NotNull String r5, @Nullable byte[][] r6) {
            Intrinsics.checkNotNullParameter(r5, "host");
            if (com.hiyo.netlibbase.dns.b.a.a(r5) == false) goto L7;
            p0 r7 = this.c;
            StringBuilder r3 = new StringBuilder();
        L5:
            r3.append("verify ok for ");
            r3.append(r5);
            r7.i("NetworkCronet", r3.toString());
            return 0;
        L7:
            List<String> r8 = this.d;
            if (r8 != null) goto L10;
            return -1;
        L10:
            if (r8.contains(r5) == false) goto L14;
            r7 = this.c;
            r3 = new StringBuilder();
            goto L5
        L14:
            return -1;
        }

        public boolean equals(@Nullable Object r3) {
            if (this != r3) goto L5;
            return true;
        L5:
            if (r3 != null) goto L7;
            return false;
        L7:
            if (Intrinsics.c(d.class, r3.getClass()) == true) goto L10;
            return false;
        L10:
            return Intrinsics.c(this.d, ((d) r3).d);
        }

        public int hashCode() {
            List<String> r0 = this.d;
            if (r0 != null) goto L7;
            return 0;
        L7:
            return r0.hashCode();
        }
    }

    static {
        d = new a(null);
        o0.a.a(com.hiyo.networkcronet.impl.f.a);
    }

    private k(com.yy.hago.cronet.d r1, r0.a r2, c r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public /* synthetic */ k(com.yy.hago.cronet.d r1, r0.a r2, c r3, DefaultConstructorMarker r4) {
        this(r1, r2, r3);
    }

    @Override // com.hiyo.grace.r0
    public /* bridge */ /* synthetic */ org.chromium.net.d a() {
        return d();
    }

    @NotNull
    public r0.a b() {
        return this.b;
    }

    @NotNull
    public final com.yy.hago.cronet.d c() {
        return this.a;
    }

    @NotNull
    public org.chromium.net.d d() {
        org.chromium.net.d r0 = this.a.w();
        Intrinsics.checkNotNullExpressionValue(r0, "mClient.cronetEngine");
        return r0;
    }

    @NotNull
    public final Grace e() {
        return this.b.b();
    }

    @NotNull
    public final c f() {
        return new c(this.a, this.c);
    }

    public long g() {
        return this.c.e();
    }

    @Override // com.hiyo.grace.r0
    @NotNull
    public String name() {
        return this.b.h();
    }
}
