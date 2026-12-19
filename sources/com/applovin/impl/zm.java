package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class zm extends xl {
    private static JSONObject o;
    private static JSONObject p;
    private static JSONObject q;
    protected final JSONObject h;
    protected final MaxAdapterResponseParameters i;
    protected final MaxAdFormat j;
    protected final com.applovin.impl.sdk.k k;
    private final AppLovinAdSize l;
    private final AppLovinAdType m;
    protected String n;

    public zm(String r1, JSONObject r2, MaxAdapterResponseParameters r3, MaxAdFormat r4, com.applovin.impl.sdk.k r5) {
        super(r1, r5);
        this.h = r2;
        this.i = r3;
        this.j = r4;
        this.k = r5;
        this.l = a(r4);
        this.m = b(r4);
    }

    private static AppLovinAdSize a(MaxAdFormat r3) {
        if (r3.isFullscreenAd() == false) goto L7;
        return AppLovinAdSize.INTERSTITIAL;
    L7:
        if (MaxAdFormat.BANNER != r3) goto L11;
        return AppLovinAdSize.BANNER;
    L11:
        if (MaxAdFormat.LEADER != r3) goto L15;
        return AppLovinAdSize.LEADER;
    L15:
        if (MaxAdFormat.MREC != r3) goto L19;
        return AppLovinAdSize.MREC;
    L19:
        if (MaxAdFormat.NATIVE != r3) goto L23;
        return AppLovinAdSize.NATIVE;
    L23:
        throw new IllegalArgumentException("Unsupported ad format: " + r3);
    }

    private static AppLovinAdType b(MaxAdFormat r3) {
        if (r3.isAdViewAd() == true) goto L26;
        if (MaxAdFormat.INTERSTITIAL == r3) goto L26;
        if (MaxAdFormat.NATIVE != r3) goto L12;
        return AppLovinAdType.NATIVE;
    L12:
        if (MaxAdFormat.REWARDED != r3) goto L16;
        return AppLovinAdType.INCENTIVIZED;
    L16:
        if (MaxAdFormat.REWARDED_INTERSTITIAL != r3) goto L20;
        return AppLovinAdType.AUTO_INCENTIVIZED;
    L20:
        if (MaxAdFormat.APP_OPEN != r3) goto L24;
        return AppLovinAdType.APP_OPEN;
    L24:
        throw new IllegalArgumentException("Unsupported ad format: " + r3);
    L26:
        return AppLovinAdType.REGULAR;
    }

    private JSONObject b(pg r4) {
        JSONObject r0 = new JSONObject();
        JsonUtils.putJsonArray(r0, "assets", c(r4));
        JsonUtils.putJSONObject(r0, "link", e(r4));
        JsonUtils.putJsonArray(r0, "eventtrackers", d(r4));
        JsonUtils.putString(r0, "ver", r4.z());
        JSONObject r1 = new JSONObject();
        JsonUtils.putJSONObject(r1, "native", r0);
        JSONObject r2 = new JSONObject();
        JsonUtils.putString(r2, "version", r4.z());
        JsonUtils.putJSONObject(r2, "value", r1);
        return r2;
    }

    private JSONArray c(pg r8) {
        JSONArray r0 = new JSONArray();
        JSONObject r1 = new JSONObject();
        JsonUtils.putInt(r1, "id", 1);
        JSONObject r3 = new JSONObject();
        JsonUtils.putString(r3, "text", r8.y());
        JsonUtils.putJSONObject(r1, "title", r3);
        r0.put(r1);
        JSONObject r2 = new JSONObject();
        JsonUtils.putInt(r2, "id", 8);
        JSONObject r4 = new JSONObject();
        JsonUtils.putString(r4, "value", r8.p());
        JsonUtils.putJSONObject(r2, RemoteMessageConst.DATA, r4);
        r0.put(r2);
        JSONObject r5 = new JSONObject();
        JsonUtils.putInt(r5, "id", 4);
        JSONObject r6 = new JSONObject();
        JsonUtils.putString(r6, "value", r8.q());
        JsonUtils.putJSONObject(r5, RemoteMessageConst.DATA, r6);
        r0.put(r5);
        if (StringUtils.isValidString(r8.w()) == false) goto L5;
        JSONObject r7 = new JSONObject();
        JsonUtils.putInt(r7, "id", 2);
        JSONObject r9 = new JSONObject();
        JsonUtils.putString(r9, RemoteMessageConst.Notification.URL, r8.w());
        JsonUtils.putInt(r9, "w", r8.x());
        JsonUtils.putInt(r9, "h", r8.v());
        JsonUtils.putJSONObject(r7, "img", r9);
        r0.put(r7);
    L5:
        return r0;
    }

    private JSONArray d(pg r8) {
        JSONArray r0 = new JSONArray();
        Iterator r1 = r8.t().iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        String r2 = (String) r1.next();
        JSONObject r6 = new JSONObject();
        JsonUtils.putString(r6, RemoteMessageConst.Notification.URL, r2);
        JsonUtils.putInt(r6, "event", 1);
        JsonUtils.putInt(r6, "method", 1);
        r0.put(r6);
        goto L4
    L6:
        Iterator r9 = r8.u().iterator();
    L8:
        if (r9.hasNext() == false) goto L10;
        String r3 = (String) r9.next();
        JSONObject r4 = new JSONObject();
        JsonUtils.putString(r4, RemoteMessageConst.Notification.URL, r3);
        JsonUtils.putInt(r4, "type", 1);
        JsonUtils.putInt(r4, "method", 2);
        r0.put(r4);
        goto L8
    L10:
        return r0;
    }

    private JSONObject e() {
        JSONObject r0 = o;
        if (r0 == null) goto L5;
        return r0;
    L5:
        JSONObject r1 = new JSONObject();
        JsonUtils.putInt(r1, "ad_id", 0);
        JsonUtils.putString(r1, "base_url", "file://");
        JsonUtils.putString(r1, "graphic_background_color", "#000000");
        JsonUtils.putBoolean(r1, "lock_current_orientation", true);
        JsonUtils.putBoolean(r1, "omsdk_enabled", false);
        JsonUtils.putBoolean(r1, "playback_requires_user_action", true);
        JsonUtils.putString(r1, "presentation_mode", "activity");
        JsonUtils.putBoolean(r1, "unhide_adview_on_render", true);
        JsonUtils.putJSONObject(r1, "web_view_settings", g());
        o = r1;
        return r1;
    }

    private JSONObject e(pg r4) {
        JSONObject r0 = new JSONObject();
        JsonUtils.putString(r0, RemoteMessageConst.Notification.URL, r4.r());
        JsonUtils.putJsonArray(r0, "clicktrackers", r4.s());
        return r0;
    }

    private JSONObject f() {
        JSONObject r0 = p;
        if (r0 == null) goto L5;
        return r0;
    L5:
        JSONObject r1 = new JSONObject();
        JsonUtils.putInt(r1, "ad_id", 0);
        JsonUtils.putBoolean(r1, "uerp", true);
        JsonUtils.putString(r1, "presentation_mode", "activity");
        JsonUtils.putJSONObject(r1, "web_view_settings", g());
        p = r1;
        return r1;
    }

    private static JSONObject g() {
        JSONObject r0 = q;
        if (r0 == null) goto L5;
        return r0;
    L5:
        JSONObject r1 = new JSONObject();
        JsonUtils.putBoolean(r1, "allow_file_access", true);
        q = r1;
        return r1;
    }

    protected JSONObject a(pg r4) {
        JSONObject r0 = f();
        JsonUtils.putAll(r0, JsonUtils.deserialize(this.i.getServerParameters().getString("ad_object")));
        JsonUtils.putJSONObject(r0, "ortb_response", b(r4));
        return r0;
    }

    protected JSONObject a(String r4, JSONObject r5, JSONObject r6) {
        JSONObject r0 = e();
        JsonUtils.putAll(r0, JsonUtils.deserialize(this.i.getServerParameters().getString("ad_object")));
        JsonUtils.putString(r0, "html", r4);
        JsonUtils.putJSONObject(r0, "click_tracking_urls", r5);
        JsonUtils.putJSONObject(r0, "imp_urls", r6);
        return r0;
    }

    protected JSONObject a(JSONObject r4) {
        JSONObject r0 = new JSONObject();
        JsonUtils.putString(r0, "ad_size", this.l.toString());
        JsonUtils.putString(r0, "ad_type", this.m.toString());
        JsonUtils.putString(r0, "dsp_name", this.n);
        JsonUtils.putInt(r0, "status", CrashConfig.DEFAULT_MAX_NO_OF_LINES);
        JSONArray r1 = new JSONArray();
        r1.put(r4);
        JsonUtils.putJsonArray(r0, "ads", r1);
        return r0;
    }
}
