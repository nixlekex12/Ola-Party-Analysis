package com.yy.base.okhttp;

import android.net.NetworkInfo;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.hiyo.grace.Grace;
import com.hiyo.grace.Request;
import com.hiyo.grace.RequestMethod;
import com.hiyo.grace.b0;
import com.hiyo.grace.c0;
import com.hiyo.grace.components.DefaultNetworkDispatcher;
import com.hiyo.grace.components.dispatcher.BizScenc;
import com.hiyo.grace.l0;
import com.hiyo.grace.o1;
import com.hiyo.grace.q1;
import com.hiyo.grace.r0;
import com.hiyo.grace.r1;
import com.hiyo.grace.s1;
import com.hiyo.grace.u1;
import com.hiyo.grace.v;
import com.hiyo.grace.v1;
import com.hiyo.netlibbase.NetLibDef;
import com.hiyo.netquality.api.GraceNetQualityService;
import com.hiyo.netquality.config.NetworkQualityServiceConfig;
import com.hiyo.netquality.detect.NetworkType;
import com.hiyo.netquality.keep.GraceKeepConnectService;
import com.hiyo.netquality.keep.KeepConnectConfig;
import com.yy.base.bridge.FrameworkBridge;
import com.yy.base.metric.StatReporter;
import com.yy.base.okhttp.duplicator.GracePreventDuplicatorMetricImpl;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.n0;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Unit;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes5.dex */
public final class g {
    private static volatile Grace a;
    private static volatile s b;
    private static volatile ExecutorService c;
    private static final CopyOnWriteArrayList<com.yy.base.okhttp.quality.a> d = null;
    public static volatile com.hiyo.grace.components.config.f e;
    public static volatile DefaultNetworkDispatcher.b f;
    private static volatile c0 g;
    private static volatile c0 h;

    class a extends Request.a<String> {
        a() {
        }
    }

    class b implements com.hiyo.grace.components.converter.file.a {
        final /* synthetic */ com.hiyo.grace.components.converter.file.a a;
        final /* synthetic */ String b;

        b(com.hiyo.grace.components.converter.file.a r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.hiyo.grace.components.converter.file.a
        public boolean a() {
            return this.a.a();
        }

        @Override // com.hiyo.grace.components.converter.file.a
        public void b(long r2, long r4) {
            this.a.b(r2, r4);
        }

        @Override // com.hiyo.grace.h
        public void onFailure(com.hiyo.grace.g<File> r2, Throwable r3) {
            this.a.onFailure(r2, r3);
        }

        @Override // com.hiyo.grace.h
        public void onResponse(com.hiyo.grace.g<File> r3, r1<File> r4) {
            g.h(r3, r4, this.a, this.b);
        }
    }

    class c extends Request.a<File> {
        c() {
        }
    }

    class d extends Request.a<File> {
        d() {
        }
    }

    class e extends Request.a<s1> {
        e() {
        }
    }

    class f extends Request.a<String> {
        f() {
        }
    }

    /* JADX INFO: renamed from: com.yy.base.okhttp.g$g, reason: collision with other inner class name */
    class C0817g extends com.hiyo.netquality.keep.f {
        C0817g() {
        }

        @Override // com.hiyo.netquality.keep.f
        public boolean a() {
            return !com.yy.base.g.t;
        }

        @Nullable
        public KeepConnectConfig b() {
            if (g.g() != null) goto L5;
            return null;
        L5:
            return g.g().getKeepConnectConfig();
        }

        @Override // com.hiyo.grace.g0
        @Nullable
        public /* bridge */ /* synthetic */ KeepConnectConfig getConfig() {
            return b();
        }
    }

    class h extends com.hiyo.netquality.api.b {
        h() {
        }

        @Nullable
        public NetworkQualityServiceConfig a() {
            if (g.g() != null) goto L5;
            return null;
        L5:
            return g.g().getNetQualityConfig();
        }

