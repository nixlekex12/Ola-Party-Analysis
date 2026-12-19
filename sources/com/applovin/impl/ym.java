package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxErrorCodes;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ym extends zm implements AppLovinAdLoadListener {
    private final String r;
    private final AppLovinAdLoadListener s;
    private String t;
    private JSONObject u;
    private JSONObject v;
    private String w;

    public ym(JSONObject r7, MaxAdapterResponseParameters r8, MaxAdFormat r9, String r10, AppLovinAdLoadListener r11, com.applovin.impl.sdk.k r12) {
        super("TaskProcessNimbusAd", r7, r8, r9, r12);
        this.r = r10;
        this.s = r11;
    }

    private JSONObject a(JSONArray r7) {
        if (r7 != null) goto L5;
        return null;
    L5:
        JSONObject r0 = new JSONObject();
        int r1 = 0;
    L7:
        if (r1 >= r7.length()) goto L18;
        String r2 = r7.getString(r1);     // Catch: JSONException -> L13
        if (TextUtils.isEmpty(r2) == true) goto L17;
        r0.put(r2, "");     // Catch: JSONException -> L13
    L17:
        r1 = r1 + 1;
    L13:
        e = move-exception;
        this.k.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L17;
        this.k.L().a(this.b, "Failed to retrieve tracking url with a non-String value.", e);
        goto L17
    L18:
        return r0;
    }

    private JSONObject i() {
        JSONObject r0 = new JSONObject();
        JsonUtils.putString(r0, "Nimbus-Session-Id", this.r);
        return r0;
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void adReceived(AppLovinAd r4) {
        ((AppLovinAdImpl) r4).setMaxAdValue("creative_id", this.w);
        this.s.adReceived(r4);
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void failedToReceiveAd(int r2) {
        this.s.failedToReceiveAd(r2);
    }

    protected JSONObject h() {
        JSONObject r0 = a(this.t, this.v, this.u);
        JsonUtils.putString(r0, "cache_prefix", "nimbus");
        JsonUtils.putString(r0, "type", "nimbus");
        JsonUtils.putJSONObject(r0, "http_headers_for_postbacks", i());
        return r0;
    }

    @Override // java.lang.Runnable
    public void run() {
        String r0 = JsonUtils.getString(this.h, "markup", "");
        this.t = r0;
        if (TextUtils.isEmpty(r0) == false) goto L6;
        this.s.failedToReceiveAd(MaxErrorCodes.NO_FILL);
        return;
    L6:
        String r1 = JsonUtils.getString(this.h, "position", "");
        String r2 = JsonUtils.getString(this.h, "placement_id", "");
        String r3 = JsonUtils.getString(this.h, "auction_id", "");
        if (com.applovin.impl.sdk.t.a() == false) goto L9;
        this.c.a("TaskProcessNimbusAd", "Processing Nimbus ad (" + r1 + ") for placement: " + r2 + " with auction id: " + r3 + "...");
    L9:
        this.n = JsonUtils.getString(this.h, "network", "");
        this.w = JsonUtils.getString(this.h, "crid", null);
        JSONObject r4 = JsonUtils.getJSONObject(this.h, "trackers", new JSONObject());
        this.v = a(JsonUtils.getJSONArray(r4, "click_trackers", null));
        this.u = a(JsonUtils.getJSONArray(r4, "impression_trackers", null));
        JSONObject r5 = h();
        JSONObject r6 = a(r5);
        if (com.applovin.impl.sdk.t.a() == false) goto L12;
        this.c.a("TaskProcessNimbusAd", "Starting render task for Nimbus ad: " + r1 + "...");
    L12:
        this.k.l0().a(new cn(r5, r6, this.s, this.k), sm.b.a);
    }
}
