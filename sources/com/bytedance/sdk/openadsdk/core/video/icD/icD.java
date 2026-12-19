package com.bytedance.sdk.openadsdk.core.video.icD;

import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.rCZ;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class icD {
    public static void pvs(cR r3) {
        if (rCZ.icD(r3) == false) goto L6;
        com.bytedance.sdk.openadsdk.icD.vG.icD(r3, "playable_preload", "preload_start", null);
        return;
    }

    public static void pvs(cR r2, int r3, String r4) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (rCZ.qh(r2) == false) goto L6;
    L7:
        JSONObject r0 = new JSONObject();
        r0.put("error_code", r3);     // Catch: JSONException -> L10
        r0.put("error_reason", r4);     // Catch: JSONException -> L10
    L12:
        com.bytedance.sdk.openadsdk.icD.vG.icD(r2, "playable_preload", "preload_fail", r0);
        return;
    L10:
        e = move-exception;
        Ju.pvs("PlayableEvent", "onFail json error", e);
        goto L12
    L6:
        if (rCZ.icD(r2) == true) goto L7;
    }

    public static void pvs(cR r2, long r3, long r5) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (rCZ.qh(r2) == false) goto L6;
    L7:
        JSONObject r0 = new JSONObject();
        r0.put("loadzip_success_time", r3);     // Catch: JSONException -> L10
        r0.put("unzip_success_time", r5);     // Catch: JSONException -> L10
    L12:
        com.bytedance.sdk.openadsdk.icD.vG.icD(r2, "playable_preload", "preload_success", r0);
        return;
    L10:
        e = move-exception;
        Ju.pvs("PlayableEvent", "onSuccess json error", e);
        goto L12
    L6:
        if (rCZ.icD(r2) == true) goto L7;
    }
}
