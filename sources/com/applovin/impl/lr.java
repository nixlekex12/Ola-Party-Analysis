package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class lr {
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final List e;
    private final List f;

    public lr(JSONObject r3) {
        this.a = JsonUtils.getString(r3, "user_type", "all");
        this.b = JsonUtils.getString(r3, "device_type", "all");
        this.c = JsonUtils.getString(r3, "min_age", null);
        this.d = JsonUtils.getString(r3, "max_age", null);
        this.e = JsonUtils.getList(r3, "gender", null);
        this.f = JsonUtils.getList(r3, "keywords", null);
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public List c() {
        return this.e;
    }

    public List d() {
        return this.f;
    }

    public String e() {
        return this.d;
    }

    public String f() {
        return this.c;
    }
}
