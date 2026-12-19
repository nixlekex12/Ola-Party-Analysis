package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c5 {
    private final JSONObject a;

    public c5(JSONObject r1) {
        this.a = r1;
    }

    private Integer a(String r5) {
        if (r5 != null) goto L13;
        return null;
    L13:
        int r1 = com.applovin.impl.sdk.k.k().getResources().getIdentifier(r5, "anim", "android");     // Catch: Exception -> L10
        if (r1 == 0) goto L15;
        return Integer.valueOf(r1);
    L15:
        return null;
    L10:
        e = move-exception;
        com.applovin.impl.sdk.t.b("CustomTabsSettings", "Failed to get animation resource ID for: " + r5, e);
        return null;
    }

    protected Integer a() {
        return JsonUtils.getInteger(this.a, "dark_mode_toolbar_color", null);
    }

    protected String b() {
        return JsonUtils.getString(this.a, "digital_asset_link_url", null);
    }

    protected Integer c() {
        return a(JsonUtils.getString(this.a, "end_enter_animation", null));
    }

    protected Integer d() {
        return a(JsonUtils.getString(this.a, "end_exit_animation", null));
    }

    protected Boolean e() {
        return JsonUtils.getBoolean(this.a, "instant_apps_enabled", null);
    }

    protected String f() {
        return JsonUtils.getString(this.a, "referrer", null);
    }

    protected Integer g() {
        return JsonUtils.getInteger(this.a, "session_url_relation", null);
    }

    protected Integer h() {
        return JsonUtils.getInteger(this.a, "share_state", null);
    }

    protected Boolean i() {
        return JsonUtils.getBoolean(this.a, "should_show_title", null);
    }

    protected Integer j() {
        return a(JsonUtils.getString(this.a, "start_enter_animation", null));
    }

    protected Integer k() {
        return a(JsonUtils.getString(this.a, "start_exit_animation", null));
    }

    protected Integer l() {
        return JsonUtils.getInteger(this.a, "toolbar_color", null);
    }

    protected Boolean m() {
        return JsonUtils.getBoolean(this.a, "url_bar_hiding_enabled", null);
    }
}
