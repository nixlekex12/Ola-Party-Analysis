package com.applovin.impl;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdWaterfallInfo;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class be extends ke implements MaxAd {
    private final int l;
    private final AtomicBoolean m;
    private final AtomicBoolean n;
    protected com.applovin.impl.mediation.g o;
    private final String p;
    private MaxAdWaterfallInfo q;
    private long r;
    private String s;
    private String t;
    private xc u;

    protected be(int r1, Map r2, JSONObject r3, JSONObject r4, com.applovin.impl.mediation.g r5, com.applovin.impl.sdk.k r6) {
        super(r2, r3, r4, r6);
        this.m = new AtomicBoolean();
        this.n = new AtomicBoolean();
        this.l = r1;
        this.o = r5;
        if (r5 == null) goto L5;
        String r7 = r5.b();
    L6:
        this.p = r7;
        return;
    L5:
        r7 = null;
        goto L6
    }

    private long K() {
        return a("load_started_time_ms", 0);
    }

    public static be a(int r9, Map r10, JSONObject r11, JSONObject r12, com.applovin.impl.sdk.k r13) {
        String r0 = JsonUtils.getString(r12, "ad_format", null);
        MaxAdFormat r1 = MaxAdFormat.formatFromString(r0);
        Objects.requireNonNull(r1, "Invalid ad format for string: " + r0);
        if (r1.isAdViewAd() == false) goto L7;
        return new ce(r9, r10, r11, r12, r13);
    L7:
        if (r1 != MaxAdFormat.NATIVE) goto L11;
        return new ee(r9, r10, r11, r12, r13);
    L11:
        if (r1.isFullscreenAd() == false) goto L15;
        return new de(r9, r10, r11, r12, r13);
    L15:
        throw new IllegalArgumentException("Unsupported ad format: " + r0);
    }

    private static /* synthetic */ JSONObject b(ql r2) {
        return JsonUtils.deepCopy(r2.a("ad_values", new JSONObject()));
    }

    private /* synthetic */ Bundle c(ql r3) {
        if (r3.a("credentials") == false) goto L5;
        JSONObject r4 = r3.a("credentials", new JSONObject());
    L7:
        return JsonUtils.toBundle(r4);
    L5:
        r4 = r3.a("server_parameters", new JSONObject());
        JsonUtils.putString(r4, "placement_id", S());
        goto L7
    }

    private static /* synthetic */ xc d(ql r2) {
        return new xc(r2.a("hybrid_ad_config", null));
    }

    private static /* synthetic */ JSONObject e(ql r2) {
        return JsonUtils.deepCopy(r2.a("publisher_extra_info", new JSONObject()));
    }

    private static /* synthetic */ Double f(ql r3) {
        return Double.valueOf(JsonUtils.getDouble(r3.a("revenue_parameters", null), "revenue", -1.0d));
    }

    private static /* synthetic */ JSONObject g(ql r2) {
        return JsonUtils.deepCopy(r2.a("revenue_parameters", new JSONObject()));
    }

    private static /* synthetic */ String h(ql r2) {
        return JsonUtils.getString(r2.a("revenue_parameters", null), "precision", "");
    }

    public static /* synthetic */ JSONObject s(ql r0) {
        return g(r0);
    }

    public static /* synthetic */ String t(ql r0) {
        return h(r0);
    }

    public static /* synthetic */ JSONObject u(ql r0) {
        return b(r0);
    }

    public static /* synthetic */ xc v(ql r0) {
        return d(r0);
    }

    public static /* synthetic */ JSONObject w(ql r0) {
        return e(r0);
    }

    public static /* synthetic */ Bundle x(be r0, ql r1) {
        return r0.c(r1);
    }

    public static /* synthetic */ Double y(ql r0) {
        return f(r0);
    }

    public String A() {
        return a("bcode", "");
    }

    public long B() {
        return a("bid_expiration_ms", BundleUtils.getLong("bid_expiration_ms", -1, l()));
    }

    public String C() {
        return a("bid_response", null);
    }

    public long D() {
        return a("bwt_ms", ((Long) this.a.a(qe.F7)).longValue());
    }

    public Bundle E() {
        ql r0 = this.i;
        if (r0 == null) goto L7;
        return (Bundle) r0.a(new iv(this));
    L7:
        if (c("credentials") == false) goto L9;
        JSONObject r1 = a("credentials", new JSONObject());
    L11:
        return JsonUtils.toBundle(r1);
    L9:
        r1 = a("server_parameters", new JSONObject());
        JsonUtils.putString(r1, "placement_id", S());
        goto L11
    }

    public long F() {
        if (K() > 0) goto L5;
        return -1;
    L5:
        return J() - K();
    }

    public xc G() {
        xc r0 = this.u;
        if (r0 == null) goto L5;
        return r0;
    L5:
        ql r1 = this.i;
        if (r1 == null) goto L8;
        this.u = (xc) r1.a(new lv());
    L10:
        return this.u;
    L8:
        this.u = new xc(a("hybrid_ad_config", null));
        goto L10
    }

    public MaxAdFormat H() {
        String r0 = a("haf", null);
        if (StringUtils.isValidString(r0) == true) goto L5;
        return null;
    L5:
        return MaxAdFormat.formatFromString(r0);
    }

    public int I() {
        return this.l;
    }

    public long J() {
        return a("load_completed_time_ms", 0);
    }

    public String L() {
        return this.s;
    }

    public double M() {
        return a("price", -1.0f);
    }

    public JSONObject N() {
        ql r0 = this.i;
        if (r0 == null) goto L7;
        return (JSONObject) r0.a(new nv());
    L7:
        return a("publisher_extra_info", new JSONObject());
    }

    public String O() {
        return JsonUtils.getString(P(), "revenue_event", "");
    }

    public JSONObject P() {
        ql r0 = this.i;
        if (r0 == null) goto L7;
        return (JSONObject) r0.a(new kv());
    L7:
        return a("revenue_parameters", new JSONObject());
    }

    public String Q() {
        return b("event_id", "");
    }

    public long R() {
        return a("twt_ms", ((Long) this.a.a(qe.G7)).longValue());
    }

    public String S() {
        return a("third_party_ad_placement_id", null);
    }

    public List T() {
        return b("mwf_info_urls");
    }

    public String U() {
        return b("waterfall_name", "");
    }

    public String V() {
        return b("waterfall_test_name", "");
    }

    public boolean W() {
        return StringUtils.isValidString(C());
    }

    public boolean X() {
        if (H() == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean Y() {
        return a("is_js_tag_ad", Boolean.FALSE).booleanValue();
    }

    public boolean Z() {
        com.applovin.impl.mediation.g r0 = this.o;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.k() == true) goto L7;
        return false;
    L7:
        if (this.o.j() == false) goto L12;
        return true;
    L12:
        return false;
    }

    public abstract be a(com.applovin.impl.mediation.g r1);

    public void a(long r1) {
        this.r = r1;
    }

    public void a(Bundle r5) {
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.containsKey("ad_values") == false) goto L8;
        a(BundleUtils.toJSONObject(r5.getBundle("ad_values")));
    L8:
        if (r5.containsKey("creative_id") == false) goto L13;
        if (c("creative_id") == true) goto L13;
        c("creative_id", BundleUtils.getString("creative_id", r5));
    L13:
        if (r5.containsKey("ad_width") == false) goto L22;
        if (c("ad_width") == true) goto L22;
        if (r5.containsKey("ad_height") == false) goto L22;
        if (c("ad_height") == true) goto L22;
        int r2 = BundleUtils.getInt("ad_width", r5);
        int r3 = BundleUtils.getInt("ad_height", r5);
        c("ad_width", r2);
        c("ad_height", r3);
    L22:
        if (r5.containsKey("publisher_extra_info") == false) goto L25;
        b(BundleUtils.toJSONObject(r5.getBundle("publisher_extra_info")));
        return;
    }

    public void a(MaxAdWaterfallInfo r1) {
        this.q = r1;
    }

    public void a(JSONObject r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.length() == 0) goto L9;
        JSONObject r0 = w();
        JsonUtils.putAll(r0, r2);
        a("ad_values", r0);
        return;
    }

    public void a0() {
        c("load_completed_time_ms", SystemClock.elapsedRealtime());
    }

    public void b(JSONObject r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.length() == 0) goto L9;
        JSONObject r0 = N();
        JsonUtils.putAll(r0, r2);
        a("publisher_extra_info", r0);
        return;
    }

    public void b0() {
        c("load_started_time_ms", SystemClock.elapsedRealtime());
    }

    @Override // com.applovin.mediation.MaxAd
    public String getAdReviewCreativeId() {
        return this.t;
    }

    @Override // com.applovin.mediation.MaxAd
    public String getAdValue(String r2) {
        return getAdValue(r2, null);
    }

    @Override // com.applovin.mediation.MaxAd
    public String getAdValue(String r3, String r4) {
        JSONObject r0 = w();
        if (r0.has(r3) == true) goto L5;
        Bundle r1 = l();
        if (r1.containsKey(r3) == true) goto L9;
        JSONObject r2 = N();
        if (r2.has(r3) == false) goto L15;
        return JsonUtils.getString(r2, r3, r4);
    L15:
        return a(r3, r4);
    L9:
        return r1.getString(r3);
    L5:
        return JsonUtils.getString(r0, r3, r4);
    }

    @Override // com.applovin.mediation.MaxAd
    public String getCreativeId() {
        return a("creative_id", null);
    }

    @Override // com.applovin.mediation.MaxAd
    public String getDspId() {
        return a("dsp_id", null);
    }

    @Override // com.applovin.mediation.MaxAd
    public String getDspName() {
        return a("dsp_name", null);
    }

    @Override // com.applovin.mediation.MaxAd
    public MaxAdFormat getFormat() {
        return MaxAdFormat.formatFromString(a("ad_format", b("ad_format", null)));
    }

    @Override // com.applovin.mediation.MaxAd
    public MaxNativeAd getNativeAd() {
        com.applovin.impl.mediation.g r0 = this.o;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.e();
    }

    @Override // com.applovin.mediation.MaxAd
    public String getNetworkName() {
        return a("network_name", "");
    }

    @Override // com.applovin.mediation.MaxAd
    public String getNetworkPlacement() {
        return StringUtils.emptyIfNull(S());
    }

    @Override // com.applovin.mediation.MaxAd
    public long getRequestLatencyMillis() {
        return this.r;
    }

    @Override // com.applovin.mediation.MaxAd
    public double getRevenue() {
        if (((Boolean) this.a.a(qe.C7)).booleanValue() == true) goto L5;
    L13:
        ql r0 = this.i;
        if (r0 == null) goto L18;
        return ((Double) r0.a(new jv())).doubleValue();
    L18:
        return JsonUtils.getDouble(a("revenue_parameters", null), "revenue", -1.0d);
    L5:
        if (getFormat().isFullscreenAd() == false) goto L13;
        if (t().get() == true) goto L13;
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L19;
        this.a.L().b("MediatedAd", "Attempting to retrieve revenue when not available yet");
        return 0.0d;
    L19:
        return 0.0d;
    }

    @Override // com.applovin.mediation.MaxAd
    public String getRevenuePrecision() {
        ql r0 = this.i;
        if (r0 == null) goto L7;
        return (String) r0.a(new hv());
    L7:
        return JsonUtils.getString(a("revenue_parameters", null), "precision", "");
    }

    @Override // com.applovin.mediation.MaxAd
    public AppLovinSdkUtils.Size getSize() {
        int r0 = a("ad_width", -3);
        int r2 = a("ad_height", -3);
        if (r0 == (-3)) goto L9;
        if (r2 == (-3)) goto L9;
        return new AppLovinSdkUtils.Size(r0, r2);
    L9:
        return getFormat().getSize();
    }

    @Override // com.applovin.mediation.MaxAd
    public MaxAdWaterfallInfo getWaterfall() {
        return this.q;
    }

    public void h(String r1) {
        this.t = r1;
    }

    public void i(String r1) {
        this.s = r1;
    }

    public void s() {
        this.o = null;
        this.q = null;
    }

    public AtomicBoolean t() {
        return this.m;
    }

    @Override // com.applovin.impl.ke
    public String toString() {
        return "MediatedAd{thirdPartyAdPlacementId=" + S() + ", adUnitId=" + getAdUnitId() + ", format=" + getFormat().getLabel() + ", networkName='" + getNetworkName() + "'}";
    }

    public String u() {
        return a("adomain", null);
    }

    public AtomicBoolean v() {
        return this.n;
    }

    public JSONObject w() {
        ql r0 = this.i;
        if (r0 == null) goto L7;
        return (JSONObject) r0.a(new mv());
    L7:
        return a("ad_values", new JSONObject());
    }

    public View x() {
        if (Z() == false) goto L8;
        com.applovin.impl.mediation.g r0 = this.o;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.d();
    L8:
        return null;
    }

    public String y() {
        return this.p;
    }

    public com.applovin.impl.mediation.g z() {
        return this.o;
    }
}
