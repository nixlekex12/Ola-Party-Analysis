package com.tradplus.ads.google;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.VersionInfo;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.admanager.AdManagerAdRequest;
import com.google.android.gms.ads.admanager.AdManagerAdView;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.tradplus.ads.base.adapter.nativead.TPNativeAdapter;
import com.tradplus.ads.base.common.TPError;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
class AdManagerNative extends TPNativeAdapter {
    private int adChoicesPosition;
    private Integer adSize;
    private String adUnitId;
    private AdManagerAdView mAdManagerAdView;
    private AdManagerNativeAd mAdManagerNativeAd;
    private String mAdSize;
    private String mContentUrls;
    private int mIsTemplateRending;
    private ArrayList<String> mNeighboringUrls;
    private Boolean mVideoMute;
    private String name;
    private AdManagerAdRequest request;

    AdManagerNative() {
        this.mVideoMute = Boolean.TRUE;
        this.adChoicesPosition = 1;
    }

    static /* synthetic */ void access$000(AdManagerNative r0, Map r1, Context r2) {
        r0.requestNative(r1, r2);
    }

    static /* synthetic */ AdManagerNativeAd access$100(AdManagerNative r0) {
        return r0.mAdManagerNativeAd;
    }

    static /* synthetic */ AdManagerNativeAd access$102(AdManagerNative r0, AdManagerNativeAd r1) {
        r0.mAdManagerNativeAd = r1;
        return r1;
    }

    private int calculateAdRatio(String r3) {
        Log.i("GAMNative", "calculateAdRatio: " + r3);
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

    private AdSize calculateAdSize(int r3) {
        Log.i("GAMNative", "calculateAdSize: " + r3);
        if (2 != r3) goto L7;
        return AdSize.LARGE_BANNER;
    L7:
        if (3 != r3) goto L11;
        return AdSize.MEDIUM_RECTANGLE;
    L11:
        if (4 != r3) goto L15;
        return AdSize.FLUID;
    L15:
        if (5 != r3) goto L19;
        return AdSize.LEADERBOARD;
    L19:
        return AdSize.BANNER;
    }

    private boolean extrasAreValid(Map<String, String> r2) {
        return r2.containsKey("placementId");
    }

    private void loadAd(final Context r5, String r6) {
        Log.i("GAMNative", "requestNative adUnitId:" + r6);
        AdLoader.Builder r0 = new AdLoader.Builder(r5, r6);
        NativeAdOptions.Builder r7 = new NativeAdOptions.Builder();
        r7.setRequestMultipleImages(false);
        r7.setReturnUrlsForImageAssets(false);
        r7.setVideoOptions(new VideoOptions.Builder().setStartMuted(this.mVideoMute.booleanValue()).build());
        Log.i("GAMNative", "adchoices adChoicesPosition: " + this.adChoicesPosition);
        r7.setAdChoicesPlacement(this.adChoicesPosition);
        r7.setMediaAspectRatio(calculateAdRatio(this.mAdSize));
        r0.forNativeAd(new AnonymousClass4(this, r5)).withAdListener(new AnonymousClass3(this)).withNativeAdOptions(r7.build()).build().loadAd(this.request);
    }

    private void requestNative(Map<String, Object> r4, Context r5) {
        if (this.mIsTemplateRending != 1) goto L15;
        Log.i("GAMNative", "requestExpressNative: adUnitId:" + this.adUnitId);
        final AdManagerAdView r6 = new AdManagerAdView(r5);
        r6.setAdUnitId(this.adUnitId);
        r6.setAdSize(calculateAdSize(this.adSize.intValue()));
        r6.setAdListener(new AnonymousClass2(this, r6));
        r6.loadAd(this.request);
        return;
    L15:
        Object r7 = r4.get("Admob_Adchoices");     // Catch: Exception -> L9
        Log.i("GAMNative", "adchoices:" + r7);     // Catch: Exception -> L9
        if ((r7 instanceof Integer) == false) goto L13;
        this.adChoicesPosition = ((Integer) r7).intValue();     // Catch: Exception -> L9
    L13:
        loadAd(r5, this.adUnitId);
        return;
    L9:
        e = move-exception;
        Log.i("GAMNative", "requestNative: Exception : " + e.getLocalizedMessage());
        if (this.mLoadAdapterListener == null) goto L13;
        TPError r0 = new TPError("Unspecified error.");
        r0.setErrorMessage(e.getLocalizedMessage());
        this.mLoadAdapterListener.loadAdapterLoadFailed(r0);
        goto L13
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void clean() {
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
    public void loadCustomAd(final Context r8, final Map<String, Object> r9, Map<String, String> r10) {
        if (this.mLoadAdapterListener != null) goto L6;
        return;
    L6:
        if (extrasAreValid(r10) == false) goto L36;
        this.adUnitId = r10.get("placementId");
        String r0 = r10.get("is_template_rendering");
        this.mAdSize = r10.get("ad_size" + this.adUnitId);
        this.name = r10.get("name");
        if (TextUtils.isEmpty(r0) == true) goto L11;
        this.mIsTemplateRending = Integer.parseInt(r0);
    L11:
        if (r9 == null) goto L24;
        if (r9.size() <= 0) goto L24;
        if (r9.containsKey("native_video_mute") == false) goto L18;
        this.mVideoMute = (Boolean) r9.get("native_video_mute");
    L18:
        if (r9.containsKey("native_express_size") == false) goto L21;
        this.adSize = (Integer) r9.get("native_express_size");
    L21:
        if (r9.containsKey("adchoices_position") == false) goto L24;
        this.adChoicesPosition = ((Integer) r9.get("adchoices_position")).intValue();
        Log.i("GAMNative", "adChoicesPosition: " + this.adChoicesPosition);
    L24:
        if (r9.containsKey("google_neighboring_contenturls") == false) goto L34;
        Object r1 = r9.get("google_neighboring_contenturls");
        if ((r1 instanceof ArrayList) == false) goto L34;
        ArrayList r2 = (ArrayList) r1;
        int r3 = r2.size();
        Log.i("GAMNative", "contentUrl size : " + r3);
        if (r3 != 1) goto L32;
        this.mContentUrls = (String) r2.get(0);     // Catch: Throwable -> L38
    L32:
        if (r3 < 2) goto L34;
        ArrayList<String> r4 = new ArrayList();     // Catch: Throwable -> L38
        this.mNeighboringUrls = r4;     // Catch: Throwable -> L38
        r4.addAll(r2);     // Catch: Throwable -> L38
    L34:
        this.request = AdManagerInit.getInstance().getAdmobAdRequest(r9, r10, this.mContentUrls, this.mNeighboringUrls);
        GoogleInitManager.getInstance().initSDK(r8, this.request, r9, r10, new AnonymousClass1(this, r9, r8));
        return;
    L36:
        this.mLoadAdapterListener.loadAdapterLoadFailed(new TPError("Native Network or Custom Event adapter was configured incorrectly."));
    }
}
