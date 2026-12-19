package com.applovin.impl;

import android.content.SharedPreferences;
import android.net.Uri;
import android.webkit.URLUtil;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ul extends vi {
    public static final Uri j = null;
    private final String e;
    private final Uri f;
    private final Map g;
    private String h;
    private String i;

    class a extends en {
        final /* synthetic */ MaxAdapterResponseParameters n;
        final /* synthetic */ AppLovinNativeAdLoadListener o;
        final /* synthetic */ ul p;

        a(ul r1, com.applovin.impl.sdk.network.a r2, com.applovin.impl.sdk.k r3, MaxAdapterResponseParameters r4, AppLovinNativeAdLoadListener r5) {
            this.p = r1;
            this.n = r4;
            this.o = r5;
            super(r2, r3);
        }

        @Override // com.applovin.impl.en, com.applovin.impl.b4.e
        public /* bridge */ /* synthetic */ void a(String r1, int r2, String r3, Object r4) {
            a(r1, r2, r3, (JSONObject) r4);
        }

        public void a(String r3, int r4, String r5, JSONObject r6) {
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            this.c.b(this.b, "Unable to fetch " + this.n.getThirdPartyAdPlacementId() + " Taboola ad: server returned " + r4);
        L5:
            this.o.onNativeAdLoadFailed(new AppLovinError(r4, "Taboola server returned with code: " + r6));
        }

        @Override // com.applovin.impl.en, com.applovin.impl.b4.e
        public /* bridge */ /* synthetic */ void a(String r1, Object r2, int r3) {
            a(r1, (JSONObject) r2, r3);
        }

        public void a(String r7, JSONObject r8, int r9) {
            if (r9 != 200) goto L7;
            if (r8 == null) goto L7;
            ul.a(this.p, JsonUtils.getString(JsonUtils.getJSONObject(r8, "user", new JSONObject()), "session", ""));
            this.a.l0().a(new an(r8, this.n, MaxAdFormat.NATIVE, this.o, this.a));
            return;
        L7:
            if (com.applovin.impl.sdk.t.a() == false) goto L9;
            this.c.b(this.b, "Unable to fetch " + this.n.getThirdPartyAdPlacementId() + " Taboola ad: server returned " + r9);
        L9:
            this.o.onNativeAdLoadFailed(new AppLovinError(r9, "Taboola server returned with code: " + r8));
        }
    }

    class b extends en {
        final /* synthetic */ vl n;
        final /* synthetic */ ul o;

        b(ul r1, com.applovin.impl.sdk.network.a r2, com.applovin.impl.sdk.k r3, vl r4) {
            this.o = r1;
            this.n = r4;
            super(r2, r3);
        }

        @Override // com.applovin.impl.en, com.applovin.impl.b4.e
        public /* bridge */ /* synthetic */ void a(String r1, int r2, String r3, Object r4) {
            a(r1, r2, r3, (JSONObject) r4);
        }

        public void a(String r3, int r4, String r5, JSONObject r6) {
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            this.c.b(this.b, "Unable to fetch user id. Server returned " + r4);
        L5:
            this.n.onInitialized(false, r5);
        }

        @Override // com.applovin.impl.en, com.applovin.impl.b4.e
        public /* bridge */ /* synthetic */ void a(String r1, Object r2, int r3) {
            a(r1, (JSONObject) r2, r3);
        }

        public void a(String r3, JSONObject r4, int r5) {
            if (r5 != 200) goto L6;
            if (r4 == null) goto L6;
            ul.b(this.o, JsonUtils.getString(JsonUtils.getJSONObject(r4, "user", new JSONObject()), "id", ""));
            this.a.b(rj.Q, ul.a(this.o), ul.b(this.o));
            this.a.b(rj.R, Long.valueOf(System.currentTimeMillis()), ul.c(this.o));
            this.n.onInitialized(true, null);
            return;
        L6:
            String r6 = "Unable to fetch user id. Server returned " + r5;
            if (com.applovin.impl.sdk.t.a() == false) goto L9;
            this.c.b(this.b, r6);
        L9:
            this.n.onInitialized(false, r6);
        }
    }

    static {
        j = Uri.parse("https://api.taboola.com/");
    }

    public ul(String r2, String r3, String r4, com.applovin.impl.sdk.k r5) {
        super("TaboolaApiService", r5);
        this.h = "init";
        this.i = "";
        this.e = r2;
        Uri r6 = j;
        if (URLUtil.isValidUrl(r4) == false) goto L5;
        r6 = Uri.parse(r4);
    L5:
        this.f = Uri.withAppendedPath(r6, "2.0/json/" + r3);
        HashMap r7 = new HashMap(3);
        this.g = r7;
        r7.put("type", "mobile");
        r7.put("apiKey", r2);
        r7.put("origin", "SERVER");
    }

    private Integer a(MaxAdapterResponseParameters r3, String r4, Integer r5) {
        if (r3.getLocalExtraParameters().containsKey(r4) == false) goto L9;
        Object r0 = r3.getLocalExtraParameters().get(r4);
        if ((r0 instanceof Integer) == false) goto L9;
        return (Integer) r0;
    L9:
        return Integer.valueOf(r3.getCustomParameters().getInt(r4, r5.intValue()));
    }

    static /* synthetic */ String a(ul r0) {
        return r0.i;
    }

    static /* synthetic */ String a(ul r0, String r1) {
        r0.h = r1;
        return r1;
    }

    private String a(MaxAdapterResponseParameters r3, String r4, String r5) {
        if (r3.getLocalExtraParameters().containsKey(r4) == false) goto L9;
        Object r0 = r3.getLocalExtraParameters().get(r4);
        if ((r0 instanceof String) == false) goto L9;
        return (String) r0;
    L9:
        return r3.getCustomParameters().getString(r4, r5);
    }

    private JSONArray a(MaxAdapterResponseParameters r7) {
        JSONArray r0 = new JSONArray();
        JSONObject r1 = new JSONObject();
        JsonUtils.putString(r1, "name", r7.getThirdPartyAdPlacementId());
        JsonUtils.putInt(r1, "recCount", 1);
        JsonUtils.putString(r1, "organicType", r7.getCustomParameters().getString("placement_type", "MIX"));
        Map<String, Object> r2 = r7.getLocalExtraParameters();
        if (r2.containsKey("taboola_thumbnail_height") == true) goto L5;
    L11:
        r0.put(r1);
        return r0;
    L5:
        if (r2.containsKey("taboola_thumbnail_width") == false) goto L11;
        Integer r3 = a(r7, "taboola_thumbnail_height", 0);
        Integer r8 = a(r7, "taboola_thumbnail_width", 0);
        if (r3.intValue() <= 0) goto L11;
        if (r8.intValue() <= 0) goto L11;
        JSONObject r4 = new JSONObject();
        JsonUtils.putInt(r4, "width", r3.intValue());
        JsonUtils.putInt(r4, "height", r8.intValue());
        JsonUtils.putJSONObject(r1, "thumbnail", r4);
        goto L11
    }

    private void a(vl r5) {
        HashMap r0 = new HashMap(2);
        r0.put("app.type", "mobile");
        r0.put("app.apikey", this.e);
        this.a.l0().a(new b(this, com.applovin.impl.sdk.network.a.a(this.a).b(this.f.toString() + "/user.sync").c("GET").b(r0).a(new JSONObject()).a(false).b(false).a(), this.a, r5));
    }

    static /* synthetic */ SharedPreferences b(ul r0) {
        return r0.c;
    }

    static /* synthetic */ String b(ul r0, String r1) {
        r0.i = r1;
        return r1;
    }

    private JSONObject b(MaxAdapterResponseParameters r5) {
        JSONObject r0 = new JSONObject();
        JsonUtils.putString(r0, "type", r5.getCustomParameters().getString("source_type", ""));
        JsonUtils.putString(r0, "id", r5.getCustomParameters().getString("source_id", ""));
        JsonUtils.putString(r0, RemoteMessageConst.Notification.URL, r5.getCustomParameters().getString("source_url", ""));
        return r0;
    }

    static /* synthetic */ SharedPreferences c(ul r0) {
        return r0.c;
    }

    private JSONObject c(MaxAdapterResponseParameters r7) {
        if (this.a.y() == null) goto L5;
        Map r0 = this.a.y().d();
    L6:
        String r1 = String.valueOf(r0.get("ua"));
        String r2 = String.valueOf(r0.get("idfa"));
        String r3 = this.h;
        Map<String, Object> r4 = r7.getLocalExtraParameters();
        if (r4.containsKey("taboola_session") == false) goto L11;
        Object r5 = r4.get("taboola_session");
        if ((r5 instanceof String) == false) goto L11;
        r3 = (String) r5;
    L11:
        JSONObject r6 = new JSONObject();
        JsonUtils.putString(r6, "session", r3);
        JsonUtils.putString(r6, "agent", r1);
        JsonUtils.putString(r6, "device", r2);
        JsonUtils.putString(r6, "id", this.i);
        JsonUtils.putString(r6, "realip", r7.getServerParameters().getString("s2s_ip", ""));
        return r6;
    L5:
        r0 = this.a.x().l();
        goto L6
    }

    private JSONObject d() {
        JSONObject r0 = new JSONObject();
        if (this.a.y() == null) goto L5;
        Map r1 = this.a.y().b();
    L6:
        Object r2 = r1.get("IABTCF_gdprApplies");
        if (r2 == null) goto L9;
        JsonUtils.putObject(r0, "gdpr_applies", r2);
        JsonUtils.putString(r0, "daisyBit", String.valueOf(r1.get("IABTCF_TCString")));
    L9:
        return r0;
    L5:
        r1 = this.a.x().A();
        goto L6
    }

    private JSONObject d(MaxAdapterResponseParameters r4) {
        JSONObject r0 = new JSONObject();
        JsonUtils.putString(r0, "id", a(r4, "taboola_view_id", ""));
        return r0;
    }

    public void a(MaxAdapterInitializationParameters r9, vl r10) {
        String r0 = (String) this.a.a(rj.Q, null, this.c);
        Long r1 = (Long) this.a.a(rj.R, null, this.c);
        if (StringUtils.isValidString(r0) == false) goto L8;
        if (r1 == null) goto L8;
        if ((r9.getServerParameters().getLong("user_id_expiration_millis", TimeUnit.DAYS.toMillis(30)) - (System.currentTimeMillis() - r1.longValue())) <= TimeUnit.HOURS.toMillis(1)) goto L8;
        this.i = r0;
        r10.onInitialized(true, null);
        return;
    L8:
        a(r10);
    }

    public void a(MaxAdapterResponseParameters r9, AppLovinNativeAdLoadListener r10) {
        JSONObject r0 = new JSONObject();
        JsonUtils.putJSONObject(r0, "app", new JSONObject(this.g));
        JsonUtils.putJSONObject(r0, "consent", d());
        JsonUtils.putJSONObject(r0, "user", c(r9));
        JsonUtils.putJSONObject(r0, "source", b(r9));
        JsonUtils.putJSONObject(r0, "view", d(r9));
        JsonUtils.putJsonArray(r0, "placements", a(r9));
        this.a.l0().a(new a(this, com.applovin.impl.sdk.network.a.a(this.a).b(this.f.toString() + "/recommendations.get").c("POST").a(r0).a(new JSONObject()).a(false).b(false).a(), this.a, r9, r10));
    }
}
