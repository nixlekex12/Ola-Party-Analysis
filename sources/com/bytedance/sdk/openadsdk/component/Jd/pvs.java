package com.bytedance.sdk.openadsdk.component.Jd;

import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.ny;
import com.bytedance.sdk.openadsdk.icD.vG;
import com.bytedance.sdk.openadsdk.utils.gA;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class pvs {
    public static void icD(cR r4) {
        JSONObject r0 = new JSONObject();
    L9:
        e = move-exception;
        Ju.pvs("TTAppOpenAdReport", "reportCacheLoss json error", e);
    L11:
        vG.icD(r4, "cache_loss", r0);
        return;
    L4:
        if (cR.NB(r4) == false) goto L6;
        String r2 = "video_normal_ad";
    L7:
        r0.put("openad_creative_type", r2);     // Catch: JSONException -> L9
        goto L11
    L6:
        r2 = "image_normal_ad";
        goto L7
    }

    public static void icD(cR r4, long r5, boolean r7) {
        JSONObject r0 = new JSONObject();
        r0.put("size", r4.od().NB());     // Catch: JSONException -> L10
        r0.put("video_duration", r4.od().sUS());     // Catch: JSONException -> L10
        if (r7 == false) goto L6;
        int r8 = 1;
    L7:
        r0.put("order", r8);     // Catch: JSONException -> L10
        goto L8
    L6:
        r8 = 2;
    L8:
        vG.pvs(r4, "download_video_duration", r5, r0);
    }

    public static void pvs(final int r1, final int r2) {
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs("openad_load_ad_timeout", false, new AnonymousClass1(r1, r2));
    }

    public static void pvs(cR r2) {
        vG.icD(r2, "cache_expire", null);
    }

    public static void pvs(cR r3, int r4, int r5, float r6) {
        JSONObject r0 = new JSONObject();
        pvs(r0, r3);     // Catch: JSONException -> L9
        if (cR.NB(r3) == false) goto L6;
        String r2 = "video_normal_ad";
    L7:
        r0.put("openad_creative_type", r2);     // Catch: JSONException -> L9
        r0.put("skip_time", r4);     // Catch: JSONException -> L9
        r0.put("skip_show_time", r5);     // Catch: JSONException -> L9
        r0.put("total_time", r6);     // Catch: JSONException -> L9
    L11:
        vG.pvs(r3, "skip", r4, r0);
        return;
    L6:
        r2 = "image_normal_ad";
    L9:
        e = move-exception;
        Ju.pvs("TTAppOpenAdReport", "reportSkip json error", e);
        goto L11
    }

    public static void pvs(cR r5, int r6, ny r7) {
        JSONObject r0 = new JSONObject();
        long r1 = 0;
    L18:
        e = move-exception;
        Ju.pvs("TTAppOpenAdReport", "reportLoadNetDuration json error", e);
    L20:
        vG.pvs(r5, "load_net_duration", r1, r0);
        return;
    L4:
        if (cR.NB(r5) == false) goto L6;
        String r4 = "video_normal_ad";
    L7:
        r0.put("openad_creative_type", r4);     // Catch: JSONException -> L18
        r0.put("open_ad_cache_type", r6);     // Catch: JSONException -> L18
        if (r7 == null) goto L20;
        r7.icD(gA.pvs());     // Catch: JSONException -> L18
        pvs(r0, r5);     // Catch: JSONException -> L18
        r0.put("client_start_time", r7.icD());     // Catch: JSONException -> L18
        r0.put("sever_time", r7.Jd());     // Catch: JSONException -> L18
        r0.put("network_time", r7.vG());     // Catch: JSONException -> L18
        r0.put("client_end_time", r7.NB());     // Catch: JSONException -> L18
        r0.put("download_resource_duration", r7.yiw());     // Catch: JSONException -> L18
        r0.put("resource_source", r7.so());     // Catch: JSONException -> L18
        if (r7.pvs == false) goto L12;
        int r3 = 1;
    L13:
        r0.put("is_bidding", r3);     // Catch: JSONException -> L18
        if (r7.pvs == false) goto L16;
        r0.put("load_wait_time", r7.icD);     // Catch: JSONException -> L18
    L16:
        r1 = r7.sUS();     // Catch: JSONException -> L18
        goto L20
    L12:
        r3 = 0;
        goto L13
    L6:
        r4 = "image_normal_ad";
        goto L7
    }

    public static void pvs(cR r3, long r4) {
        JSONObject r0 = new JSONObject();
        pvs(r0, r3);     // Catch: JSONException -> L9
        if (cR.NB(r3) == false) goto L6;
        String r2 = "video_normal_ad";
    L7:
        r0.put("openad_creative_type", r2);     // Catch: JSONException -> L9
    L10:
        vG.pvs(r3, "load_cache_duration", r4, r0);
        return;
    L6:
        r2 = "image_normal_ad";
    L9:
        Ju.pvs("TTAppOpenAdReport", "reportLoadCacheDuration json error");
        goto L10
    }

    public static void pvs(cR r5, long r6, float r8, boolean r9) {
        JSONObject r0 = new JSONObject();
        pvs(r0, r5);     // Catch: JSONException -> L12
        if (cR.NB(r5) == false) goto L6;
        String r2 = "video_normal_ad";
    L7:
        r0.put("openad_creative_type", r2);     // Catch: JSONException -> L12
        if (r9 == false) goto L10;
        double r1 = r8;
        r0.put("video_duration", r1);     // Catch: JSONException -> L12
        r0.put("video_percent", (int) (((r6 * 1.0d) / 10.0d) / r1));     // Catch: JSONException -> L12
    L16:
    L14:
        vG.icD(r5, "destroy", r0);
        return;
    L10:
        r0.put("image_duration", r8);     // Catch: JSONException -> L12
        goto L16
    L6:
        r2 = "image_normal_ad";
    L12:
        e = move-exception;
        Ju.pvs("TTAppOpenAdReport", "reportDestroy json error", e);
        goto L14
    }

    public static void pvs(cR r2, long r3, boolean r5) {
        JSONObject r0 = new JSONObject();
        if (r5 == false) goto L6;
        int r6 = 1;
    L11:
        r0.put("order", r6);     // Catch: JSONException -> L10
    L8:
        vG.pvs(r2, "download_image_duration", r3, r0);
        return;
    L6:
        r6 = 2;
        goto L11
    }

    private static void pvs(JSONObject r1, cR r2) {
        if (r2 != null) goto L13;
    L7:
        int r3 = 0;
    L8:
        r1.put("is_icon_only", r3);     // Catch: JSONException -> L10
        return;
    L10:
        e = move-exception;
        Ju.pvs("TTAppOpenAdReport", e.getMessage());
        return;
    L13:
        if (r2.OUT() == false) goto L7;
        r3 = 1;
        goto L8
    }
}
