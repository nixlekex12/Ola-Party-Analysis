package com.tp.ads.adx;

import android.content.Context;
import android.text.TextUtils;
import com.tp.adx.open.TPAdOptions;
import com.tp.adx.open.TPInnerFullScreen;
import com.tradplus.ads.base.adapter.interstitial.TPInterstitialAdapter;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class AdxInterstitialAdapter extends TPInterstitialAdapter {
    private TPInnerFullScreen tpInnerInterstitial;

    public AdxInterstitialAdapter() {
    }

    public static /* synthetic */ void access$000(AdxInterstitialAdapter r0, Map r1, Map r2) {
        r0.requestAd(r1, r2);
    }

    private void requestAd(Map<String, String> r6, Map<String, Object> r7) {
        String r8 = r6.get("placementId");
        String r0 = r6.get("ADX-Payload");
        String r1 = r6.get("video_mute");
        String r2 = r6.get("ADX-Payload_Start_time");
        String r9 = r6.get("skip_time");
        if (TextUtils.isEmpty(r1) == false) goto L6;
    L7:
        boolean r3 = true;
    L9:
        long r4 = 0;
        if (r2 != null) goto L16;
    L13:
        TPInnerFullScreen r5 = new TPInnerFullScreen(r8, r0);
        this.tpInnerInterstitial = r5;
        r5.setAdOptions(new TPAdOptions.Builder().setPayloadStartTime(r4).setMute(r3).setSkipTime(Integer.parseInt(r9)).build());
        this.tpInnerInterstitial.setAdListener(new AnonymousClass2(this));
        this.tpInnerInterstitial.loadAd();
        return;
    L16:
        r4 = Long.parseLong(r2);     // Catch: Exception -> L15
        goto L13
    L6:
        if (TextUtils.equals("1", r1) == true) goto L7;
        r3 = false;
        goto L9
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
    public boolean isReady() {
        if (this.tpInnerInterstitial != null) goto L5;
        return false;
    L5:
        if (isAdsTimeOut() == false) goto L7;
        return false;
    L7:
        if (this.tpInnerInterstitial.isReady() == false) goto L12;
        return true;
    L12:
        return false;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void loadCustomAd(Context r3, final Map<String, Object> r4, final Map<String, String> r5) {
        InnerInitManager.getInstance().initSDK(r3, r4, r5, new AnonymousClass1(this, r5, r4));
    }

    @Override // com.tradplus.ads.base.adapter.interstitial.TPInterstitialAdapter
    public void showAd() {
        TPInnerFullScreen r0 = this.tpInnerInterstitial;
        if (r0 == null) goto L6;
        r0.show();
        return;
    }
}