        @Override // com.hiyo.grace.g0
        @Nullable
        public /* bridge */ /* synthetic */ NetworkQualityServiceConfig getConfig() {
            return a();
        }
    }

    class i implements c0 {
        private final com.yy.base.taskexecutor.j a;

        i() {
            this.a = u.l(true);
        }

        @Override // com.hiyo.grace.c0
        public void cancel(@NonNull Runnable r2) {
            this.a.a(r2);
        }

        @Override // com.hiyo.grace.c0
        public void execute(long r2, @NonNull Runnable r4) {
            this.a.execute(r4, r2);
        }

        @Override // com.hiyo.grace.c0
        public void execute(@NonNull Runnable r2) {
            this.a.execute(r2);
        }
    }

    class j implements c0 {
        private final Map<Runnable, Runnable> a;

        j() {
            this.a = new ConcurrentHashMap();
        }

        public static /* synthetic */ void a(j r0, Runnable r1) {
            r0.b(r1);
        }

        private /* synthetic */ void b(Runnable r2) {
            this.a.remove(r2);
            g.q().execute(r2);
        }

        @Override // com.hiyo.grace.c0
        public void cancel(@NonNull Runnable r2) {
            Runnable r3 = this.a.remove(r2);
            if (r3 == null) goto L6;
            u.Z(r3);
            return;
        }

        @Override // com.hiyo.grace.c0
        public void execute(long r3, @NonNull final Runnable r5) {
            Runnable r0 = new com.yy.base.okhttp.h(this, r5);
            this.a.put(r5, r0);
            u.r(r0, r3);
        }

        @Override // com.hiyo.grace.c0
        public void execute(@NonNull Runnable r2) {
            g.q().execute(r2);
        }
    }

    class k implements v1 {
        k() {
        }

        @Override // com.hiyo.grace.v1
        public boolean enableRetry(@NonNull Grace r8, long r9, @Nullable Throwable r11, @Nullable Request.c r12) {
            if (g.g() == null) goto L8;
            v1 r1 = g.g().getRetryStrategy();
            if (r1 != null) goto L7;
            return false;
        L7:
            return r1.enableRetry(r8, r9, r11, r12);
        L8:
            return false;
        }

        @Override // com.hiyo.grace.v1
        @Nullable
        public String getBackUpUrl(@Nullable String r2, @Nullable Request.c r3) {
            if (g.g() == null) goto L8;
            v1 r0 = g.g().getRetryStrategy();
            if (r0 != null) goto L7;
            return null;
        L7:
            return r0.getBackUpUrl(r2, r3);
        L8:
            return null;
        }

        @Override // com.hiyo.grace.v1
        public int retryTimes() {
            if (g.g() == null) goto L8;
            v1 r0 = g.g().getRetryStrategy();
            if (r0 != null) goto L7;
            return 0;
        L7:
            return r0.retryTimes();
        L8:
            return 0;
        }

        @Override // com.hiyo.grace.v1
        public boolean useBackupHostInLastRetry() {
            return true;
        }
    }

    class l implements u1 {
        l() {
        }

        @Override // com.hiyo.grace.u1
        public void a(String r4, Exception r5) {
            if (p1.E(r4) == false) goto L5;
            return;
        L5:
            com.yy.base.metric.j r0 = com.yy.base.metric.j.m();
            r0.q("hyProxyBack/" + r4);
            r0.n(String.valueOf(com.yy.base.utils.network.g.s(r5)));
            r0.p(0);
            StatReporter.i(r0);
        }

        @Override // com.hiyo.grace.u1
        public void b(String r4, Exception r5) {
            if (p1.E(r4) == false) goto L5;
            return;
        L5:
            int r6 = com.yy.base.utils.network.g.s(r5);
            if (r6 != 250) goto L8;
            return;
        L8:
            com.yy.base.metric.j r0 = com.yy.base.metric.j.m();
            r0.q("hyHttpOriginError/" + r4);
            r0.n(String.valueOf(r6));
            r0.p(0);
            StatReporter.i(r0);
        }

