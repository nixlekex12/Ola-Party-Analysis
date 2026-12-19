package com.bytedance.sdk.openadsdk.icD.pvs;

import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class sUS {
    public static AtomicInteger Jd;
    public static AtomicInteger Mxy;
    public static AtomicInteger NB;
    public static AtomicInteger icD;
    public static AtomicInteger pvs;
    public static AtomicInteger sUS;
    public static AtomicInteger so;
    public static AtomicInteger vG;
    public static AtomicInteger yiw;

    static {
        pvs = new AtomicInteger(0);
        icD = new AtomicInteger(0);
        vG = new AtomicInteger(0);
        Jd = new AtomicInteger(0);
        NB = new AtomicInteger(0);
        sUS = new AtomicInteger(0);
        yiw = new AtomicInteger(0);
        so = new AtomicInteger(0);
        Mxy = new AtomicInteger(0);
    }

    public static JSONObject Jd() {
        JSONObject r0 = new JSONObject();     // Catch: Throwable -> L4
        r0.put("load_times", pvs.get());     // Catch: Throwable -> L4
        r0.put("load_success", icD.get());     // Catch: Throwable -> L4
        r0.put("load_fail", vG.get());     // Catch: Throwable -> L4
        r0.put("load_fail_in_background", Mxy.get());     // Catch: Throwable -> L4
        r0.put("load_success_and_parse_success", Jd.get());     // Catch: Throwable -> L4
        r0.put("load_success_and_parse_fail", NB.get());     // Catch: Throwable -> L4
        r0.put("load_success_and_no_ad", sUS.get());     // Catch: Throwable -> L4
        r0.put("load_fail_by_no_net", yiw.get());     // Catch: Throwable -> L4
        r0.put("load_fail_by_io", so.get());     // Catch: Throwable -> L4
        r0.put("load_get_ad_version", BuildConfig.VERSION_CODE);     // Catch: Throwable -> L4
        return r0;
    L5:
        return new JSONObject();
    }

    public static void NB() {
        if (DeviceUtils.icD() == true) goto L9;
        Mxy.incrementAndGet();     // Catch: Throwable -> L6
        return;
    L9:
        return;
    }

    public static void icD() {
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs().pvs("pangle_sdk_get_ad_track", com.bytedance.sdk.openadsdk.multipro.Jd.pvs.icD("tt_sdk_event_get_ad", "get_ad_event_key", ""));     // Catch: Throwable -> L5
        com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs("tt_sdk_event_get_ad");     // Catch: Throwable -> L5
        return;
    }

    public static void pvs() {
        long r4 = com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs("tt_sdk_event_get_ad", "get_ad_event_time_key", 0);     // Catch: Throwable -> L24
        if (r4 > 0) goto L6;
    L9:
        if (r4 > 0) goto L11;
    L12:
        com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs("tt_sdk_event_get_ad", "get_ad_event_time_key", Long.valueOf(System.currentTimeMillis()));     // Catch: Throwable -> L24
    L13:
        JSONObject r0 = new JSONObject(com.bytedance.sdk.openadsdk.multipro.Jd.pvs.icD("tt_sdk_event_get_ad", "get_ad_event_key", ""));     // Catch: Throwable -> L24
        int r2 = r0.optInt("load_get_ad_version", 0);     // Catch: Throwable -> L24
        if (r2 >= 5702) goto L16;
    L22:
        com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs("tt_sdk_event_get_ad");     // Catch: Throwable -> L24
        return;
    L16:
        if (r2 >= 5800) goto L18;
    L20:
        pvs.addAndGet(r0.optInt("load_times"));     // Catch: Throwable -> L24
        icD.addAndGet(r0.optInt("load_success"));     // Catch: Throwable -> L24
        vG.addAndGet(r0.optInt("load_fail"));     // Catch: Throwable -> L24
        Jd.addAndGet(r0.optInt("load_success_and_parse_success"));     // Catch: Throwable -> L24
        NB.addAndGet(r0.optInt("load_success_and_parse_fail"));     // Catch: Throwable -> L24
        sUS.addAndGet(r0.optInt("load_success_and_no_ad"));     // Catch: Throwable -> L24
        yiw.addAndGet(r0.optInt("load_fail_by_no_net"));     // Catch: Throwable -> L24
        so.addAndGet(r0.optInt("load_fail_by_io"));     // Catch: Throwable -> L24
        Mxy.addAndGet(r0.optInt("load_fail_in_background"));     // Catch: Throwable -> L24
        return;
    L18:
        if (r2 >= 5802) goto L20;
    L11:
        if (r4 <= System.currentTimeMillis()) goto L13;
    L6:
        if ((System.currentTimeMillis() - r4) < 86400000) goto L9;
        icD();     // Catch: Throwable -> L24
        com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs("tt_sdk_event_get_ad", "get_ad_event_time_key", Long.valueOf(System.currentTimeMillis()));     // Catch: Throwable -> L24
        return;
    }

    public static void pvs(int r2, String r3) {
        JSONObject r0 = new JSONObject();     // Catch: Throwable -> L4
        r0.put("code", r2);     // Catch: Throwable -> L4
        r0.put(RemoteMessageConst.MessageBody.MSG, r3);     // Catch: Throwable -> L4
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs().pvs("pangle_sdk_client_load_error", r0);     // Catch: Throwable -> L4
        return;
    }

    public static void vG() {
        com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs("tt_sdk_event_get_ad", "get_ad_event_key", Jd().toString());     // Catch: Throwable -> L4
        return;
    }
}
