package com.tradplus.ads.inmobix;

import android.content.Context;
import android.text.TextUtils;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.listeners.BannerAdEventListener;
import com.inmobi.sdk.InMobiSdk;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.adapter.TPLoadAdapterListener;
import com.tradplus.ads.base.adapter.banner.TPBannerAdImpl;
import com.tradplus.ads.base.adapter.banner.TPBannerAdapter;
import com.tradplus.ads.base.common.TPError;
import com.tradplus.ads.base.common.TPTaskManager;
import com.tradplus.ads.common.util.Views;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class InmobiBanner extends TPBannerAdapter {
    private InMobiBanner bannerAd;
    private BannerAdEventListener bannerAdEventListener;
    private boolean isC2SBidding;
    private String mName;
    private String mPlacementId;
    private String payload;
    private TPBannerAdImpl tpBannerAd;

    public InmobiBanner() {
        this.bannerAdEventListener = new AnonymousClass2(this);
    }

    static /* synthetic */ InMobiBanner access$000(InmobiBanner r0) {
        return r0.bannerAd;
    }

    static /* synthetic */ InMobiBanner access$002(InmobiBanner r0, InMobiBanner r1) {
        r0.bannerAd = r1;
        return r1;
    }

    static /* synthetic */ void access$100(InmobiBanner r0) {
        r0.requestInmobiBiddingBanner();
    }

    static /* synthetic */ void access$200(InmobiBanner r0, Context r1) {
        r0.requestInMobiBanner(r1);
    }

    static /* synthetic */ TPBannerAdImpl access$300(InmobiBanner r0) {
        return r0.tpBannerAd;
    }

    static /* synthetic */ TPBannerAdImpl access$302(InmobiBanner r0, TPBannerAdImpl r1) {
        r0.tpBannerAd = r1;
        return r1;
    }

    static /* synthetic */ boolean access$400(InmobiBanner r0) {
        return r0.isC2SBidding;
    }

    static /* synthetic */ boolean access$402(InmobiBanner r0, boolean r1) {
        r0.isC2SBidding = r1;
        return r1;
    }

    static /* synthetic */ int access$500(InmobiBanner r0) {
        return r0.mAdWidth;
    }

    static /* synthetic */ int access$600(InmobiBanner r0) {
        return r0.mAdHeight;
    }

    static /* synthetic */ int access$700(InmobiBanner r0) {
        return r0.mAdWidth;
    }

    static /* synthetic */ int access$800(InmobiBanner r0) {
        return r0.mAdHeight;
    }

    private void requestInMobiBanner(Context r4) {
        InMobiBanner r2 = new InMobiBanner(r4, Long.parseLong(this.mPlacementId));
        this.bannerAd = r2;
        r2.setEnableAutoRefresh(false);
        this.bannerAd.setAnimationType(InMobiBanner.AnimationType.ANIMATION_OFF);
        this.bannerAd.setListener(this.bannerAdEventListener);
        this.bannerAd.setBannerSize(this.mAdWidth, this.mAdHeight);
        Map<String, String> r5 = InmobiInitManager.getInstance().getParameters();
        if (r5 == null) goto L7;
        this.bannerAd.setExtras(r5);
    L7:
        if (TextUtils.isEmpty(this.payload) == false) goto L9;
        this.bannerAd.load();
        return;
    L9:
        this.bannerAd.load(this.payload.getBytes());
        return;
    L11:
        TPLoadAdapterListener r6 = this.mLoadAdapterListener;
        if (r6 == null) goto L18;
        r6.loadAdapterLoadFailed(new TPError("Unspecified error."));
        return;
    }

    private void requestInmobiBiddingBanner() {
        this.bannerAd.setListener(this.bannerAdEventListener);
        Map<String, String> r0 = InmobiInitManager.getInstance().getParameters();
        if (r0 == null) goto L5;
        this.bannerAd.setExtras(r0);
    L5:
        this.bannerAd.getPreloadManager().load();
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void clean() {
        InMobiBanner r0 = this.bannerAd;
        if (r0 == null) goto L6;
        Views.removeFromParent(r0);
        this.bannerAd.destroy();
        this.bannerAd = null;
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void getBiddingToken(Context r3, Map<String, String> r4, Map<String, Object> r5, final TPBaseAdapter.OnS2STokenListener r6) {
        InmobiInitManager.getInstance().setInitState("2");
        InmobiInitManager.getInstance().initSDK(r3, r5, r4, new AnonymousClass5(this, r6));
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void getC2SBidding(final Context r9, final Map<String, Object> r10, final Map<String, String> r11, final TPBaseAdapter.OnC2STokenListener r12) {
        InmobiInitManager.getInstance().initSDK(r9, r10, r11, new AnonymousClass3(this, r9, r10, r11, r12));
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkName() {
        if (TextUtils.isEmpty(this.mName) == false) goto L6;
        return "InMobi";
    L6:
        return this.mName;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkVersion() {
        return InMobiSdk.getVersion();
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void loadCustomAd(final Context r3, Map<String, Object> r4, Map<String, String> r5) {
        if (this.mLoadAdapterListener != null) goto L5;
        return;
    L5:
        if (r5 != null) goto L7;
    L13:
        this.mLoadAdapterListener.loadAdapterLoadFailed(new TPError("Native Network or Custom Event adapter was configured incorrectly."));
        return;
    L7:
        if (r5.size() <= 0) goto L13;
        this.mPlacementId = r5.get("placementId");
        this.payload = r5.get("Bidding-Payload");
        setAdHeightAndWidthByService(this.mPlacementId, r5);
        if (r5.containsKey("name") == false) goto L11;
        this.mName = r5.get("name");
    L11:
        setDefaultAdSize(320, 50);
        InmobiInitManager.getInstance().initSDK(r3, r4, r5, new AnonymousClass1(this, r3));
    }

    public void requestBid(final Context r7, Map<String, Object> r8, Map<String, String> r9, final TPBaseAdapter.OnC2STokenListener r10) {
        if (r9 != null) goto L4;
    L6:
        setDefaultAdSize(320, 50);
        final long r3 = Long.parseLong(this.mPlacementId);     // Catch: Throwable -> L10
        TPTaskManager.getInstance().getThreadHandler().post(new AnonymousClass4(this, r7, r3, r10));
        return;
    L10:
        th = move-exception;
        r10.onC2SBiddingFailed("", th.getMessage());
        return;
    L4:
        if (r9.size() <= 0) goto L6;
        String r11 = r9.get("placementId");
        this.mPlacementId = r11;
        setAdHeightAndWidthByService(r11, r9);
        goto L6
    }
}
