package com.bytedance.sdk.openadsdk.core.Jd;

import com.bytedance.sdk.component.yiw.icD.Jd;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.utils.jlb;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class vG {
    private static JSONObject icD(String r3, long r4) {
        JSONObject r0 = new JSONObject();
        r0.put("type", "over_freq");     // Catch: JSONException -> L5
        r0.put("rit", r3);     // Catch: JSONException -> L5
        r0.put("ad_sdk_version", BuildConfig.VERSION_NAME);     // Catch: JSONException -> L5
        r0.put("timestamp", r4);     // Catch: JSONException -> L5
    L4:
        return r0;
    }

    public static void pvs(String r0, long r1) {
        JSONObject r2 = icD(r0, r1);
        Jd r3 = com.bytedance.sdk.openadsdk.qh.vG.pvs().icD().icD();
        r3.icD(jlb.Jd("/api/ad/union/sdk/stats/"));
        r3.Jd(r2.toString());
        r3.pvs(6);
        r3.pvs("uploadFrequentEvent");
        r3.pvs(new AnonymousClass1());
    }
}
