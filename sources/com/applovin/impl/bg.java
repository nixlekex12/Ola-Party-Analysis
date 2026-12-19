package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxErrorCodes;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class bg extends vi {
    private final String e;
    private final String f;
    private final String g;
    private String h;

    class a extends en {
        final /* synthetic */ MaxAdapterResponseParameters n;
        final /* synthetic */ MaxAdFormat o;
        final /* synthetic */ AppLovinAdLoadListener p;
        final /* synthetic */ bg q;

        a(bg r1, com.applovin.impl.sdk.network.a r2, com.applovin.impl.sdk.k r3, MaxAdapterResponseParameters r4, MaxAdFormat r5, AppLovinAdLoadListener r6) {
            this.q = r1;
            this.n = r4;
            this.o = r5;
            this.p = r6;
            super(r2, r3);
        }

        @Override // com.applovin.impl.en, com.applovin.impl.b4.e
        public /* bridge */ /* synthetic */ void a(String r1, int r2, String r3, Object r4) {
            a(r1, r2, r3, (JSONObject) r4);
        }

        public void a(String r3, int r4, String r5, JSONObject r6) {
            if (r6 == null) goto L10;
            if ("No Bid".equalsIgnoreCase(JsonUtils.getString(r6, CrashHianalyticsData.MESSAGE, null)) == false) goto L10;
            Object r7 = JsonUtils.getObject(r6, "nbr", null);
            if (com.applovin.impl.sdk.t.a() == false) goto L8;
            this.c.b(this.b, "Nimbus request for " + this.n.getThirdPartyAdPlacementId() + " returned with no fill code: " + r7);
        L8:
            this.p.failedToReceiveAd(MaxErrorCodes.NO_FILL);
        L10:
            if (com.applovin.impl.sdk.t.a() == false) goto L12;
            this.c.b(this.b, "Unable to fetch " + this.n.getThirdPartyAdPlacementId() + " Nimbus ad: server returned " + r4);
        L12:
            this.p.failedToReceiveAd(r4);
        }

        @Override // com.applovin.impl.en, com.applovin.impl.b4.e
        public /* bridge */ /* synthetic */ void a(String r1, Object r2, int r3) {
            a(r1, (JSONObject) r2, r3);
        }

        public void a(String r8, JSONObject r9, int r10) {
            if (r10 != 200) goto L7;
            if (r9 == null) goto L7;
            this.a.l0().a(new ym(r9, this.n, this.o, bg.a(this.q), this.p, this.a));
            return;
        L7:
            if (com.applovin.impl.sdk.t.a() == false) goto L9;
            this.c.b(this.b, "Unable to fetch " + this.n.getThirdPartyAdPlacementId() + " Nimbus ad: server returned " + r10);
        L9:
            this.p.failedToReceiveAd(r10);
        }
    }

    public bg(String r5, String r6, String r7, com.applovin.impl.sdk.k r8) {
        super("NimbusApiService", r8);
        this.e = r5;
        this.h = UUID.randomUUID().toString().toLowerCase(Locale.US);
        r8.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L6;
        r8.L().a(this.b, "Initializing Nimbus with apiKey=" + r5 + ", pubId=" + r6 + ", sessionId=" + this.h);
    L6:
        if (StringUtils.isValidString(r7) == true) goto L9;
        r7 = "adsbynimbus.com/rta/v1";
    L9:
        this.f = "https://" + r6 + "." + r7;
        qj r9 = rj.S;
        String r10 = (String) r8.a(r9, null, this.c);
        if (TextUtils.isEmpty(r10) == false) goto L12;
        r10 = UUID.randomUUID().toString();
        r8.b(r9, r10, this.c);
    L12:
        this.g = r10;
        r8.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L16;
        r8.L().a(this.b, "Setting Nimbus instanceId=" + r10);
        return;
    }

    static /* synthetic */ String a(bg r0) {
        return r0.h;
    }

    private void a(MaxAdapterParameters r6) {
        Object r7 = r6.getLocalExtraParameters().get("session_id");
        if ((r7 instanceof String) == false) goto L11;
        String r0 = (String) r7;
        if (StringUtils.isValidString(r0) == false) goto L12;
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L9;
        this.a.L().a(this.b, "Updating Nimbus sessionId to " + r7);
    L9:
        this.h = r0;
        return;
    L12:
        return;
    }

    public void a(MaxAdapterInitializationParameters r1) {
        a(r1);
    }

    public void a(MaxAdapterResponseParameters r10, MaxAdFormat r11, AppLovinAdLoadListener r12) {
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.a.L().a(this.b, "Loading Nimbus " + r11.getLabel() + " ad with position: " + r10.getThirdPartyAdPlacementId());
    L5:
        a(r10);
        if (this.a.y() == null) goto L8;
        Map r0 = this.a.y().d();
    L9:
        HashMap r6 = new HashMap();
        r6.put("x-openrtb-version", "2.5");
        r6.put("Nimbus-Api-Key", this.e);
        r6.put("Nimbus-Sdkv", "2.0.0");
        r6.put("Nimbus-Instance-Id", this.g);
        r6.put("User-Agent", String.valueOf(r0.get("ua")));
        JSONObject r1 = new JSONObject();
        JsonUtils.putString(r1, "session_id", this.h);
        JSONObject r2 = new JSONObject();
        JsonUtils.putString(r2, "position", r10.getThirdPartyAdPlacementId());
        this.a.l0().a(new a(this, a(this.f, UUID.randomUUID().toString().toLowerCase(Locale.US), r10, r11, vi.a.a().a(r1).c(a()).b(r2).d(b()).a(), r6, true, this.a), this.a, r10, r11, r12));
        return;
    L8:
        r0 = this.a.x().l();
        goto L9
    }
}
