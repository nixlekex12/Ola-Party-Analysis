package com.tradplus.ads.google;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.VersionInfo;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.google.android.gms.ads.query.QueryInfo;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.adapter.nativead.TPNativeAdapter;
import com.tradplus.ads.base.common.TPError;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
class GooglePlayServicesNative extends TPNativeAdapter {
    private int adChoicesPosition;
    private String adUnitId;
    private boolean isBiddingAdToShow;
    private String mAdSize;
    private GoogleNativeAd mGoogleNativeAd;
    private Boolean mVideoMute;
    private String name;
    private AdRequest request;

    GooglePlayServicesNative() {
        this.mVideoMute = Boolean.TRUE;
        this.adChoicesPosition = 1;
        this.isBiddingAdToShow = false;
    }

    static /* synthetic */ void access$000(GooglePlayServicesNative r0, Map r1, Context r2) {
        r0.requestNative(r1, r2);
    }

    static /* synthetic */ GoogleNativeAd access$100(GooglePlayServicesNative r0) {
        return r0.mGoogleNativeAd;
    }

    static /* synthetic */ GoogleNativeAd access$102(GooglePlayServicesNative r0, GoogleNativeAd r1) {
        r0.mGoogleNativeAd = r1;
        return r1;
    }

    static /* synthetic */ boolean access$202(GooglePlayServicesNative r0, boolean r1) {
        r0.isBiddingAdToShow = r1;
        return r1;
    }

    static /* synthetic */ Map access$302(GooglePlayServicesNative r0, Map r1) {
        r0.impPaidMap = r1;
        return r1;
    }

    static /* synthetic */ Map access$400(GooglePlayServicesNative r0) {
        return r0.impPaidMap;
    }

    static /* synthetic */ Map access$500(GooglePlayServicesNative r0) {
        return r0.impPaidMap;
    }

    static /* synthetic */ Map access$600(GooglePlayServicesNative r0) {
        return r0.impPaidMap;
    }

    static /* synthetic */ Map access$700(GooglePlayServicesNative r0) {
        return r0.impPaidMap;
    }

    private int calculateAdRatio(String r3) {
        Log.i("AdmobNative", "calculateAdRatio: " + r3);
        if ("3".equals(r3) == false) goto L7;
        return 2;
    L7:
        if ("4".equals(r3) == false) goto L11;
        return 3;
    L11:
        if ("5".equals(r3) == false) goto L14;
        return 4;
    L14:
        return 1;
    }

    private boolean extrasAreValid(Map<String, String> r2) {
        return r2.containsKey("placementId");
    }

    private void loadAd(final Context r4, String r5) {
        AdLoader.Builder r0 = new AdLoader.Builder(r4, r5);
        NativeAdOptions.Builder r6 = new NativeAdOptions.Builder();
        r6.setRequestMultipleImages(false);
        r6.setReturnUrlsForImageAssets(false);
        r6.setVideoOptions(new VideoOptions.Builder().setStartMuted(this.mVideoMute.booleanValue()).build());
        Log.i("AdmobNative", "adchoices adChoicesPosition: " + this.adChoicesPosition);
        r6.setAdChoicesPlacement(this.adChoicesPosition);
        r6.setMediaAspectRatio(calculateAdRatio(this.mAdSize));
        r0.forNativeAd(new AnonymousClass3(this, r4)).withAdListener(new AnonymousClass2(this)).withNativeAdOptions(r6.build()).build().loadAd(this.request);
    }

    private void requestNative(Map<String, Object> r4, Context r5) {
        Object r6 = r4.get("Admob_Adchoices");     // Catch: Throwable -> L7
        Log.i("AdmobNative", "adchoices: " + r6);     // Catch: Throwable -> L7
        if ((r6 instanceof Integer) == false) goto L11;
        this.adChoicesPosition = ((Integer) r6).intValue();     // Catch: Throwable -> L7
    L11:
        loadAd(r5, this.adUnitId);
        return;
    L7:
        th = move-exception;
        Log.i("AdmobNative", "requestNative: Exception : " + th.getLocalizedMessage());
        if (this.mLoadAdapterListener == null) goto L11;
        TPError r0 = new TPError("Unspecified error.");
        r0.setErrorMessage(th.getLocalizedMessage());
        this.mLoadAdapterListener.loadAdapterLoadFailed(r0);
        goto L11
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void clean() {
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void getBiddingToken(Context r4, Map<String, String> r5, Map<String, Object> r6, final TPBaseAdapter.OnS2STokenListener r7) {
        GoogleInitManager.getInstance().setInitState("2");
        GoogleInitManager.getInstance().setLocalContentParmas(r6);
        if (r5 != null) goto L5;
    L9:
        final int r0 = 0;
    L10:
        AdRequest r8 = GoogleInitManager.getInstance().getAdmobAdRequest(r6, r5, true);
        this.request = r8;
        QueryInfo.generate(r4, AdFormat.NATIVE, r8, new AnonymousClass4(this, r7, r0));
        return;
    L5:
        if (r5.size() <= 0) goto L9;
        if (r5.containsKey("is_hybrid_setup") == false) goto L9;
        r0 = Integer.parseInt(r5.get("is_hybrid_setup"));
        goto L10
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
    public void loadCustomAd(final Context r8, final Map<String, Object> r9, Map<String, String> r10) {
        if (this.mLoadAdapterListener != null) goto L6;
        return;
    L6:
        if (extrasAreValid(r10) == false) goto L20;
        this.adUnitId = r10.get("placementId");
        this.mAdSize = r10.get("ad_size" + this.adUnitId);
        this.name = r10.get("name");
        if (r9 != null) goto L10;
    L18:
        this.request = GoogleInitManager.getInstance().getAdmobAdRequest(r9, r10, false);
        GoogleInitManager.getInstance().initSDK(r8, this.request, r9, r10, new AnonymousClass1(this, r9, r8));
        return;
    L10:
        if (r9.size() <= 0) goto L18;
        if (r9.containsKey("native_video_mute") == false) goto L15;
        this.mVideoMute = (Boolean) r9.get("native_video_mute");
    L15:
        if (r9.containsKey("adchoices_position") == false) goto L17;
        this.adChoicesPosition = ((Integer) r9.get("adchoices_position")).intValue();
        Log.i("AdmobNative", "adChoicesPosition: " + this.adChoicesPosition);
    L17:
        GoogleInitManager.getInstance().setLocalContentParmas(r9);
        goto L18
    L20:
        this.mLoadAdapterListener.loadAdapterLoadFailed(new TPError("Native Network or Custom Event adapter was configured incorrectly."));
    }
}