        @Override // com.hiyo.grace.u1
        public void c(String r4) {
            if (p1.E(r4) == false) goto L5;
            return;
        L5:
            com.yy.base.metric.j r0 = com.yy.base.metric.j.m();
            r0.q("hyProxyBack/" + r4);
            r0.n("0");
            r0.p(0);
            StatReporter.i(r0);
        }
    }

    class m implements o1 {
        m() {
        }

        @Override // com.hiyo.grace.o1
        public void a(Request.c r2, int r3, String r4, String r5, long r6, Map<String, String> r8) {
            if (r2 != BizScenc.HTTP_RPC) goto L5;
        L10:
            com.yy.base.metric.c r7 = com.yy.base.metric.c.l();
            r7.s(1);
            r7.q(r3);
            r7.r(r4);
            r7.o(r5);
            r7.p(r8);
            r7.m(r6);
            StatReporter.i(r7);
            return;
        L5:
            if (r2 == BizScenc.HTTP_SERVICE) goto L10;
            if (r2 == BizScenc.WEB_SOCKET) goto L10;
            if (r2 == BizScenc.UPLOAD) goto L10;
        }

        @Override // com.hiyo.grace.o1
        public void b(Request.c r1, int r2, String r3, String r4, Map<String, String> r5) {
        }

        @Override // com.hiyo.grace.o1
        public void c(Request.c r1, int r2, String r3, String r4, Map<String, String> r5) {
        }

        @Override // com.hiyo.grace.o1
        public void d(Request.c r3, int r4, String r5, String r6, Throwable r7, Map<String, String> r8) {
            if (r3 != BizScenc.HTTP_RPC) goto L5;
        L14:
            com.yy.base.metric.c r9 = com.yy.base.metric.c.l();
            r9.s(2);
            r9.q(r4);
            r9.r(r5);
            r9.o(r6);
            r9.p(r8);
            r9.n(r7);
            com.yy.base.metric.h r10 = r9;
        L15:
            StatReporter.i(r10);
            return;
        L5:
            if (r3 == BizScenc.HTTP_SERVICE) goto L14;
            if (r3 == BizScenc.WEB_SOCKET) goto L14;
            if (r3 == BizScenc.UPLOAD) goto L14;
            if (r3 != BizScenc.IMAGELOADER) goto L17;
            com.yy.base.metric.i r11 = com.yy.base.metric.i.l();
            r11.o(2);
            r11.n(r4);
            r11.p(r6);
            r11.m(r7);
            r10 = r11;
            goto L15
        }
    }

    class n implements com.hago.kmmbase.g {
        n() {
        }

        @Override // com.hago.kmmbase.g
        public void d(@NonNull String r1, @NonNull String r2) {
        }

        @Override // com.hago.kmmbase.g
        public void e(@NonNull String r2, @NonNull String r3, @Nullable Throwable r4) {
            com.yy.base.logger.m.c(r2, r3, r4, new Object[0]);
        }

        @Override // com.hago.kmmbase.g
        public void i(@NonNull String r2, @NonNull String r3) {
            com.yy.base.logger.m.l(r2, r3, new Object[0]);
        }
    }

    class o implements q1 {
        o() {
        }

        @Override // com.hiyo.grace.q1
        @NonNull
        public <T> Request<T> intercept(@NonNull Request<T> r2) {
            if (g.g() == null) goto L5;
            r r0 = g.g().getGraceInterceptor();
        L6:
            if (r0 != null) goto L8;
            return r2;
        L8:
            return r0.intercept(r2);
        L5:
            r0 = null;
            goto L6
        }
    }

    class p implements v {
        p() {
        }

