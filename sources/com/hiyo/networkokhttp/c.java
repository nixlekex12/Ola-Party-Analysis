package com.hiyo.networkokhttp;

import android.content.Context;
import com.hiyo.grace.Grace;
import com.hiyo.grace.e0;
import com.hiyo.grace.exception.GraceContextNullException;
import com.hiyo.grace.o0;
import com.hiyo.grace.p0;
import com.hiyo.grace.q;
import com.hiyo.grace.r0;
import com.hiyo.grace.u0;
import com.hiyo.grace.v;
import java.io.File;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Cache;
import okhttp3.Call;
import okhttp3.ConnectionPool;
import okhttp3.ConnectionSpec;
import okhttp3.Dispatcher;
import okhttp3.Dns;
import okhttp3.EventListener;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.tls.OkHostnameVerifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class c implements r0<OkHttpClient> {

    @NotNull
    public static final a d = null;

    @NotNull
    private final OkHttpClient a;

    @NotNull
    private final d b;

    @NotNull
    private final r0.a c;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final d a() {
            return new d(null, null);
        }
    }

    @Metadata
    private static final class b extends com.hiyo.netlibbase.dns.a implements Dns {
        public b(@NotNull r0.a r2) {
            Intrinsics.checkNotNullParameter(r2, "networkContext");
            super(r2);
        }

        @Override // okhttp3.Dns
        @NotNull
        public List<InetAddress> lookup(@NotNull String r5) throws UnknownHostException {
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

    /* JADX INFO: renamed from: com.hiyo.networkokhttp.c$c, reason: collision with other inner class name */
    @Metadata
    private static final class C0515c extends com.hiyo.netlibbase.dns.b implements HostnameVerifier {

        @NotNull
        private final p0 c;
        private final boolean d;

        @Nullable
        private final List<String> e;

        public C0515c(@NotNull p0 r2, boolean r3, @Nullable List<String> r4) {
            Intrinsics.checkNotNullParameter(r2, "mContext");
            this.c = r2;
            this.d = r3;
            this.e = r4;
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if (r4 != null) goto L8;
            return false;
        L8:
            if (Intrinsics.c(C0515c.class, r4.getClass()) == false) goto L16;
            C0515c r5 = (C0515c) r4;
            if (this.d == r5.d) goto L14;
            return false;
        L14:
            return Intrinsics.c(this.e, r5.e);
        L16:
            return false;
        }

        public int hashCode() {
            List<String> r0 = this.e;
            if (r0 == null) goto L5;
            int r1 = r0.hashCode();
        L7:
            return (r1 * 31) + (this.d ? 1 : 0);
        L5:
            r1 = 0;
            goto L7
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(@NotNull String r5, @NotNull SSLSession r6) {
            Intrinsics.checkNotNullParameter(r5, "hostname");
            Intrinsics.checkNotNullParameter(r6, "session");
            if (com.hiyo.netlibbase.dns.b.a.a(r5) == false) goto L8;
            p0 r7 = this.c;
            StringBuilder r0 = new StringBuilder();
        L5:
            r0.append("verify ok for ");
            r0.append(r5);
            r7.i("NetworkOkHttp", r0.toString());
            return true;
        L8:
            if (this.d == true) goto L16;
            List<String> r1 = this.e;
            if (r1 == null) goto L15;
            if (r1.contains(r5) == true) goto L16;
        L15:
            return OkHostnameVerifier.INSTANCE.verify(r5, r6);
        L16:
            r7 = this.c;
            r0 = new StringBuilder();
            goto L5
        }
    }

    @Metadata
    public static final class d {

        @Nullable
        private OkHttpClient.Builder a;

        @Nullable
        private ExecutorService b;

        @Nullable
        private List<? extends Protocol> c;

        @Nullable
        private v d;
        private long e;
        private long f;
        private long g;

        @Nullable
        private u0.b h;
        private long i;
        private boolean j;
        private boolean k;

        @NotNull
        private ArrayList<Interceptor> l;
        private boolean m;
        private boolean n;
        private boolean o;
        private int p;
        private int q;
        private boolean r;
        private boolean s;

        @Nullable
        private List<String> t;
        private boolean u;
        private boolean v;
        private boolean w;

        @Nullable
        private Cache x;

        @Metadata
        public static final class a implements X509TrustManager {
            final /* synthetic */ p0 a;

            a(p0 r1) {
                this.a = r1;
            }

            @Override // javax.net.ssl.X509TrustManager
            public void checkClientTrusted(@NotNull X509Certificate[] r2, @NotNull String r3) throws CertificateException {
                Intrinsics.checkNotNullParameter(r2, "chain");
                Intrinsics.checkNotNullParameter(r3, "authType");
                this.a.d("NetworkOkHttp", "checkClientTrusted true");
            }

            @Override // javax.net.ssl.X509TrustManager
            public void checkServerTrusted(@NotNull X509Certificate[] r2, @NotNull String r3) throws CertificateException {
                Intrinsics.checkNotNullParameter(r2, "chain");
                Intrinsics.checkNotNullParameter(r3, "authType");
                this.a.d("NetworkOkHttp", "checkServerTrusted true");
            }

            @Override // javax.net.ssl.X509TrustManager
            @NotNull
            public X509Certificate[] getAcceptedIssuers() {
                return new X509Certificate[0];
            }
        }

        @Metadata
        public static final class b implements com.hiyo.netlibbase.stat.d {
            final /* synthetic */ d a;

            b(d r1) {
                this.a = r1;
            }

            @Override // com.hiyo.netlibbase.stat.d
            public void a(@NotNull String r2) {
                Intrinsics.checkNotNullParameter(r2, "host");
            }

            @Override // com.hiyo.netlibbase.stat.d
            public void b(@NotNull String r2, @Nullable String r3) {
                Intrinsics.checkNotNullParameter(r2, "host");
                v r0 = this.a.o();
                if (r0 == null) goto L6;
                r0.a(r2, r3);
                return;
            }

            @Override // com.hiyo.netlibbase.stat.d
            public void onError(@NotNull String r2, @Nullable String r3) {
                Intrinsics.checkNotNullParameter(r2, "host");
                v r0 = this.a.o();
                if (r0 == null) goto L6;
                r0.c(r2, r3);
                return;
            }
        }

        public d(@Nullable OkHttpClient r3, @Nullable d r4) {
            this.j = true;
            this.k = true;
            this.l = new ArrayList();
            this.p = 64;
            this.q = 5;
            this.w = true;
            if (r3 == null) goto L5;
            this.a = r3.newBuilder();
        L5:
            if (r4 == null) goto L7;
            this.s = r4.s;
            this.t = r4.t;
            this.u = r4.u;
            this.f = r4.f;
            this.e = r4.e;
            this.g = r4.g;
            this.h = r4.h;
            this.i = r4.i;
            this.d = r4.d;
            this.c = r4.c;
            this.b = r4.b;
            this.j = r4.j;
            this.k = r4.k;
            this.l = r4.l;
            this.m = r4.m;
            this.n = r4.n;
            this.o = r4.o;
            this.p = r4.p;
            this.q = r4.q;
            this.v = r4.v;
            this.x = r4.x;
            this.w = r4.w;
            return;
        L7:
            this.l = new ArrayList();
        }

        public static /* synthetic */ EventListener a(q r0, d r1, Call r2) {
            return f(r0, r1, r2);
        }

        private final void c(OkHttpClient.Builder r2, p0 r3, boolean r4, List<String> r5) {
            r2.hostnameVerifier(new C0515c(r3, r4, r5));
        }

        private final void d(OkHttpClient.Builder r7, p0 r8, boolean r9) {
            if (r9 == false) goto L5;
            X509TrustManager r10 = new a(r8);     // Catch: Exception -> L8
            SSLContext r3 = SSLContext.getInstance("SSL");     // Catch: Exception -> L8
            Intrinsics.checkNotNullExpressionValue(r3, "getInstance(\"SSL\")");     // Catch: Exception -> L8
            r3.init(null, new TrustManager[]{r10}, new SecureRandom());     // Catch: Exception -> L8
        L6:
            SSLSocketFactory r0 = r3.getSocketFactory();     // Catch: Exception -> L8
            Intrinsics.checkNotNullExpressionValue(r0, "sslContext.socketFactory");     // Catch: Exception -> L8
            r7.sslSocketFactory(r0, r10);     // Catch: Exception -> L8
            return;
        L5:
            Platform.Companion r11 = Platform.Companion;     // Catch: Exception -> L8
            X509TrustManager r4 = r11.get().platformTrustManager();     // Catch: Exception -> L8
            SSLContext r12 = r11.get().newSSLContext();     // Catch: Exception -> L8
            r12.init(null, new TrustManager[]{r4}, null);     // Catch: Exception -> L8
            r3 = r12;
            r10 = r4;
        L8:
            e = move-exception;
            r8.e("NetworkOkHttp", "trust all set error", e);
        }

        private static final EventListener f(q r2, d r3, Call r4) {
            Intrinsics.checkNotNullParameter(r2, "$networkContext");
            Intrinsics.checkNotNullParameter(r3, "this$0");
            Intrinsics.checkNotNullParameter(r4, "call");
            return new OkHttpStat(r2, r4, new b(r3));
        }

        private final String p(Context r3) {
            StringBuilder r0 = new StringBuilder();
            r0.append(r3.getCacheDir().getAbsolutePath());
            String r4 = File.separator;
            r0.append(r4);
            r0.append("okhttp");
            r0.append(r4);
            r0.append("cache");
            return r0.toString();
        }

        private final long q() {
            return 10485760;
        }

        private final void w(OkHttpClient.Builder r5, boolean r6) {
            if (r6 == false) goto L5;
            List<ConnectionSpec> r7 = r.p(new ConnectionSpec[]{ConnectionSpec.MODERN_TLS, ConnectionSpec.CLEARTEXT});
        L6:
            r5.connectionSpecs(r7);
            return;
        L5:
            r7 = r.p(new ConnectionSpec[]{ConnectionSpec.MODERN_TLS, ConnectionSpec.COMPATIBLE_TLS, ConnectionSpec.CLEARTEXT});
            goto L6
        }

        @NotNull
        public final d A(long r4) {
            if (r4 <= 0) goto L5;
            this.g = r4;
        L5:
            return this;
        }

        @NotNull
        public final d b(@NotNull Grace r7) {
            Intrinsics.checkNotNullParameter(r7, "grace");
            u0 r0 = r7.w();
            k(r0.d());
            h(r0.b());
            t(r0.m());
            A(r0.n());
            j(new com.hiyo.networkokhttp.a(r7.F()));
            u0.b r1 = r0.c();
            if (r1 == null) goto L8;
            if (Intrinsics.c(this.h, r1) == true) goto L8;
            this.h = r1;
            this.o = true;
        L8:
            if (this.i == r0.j()) goto L12;
            r(r0.j());
            com.hago.kmmbase.g r2 = r7.r();
            if (r2 == null) goto L12;
            r2.d("NetworkOkHttp", "set new pingInterval");
        L12:
            this.k = r7.Q();
            return this;
        }

        @NotNull
        public final c e(@NotNull p0 r11) {
            Intrinsics.checkNotNullParameter(r11, "context");
            b(r11.b());
            final q r0 = new q(r11, o(), this.e);
            if (this.a != null) goto L5;
            this.a = new OkHttpClient.Builder();
        L5:
            OkHttpClient.Builder r1 = this.a;
            Intrinsics.e(r1);
            long r2 = this.e;
            TimeUnit r4 = TimeUnit.MILLISECONDS;
            OkHttpClient.Builder r3 = r1.connectTimeout(r2, r4).readTimeout(this.f, r4).writeTimeout(this.g, r4).pingInterval(this.i, r4);
            List<? extends Protocol> r5 = this.c;
            if (r5 != null) goto L8;
            r5 = r.m();
        L8:
            r3.protocols(r5).retryOnConnectionFailure(false).followRedirects(this.w).followSslRedirects(this.w);
            DefaultConstructorMarker r6 = null;
            if (this.v == true) goto L11;
            this.x = null;
            r1.cache(null);
        L23:
            if (this.o == false) goto L30;
            u0.b r7 = this.h;
            if (r7 == null) goto L27;
            Intrinsics.e(r7);
            int r8 = r7.b();
            u0.b r9 = this.h;
            Intrinsics.e(r9);
            r1.connectionPool(new ConnectionPool(r8, r9.a(), TimeUnit.MINUTES));
        L28:
            r11.d("NetworkOkHttp", "set new connection pool");
            this.o = false;
            goto L30
        L27:
            r1.connectionPool(new ConnectionPool());
        L30:
            if (this.m == false) goto L37;
            r11.d("NetworkOkHttp", "set new dispatcher");
            ExecutorService r10 = this.b;
            if (r10 == null) goto L34;
            Intrinsics.e(r10);
            Dispatcher r12 = new Dispatcher(r10);
        L35:
            r1.dispatcher(r12);
            this.m = false;
            goto L37
        L34:
            r12 = new Dispatcher();
        L37:
            if (this.n == false) goto L40;
            r11.d("NetworkOkHttp", "set new dns");
            r1.dns(new b(r0));
            this.n = false;
        L40:
            if (this.s == false) goto L42;
            r11.d("NetworkOkHttp", "set new trust option");
            d(r1, r11, this.r);
            this.s = false;
        L42:
            c(r1, r11, this.r, this.t);
            w(r1, this.k);
            r1.interceptors().clear();
            Iterator<Interceptor> r13 = this.l.iterator();
        L44:
            if (r13.hasNext() == false) goto L46;
            Interceptor r14 = r13.next();
            Intrinsics.checkNotNullExpressionValue(r14, "interceptor");
            r1.addInterceptor(r14);
            goto L44
        L46:
            r1.eventListenerFactory(new com.hiyo.networkokhttp.d(r0, this));
            OkHttpClient r15 = r1.build();
            Dispatcher r16 = r15.dispatcher();
            int r17 = r16.getMaxRequests();
            int r18 = this.p;
            if (r17 == r18) goto L49;
            r16.setMaxRequests(r18);
        L49:
            int r19 = r16.getMaxRequestsPerHost();
            int r20 = this.q;
            if (r19 == r20) goto L53;
            r16.setMaxRequestsPerHost(r20);
        L53:
            return new c(r15, this, r0, r6);
        L11:
            if (this.x != null) goto L20;
            Object r21 = r11.appContext();
            if ((r21 instanceof Context) == false) goto L15;
            Context r22 = (Context) r21;
        L16:
            if (r22 == null) goto L19;
            this.x = new Cache(new File(p(r22)), q());
            goto L20
        L19:
            throw new GraceContextNullException();
        L15:
            r22 = null;
        L20:
            r1.cache(this.x);
            goto L23
        }

        public final long g() {
            return this.e;
        }

        @NotNull
        public final d h(long r4) {
            if (r4 <= 0) goto L5;
            this.e = r4;
        L5:
            return this;
        }

        @NotNull
        public final d i(int r2, int r3) {
            u0.b r0 = new u0.b(r2, r3);
            if (Intrinsics.c(this.h, r0) == true) goto L5;
            this.h = r0;
            this.o = true;
        L5:
            return this;
        }

        @NotNull
        public final d j(@NotNull ExecutorService r2) {
            Intrinsics.checkNotNullParameter(r2, "dispatcherPool");
            if (Intrinsics.c(this.b, r2) == true) goto L5;
            this.m = true;
            this.b = r2;
        L5:
            return this;
        }

        @NotNull
        public final d k(@Nullable v r2) {
            if (Intrinsics.c(this.d, r2) == true) goto L5;
            this.n = true;
            this.d = r2;
        L5:
            return this;
        }

        @NotNull
        public final d l(boolean r1) {
            this.v = r1;
            return this;
        }

        @NotNull
        public final d m(boolean r3) {
            ArrayList r0 = new ArrayList(2);
            r0.add(Protocol.HTTP_1_1);
            if (r3 == false) goto L5;
            r0.add(Protocol.HTTP_2);
        L5:
            this.c = r0;
            return this;
        }

        @NotNull
        public final d n(boolean r1) {
            this.w = r1;
            return this;
        }

        @Nullable
        public final v o() {
            return this.d;
        }

        @NotNull
        public final d r(long r1) {
            this.i = r1;
            return this;
        }

        public final long s() {
            return this.f;
        }

        @NotNull
        public final d t(long r4) {
            if (r4 <= 0) goto L5;
            this.f = r4;
        L5:
            return this;
        }

        @NotNull
        public final d u(int r1) {
            this.p = r1;
            return this;
        }

        @NotNull
        public final d v(int r1) {
            this.q = r1;
            return this;
        }

        @NotNull
        public final d x(boolean r2) {
            if (this.r == r2) goto L5;
            this.r = r2;
            this.s = true;
        L5:
            return this;
        }

        @NotNull
        public final d y(@Nullable List<String> r2) {
            List<String> r0 = this.t;
            if (r0 != null) goto L5;
        L6:
            this.t = r2;
            this.u = true;
        L7:
            return this;
        L5:
            if (Intrinsics.c(r0, r2) == true) goto L7;
            goto L6
        }

        public final long z() {
            return this.g;
        }
    }

    static {
        d = new a(null);
        o0.a.a(n.a);
    }

    private c(OkHttpClient r1, d r2, r0.a r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public /* synthetic */ c(OkHttpClient r1, d r2, r0.a r3, DefaultConstructorMarker r4) {
        this(r1, r2, r3);
    }

    @Override // com.hiyo.grace.r0
    public /* bridge */ /* synthetic */ OkHttpClient a() {
        return d();
    }

    public final long b() {
        return this.b.g();
    }

    @NotNull
    public r0.a c() {
        return this.c;
    }

    @NotNull
    public OkHttpClient d() {
        return this.a;
    }

    @NotNull
    public final Grace e() {
        return this.c.b();
    }

    @NotNull
    public final d f() {
        return new d(this.a, this.b);
    }

    public final long g() {
        return this.b.s();
    }

    public long h() {
        return b();
    }

    public final long i() {
        return this.b.z();
    }

    @Override // com.hiyo.grace.r0
    @NotNull
    public String name() {
        return this.c.h();
    }
}
