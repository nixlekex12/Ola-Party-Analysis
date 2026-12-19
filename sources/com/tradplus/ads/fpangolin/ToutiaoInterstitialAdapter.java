package com.tradplus.ads.fpangolin;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.adapter.TPShowAdapterListener;
import com.tradplus.ads.base.adapter.interstitial.TPInterstitialAdapter;
import com.tradplus.ads.base.common.TPError;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ToutiaoInterstitialAdapter extends TPInterstitialAdapter {
    private ToutiaoInterstitialCallbackRouter mCallbackRouter;
    private String mName;
    private PAGInterstitialAd mPAGInterstitialAd;
    private String placementId;

    public ToutiaoInterstitialAdapter() {
    }

    static /* synthetic */ void access$000(ToutiaoInterstitialAdapter r0, String r1) {
        r0.intFullScreen(r1);
    }

    static /* synthetic */ String access$100(ToutiaoInterstitialAdapter r0) {
        return r0.placementId;
    }

    static /* synthetic */ ToutiaoInterstitialCallbackRouter access$200(ToutiaoInterstitialAdapter r0) {
        return r0.mCallbackRouter;
    }

    static /* synthetic */ PAGInterstitialAd access$302(ToutiaoInterstitialAdapter r0, PAGInterstitialAd r1) {
        r0.mPAGInterstitialAd = r1;
        return r1;
    }

    private boolean extrasAreValid(Map<String, String> r2) {
        return r2.containsKey("appId");
    }

    private void intFullScreen(String r3) {
        PAGInterstitialRequest r0 = new PAGInterstitialRequest();
        if (TextUtils.isEmpty(r3) == true) goto L5;
        r0.setAdString(r3);
    L5:
        PAGInterstitialAd.loadAd(this.placementId, r0, new AnonymousClass2(this));
    }

    @Override // com.tradplus.ads.base.adapter.interstitial.TPInterstitialAdapter, com.tradplus.ads.base.adapter.TPBaseAdapter
    public void clean() {
        super.clean();
        PAGInterstitialAd r0 = this.mPAGInterstitialAd;
        if (r0 == null) goto L5;
        r0.setAdInteractionListener(null);
        this.mPAGInterstitialAd = null;
    L5:
        String r1 = this.placementId;
        if (r1 == null) goto L9;
        this.mCallbackRouter.removeListeners(r1);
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
        return !isAdsTimeOut();
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void loadCustomAd(Context r5, Map<String, Object> r6, Map<String, String> r7) {
        if (this.mLoadAdapterListener != null) goto L6;
        return;
    L6:
        if (extrasAreValid(r7) == false) goto L12;
        this.placementId = r7.get("placementId");
        final String r0 = r7.get("Bidding-Payload");
        if (r7.containsKey("name") == false) goto L10;
        this.mName = r7.get("name");
    L10:
        ToutiaoInterstitialCallbackRouter r1 = ToutiaoInterstitialCallbackRouter.getInstance();
        this.mCallbackRouter = r1;
        r1.addListener(this.placementId, this.mLoadAdapterListener);
        PangleInitManager.getInstance().initSDK(r5, r6, r7, new AnonymousClass1(this, r0));
        return;
    L12:
        this.mLoadAdapterListener.loadAdapterLoadFailed(new TPError("Native Network or Custom Event adapter was configured incorrectly."));
    }

    @Override // com.tradplus.ads.base.adapter.interstitial.TPInterstitialAdapter
    public void showAd() {
        ToutiaoInterstitialCallbackRouter r0 = this.mCallbackRouter;
        if (r0 == null) goto L7;
        TPShowAdapterListener r1 = this.mShowListener;
        if (r1 == null) goto L7;
        r0.addShowListener(this.placementId, r1);
    L7:
        Activity r2 = GlobalTradPlus.getInstance().getActivity();
        if (r2 == null) goto L10;
        PAGInterstitialAd r3 = this.mPAGInterstitialAd;
        if (r3 == null) goto L17;
        r3.setAdInteractionListener(new AnonymousClass3(this));
        this.mPAGInterstitialAd.show(r2);
        return;
    L17:
        if (this.mCallbackRouter.getShowListener(this.placementId) == null) goto L19;
        this.mCallbackRouter.getShowListener(this.placementId).onAdVideoError(new TPError("Unspecified error."));
    L19:
        Log.i("PangleInterstitial", "showAd, PAGInterstitialAd == null");
        return;
    L10:
        if (this.mCallbackRouter.getShowListener(this.placementId) == null) goto L12;
        this.mCallbackRouter.getShowListener(this.placementId).onAdVideoError(new TPError("Context is not Acvitiy context"));
    L12:
        Log.i("PangleInterstitial", "showAd, activity == null");
    }
}
