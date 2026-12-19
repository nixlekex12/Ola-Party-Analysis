package com.tp.ads.adx;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tp.adx.open.TPAdOptions;
import com.tp.adx.open.TPInnerSplash;
import com.tradplus.ads.base.adapter.splash.TPSplashAdapter;
import com.tradplus.ads.base.common.TPError;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class AdxSplashAdapter extends TPSplashAdapter {
    private boolean isLandscape;
    private TPInnerSplash tpInnerSplash;

    public AdxSplashAdapter() {
    }

    public static /* synthetic */ void access$000(AdxSplashAdapter r0, Map r1) {
        r0.requestAd(r1);
    }

    public static /* synthetic */ TPInnerSplash access$100(AdxSplashAdapter r0) {
        return r0.tpInnerSplash;
    }

    private void requestAd(Map<String, String> r5) {
        String r0 = r5.get("placementId");
        String r1 = r5.get("ADX-Payload");
        String r6 = r5.get("ADX-Payload_Start_time");
        long r2 = 0;
        if (r6 != null) goto L9;
    L6:
        TPInnerSplash r7 = new TPInnerSplash(r0, r1);
        this.tpInnerSplash = r7;
        r7.setAdOptions(new TPAdOptions.Builder().setPayloadStartTime(r2).setMute(false).setLandscape(this.isLandscape).build());
        this.tpInnerSplash.setAdListener(new AnonymousClass2(this));
        this.tpInnerSplash.loadAd();
        return;
    L9:
        r2 = Long.parseLong(r6);     // Catch: Exception -> L8
        goto L6
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void clean() {
        TPInnerSplash r0 = this.tpInnerSplash;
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
    public boolean isReady() {
        return this.tpInnerSplash.isReady();
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void loadCustomAd(Context r3, Map<String, Object> r4, final Map<String, String> r5) {
        if (r4.get("ADX-Splash-Orientation") != null) goto L5;
    L7:
        InnerInitManager.getInstance().initSDK(r3, r4, r5, new AnonymousClass1(this, r5));
        return;
    L5:
        if (((String) r4.get("ADX-Splash-Orientation")).equals("1") == false) goto L7;
        this.isLandscape = true;
        goto L7
    }

    @Override // com.tradplus.ads.base.adapter.splash.TPSplashAdapter
    public void showAd() {
        View r0 = this.tpInnerSplash.getSplashView();
        ViewGroup r1 = this.mAdContainerView;
        if (r1 == null) goto L6;
        if (r0 == null) goto L6;
        r1.removeAllViews();
        this.mAdContainerView.addView(r0);
        return;
    L6:
        this.mShowListener.onAdVideoError(new TPError("Didn't find valid adv.Show Failed"));
    }
}
