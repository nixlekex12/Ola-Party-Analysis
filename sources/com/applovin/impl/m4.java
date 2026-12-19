package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.live.party.R;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class m4 {
    private static List a(int r3, com.applovin.impl.sdk.k r4) {
        String r5 = zp.a(r3, com.applovin.impl.sdk.k.k(), r4);
        if (TextUtils.isEmpty(r5) == true) goto L14;
        JSONObject r6 = JsonUtils.jsonObjectFromJsonString(r5, null);
        if (r6 == null) goto L12;
        JSONArray r7 = JsonUtils.getJSONArray(r6, "states", new JSONArray());
        ArrayList r0 = new ArrayList();
        int r1 = 0;
    L8:
        if (r1 >= r7.length()) goto L10;
        r0.add(h4.a(JsonUtils.getJSONObject(r7, r1, new JSONObject()), r4));
        r1 = r1 + 1;
        goto L8
    L10:
        return r0;
    L12:
        throw new IllegalStateException("Unable to parse consent flow data! Please ensure that the AppLovin SDK resources are bundled correctly!");
    L14:
        throw new IllegalStateException("Unable to retrieve consent flow data! Please ensure that the AppLovin SDK resources are bundled correctly!");
    }

    public static List a(com.applovin.impl.sdk.k r1) {
        return a(R.raw.applovin_consent_flow_privacy_policy, r1);
    }

    public static List b(com.applovin.impl.sdk.k r1) {
        return a(R.raw.applovin_consent_flow_terms_of_service_and_privacy_policy, r1);
    }

    public static List c(com.applovin.impl.sdk.k r1) {
        return a(R.raw.applovin_consent_flow_unified_cmp, r1);
    }
}
