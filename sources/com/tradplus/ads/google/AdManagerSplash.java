package com.tradplus.ads.google;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.VersionInfo;
import com.google.android.gms.ads.admanager.AdManagerAdRequest;
import com.google.android.gms.ads.appopen.AppOpenAd;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPShowAdapterListener;
import com.tradplus.ads.base.adapter.splash.TPSplashAdapter;
import com.tradplus.ads.base.common.TPError;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class AdManagerSplash extends TPSplashAdapter {
    private final FullScreenContentCallback fullScreenContentCallback;
    private AppOpenAd mAppOpenAd;
    private final AppOpenAd.AppOpenAdLoadCallback mAppOpenAdLoadCallback;
    private int mOrientation;
    private Integer mVideoMute;
    private String name;
    private String placementId;
    private AdManagerAdRequest request;

    public AdManagerSplash() {
        this.mVideoMute = 0;
        this.mOrientation = 1;
        this.mAppOpenAdLoadCallback = new AnonymousClass2(this);
        this.fullScreenContentCallback = new AnonymousClass3(this);
    }

    static /* synthetic */ Integer access$000(AdManagerSplash r0) {
        return r0.mVideoMute;
    }

    static /* synthetic */ void access$100(AdManagerSplash r0, Context r1) {
        r0.requestSplash(r1);
    }

    static /* synthetic */ AppOpenAd access$202(AdManagerSplash r0, AppOpenAd r1) {
        r0.mAppOpenAd = r1;
        return r1;
    }

    private void requestSplash(Context r5) {
        if (this.mOrientation != 2) goto L5;
        this.mOrientation = 2;
    L5:
        Log.i("GAMSplash", "Orientation: " + this.mOrientation + ", 1:竖屏；2:横屏");
        AppOpenAd.load(r5, this.placementId, this.request, this.mOrientation, this.mAppOpenAdLoadCallback);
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
    public String getNetworkName() {
        return this.name;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkVersion() {
        VersionInfo r0 = MobileAds.getVersion();
        return r0.getMajorVersion() + "." + r0.getMinorVersion() + "." + r0.getMicroVersion() + "";
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public boolean isReady() {
        return true;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void loadCustomAd(final Context r8, Map<String, Object> r9, Map<String, String> r10) {
        if (this.mLoadAdapterListener != null) goto L5;
        return;
    L5:
        if (r10 != null) goto L7;
    L20:
        this.mLoadAdapterListener.loadAdapterLoadFailed(new TPError("Native Network or Custom Event adapter was configured incorrectly."));
        return;
    L7:
        if (r10.size() <= 0) goto L20;
        this.placementId = r10.get("placementId");
        this.name = r10.get("name");
        if (r9 != null) goto L11;
    L18:
        this.request = AdManagerInit.getInstance().getAdmobAdRequest(r9, r10, null, null);
        AdManagerInit.getInstance().initSDK(r8, this.request, r9, r10, new AnonymousClass1(this, r8));
        return;
    L11:
        if (r9.size() <= 0) goto L18;
        if (r9.containsKey("Admob_Direction") == false) goto L16;
        this.mOrientation = ((Integer) r9.get("Admob_Direction")).intValue();
    L16:
        if (r9.containsKey("video_admob_mute") == false) goto L18;
        this.mVideoMute = Integer.valueOf(((Integer) r9.get("video_admob_mute")).intValue());
        goto L18
    }

    @Override // com.tradplus.ads.base.adapter.splash.TPSplashAdapter
    public void showAd() {
        Activity r0 = GlobalTradPlus.getInstance().getActivity();
        if (r0 != null) goto L8;
        TPShowAdapterListener r1 = this.mShowListener;
        if (r1 == null) goto L16;
        r1.onAdVideoError(new TPError("Context is not Acvitiy context"));
        return;
    L16:
        return;
    L8:
        AppOpenAd r2 = this.mAppOpenAd;
        if (r2 != null) goto L14;
        TPShowAdapterListener r3 = this.mShowListener;
        if (r3 == null) goto L17;
        r3.onAdVideoError(new TPError("Unspecified error."));
        return;
    L17:
        return;
    L14:
        r2.setFullScreenContentCallback(this.fullScreenContentCallback);
        this.mAppOpenAd.show(r0);
    }
}
