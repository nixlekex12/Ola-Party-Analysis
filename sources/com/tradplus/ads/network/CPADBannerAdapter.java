package com.tradplus.ads.network;

import android.content.Context;
import com.tradplus.ads.base.adapter.TPLoadAdapterListener;
import com.tradplus.ads.base.adapter.banner.TPBannerAdImpl;
import com.tradplus.ads.base.adapter.banner.TPBannerAdapter;
import com.tradplus.ads.base.common.TPError;
import com.tradplus.crosspro.network.open.CPBannerAd;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class CPADBannerAdapter extends TPBannerAdapter {
    private CPBannerAd cpBannerAd;
    private TPBannerAdImpl mTpBannerAd;
    private String name;

    public CPADBannerAdapter() {
    }

    static /* synthetic */ TPBannerAdImpl access$000(CPADBannerAdapter r0) {
        return r0.mTpBannerAd;
    }

    static /* synthetic */ TPBannerAdImpl access$002(CPADBannerAdapter r0, TPBannerAdImpl r1) {
        r0.mTpBannerAd = r1;
        return r1;
    }

    static /* synthetic */ CPBannerAd access$100(CPADBannerAdapter r0) {
        return r0.cpBannerAd;
    }

    static /* synthetic */ void access$200(CPADBannerAdapter r0, TPLoadAdapterListener r1, TPError r2) {
        r0.loadFailed(r1, r2);
    }

    private void loadFailed(TPLoadAdapterListener r1, TPError r2) {
        if (r1 == null) goto L5;
        r1.loadAdapterLoadFailed(r2);
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void clean() {
        CPBannerAd r0 = this.cpBannerAd;
        if (r0 == null) goto L6;
        r0.onDestroy();
        this.cpBannerAd = null;
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkName() {
        return this.name;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkVersion() {
        return "27.12.3.0.1";
    }

    @Override // com.tradplus.ads.base.adapter.banner.TPBannerAdapter, com.tradplus.ads.base.adapter.TPBaseAdapter
    public boolean isReady() {
        return !isAdsTimeOut();
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void loadCustomAd(Context r4, Map<String, Object> r5, Map<String, String> r6) {
        String r7 = "";
        if (r6 != null) goto L5;
    L10:
        TPLoadAdapterListener r8 = this.mLoadAdapterListener;
        if (r8 == null) goto L14;
        r8.loadAdapterLoadFailed(new TPError("Native Network or Custom Event adapter was configured incorrectly."));
        return;
    L14:
        String r9 = "";
    L15:
        CPBannerAd r0 = new CPBannerAd(r4, r7, getAdUnitId(), r9);
        this.cpBannerAd = r0;
        r0.setAdListener(new AnonymousClass1(this));
        this.cpBannerAd.loadAd();
        return;
    L5:
        if (r6.size() <= 0) goto L10;
        String r1 = r6.get("placementId");
        this.name = r6.get("name");
        if (r6.containsKey("adsource_placement_id") == false) goto L9;
        r7 = r6.get("adsource_placement_id");
    L9:
        r9 = r7;
        r7 = r1;
        goto L15
    }
}
