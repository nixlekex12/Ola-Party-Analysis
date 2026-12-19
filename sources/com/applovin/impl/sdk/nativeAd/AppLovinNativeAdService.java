package com.applovin.impl.sdk.nativeAd;

import android.text.TextUtils;
import com.applovin.impl.bc;
import com.applovin.impl.c4;
import com.applovin.impl.mm;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.t;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sm;
import com.applovin.impl.w;
import com.applovin.impl.xm;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinNativeAdService {
    private final t logger;
    private final k sdk;

    public AppLovinNativeAdService(k r1) {
        this.sdk = r1;
        this.logger = r1.L();
    }

    public void loadNextAdForAdToken(String r6, AppLovinNativeAdLoadListener r7) {
        if (r6 == null) goto L4;
        String r8 = r6.trim();
    L6:
        if (TextUtils.isEmpty(r8) == false) goto L9;
        t.h("AppLovinNativeAdService", "Empty ad token");
        bc.b(r7, new AppLovinError(-8, "Empty ad token"));
        return;
    L9:
        w r0 = new w(r8, this.sdk);
        if (r0.c() != w.a.c) goto L16;
        if (t.a() == false) goto L14;
        this.logger.a("AppLovinNativeAdService", "Loading next ad for token: " + r0);
    L14:
        this.sdk.l0().a(new mm(r0, r7, this.sdk), sm.b.a);
        return;
    L16:
        if (r0.c() != w.a.d) goto L30;
        JSONObject r9 = r0.a();
        if (r9 == null) goto L29;
        c4.c(r9, this.sdk);
        c4.b(r9, this.sdk);
        c4.a(r9, this.sdk);
        if (JsonUtils.getJSONArray(r9, "ads", new JSONArray()).length() <= 0) goto L26;
        if (t.a() == false) goto L24;
        this.logger.a("AppLovinNativeAdService", "Rendering ad for token: " + r0);
    L24:
        this.sdk.l0().a(new xm(r9, r7, this.sdk), sm.b.a);
        return;
    L26:
        if (t.a() == false) goto L28;
        this.logger.b("AppLovinNativeAdService", "No ad returned from the server for token: " + r0);
    L28:
        AppLovinError r10 = AppLovinError.NO_FILL;
    L31:
        bc.b(r7, r10);
        return;
    L29:
        String r11 = "Unable to retrieve ad response JSON from token: " + r0.b();
        AppLovinError r1 = new AppLovinError(-8, r11);
        t.h("AppLovinNativeAdService", r11);
        bc.b(r7, r1);
        return;
    L30:
        r10 = new AppLovinError(-8, "Invalid token type");
        t.h("AppLovinNativeAdService", "Invalid token type");
        goto L31
    L4:
        r8 = null;
        goto L6
    }
}
