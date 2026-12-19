package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class yf {
    private final String a;
    private final String b;

    public yf(JSONObject r2, com.applovin.impl.sdk.k r3) {
        this.a = JsonUtils.getString(r2, "id", "");
        this.b = JsonUtils.getString(r2, "price", null);
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }
}
