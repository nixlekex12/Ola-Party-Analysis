package com.yy.appbase.http.dns;

import com.hago.kmmbase.KsJsonUtils;
import com.hiyo.grace.c0;
import com.hiyo.grace.dns.HTTPHostResolver;
import com.hiyo.grace.dns.i;
import com.hiyo.grace.dns.o;
import com.hiyo.grace.w1;
import com.inmobi.commons.core.configs.AdConfig;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.metric.StatReporter;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.d1;
import com.yy.framework.core.e;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.yylite.commonbase.hiido.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import kotlinx.serialization.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class HTTPDnsUtils implements o, t {

    @NotNull
    public static final HTTPDnsUtils INSTANCE = null;

    @NotNull
    private static final j mConfigData$delegate = null;

    @NotNull
    private static final j mHostResolver$delegate = null;

    @Nullable
    private static volatile String mLastConfigString;

    @Nullable
    private static volatile String mLastCountryRegion;

    @Nullable
    private static volatile String mLastPreResolveString;

    @NotNull
    private static final j mLogger$delegate = null;

    @NotNull
    private static final j mPoolExecutor$delegate = null;

    @NotNull
    private static final j mQueueExecutor$delegate = null;

    @NotNull
    private static final j mStatListener$delegate = null;

    static {
        HTTPDnsUtils r0 = new HTTPDnsUtils();
        INSTANCE = r0;
        mHostResolver$delegate = k.b(HTTPDnsUtils$mHostResolver$2.INSTANCE);
        mConfigData$delegate = k.b(HTTPDnsUtils$mConfigData$2.INSTANCE);
        z.i().p(e.e, r0);
        com.yy.weight.extensions.a.C2724a r1 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new HTTPDnsUtils$special$$inlined$postWork$default$1(), 0, r1.a());
        mLogger$delegate = k.b(HTTPDnsUtils$mLogger$2.INSTANCE);
        mStatListener$delegate = k.b(HTTPDnsUtils$mStatListener$2.INSTANCE);
        mPoolExecutor$delegate = k.b(HTTPDnsUtils$mPoolExecutor$2.INSTANCE);
        mQueueExecutor$delegate = k.b(HTTPDnsUtils$mQueueExecutor$2.INSTANCE);
    }

    private HTTPDnsUtils() {
    }

    public static /* synthetic */ void a() {
        onAccountUpdate$lambda$3();
    }

    public static final /* synthetic */ String access$getMLastPreResolveString$p() {
        return mLastPreResolveString;
    }

    public static final /* synthetic */ void access$updatePreResolveHostToResolver(HTTPDnsUtils r0, String r1, HTTPHostResolver r2) {
        r0.updatePreResolveHostToResolver(r1, r2);
    }

    public static final /* synthetic */ void access$updateResolver(HTTPDnsUtils r0) {
        r0.updateResolver();
    }

    public static /* synthetic */ void b() {
        notify$lambda$1();
    }

    public static /* synthetic */ void c(String r0) {
        setPreResolveHostConfig$lambda$4(r0);
    }

    private final com.hiyo.grace.dns.e getMConfigData() {
        return (com.hiyo.grace.dns.e) mConfigData$delegate.getValue();
    }

    private final HTTPHostResolver getMHostResolver() {
        return (HTTPHostResolver) mHostResolver$delegate.getValue();
    }

    private final HTTPDnsUtils$mLogger$2.AnonymousClass1 getMLogger() {
        return (HTTPDnsUtils$mLogger$2.AnonymousClass1) mLogger$delegate.getValue();
    }

    private final HTTPDnsUtils$mPoolExecutor$2.AnonymousClass1 getMPoolExecutor() {
        return (HTTPDnsUtils$mPoolExecutor$2.AnonymousClass1) mPoolExecutor$delegate.getValue();
    }

    private final HTTPDnsUtils$mQueueExecutor$2.AnonymousClass1 getMQueueExecutor() {
        return (HTTPDnsUtils$mQueueExecutor$2.AnonymousClass1) mQueueExecutor$delegate.getValue();
    }

    private final HTTPDnsUtils$mStatListener$2.AnonymousClass1 getMStatListener() {
        return (HTTPDnsUtils$mStatListener$2.AnonymousClass1) mStatListener$delegate.getValue();
    }

    private static final void notify$lambda$1() {
        INSTANCE.getMHostResolver().h(!g.t);
    }

    private static final void onAccountUpdate$lambda$3() {
        INSTANCE.updateResolver();
    }

    private final void parseConfigData(String r18) {
        if (r18 != null) goto L5;
    L8:
        boolean r5 = true;
    L9:
        if (r5 == true) goto L72;
        com.hiyo.grace.dns.e r6 = getDnsConfig();     // Catch: Exception -> L58
        JSONObject r7 = com.yy.base.utils.json.a.f(r18);     // Catch: Exception -> L58
        UriProvider.X1(r7.optBoolean("global_enable", true), r7.optString("global_domain"), r7.optString("global_domain_backup"));     // Catch: Exception -> L58
        if (r7.optInt("gslb_enable", 1) != 1) goto L13;
        boolean r8 = true;
    L14:
        r6.k(r8);     // Catch: Exception -> L58
        d1.u("usesmartdns", r6.c());     // Catch: Exception -> L58
        if (r7.optInt("use_https", 1) != 1) goto L17;
        boolean r9 = true;
    L18:
        r6.o(r9);     // Catch: Exception -> L58
        d1.u("glsb_https", r6.g());     // Catch: Exception -> L58
        if (r7.optInt("force_refresh", 0) != 1) goto L21;
        boolean r10 = true;
    L22:
        r6.j(r10);     // Catch: Exception -> L58
        d1.u("gslb_force_refresh", r6.b());     // Catch: Exception -> L58
        d1.u("gslb_dns_query_v4", r7.optBoolean("gslb_v4", true));     // Catch: Exception -> L58
        Iterator<String> r11 = r7.keys();     // Catch: Exception -> L58
        HashMap r12 = new HashMap();     // Catch: Exception -> L58
        r12.putAll(DnsHardCodeUtils.INSTANCE.getDefaultMap());     // Catch: Exception -> L58
    L23:
        String r13 = null;
        if (r11.hasNext() == false) goto L48;
        String r14 = r11.next();     // Catch: Exception -> L58
        JSONArray r15 = r7.optJSONArray(r14);     // Catch: Exception -> L58
        if (r15 == null) goto L40;
        ArrayList r16 = new ArrayList();     // Catch: Exception -> L58
        int r17 = r15.length();     // Catch: Exception -> L58
        int r19 = 0;
    L29:
        if (r19 >= r17) goto L39;
        String r4 = r15.optString(r19);     // Catch: Exception -> L58
        if (r4 == null) goto L38;
        if (r4.length() <= 0) goto L35;
        boolean r110 = true;
    L36:
        if (r110 == false) goto L38;
        r16.add(r4);     // Catch: Exception -> L58
        goto L38
    L35:
        r110 = false;
    L38:
        r19 = r19 + 1;     // Catch: Exception -> L58
        goto L29
    L39:
        Intrinsics.checkNotNullExpressionValue(r14, "host");     // Catch: Exception -> L58
        r12.put(r14, new com.hiyo.grace.dns.g(r16, false, 2, null));     // Catch: Exception -> L58
    L40:
        JSONObject r20 = r7.optJSONObject(r14);     // Catch: Exception -> L58
        if (r20 == null) goto L23;
        if (r20.has("ips") == false) goto L23;
        if (r20.has("local_ban") == false) goto L23;
        Intrinsics.checkNotNullExpressionValue(r14, "host");     // Catch: Exception -> L58
        KsJsonUtils r111 = KsJsonUtils.a;     // Catch: Exception -> L58
        String r21 = r20.toString();     // Catch: Exception -> L58
        Intrinsics.checkNotNullExpressionValue(r21, "optionJson.toString()");     // Catch: Exception -> L58
        kotlinx.serialization.json.a r112 = r111.a();     // Catch: Exception -> L58
        r12.put(r14, r112.d(h.b(r112.a(), kotlin.jvm.internal.z.m(com.hiyo.grace.dns.g.class)), r21));     // Catch: Exception -> L58
        goto L23
    L48:
        r6.l(r12);     // Catch: Exception -> L58
        r6.i(r7.optInt("dns_timeout", AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL));     // Catch: Exception -> L58
        d1.w("host_dns_timeout", r6.a());     // Catch: Exception -> L58
        r6.n(r7.optInt("dns_query_timeout", AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL));     // Catch: Exception -> L58
        d1.w("query_dns_timeout", r6.f());     // Catch: Exception -> L58
        JSONObject r22 = r7.optJSONObject("dns_quality_config");     // Catch: Exception -> L58
        if (r22 == null) goto L51;
        r13 = r22.toString();     // Catch: Exception -> L58
    L51:
        d1.y("host_dns_quality_option", r13);     // Catch: Exception -> L58
        com.hiyo.grace.dns.j r23 = (com.hiyo.grace.dns.j) com.yy.base.utils.json.a.b(r13, com.hiyo.grace.dns.j.class);     // Catch: Exception -> L58
        if (r23 != null) goto L54;
        r23 = new com.hiyo.grace.dns.j();     // Catch: Exception -> L58
    L54:
        r6.m(r23);     // Catch: Exception -> L58
        r6.p(r7.optBoolean("dns_thread_proxy_enable", false));     // Catch: Exception -> L58
        d1.u("gslb_thread_proxy_enable", r6.h());     // Catch: Exception -> L58
        m.l("HagoDns", "dns config update: " + r6, new Object[0]);     // Catch: Exception -> L58
        if (g.f == false) goto L73;
        d1.u("gslb_region_use_test", r7.optBoolean("gslb_region_test"));     // Catch: Exception -> L58
        d1.y("gslb_test_country", r7.optString("gslb_test_country"));     // Catch: Exception -> L58
        d1.y("gslb_test_region", r7.optString("gslb_test_region"));     // Catch: Exception -> L58
        return;
    L73:
        return;
    L21:
        r10 = false;
        goto L22
    L17:
        r9 = false;
        goto L18
    L13:
        r8 = false;
    L58:
        e = move-exception;
        m.c("HagoDns", "parseConfigData error", e, new Object[0]);
        return;
    L72:
        return;
    L5:
        if (r18.length() == 0) goto L8;
        r5 = false;
        goto L9
    }

    private static final void setPreResolveHostConfig$lambda$4(String r3) {
        com.yy.base.utils.filestorage.b.l().D(true, r3, "pre_host_json_config");
    }

    private final void updatePreResolveHostToResolver(final String r4, final HTTPHostResolver r5) {
        if (u.O() == false) goto L20;
        u.S(new HTTPDnsUtils$updatePreResolveHostToResolver$$inlined$onWork$1(r4, r5));
        return;
    L20:
        List r1 = r.m();     // Catch: Exception -> L17
        if (r4 != null) goto L9;
    L12:
        boolean r2 = true;
    L13:
        if (r2 == true) goto L15;
        Object r6 = com.yy.base.utils.json.a.j(r4, List.class);     // Catch: Exception -> L17
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");     // Catch: Exception -> L17
        r1 = (List) r6;     // Catch: Exception -> L17
    L15:
        ArrayList r7 = new ArrayList(UriProvider.C0());     // Catch: Exception -> L17
        r7.addAll(r1);     // Catch: Exception -> L17
        r5.x(r7);     // Catch: Exception -> L17
        return;
    L9:
        if (r4.length() == 0) goto L12;
        r2 = false;
    L17:
        e = move-exception;
        m.c("HagoDns", "updatePreResolveHostToInterceptor error", e, new Object[0]);
    }

    private final void updateResolver() {
        boolean r0 = d1.g("gslb_dns_query_v4", true);
        String r2 = com.yy.appbase.account.b.v();
        if (r2 != null) goto L5;
    L8:
        boolean r4 = true;
    L9:
        if (r4 == false) goto L11;
        r2 = SystemUtils.d();
    L11:
        String r5 = com.yy.appbase.account.b.w();
        if (g.f == true) goto L14;
    L16:
        String r6 = l.a();
        m.l("HagoDns", "update host resolver, useV4: " + r0 + ", country: " + r2 + ", region: " + r5 + ", deviceId: " + r6, new Object[0]);
        HTTPHostResolver r7 = HTTPHostResolver.a;
        r7.w(r0);
        com.hiyo.grace.dns.bridge.b r1 = new com.hiyo.grace.dns.bridge.b();
        r1.g("a1175f2e-7802-49ca-95c3-f6a1244364c4");
        r1.h(r2);
        r1.k(r5);
        r1.i(r6);
        r1.j(g.f);
        r7.r(r1, this);
        if (r5 == null) goto L21;
        r2 = r5;
    L21:
        if (mLastCountryRegion != null) goto L23;
    L27:
        mLastCountryRegion = r2;
        return;
    L23:
        if (Intrinsics.c(mLastCountryRegion, r2) == true) goto L27;
        if (UriProvider.b2() == false) goto L27;
        String r3 = UriProvider.n();
        String r8 = UriProvider.o();
        m.l("HagoDns", "update resolver countryRegion changed, clear connection of " + r3 + " and " + r8, new Object[0]);
        Intrinsics.checkNotNullExpressionValue(r3, "apiHost");
        Intrinsics.checkNotNullExpressionValue(r8, "apiHostBackup");
        r7.i(new String[]{r3, r8});
        com.yy.base.okhttp.g.r().j(null, new String[]{r3, r8});
        goto L27
    L14:
        if (d1.g("gslb_region_use_test", false) == false) goto L16;
        r2 = d1.o("gslb_test_country");
        r5 = d1.o("gslb_test_region");
        goto L16
    L5:
        if (r2.length() == 0) goto L8;
        r4 = false;
        goto L9
    }

    @Override // com.hiyo.grace.dns.o
    @Nullable
    public Object appContext() {
        return g.b;
    }

    @NotNull
    public final String getAccountID() {
        return "a1175f2e-7802-49ca-95c3-f6a1244364c4";
    }

    @NotNull
    public final HTTPHostResolver getDns() {
        return getMHostResolver();
    }

    @Override // com.hiyo.grace.dns.o
    @NotNull
    public com.hiyo.grace.dns.e getDnsConfig() {
        return getMConfigData();
    }

    @Override // com.hiyo.grace.dns.o
    @Nullable
    public w1 getStatListener() {
        return getMStatListener();
    }

    @Override // com.hiyo.grace.dns.o
    public boolean ignoreForGSLB(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "host");
        return !UriProvider.D1(r2);
    }

    @Override // com.hiyo.grace.dns.o
    public boolean isDebuggable() {
        return o.a.a(this);
    }

    public final boolean isSmartResolveEnable() {
        return getDnsConfig().c();
    }

    @Override // com.hiyo.grace.dns.o
    @NotNull
    public com.hago.kmmbase.g logger() {
        return getMLogger();
    }

    @NotNull
    public final List<String> lookupAsString(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "host");
        i r3 = getMHostResolver().u(r2);
        if (r3 == null) goto L7;
        List<String> r4 = r3.d();
        if (r4 == null) goto L7;
        return r4;
    L7:
        return r.m();
    }

    @Nullable
    public final i lookupResult(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "host");
        return getMHostResolver().u(r2);
    }

    @Nullable
    public c0 main() {
        return o.a.b(this);
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r3) {
        boolean r0 = false;
        if (r3 != null) goto L5;
    L7:
        if (r0 == false) goto L10;
        u.q(new a());
        return;
    L10:
        return;
    L5:
        if (r3.a != e.e) goto L7;
        r0 = true;
        goto L7
    }

    public final void onAccountUpdate() {
        m.l("HagoDns", "onAccountUpdate", new Object[0]);
        u.q(new c());
    }

    @Override // com.hiyo.grace.dns.o
    public void onResultReport(@NotNull i r15) {
        Intrinsics.checkNotNullParameter(r15, "result");
        com.yy.base.metric.j r0 = com.yy.base.metric.j.g.e();
        r0.p(r15.a());
        r0.q("dns_result");
        if (r15.f() == false) goto L20;
        int r1 = r15.b();
        if (r1 != 0) goto L7;
        String r2 = "0";
    L21:
        r0.n(r2);
        LinkedHashMap r3 = new LinkedHashMap();
        r3.put("uid", String.valueOf(com.yy.appbase.account.b.n()));
        r3.put("host", r15.c());
        String r4 = r15.e();
        String r5 = "";
        if (r4 != null) goto L24;
        r4 = "";
    L24:
        r3.put("reason", r4);
        List<String> r6 = r15.d();
        if (r6 == null) goto L30;
        String r7 = r.r0(r6, ",", null, null, 0, null, null, 62, null);
        if (r7 == null) goto L30;
        r5 = r7;
    L30:
        r3.put("ips", r5);
        r0.o(r3);
        StatReporter.i(r0);
        if (com.yy.base.utils.g.e() == true) goto L33;
        return;
    L33:
        if (r0.k() <= 16000) goto L38;
        m.d("HagoDns", "onDnsResult too long: " + r15, new Object[0]);
        throw new RuntimeException("get dns result too long!!!");
    L38:
        return;
    L7:
        if (r1 != 1) goto L9;
        r2 = "1";
        goto L21
    L9:
        if (r1 != 2) goto L11;
        r2 = "2";
        goto L21
    L11:
        if (r1 != 3) goto L13;
        r2 = "3";
        goto L21
    L13:
        if (r1 == 4) goto L15;
        r2 = "-2";
        goto L21
    L15:
        r2 = "4";
        goto L21
    L20:
        r2 = "-1";
        goto L21
    }

    @Override // com.hiyo.grace.dns.o
    @Nullable
    public c0 pool() {
        if (getDnsConfig().h() == true) goto L7;
        return null;
    L7:
        return getMPoolExecutor();
    }

    @Override // com.hiyo.grace.dns.o
    @Nullable
    public c0 queue() {
        if (getDnsConfig().h() == true) goto L7;
        return null;
    L7:
        return getMQueueExecutor();
    }

    public final synchronized void setDnsConfig(@Nullable String r2) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (Intrinsics.c(mLastConfigString, r2) == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        mLastConfigString = r2;     // Catch: Throwable -> L10
        parseConfigData(r2);     // Catch: Throwable -> L10
        monitor-exit(this);
    }

    public final synchronized void setPreResolveHostConfig(@Nullable final String r3) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (Intrinsics.c(mLastPreResolveString, r3) == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        mLastPreResolveString = r3;     // Catch: Throwable -> L10
        u.A().execute(new b(r3));     // Catch: Throwable -> L10
        updatePreResolveHostToResolver(r3, getMHostResolver());     // Catch: Throwable -> L10
        monitor-exit(this);
    }

    public final void setPreResolveHostList(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "hostList");
        getMHostResolver().x(r2);
    }
}
