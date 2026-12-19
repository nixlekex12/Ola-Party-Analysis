package com.tradplus.ads.vungle;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPLoadAdapterListener;
import com.tradplus.ads.base.adapter.nativead.TPNativeAdapter;
import com.tradplus.ads.base.common.TPError;
import com.vungle.ads.BannerAdSize;
import com.vungle.ads.NativeAd;
import com.vungle.ads.VungleAds;
import com.vungle.ads.a;
import com.vungle.ads.g;
import com.vungle.ads.n;
import com.vungle.ads.u0;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class VungleNative extends TPNativeAdapter {
    private final n adBannerListener;
    private int adChoicesPosition;
    private final u0 adListener;
    private String adType;
    private String appId;
    private g bannerAd;
    private boolean disableLlifecycle;
    private int mIsTemplateRending;
    private String mName;
    private VungleTpNativeAd mVungleTpNativeAd;
    private NativeAd nativeAd;
    private String payload;
    private String placementId;

    public VungleNative() {
        this.adChoicesPosition = 1;
        this.adBannerListener = new AnonymousClass2(this);
        this.adListener = new AnonymousClass3(this);
    }

    static /* synthetic */ void access$000(VungleNative r0) {
        r0.requestAd();
    }

    static /* synthetic */ g access$100(VungleNative r0) {
        return r0.bannerAd;
    }

    static /* synthetic */ void access$200(VungleNative r0, TPError r1, String r2, String r3) {
        r0.loadFailed(r1, r2, r3);
    }

    static /* synthetic */ VungleTpNativeAd access$300(VungleNative r0) {
        return r0.mVungleTpNativeAd;
    }

    static /* synthetic */ VungleTpNativeAd access$302(VungleNative r0, VungleTpNativeAd r1) {
        r0.mVungleTpNativeAd = r1;
        return r1;
    }

    static /* synthetic */ NativeAd access$400(VungleNative r0) {
        return r0.nativeAd;
    }

    private int adChoicesPostition(int r3) {
        if (r3 != 0) goto L6;
        return 0;
    L6:
        if (r3 != 2) goto L8;
        return 3;
    L8:
        if (r3 != 3) goto L10;
        return 2;
    L10:
        return 1;
    }

    private void loadFailed(TPError r3, String r4, String r5) {
        Log.i("VungleNative", "loadFailed: errorCode :" + r4 + ", errorMsg :" + r5);
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.mLoadAdapterListener == null) goto L9;
        r3.setErrorCode(r4);
        r3.setErrorMessage(r5);
        this.mLoadAdapterListener.loadAdapterLoadFailed(r3);
        return;
    }

    private void requestAd() {
        Activity r0 = GlobalTradPlus.getInstance().getActivity();
        if (r0 != null) goto L8;
        TPLoadAdapterListener r1 = this.mLoadAdapterListener;
        if (r1 == null) goto L22;
        r1.loadAdapterLoadFailed(new TPError("Context is not Acvitiy context"));
        return;
    L22:
        return;
    L8:
        String r2 = null;
        if (this.mIsTemplateRending != 2) goto L16;
        Log.i("VungleNative", "request NativeAd: ");
        this.nativeAd = new NativeAd(r0, this.placementId);
        if ("interstitial".equals(this.adType) == false) goto L13;
        Log.i("VungleNative", "request NativeAdInterstitial: NativeAd.BOTTOM_RIGHT ");
        this.adChoicesPosition = 2;
    L13:
        this.nativeAd.setAdOptionsPosition(adChoicesPostition(this.adChoicesPosition));
        this.nativeAd.setAdListener(this.adListener);
        a r3 = this.nativeAd;
        if (TextUtils.isEmpty(this.payload) == true) goto L20;
    L19:
        r2 = this.payload;
    L20:
        r3.load(r2);
        return;
    L16:
        Log.i("VungleNative", "request BannerMREC: ");
        g r4 = new g(r0, this.placementId, BannerAdSize.VUNGLE_MREC);
        this.bannerAd = r4;
        r4.setAdListener(this.adBannerListener);
        r3 = this.bannerAd;
        if (TextUtils.isEmpty(this.payload) == false) goto L19;
        goto L19
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void clean() {
        Log.i("VungleNative", "clean: ");
        g r0 = this.bannerAd;
        if (r0 == null) goto L5;
        r0.finishAd();
        this.bannerAd.setAdListener(null);
        this.bannerAd = null;
    L5:
        NativeAd r1 = this.nativeAd;
        if (r1 == null) goto L9;
        r1.unregisterView();
        this.nativeAd.setAdListener(null);
        this.nativeAd = null;
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getBiddingToken(Context r3, Map<String, String> r4, Map<String, Object> r5) {
        VungleInitManager.getInstance().initSDK(r3, r5, r4, new AnonymousClass4(this));
        return VungleAds.getBiddingToken(r3);
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkName() {
        if (TextUtils.isEmpty(this.mName) == false) goto L6;
        return "LiftOff";
    L6:
        return this.mName;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkVersion() {
        return VungleAds.getSdkVersion();
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void loadCustomAd(Context r4, Map<String, Object> r5, Map<String, String> r6) {
        if (this.mLoadAdapterListener != null) goto L5;
        return;
    L5:
        if (r6 != null) goto L7;
    L22:
        this.mLoadAdapterListener.loadAdapterLoadFailed(new TPError("Native Network or Custom Event adapter was configured incorrectly."));
        return;
    L7:
        if (r6.size() <= 0) goto L22;
        this.placementId = r6.get("placementId");
        this.payload = r6.get("Bidding-Payload");
        this.mName = r6.get("name");
        this.adType = r6.get("adType");
        String r0 = r6.get("is_template_rendering");
        if (TextUtils.isEmpty(r0) == true) goto L11;
        this.mIsTemplateRending = Integer.parseInt(r0);
    L11:
        if (r5 != null) goto L13;
    L20:
        VungleInitManager.getInstance().initSDK(r4, r5, r6, new AnonymousClass1(this));
        return;
    L13:
        if (r5.size() <= 0) goto L20;
        if (r5.containsKey("adchoices_position") == false) goto L18;
        this.adChoicesPosition = ((Integer) r5.get("adchoices_position")).intValue();
        Log.i("VungleNative", "adChoicesPosition: " + this.adChoicesPosition);
    L18:
        if (r5.containsKey("disable_lifecycle") == false) goto L20;
        this.disableLlifecycle = ((Boolean) r5.get("disable_lifecycle")).booleanValue();
        Log.i("VungleNative", "disableLlifecycle: " + this.disableLlifecycle);
        goto L20
    }
}
