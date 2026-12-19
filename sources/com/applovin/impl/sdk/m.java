package com.applovin.impl.sdk;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.SystemClock;
import android.util.Base64;
import com.applovin.impl.aa;
import com.applovin.impl.b4;
import com.applovin.impl.ba;
import com.applovin.impl.bc;
import com.applovin.impl.kn;
import com.applovin.impl.oj;
import com.applovin.impl.qi;
import com.applovin.impl.qj;
import com.applovin.impl.sdk.array.ArrayService;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sm;
import com.applovin.impl.th;
import com.applovin.impl.tr;
import com.applovin.impl.xp;
import com.applovin.impl.y3;
import com.applovin.impl.zp;
import com.applovin.sdk.AppLovinBidTokenCollectionListener;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class m {
    private final k a;
    private final Context b;
    private final n c;
    private final Map d;
    private final Object e;
    private final Map f;
    private final Object g;

    protected m(k r2) {
        this.e = new Object();
        this.g = new Object();
        this.a = r2;
        this.b = k.k();
        this.c = r2.z();
        this.d = g();
        this.f = f();
    }

    public static /* synthetic */ void a(m r0, AppLovinBidTokenCollectionListener r1) {
        r0.b(r1);
    }

    private void a(Map r4) {
        if (((Boolean) this.a.a(oj.k4)).booleanValue() == false) goto L8;
        if (zp.d(this.a) == false) goto L8;
        tr.a(this.a);
    L8:
        if (((Boolean) this.a.a(oj.x4)).booleanValue() == false) goto L11;
        tr.b(this.a);
    L11:
        if (((Boolean) this.a.a(oj.c4)).booleanValue() == false) goto L16;
        if (r4.containsKey("af") == true) goto L16;
        CollectionUtils.putLongIfValid("af", Long.valueOf(this.c.e()), r4);
    L16:
        if (((Boolean) this.a.a(oj.d4)).booleanValue() == false) goto L21;
        if (r4.containsKey("font") == true) goto L21;
        CollectionUtils.putFloatIfValid("font", Float.valueOf(this.c.n()), r4);
    L21:
        if (((Boolean) this.a.a(oj.j4)).booleanValue() == false) goto L26;
        if (r4.containsKey("sua") == true) goto L26;
        CollectionUtils.putStringIfValid("sua", System.getProperty("http.agent"), r4);
    L26:
        if (((Boolean) this.a.a(oj.f4)).booleanValue() == false) goto L31;
        if (r4.containsKey("network_restricted") == true) goto L31;
        CollectionUtils.putBooleanIfValid("network_restricted", Boolean.valueOf(this.c.F()), r4);
    L31:
        if (((Boolean) this.a.a(oj.n4)).booleanValue() == false) goto L34;
        CollectionUtils.putBooleanIfValid("is_pc", Boolean.valueOf(this.c.C()), r4);
    L34:
        if (((Boolean) this.a.a(oj.z4)).booleanValue() == false) goto L37;
        CollectionUtils.putStringIfValid("oglv", this.c.s(), r4);
        return;
    }

    private /* synthetic */ void b(AppLovinBidTokenCollectionListener r6) {
        String r1 = h();     // Catch: Throwable -> L15
        if (StringUtils.isValidString(r1) == false) goto L10;
        this.a.L();
        if (t.a() == false) goto L9;
        this.a.L().a("DataCollectorV2", "Successfully retrieved bid token");
    L9:
        bc.a(r6, r1);
        return;
    L10:
        this.a.L();
        if (t.a() == false) goto L13;
        this.a.L().b("DataCollectorV2", "Empty bid token");
    L13:
        bc.b(r6, "Empty bid token");
        return;
    L15:
        th = move-exception;
        this.a.L();
        if (t.a() == false) goto L19;
        this.a.L().a("DataCollectorV2", "Failed to collect bid token", th);
    L19:
        this.a.B().a("DataCollectorV2", "collectBidToken", th);
        bc.b(r6, "Failed to collect bid token");
    }

    private Map e() {
        if (this.a.g0().isLocationCollectionEnabled() == true) goto L6;
        return null;
    L6:
        if (((Boolean) this.a.a(oj.I4)).booleanValue() == true) goto L8;
        return null;
    L8:
        HashMap r0 = new HashMap(4);
        s r1 = this.a.K();
        boolean r2 = r1.e();
        CollectionUtils.putBooleanIfValid("loc_services_enabled", Boolean.valueOf(r2), r0);
        if (r2 == true) goto L11;
        return r0;
    L11:
        CollectionUtils.putBooleanIfValid("loc_auth", Boolean.valueOf(r1.c()), r0);
        if (this.a.K().d() == true) goto L14;
        return r0;
    L14:
        double r3 = r1.a();
        k r4 = this.a;
        oj r5 = oj.K4;
        CollectionUtils.putStringIfValid("loc_lat", zp.a(r3, ((Integer) r4.a(r5)).intValue()), r0);
        CollectionUtils.putStringIfValid("loc_long", zp.a(r1.b(), ((Integer) this.a.a(r5)).intValue()), r0);
        return r0;
    }

    private Map f() {
        HashMap r0 = new HashMap(22);
        CollectionUtils.putStringIfValid("app_name", this.c.g().e(), r0);
        CollectionUtils.putStringIfValid("app_version", this.c.g().h(), r0);
        CollectionUtils.putStringIfValid("package_name", this.c.g().f(), r0);
        CollectionUtils.putStringIfValid("vz", this.c.g().j(), r0);
        CollectionUtils.putStringIfValid("installer_name", this.c.g().d(), r0);
        CollectionUtils.putIntegerIfValid("app_version_code", Integer.valueOf(this.c.g().i()), r0);
        CollectionUtils.putIntegerIfValid("target_sdk", Integer.valueOf(this.c.g().g()), r0);
        CollectionUtils.putLongIfValid("first_install_v3_ms", this.c.g().a(), r0);
        CollectionUtils.putLongIfValid("ia", Long.valueOf(this.c.g().b()), r0);
        CollectionUtils.putLongIfValid("ia_v2", this.c.g().c(), r0);
        CollectionUtils.putStringIfValid("tg", xp.a(this.a), r0);
        CollectionUtils.putStringIfValid(HianalyticsBaseData.SDK_VERSION, AppLovinSdk.VERSION, r0);
        CollectionUtils.putStringIfValid("omid_sdk_version", this.a.Y().c(), r0);
        CollectionUtils.putStringIfValid("ad_review_sdk_version", com.applovin.impl.v.b(), r0);
        CollectionUtils.putStringIfValid("api_did", (String) this.a.a(oj.g), r0);
        CollectionUtils.putBooleanIfValid("debug", Boolean.valueOf(zp.c(this.a)), r0);
        CollectionUtils.putBooleanIfValid("j8", Boolean.valueOf(k.B0()), r0);
        CollectionUtils.putIntegerIfValid("epv", Integer.valueOf(zp.f()), r0);
        CollectionUtils.putLongIfValid("alts_ms", Long.valueOf(k.j()), r0);
        CollectionUtils.putBooleanIfValid("ps_tpg", Boolean.valueOf(th.d(this.b)), r0);
        CollectionUtils.putBooleanIfValid("ps_apg", Boolean.valueOf(th.b(this.b)), r0);
        CollectionUtils.putBooleanIfValid("ps_capg", Boolean.valueOf(th.c(this.b)), r0);
        CollectionUtils.putBooleanIfValid("ps_aipg", Boolean.valueOf(th.a(this.b)), r0);
        return r0;
    }

    private Map g() {
        HashMap r2 = new HashMap(36);
        CollectionUtils.putStringIfValid("kb", this.c.p(), r2);
        CollectionUtils.putBooleanIfValid("gy", Boolean.valueOf(this.c.E()), r2);
        CollectionUtils.putDoubleIfValid("tz_offset", Double.valueOf(this.c.z()), r2);
        CollectionUtils.putLongIfValid("tm", Long.valueOf(this.c.q().c()), r2);
        CollectionUtils.putLongIfValid("tds", Long.valueOf(this.c.A()), r2);
        CollectionUtils.putStringIfValid("country_code", this.c.y().b(), r2);
        CollectionUtils.putStringIfValid("carrier", this.c.y().a(), r2);
        CollectionUtils.putStringIfValid("mcc", this.c.y().d(), r2);
        CollectionUtils.putStringIfValid("mnc", this.c.y().e(), r2);
        CollectionUtils.putIntegerIfValid("adnsd", Integer.valueOf(this.c.m().b()), r2);
        CollectionUtils.putIntegerIfValid("dx", Integer.valueOf(this.c.m().c()), r2);
        CollectionUtils.putIntegerIfValid("dy", Integer.valueOf(this.c.m().d()), r2);
        CollectionUtils.putFloatIfValid("adns", Float.valueOf(this.c.m().a()), r2);
        CollectionUtils.putFloatIfValid("xdpi", Float.valueOf(this.c.m().g()), r2);
        CollectionUtils.putFloatIfValid("ydpi", Float.valueOf(this.c.m().h()), r2);
        CollectionUtils.putDoubleIfValid("screen_size_in", Double.valueOf(this.c.m().f()), r2);
        CollectionUtils.putBooleanIfValid("hdr", this.c.m().e(), r2);
        CollectionUtils.putStringIfValid("orientation_lock", this.c.t(), r2);
        CollectionUtils.putIntegerIfValid("api_level", Integer.valueOf(Build.VERSION.SDK_INT), r2);
        CollectionUtils.putStringIfValid("brand", Build.MANUFACTURER, r2);
        CollectionUtils.putStringIfValid("brand_name", Build.BRAND, r2);
        CollectionUtils.putStringIfValid("hardware", Build.HARDWARE, r2);
        CollectionUtils.putStringIfValid("locale", Locale.getDefault().toString(), r2);
        CollectionUtils.putStringIfValid("model", Build.MODEL, r2);
        CollectionUtils.putStringIfValid("os", Build.VERSION.RELEASE, r2);
        CollectionUtils.putStringIfValid("revision", Build.DEVICE, r2);
        if (AppLovinSdkUtils.isFireOS(this.b) == false) goto L5;
        String r3 = "fireos";
    L6:
        CollectionUtils.putStringIfValid("platform", r3, r2);
        CollectionUtils.putBooleanIfValid("sim", Boolean.valueOf(AppLovinSdkUtils.isEmulator()), r2);
        CollectionUtils.putBooleanIfValid("aida", Boolean.valueOf(com.applovin.impl.l0.a()), r2);
        CollectionUtils.putBooleanIfValid("is_tablet", Boolean.valueOf(AppLovinSdkUtils.isTablet(this.b)), r2);
        CollectionUtils.putBooleanIfValid("tv", Boolean.valueOf(AppLovinSdkUtils.isTv(this.b)), r2);
        CollectionUtils.putLongIfValid("bt_ms", Long.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime()), r2);
        CollectionUtils.putLongIfValid("tbalsi_ms", Long.valueOf(this.a.J() - k.j()), r2);
        CollectionUtils.putIntegerIfValid("pc", Integer.valueOf(Runtime.getRuntime().availableProcessors()), r2);
        CollectionUtils.putJsonArrayIfValid("supported_abis", this.c.x(), r2);
        CollectionUtils.putBooleanIfValid("psase", Boolean.valueOf(th.e(this.b)), r2);
        CollectionUtils.putStringIfValid("process_name", zp.b(this.b), r2);
        CollectionUtils.putBooleanIfValid("is_main_process", zp.g(this.b), r2);
        PackageInfo r4 = this.b.getPackageManager().getPackageInfo("com.android.vending", 0);     // Catch: Throwable -> L9
        CollectionUtils.putStringIfValid("ps_version", r4.versionName, r2);     // Catch: Throwable -> L9
        CollectionUtils.putIntegerIfValid("ps_version_code", Integer.valueOf(r4.versionCode), r2);     // Catch: Throwable -> L9
    L10:
        a(r2);
        return r2;
    L9:
        CollectionUtils.putStringIfValid("ps_version", "", r2);
        CollectionUtils.putIntegerIfValid("ps_version_code", -1, r2);
        goto L10
    L5:
        r3 = "android";
        goto L6
    }

    private Map i() {
        return zp.a(a(null, true, false));
    }

    public Map a() {
        HashMap r0 = new HashMap(5);
        CollectionUtils.putStringIfValid("sc", (String) this.a.a(oj.q), r0);
        CollectionUtils.putStringIfValid("sc2", (String) this.a.a(oj.r), r0);
        CollectionUtils.putStringIfValid("sc3", (String) this.a.a(oj.s), r0);
        CollectionUtils.putStringIfValid("server_installed_at", (String) this.a.a(oj.t), r0);
        CollectionUtils.putStringIfValid("persisted_data", (String) this.a.a(qj.H), r0);
        return r0;
    }

    public Map a(Map r8, boolean r9, boolean r10) {
        Map r11 = a(r9);
        Map r0 = b();
        Map r1 = c();
        Map r2 = e();
        Map r3 = this.a.k0();
        Map r4 = a();
        if (r10 == false) goto L13;
        HashMap r5 = new HashMap(r4.size() + 19);
        r5.put("device_info", r11);
        r5.put("app_info", r0);
        if (r1 == null) goto L7;
        r5.put("connection_info", r1);
    L7:
        if (r8 == null) goto L9;
        r5.put("ad_info", r8);
    L9:
        if (r2 == null) goto L11;
        r5.put("location_info", r2);
    L11:
        if (r3 == null) goto L35;
        r5.put("targeting_data", r3);
    L35:
        r5.putAll(r4);
        r5.put("accept", "custom_size,launch_app,video");
        r5.put("format", "json");
        CollectionUtils.putStringIfValid("mediation_provider", this.a.Q(), r5);
        CollectionUtils.putStringIfValid("mediation_provider_v2", this.a.A(), r5);
        CollectionUtils.putStringIfValid("plugin_version", (String) this.a.a(oj.U3), r5);
        CollectionUtils.putLongIfValid("tssf_ms", Long.valueOf(this.a.o0()), r5);
        CollectionUtils.putStringIfValid("rid", UUID.randomUUID().toString(), r5);
        if (((Boolean) this.a.a(oj.j5)).booleanValue() == true) goto L39;
        CollectionUtils.putStringIfValid("sdk_key", this.a.d0(), r5);
    L39:
        if (((Boolean) this.a.a(oj.L4)).booleanValue() == false) goto L41;
        ba r12 = this.a.F();
        CollectionUtils.putLongIfValid("li", Long.valueOf(r12.b(aa.e)), r5);
        CollectionUtils.putLongIfValid("si", Long.valueOf(r12.b(aa.h)), r5);
        CollectionUtils.putLongIfValid("mad", Long.valueOf(r12.b(aa.f)), r5);
        CollectionUtils.putLongIfValid("msad", Long.valueOf(r12.b(aa.i)), r5);
        CollectionUtils.putLongIfValid("pf", Long.valueOf(r12.b(aa.m)), r5);
        CollectionUtils.putLongIfValid("mpf", Long.valueOf(r12.b(aa.t)), r5);
        CollectionUtils.putLongIfValid("gpf", Long.valueOf(r12.b(aa.n)), r5);
        CollectionUtils.putLongIfValid("asoac", Long.valueOf(r12.b(aa.r)), r5);
    L41:
        return r5;
    L13:
        int r13 = (r11.size() + 14) + r0.size();
        int r6 = 0;
        if (r8 == null) goto L16;
        int r7 = r8.size();
    L17:
        int r14 = r13 + r7;
        if (r2 == null) goto L20;
        int r15 = r2.size();
    L21:
        int r16 = r14 + r15;
        if (r3 == null) goto L24;
        r6 = r3.size();
    L24:
        r5 = new HashMap((r16 + r6) + r4.size());
        r5.putAll(r11);
        r5.putAll(r0);
        if (r1 == null) goto L27;
        r5.putAll(r1);
    L27:
        if (r8 == null) goto L29;
        r5.putAll(r8);
    L29:
        if (r2 == null) goto L31;
        r5.putAll(r2);
    L31:
        if (r3 == null) goto L35;
        if (r3.isEmpty() == true) goto L35;
        r5.putAll(r3);
        goto L35
    L20:
        r15 = 0;
        goto L21
    L16:
        r7 = 0;
        goto L17
    }

    public Map a(boolean r5) {
        Object r0 = this.e;
        monitor-enter(r0);
        Map r1 = CollectionUtils.map(this.d);     // Catch: Throwable -> L62
        monitor-exit(r0);     // Catch: Throwable -> L62
        if (r5 == false) goto L13;
        com.applovin.impl.l0.a r2 = this.c.f();
        if (r2 == null) goto L11;
        this.c.J();
    L14:
        CollectionUtils.putBooleanIfValid("huc", y3.b().b(this.b), r1);
        CollectionUtils.putBooleanIfValid("aru", y3.c().b(this.b), r1);
        CollectionUtils.putBooleanIfValid("dns", y3.a().b(this.b), r1);
        CollectionUtils.putBooleanIfValid("dnt", Boolean.valueOf(r2.c()), r1);
        CollectionUtils.putStringIfValid("dnt_code", r2.b().b(), r1);
        CollectionUtils.putStringIfValid("idfa", r2.a(), r1);
        n.c r3 = this.c.h();
        if (r3 == null) goto L17;
        CollectionUtils.putStringIfValid("idfv", r3.a(), r1);
        CollectionUtils.putIntegerIfValid("idfv_scope", Integer.valueOf(r3.b()), r1);
    L17:
        if (r5 == false) goto L19;
        Integer r6 = this.c.B();
    L20:
        CollectionUtils.putIntegerIfValid("volume", r6, r1);
        CollectionUtils.putIntegerIfValid("lpm", this.c.v().a(), r1);
        CollectionUtils.putIntegerIfValid("sb", this.c.w(), r1);
        CollectionUtils.putIntegerIfValid("mute_switch", Integer.valueOf(this.c.i().b()), r1);
        CollectionUtils.putLongIfValid("fs", this.c.o(), r1);
        CollectionUtils.putStringIfValid("network", this.c.r(), r1);
        CollectionUtils.putBooleanIfValid("ma", this.c.i().d(), r1);
        CollectionUtils.putBooleanIfValid("spo", this.c.i().e(), r1);
        CollectionUtils.putBooleanIfValid("aif", Boolean.valueOf(!this.a.f0().isApplicationPaused()), r1);
        CollectionUtils.putLongIfValid("af_ts_ms", Long.valueOf(this.a.f0().getAppEnteredForegroundTimeMillis()), r1);
        CollectionUtils.putLongIfValid("ab_ts_ms", Long.valueOf(this.a.f0().getAppEnteredBackgroundTimeMillis()), r1);
        if (((Boolean) this.a.a(oj.Z3)).booleanValue() == false) goto L24;
        CollectionUtils.putLongIfValid("fm", this.c.q().a(), r1);
        CollectionUtils.putLongIfValid("lmt", this.c.q().b(), r1);
        CollectionUtils.putBooleanIfValid("lm", this.c.q().d(), r1);
    L24:
        if (((Boolean) this.a.a(oj.a4)).booleanValue() == false) goto L27;
        CollectionUtils.putIntegerIfValid("rat", this.c.y().c(), r1);
    L27:
        if (((Boolean) this.a.a(oj.X3)).booleanValue() == false) goto L30;
        CollectionUtils.putStringIfValid("so", this.c.i().c(), r1);
    L30:
        if (((Boolean) this.a.a(oj.b4)).booleanValue() == false) goto L33;
        CollectionUtils.putBooleanIfValid("vs", Boolean.valueOf(this.c.H()), r1);
    L33:
        if (((Boolean) this.a.a(oj.l4)).booleanValue() == false) goto L36;
        CollectionUtils.putFloatIfValid("da", this.c.k(), r1);
    L36:
        if (((Boolean) this.a.a(oj.m4)).booleanValue() == false) goto L39;
        CollectionUtils.putFloatIfValid("dm", this.c.l(), r1);
    L39:
        if (((Boolean) this.a.a(oj.W3)).booleanValue() == false) goto L42;
        CollectionUtils.putIntegerIfValid("act", this.c.j().b(), r1);
        CollectionUtils.putIntegerIfValid("acm", this.c.j().a(), r1);
        CollectionUtils.putBooleanIfValid("sowpie", this.c.j().c(), r1);
    L42:
        if (((Boolean) this.a.a(oj.h4)).booleanValue() == false) goto L45;
        CollectionUtils.putBooleanIfValid("adr", Boolean.valueOf(this.c.D()), r1);
    L45:
        if (((Boolean) this.a.a(oj.e4)).booleanValue() == false) goto L48;
        CollectionUtils.putIntegerIfValid("mtl", Integer.valueOf(this.a.f0().getLastTrimMemoryLevel()), r1);
    L48:
        if (((Boolean) this.a.a(oj.k4)).booleanValue() == false) goto L53;
        if (zp.d(this.a) == false) goto L53;
        tr.a(this.a);
        CollectionUtils.putStringIfValid("ua", tr.a(), r1);
    L53:
        if (((Boolean) this.a.a(oj.x4)).booleanValue() == false) goto L55;
        tr.b(this.a);
        CollectionUtils.putIntegerIfValid("wvvc", Integer.valueOf(tr.d()), r1);
        CollectionUtils.putStringIfValid("wvv", tr.c(), r1);
        CollectionUtils.putStringIfValid("wvpn", tr.b(), r1);
    L55:
        ArrayService r7 = this.a.l();
        if (r7.isAppHubInstalled() == true) goto L58;
    L61:
        return r1;
    L58:
        if (r7.getIsDirectDownloadEnabled() == null) goto L60;
        CollectionUtils.putBooleanIfValid("ah_dd_enabled", r7.getIsDirectDownloadEnabled(), r1);
    L60:
        CollectionUtils.putLongIfValid("ah_sdk_version_code", Long.valueOf(r7.getAppHubVersionCode()), r1);
        CollectionUtils.putStringIfValid("ah_random_user_token", StringUtils.emptyIfNull(r7.getRandomUserToken()), r1);
        CollectionUtils.putStringIfValid("ah_sdk_package_name", StringUtils.emptyIfNull(r7.getAppHubPackageName()), r1);
        goto L61
    L19:
        r6 = this.c.i().a();
        goto L20
    L11:
        if (zp.h() == false) goto L13;
        r2 = new com.applovin.impl.l0.a();
        r1.put("inc", Boolean.TRUE);
    L13:
        r2 = this.c.d();
    L62:
        th = move-exception;
        throw th;
    }

    protected void a(final AppLovinBidTokenCollectionListener r6) {
        Boolean r0 = (Boolean) this.a.a(oj.V3);
        this.a.l0().a(new kn(this.a, r0.booleanValue(), "DataCollectorV2", new p1(this, r6)), sm.b.a);
    }

    public Map b() {
        Object r0 = this.g;
        monitor-enter(r0);
        Map r1 = CollectionUtils.map(this.f);     // Catch: Throwable -> L22
        monitor-exit(r0);     // Catch: Throwable -> L22
        CollectionUtils.putBooleanIfValid("first_install", Boolean.valueOf(this.a.z0()), r1);
        CollectionUtils.putBooleanIfValid("first_install_v2", Boolean.valueOf(!this.a.w0()), r1);
        CollectionUtils.putBooleanIfValid("test_ads", Boolean.valueOf(this.c.G()), r1);
        CollectionUtils.putBooleanIfValid("muted", Boolean.valueOf(this.a.g0().isMuted()), r1);
        if (this.a.r0() == null) goto L9;
        CollectionUtils.putStringIfValid("user_segment_name", this.a.r0().getName(), r1);
    L9:
        CollectionUtils.putIntegerIfValid("IABTCF_gdprApplies", this.a.m0().g(), r1);
        CollectionUtils.putStringIfValid("IABTCF_TCString", this.a.m0().k(), r1);
        CollectionUtils.putStringIfValid("IABTCF_AddtlConsent", this.a.m0().c(), r1);
        if (((Boolean) this.a.a(oj.K3)).booleanValue() == false) goto L13;
        CollectionUtils.putStringIfValid("cuid", this.a.t0().c(), r1);
    L13:
        if (((Boolean) this.a.a(oj.N3)).booleanValue() == false) goto L16;
        CollectionUtils.putStringIfValid("compass_random_token", this.a.p(), r1);
    L16:
        if (((Boolean) this.a.a(oj.P3)).booleanValue() == false) goto L19;
        CollectionUtils.putStringIfValid("applovin_random_token", this.a.c0(), r1);
    L19:
        if (this.a.b0() == null) goto L21;
        CollectionUtils.putJsonArrayIfValid("ps_topics", this.a.b0().a(), r1);
    L21:
        return r1;
    L22:
        th = move-exception;
        throw th;
    }

    public Map c() {
        b4.d r0 = this.a.r().a();
        if (r0 != null) goto L6;
        return null;
    L6:
        HashMap r1 = new HashMap(4);
        r1.put("lrm_ts_ms", String.valueOf(r0.c()));
        r1.put("lrm_url", r0.d());
        r1.put("lrm_ct_ms", String.valueOf(r0.a()));
        r1.put("lrm_rs", String.valueOf(r0.b()));
        return r1;
    }

    public Map d() {
        return a(false);
    }

    protected String h() {
        String r2 = Base64.encodeToString(new JSONObject(i()).toString().getBytes(Charset.defaultCharset()), 2);
        if (((Boolean) this.a.a(oj.l5)).booleanValue() == true) goto L5;
        return r2;
    L5:
        return qi.b(r2, zp.a(this.a), qi.a.a(((Integer) this.a.a(oj.m5)).intValue()), this.a.d0(), this.a);
    }

    public Map j() {
        return this.f;
    }

    public Map k() {
        return this.d;
    }

    public void l() {
        Object r0 = this.e;
        monitor-enter(r0);
        a(this.d);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
