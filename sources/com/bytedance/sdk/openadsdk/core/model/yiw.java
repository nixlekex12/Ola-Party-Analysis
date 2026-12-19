package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class yiw {
    private List<String> icD;
    private String pvs;

    public yiw(String r4) {
        this.pvs = "";
        this.icD = new ArrayList();
        if (TextUtils.isEmpty(r4) == false) goto L5;
        HashMap<String, Object> r5 = new HashMap();
    L15:
        this.pvs = (String) r5.get("auto_test_param");     // Catch: Exception -> L12
        JSONArray r0 = new JSONArray((String) r5.get("auto_test_hosts"));     // Catch: Exception -> L12
        this.icD = new ArrayList();     // Catch: Exception -> L12
        int r6 = 0;
    L8:
        if (r6 >= r0.length()) goto L11;
        String r1 = r0.optString(r6);     // Catch: Exception -> L12
        this.icD.add(r1);     // Catch: Exception -> L12
        r6 = r6 + 1;
        goto L8
    L11:
        return;
    L12:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("AutoTestModel", e.getMessage());
        return;
    L5:
        r5 = pvs(r4);
        goto L15
    }

    private static final HashMap<String, Object> pvs(String r5) {
        if (TextUtils.isEmpty(r5) == true) goto L5;
        HashMap<String, Object> r0 = new HashMap();
        JSONArray r1 = new JSONArray(r5);     // Catch: Exception -> L13
        int r6 = 0;
    L9:
        if (r6 >= r1.length()) goto L12;
        JSONObject r2 = r1.optJSONObject(r6);     // Catch: Exception -> L13
        r0.put(r2.optString("name"), r2.optString("value"));     // Catch: Exception -> L13
        r6 = r6 + 1;
        goto L9
    L12:
        return r0;
    L14:
        return new HashMap();
    L5:
        return new HashMap();
    }

    public List<String> icD() {
        return this.icD;
    }

    public String pvs() {
        return this.pvs;
    }
}