        @Override // com.hiyo.grace.v
        public void a(String r2, String r3) {
            if (g.g() == null) goto L5;
            v r0 = g.g().getDns();
        L6:
            if (r0 == null) goto L9;
            r0.a(r2, r3);
            return;
        L9:
            return;
        L5:
            r0 = null;
            goto L6
        }

        @Override // com.hiyo.grace.v
        public void b(String r2, long r3, String... r5) {
            if (g.g() == null) goto L5;
            v r0 = g.g().getDns();
        L6:
            if (r0 == null) goto L9;
            r0.b(r2, r3, r5);
            return;
        L9:
            return;
        L5:
            r0 = null;
            goto L6
        }

        @Override // com.hiyo.grace.v
        public void c(String r2, String r3) {
            if (g.g() == null) goto L5;
            v r0 = g.g().getDns();
        L6:
            if (r0 == null) goto L9;
            r0.c(r2, r3);
            return;
        L9:
            return;
        L5:
            r0 = null;
            goto L6
        }

        @Override // com.hiyo.grace.v
        @NonNull
        public List<String> lookup(@Nullable String r2) {
            if (g.g() == null) goto L5;
            v r0 = g.g().getDns();
        L6:
            if (r0 == null) goto L10;
            return r0.lookup(r2);
        L10:
            return Collections.emptyList();
        L5:
            r0 = null;
            goto L6
        }
    }

    class q implements com.yy.base.utils.network.a {
        private boolean a;

        q() {
            this.a = true;
        }

        @Override // com.yy.base.utils.network.a
        public void a(int r1, NetworkInfo r2) {
            if (r2 != null) goto L4;
            return;
        L4:
            if (r2.isConnectedOrConnecting() == true) goto L6;
            return;
        L6:
            if (this.a == false) goto L8;
            this.a = false;
            return;
        L8:
            g.p();
        }
    }

    public interface r extends q1, Interceptor {
    }

    public interface s {
        v getDns();

        r getGraceInterceptor();

        KeepConnectConfig getKeepConnectConfig();

        NetworkQualityServiceConfig getNetQualityConfig();

        v1 getRetryStrategy();
    }

    static {
        d = new CopyOnWriteArrayList();
    }

    private g() {
    }

    private static c0 A() {
        if (h != null) goto L18;
        monitor-enter(g.class);
    L14:
        th = move-exception;
        throw th;
    L7:
        if (h == null) goto L9;
    L12:
        monitor-exit(g.class);     // Catch: Throwable -> L14
        goto L18
    L9:
        if (d1.g("grace_use_hago_thread", false) == false) goto L11;
        h = new i();     // Catch: Throwable -> L14
        com.yy.base.logger.m.l("GraceWrapper", "grace use hago custom thread!", new Object[0]);     // Catch: Throwable -> L14
        goto L12
    L11:
        h = new com.hiyo.grace.s();     // Catch: Throwable -> L14
        com.yy.base.logger.m.l("GraceWrapper", "grace use self default thread", new Object[0]);     // Catch: Throwable -> L14
    L18:
        return h;
    }

    private static o1 B() {
        return new m();
    }

    private static q1 C() {
        return new o();
    }

    private static u1 D() {
        if (d1.g("openserverproxy", true) == true) goto L7;
        return null;
    L7:
        return new l();
    }

    private static v1 E() {
        return new k();
    }

    private static void F(final com.hiyo.grace.g<File> r1, final r1<File> r2, final com.hiyo.grace.h<File> r3, final String r4) {
        u.q(new com.yy.base.okhttp.d(r2, r4, r3, r1));
    }

    private static b0 G() {
        com.hiyo.netquality.keep.a r0 = GraceKeepConnectService.a.b();
        r0.h(new C0817g());
        return r0;
    }

    private static b0 H() {
        com.hiyo.netquality.api.a r0 = GraceNetQualityService.a.b();
        r0.d(new h());
        r0.n(new com.yy.base.okhttp.b());
        r0.f(new com.yy.base.okhttp.c());
        j(new com.yy.base.okhttp.quality.b());
        return r0;
    }

