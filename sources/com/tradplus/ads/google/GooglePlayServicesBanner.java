package com.tradplus.ads.google;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.VersionInfo;
import com.google.android.gms.ads.query.QueryInfo;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.adapter.TPLoadAdapterListener;
import com.tradplus.ads.base.adapter.banner.TPBannerAdImpl;
import com.tradplus.ads.base.adapter.banner.TPBannerAdapter;
import com.tradplus.ads.base.common.TPError;
import com.tradplus.ads.common.util.Views;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
class GooglePlayServicesBanner extends TPBannerAdapter {
    private boolean isBiddingAdToShow;
    private boolean isCallbackImpression;
    private String mAdSize;
    private AdView mGoogleAdView;
    private String name;
    private String placementId;
    private AdRequest request;
    private TPBannerAdImpl tpBannerAd;

    private class AdViewListener extends AdListener {
        final /* synthetic */ GooglePlayServicesBanner this$0;

        private AdViewListener(GooglePlayServicesBanner r1) {
            this.this$0 = r1;
        }

        /* synthetic */ AdViewListener(GooglePlayServicesBanner r1, AnonymousClass1 r2) {
            this(r1);
        }

        @Override // com.google.android.gms.ads.AdListener, com.google.android.gms.ads.internal.client.zza
        public void onAdClicked() {
            Log.i("AdmobBanner", "onAdClicked: ");
            if (GooglePlayServicesBanner.access$200(this.this$0) == null) goto L6;
            GooglePlayServicesBanner.access$200(this.this$0).adClicked();
            return;
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdClosed() {
            Log.i("AdmobBanner", "onAdClosed: ");
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdFailedToLoad(LoadAdError r4) {
            Log.i("AdmobBanner", "Google Play Services banner ad failed to load ， errorCode : " + r4.getMessage());
            TPLoadAdapterListener r0 = this.this$0.mLoadAdapterListener;
            if (r0 == null) goto L6;
            r0.loadAdapterLoadFailed(GoogleErrorUtil.getTradPlusErrorCode(new TPError("Third-party network failed to provide an ad."), r4));
            return;
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdImpression() {
            Log.i("AdmobBanner", "onAdImpression: ");
            new Handler().postDelayed(new AnonymousClass1(this), 1000);
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdLoaded() {
            if (GooglePlayServicesBanner.access$500(this.this$0) != null) goto L5;
            return;
        L5:
            GooglePlayServicesBanner.access$500(this.this$0).setOnPaidEventListener(new AnonymousClass2(this));
            Log.i("AdmobBanner", "onAdLoaded:");
            GooglePlayServicesBanner r0 = this.this$0;
            if (r0.mLoadAdapterListener != null) goto L8;
            return;
        L8:
            if (GooglePlayServicesBanner.access$200(r0) != null) goto L10;
            GooglePlayServicesBanner r1 = this.this$0;
            GooglePlayServicesBanner.access$202(r1, new TPBannerAdImpl(null, GooglePlayServicesBanner.access$500(r1)));
        L10:
            GooglePlayServicesBanner r2 = this.this$0;
            r2.mLoadAdapterListener.loadAdapterLoaded(GooglePlayServicesBanner.access$200(r2));
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdOpened() {
            Log.i("AdmobBanner", "onAdOpened: ");
        }
    }

    GooglePlayServicesBanner() {
    }

    static /* synthetic */ void access$000(GooglePlayServicesBanner r0, Context r1) {
        r0.requestBanner(r1);
    }

    static /* synthetic */ Map access$1000(GooglePlayServicesBanner r0) {
        return r0.impPaidMap;
    }

    static /* synthetic */ TPBannerAdImpl access$200(GooglePlayServicesBanner r0) {
        return r0.tpBannerAd;
    }

    static /* synthetic */ TPBannerAdImpl access$202(GooglePlayServicesBanner r0, TPBannerAdImpl r1) {
        r0.tpBannerAd = r1;
        return r1;
    }

    static /* synthetic */ boolean access$300(GooglePlayServicesBanner r0) {
        return r0.isCallbackImpression;
    }

    static /* synthetic */ boolean access$302(GooglePlayServicesBanner r0, boolean r1) {
        r0.isCallbackImpression = r1;
        return r1;
    }

    static /* synthetic */ boolean access$402(GooglePlayServicesBanner r0, boolean r1) {
        r0.isBiddingAdToShow = r1;
        return r1;
    }

    static /* synthetic */ AdView access$500(GooglePlayServicesBanner r0) {
        return r0.mGoogleAdView;
    }

    static /* synthetic */ Map access$602(GooglePlayServicesBanner r0, Map r1) {
        r0.impPaidMap = r1;
        return r1;
    }

    static /* synthetic */ Map access$700(GooglePlayServicesBanner r0) {
        return r0.impPaidMap;
    }

    static /* synthetic */ Map access$800(GooglePlayServicesBanner r0) {
        return r0.impPaidMap;
    }

    static /* synthetic */ Map access$900(GooglePlayServicesBanner r0) {
        return r0.impPaidMap;
    }

    private boolean localExtrasAreValid(Map<String, Object> r2) {
        if ((r2.get("com_tp_ad_width") instanceof Integer) == true) goto L5;
    L7:
        return false;
    L5:
        if ((r2.get("com_tp_ad_height") instanceof Integer) == false) goto L7;
        return true;
    }

    private void requestBanner(Context r4) {
        AdView r0 = new AdView(r4);
        this.mGoogleAdView = r0;
        r0.setAdListener(new AdViewListener(this, null));
        this.mGoogleAdView.setAdUnitId(this.placementId);
        this.mGoogleAdView.setAdSize(GoogleInitManager.getInstance().calculateAdSize(this.mAdSize, r4));
        this.mGoogleAdView.loadAd(this.request);     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        Log.i("AdmobBanner", "Exception: " + th.getLocalizedMessage());
        if (this.mLoadAdapterListener == null) goto L12;
        TPError r1 = new TPError("Unspecified error.");
        r1.setErrorMessage(th.getLocalizedMessage());
        this.mLoadAdapterListener.loadAdapterLoadFailed(r1);
        return;
    }

    private boolean serverExtrasAreValid(Map<String, String> r2) {
        String r3 = r2.get("placementId");
        if (r3 != null) goto L5;
    L7:
        return false;
    L5:
        if (r3.length() <= 0) goto L7;
        return true;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void clean() {
        Log.i("AdmobBanner", "clean: ");
        AdView r0 = this.mGoogleAdView;
        if (r0 == null) goto L6;
        Views.removeFromParent(r0);
        this.mGoogleAdView.setAdListener(null);
        this.mGoogleAdView.destroy();
        this.mGoogleAdView = null;
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void getBiddingToken(Context r11, Map<String, String> r12, Map<String, Object> r13, final TPBaseAdapter.OnS2STokenListener r14) {
        GoogleInitManager.getInstance().setInitState("2");
        GoogleInitManager.getInstance().setLocalContentParmas(r13);
        int r1 = 50;
        int r2 = 320;
        if (r12 != null) goto L5;
    L14:
        final int r6 = 320;
        final int r7 = 50;
    L15:
        final int r8 = 0;
    L16:
        AdRequest r15 = GoogleInitManager.getInstance().getAdmobAdRequest(r13, r12, true);
        this.request = r15;
        QueryInfo.generate(r11, AdFormat.BANNER, r15, new AnonymousClass2(this, r14, r6, r7, r8));
        return;
    L5:
        if (r12.size() <= 0) goto L14;
        if (r11 == null) goto L11;
        if (r12.containsKey("ad_size") == false) goto L11;
        String r3 = r12.get("ad_size");
        AdSize r4 = GoogleInitManager.getInstance().calculateAdSize(r3, r11);
        int r5 = r4.getHeight();
        r2 = r4.getWidth();
        r1 = r5;
    L11:
        if (r12.containsKey("is_hybrid_setup") == false) goto L13;
        r8 = Integer.parseInt(r12.get("is_hybrid_setup"));
        r7 = r1;
        r6 = r2;
        goto L16
    L13:
        r7 = r1;
        r6 = r2;
        goto L15
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkName() {
        return this.name;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkVersion() {
        VersionInfo r0 = MobileAds.getVersion();
        return r0.getMajorVersion() + "." + r0.getMinorVersion() + "." + r0.getMicroVersion() + "";
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public boolean getReadyToImpression() {
        return this.isBiddingAdToShow;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void loadCustomAd(final Context r8, Map<String, Object> r9, Map<String, String> r10) {
        if (serverExtrasAreValid(r10) == false) goto L9;
        this.placementId = r10.get("placementId");
        if (r10.containsKey("ad_size" + this.placementId) == false) goto L7;
        this.mAdSize = r10.get("ad_size" + this.placementId);
    L7:
        this.name = r10.get("name");
        Log.i("AdmobBanner", "BannerSize: " + this.mAdSize);
        GoogleInitManager.getInstance().setLocalContentParmas(r9);
        this.request = GoogleInitManager.getInstance().getAdmobAdRequest(r9, r10, false);
        GoogleInitManager.getInstance().initSDK(r8, this.request, r9, r10, new AnonymousClass1(this, r8));
        return;
    L9:
        this.mLoadAdapterListener.loadAdapterLoadFailed(new TPError("Native Network or Custom Event adapter was configured incorrectly."));
    }
}
