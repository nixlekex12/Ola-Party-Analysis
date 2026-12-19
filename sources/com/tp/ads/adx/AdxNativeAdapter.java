package com.tp.ads.adx;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.tp.ads.b;
import com.tp.adx.open.TPAdOptions;
import com.tp.adx.open.TPInnerNative;
import com.tradplus.ads.base.adapter.nativead.TPNativeAdapter;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class AdxNativeAdapter extends TPNativeAdapter {
    private boolean isVideoMute;
    private AdxNativeAd mAdxNativeAd;
    private boolean mClickFullScreen;
    private boolean mNeedDownloadImg;
    private boolean mProvicyIcon;
    private TPInnerNative tpInnerNative;

    public AdxNativeAdapter() {
        this.mClickFullScreen = false;
        this.mProvicyIcon = true;
        this.isVideoMute = true;
    }

    public static /* synthetic */ void access$000(AdxNativeAdapter r0, Map r1, Map r2) {
        r0.requestAd(r1, r2);
    }

    public static /* synthetic */ AdxNativeAd access$100(AdxNativeAdapter r0) {
        return r0.mAdxNativeAd;
    }

    public static /* synthetic */ AdxNativeAd access$102(AdxNativeAdapter r0, AdxNativeAd r1) {
        r0.mAdxNativeAd = r1;
        return r1;
    }

    public static /* synthetic */ TPInnerNative access$200(AdxNativeAdapter r0) {
        return r0.tpInnerNative;
    }

    public static /* synthetic */ boolean access$300(AdxNativeAdapter r0) {
        return r0.mClickFullScreen;
    }

    public static /* synthetic */ boolean access$400(AdxNativeAdapter r0) {
        return r0.mProvicyIcon;
    }

    public static /* synthetic */ boolean access$500(AdxNativeAdapter r0) {
        return r0.mNeedDownloadImg;
    }

    private void requestAd(Map<String, String> r8, Map<String, Object> r9) {
        String r0 = r8.get("placementId");
        String r1 = r8.get("ADX-Payload");
        String r2 = r8.get("ADX-Payload_Start_time");
        if (r8.containsKey("video_mute") == false) goto L12;
        String r10 = r8.get("video_mute");
        if (TextUtils.isEmpty(r10) == true) goto L12;
        if (r10.equals("2") == true) goto L9;
        this.isVideoMute = true;
    L10:
        StringBuilder r11 = b.a("videoMute: ");
        r11.append(this.isVideoMute);
        Log.i("AdxNative", r11.toString());
        goto L12
    L9:
        this.isVideoMute = false;
    L12:
        if (r9.containsKey("need_down_load_img") == false) goto L17;
        if (((String) r9.get("need_down_load_img")).equals("true") == false) goto L17;
        this.mNeedDownloadImg = true;
    L17:
        if (r9.containsKey("ad_click_fullscreen") == false) goto L22;
        if (((String) r9.get("ad_click_fullscreen")).equals("1") == false) goto L22;
        this.mClickFullScreen = true;
    L22:
        if (r9.containsKey("adx_provicy_icon") == true) goto L24;
    L26:
        long r12 = 0;
        if (r2 != null) goto L33;
    L30:
        TPInnerNative r3 = new TPInnerNative(r0, r1);
        this.tpInnerNative = r3;
        r3.setAdOptions(new TPAdOptions.Builder().setPayloadStartTime(r12).setMute(this.isVideoMute).build());
        this.tpInnerNative.setAdListener(new AnonymousClass2(this));
        this.tpInnerNative.loadAd();
        return;
    L33:
        r12 = Long.parseLong(r2);     // Catch: Exception -> L32
        goto L30
    L24:
        if (((String) r9.get("adx_provicy_icon")).equals("1") == false) goto L26;
        this.mProvicyIcon = false;
        goto L26
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void clean() {
        TPInnerNative r0 = this.tpInnerNative;
        if (r0 == null) goto L6;
        r0.onDestroy();
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkName() {
        return InnerInitManager.getInstance().getNetworkVersionName();
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkVersion() {
        return InnerInitManager.getInstance().getNetworkVersionCode();
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void loadCustomAd(Context r3, final Map<String, Object> r4, final Map<String, String> r5) {
        InnerInitManager.getInstance().initSDK(r3, r4, r5, new AnonymousClass1(this, r5, r4));
    }
}
