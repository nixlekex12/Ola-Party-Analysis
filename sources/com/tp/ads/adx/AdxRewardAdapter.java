package com.tp.ads.adx;

import android.content.Context;
import android.text.TextUtils;
import com.tp.adx.open.TPAdOptions;
import com.tp.adx.open.TPInnerFullScreen;
import com.tradplus.ads.base.adapter.reward.TPRewardAdapter;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class AdxRewardAdapter extends TPRewardAdapter {
    private TPInnerFullScreen tpInnerReward;

    public AdxRewardAdapter() {
    }

    public static /* synthetic */ void access$000(AdxRewardAdapter r0, Map r1) {
        r0.requestAd(r1);
    }

    private void requestAd(Map<String, String> r9) {
        String r0 = r9.get("placementId");
        String r1 = r9.get("ADX-Payload");
        String r2 = r9.get("video_mute");
        String r3 = r9.get("ADX-Payload_Start_time");
        String r10 = r9.get("skip_time");
        if (TextUtils.isEmpty(r2) == false) goto L6;
    L7:
        boolean r4 = true;
    L9:
        long r6 = 0;
        if (r3 != null) goto L16;
    L13:
        TPInnerFullScreen r5 = new TPInnerFullScreen(r0, r1);
        this.tpInnerReward = r5;
        r5.setAdOptions(new TPAdOptions.Builder().setPayloadStartTime(r6).setMute(r4).setSkipTime(Integer.parseInt(r10)).setRewarded(1).build());
        this.tpInnerReward.setAdListener(new AnonymousClass2(this));
        this.tpInnerReward.loadAd();
        return;
    L16:
        r6 = Long.parseLong(r3);     // Catch: Exception -> L15
        goto L13
    L6:
        if (TextUtils.equals("1", r2) == true) goto L7;
        r4 = false;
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
        if (this.tpInnerReward != null) goto L5;
        return false;
    L5:
        if (isAdsTimeOut() == false) goto L7;
        return false;
    L7:
        if (this.tpInnerReward.isReady() == false) goto L12;
        return true;
    L12:
        return false;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void loadCustomAd(Context r3, Map<String, Object> r4, final Map<String, String> r5) {
        InnerInitManager.getInstance().initSDK(r3, r4, r5, new AnonymousClass1(this, r5));
    }

    @Override // com.tradplus.ads.base.adapter.reward.TPRewardAdapter
    public void showAd() {
        TPInnerFullScreen r0 = this.tpInnerReward;
        if (r0 == null) goto L6;
        r0.show();
        return;
    }
}