    private static /* synthetic */ Unit I(Grace.a r2) {
        r2.t(new com.yy.base.okhttp.stat.a()).m(t()).d(C()).z(E()).p(d1.l("grace_net_lib_failure_max", 2)).w(u()).x(A()).a(H()).a(G()).c(GraceNetQualityService.a.b().j()).r(B()).s(D()).u(new GracePreventDuplicatorMetricImpl());
        return null;
    }

    private static /* synthetic */ void J(com.hiyo.grace.h r0, com.hiyo.grace.g r1, r1 r2) {
        r0.onResponse(r1, r2);
    }

    private static /* synthetic */ void K(com.hiyo.grace.h r3, com.hiyo.grace.g r4, String r5, String r6) {
        r3.onFailure(r4, new Exception("File Md5 error! origin md5 " + r5 + " file md5 " + r6));
    }

    private static /* synthetic */ void L(final r1 r3, final String r4, final com.hiyo.grace.h r5, final com.hiyo.grace.g r6) {
        File r0 = (File) r3.c();
        final String r1 = n0.c(r0);
        if (p1.n(r4, r1) == false) goto L5;
        u.W(new com.yy.base.okhttp.e(r5, r6, r3));
        return;
    L5:
        w1.B(r0);
        u.W(new com.yy.base.okhttp.f(r5, r6, r4, r1));
    }

    private static /* synthetic */ void M(NetworkType r3, Map r4) {
        com.yy.base.logger.m.l("GraceWrapper", "onNetworkStatusChange:" + r3.name(), new Object[0]);
        Iterator<com.yy.base.okhttp.quality.a> r0 = d.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().onNetTypeChange(r3, r4);
        goto L4
    }

    private static /* synthetic */ void N(int r4, int r5) {
        com.yy.base.metric.j r0 = com.yy.base.metric.j.m();
        r0.n("0");
        r0.p(r4);
        r0.q("network_rtt_tcp");
        StatReporter.i(r0);
        com.yy.base.metric.j r6 = com.yy.base.metric.j.m();
        r6.n("0");
        r6.p(r5);
        r6.q("network_rtt_http");
        StatReporter.i(r6);
    }

    private static void O() {
        com.yy.base.utils.network.g.m(new q());
    }

    public static Request.a<String> P(String r1, @Nullable Map<String, String> r2, @Nullable Map<String, String> r3) {
        Request.a<String> r4 = new a().url(r1).addHeader(r3);
        RequestMethod r5 = RequestMethod.POST;
        if (r2 != null) goto L6;
        r2 = new HashMap();
    L6:
        return r4.method(r5, r2);
    }

    public static void Q(String r1) {
        String r2 = com.hiyo.grace.bridge.d.d(r1);
        if (TextUtils.isEmpty(r2) == true) goto L6;
        GraceNetQualityService.a.b().l().d(r2);
        return;
    }

    public static void R(com.hiyo.netquality.monitor.a.c r1) {
        GraceNetQualityService.a.b().l().a(r1);
    }

    public static void S(s r0) {
        b = r0;
    }

    public static void T(Grace r2, String r3, long r4, long r6, long r8, Map<String, String> r10, List<l0.c> r11, com.hiyo.grace.h<String> r12) {
        l0.a r0 = new l0.a().c(l0.g.b());
        if (r11 == null) goto L8;
        Iterator<l0.c> r13 = r11.iterator();
    L6:
        if (r13.hasNext() == false) goto L8;
        r0.a(r13.next());
    L8:
        Request.a<String> r5 = new f().url(r3).addHeader(r10).post(r0.b());
        if (r4 <= 0) goto L12;
        r5.connectTimeout(r4);
    L12:
        if (r6 <= 0) goto L15;
        r5.readTimeout(r6);
    L15:
        if (r8 <= 0) goto L17;
        r5.writeTimeout(r8);
    L17:
        Grace r7 = r();
        if (r2 != null) goto L21;
        r2 = r7;
    L21:
        r2.S(r5.build()).enqueue(r12);
    }

