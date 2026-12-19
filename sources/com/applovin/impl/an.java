package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class an extends zm {
    private final AppLovinNativeAdLoadListener r;
    private final pg.a s;
    private String t;
    private String u;
    private String v;
    private String w;

    public an(JSONObject r7, MaxAdapterResponseParameters r8, MaxAdFormat r9, AppLovinNativeAdLoadListener r10, com.applovin.impl.sdk.k r11) {
        super("TaskProcessTaboolaAd", r7, r8, r9, r11);
        this.s = pg.o();
        this.t = "";
        this.u = "";
        this.v = "";
        this.w = null;
        this.r = r10;
    }

    private String a(Object r5, String r6, String r7) {
        if ((r5 instanceof JSONObject) == true) goto L5;
        return null;
    L5:
        JSONObject r8 = (JSONObject) r5;
        String r0 = JsonUtils.getString(r8, "onEvent", "");
        String r2 = JsonUtils.getString(r8, "type", "");
        if (StringUtils.isValidString(r6) == false) goto L11;
        if (r6.equalsIgnoreCase(r0) == true) goto L11;
        return null;
    L11:
        if (StringUtils.isValidString(r7) == false) goto L16;
        if (r7.equalsIgnoreCase(r2) == true) goto L16;
        return null;
    L16:
        return JsonUtils.getString(r8, "value", null);
    }

    private List a(JSONArray r8, JSONArray r9) {
        ArrayList r0 = new ArrayList();
        int r2 = 0;
        if (r8 == null) goto L12;
        int r4 = 0;
    L6:
        if (r4 >= r8.length()) goto L12;
        String r5 = a(JsonUtils.getObjectAtIndex(r8, r4, null), null, "script");
        if (TextUtils.isEmpty(r5) == true) goto L11;
        r0.add(Uri.decode(r5));
    L11:
        r4 = r4 + 1;
    L12:
        if (r9 != null) goto L14;
    L20:
        return r0;
    L14:
        if (r2 >= r9.length()) goto L20;
        String r10 = a(JsonUtils.getObjectAtIndex(r9, r2, null), null, "script");
        if (TextUtils.isEmpty(r10) == true) goto L19;
        r0.add(Uri.decode(r10));
    L19:
        r2 = r2 + 1;
        goto L14
    }

    private List a(JSONObject r12, JSONArray r13, JSONArray r14) {
        ArrayList r0 = new ArrayList();
        String r3 = JsonUtils.getString(r12, "available", null);
        if (StringUtils.isValidString(r3) == true) goto L5;
    L8:
        String r15 = JsonUtils.getString(r12, "visible", null);
        if (StringUtils.isValidString(r15) == true) goto L11;
    L14:
        int r16 = 0;
        if (r13 == null) goto L31;
        int r7 = 0;
    L18:
        if (r7 >= r13.length()) goto L31;
        Object r8 = JsonUtils.getObjectAtIndex(r13, r7, null);
        String r9 = a(r8, "available", "pixel");
        if (StringUtils.isValidString(r9) == true) goto L24;
        r9 = a(r8, "visible", "pixel");
    L24:
        if (TextUtils.isEmpty(r9) == true) goto L30;
        if (com.applovin.impl.sdk.t.a() == false) goto L29;
        this.c.a("TaskProcessTaboolaAd", "Processed impression URL: " + r9);
    L29:
        r0.add(r9);
    L30:
        r7 = r7 + 1;
    L31:
        if (r14 != null) goto L33;
    L42:
        return r0;
    L33:
        if (r16 >= r14.length()) goto L42;
        String r17 = a(JsonUtils.getObjectAtIndex(r14, r16, null), null, "pixel");
        if (TextUtils.isEmpty(r17) == true) goto L41;
        if (com.applovin.impl.sdk.t.a() == false) goto L40;
        this.c.a("TaskProcessTaboolaAd", "Processed impression URL: " + r17);
    L40:
        r0.add(r17);
    L41:
        r16 = r16 + 1;
        goto L33
    L11:
        if (com.applovin.impl.sdk.t.a() == false) goto L13;
        this.c.a("TaskProcessTaboolaAd", "Processed impression URL: " + r15);
    L13:
        r0.add(r15);
        goto L14
    L5:
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        this.c.a("TaskProcessTaboolaAd", "Processed impression URL: " + r3);
    L7:
        r0.add(r3);
        goto L8
    }

    private JSONArray a(JSONObject r9, JSONArray r10) {
        JSONArray r0 = new JSONArray();
        String r11 = JsonUtils.getString(r9, "click", null);
        if (StringUtils.isValidString(r11) == true) goto L5;
    L8:
        if (r10 == null) goto L20;
        int r12 = 0;
    L11:
        if (r12 >= r10.length()) goto L20;
        String r3 = a(JsonUtils.getObjectAtIndex(r10, r12, null), "click", "pixel");
        if (TextUtils.isEmpty(r3) == true) goto L19;
        if (com.applovin.impl.sdk.t.a() == false) goto L18;
        this.c.a("TaskProcessTaboolaAd", "Processed click tracking URL: " + r3);
    L18:
        r0.put(r3);
    L19:
        r12 = r12 + 1;
    L20:
        return r0;
    L5:
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        this.c.a("TaskProcessTaboolaAd", "Processed click tracking URL: " + r11);
    L7:
        r0.put(r11);
        goto L8
    }

    protected JSONObject h() {
        JSONObject r0 = a(this.s.a());
        JsonUtils.putString(r0, "cache_prefix", "taboola_");
        JsonUtils.putString(r0, "type", "taboola");
        JsonUtils.putString(r0, "privacy_url", this.w);
        return r0;
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONArray r0 = JsonUtils.getJSONArray(this.h, "placements", new JSONArray());
        if (r0.length() == 0) goto L5;
        JSONObject r1 = JsonUtils.getJSONObject(r0, 0, new JSONObject());
        JSONArray r2 = JsonUtils.getJSONArray(r1, "list", new JSONArray());
        String r7 = JsonUtils.getString(r1, "name", "");
        if (r2.length() == 0) goto L12;
        JSONObject r3 = JsonUtils.getJSONObject(r2, 0, new JSONObject());
        this.t = JsonUtils.getString(r3, "id", "");
        if (com.applovin.impl.sdk.t.a() == false) goto L19;
        this.c.a("TaskProcessTaboolaAd", "Processing Taboola ad (" + this.t + ") for placement: " + r7 + "...");
    L19:
        this.u = JsonUtils.getString(r3, "type", "");
        this.v = JsonUtils.getString(r3, "origin", "");
        this.w = JsonUtils.getString(r3, "discloser", null);
        this.s.f("Taboola_2.0");
        this.s.e(JsonUtils.getString(r3, "name", ""));
        this.s.a(JsonUtils.getString(r3, "branding", ""));
        this.s.b(JsonUtils.getString(r3, "description", ""));
        this.s.c(JsonUtils.getString(r3, RemoteMessageConst.Notification.URL, null));
        JSONArray r4 = JsonUtils.getJSONArray(r3, "thumbnail", new JSONArray());
        if (r4.length() <= 0) goto L24;
        JSONObject r5 = r4.optJSONObject(0);
        if (r5 == null) goto L24;
        this.s.d(JsonUtils.getString(r5, RemoteMessageConst.Notification.URL, null));
        this.s.b(JsonUtils.getInt(r5, "width", 0));
        this.s.a(JsonUtils.getInt(r5, "height", 0));
    L24:
        JSONArray r6 = JsonUtils.getJSONArray(r3, "beacons", null);
        JSONObject r8 = JsonUtils.getJSONObject(r1, "events", null);
        JSONArray r9 = JsonUtils.getJSONArray(JsonUtils.getJSONObject(this.h, "user", null), "beacons", null);
        this.s.a(a(r8, r6));
        this.s.b(a(r6, r9));
        this.s.a(a(r8, r6, r9));
        JSONObject r10 = a(h());
        if (com.applovin.impl.sdk.t.a() == false) goto L27;
        this.c.a("TaskProcessTaboolaAd", "Starting render task for Taboola ad: " + r7 + "...");
    L27:
        this.k.l0().a(new xm(r10, this.r, this.k), sm.b.a);
        return;
    L12:
        if (com.applovin.impl.sdk.t.a() == false) goto L14;
        this.c.k("TaskProcessTaboolaAd", "No ads were returned from the server");
    L14:
        this.r.onNativeAdLoadFailed(AppLovinError.NO_FILL);
        return;
    L5:
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        this.c.k("TaskProcessTaboolaAd", "No ads were returned from the server");
    L7:
        this.r.onNativeAdLoadFailed(AppLovinError.NO_FILL);
    }
}
