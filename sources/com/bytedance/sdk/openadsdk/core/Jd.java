package com.bytedance.sdk.openadsdk.core;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Jd {
    public static void pvs(com.bytedance.sdk.openadsdk.core.model.cR r1, String r2, int r3, JSONObject r4) {
        if (r4 != null) goto L8;
        r4 = new JSONObject();
    L8:
        r4.put("type", r3);     // Catch: JSONException -> L7
    L5:
        com.bytedance.sdk.openadsdk.icD.vG.icD(r1, r2, "convert_track", r4);
    }
}
