package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a0 {
    private final String a;
    private final String b;
    private final lr c;
    private final List d;
    private final List e;
    private boolean f;

    a0(JSONObject r8, Map r9, MaxAdFormat r10, com.applovin.impl.sdk.k r11) {
        this.f = false;
        this.a = JsonUtils.getString(r8, "name", "");
        this.b = JsonUtils.getString(r8, "experiment", null);
        this.c = a(r8);
        this.d = a("bidders", r8, r9, r10, r11);
        this.e = a("waterfall", r8, r9, r10, r11);
    }

    private lr a(JSONObject r2) {
        return new lr(JsonUtils.getJSONObject(r2, "targeting"));
    }

    private List a(String r5, JSONObject r6, Map r7, MaxAdFormat r8, com.applovin.impl.sdk.k r9) {
        ArrayList r0 = new ArrayList();
        JSONArray r10 = JsonUtils.getJSONArray(r6, r5, new JSONArray());
        int r11 = 0;
    L4:
        if (r11 >= r10.length()) goto L15;
        JSONObject r1 = JsonUtils.getJSONObject(r10, r11, null);
        if (r1 == null) goto L14;
        fe r2 = (fe) r7.get(JsonUtils.getString(r1, "adapter_class", ""));
        if (r2 == null) goto L14;
        if (r2.A() == false) goto L13;
        this.f = true;
    L13:
        r0.add(new kr(r1, r8, r2, r9));
    L14:
        r11 = r11 + 1;
        goto L4
    L15:
        return r0;
    }

    public List a() {
        return this.d;
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }

    public lr d() {
        return this.c;
    }

    public List e() {
        return this.e;
    }

    public boolean f() {
        return this.f;
    }
}
