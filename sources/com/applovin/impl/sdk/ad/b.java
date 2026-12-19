package com.applovin.impl.sdk.ad;

import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import com.applovin.impl.c5;
import com.applovin.impl.ch;
import com.applovin.impl.ig;
import com.applovin.impl.oj;
import com.applovin.impl.ql;
import com.applovin.impl.rq;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.tr;
import com.applovin.impl.x3;
import com.applovin.impl.zp;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinSdkUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.iab.omid.library.applovin.adsession.VerificationScriptResource;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends AppLovinAdImpl {
    private final List f;
    private final AtomicBoolean g;
    private final AtomicBoolean h;
    private final AtomicReference i;
    private final Bundle j;
    private d k;

    static /* synthetic */ class a {
    }

    /* JADX INFO: renamed from: com.applovin.impl.sdk.ad.b$b, reason: collision with other inner class name */
    public static final enum EnumC0139b extends Enum {
        public static final EnumC0139b a = null;
        public static final EnumC0139b b = null;
        public static final EnumC0139b c = null;
        private static final /* synthetic */ EnumC0139b[] d = null;

        static {
            a = new EnumC0139b("UNSPECIFIED", 0);
            b = new EnumC0139b("DISMISS", 1);
            c = new EnumC0139b("DO_NOT_DISMISS", 2);
            d = a();
        }

        private EnumC0139b(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ EnumC0139b[] a() {
            return new EnumC0139b[]{a, b, c};
        }

        public static EnumC0139b valueOf(String r1) {
            return (EnumC0139b) Enum.valueOf(EnumC0139b.class, r1);
        }

        public static EnumC0139b[] values() {
            return (EnumC0139b[]) d.clone();
        }
    }

    public static final enum c extends Enum {
        public static final c a = null;
        public static final c b = null;
        public static final c c = null;
        private static final /* synthetic */ c[] d = null;

        static {
            a = new c("DEFAULT", 0);
            b = new c("ACTIVITY_PORTRAIT", 1);
            c = new c("ACTIVITY_LANDSCAPE", 2);
            d = a();
        }

        private c(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ c[] a() {
            return new c[]{a, b, c};
        }

        public static c valueOf(String r1) {
            return (c) Enum.valueOf(c.class, r1);
        }

        public static c[] values() {
            return (c[]) d.clone();
        }
    }

    public class d {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        final /* synthetic */ b f;

        private d(b r4) {
            this.f = r4;
            this.a = AppLovinSdkUtils.dpToPx(com.applovin.impl.sdk.k.k(), r4.m());
            this.b = AppLovinSdkUtils.dpToPx(com.applovin.impl.sdk.k.k(), r4.o());
            this.c = AppLovinSdkUtils.dpToPx(com.applovin.impl.sdk.k.k(), r4.k());
            this.d = AppLovinSdkUtils.dpToPx(com.applovin.impl.sdk.k.k(), ((Integer) b.a(r4).a(oj.C1)).intValue());
            this.e = AppLovinSdkUtils.dpToPx(com.applovin.impl.sdk.k.k(), ((Integer) b.b(r4).a(oj.B1)).intValue());
        }

        /* synthetic */ d(b r1, a r2) {
            this(r1);
        }
    }

    public static final enum e extends Enum {
        public static final e a = null;
        public static final e b = null;
        public static final e c = null;
        public static final e d = null;
        public static final e f = null;
        private static final /* synthetic */ e[] g = null;

        static {
            a = new e("RESIZE_ASPECT", 0);
            b = new e("TOP", 1);
            c = new e("BOTTOM", 2);
            d = new e("LEFT", 3);
            f = new e("RIGHT", 4);
            g = a();
        }

        private e(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ e[] a() {
            return new e[]{a, b, c, d, f};
        }

        public static e valueOf(String r1) {
            return (e) Enum.valueOf(e.class, r1);
        }

        public static e[] values() {
            return (e[]) g.clone();
        }
    }

    public b(JSONObject r1, JSONObject r2, com.applovin.impl.sdk.k r3) {
        super(r1, r2, r3);
        this.f = CollectionUtils.synchronizedList();
        this.g = new AtomicBoolean();
        this.h = new AtomicBoolean();
        this.i = new AtomicReference();
        this.j = new Bundle();
    }

    public static /* synthetic */ List A(b r0, ql r1) {
        return r0.b(r1);
    }

    public static /* synthetic */ List B(b r0, MotionEvent r1, boolean r2, ql r3) {
        return r0.a(r1, r2, r3);
    }

    public static /* synthetic */ Map C(b r0, ql r1) {
        return r0.c(r1);
    }

    public static /* synthetic */ List D(b r0, ql r1) {
        return r0.g(r1);
    }

    public static /* synthetic */ String E(ql r0) {
        return o(r0);
    }

    public static /* synthetic */ Boolean F(ql r0) {
        return t(r0);
    }

    public static /* synthetic */ List G(androidx.arch.core.util.a r0, ql r1) {
        return lambda$getOpenMeasurementVerificationScriptResources$2(r0, r1);
    }

    public static /* synthetic */ Map H(ql r0) {
        return m(r0);
    }

    public static /* synthetic */ Bundle I(ql r0) {
        return k(r0);
    }

    private List J() {
        return getIntegerListFromAdObject("multi_close_style", null);
    }

    public static /* synthetic */ List J(b r0, MotionEvent r1, boolean r2, boolean r3, ql r4) {
        return r0.a(r1, r2, r3, r4);
    }

    public static /* synthetic */ Boolean K(ql r0) {
        return v(r0);
    }

    public static /* synthetic */ List L(b r0, ql r1) {
        return r0.e(r1);
    }

    public static /* synthetic */ void M(String r0, ql r1) {
        a(r0, r1);
    }

    public static /* synthetic */ List N(b r0, ql r1) {
        return r0.r(r1);
    }

    public static /* synthetic */ String O(ql r0) {
        return p(r0);
    }

    public static /* synthetic */ List P(b r0, ql r1) {
        return r0.i(r1);
    }

    public static /* synthetic */ com.applovin.impl.adview.m Q(ql r0) {
        return s(r0);
    }

    public static /* synthetic */ List R(b r0, ql r1) {
        return r0.j(r1);
    }

    public static /* synthetic */ List S(b r0, JSONArray r1) {
        return r0.lambda$getOpenMeasurementVerificationScriptResources$1(r1);
    }

    public static /* synthetic */ List T(b r0, ql r1) {
        return r0.f(r1);
    }

    public static /* synthetic */ c5 U(ql r0) {
        return h(r0);
    }

    public static /* synthetic */ rq V(b r0, ql r1) {
        return r0.q(r1);
    }

    public static /* synthetic */ List W(b r0, ql r1) {
        return r0.d(r1);
    }

    private com.applovin.impl.adview.e.a a(boolean r1) {
        if (r1 == false) goto L5;
        return com.applovin.impl.adview.e.a.c;
    L5:
        return com.applovin.impl.adview.e.a.b;
    }

    static /* synthetic */ com.applovin.impl.sdk.k a(b r0) {
        return r0.sdk;
    }

    private /* synthetic */ List a(MotionEvent r9, boolean r10, ql r11) {
        return zp.a(r11.a("video_click_tracking_urls", new JSONObject()), a(r9, true, r10), null, Q(), Q0(), this.sdk);
    }

    private /* synthetic */ List a(MotionEvent r9, boolean r10, boolean r11, ql r12) {
        return zp.a(r12.a("click_tracking_urls", new JSONObject()), a(r9, r10, r11), c(r9, r10, r11), Q(), Q0(), this.sdk);
    }

    private /* synthetic */ List a(ql r4) {
        return zp.a(r4.a("ad_closed_urls", new JSONObject()), getClCode(), null, this.sdk);
    }

    private Map a(MotionEvent r6, boolean r7, boolean r8) {
        Point r0 = x3.b(com.applovin.impl.sdk.k.k());
        HashMap r1 = new HashMap(7);
        r1.put("{CLCODE}", getClCode());
        float r2 = -1.0f;
        if (r6 == null) goto L5;
        float r3 = r6.getRawX();
    L6:
        r1.put("{CLICK_X}", String.valueOf(r3));
        if (r6 == null) goto L9;
        r2 = r6.getRawY();
    L9:
        r1.put("{CLICK_Y}", String.valueOf(r2));
        r1.put("{SCREEN_WIDTH}", String.valueOf(r0.x));
        r1.put("{SCREEN_HEIGHT}", String.valueOf(r0.y));
        r1.put("{IS_VIDEO_CLICK}", String.valueOf(r7));
        r1.put("{IS_INSTALL}", String.valueOf(r8));
        return r1;
    L5:
        r3 = -1.0f;
        goto L6
    }

    private static /* synthetic */ void a(String r2, ql r3) {
        JsonUtils.putString(r3.a("video_button_properties", null), "video_button_html", r2);
    }

    static /* synthetic */ com.applovin.impl.sdk.k b(b r0) {
        return r0.sdk;
    }

    private /* synthetic */ List b(ql r4) {
        return zp.a(r4.a("app_killed_urls", new JSONObject()), getClCode(), null, this.sdk);
    }

    private String c(MotionEvent r3, boolean r4, boolean r5) {
        String r0 = getStringFromAdObject("click_tracking_url", null);
        Map r6 = a(r3, r4, r5);
        if (r0 != null) goto L5;
        return null;
    L5:
        return StringUtils.replace(r0, r6);
    }

    public static /* synthetic */ List c(b r0, ql r1) {
        return r0.a(r1);
    }

    private /* synthetic */ Map c(ql r4) {
        return JsonUtils.toStringMap(r4.a("custom_tabs_http_headers", new JSONObject()));
    L4:
        e = move-exception;
        this.sdk.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L9;
        this.sdk.L().a("DirectAd", "Failed to retrieve http headers for Custom Tabs", e);
    L9:
        return new HashMap();
    }

    private /* synthetic */ List d(ql r4) {
        return zp.a(r4.a("custom_tabs_navigation_aborted_urls", new JSONObject()), getClCode(), null, this.sdk);
    }

    private /* synthetic */ List e(ql r4) {
        return zp.a(r4.a("custom_tabs_navigation_failed_urls", new JSONObject()), getClCode(), null, this.sdk);
    }

    private /* synthetic */ List f(ql r4) {
        return zp.a(r4.a("custom_tabs_navigation_finished_urls", new JSONObject()), getClCode(), null, this.sdk);
    }

    private /* synthetic */ List g(ql r4) {
        return zp.a(r4.a("custom_tabs_navigation_started_urls", new JSONObject()), getClCode(), null, this.sdk);
    }

    private static /* synthetic */ c5 h(ql r2) {
        JSONObject r3 = r2.a("custom_tabs_settings", null);
        if (r3 != null) goto L5;
        return null;
    L5:
        return new c5(r3);
    }

    private /* synthetic */ List i(ql r4) {
        return zp.a(r4.a("custom_tabs_tab_hidden_urls", new JSONObject()), getClCode(), null, this.sdk);
    }

    private /* synthetic */ List j(ql r4) {
        return zp.a(r4.a("custom_tabs_tab_shown_urls", new JSONObject()), getClCode(), null, this.sdk);
    }

    private static /* synthetic */ Bundle k(ql r2) {
        return JsonUtils.toBundle(r2.a("ah_parameters", null));
    }

    private /* synthetic */ List l(ql r10) {
        return zp.a(r10.a("imp_urls", new JSONObject()), getClCode(), null, null, Q(), Q0(), this.sdk);
    }

    private /* synthetic */ List lambda$getOpenMeasurementVerificationScriptResources$1(JSONArray r8) {
        if (r8 == null) goto L4;
        ArrayList r0 = new ArrayList();
        int r1 = 0;
    L7:
        if (r1 >= r8.length()) goto L22;
        JSONObject r3 = JsonUtils.getJSONObject(r8, r1, null);
        URL r5 = new URL(JsonUtils.getString(r3, RemoteMessageConst.Notification.URL, null));     // Catch: Throwable -> L17
        String r4 = JsonUtils.getString(r3, "vendor_key", null);     // Catch: Throwable -> L17
        String r2 = JsonUtils.getString(r3, "parameters", null);     // Catch: Throwable -> L17
        if (StringUtils.isValidString(r4) == true) goto L12;
    L15:
        VerificationScriptResource r6 = VerificationScriptResource.createVerificationScriptResourceWithoutParameters(r5);     // Catch: Throwable -> L17
    L14:
        r0.add(r6);     // Catch: Throwable -> L17
    L21:
        r1 = r1 + 1;
        goto L7
    L12:
        if (StringUtils.isValidString(r2) == false) goto L15;
        r6 = VerificationScriptResource.createVerificationScriptResourceWithParameters(r4, r5, r2);     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        this.sdk.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L21;
        this.sdk.L().a("DirectAd", "Failed to parse OMID verification script resource", th);
        goto L21
    L22:
        return r0;
    L4:
        return Collections.emptyList();
    }

    private static /* synthetic */ List lambda$getOpenMeasurementVerificationScriptResources$2(androidx.arch.core.util.a r2, ql r3) {
        return (List) r2.apply(r3.a("omid_verification_script_resources", null));
    }

    private static /* synthetic */ Map m(ql r2) {
        return JsonUtils.toStringMap(r2.a("http_headers_for_postbacks", new JSONObject()));
    L4:
        e = move-exception;
        throw new RuntimeException(e);
    }

    private static /* synthetic */ String n(ql r2) {
        return JsonUtils.getString(r2.a("video_button_properties", null), "video_button_base_url", "/");
    }

    private static /* synthetic */ String o(ql r2) {
        return JsonUtils.getString(r2.a("video_button_properties", null), "video_button_html", "");
    }

    private String o0() {
        String r0 = getStringFromAdObject("video_end_url", null);
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.replace("{CLCODE}", getClCode());
    }

    private static /* synthetic */ String p(ql r2) {
        return JsonUtils.getString(r2.a("video_button_properties", null), "video_button_html_url", "");
    }

    private /* synthetic */ rq q(ql r3) {
        return new rq(r3.a("video_button_properties", null), this.sdk);
    }

    private /* synthetic */ List r(ql r4) {
        return zp.a(r4.a("video_end_urls", new JSONObject()), getClCode(), o0(), this.sdk);
    }

    private static /* synthetic */ com.applovin.impl.adview.m s(ql r2) {
        JSONObject r3 = r2.a("web_view_settings", null);
        if (r3 != null) goto L5;
        return null;
    L5:
        return new com.applovin.impl.adview.m(r3);
    }

    private static /* synthetic */ Boolean t(ql r2) {
        return JsonUtils.getBoolean(r2.a("video_button_properties", null), "should_cache_video_button_html_assets", Boolean.FALSE);
    }

    private static /* synthetic */ Boolean u(ql r2) {
        return JsonUtils.getBoolean(r2.a("video_button_properties", null), "should_cache_video_button_html_url_contents", Boolean.FALSE);
    }

    private static /* synthetic */ Boolean v(ql r2) {
        return JsonUtils.getBoolean(r2.a("video_button_properties", null), "should_respect_whitelist_when_retrieving_video_button_html_from_url", Boolean.FALSE);
    }

    public static /* synthetic */ String x(ql r0) {
        return n(r0);
    }

    public static /* synthetic */ Boolean y(ql r0) {
        return u(r0);
    }

    public static /* synthetic */ List z(b r0, ql r1) {
        return r0.l(r1);
    }

    public List A() {
        return getStringListFromAdObject("custom_tabs_warmup_urls", Collections.emptyList());
    }

    public boolean A0() {
        return getBooleanFromAdObject("custom_tabs_enabled", Boolean.FALSE);
    }

    public boolean B() {
        return getBooleanFromAdObject("dismiss_on_skip", Boolean.FALSE);
    }

    public boolean B0() {
        return getBooleanFromAdObject("forward_lifecycle_events_to_webview", Boolean.FALSE);
    }

    public int C() {
        return getIntFromAdObject("poststitial_dismiss_forward_delay_millis", -1);
    }

    public boolean C0() {
        return getBooleanFromAdObject("lock_current_orientation", Boolean.FALSE);
    }

    public int D() {
        return getIntFromAdObject("poststitial_shown_forward_delay_millis", -1);
    }

    public AtomicBoolean D0() {
        return this.g;
    }

    public int E() {
        return zp.a(getIntFromAdObject("graphic_completion_percent", -1), 90);
    }

    public boolean E0() {
        return getBooleanFromAdObject("lhs_skip_button", (Boolean) this.sdk.a(oj.r2));
    }

    public List F() {
        ql r0 = this.synchronizedAdObject;
        if (r0 != null) goto L5;
        Object r1 = this.adObjectLock;
        monitor-enter(r1);
        List r2 = zp.a(getJsonObjectFromAdObject("imp_urls", new JSONObject()), getClCode(), null, null, Q(), Q0(), this.sdk);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r2;
    L11:
        th = move-exception;
        throw th;
    L5:
        return (List) r0.a(new s(this));
    }

    public boolean F0() {
        return getBooleanFromAdObject("video_clickable", Boolean.FALSE);
    }

    public boolean G() {
        return getBooleanFromAdObject("playback_requires_user_action", Boolean.TRUE);
    }

    public abstract boolean G0();

    public String H() {
        return getStringFromFullResponse("event_id", null);
    }

    public boolean H0() {
        if (zp.h(com.applovin.impl.sdk.k.k()) == false) goto L5;
    L10:
        boolean r0 = true;
    L12:
        return getBooleanFromAdObject("web_contents_debugging_enabled", Boolean.valueOf(r0));
    L5:
        if (zp.f(com.applovin.impl.sdk.k.k()) == true) goto L10;
        if (((Boolean) this.sdk.a(oj.n6)).booleanValue() == true) goto L10;
        r0 = false;
        goto L12
    }

    public List I() {
        List r0 = J();
        if (r0 == null) goto L9;
        ArrayList r1 = new ArrayList(r0.size());
        Iterator r2 = r0.iterator();
    L6:
        if (r2.hasNext() == false) goto L8;
        r1.add(a(((Integer) r2.next()).intValue()));
        goto L6
    L8:
        return r1;
    L9:
        return null;
    }

    public boolean I0() {
        return getBooleanFromAdObject("web_video", Boolean.FALSE);
    }

    public abstract void J0();

    public List K() {
        return getIntegerListFromAdObject("multi_close_delay_graphic", null);
    }

    public boolean K0() {
        return getBooleanFromAdObject("should_apply_mute_setting_to_poststitial", Boolean.FALSE);
    }

    public Uri L() {
        String r0 = getStringFromAdObject("mute_image", "https://assets.applovin.com/sound_off.png");
        if (StringUtils.isValidString(r0) == true) goto L5;
        return null;
    L5:
        return Uri.parse(r0);
    }

    public boolean L0() {
        return getBooleanFromAdObject("should_apply_web_view_settings_to_web_view_button", (Boolean) this.sdk.a(oj.r6));
    }

    public String M() {
        return getStringFromAdObject("nia_button_title", "");
    }

    public boolean M0() {
        ql r0 = this.synchronizedAdObject;
        if (r0 == null) goto L7;
        Boolean r1 = (Boolean) r0.a(new u());
    L6:
        return r1.booleanValue();
    L7:
        r1 = JsonUtils.getBoolean(getJsonObjectFromAdObject("video_button_properties", null), "should_cache_video_button_html_assets", Boolean.FALSE);
        goto L6
    }

    public String N() {
        return getStringFromAdObject("nia_message", "");
    }

    public boolean N0() {
        ql r0 = this.synchronizedAdObject;
        if (r0 == null) goto L7;
        Boolean r1 = (Boolean) r0.a(new m());
    L6:
        return r1.booleanValue();
    L7:
        r1 = JsonUtils.getBoolean(getJsonObjectFromAdObject("video_button_properties", null), "should_cache_video_button_html_url_contents", Boolean.FALSE);
        goto L6
    }

    public String O() {
        return getStringFromAdObject("nia_title", "");
    }

    public boolean O0() {
        return this.h.get();
    }

    public abstract String P();

    public boolean P0() {
        return getBooleanFromAdObject("custom_tabs_should_track_events", Boolean.FALSE);
    }

    public Map Q() {
        HashMap r0 = new HashMap();
        ql r1 = this.synchronizedAdObject;     // Catch: JSONException -> L9
        if (r1 == null) goto L6;
        Map<String, String> r2 = (Map) r1.a(new t());     // Catch: JSONException -> L9
    L7:
        r0.putAll(r2);     // Catch: JSONException -> L9
    L14:
        if (getBooleanFromAdObject("use_webview_ua_for_postbacks", Boolean.FALSE) == false) goto L16;
        r0.put("User-Agent", tr.a());
    L16:
        return r0;
    L6:
        r2 = JsonUtils.toStringMap(getJsonObjectFromAdObject("http_headers_for_postbacks", new JSONObject()));     // Catch: JSONException -> L9
    L9:
        e = move-exception;
        this.sdk.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L14;
        this.sdk.L().a("DirectAd", "Failed to retrieve http headers for postbacks", e);
        goto L14
    }

    public boolean Q0() {
        return getBooleanFromAdObject("fire_postbacks_from_webview", Boolean.FALSE);
    }

    public EnumC0139b R() {
        String r0 = getStringFromAdObject("poststitial_dismiss_type", null);
        if (StringUtils.isValidString(r0) == false) goto L13;
        if ("dismiss".equalsIgnoreCase(r0) == false) goto L9;
        return EnumC0139b.b;
    L9:
        if ("no_dismiss".equalsIgnoreCase(r0) == false) goto L13;
        return EnumC0139b.c;
    L13:
        return EnumC0139b.a;
    }

    public boolean R0() {
        return getBooleanFromAdObject("should_forward_close_button_tapped_to_poststitial", Boolean.FALSE);
    }

    public int S() {
        return getColorFromAdObject("postitial_progress_bar_color", -922746881);
    }

    public boolean S0() {
        return getBooleanFromAdObject("avoms", Boolean.FALSE);
    }

    public long T() {
        return getLongFromAdObject("postitial_progress_bar_total_ms", -1);
    }

    public boolean T0() {
        return getBooleanFromAdObject("report_reward_percent_include_close_delay", Boolean.TRUE);
    }

    public long U() {
        long r3 = getLongFromAdObject("report_reward_duration", -1);
        if (r3 >= 0) goto L5;
        return -1;
    L5:
        return TimeUnit.SECONDS.toMillis(r3);
    }

    public boolean U0() {
        return getBooleanFromAdObject("require_interaction_for_click", Boolean.FALSE);
    }

    public int V() {
        return getIntFromAdObject("report_reward_percent", -1);
    }

    public boolean V0() {
        return getBooleanFromAdObject("sruifwvc", Boolean.FALSE);
    }

    public List W() {
        String r0 = getStringFromAdObject("required_html_resources", null);
        if (r0 == null) goto L6;
        return CollectionUtils.explode(r0);
    L6:
        return Collections.emptyList();
    }

    public boolean W0() {
        return getBooleanFromAdObject("respect_adview_fully_watched", Boolean.FALSE);
    }

    public List X() {
        String r0 = getStringFromAdObject("resource_cache_prefix", null);
        if (r0 == null) goto L7;
        return CollectionUtils.explode(r0);
    L7:
        return this.sdk.c(oj.Z0);
    }

    public boolean X0() {
        ql r0 = this.synchronizedAdObject;
        if (r0 == null) goto L7;
        Boolean r1 = (Boolean) r0.a(new n());
    L6:
        return r1.booleanValue();
    L7:
        r1 = JsonUtils.getBoolean(getJsonObjectFromAdObject("video_button_properties", null), "should_respect_whitelist_when_retrieving_video_button_html_from_url", Boolean.FALSE);
        goto L6
    }

    public String Y() {
        return getStringFromAdObject("text_rewarded_inter_alert_body", "");
    }

    public boolean Y0() {
        return getBooleanFromAdObject("show_nia", Boolean.FALSE);
    }

    public String Z() {
        return getStringFromAdObject("text_rewarded_inter_alert_ok_action", "OK!");
    }

    public boolean Z0() {
        if (AppLovinAdType.AUTO_INCENTIVIZED != getType()) goto L5;
        boolean r0 = true;
    L7:
        return getBooleanFromAdObject("show_rewarded_interstitial_overlay_alert", Boolean.valueOf(r0));
    L5:
        r0 = false;
        goto L7
    }

    protected com.applovin.impl.adview.e.a a(int r2) {
        if (r2 != 1) goto L7;
        return com.applovin.impl.adview.e.a.c;
    L7:
        if (r2 != 2) goto L11;
        return com.applovin.impl.adview.e.a.d;
    L11:
        if (r2 != 3) goto L15;
        return com.applovin.impl.adview.e.a.f;
    L15:
        return com.applovin.impl.adview.e.a.b;
    }

    public List a(final MotionEvent r11, final boolean r12) {
        ql r0 = this.synchronizedAdObject;
        if (r0 == null) goto L5;
        List r1 = (List) r0.a(new b0(this, r11, r12));
    L11:
        if (r1.isEmpty() == true) goto L13;
        return r1;
    L13:
        return b(r11, true, r12);
    L5:
        Object r2 = this.adObjectLock;
        monitor-enter(r2);
        List r3 = zp.a(getJsonObjectFromAdObject("video_click_tracking_urls", new JSONObject()), a(r11, true, r12), null, Q(), Q0(), this.sdk);     // Catch: Throwable -> L14
        monitor-exit(r2);     // Catch: Throwable -> L14
        r1 = r3;
    L14:
        th = move-exception;
        throw th;
    }

    public void a(Uri r2) {
        this.f.add(r2);
    }

    public void a(ch r2) {
        this.i.set(r2);
    }

    public void a(final String r4) {
        ql r0 = this.synchronizedAdObject;
        if (r0 == null) goto L5;
        r0.a(new l(r4));
        return;
    L5:
        Object r1 = this.adObjectLock;
        monitor-enter(r1);
        JsonUtils.putString(getJsonObjectFromAdObject("video_button_properties", null), "video_button_html", r4);     // Catch: Throwable -> L10
        monitor-exit(r1);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public String a0() {
        return getStringFromAdObject("text_rewarded_inter_alert_title", "Watch a video to earn a reward!");
    }

    public boolean a1() {
        return getBooleanFromAdObject("sscomt", Boolean.FALSE);
    }

    public List b(final MotionEvent r10, final boolean r11, final boolean r12) {
        ql r0 = this.synchronizedAdObject;
        if (r0 != null) goto L5;
        Object r1 = this.adObjectLock;
        monitor-enter(r1);
        List r13 = zp.a(getJsonObjectFromAdObject("click_tracking_urls", new JSONObject()), a(r10, r11, r12), c(r10, r11, r12), Q(), Q0(), this.sdk);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r13;
    L11:
        th = move-exception;
        throw th;
    L5:
        return (List) r0.a(new f0(this, r10, r11, r12));
    }

    public void b() {
        this.h.set(true);
    }

    public void b(Uri r4) {
        ql r0 = this.synchronizedAdObject;
        if (r0 == null) goto L5;
        r0.b("mute_image", r4.toString());
        return;
    L5:
        Object r1 = this.adObjectLock;
        monitor-enter(r1);
        JsonUtils.putString(this.adObject, "mute_image", r4.toString());     // Catch: Throwable -> L10
        monitor-exit(r1);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public void b(boolean r4) {
        ql r0 = this.synchronizedAdObject;
        if (r0 == null) goto L5;
        r0.a("html_resources_cached", r4);
        return;
    L5:
        Object r1 = this.adObjectLock;
        monitor-enter(r1);
        JsonUtils.putBoolean(this.adObject, "html_resources_cached", r4);     // Catch: Throwable -> L10
        monitor-exit(r1);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public com.applovin.impl.adview.e.a b0() {
        int r0 = getIntFromAdObject("skip_style", -1);
        if (r0 != (-1)) goto L6;
        return n();
    L6:
        return a(r0);
    }

    public boolean b1() {
        String r0 = this.sdk.g0().getExtraParameters().get("should_use_exoplayer_if_available");
        if (StringUtils.isValidString(r0) == false) goto L7;
        return Boolean.parseBoolean(r0);
    L7:
        return getBooleanFromAdObject("suep", Boolean.FALSE);
    }

    public List c() {
        ql r0 = this.synchronizedAdObject;
        if (r0 != null) goto L5;
        Object r1 = this.adObjectLock;
        monitor-enter(r1);
        List r2 = zp.a(getJsonObjectFromAdObject("ad_closed_urls", new JSONObject()), getClCode(), null, this.sdk);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r2;
    L11:
        th = move-exception;
        throw th;
    L5:
        return (List) r0.a(new i(this));
    }

    public void c(Uri r4) {
        ql r0 = this.synchronizedAdObject;
        if (r0 == null) goto L5;
        r0.b("unmute_image", r4.toString());
        return;
    L5:
        Object r1 = this.adObjectLock;
        monitor-enter(r1);
        JsonUtils.putString(this.adObject, "unmute_image", r4.toString());     // Catch: Throwable -> L10
        monitor-exit(r1);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public List c0() {
        return getStringListFromAdObject("substrings_for_disabled_click_logic", Collections.emptyList());
    }

    public boolean c1() {
        return getBooleanFromAdObject("upiosp", Boolean.FALSE);
    }

    public long d() {
        return getLongFromAdObject("ad_reshow_delay_on_app_launch_ms", -1);
    }

    public List d(MotionEvent r3, boolean r4, boolean r5) {
        List<String> r0 = getStringListFromAdObject("privacy_sandbox_click_attribution_urls", Collections.emptyList());
        if (r0.isEmpty() == false) goto L5;
        return r0;
    L5:
        Map r6 = a(r3, r4, r5);
        ArrayList r7 = new ArrayList(r0.size());
        Iterator<String> r8 = r0.iterator();
    L7:
        if (r8.hasNext() == false) goto L9;
        r7.add(StringUtils.replace(r8.next(), r6));
        goto L7
    L9:
        return r7;
    }

    public c d0() {
        c r0 = c.a;
        String r1 = getStringFromAdObject("ad_target", r0.toString()).toUpperCase(Locale.ENGLISH);
        if ("ACTIVITY_PORTRAIT".equalsIgnoreCase(r1) == false) goto L7;
        return c.b;
    L7:
        if ("ACTIVITY_LANDSCAPE".equalsIgnoreCase(r1) == true) goto L9;
        return r0;
    L9:
        return c.c;
    }

    public Bundle e() {
        return this.j;
    }

    public Uri e0() {
        String r0 = getStringFromAdObject("unmute_image", "https://assets.applovin.com/sound_on.png");
        if (StringUtils.isValidString(r0) == true) goto L5;
        return null;
    L5:
        return Uri.parse(r0);
    }

    public ch f() {
        return (ch) this.i.getAndSet(null);
    }

    public String f0() {
        ql r0 = this.synchronizedAdObject;
        if (r0 == null) goto L7;
        return (String) r0.a(new o());
    L7:
        return JsonUtils.getString(getJsonObjectFromAdObject("video_button_properties", null), "video_button_base_url", "/");
    }

    public List g() {
        ql r0 = this.synchronizedAdObject;
        if (r0 != null) goto L5;
        Object r1 = this.adObjectLock;
        monitor-enter(r1);
        List r2 = zp.a(getJsonObjectFromAdObject("app_killed_urls", new JSONObject()), getClCode(), null, this.sdk);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r2;
    L11:
        th = move-exception;
        throw th;
    L5:
        return (List) r0.a(new p(this));
    }

    public String g0() {
        ql r0 = this.synchronizedAdObject;
        if (r0 == null) goto L7;
        return (String) r0.a(new e0());
    L7:
        return JsonUtils.getString(getJsonObjectFromAdObject("video_button_properties", null), "video_button_html", "");
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.hg
    public abstract ig getAdEventTracker();

    public String getCachePrefix() {
        return getStringFromAdObject("cache_prefix", null);
    }

    @Override // com.applovin.impl.sdk.array.ArrayDirectDownloadAd
    public Bundle getDirectDownloadParameters() {
        ql r0 = this.synchronizedAdObject;
        if (r0 == null) goto L7;
        return (Bundle) r0.a(new g());
    L7:
        return JsonUtils.toBundle(getJsonObjectFromAdObject("ah_parameters", null));
    }

    @Override // com.applovin.impl.sdk.array.ArrayDirectDownloadAd
    public String getDirectDownloadToken() {
        return getStringFromAdObject("ah_dd_token", null);
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.hg
    public String getOpenMeasurementContentUrl() {
        return getStringFromAdObject("omid_content_url", null);
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.hg
    public String getOpenMeasurementCustomReferenceData() {
        return getStringFromAdObject("omid_custom_ref_data", "");
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.hg
    public List getOpenMeasurementVerificationScriptResources() {
        final androidx.arch.core.util.a r0 = new f(this);
        ql r1 = this.synchronizedAdObject;
        if (r1 != null) goto L5;
        Object r2 = this.adObjectLock;
        monitor-enter(r2);
        List r3 = (List) r0.apply(getJsonArrayFromAdObject("omid_verification_script_resources", null));     // Catch: Throwable -> L11
        monitor-exit(r2);     // Catch: Throwable -> L11
        return r3;
    L11:
        th = move-exception;
        throw th;
    L5:
        return (List) r1.a(new q(r0));
    }

    public List getPrivacySandboxImpressionAttributionUrls() {
        List<String> r0 = getStringListFromAdObject("privacy_sandbox_impression_attribution_urls", Collections.emptyList());
        if (r0.isEmpty() == false) goto L5;
        return r0;
    L5:
        ArrayList r1 = new ArrayList(r0.size());
        String r2 = getClCode();
        Iterator<String> r3 = r0.iterator();
    L7:
        if (r3.hasNext() == false) goto L9;
        r1.add(r3.next().replace("{CLCODE}", r2));
        goto L7
    L9:
        return r1;
    }

    public String h() {
        String r0 = getStringFromAdObject("base_url", "/");
        if ("null".equalsIgnoreCase(r0) == false) goto L6;
        return null;
    L6:
        return r0;
    }

    public String h0() {
        ql r0 = this.synchronizedAdObject;
        if (r0 == null) goto L7;
        return (String) r0.a(new r());
    L7:
        return JsonUtils.getString(getJsonObjectFromAdObject("video_button_properties", null), "video_button_html_url", "");
    }

    public List i() {
        return this.f;
    }

    public rq i0() {
        ql r0 = this.synchronizedAdObject;
        if (r0 == null) goto L7;
        return (rq) r0.a(new c0(this));
    L7:
        return new rq(getJsonObjectFromAdObject("video_button_properties", null), this.sdk);
    }

    @Override // com.applovin.impl.sdk.array.ArrayDirectDownloadAd
    public boolean isDirectDownloadEnabled() {
        return StringUtils.isValidString(getDirectDownloadToken());
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.hg
    public abstract boolean isOpenMeasurementEnabled();

    public abstract Uri j();

    public abstract Uri j0();

    public int k() {
        return getIntFromAdObject("close_button_horizontal_margin", ((Integer) this.sdk.a(oj.f2)).intValue());
    }

    public long k0() {
        return getLongFromAdObject("close_delay", 0);
    }

    public d l() {
        if (this.k != null) goto L6;
        this.k = new d(this, null);
    L6:
        return this.k;
    }

    public long l0() {
        return TimeUnit.SECONDS.toMillis(getLongFromAdObject("close_delay_max_buffering_time_seconds", 5));
    }

    public int m() {
        return getIntFromAdObject("close_button_size", ((Integer) this.sdk.a(oj.g2)).intValue());
    }

    public int m0() {
        return zp.a(getIntFromAdObject("video_completion_percent", -1));
    }

    public com.applovin.impl.adview.e.a n() {
        List r0 = J();
        if (r0 != null) goto L5;
    L7:
        int r1 = -1;
    L8:
        int r2 = getIntFromAdObject("close_style", r1);
        if (r2 != (-1)) goto L12;
        return a(hasVideoUrl());
    L12:
        return a(r2);
    L5:
        if (r0.size() <= 0) goto L7;
        r1 = ((Integer) r0.get(0)).intValue();
        goto L8
    }

    public List n0() {
        ql r0 = this.synchronizedAdObject;
        if (r0 != null) goto L5;
        Object r1 = this.adObjectLock;
        monitor-enter(r1);
        List r2 = zp.a(getJsonObjectFromAdObject("video_end_urls", new JSONObject()), getClCode(), o0(), this.sdk);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r2;
    L11:
        th = move-exception;
        throw th;
    L5:
        return (List) r0.a(new y(this));
    }

    public int o() {
        return getIntFromAdObject("close_button_top_margin", ((Integer) this.sdk.a(oj.h2)).intValue());
    }

    public long p() {
        List r0 = K();
        if (r0 != null) goto L5;
    L7:
        long r3 = 0;
    L8:
        long r4 = getLongFromAdObject("close_delay_graphic", r3);
        if (r4 != (-1)) goto L11;
        return 0;
    L11:
        if (r4 != (-2)) goto L14;
        return 0;
    L14:
        return r4;
    L5:
        if (r0.size() <= 0) goto L7;
        r3 = ((Integer) r0.get(0)).intValue();
        goto L8
    }

    public e p0() {
        String r0 = getStringFromAdObject("video_gravity", null);
        if ("top".equals(r0) == false) goto L7;
        return e.b;
    L7:
        if ("bottom".equals(r0) == false) goto L11;
        return e.c;
    L11:
        if ("left".equals(r0) == false) goto L15;
        return e.d;
    L15:
        if ("right".equals(r0) == false) goto L19;
        return e.f;
    L19:
        return e.a;
    }

    public int q() {
        return getColorFromAdObject("countdown_color", -922746881);
    }

    public int q0() {
        return getColorFromAdObject("progress_bar_color", -922746881);
    }

    public int r() {
        return getIntFromAdObject("countdown_length", 0);
    }

    public boolean r0() {
        return getBooleanFromAdObject("progress_bar_enabled", Boolean.FALSE);
    }

    public Bundle s() {
        ql r0 = this.synchronizedAdObject;
        if (r0 == null) goto L20;
        Map r1 = (Map) r0.a(new z(this));
    L12:
        Bundle r2 = new Bundle();
        Iterator r3 = r1.entrySet().iterator();
    L14:
        if (r3.hasNext() == false) goto L17;
        Map.Entry r4 = (Map.Entry) r3.next();
        r2.putString((String) r4.getKey(), (String) r4.getValue());
        goto L14
    L17:
        if (getBooleanFromAdObject("custom_tabs_should_use_webview_ua", Boolean.FALSE) == false) goto L19;
        r2.putString("User-Agent", tr.a());
    L19:
        return r2;
    L20:
        r1 = JsonUtils.toStringMap(getJsonObjectFromAdObject("custom_tabs_http_headers", new JSONObject()));     // Catch: JSONException -> L7
    L7:
        e = move-exception;
        this.sdk.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L11;
        this.sdk.L().a("DirectAd", "Failed to retrieve http headers for Custom Tabs", e);
    L11:
        r1 = new HashMap();
        goto L12
    }

    public abstract Uri s0();

    public List t() {
        ql r0 = this.synchronizedAdObject;
        if (r0 != null) goto L5;
        Object r1 = this.adObjectLock;
        monitor-enter(r1);
        List r2 = zp.a(getJsonObjectFromAdObject("custom_tabs_navigation_aborted_urls", new JSONObject()), getClCode(), null, this.sdk);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r2;
    L11:
        th = move-exception;
        throw th;
    L5:
        return (List) r0.a(new h(this));
    }

    public int t0() {
        if (zp.a(getSize()) == false) goto L6;
        int r0 = 1;
    L10:
        return getIntFromAdObject("whalt", r0);
    L6:
        if (((Boolean) this.sdk.a(oj.S5)).booleanValue() == false) goto L8;
        r0 = 0;
        goto L10
    L8:
        r0 = -1;
        goto L10
    }

    public List u() {
        ql r0 = this.synchronizedAdObject;
        if (r0 != null) goto L5;
        Object r1 = this.adObjectLock;
        monitor-enter(r1);
        List r2 = zp.a(getJsonObjectFromAdObject("custom_tabs_navigation_failed_urls", new JSONObject()), getClCode(), null, this.sdk);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r2;
    L11:
        th = move-exception;
        throw th;
    L5:
        return (List) r0.a(new a0(this));
    }

    public com.applovin.impl.adview.m u0() {
        ql r0 = this.synchronizedAdObject;
        if (r0 != null) goto L5;
        JSONObject r1 = getJsonObjectFromAdObject("web_view_settings", null);
        if (r1 != null) goto L9;
        return null;
    L9:
        return new com.applovin.impl.adview.m(r1);
    L5:
        return (com.applovin.impl.adview.m) r0.a(new k());
    }

    public List v() {
        ql r0 = this.synchronizedAdObject;
        if (r0 != null) goto L5;
        Object r1 = this.adObjectLock;
        monitor-enter(r1);
        List r2 = zp.a(getJsonObjectFromAdObject("custom_tabs_navigation_finished_urls", new JSONObject()), getClCode(), null, this.sdk);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r2;
    L11:
        th = move-exception;
        throw th;
    L5:
        return (List) r0.a(new w(this));
    }

    public List v0() {
        return CollectionUtils.explode(getStringFromAdObject("wlh", null));
    }

    public List w() {
        ql r0 = this.synchronizedAdObject;
        if (r0 != null) goto L5;
        Object r1 = this.adObjectLock;
        monitor-enter(r1);
        List r2 = zp.a(getJsonObjectFromAdObject("custom_tabs_navigation_started_urls", new JSONObject()), getClCode(), null, this.sdk);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r2;
    L11:
        th = move-exception;
        throw th;
    L5:
        return (List) r0.a(new j(this));
    }

    public List w0() {
        return CollectionUtils.explode(getStringFromAdObject("wls", ""));
    }

    public c5 x() {
        ql r0 = this.synchronizedAdObject;
        if (r0 != null) goto L5;
        JSONObject r1 = getJsonObjectFromAdObject("custom_tabs_settings", null);
        if (r1 != null) goto L9;
        return null;
    L9:
        return new c5(r1);
    L5:
        return (c5) r0.a(new d0());
    }

    public boolean x0() {
        return getBooleanFromAdObject("bvde", (Boolean) this.sdk.a(oj.Y5));
    }

    public List y() {
        ql r0 = this.synchronizedAdObject;
        if (r0 != null) goto L5;
        Object r1 = this.adObjectLock;
        monitor-enter(r1);
        List r2 = zp.a(getJsonObjectFromAdObject("custom_tabs_tab_hidden_urls", new JSONObject()), getClCode(), null, this.sdk);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r2;
    L11:
        th = move-exception;
        throw th;
    L5:
        return (List) r0.a(new v(this));
    }

    public boolean y0() {
        return getBooleanFromAdObject("lhs_close_button", (Boolean) this.sdk.a(oj.e2));
    }

    public List z() {
        ql r0 = this.synchronizedAdObject;
        if (r0 != null) goto L5;
        Object r1 = this.adObjectLock;
        monitor-enter(r1);
        List r2 = zp.a(getJsonObjectFromAdObject("custom_tabs_tab_shown_urls", new JSONObject()), getClCode(), null, this.sdk);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r2;
    L11:
        th = move-exception;
        throw th;
    L5:
        return (List) r0.a(new x(this));
    }

    public boolean z0() {
        return getBooleanFromAdObject("custom_tabs_client_warmup_enabled", Boolean.FALSE);
    }
}
