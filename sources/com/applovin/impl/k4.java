package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class k4 extends h4 {
    private Map c;

    public k4(JSONObject r1, com.applovin.impl.sdk.k r2) {
        super(r1, r2);
    }

    public Map e() {
        return this.c;
    }

    public String f() {
        return JsonUtils.getString(this.b, "name", null);
    }

    @Override // com.applovin.impl.h4
    public String toString() {
        return "ConsentFlowState{id=" + b() + "type=" + c() + "isInitialState=" + d() + "name=" + f() + "}";
    }
}