    public static /* synthetic */ void a(NetworkType r0, Map r1) {
        M(r0, r1);
    }

    public static /* synthetic */ void b(com.hiyo.grace.h r0, com.hiyo.grace.g r1, String r2, String r3) {
        K(r0, r1, r2, r3);
    }

    public static /* synthetic */ Unit c(Grace.a r0) {
        return I(r0);
    }

    public static /* synthetic */ void d(int r0, int r1) {
        N(r0, r1);
    }

    public static /* synthetic */ void e(com.hiyo.grace.h r0, com.hiyo.grace.g r1, r1 r2) {
        J(r0, r1, r2);
    }

    public static /* synthetic */ void f(r1 r0, String r1, com.hiyo.grace.h r2, com.hiyo.grace.g r3) {
        L(r0, r1, r2, r3);
    }

    static /* bridge */ /* synthetic */ s g() {
        return b;
    }

    static /* bridge */ /* synthetic */ void h(com.hiyo.grace.g r0, r1 r1, com.hiyo.grace.h r2, String r3) {
        F(r0, r1, r2, r3);
    }

    public static void i(String r1) {
        GraceNetQualityService.a.b().l().c(r1);
    }

    public static void j(com.yy.base.okhttp.quality.a r1) {
        d.add(r1);
    }

    public static void k(String r1) {
        String r2 = com.hiyo.grace.bridge.d.d(r1);
        if (TextUtils.isEmpty(r2) == true) goto L6;
        GraceNetQualityService.a.b().l().c(r2);
        return;
    }

    public static void l() {
        com.hiyo.netquality.keep.a r0 = GraceKeepConnectService.a.b();
        if (r0 == null) goto L6;
        r0.k();
        return;
    }

    public static void m(String r2, String r3, com.hiyo.grace.h<File> r4) {
        r().S(new d().get().url(r2).network(NetLibDef.CRONET.getNetLibName()).filePath(r3).group(BizScenc.GENERAL_DOWNLOAD).build()).enqueue(r4);
    }

    public static void n(String r1, String r2, @NonNull String r3, com.hiyo.grace.components.converter.file.a r4) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        m(r1, r2, r4);
        return;
    L6:
        b r0 = new b(r4, r3);
        r().S(new c().get().url(r1).filePath(r2).network(NetLibDef.CRONET.getNetLibName()).group(BizScenc.GENERAL_DOWNLOAD).build()).enqueue(r0);
    }

    public static r1<s1> o(String r2) throws IOException {
        return r().S(new e().get().url(r2).network(NetLibDef.CRONET.getNetLibName()).group(BizScenc.GENERAL_DOWNLOAD).build()).execute();
    }

    public static void p() {
        r().i(NetLibDef.OKHTTP.getNetLibName());
    }

