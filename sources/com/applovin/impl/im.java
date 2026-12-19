package com.applovin.impl;

import android.app.ActivityManager;
import com.applovin.impl.sdk.array.ArrayService;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdk;
import com.google.android.gms.security.ProviderInstaller;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class im extends xl {
    private static final AtomicBoolean k = null;
    private final int h;
    private final Object i;
    private b j;

    class a extends en {
        final /* synthetic */ im n;

        a(im r1, com.applovin.impl.sdk.network.a r2, com.applovin.impl.sdk.k r3, boolean r4) {
            this.n = r1;
            super(r2, r3, r4);
        }

        @Override // com.applovin.impl.en, com.applovin.impl.b4.e
        public /* bridge */ /* synthetic */ void a(String r1, int r2, String r3, Object r4) {
            a(r1, r2, r3, (JSONObject) r4);
        }

        public void a(String r5, int r6, String r7, JSONObject r8) {
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            this.c.b(this.b, "Unable to fetch basic SDK settings: server returned " + r6);
        L5:
            if (r8 != null) goto L8;
            r8 = new JSONObject();
        L8:
            im.a(this.n, r8);
            this.a.B().a("fetchBasicSettings", r5, r6, CollectionUtils.hashMap("error_message", r7));
        }

        @Override // com.applovin.impl.en, com.applovin.impl.b4.e
        public /* bridge */ /* synthetic */ void a(String r1, Object r2, int r3) {
            a(r1, (JSONObject) r2, r3);
        }

        public void a(String r2, JSONObject r3, int r4) {
            im.a(this.n, r3);
            this.a.B().a("fetchBasicSettings", r2, r4);
        }
    }

    public interface b {
        void a(JSONObject r1);
    }

    private class c extends xl {
        final /* synthetic */ im h;

        public c(im r2, com.applovin.impl.sdk.k r3) {
            this.h = r2;
            super("TaskTimeoutFetchBasicSettings", r3, true);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (im.a(this.h) != null) goto L5;
            return;
        L5:
            if (com.applovin.impl.sdk.t.a() == false) goto L7;
            this.c.b(this.b, "Timing out fetch basic settings...");
        L7:
            im.a(this.h, new JSONObject());
        }
    }

    static {
        k = new AtomicBoolean();
    }

    public im(int r3, com.applovin.impl.sdk.k r4, b r5) {
        super("TaskFetchBasicSettings", r4, true);
        this.i = new Object();
        this.h = r3;
        this.j = r5;
    }

    static /* synthetic */ b a(im r0) {
        return r0.j;
    }

    static /* synthetic */ void a(im r0, JSONObject r1) {
        r0.a(r1);
    }

    private void a(JSONObject r4) {
        Object r0 = this.i;
        monitor-enter(r0);
        b r1 = this.j;     // Catch: Throwable -> L9
        this.j = null;     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        if (r1 == null) goto L14;
        r1.a(r4);
        return;
    L14:
        return;
    L9:
        th = move-exception;
        throw th;
    }

    private String f() {
        return c4.a((String) this.a.a(oj.H0), "5.0/i", b());
    }

    private String g() {
        return c4.a((String) this.a.a(oj.G0), "5.0/i", b());
    }

    protected JSONObject e() {
        JSONObject r6 = new JSONObject();
        com.applovin.impl.sdk.k r7 = this.a;     // Catch: JSONException -> L102
        oj r8 = oj.w5;     // Catch: JSONException -> L102
        if (((Boolean) r7.a(r8)).booleanValue() == false) goto L6;
    L7:
        r6.put("rid", UUID.randomUUID().toString());     // Catch: JSONException -> L102
    L8:
        r6.put(HianalyticsBaseData.SDK_VERSION, AppLovinSdk.VERSION);     // Catch: JSONException -> L102
        JsonUtils.putStringIfValid(r6, "ad_review_sdk_version", v.b());     // Catch: JSONException -> L102
        r6.put("init_count", this.h);     // Catch: JSONException -> L102
        r6.put("server_installed_at", this.a.a(oj.t));     // Catch: JSONException -> L102
        r6.put("legacy", this.a.C0().get());     // Catch: JSONException -> L102
        if (this.a.z0() == false) goto L12;
        r6.put("first_install", true);     // Catch: JSONException -> L102
    L12:
        if (this.a.w0() == true) goto L14;
        r6.put("first_install_v2", true);     // Catch: JSONException -> L102
    L14:
        JsonUtils.putStringIfValid(r6, "process_name", zp.b(a()));     // Catch: JSONException -> L102
        JsonUtils.putBooleanIfValid(r6, "is_main_process", zp.g(a()));     // Catch: JSONException -> L102
        JsonUtils.putStringIfValid(r6, "plugin_version", (String) this.a.a(oj.U3));     // Catch: JSONException -> L102
        JsonUtils.putStringIfValid(r6, "mediation_provider", this.a.Q());     // Catch: JSONException -> L102
        JsonUtils.putStringIfValid(r6, "mediation_provider_v2", this.a.A());     // Catch: JSONException -> L102
        r6.put("installed_mediation_adapters", ve.a(this.a));     // Catch: JSONException -> L102
        if (this.a.y() == null) goto L17;
        Map r9 = this.a.y().b();     // Catch: JSONException -> L102
    L18:
        r6.put("package_name", r9.get("package_name"));     // Catch: JSONException -> L102
        r6.put("app_version", r9.get("app_version"));     // Catch: JSONException -> L102
        r6.put("test_ads", r9.get("test_ads"));     // Catch: JSONException -> L102
        r6.put("debug", r9.get("debug"));     // Catch: JSONException -> L102
        r6.put("tg", r9.get("tg"));     // Catch: JSONException -> L102
        r6.put("target_sdk", r9.get("target_sdk"));     // Catch: JSONException -> L102
        List<String> r0 = null;
        if (this.a.C0().get() == false) goto L22;
        r0 = this.a.g0().getInitializationAdUnitIds();     // Catch: JSONException -> L102
    L24:
        if (r0 != null) goto L26;
    L28:
        r6.put("IABTCF_TCString", r9.get("IABTCF_TCString"));     // Catch: JSONException -> L102
        r6.put("IABTCF_gdprApplies", r9.get("IABTCF_gdprApplies"));     // Catch: JSONException -> L102
        Object r1 = r9.get("IABTCF_AddtlConsent");     // Catch: JSONException -> L102
        if ((r1 instanceof String) == false) goto L31;
        JsonUtils.putStringIfValid(r6, "IABTCF_AddtlConsent", (String) r1);     // Catch: JSONException -> L102
    L31:
        r6.put("consent_flow_info", this.a.t().c());     // Catch: JSONException -> L102
        if (this.a.y() == null) goto L34;
        Map r2 = this.a.y().k();     // Catch: JSONException -> L102
    L35:
        r6.put("platform", r2.get("platform"));     // Catch: JSONException -> L102
        r6.put("os", r2.get("os"));     // Catch: JSONException -> L102
        r6.put("locale", r2.get("locale"));     // Catch: JSONException -> L102
        r6.put("brand", r2.get("brand"));     // Catch: JSONException -> L102
        r6.put("brand_name", r2.get("brand_name"));     // Catch: JSONException -> L102
        r6.put("hardware", r2.get("hardware"));     // Catch: JSONException -> L102
        r6.put("model", r2.get("model"));     // Catch: JSONException -> L102
        r6.put("revision", r2.get("revision"));     // Catch: JSONException -> L102
        r6.put("is_tablet", r2.get("is_tablet"));     // Catch: JSONException -> L102
        r6.put("screen_size_in", r2.get("screen_size_in"));     // Catch: JSONException -> L102
        r6.put("supported_abis", r2.get("supported_abis"));     // Catch: JSONException -> L102
        if (((Boolean) this.a.a(oj.e4)).booleanValue() == false) goto L109;
        r6.put("mtl", this.a.f0().getLastTrimMemoryLevel());     // Catch: JSONException -> L102
    L109:
        ActivityManager r3 = (ActivityManager) com.applovin.impl.sdk.k.k().getSystemService("activity");     // Catch: Throwable -> L108
        ActivityManager.MemoryInfo r4 = new ActivityManager.MemoryInfo();     // Catch: Throwable -> L108
        if (r3 == null) goto L41;
        r3.getMemoryInfo(r4);     // Catch: Throwable -> L108
        r6.put("fm", r4.availMem);     // Catch: Throwable -> L108
        r6.put("tm", r4.totalMem);     // Catch: Throwable -> L108
        r6.put("lmt", r4.threshold);     // Catch: Throwable -> L108
        r6.put("lm", r4.lowMemory);     // Catch: Throwable -> L108
    L41:
        Map r5 = this.a.k0();     // Catch: JSONException -> L102
        if (r5 == null) goto L48;
        if (r5.isEmpty() == true) goto L48;
        r6.put("targeting_data", new JSONObject(r5));     // Catch: JSONException -> L102
    L48:
        if (this.a.y() == null) goto L63;
        l0.a r10 = this.a.z().d();     // Catch: JSONException -> L102
        r6.put("dnt", r10.c());     // Catch: JSONException -> L102
        r6.put("dnt_code", r10.b().b());     // Catch: JSONException -> L102
        Boolean r11 = y3.c().b(a());     // Catch: JSONException -> L102
        if (((Boolean) this.a.a(oj.Q3)).booleanValue() == true) goto L52;
    L56:
        com.applovin.impl.sdk.n.c r12 = this.a.z().h();     // Catch: JSONException -> L102
        if (((Boolean) this.a.a(oj.J3)).booleanValue() == false) goto L77;
        if (r12 == null) goto L77;
        if (Boolean.TRUE.equals(r11) == true) goto L77;
        r6.put("idfv", r12.a());     // Catch: JSONException -> L102
        String r13 = "idfv_scope";
        int r14 = r12.b();     // Catch: JSONException -> L102
    L62:
        r6.put(r13, r14);     // Catch: JSONException -> L102
    L77:
        if (this.a.r0() == null) goto L82;
        String r15 = this.a.r0().getName();     // Catch: JSONException -> L102
        if (StringUtils.isValidString(r15) == false) goto L82;
        r6.put("user_segment_name", StringUtils.encodeUriString(r15));     // Catch: JSONException -> L102
    L82:
        if (((Boolean) this.a.a(oj.M3)).booleanValue() == false) goto L85;
        r6.put("compass_random_token", this.a.p());     // Catch: JSONException -> L102
    L85:
        if (((Boolean) this.a.a(oj.O3)).booleanValue() == false) goto L88;
        r6.put("applovin_random_token", this.a.c0());     // Catch: JSONException -> L102
    L88:
        if (this.a.n0().c() == false) goto L90;
        r6.put("test_mode", true);     // Catch: JSONException -> L102
    L90:
        List r16 = this.a.n0().b();     // Catch: JSONException -> L102
        if (r16 != null) goto L93;
    L95:
        r6.put("sdk_extra_parameters", new JSONObject(this.a.g0().getExtraParameters()));     // Catch: JSONException -> L102
        if (this.h <= 1) goto L107;
        ArrayService r17 = this.a.l();     // Catch: JSONException -> L102
        if (r17.getIsDirectDownloadEnabled() == null) goto L100;
        r6.put("ah_dd_enabled", r17.getIsDirectDownloadEnabled());     // Catch: JSONException -> L102
    L100:
        r6.put("ah_sdk_version_code", r17.getAppHubVersionCode());     // Catch: JSONException -> L102
        r6.put("ah_random_user_token", StringUtils.emptyIfNull(r17.getRandomUserToken()));     // Catch: JSONException -> L102
        r6.put("ah_sdk_package_name", StringUtils.emptyIfNull(r17.getAppHubPackageName()));     // Catch: JSONException -> L102
    L107:
        return r6;
    L93:
        if (r16.isEmpty() == true) goto L95;
        r6.put("test_mode_networks", r16);     // Catch: JSONException -> L102
        goto L95
    L52:
        if (StringUtils.isValidString(r10.a()) == false) goto L56;
        if (Boolean.TRUE.equals(r11) == true) goto L56;
        r6.put("idfa", r10.a());     // Catch: JSONException -> L102
        goto L56
    L63:
        l0.a r18 = this.a.x().f();     // Catch: JSONException -> L102
        r6.put("dnt", r18.c());     // Catch: JSONException -> L102
        r6.put("dnt_code", r18.b().b());     // Catch: JSONException -> L102
        Boolean r19 = y3.c().b(a());     // Catch: JSONException -> L102
        if (((Boolean) this.a.a(oj.Q3)).booleanValue() == true) goto L66;
    L70:
        com.applovin.impl.sdk.l.b r20 = this.a.x().B();     // Catch: JSONException -> L102
        if (((Boolean) this.a.a(oj.J3)).booleanValue() == false) goto L77;
        if (r20 == null) goto L77;
        if (Boolean.TRUE.equals(r19) == true) goto L77;
        r6.put("idfv", r20.a);     // Catch: JSONException -> L102
        r13 = "idfv_scope";
        r14 = r20.b;     // Catch: JSONException -> L102
        goto L62
    L66:
        if (StringUtils.isValidString(r18.a()) == false) goto L70;
        if (Boolean.TRUE.equals(r19) == true) goto L70;
        r6.put("idfa", r18.a());     // Catch: JSONException -> L102
        goto L70
    L34:
        r2 = this.a.x().G();     // Catch: JSONException -> L102
        goto L35
    L26:
        if (r0.size() <= 0) goto L28;
        List<String> r21 = CollectionUtils.removeTrimmedEmptyStrings(r0);     // Catch: JSONException -> L102
        r6.put("ad_unit_ids", CollectionUtils.implode(r21, r21.size()));     // Catch: JSONException -> L102
        goto L28
    L22:
        if (this.a.I() == null) goto L24;
        r0 = this.a.I().getAdUnitIds();     // Catch: JSONException -> L102
        goto L24
    L17:
        r9 = this.a.x().A();     // Catch: JSONException -> L102
        goto L18
    L6:
        if (((Boolean) this.a.a(r8)).booleanValue() == false) goto L8;
    L102:
        e = move-exception;
        if (com.applovin.impl.sdk.t.a() == false) goto L106;
        this.c.a(this.b, "Failed to create JSON body", e);
    L106:
        this.a.B().a(this.b, "createJSONBody", e);
        goto L107
    }

    protected Map h() {
        HashMap r0 = new HashMap();
        if (((Boolean) this.a.a(oj.x5)).booleanValue() == true) goto L8;
        if (((Boolean) this.a.a(oj.w5)).booleanValue() == true) goto L8;
        r0.put("rid", UUID.randomUUID().toString());
    L8:
        if (((Boolean) this.a.a(oj.j5)).booleanValue() == true) goto L10;
        r0.put("sdk_key", this.a.d0());
    L10:
        Boolean r1 = y3.b().b(a());
        if (r1 == null) goto L13;
        r0.put("huc", r1.toString());
    L13:
        Boolean r2 = y3.c().b(a());
        if (r2 == null) goto L16;
        r0.put("aru", r2.toString());
    L16:
        Boolean r3 = y3.a().b(a());
        if (r3 == null) goto L19;
        r0.put("dns", r3.toString());
    L19:
        return r0;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (x3.k() == false) goto L5;
    L12:
        Map r0 = h();
        JSONObject r2 = e();
        com.applovin.impl.sdk.network.a.C0141a r1 = com.applovin.impl.sdk.network.a.a(this.a).b(g()).a(f()).b(r0).a(r2).b(((Boolean) this.a.a(oj.I5)).booleanValue()).c("POST").a(new JSONObject()).a(((Integer) this.a.a(oj.l3)).intValue()).b(((Integer) this.a.a(oj.o3)).intValue());
        com.applovin.impl.sdk.k r3 = this.a;
        oj r4 = oj.k3;
        com.applovin.impl.sdk.network.a r5 = r1.c(((Integer) r3.a(r4)).intValue()).e(((Boolean) this.a.a(oj.x3)).booleanValue()).a(qi.a.a(((Integer) this.a.a(oj.o5)).intValue())).f(true).a();
        this.a.l0().a(new c(this, this.a), sm.b.d, ((long) ((Integer) this.a.a(r4)).intValue()) + 250);
        a r6 = new a(this, r5, this.a, d());
        r6.c(oj.G0);
        r6.b(oj.H0);
        this.a.l0().a(r6);
        return;
    L5:
        if (k.compareAndSet(false, true) == false) goto L12;
        ProviderInstaller.installIfNeeded(com.applovin.impl.sdk.k.k());     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        if (com.applovin.impl.sdk.t.a() == false) goto L12;
        this.c.a(this.b, "Cannot update security provider", th);
        goto L12
    }
}
