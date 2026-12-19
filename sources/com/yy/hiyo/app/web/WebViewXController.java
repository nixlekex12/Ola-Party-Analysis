package com.yy.hiyo.app.web;

import android.content.Context;
import android.os.Message;
import android.os.SystemClock;
import com.hiyo.grace.Grace;
import com.hiyo.grace.Request;
import com.hiyo.grace.RequestMethod;
import com.hiyo.grace.components.dispatcher.BizScenc;
import com.hiyo.grace.d0;
import com.hiyo.grace.k0;
import com.hiyo.grace.r1;
import com.hiyo.grace.s1;
import com.hiyo.netlibbase.NetLibDef;
import com.hiyo.webviewx.WebViewX;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.unifyconfig.config.WebViewXSdkConfigData;
import com.yy.appbase.unifyconfig.config.WebViewXSdkInterceptionConfigData;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.hiidostatis.api.StatisContent;
import java.io.InputStream;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class WebViewXController extends com.yy.framework.core.k {

    @NotNull
    private static final a d = null;
    private final boolean a;
    private boolean b;
    private boolean c;

    @SourceDebugExtension
    private static final class GraceHttpClient implements com.hiyo.webviewx.b.g {

        @NotNull
        private final kotlin.j a;

        public static final class a implements com.hiyo.webviewx.b.g.c {
            final /* synthetic */ s1 a;

            a(s1 r1) {
                this.a = r1;
            }

            @Override // com.hiyo.webviewx.b.g.c
            @NotNull
            public String T() {
                k0 r1 = this.a.e();     // Catch: Exception -> L8
                if (r1 != null) goto L6;
                return "";
            L6:
                return r1.g() + '/' + r1.f();
            L11:
                return "";
            }

            @Override // com.hiyo.webviewx.b.g.c
            @Nullable
            public InputStream byteStream() {
                com.hiyo.grace.common.d r0 = this.a.a();
                if (r0 != null) goto L7;
                return null;
            L7:
                return d0.a(r0);
            }

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                this.a.close();
            }

            @Override // com.hiyo.webviewx.b.g.c
            @NotNull
            public String encoding() {
                k0 r1 = this.a.e();     // Catch: Exception -> L12
                if (r1 == null) goto L15;
                com.hiyo.grace.bridge.a r2 = k0.d(r1, null, 1, null);     // Catch: Exception -> L12
                if (r2 == null) goto L16;
                String r3 = r2.a();     // Catch: Exception -> L12
                if (r3 != null) goto L11;
                return "utf-8";
            L11:
                return r3;
            L16:
                return "utf-8";
            L15:
                return "utf-8";
            L18:
                return "utf-8";
            }

            @Override // com.hiyo.webviewx.b.g.c
            @NotNull
            public String string() {
                return this.a.string();
            }
        }

        public static final class b extends Request.a<s1> {
            b() {
            }
        }

        public GraceHttpClient() {
            this.a = kotlin.k.b(WebViewXController$GraceHttpClient$grace$2.INSTANCE);
        }

        private final Grace b() {
            return (Grace) this.a.getValue();
        }

        private final RequestMethod c(String r2) {
            String r3 = r2.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(r3, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            switch(r3.hashCode()) {
                case -1335458389: goto L26;
                case -1249474914: goto L22;
                case 102230: goto L18;
                case 111375: goto L14;
                case 3198432: goto L10;
                case 106438728: goto L6;
                default: goto L30;
            };
        L6:
            if (r3.equals("patch") == false) goto L30;
            return RequestMethod.PATCH;
        L10:
            if (r3.equals("head") == false) goto L30;
            return RequestMethod.HEAD;
        L14:
            if (r3.equals("put") == false) goto L30;
            return RequestMethod.PUT;
        L18:
            if (r3.equals("get") == false) goto L30;
            return RequestMethod.GET;
        L22:
            if (r3.equals("options") == false) goto L30;
            return RequestMethod.OPTIONS;
        L26:
            if (r3.equals("delete") == false) goto L30;
            return RequestMethod.DELETE;
        L30:
            return RequestMethod.POST;
        }

        @Override // com.hiyo.webviewx.b.g
        @NotNull
        public com.hiyo.webviewx.b.g.C0521b a(@NotNull com.hiyo.webviewx.b.g.a r12) throws Exception {
            Intrinsics.checkNotNullParameter(r12, "request");
            String r0 = r12.a();
            boolean r1 = r12.b();
            long r2 = r12.f();
            String r4 = r12.e();
            Request.a<s1> r5 = new b().group(BizScenc.WEB).url(r12.g());
            RequestMethod r6 = c(r12.d());
            if (r0 != null) goto L5;
        L8:
            boolean r9 = true;
        L9:
            s1 r10 = null;
            if (r9 == false) goto L12;
            com.hiyo.grace.d r3 = null;
        L13:
            Request.a<s1> r7 = r5.method(r6, r3).enableCache(r1);
            if (r2 <= 0) goto L17;
            r7.connectTimeout(r2);
            r7.readTimeout(r2);
            r7.writeTimeout(r2);
        L17:
            if (r.g(new String[]{NetLibDef.CRONET.getNetLibName(), NetLibDef.OKHTTP.getNetLibName()}).contains(r4) == false) goto L19;
            r7.network(r4);
        L19:
            Iterator<Map.Entry<String, String>> r13 = r12.c().entrySet().iterator();
        L21:
            if (r13.hasNext() == false) goto L23;
            Map.Entry<String, String> r8 = r13.next();
            r7.header(r8.getKey(), r8.getValue());
            goto L21
        L23:
            r1 r14 = b().S(r7.build()).execute();
            if (r14 == null) goto L29;
            com.hiyo.grace.a r11 = r14.j();
            if (r11 == null) goto L29;
            Map<String, List<String>> r15 = r11.d();
            if (r15 == null) goto L29;
        L30:
            com.hiyo.webviewx.b.g.C0521b.C0522b r16 = com.hiyo.webviewx.b.g.C0521b.g;
            if (r14 == null) goto L33;
            int r17 = r14.e();
        L34:
            com.hiyo.webviewx.b.g.C0521b.a r18 = r16.a(r17);
            LinkedHashMap r19 = new LinkedHashMap();
            Iterator<Map.Entry<String, List<String>>> r20 = r15.entrySet().iterator();
        L36:
            if (r20.hasNext() == false) goto L40;
            Map.Entry<String, List<String>> r21 = r20.next();
            if ((!r21.getValue().isEmpty()) == false) goto L36;
            r19.put(r21.getKey(), r21.getValue());
            goto L36
        L40:
            LinkedHashMap r22 = new LinkedHashMap(j0.d(r19.size()));
            Iterator r23 = r19.entrySet().iterator();
        L42:
            if (r23.hasNext() == false) goto L44;
            Map.Entry r24 = (Map.Entry) r23.next();
            r22.put(r24.getKey(), (String) r.t0((List) r24.getValue()));
            goto L42
        L44:
            com.hiyo.webviewx.b.g.C0521b.a r25 = r18.c(r22).d(false);
            if (r14 == null) goto L47;
            r10 = (s1) r14.c();
        L47:
            if (r10 == null) goto L50;
            r25.a(new a(r10));
        L50:
            return r25.b();
        L33:
            r17 = -1;
        L29:
            r15 = j0.h();
            goto L30
        L12:
            r3 = com.hiyo.grace.d.a.c(null, r0);
            goto L13
        L5:
            if (r0.length() == 0) goto L8;
            r9 = false;
            goto L9
        }
    }

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    private static final class b implements com.hiyo.webviewx.b.f {
        public b() {
        }

        @Override // com.hiyo.webviewx.b.f
        public void a(@NotNull String r3, @NotNull Map<String, String> r4) {
            Intrinsics.checkNotNullParameter(r3, "act");
            Intrinsics.checkNotNullParameter(r4, "properties");
            StatisContent r1 = new StatisContent();
            r1.h("act", r3);
            Iterator<Map.Entry<String, String>> r5 = r4.entrySet().iterator();
        L4:
            if (r5.hasNext() == false) goto L6;
            Map.Entry<String, String> r6 = r5.next();
            r1.h(r6.getKey(), r6.getValue());
            goto L4
        L6:
            com.yy.yylite.commonbase.hiido.i.M(r1);
        }
    }

    private static final class c implements com.hiyo.webviewx.b.i {
        public c() {
        }

        @Override // com.hiyo.webviewx.b.i
        public void a(@NotNull String r3, @NotNull String r4, @Nullable Throwable r5) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.TAG);
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
            m.w(r3, r4, new Object[]{r5});
        }

        @Override // com.hiyo.webviewx.b.i
        public void debug(@NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        }

        @Override // com.hiyo.webviewx.b.i
        public void info(@NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            m.l(r2, r3, new Object[0]);
        }
    }

    static {
        d = new a(null);
    }

    public WebViewXController(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.a = com.yy.base.utils.g.e();
    }

    public static /* synthetic */ void tO() {
        vO();
    }

    private final synchronized boolean uO() {
        monitor-enter(this);
    L38:
        th = th;
    L39:
        monitor-exit(this);
        throw th;
    L5:
        if (this.b == false) goto L10;
        boolean r0 = this.c;     // Catch: Throwable -> L38
        monitor-exit(this);
        return r0;
    L10:
        if (this.a == false) goto L12;
        long r4 = SystemClock.elapsedRealtime();     // Catch: Throwable -> L38
    L13:
        u.r(new k(), 10000);     // Catch: Throwable -> L38
        WebViewXSdkConfigData r1 = WebViewXSdkConfigData.Companion.a();     // Catch: Throwable -> L38
        boolean r6 = d1.g("key_webviewx_enable", false);     // Catch: Throwable -> L38
        if (this.a == false) goto L16;
        r6 = d1.g("key_webviewx_dev_enable", true);     // Catch: Throwable -> L38
    L16:
        boolean r8 = d1.g("key_webviewx_interception_enable", false);     // Catch: Throwable -> L38
        if (this.a == false) goto L19;
        r8 = d1.g("key_webviewx_interception_dev_enable", true);     // Catch: Throwable -> L38
    L19:
        boolean r10 = r1.getEnableHandleRenderProcessGone();     // Catch: Throwable -> L38
        boolean r11 = r1.getEnableReuse();     // Catch: Throwable -> L38
        boolean r12 = r1.getEnableReportRenderProcessUnresponsive();     // Catch: Throwable -> L38
        WebViewXSdkInterceptionConfigData r2 = r1.getInterception();     // Catch: Throwable -> L38
        if (r2 != null) goto L22;
        r2 = new WebViewXSdkInterceptionConfigData(false, null, null, false, false, 0, null, 0, false, null, null, false, 4095, null);     // Catch: Throwable -> L38
    L22:
        boolean r13 = r2.getEnableCache();     // Catch: Throwable -> L38
        boolean r14 = r2.getEnableRefreshWebView();     // Catch: Throwable -> L38
        long r3 = r2.getRequestTimeout();     // Catch: Throwable -> L38
        String r15 = r2.getNetworkLib();     // Catch: Throwable -> L38
        int r9 = r2.getHostErrorThreshold();     // Catch: Throwable -> L38
        List<String> r7 = r2.getWhiteList();     // Catch: Throwable -> L38
        long r20 = r4;
        List<String> r5 = r2.getBlackList();     // Catch: Throwable -> L38
        boolean r16 = r2.getInjectScript();     // Catch: Throwable -> L38
        List<String> r17 = r2.getPageUrlWhiteList();     // Catch: Throwable -> L38
        List<String> r18 = r2.getPageUrlBlackList();     // Catch: Throwable -> L38
        boolean r19 = r2.getEnableCORS();     // Catch: Throwable -> L38
        if (r6 == false) goto L25;
        WebViewX.a r21 = WebViewX.k;     // Catch: Throwable -> L38
        com.hiyo.webviewx.b.C0518b r22 = com.hiyo.webviewx.b.n;     // Catch: Throwable -> L38
        Context r110 = com.yy.base.g.b;     // Catch: Throwable -> L38
        Intrinsics.checkNotNullExpressionValue(r110, "sApplicationContext");     // Catch: Throwable -> L38
        com.hiyo.webviewx.b.a r23 = r22.a(r110).g(new GraceHttpClient()).i(new c()).b(this.a).c(r13).k(r3).j(r15).h(com.hiyo.webviewx.b.h.j.a().c(r8).e(r14).f(r9).j(r7).a(r5).g(r16).i(r17).h(r18).d(r19).b());     // Catch: Throwable -> L38
        boolean r27 = r19;
        r11 = r11;
        com.hiyo.webviewx.b.a r24 = r23.l(com.hiyo.webviewx.b.j.d.a().b(r11).c(d1.l("webviewreusetime", 15)).a()).f(new b());     // Catch: Throwable -> L38
        boolean r25 = r10;
        boolean r111 = r12;
        r21.e(r24.d(r25).e(r111).a());     // Catch: Throwable -> L38
    L26:
        StringBuilder r112 = new StringBuilder();     // Catch: Throwable -> L38
        r112.append("initialize: cost = ");     // Catch: Throwable -> L38
        long r113 = 0;
        if (r20 <= 0) goto L41;
        r113 = SystemClock.elapsedRealtime() - r20;
    L41:
        r112.append(r113);     // Catch: Throwable -> L36
        r112.append("ms, enableWebViewX = ");     // Catch: Throwable -> L36
        boolean r26 = r6;
        r112.append(r26);     // Catch: Throwable -> L36
        r112.append(", enableInterception = ");     // Catch: Throwable -> L36
        r112.append(r8);     // Catch: Throwable -> L36
        r112.append(", enableHandleRenderProcessGone = ");     // Catch: Throwable -> L36
        r112.append(r25);     // Catch: Throwable -> L36
        r112.append(", enableReportRenderProcessUnresponsive = ");     // Catch: Throwable -> L36
        r112.append(r111);     // Catch: Throwable -> L36
        r112.append(", enableReuse = ");     // Catch: Throwable -> L36
        r112.append(r11);     // Catch: Throwable -> L36
        r112.append(", whileList = ");     // Catch: Throwable -> L36
        r112.append(r7);     // Catch: Throwable -> L36
        r112.append(", blockList = ");     // Catch: Throwable -> L36
        r112.append(r5);     // Catch: Throwable -> L36
        r112.append(", enableCache = ");     // Catch: Throwable -> L36
        r112.append(r13);     // Catch: Throwable -> L36
        r112.append(", enableRefreshWebView = ");     // Catch: Throwable -> L36
        r112.append(r14);     // Catch: Throwable -> L36
        r112.append(", requestTimeout = ");     // Catch: Throwable -> L36
        r112.append(r3);     // Catch: Throwable -> L36
        r112.append(", networkLib = ");     // Catch: Throwable -> L36
        r112.append(r15);     // Catch: Throwable -> L36
        r112.append(", hostErrorThreshold = ");     // Catch: Throwable -> L36
        r112.append(r9);     // Catch: Throwable -> L36
        r112.append(", injectScript = ");     // Catch: Throwable -> L36
        r112.append(r16);     // Catch: Throwable -> L36
        r112.append(", pageUrlWhiteList = ");     // Catch: Throwable -> L36
        r112.append(r17);     // Catch: Throwable -> L36
        r112.append(", pageUrlBlackList = ");     // Catch: Throwable -> L36
        r112.append(r18);     // Catch: Throwable -> L36
        r112.append(", enableCORS = ");     // Catch: Throwable -> L36
        r112.append(r27);     // Catch: Throwable -> L36
        m.l("WebViewXManager", r112.toString(), new Object[0]);     // Catch: Throwable -> L36
        this.c = r26;     // Catch: Throwable -> L38
        this.b = true;     // Catch: Throwable -> L38
        monitor-exit(this);
        return r26;
    L36:
        th = th;
        goto L39
    L25:
        r27 = r19;
        r111 = r12;
        r25 = r10;
        goto L26
    L12:
        r4 = 0;
        goto L13
    }

    private static final void vO() {
        boolean r0 = com.yy.appbase.abtest.newab.d.z0.matchB();
        boolean r1 = com.yy.appbase.abtest.newab.d.y0.matchB();
        m.l("WebViewXManager", "checkAB config: enable = " + r0 + ", enableInterception = " + r1, new Object[0]);
        d1.u("key_webviewx_enable", r0);
        d1.u("key_webviewx_interception_enable", r1);
    }

    @Override // com.yy.framework.core.b
    @NotNull
    public Object handleMessageSync(@Nullable Message r4) {
        boolean r0 = false;
        if (r4 != null) goto L5;
    L7:
        if (r0 == true) goto L9;
        Object r5 = super.handleMessageSync(r4);
        Intrinsics.checkNotNullExpressionValue(r5, "super.handleMessageSync(msg)");
        return r5;
    L9:
        return Boolean.valueOf(uO());
    L5:
        if (r4.what != com.yy.framework.core.d.MSG_WEB_WEBVIEWX_INIT) goto L7;
        r0 = true;
        goto L7
    }
}
