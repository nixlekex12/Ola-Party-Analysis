package com.tradplus.ads.google;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.VersionInfo;
import com.google.android.gms.ads.appopen.AppOpenAd;
import com.google.android.gms.ads.query.QueryInfo;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.adapter.TPShowAdapterListener;
import com.tradplus.ads.base.adapter.splash.TPSplashAdapter;
import com.tradplus.ads.base.common.TPError;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class googlePlaySplashAd extends TPSplashAdapter {
    private final AppOpenAd.AppOpenAdLoadCallback appOpenAdLoadCallback;
    final FullScreenContentCallback fullScreenContentCallback;
    private boolean isBiddingAdToShow;
    private long loadTime;
    private String mAdUnitId;
    private AppOpenAd mAppOpenAd;
    private int mOrientation;
    private Integer mVideoMute;
    private String name;
    private AdRequest request;

    public googlePlaySplashAd() {
        this.mVideoMute = 0;
        this.mOrientation = 1;
        this.isBiddingAdToShow = false;
        this.appOpenAdLoadCallback = new AnonymousClass2(this);
        this.fullScreenContentCallback = new AnonymousClass3(this);
    }

    static /* synthetic */ Integer access$000(googlePlaySplashAd r0) {
        return r0.mVideoMute;
    }

    static /* synthetic */ void access$100(googlePlaySplashAd r0, Context r1) {
        r0.requestSplash(r1);
    }

    static /* synthetic */ long access$202(googlePlaySplashAd r0, long r1) {
        r0.loadTime = r1;
        return r1;
    }

    static /* synthetic */ AppOpenAd access$300(googlePlaySplashAd r0) {
        return r0.mAppOpenAd;
    }

    static /* synthetic */ AppOpenAd access$302(googlePlaySplashAd r0, AppOpenAd r1) {
        r0.mAppOpenAd = r1;
        return r1;
    }

    static /* synthetic */ Map access$402(googlePlaySplashAd r0, Map r1) {
        r0.impPaidMap = r1;
        return r1;
    }

    static /* synthetic */ Map access$500(googlePlaySplashAd r0) {
        return r0.impPaidMap;
    }

    static /* synthetic */ Map access$600(googlePlaySplashAd r0) {
        return r0.impPaidMap;
    }

    static /* synthetic */ Map access$700(googlePlaySplashAd r0) {
        return r0.impPaidMap;
    }

    static /* synthetic */ Map access$800(googlePlaySplashAd r0) {
        return r0.impPaidMap;
    }

    static /* synthetic */ boolean access$902(googlePlaySplashAd r0, boolean r1) {
        r0.isBiddingAdToShow = r1;
        return r1;
    }

    private void requestSplash(Context r5) {
        if (this.mOrientation != 2) goto L5;
        this.mOrientation = 2;
    L5:
        Log.i("AdmobSplash", "Orientation: " + this.mOrientation + ", 1:竖屏；2:横屏");
        AppOpenAd.load(r5, this.mAdUnitId, this.request, this.mOrientation, this.appOpenAdLoadCallback);
    }

    private boolean wasLoadTimeLessThanNHoursAgo(long r5) {
        if ((System.currentTimeMillis() - this.loadTime) >= (r5 * 3600000)) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void clean() {
        AppOpenAd r0 = this.mAppOpenAd;
        if (r0 == null) goto L6;
        r0.setFullScreenContentCallback(null);
        this.mAppOpenAd = null;
        return;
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
        QueryInfo.generate(r4, AdFormat.APP_OPEN_AD, r8, new AnonymousClass4(this, r7, r0));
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
    public boolean isReady() {
        return true;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void loadCustomAd(final Context r8, Map<String, Object> r9, Map<String, String> r10) {
        if (r10 != null) goto L4;
    L6:
        if (r9 != null) goto L8;
    L15:
        this.request = GoogleInitManager.getInstance().getAdmobAdRequest(r9, r10, false);
        GoogleInitManager.getInstance().initSDK(r8, this.request, r9, r10, new AnonymousClass1(this, r8));
        return;
    L8:
        if (r9.size() <= 0) goto L15;
        if (r9.containsKey("Admob_Direction") == false) goto L13;
        this.mOrientation = ((Integer) r9.get("Admob_Direction")).intValue();
    L13:
        if (r9.containsKey("video_admob_mute") == false) goto L15;
        this.mVideoMute = Integer.valueOf(((Integer) r9.get("video_admob_mute")).intValue());
        goto L15
    L4:
        if (r10.size() <= 0) goto L6;
        this.mAdUnitId = r10.get("placementId");
        this.name = r10.get("name");
        goto L6
    }

    @Override // com.tradplus.ads.base.adapter.splash.TPSplashAdapter
    public void showAd() {
        Activity r0 = GlobalTradPlus.getInstance().getActivity();
        if (r0 != null) goto L9;
        TPShowAdapterListener r1 = this.mShowListener;
        if (r1 == null) goto L15;
        r1.onAdVideoError(new TPError("Context is not Acvitiy context"));
        return;
    L15:
        return;
    L9:
        if (this.mAppOpenAd == null) goto L11;
        Log.i("AdmobSplash", "showAd: ");
        this.mAppOpenAd.setFullScreenContentCallback(this.fullScreenContentCallback);
        this.mAppOpenAd.show(r0);
        return;
    L11:
        TPShowAdapterListener r2 = this.mShowListener;
        if (r2 == null) goto L17;
        r2.onAdVideoError(new TPError("Didn't find valid adv.Show Failed"));
        return;
    }
}
