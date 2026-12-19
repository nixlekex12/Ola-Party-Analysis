package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class i4 extends h4 {
    public i4(JSONObject r1, com.applovin.impl.sdk.k r2) {
        super(r1, r2);
    }

    public List e() {
        JSONArray r0 = JsonUtils.getJSONArray(this.b, "transitions", null);
        ArrayList r1 = new ArrayList();
        int r3 = 0;
    L4:
        if (r3 >= r0.length()) goto L13;
        JSONObject r4 = JsonUtils.getJSONObject(r0, r3, null);
        if (r4 == null) goto L12;
        j4 r5 = j4.a(r4, this.a);
        if (r5 == null) goto L12;
        r1.add(r5);
    L12:
        r3 = r3 + 1;
        goto L4
    L13:
        return r1;
    }

    public String f() {
        return b(CrashHianalyticsData.MESSAGE);
    }

    public String g() {
        return b("title");
    }

    @Override // com.applovin.impl.h4
    public String toString() {
        return "ConsentFlowState{id=" + b() + "type=" + c() + "isInitialState=" + d() + "title=" + g() + "message=" + f() + "actions=" + e() + "}";
    }
}
