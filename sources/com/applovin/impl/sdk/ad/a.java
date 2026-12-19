package com.applovin.impl.sdk.ad;

import android.net.Uri;
import com.applovin.impl.ig;
import com.applovin.impl.jg;
import com.applovin.impl.ql;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class a extends b {
    private final String l;
    private final String m;
    private final String n;
    private final jg o;

    public a(JSONObject r1, JSONObject r2, com.applovin.impl.sdk.k r3) {
        super(r1, r2, r3);
        this.l = e1();
        this.m = j1();
        this.n = i1();
        this.o = new jg(this);
    }

    public static /* synthetic */ void d1(a r0, ql r1) {
        r0.w(r1);
    }

    private String i1() {
        return getStringFromAdObject("stream_url", "");
    }

    private /* synthetic */ void w(ql r3) {
        r3.b("html", this.l);
        r3.b("stream_url", this.n);
    }

    @Override // com.applovin.impl.sdk.ad.b
    public boolean G0() {
        return containsKeyForAdObject("stream_url");
    }

    @Override // com.applovin.impl.sdk.ad.b
    public void J0() {
        ql r0 = this.synchronizedAdObject;
        if (r0 == null) goto L5;
        r0.a(new e(this));
        return;
    L5:
        Object r1 = this.adObjectLock;
        monitor-enter(r1);
        JsonUtils.putString(this.adObject, "html", this.l);     // Catch: Throwable -> L10
        JsonUtils.putString(this.adObject, "stream_url", this.n);     // Catch: Throwable -> L10
        monitor-exit(r1);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.applovin.impl.sdk.ad.b
    public String P() {
        return this.m;
    }

    public void b(String r4) {
        ql r0 = this.synchronizedAdObject;
        if (r0 == null) goto L5;
        r0.b("html", r4);
        return;
    L5:
        Object r1 = this.adObjectLock;
        monitor-enter(r1);
        JsonUtils.putString(this.adObject, "html", r4);     // Catch: Throwable -> L10
        monitor-exit(r1);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public void d(Uri r4) {
        ql r0 = this.synchronizedAdObject;
        if (r0 == null) goto L5;
        r0.b("video", r4.toString());
        return;
    L5:
        Object r1 = this.adObjectLock;
        monitor-enter(r1);
        JsonUtils.putString(this.adObject, "video", r4.toString());     // Catch: Throwable -> L10
        monitor-exit(r1);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public com.applovin.impl.adview.e.a d1() {
        return a(getIntFromAdObject("expandable_style", com.applovin.impl.adview.e.a.d.b()));
    }

    public String e1() {
        return getStringFromAdObject("html", "");
    }

    public String f1() {
        return getStringFromAdObject("html_url", "");
    }

    public float g1() {
        return getFloatFromAdObject("mraid_close_delay_graphic", 0.0f);
    }

    @Override // com.applovin.impl.sdk.ad.b, com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.hg
    public /* bridge */ /* synthetic */ ig getAdEventTracker() {
        return getAdEventTracker();
    }

    @Override // com.applovin.impl.sdk.ad.b, com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.hg
    public jg getAdEventTracker() {
        return this.o;
    }

    @Override // com.applovin.impl.sdk.ad.AppLovinAdImpl
    public JSONObject getOriginalFullResponse() {
        ql r0 = this.synchronizedFullResponse;
        if (r0 == null) goto L5;
        JSONObject r1 = r0.a();
    L10:
        JSONArray r2 = JsonUtils.getJSONArray(r1, "ads", new JSONArray());
        if (r2.length() <= 0) goto L13;
        JSONObject r3 = JsonUtils.getJSONObject(r2, 0, new JSONObject());
        JsonUtils.putString(r3, "html", this.l);
        JsonUtils.putString(r3, "video", this.m);
        JsonUtils.putString(r3, "stream_url", this.n);
    L13:
        return r1;
    L5:
        Object r4 = this.fullResponseLock;
        monitor-enter(r4);
        JSONObject r5 = JsonUtils.deepCopy(this.fullResponse);     // Catch: Throwable -> L14
        monitor-exit(r4);     // Catch: Throwable -> L14
        r1 = r5;
    L14:
        th = move-exception;
        throw th;
    }

    public String h1() {
        return this.n;
    }

    @Override // com.applovin.impl.sdk.ad.AppLovinAdImpl
    public boolean hasVideoUrl() {
        if (s0() == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.applovin.impl.sdk.ad.b, com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.hg
    public boolean isOpenMeasurementEnabled() {
        if (this.sdk.Y().e() == false) goto L7;
        return true;
    L7:
        return getBooleanFromAdObject("omsdk_enabled", Boolean.FALSE);
    }

    @Override // com.applovin.impl.sdk.ad.b
    public Uri j() {
        String r0 = getStringFromAdObject("click_url", "");
        if (StringUtils.isValidString(r0) == true) goto L5;
        return null;
    L5:
        return Uri.parse(r0);
    }

    @Override // com.applovin.impl.sdk.ad.b
    public Uri j0() {
        String r0 = getStringFromAdObject("video_click_url", "");
        if (StringUtils.isValidString(r0) == false) goto L7;
        return Uri.parse(r0);
    L7:
        return j();
    }

    public String j1() {
        return getStringFromAdObject("video", "");
    }

    public boolean k1() {
        if (this.adObject.has("close_button_expandable_hidden") == true) goto L5;
        return true;
    L5:
        return getBooleanFromAdObject("close_button_expandable_hidden", Boolean.FALSE);
    }

    public void l1() {
        ql r0 = this.synchronizedAdObject;
        if (r0 == null) goto L5;
        r0.c("stream_url");
        return;
    L5:
        Object r1 = this.adObjectLock;
        monitor-enter(r1);
        this.adObject.remove("stream_url");     // Catch: Throwable -> L10
        monitor-exit(r1);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public boolean m1() {
        return getBooleanFromAdObject("should_cache_html_url_contents", Boolean.FALSE);
    }

    public boolean n1() {
        return getBooleanFromAdObject("should_respect_whitelist_when_retrieving_html_from_url", Boolean.FALSE);
    }

    @Override // com.applovin.impl.sdk.ad.b
    public Uri s0() {
        String r0 = i1();
        if (StringUtils.isValidString(r0) == true) goto L5;
        String r1 = j1();
        if (StringUtils.isValidString(r1) == true) goto L9;
        return null;
    L9:
        return Uri.parse(r1);
    L5:
        return Uri.parse(r0);
    }
}
