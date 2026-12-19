package com.tradplus.ads.fpangolin;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest;
import com.inmobi.commons.core.configs.AdConfig;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.adapter.TPLoadAdapterListener;
import com.tradplus.ads.base.adapter.TPShowAdapterListener;
import com.tradplus.ads.base.adapter.splash.TPSplashAdapter;
import com.tradplus.ads.base.common.TPError;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ToutiaoSplash extends TPSplashAdapter {
    private String mName;
    private PAGAppOpenAd mPAGAppOpenAd;
    private String mPayload;
    private String placementId;
    private int timeout;

    public ToutiaoSplash() {
        this.timeout = AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL;
    }

    static /* synthetic */ void access$000(ToutiaoSplash r0) {
        r0.requestSplash();
    }

    static /* synthetic */ PAGAppOpenAd access$102(ToutiaoSplash r0, PAGAppOpenAd r1) {
        r0.mPAGAppOpenAd = r1;
        return r1;
    }

    private void requestSplash() {
        PAGAppOpenRequest r0 = new PAGAppOpenRequest();
        r0.setTimeout(this.timeout);
        if (TextUtils.isEmpty(this.mPayload) == true) goto L5;
        r0.setAdString(this.mPayload);
    L5:
        PAGAppOpenAd.loadAd(this.placementId, r0, new AnonymousClass2(this));
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void clean() {
        PAGAppOpenAd r0 = this.mPAGAppOpenAd;
        if (r0 == null) goto L6;
        r0.setAdInteractionListener(null);
        this.mPAGAppOpenAd = null;
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void getBiddingToken(Context r3, Map<String, String> r4, Map<String, Object> r5, final TPBaseAdapter.OnS2STokenListener r6) {
        PangleInitManager.getInstance().setInitState("2");
        PangleInitManager.getInstance().initSDK(r3, r5, r4, new AnonymousClass4(this, r6));
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkName() {
        if (TextUtils.isEmpty(this.mName) == false) goto L6;
        return "Pangle";
    L6:
        return this.mName;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkVersion() {
        return PAGSdk.getSDKVersion();
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public boolean isReady() {
        return true;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void loadCustomAd(Context r3, Map<String, Object> r4, Map<String, String> r5) {
        if (this.mLoadAdapterListener != null) goto L5;
        return;
    L5:
        if (r5 != null) goto L7;
    L25:
        this.mLoadAdapterListener.loadAdapterLoadFailed(new TPError("Native Network or Custom Event adapter was configured incorrectly."));
        return;
    L7:
        if (r5.size() <= 0) goto L25;
        this.placementId = r5.get("placementId");
        String r0 = r5.get("Bidding-Payload");
        if (TextUtils.isEmpty(r0) == true) goto L12;
        this.mPayload = r0;
    L12:
        if (r5.containsKey("name") == false) goto L14;
        this.mName = r5.get("name");
    L14:
        if (r4 != null) goto L16;
    L23:
        PangleInitManager.getInstance().initSDK(r3, r4, r5, new AnonymousClass1(this));
        return;
    L16:
        if (r4.size() <= 0) goto L23;
        if (r4.containsKey("time_out") == false) goto L22;
        int r1 = ((Integer) r4.get("time_out")).intValue();
        if (r1 < 3000) goto L22;
        this.timeout = r1;
        Log.i("PangleSplash", "timeout: " + this.timeout);
    L22:
        r4.containsKey("pangle_splash_orientation");
        goto L23
    }

    @Override // com.tradplus.ads.base.adapter.splash.TPSplashAdapter
    public void showAd() {
        Activity r0 = GlobalTradPlus.getInstance().getActivity();
        if (r0 != null) goto L9;
        TPShowAdapterListener r1 = this.mShowListener;
        if (r1 == null) goto L7;
        r1.onAdVideoError(new TPError("Context is not Acvitiy context"));
    L7:
        Log.i("PangleSplash", "showAd, activity == null");
        return;
    L9:
        PAGAppOpenAd r2 = this.mPAGAppOpenAd;
        if (r2 != null) goto L16;
        TPLoadAdapterListener r3 = this.mLoadAdapterListener;
        if (r3 == null) goto L14;
        r3.loadAdapterLoadFailed(new TPError("Unspecified error."));
    L14:
        Log.i("PangleSplash", "showAd, PAGAppOpenAd == null");
        return;
    L16:
        r2.setAdInteractionListener(new AnonymousClass3(this));
        this.mPAGAppOpenAd.show(r0);
    }
}
