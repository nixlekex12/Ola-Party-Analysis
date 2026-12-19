package com.bytedance.sdk.openadsdk.so.pvs;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.pvs.vA;
import com.bytedance.sdk.openadsdk.core.CvL;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class NB extends com.bytedance.sdk.component.pvs.NB<JSONObject, JSONObject> {
    private final CvL icD;
    private final String pvs;

    public NB(String r1, CvL r2) {
        this.icD = r2;
        this.pvs = r1;
    }

    public static void pvs(vA r2, CvL r3) {
        r2.pvs("appInfo", new NB("appInfo", r3));
        r2.pvs("adInfo", new NB("adInfo", r3));
        r2.pvs("sendLog", new NB("sendLog", r3));
        r2.pvs("playable_style", new NB("playable_style", r3));
        r2.pvs("getTemplateInfo", new NB("getTemplateInfo", r3));
        r2.pvs("getTeMaiAds", new NB("getTeMaiAds", r3));
        r2.pvs("isViewable", new NB("isViewable", r3));
        r2.pvs("getScreenSize", new NB("getScreenSize", r3));
        r2.pvs("getCloseButtonInfo", new NB("getCloseButtonInfo", r3));
        r2.pvs("getVolume", new NB("getVolume", r3));
        r2.pvs("removeLoading", new NB("removeLoading", r3));
        r2.pvs("sendReward", new NB("sendReward", r3));
        r2.pvs("subscribe_app_ad", new NB("subscribe_app_ad", r3));
        r2.pvs("download_app_ad", new NB("download_app_ad", r3));
        r2.pvs("cancel_download_app_ad", new NB("cancel_download_app_ad", r3));
        r2.pvs("unsubscribe_app_ad", new NB("unsubscribe_app_ad", r3));
        r2.pvs("landscape_click", new NB("landscape_click", r3));
        r2.pvs("clickEvent", new NB("clickEvent", r3));
        r2.pvs("renderDidFinish", new NB("renderDidFinish", r3));
        r2.pvs("dynamicTrack", new NB("dynamicTrack", r3));
        r2.pvs("skipVideo", new NB("skipVideo", r3));
        r2.pvs("muteVideo", new NB("muteVideo", r3));
        r2.pvs("changeVideoState", new NB("changeVideoState", r3));
        r2.pvs("getCurrentVideoState", new NB("getCurrentVideoState", r3));
        r2.pvs("send_temai_product_ids", new NB("send_temai_product_ids", r3));
        r2.pvs("getMaterialMeta", new NB("getMaterialMeta", r3));
        r2.pvs("endcard_load", new NB("endcard_load", r3));
        r2.pvs("pauseWebView", new NB("pauseWebView", r3));
        r2.pvs("pauseWebViewTimers", new NB("pauseWebViewTimers", r3));
        r2.pvs("webview_time_track", new NB("webview_time_track", r3));
        r2.pvs("openPrivacy", new NB("openPrivacy", r3));
        r2.pvs("openAdLandPageLinks", new NB("openAdLandPageLinks", r3));
        r2.pvs("getNativeSiteCustomData", new NB("getNativeSiteCustomData", r3));
        r2.pvs("close", new NB("close", r3));
    }

    @Override // com.bytedance.sdk.component.pvs.NB
    @Nullable
    public /* bridge */ /* synthetic */ JSONObject pvs(@NonNull JSONObject r1, @NonNull com.bytedance.sdk.component.pvs.sUS r2) throws Exception {
        return pvs2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: pvs, reason: avoid collision after fix types in other method */
    public JSONObject pvs2(@NonNull JSONObject r2, @NonNull com.bytedance.sdk.component.pvs.sUS r3) throws Exception {
        CvL.icD r4 = new CvL.icD();
        r4.pvs = "call";
        r4.vG = this.pvs;
        r4.Jd = r2;
        return this.icD.pvs(r4, 3);
    }
}
