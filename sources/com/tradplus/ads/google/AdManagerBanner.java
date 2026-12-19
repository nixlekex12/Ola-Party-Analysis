package com.tradplus.ads.google;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.VersionInfo;
import com.google.android.gms.ads.admanager.AdManagerAdRequest;
import com.google.android.gms.ads.admanager.AdManagerAdView;
import com.tradplus.ads.base.adapter.banner.TPBannerAdImpl;
import com.tradplus.ads.base.adapter.banner.TPBannerAdapter;
import com.tradplus.ads.base.common.TPError;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class AdManagerBanner extends TPBannerAdapter {
    private AdManagerAdView adView;
    private String mAdSize;
    private String mContentUrls;
    private ArrayList<String> mNeighboringUrls;
    private String name;
    private String placementId;
    private AdManagerAdRequest request;
    private TPBannerAdImpl tpBannerAd;

    public AdManagerBanner() {
    }

    static /* synthetic */ void access$000(AdManagerBanner r0, Context r1) {
        r0.requestBanner(r1);
    }

    static /* synthetic */ TPBannerAdImpl access$100(AdManagerBanner r0) {
        return r0.tpBannerAd;
    }

    static /* synthetic */ TPBannerAdImpl access$102(AdManagerBanner r0, TPBannerAdImpl r1) {
        r0.tpBannerAd = r1;
        return r1;
    }

    static /* synthetic */ AdManagerAdView access$200(AdManagerBanner r0) {
        return r0.adView;
    }

    private void requestBanner(Context r5) {
        AdManagerAdView r0 = new AdManagerAdView(r5);
        this.adView = r0;
        r0.setAdSizes(new AdSize[]{GoogleInitManager.getInstance().calculateAdSize(this.mAdSize, r5)});
        this.adView.setAdUnitId(this.placementId);
        this.adView.setAdListener(new AnonymousClass2(this));
        this.adView.loadAd(this.request);
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void clean() {
        AdManagerAdView r0 = this.adView;
        if (r0 == null) goto L6;
        r0.setAdListener(null);
        this.adView.destroy();
        this.adView = null;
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
    public void loadCustomAd(final Context r8, Map<String, Object> r9, Map<String, String> r10) {
        if (this.mLoadAdapterListener != null) goto L5;
        return;
    L5:
        if (r10 != null) goto L7;
    L25:
        this.mLoadAdapterListener.loadAdapterLoadFailed(new TPError("Native Network or Custom Event adapter was configured incorrectly."));
        return;
    L7:
        if (r10.size() <= 0) goto L25;
        this.placementId = r10.get("placementId");
        this.mAdSize = r10.get("ad_size" + this.placementId);
        this.name = r10.get("name");
        if (r9 != null) goto L11;
    L23:
        this.request = AdManagerInit.getInstance().getAdmobAdRequest(r9, r10, this.mContentUrls, this.mNeighboringUrls);
        AdManagerInit.getInstance().initSDK(r8, this.request, r9, r10, new AnonymousClass1(this, r8));
        return;
    L11:
        if (r9.size() <= 0) goto L23;
        if (r9.containsKey("google_neighboring_contenturls") == false) goto L23;
        Object r0 = r9.get("google_neighboring_contenturls");
        if ((r0 instanceof ArrayList) == false) goto L23;
        ArrayList r1 = (ArrayList) r0;
        int r2 = r1.size();
        Log.i("GAMBanner", "contentUrl size : " + r2);
        if (r2 != 1) goto L21;
        this.mContentUrls = (String) r1.get(0);     // Catch: Throwable -> L27
    L21:
        if (r2 < 2) goto L23;
        ArrayList<String> r3 = new ArrayList();     // Catch: Throwable -> L27
        this.mNeighboringUrls = r3;     // Catch: Throwable -> L27
        r3.addAll(r1);     // Catch: Throwable -> L27
        goto L23
    }
}