    public static ExecutorService q() {
        if (c != null) goto L15;
        monitor-enter(g.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (c != null) goto L9;
        c = FrameworkBridge.INSTANCE.getGraceExecutorService();     // Catch: Throwable -> L11
    L9:
        monitor-exit(g.class);     // Catch: Throwable -> L11
    L15:
        return c;
    }

    public static Grace r() {
        if (a != null) goto L15;
        monitor-enter(g.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (a != null) goto L9;
        a = com.hiyo.grace.components.d.a.a(com.yy.base.g.b, com.yy.base.g.f, z(), w(), s(), new com.yy.base.okhttp.a());     // Catch: Throwable -> L11
        O();     // Catch: Throwable -> L11
    L9:
        monitor-exit(g.class);     // Catch: Throwable -> L11
    L15:
        return a;
    }

    public static DefaultNetworkDispatcher.b s() {
        if (f != null) goto L15;
        monitor-enter(g.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (f != null) goto L9;
        f = new DefaultNetworkDispatcher.b();     // Catch: Throwable -> L11
    L9:
        monitor-exit(g.class);     // Catch: Throwable -> L11
    L15:
        return f;
    }

    private static v t() {
        return new p();
    }

    private static c0 u() {
        if (g != null) goto L18;
        monitor-enter(g.class);
    L14:
        th = move-exception;
        throw th;
    L7:
        if (g == null) goto L9;
    L12:
        monitor-exit(g.class);     // Catch: Throwable -> L14
        goto L18
    L9:
        if (d1.g("grace_use_hago_thread", false) == false) goto L11;
        g = new j();     // Catch: Throwable -> L14
        com.yy.base.logger.m.l("GraceWrapper", "grace use hago custom thread!", new Object[0]);     // Catch: Throwable -> L14
        goto L12
    L11:
        g = new com.hiyo.grace.r();     // Catch: Throwable -> L14
        com.yy.base.logger.m.l("GraceWrapper", "grace use self default thread", new Object[0]);     // Catch: Throwable -> L14
    L18:
        return g;
    }

    public static String v(int r17) {
        String r0 = "";
        String r1 = String.valueOf(((com.hiyo.networkokhttp.c) r().o(NetLibDef.OKHTTP.getNetLibName())).d().dispatcher().queuedCallsCount());     // Catch: Exception -> L5
    L10:
        r0 = String.valueOf(((com.hiyo.networkcronet.k) r().o(NetLibDef.CRONET.getNetLibName())).c().x().n());     // Catch: Exception -> L9
    L7:
        ThreadPoolExecutor r2 = (ThreadPoolExecutor) q();
        int r3 = r2.getActiveCount();
        long r4 = r2.getCompletedTaskCount();
        long r6 = r2.getTaskCount();
        int r8 = r2.getPoolSize();
        int r9 = r2.getQueue().size();
        int r10 = r2.getMaximumPoolSize();
        boolean r11 = r2.isTerminated();
        boolean r12 = r2.isTerminating();
        boolean r13 = r2.isShutdown();
        return "[activeCount:" + r3 + "; completedTaskCount:" + r4 + "; taskCount:" + r6 + "; waitTaskCount:" + r8 + "; poolSize:" + r9 + "; maxPoolSize:" + r10 + "; largestPoolSize: " + r2.getLargestPoolSize() + "; corePoolSize: " + r2.getCorePoolSize() + "; isTerminated:" + r11 + "; isTerminating:" + r12 + "; isShutdown: " + r13 + "; queue count okhttp: " + r1 + ", cronet: " + r0 + "; ws count: " + r17 + "]";
    L5:
        r1 = "";
        goto L10
    }

    public static com.hiyo.grace.components.config.f w() {
        if (e != null) goto L15;
        monitor-enter(g.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (e != null) goto L9;
        e = new com.hiyo.grace.components.config.f();     // Catch: Throwable -> L11
    L9:
        monitor-exit(g.class);     // Catch: Throwable -> L11
    L15:
        return e;
    }

    public static OkHttpClient x(@NonNull Grace r1) {
        r0<?> r2 = r1.o(NetLibDef.OKHTTP.getNetLibName());
        if (r2 == null) goto L8;
        Object r3 = r2.a();
        if ((r3 instanceof OkHttpClient) == true) goto L7;
        return null;
    L7:
        return (OkHttpClient) r3;
    L8:
        return null;
    }

    public static org.chromium.net.g y(@NonNull Grace r1) {
        r0<?> r2 = r1.o(NetLibDef.CRONET.getNetLibName());
        if (r2 == null) goto L8;
        Object r3 = r2.a();
        if ((r3 instanceof org.chromium.net.g) == true) goto L7;
        return null;
    L7:
        return (org.chromium.net.g) r3;
    L8:
        return null;
    }

    public static com.hago.kmmbase.g z() {
        return new n();
    }
}
