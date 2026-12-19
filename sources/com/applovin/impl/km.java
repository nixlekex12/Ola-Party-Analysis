package com.applovin.impl;

import android.content.Context;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class km extends xl {
    private final String h;
    private final MaxAdFormat i;
    private final Map j;
    private final Map k;
    private final Map l;
    private final JSONArray m;
    private final Context n;
    private final com.applovin.impl.mediation.ads.a.InterfaceC0128a o;

    class a extends en {
        final /* synthetic */ km n;

        a(km r1, com.applovin.impl.sdk.network.a r2, com.applovin.impl.sdk.k r3) {
            this.n = r1;
            super(r2, r3);
        }

        @Override // com.applovin.impl.en, com.applovin.impl.b4.e
        public /* bridge */ /* synthetic */ void a(String r1, int r2, String r3, Object r4) {
            a(r1, r2, r3, (JSONObject) r4);
        }

        public void a(String r2, int r3, String r4, JSONObject r5) {
            km.a(this.n, r3, r4);
            HashMap<String, String> r6 = CollectionUtils.hashMap("error_message", r4);
            this.a.B().a("fetchMediatedAd", r2, r3, r6);
        }

        @Override // com.applovin.impl.en, com.applovin.impl.b4.e
        public /* bridge */ /* synthetic */ void a(String r1, Object r2, int r3) {
            a(r1, (JSONObject) r2, r3);
        }

        public void a(String r3, JSONObject r4, int r5) {
            if (r5 != 200) goto L5;
            JsonUtils.putLong(r4, "ad_fetch_latency_millis", this.m.a());
            JsonUtils.putLong(r4, "ad_fetch_response_size", this.m.b());
            km.a(this.n, r4);
            return;
        L5:
            km.a(this.n, r5, null);
            this.a.B().a("fetchMediatedAd", r3, r5);
        }
    }

    public km(String r2, MaxAdFormat r3, Map r4, Map r5, Map r6, JSONArray r7, Context r8, com.applovin.impl.sdk.k r9, com.applovin.impl.mediation.ads.a.InterfaceC0128a r10) {
        super("TaskFetchMediatedAd", r9, r2);
        this.h = r2;
        this.i = r3;
        this.j = r4;
        this.k = r5;
        this.l = r6;
        this.m = r7;
        this.n = r8;
        this.o = r10;
    }

    private void a(int r5, String r6) {
        if (com.applovin.impl.sdk.t.a() == false) goto L6;
        this.c.b(this.b, "Unable to fetch ad for ad unit " + this.h + ": server returned " + r5);
    L6:
        if (r5 != (-800)) goto L9;
        this.a.F().c(aa.t);
    L9:
        if (r5 != (-1009)) goto L12;
        MaxErrorImpl r7 = new MaxErrorImpl(-1009, r6);
    L18:
        bc.a(this.o, this.h, r7);
        return;
    L12:
        if (r5 != (-1001)) goto L15;
        r7 = new MaxErrorImpl(-1001, r6);
        goto L18
    L15:
        if (StringUtils.isValidString(r6) == false) goto L17;
        r7 = new MaxErrorImpl(-1000, r6);
        goto L18
    L17:
        r7 = new MaxErrorImpl(-1);
        goto L18
    }

    private void a(ba r9) {
        aa r0 = aa.g;
        long r1 = r9.b(r0);
        long r3 = System.currentTimeMillis();
        if ((r3 - r1) <= TimeUnit.MINUTES.toMillis(((Integer) this.a.a(oj.B3)).intValue())) goto L6;
        r9.b(r0, r3);
        r9.a(aa.h);
        r9.a(aa.i);
        return;
    }

    static /* synthetic */ void a(km r0, int r1, String r2) {
        r0.a(r1, r2);
    }

    static /* synthetic */ void a(km r0, JSONObject r1) {
        r0.b(r1);
    }

    private void a(JSONObject r19) {
        if (this.a.a(qe.E7, this.i) == false) goto L5;
        xl r1 = new vm(this.h, this.i, this.j, r19, this.n, this.a, this.o);
    L6:
        xl r5 = r1;
        long r7 = JsonUtils.getLong(r19, "process_waterfall_delay_ms", -1);
        com.applovin.impl.sdk.k r2 = this.a;
        if (r7 <= 0) goto L9;
        r2.l0().a(r5, sm.b.c, r7, true);
        return;
    L9:
        r2.l0().a(r5);
        return;
    L5:
        r1 = new wm(this.h, this.i, this.j, r19, this.n, this.a, this.o);
        goto L6
    }

    private void b(JSONObject r7) {
        c4.c(r7, this.a);     // Catch: Throwable -> L18
        c4.b(r7, this.a);     // Catch: Throwable -> L18
        c4.a(r7, this.a);     // Catch: Throwable -> L18
        le.f(r7, this.a);     // Catch: Throwable -> L18
        le.d(r7, this.a);     // Catch: Throwable -> L18
        le.e(r7, this.a);     // Catch: Throwable -> L18
        le.a(r7);     // Catch: Throwable -> L18
        com.applovin.impl.sdk.e.b(this.a);     // Catch: Throwable -> L18
        MaxAdFormat r0 = MaxAdFormat.formatFromString(JsonUtils.getString(r7, "ad_format", null));     // Catch: Throwable -> L18
        boolean r1 = ((Boolean) this.a.a(oj.l6)).booleanValue();     // Catch: Throwable -> L18
        String r2 = GrsBaseInfo.CountryCodeSource.UNKNOWN;
        if (r1 == false) goto L12;
        if (zp.a(this.i, r0) == false) goto L8;
    L7:
        a(r7);     // Catch: Throwable -> L18
        return;
    L8:
        if (r0 == null) goto L10;
        r2 = r0.getLabel();     // Catch: Throwable -> L18
    L10:
        String r8 = "Requested ad format " + this.i.getLabel() + " is not compatible with received ad format " + r2;     // Catch: Throwable -> L18
        com.applovin.impl.sdk.t.h(this.b, r8);     // Catch: Throwable -> L18
        this.o.onAdLoadFailed(this.h, new MaxAdapterError(MaxAdapterError.INVALID_CONFIGURATION, 0, r8));     // Catch: Throwable -> L18
        HashMap<String, String> r9 = CollectionUtils.hashMap("ad_unit_id", this.h);     // Catch: Throwable -> L18
        CollectionUtils.putStringIfValid("name", this.i.getLabel(), r9);     // Catch: Throwable -> L18
        CollectionUtils.putStringIfValid("details", r2, r9);     // Catch: Throwable -> L18
        this.a.B().a(com.applovin.impl.sdk.o.b.l, "incompatible_ad_format", r9);     // Catch: Throwable -> L18
        return;
    L12:
        if (this.i == r0) goto L7;
        if (r0 == null) goto L15;
        r2 = r0.getLabel();     // Catch: Throwable -> L18
    L15:
        com.applovin.impl.sdk.t.h(this.b, "Ad format requested (" + this.i.getLabel() + ") does not match ad format for ad unit id " + this.h + " (" + r2 + ")");     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        if (com.applovin.impl.sdk.t.a() == false) goto L23;
        this.c.a(this.b, "Unable to process mediated ad response for ad unit " + this.h, th);
    L23:
        throw new RuntimeException("Unable to process ad: " + th);
    }

    private void c(JSONObject r3) {
        JSONObject r0 = this.a.S().getAndResetCustomPostBodyData();
        if (r0 != null) goto L5;
        return;
    L5:
        if (zp.f(com.applovin.impl.sdk.k.k()) == false) goto L9;
        JsonUtils.putAll(r3, r0);
        return;
    }

    private void d(JSONObject r6) {
        if (((Boolean) this.a.a(oj.M4)).booleanValue() == false) goto L6;
        te r0 = this.a.T();
        JSONObject r1 = new JSONObject();
        JSONObject r2 = new JSONObject();
        re r3 = re.c;
        JsonUtils.putAll(r2, r0.a(r3, se.a.a));
        JsonUtils.putJSONObject(r1, "arpau", r2);
        JSONObject r4 = new JSONObject();
        JsonUtils.putAll(r4, r0.a(r3, se.a.b));
        JsonUtils.putJSONObject(r1, "arpaf", r4);
        JSONObject r5 = new JSONObject();
        JsonUtils.putAll(r5, r0.a(re.d, se.a.c));
        JsonUtils.putJSONObject(r1, "ttdasipa_ms", r5);
        JsonUtils.putJSONObject(r6, "mediation_stats", r1);
        return;
    }

    private String e() {
        return le.a(this.a);
    }

    private void e(JSONObject r7) {
        JSONObject r0 = new JSONObject();
        r0.put("ad_unit_id", this.h);
        r0.put("ad_format", this.i.getLabel());
        Map r1 = CollectionUtils.map(this.k);
        com.applovin.impl.sdk.u.a r2 = this.a.V().a(this.h);
        if (r2 != null) goto L5;
    L8:
        r0.put("extra_parameters", CollectionUtils.toJson(r1));
        r7.put("ad_info", r0);
        return;
    L5:
        if (Boolean.parseBoolean(this.a.g0().getExtraParameters().get("esc")) == false) goto L7;
        r1.put("previous_winning_network", "APPLOVIN_NETWORK");
        r1.put("previous_winning_network_name", "AppLovin");
        goto L8
    L7:
        r1.put("previous_winning_network", r2.a());
        r1.put("previous_winning_network_name", r2.c());
        CollectionUtils.putStringIfValid("second_previous_winning_network", r2.d(), r1);
        CollectionUtils.putStringIfValid("second_previous_winning_network_name", r2.e(), r1);
        goto L8
    }

    private String f() {
        return le.b(this.a);
    }

    private void f(JSONObject r5) {
        JSONObject r0 = new JSONObject();     // Catch: Exception -> L4
        r0.put("disabled", new JSONArray(this.a.O().a()));     // Catch: Exception -> L4
        r0.put("installed", ve.a(this.a));     // Catch: Exception -> L4
        r0.put("initialized", this.a.N().b());     // Catch: Exception -> L4
        r0.put("initialized_classnames", new JSONArray(this.a.N().a().keySet()));     // Catch: Exception -> L4
        r0.put("loaded_classnames", new JSONArray(this.a.O().c()));     // Catch: Exception -> L4
        r0.put("failed_classnames", new JSONArray(this.a.O().b()));     // Catch: Exception -> L4
        r5.put("adapters_info", r0);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        if (com.applovin.impl.sdk.t.a() == false) goto L9;
        this.c.a(this.b, "Failed to populate adapter classNames", e);
    L9:
        throw new RuntimeException("Failed to populate classNames: " + e);
    }

    private JSONObject g() {
        if (this.a.y() == null) goto L5;
        Map r0 = this.a.y().a(null, false, true);
    L6:
        r0.putAll(this.l);
        JSONObject r1 = new JSONObject(r0);
        e(r1);
        h(r1);
        f(r1);
        c(r1);
        g(r1);
        d(r1);
        return r1;
    L5:
        r0 = this.a.x().a(null, false, true);
        goto L6
    }

    private void g(JSONObject r3) {
        JsonUtils.putObject(r3, "sdk_extra_parameters", new JSONObject(this.a.g0().getExtraParameters()));
    }

    private Map h() {
        HashMap r0 = new HashMap(2);
        r0.put("AppLovin-Ad-Unit-Id", this.h);
        r0.put("AppLovin-Ad-Format", this.i.getLabel());
        CollectionUtils.putObjectToStringIfValid("AppLovin-Retry-Attempt", this.k.get("retry_attempt"), r0);
        CollectionUtils.putObjectToStringIfValid("AppLovin-Retry-Delay-Sec", this.k.get("retry_delay_sec"), r0);
        return r0;
    }

    private void h(JSONObject r3) {
        JSONArray r0 = this.m;
        if (r0 == null) goto L6;
        r3.put("signal_data", r0);
        return;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.c.a(this.b, "Fetching next ad for " + this.i.getLabel() + " ad unit " + this.h);
    L5:
        com.applovin.impl.sdk.r.a();
        if (((Boolean) this.a.a(oj.b4)).booleanValue() == false) goto L13;
        if (zp.j() == false) goto L13;
        if (com.applovin.impl.sdk.t.a() == false) goto L13;
        this.c.a(this.b, "User is connected to a VPN");
    L13:
        if (((Boolean) this.a.a(oj.M4)).booleanValue() == false) goto L15;
        te r0 = this.a.T();
        re r1 = re.c;
        r0.a(r1, se.a(this.h));
        r0.a(r1, se.a(this.i));
    L15:
        ba r2 = this.a.F();
        r2.c(aa.s);
        aa r3 = aa.g;
        if (r2.b(r3) != 0) goto L52;
        r2.b(r3, System.currentTimeMillis());
    L52:
        JSONObject r4 = g();     // Catch: Throwable -> L46
        HashMap r5 = new HashMap();     // Catch: Throwable -> L46
        if (((Boolean) this.a.a(oj.y5)).booleanValue() == true) goto L24;
        if (((Boolean) this.a.a(oj.w5)).booleanValue() == true) goto L24;
        r5.put("rid", UUID.randomUUID().toString());     // Catch: Throwable -> L46
    L24:
        if (((Boolean) this.a.a(oj.j5)).booleanValue() == true) goto L28;
        r5.put("sdk_key", this.a.d0());     // Catch: Throwable -> L46
    L28:
        if (this.a.n0().c() == false) goto L30;
        r5.put("test_mode", "1");     // Catch: Throwable -> L46
    L30:
        List r6 = this.a.n0().b();     // Catch: Throwable -> L46
        String r7 = this.a.g0().getExtraParameters().get("fan");     // Catch: Throwable -> L46
        if (r6 == null) goto L42;
        if (r6.isEmpty() == true) goto L42;
        String r8 = lt.a(",", r6);     // Catch: Throwable -> L46
        r5.put("filter_ad_network", r8);     // Catch: Throwable -> L46
        if (this.a.n0().c() == true) goto L39;
        r5.put("fhkZsVqYC7", "1");     // Catch: Throwable -> L46
    L39:
        if (this.a.n0().d() == false) goto L44;
        r5.put("force_ad_network", r8);     // Catch: Throwable -> L46
    L44:
        a(r2);     // Catch: Throwable -> L46
        a r9 = new a(this, com.applovin.impl.sdk.network.a.a(this.a).c("POST").a(h()).b(f()).a(e()).b(r5).a(r4).b(((Boolean) this.a.a(qe.N7)).booleanValue()).a(new JSONObject()).c(((Long) this.a.a(qe.L6)).intValue()).a(((Integer) this.a.a(oj.f3)).intValue()).b(((Long) this.a.a(qe.K6)).intValue()).a(qi.a.a(((Integer) this.a.a(oj.p5)).intValue())).f(true).a(), this.a);     // Catch: Throwable -> L46
        r9.c(qe.I6);     // Catch: Throwable -> L46
        r9.b(qe.J6);     // Catch: Throwable -> L46
        this.a.l0().a(r9);     // Catch: Throwable -> L46
        return;
    L42:
        if (StringUtils.isValidString(r7) == false) goto L44;
        r5.put("filter_ad_network", r7);     // Catch: Throwable -> L46
    L46:
        th = move-exception;
        if (com.applovin.impl.sdk.t.a() == false) goto L51;
        this.c.a(this.b, "Unable to fetch ad for ad unit " + this.h, th);
    L51:
        throw new RuntimeException("Unable to fetch ad: " + th);
    }
}
