package com.yy.appbase.unifyconfig.config.opt.thread;

import android.content.SharedPreferences;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.annotation.KeepSerialize;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.threadpool.ExecutorTypeEnum;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class ThreadProxyConfig extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final b a = null;

    @NotNull
    private static final List<String> b = null;

    @NotNull
    private static final j<SharedPreferences> c = null;

    @NotNull
    private static final List<String> d = null;

    @NotNull
    private static final List<String> e = null;

    @NotNull
    private static volatile Data f;
    private static volatile boolean g;

    @NotNull
    private static final ConcurrentHashMap<String, a> h = null;

    @NotNull
    private static final CopyOnWriteArraySet<String> i = null;

    @KeepSerialize
    public static final class Data {
        private final boolean cachedThreadPoolSwitch;
        private final boolean disableImSessionFrequentExecute;
        private final boolean enable;
        private final boolean executeNowInThread;

        @NotNull
        private final FrequentTaskMonitorConfig frequentTaskMonitor;
        private final boolean gameEngineHttpExecute;
        private final boolean handlerThreadSwitch;

        @NotNull
        private final List<String> highPriorityList;
        private final boolean hiidoLowExecutor;
        private final boolean jcacheLow;

        @NotNull
        private final List<String> lowPoolTasks;

        @NotNull
        private final List<String> lowPriorityList;
        private final boolean normalThreadPoolSwitch;
        private final boolean oneThreadSwitch;

        @NotNull
        private final List<String> proxyBlackAfterWhiteList;

        @NotNull
        private final List<String> proxyBlackList;
        private final boolean queueExecutorLow;
        private final boolean scheduledThreadPoolSwitch;
        private final boolean singleThreadScheduledSwitch;
        private final boolean singleThreadSwitch;
        private final boolean taskInterceptor1;
        private final boolean threadStartRecover;

        public Data() {
            this.enable = d1.g("key_thread_hook_enable", true);
            this.oneThreadSwitch = true;
            this.handlerThreadSwitch = true;
            this.singleThreadSwitch = true;
            this.singleThreadScheduledSwitch = true;
            this.normalThreadPoolSwitch = true;
            this.cachedThreadPoolSwitch = true;
            this.scheduledThreadPoolSwitch = true;
            this.hiidoLowExecutor = d1.g("thread_hiido_use_low", true);
            this.executeNowInThread = d1.g("thread_executeNowInThread", false);
            this.queueExecutorLow = true;
            this.threadStartRecover = d1.g("threadStartRecover", true);
            this.taskInterceptor1 = d1.g("_threadTaskInterceptor", true);
            this.jcacheLow = true;
            this.disableImSessionFrequentExecute = true;
            this.frequentTaskMonitor = new FrequentTaskMonitorConfig();
            this.proxyBlackList = r.m();
            this.proxyBlackAfterWhiteList = r.m();
            this.highPriorityList = r.m();
            this.lowPriorityList = r.m();
            this.lowPoolTasks = r.m();
        }

        public final boolean a() {
            return this.cachedThreadPoolSwitch;
        }

        public final boolean b() {
            return this.disableImSessionFrequentExecute;
        }

        public final boolean c() {
            return this.enable;
        }

        public final boolean d() {
            return this.executeNowInThread;
        }

        @NotNull
        public final FrequentTaskMonitorConfig e() {
            return this.frequentTaskMonitor;
        }

        public final boolean f() {
            return this.gameEngineHttpExecute;
        }

        @NotNull
        public final List<String> g() {
            return this.highPriorityList;
        }

        public final boolean h() {
            return this.hiidoLowExecutor;
        }

        public final boolean i() {
            return this.jcacheLow;
        }

        @NotNull
        public final List<String> j() {
            return this.lowPoolTasks;
        }

        @NotNull
        public final List<String> k() {
            return this.lowPriorityList;
        }

        public final boolean l() {
            return this.normalThreadPoolSwitch;
        }

        public final boolean m() {
            return this.oneThreadSwitch;
        }

        @NotNull
        public final List<String> n() {
            return this.proxyBlackAfterWhiteList;
        }

        @NotNull
        public final List<String> o() {
            return this.proxyBlackList;
        }

        public final boolean p() {
            return this.queueExecutorLow;
        }

        public final boolean q() {
            return this.scheduledThreadPoolSwitch;
        }

        public final boolean r() {
            return this.singleThreadScheduledSwitch;
        }

        public final boolean s() {
            return this.singleThreadSwitch;
        }

        public final boolean t() {
            return this.taskInterceptor1;
        }

        public final boolean u() {
            return this.threadStartRecover;
        }
    }

    @KeepSerialize
    public static final class FrequentTaskMonitorConfig {
        private final int lruCapacity;
        private final int lruTimeout;
        private final int reportQueueWhileRejectCount;
        private final int reportRejectCount;

        public FrequentTaskMonitorConfig() {
            this.reportQueueWhileRejectCount = 10;
            this.lruCapacity = 300;
            this.lruTimeout = 30000;
            this.reportRejectCount = 10;
        }

        public final int a() {
            return this.lruCapacity;
        }

        public final int b() {
            return this.lruTimeout;
        }

        public final int c() {
            return this.reportQueueWhileRejectCount;
        }

        public final int d() {
            return this.reportRejectCount;
        }
    }

    public static final class a {

        @Nullable
        private Boolean a;

        @Nullable
        private Boolean b;

        @Nullable
        private Boolean c;

        public a() {
        }

        @Nullable
        public final Boolean a() {
            return this.b;
        }

        @Nullable
        public final Boolean b() {
            return this.c;
        }

        @Nullable
        public final Boolean c() {
            return this.a;
        }

        public final void d(@Nullable Boolean r1) {
            this.b = r1;
        }

        public final void e(@Nullable Boolean r1) {
            this.c = r1;
        }

        public final void f(@Nullable Boolean r1) {
            this.a = r1;
        }
    }

    @SourceDebugExtension
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ void a(b r0) {
            r0.k();
        }

        private final SharedPreferences b() {
            return (SharedPreferences) ThreadProxyConfig.b().getValue();
        }

        private final boolean e(String r2) {
            if (ThreadProxyConfig.d() == true) goto L7;
            return false;
        L7:
            return h(r2, c().n());
        }

        private final boolean g(String r12, String r13) {
            int r0 = r12.length();
            int r1 = r13.length();
            int r2 = r13.length();
            int r4 = 0;
            int r5 = 0;
            int r6 = 0;
        L4:
            if (r4 >= r2) goto L33;
            char r8 = r13.charAt(r4);
            if (r8 != '*') goto L8;
            r6 = r6 + 1;
        L10:
            if (r6 != 1) goto L18;
        L11:
            if (r5 >= r0) goto L32;
            char r7 = r12.charAt(r5);
            if (r7 == '.') goto L32;
            if (r7 == '#') goto L32;
            r5 = r5 + 1;
        L32:
            r4 = r4 + 1;
            goto L4
        L18:
            if (r6 != 2) goto L25;
        L19:
            if (r5 >= r0) goto L32;
            if (r12.charAt(r5) == '#') goto L32;
            r5 = r5 + 1;
            goto L19
        L25:
            if (r6 >= 3) goto L26;
            if (r5 >= r0) goto L32;
            if (r8 != r12.charAt(r5)) goto L30;
            r5 = r5 + 1;
            goto L32
        L30:
            return false;
        L26:
            return true;
        L8:
            r6 = 0;
            goto L10
        L33:
            if (r0 != r1) goto L35;
            return true;
        L35:
            if (r5 < r0) goto L49;
            if (r6 <= 0) goto L50;
            return true;
        L50:
            return false;
        L49:
            return false;
        }

        private final boolean h(String r2, List<String> r3) {
            Iterator<String> r4 = r3.iterator();
        L4:
            if (r4.hasNext() == false) goto L9;
            if (g(r2, r4.next()) == false) goto L4;
            return true;
        L9:
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10 */
        /* JADX WARN: Type inference failed for: r0v11 */
        /* JADX WARN: Type inference failed for: r0v12 */
        /* JADX WARN: Type inference failed for: r0v13 */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v4, types: [int] */
        private final int j(String r3) {
            boolean r0 = h(r3, c().o());
            ?? r1 = r0;
            if (h(r3, c().g()) == false) goto L5;
            r1 = (r0 ? 1 : 0) | 2;
        L5:
            ?? r2 = r1;
            if (h(r3, c().k()) == false) goto L9;
            r2 = (r1 == true ? 1 : 0) | 4;
        L9:
            if (h(r3, c().j()) == true) goto L11;
            return r2;
        L11:
            return r2 | 8;
        }

        private final void k() {
            if (ThreadProxyConfig.a().isEmpty() == false) goto L5;
            return;
        L5:
            Map<String, ?> r0 = b().getAll();
            m.l("ThreadProxyConfig", "updateSp beforeInitTags: " + ThreadProxyConfig.a().size() + ", sp: " + r0.size(), new Object[0]);
            Iterator<?> r1 = r0.values().iterator();
        L7:
            if (r1.hasNext() == false) goto L13;
            Object r2 = r1.next();
            if ((r2 instanceof String) == false) goto L7;
            if (ThreadProxyConfig.a().contains(r2) == true) goto L7;
            ThreadProxyConfig.a().add(r2);
            goto L7
        L13:
            SharedPreferences.Editor r3 = b().edit();
            r3.clear();
            Iterator r4 = ThreadProxyConfig.a().iterator();
        L15:
            if (r4.hasNext() == false) goto L19;
            String r5 = (String) r4.next();
            Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.Notification.TAG);
            int r6 = j(r5);
            if (r6 == 0) goto L15;
            r3.putInt(r5, r6);
            goto L15
        L19:
            ThreadProxyConfig.a().clear();
            r3.apply();
        }

        @NotNull
        public final Data c() {
            return ThreadProxyConfig.c();
        }

        @JvmStatic
        public final boolean d(@NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.TAG);
            ConcurrentHashMap r0 = ThreadProxyConfig.g();
            Object r1 = r0.get(r6);
            if (r1 != null) goto L8;
            r1 = new a();
            Object r2 = r0.putIfAbsent(r6, r1);
            if (r2 == null) goto L8;
            r1 = r2;
        L8:
            a r3 = (a) r1;
            Boolean r4 = r3.a();
            if (r4 != null) goto L11;
            boolean r5 = true;
            if (ThreadProxyConfig.d() == false) goto L19;
            if (h(r6, c().g()) == true) goto L23;
            r5 = false;
        L23:
            r3.d(Boolean.valueOf(r5));
            return r5;
        L19:
            if ((b().getInt(r6, 0) & 2) == 2) goto L22;
            r5 = false;
        L22:
            ThreadProxyConfig.a().add(r6);
            goto L23
        L11:
            return r4.booleanValue();
        }

        @JvmStatic
        public final boolean f(@NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.TAG);
            ConcurrentHashMap r0 = ThreadProxyConfig.g();
            Object r1 = r0.get(r6);
            if (r1 != null) goto L8;
            r1 = new a();
            Object r2 = r0.putIfAbsent(r6, r1);
            if (r2 == null) goto L8;
            r1 = r2;
        L8:
            a r3 = (a) r1;
            Boolean r4 = r3.b();
            if (r4 != null) goto L11;
            boolean r5 = true;
            if (h(r6, ThreadProxyConfig.e()) == false) goto L16;
        L26:
            r3.e(Boolean.valueOf(r5));
            return r5;
        L16:
            if (ThreadProxyConfig.d() == false) goto L22;
            if (h(r6, c().k()) == true) goto L26;
            r5 = false;
            goto L26
        L22:
            if ((b().getInt(r6, 0) & 4) == 4) goto L25;
            r5 = false;
        L25:
            ThreadProxyConfig.a().add(r6);
            goto L26
        L11:
            return r4.booleanValue();
        }

        @JvmStatic
        public final boolean i(@NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.TAG);
            boolean r1 = false;
            if (c().c() == true) goto L5;
            return false;
        L5:
            ConcurrentHashMap r0 = ThreadProxyConfig.g();
            Object r2 = r0.get(r5);
            if (r2 != null) goto L11;
            r2 = new a();
            Object r3 = r0.putIfAbsent(r5, r2);
            if (r3 == null) goto L11;
            r2 = r3;
        L11:
            a r4 = (a) r2;
            Boolean r6 = r4.c();
            if (r6 == null) goto L16;
            return r6.booleanValue();
        L16:
            if (h(r5, ThreadProxyConfig.f()) == false) goto L19;
        L28:
            if (r1 == true) goto L30;
            r1 = e(r5);
        L30:
            r4.f(Boolean.valueOf(r1));
            return r1;
        L19:
            if (ThreadProxyConfig.d() == false) goto L25;
            if (h(r5, c().o()) == true) goto L28;
            r1 = true;
            goto L28
        L25:
            if ((b().getInt(r5, 0) & 1) == 1) goto L27;
            r1 = true;
        L27:
            ThreadProxyConfig.a().add(r5);
            goto L28
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            b.a(ThreadProxyConfig.a);
        }
    }

    static {
        a = new b(null);
        ExecutorTypeEnum[] r0 = ExecutorTypeEnum.values();
        ArrayList r1 = new ArrayList(r0.length);
        int r2 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L5;
        r1.add(r0[r3].getType());
        r3 = r3 + 1;
        goto L3
    L5:
        b = r1;
        c = k.b(ThreadProxyConfig$Companion$cacheSp$2.INSTANCE);
        d = r.A0(r1, r.p(new String[]{"com.yy.base.utils.SharedPreferencesImpl#**", "okhttp3.internal.ws.RealWebSocket#initReaderAndWriter", "okhttp3.internal.Util$2#newThread", "okhttp3.Dispatcher#executorService", "okhttp3.internal.http2.Http2Connection#<init>", "okhttp3.internal.http2.Http2Connection#start", "com.yy.grace.***", "com.hago.kmmbase.***", "com.bumptech.glide.***", "com.hiyo.hgimage.glide.DefaultImageExecutor***", "co.touchlab.stately.isolate.BackgroundStateRunner***"}));
        e = r.e("tv.athena.klog.hide.util.LogManager#<clinit>");
        f = new Data();
        h = new ConcurrentHashMap();
        i = new CopyOnWriteArraySet();
    }

    public ThreadProxyConfig() {
    }

    public static final /* synthetic */ CopyOnWriteArraySet a() {
        return i;
    }

    public static final /* synthetic */ j b() {
        return c;
    }

    public static final /* synthetic */ Data c() {
        return f;
    }

    public static final /* synthetic */ boolean d() {
        return g;
    }

    public static final /* synthetic */ List e() {
        return e;
    }

    public static final /* synthetic */ List f() {
        return d;
    }

    public static final /* synthetic */ ConcurrentHashMap g() {
        return h;
    }

    @NotNull
    public static final Data h() {
        return a.c();
    }

    @JvmStatic
    public static final boolean i(@NotNull String r1) {
        return a.d(r1);
    }

    @JvmStatic
    public static final boolean j(@NotNull String r1) {
        return a.f(r1);
    }

    @JvmStatic
    public static final boolean k(@NotNull String r1) {
        return a.i(r1);
    }

    private final void l(Data r3) {
        d1.u("key_thread_hook_enable", r3.c());
        d1.u("thread_hiido_use_low", r3.h());
        d1.u("thread_executeNowInThread", r3.d());
        d1.u("threadStartRecover", r3.u());
        d1.u("_threadTaskInterceptor", r3.t());
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.THREAD_PROXY_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (p1.G(r5) == true) goto L17;
        m.l("ThreadProxyConfig", " config empty!", new Object[0]);
        return;
    L17:
        Data r6 = (Data) com.yy.base.utils.json.a.j(r5, Data.class);     // Catch: Exception -> L11
        if (r6 == null) goto L16;
        m.l("ThreadProxyConfig", "parseConfig success initData: " + g + ", enable: " + r6.c(), new Object[0]);     // Catch: Exception -> L11
        l(r6);     // Catch: Exception -> L11
        f = r6;     // Catch: Exception -> L11
        g = true;     // Catch: Exception -> L11
        h.clear();     // Catch: Exception -> L11
        if (u.O() == false) goto L9;
        u.S(new c());     // Catch: Exception -> L11
        goto L16
    L9:
        b.a(a);     // Catch: Exception -> L11
    L16:
        return;
    L11:
        e = move-exception;
        m.c("ThreadProxyConfig", "parseConfig", e, new Object[0]);
    }
}
