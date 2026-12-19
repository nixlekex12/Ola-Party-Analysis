package com.tradplus.crosspro.network.interstitial;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.common.TPDataManager;
import com.tradplus.ads.base.common.TPError;
import com.tradplus.ads.base.event.TPPushCenter;
import com.tradplus.ads.base.network.response.CPAdResponse;
import com.tradplus.ads.common.util.DeviceUtils;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.ads.network.CPErrorUtil;
import com.tradplus.ads.pushcenter.event.EventSendMessageUtil;
import com.tradplus.ads.pushcenter.event.request.EventLoadEndRequest;
import com.tradplus.ads.pushcenter.event.request.EventReadyRequest;
import com.tradplus.ads.pushcenter.event.utils.EventPushMessageUtils;
import com.tradplus.ads.pushcenter.utils.RequestUtils;
import com.tradplus.crosspro.manager.CPAdConfigController;
import com.tradplus.crosspro.manager.CPAdManager;
import com.tradplus.crosspro.manager.CPAdMessager;
import com.tradplus.crosspro.manager.resource.CPLoader;
import com.tradplus.crosspro.manager.resource.CPResourceStatus;
import com.tradplus.crosspro.network.base.CPBaseAd;
import com.tradplus.crosspro.network.base.CPError;
import com.tradplus.crosspro.network.base.CPErrorCode;
import com.tradplus.crosspro.network.rewardvideo.CPRewardVideoAdListener;
import com.tradplus.crosspro.ui.CPAdActivity;
import com.tradplus.crosspro.ui.HalfScreenDialog;

/* JADX INFO: loaded from: classes4.dex */
public class CPInterstitialAd extends CPBaseAd {
    private CPRewardVideoAdListener cpRewardVideoAdListener;
    private int direction;
    private int full_screen;
    private String mAdId;

    class a implements CPAdConfigController.OnConfigListener {
        final /* synthetic */ CPInterstitialAd a;

        /* JADX INFO: renamed from: com.tradplus.crosspro.network.interstitial.CPInterstitialAd$a$a, reason: collision with other inner class name */
        class C0661a implements CPLoader.CPLoaderListener {
            final /* synthetic */ a a;

            C0661a(a r1) {
                this.a = r1;
            }

            @Override // com.tradplus.crosspro.manager.resource.CPLoader.CPLoaderListener
            public void onFailed(CPError r2) {
                if (CPInterstitialAd.access$600(this.a.a) == null) goto L6;
                CPInterstitialAd.access$600(this.a.a).onInterstitialFailed(CPErrorUtil.getTradPlusErrorCode(r2));
                return;
            }

            @Override // com.tradplus.crosspro.manager.resource.CPLoader.CPLoaderListener
            public void onSuccess() {
                if (CPInterstitialAd.access$600(this.a.a) == null) goto L6;
                CPInterstitialAd.access$600(this.a.a).onInterstitialLoaded();
                return;
            }
        }

        a(CPInterstitialAd r1) {
            this.a = r1;
        }

        @Override // com.tradplus.crosspro.manager.CPAdConfigController.OnConfigListener
        public void onError(int r7, String r8) {
            if (CPInterstitialAd.access$600(this.a) == null) goto L6;
            EventSendMessageUtil.getInstance().sendOpenAPIStart(this.a.getContext(), "", CPInterstitialAd.access$800(this.a), "");
            EventSendMessageUtil.getInstance().sendLoadAdNetworkStart(this.a.getContext(), CPInterstitialAd.access$900(this.a), CPInterstitialAd.access$1000(this.a));
            EventLoadEndRequest r0 = new EventLoadEndRequest(this.a.getContext(), EventPushMessageUtils.EventPushStats.EV_LOAD_AD_END.getValue());
            r0.setCampaign_id(CPInterstitialAd.access$1100(this.a));
            r0.setAsu_id(CPInterstitialAd.access$1200(this.a));
            r0.setError_code(TPError.parseErrorCode(r7));
            r0.setLoad_time(RequestUtils.getInstance().countRuntime(r0.getCreateTime()) + "");
            TPPushCenter.getInstance().saveCrossEvent(r0);
            CPInterstitialAd.access$600(this.a).onInterstitialFailed(CPErrorUtil.getErrorCode(r7, r8));
            return;
        }

        @Override // com.tradplus.crosspro.manager.CPAdConfigController.OnConfigListener
        public void onSuccess(String r4) {
            CPInterstitialAd r5 = this.a;
            CPInterstitialAd.access$002(r5, CPAdManager.getInstance(r5.getContext()).getCpAdConfig(CPInterstitialAd.access$100(this.a)).getAd_id());
            TPDataManager.getInstance().putIds(CPInterstitialAd.access$200(this.a));
            EventSendMessageUtil.getInstance().sendLoadAdNetworkStart(this.a.getContext(), CPInterstitialAd.access$300(this.a), CPInterstitialAd.access$400(this.a));
            CPAdManager.getInstance(this.a.getContext()).load(CPInterstitialAd.access$500(this.a), new C0661a(this), CPInterstitialAd.access$700(this.a));
        }
    }

    public CPInterstitialAd(Context r1, String r2, String r3, String r4, int r5) {
        super(r1, r2, r3, r4);
        this.full_screen = r5;
    }

    static /* synthetic */ String access$002(CPInterstitialAd r0, String r1) {
        r0.mAdId = r1;
        return r1;
    }

    static /* synthetic */ String access$100(CPInterstitialAd r0) {
        return r0.campaignId;
    }

    static /* synthetic */ String access$1000(CPInterstitialAd r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ String access$1100(CPInterstitialAd r0) {
        return r0.campaignId;
    }

    static /* synthetic */ String access$1200(CPInterstitialAd r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ String access$200(CPInterstitialAd r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ String access$300(CPInterstitialAd r0) {
        return r0.campaignId;
    }

    static /* synthetic */ String access$400(CPInterstitialAd r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ String access$500(CPInterstitialAd r0) {
        return r0.campaignId;
    }

    static /* synthetic */ CPRewardVideoAdListener access$600(CPInterstitialAd r0) {
        return r0.cpRewardVideoAdListener;
    }

    static /* synthetic */ String access$700(CPInterstitialAd r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ String access$800(CPInterstitialAd r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ String access$900(CPInterstitialAd r0) {
        return r0.campaignId;
    }

    public CPRewardVideoAdListener getCpRewardVideoAdListener() {
        return this.cpRewardVideoAdListener;
    }

    public int getDirection() {
        return this.direction;
    }

    public long getExpreTime() {
        CPAdResponse r0 = CPAdManager.getInstance(getContext()).getCpAdConfig(this.campaignId);
        if (r0 != null) goto L5;
        return 10800000;
    L5:
        if (r0.getAd_expire_time() > 0) goto L7;
        return 10800000;
    L7:
        return r0.getAd_expire_time() * 1000;
    }

    @Override // com.tradplus.crosspro.network.base.ICPAd
    public boolean isReady() {
        EventReadyRequest r0 = new EventReadyRequest(getContext(), EventPushMessageUtils.EventPushStats.EV_ISREADY.getValue());
        if (this.mContext != null) goto L22;
        r0.setIs_ad_ready("1");
        r0.setAsu_id(this.adSourceId);
        r0.setCampaign_id(this.campaignId);
        r0.setAd_id(this.mAdId);
        TPPushCenter.getInstance().saveCrossEvent(r0);
        return false;
    L22:
    L19:
        e = move-exception;
        e.printStackTrace();
        r0.setIs_ad_ready("1");
        r0.setAsu_id(this.adSourceId);
        r0.setCampaign_id(this.campaignId);
        r0.setAd_id(this.mAdId);
        TPPushCenter.getInstance().saveCrossEvent(r0);
    L21:
        return false;
    L7:
        if (checkIsReadyParams() == false) goto L21;
        CPAdResponse r1 = CPAdManager.getInstance(this.mContext).getCpAdConfig(this.campaignId);     // Catch: Exception -> L19
        boolean r4 = CPResourceStatus.isEndCardExist(r1);     // Catch: Exception -> L19
        boolean r2 = CPResourceStatus.isVideoExist(r1);     // Catch: Exception -> L19
        if (r4 == true) goto L11;
        String r5 = "21";
    L14:
        r0.setIs_ad_ready(r5);     // Catch: Exception -> L19
        r0.setAsu_id(this.adSourceId);     // Catch: Exception -> L19
        r0.setCampaign_id(this.campaignId);     // Catch: Exception -> L19
        r0.setAd_id(this.mAdId);     // Catch: Exception -> L19
        TPPushCenter.getInstance().saveCrossEvent(r0);     // Catch: Exception -> L19
        if (r4 == false) goto L24;
        if (r2 == false) goto L25;
        return true;
    L25:
        return false;
    L24:
        return false;
    L11:
        if (r2 == true) goto L13;
        r5 = "20";
        goto L14
    L13:
        r5 = "1";
        goto L14
    }

    @Override // com.tradplus.crosspro.network.base.ICPAd
    public void load() {
        LogUtil.ownShow("OpenAPIStart...");
        CPAdConfigController r1 = new CPAdConfigController();
        r1.setOnConfigListener(new a(this));
        r1.loadConfig(getContext(), this.campaignId, this.adUnitId, this.adSourceId, "2", 0, this.direction);
    }

    public void setCpRewardVideoAdListener(CPRewardVideoAdListener r1) {
        this.cpRewardVideoAdListener = r1;
    }

    public void setDirection(int r1) {
        this.direction = r1;
    }

    @Override // com.tradplus.crosspro.network.base.ICPAd
    public void show() {
        EventSendMessageUtil.getInstance().sendShowAdStart(getContext(), this.campaignId, this.mAdId, this.adSourceId);
        CPAdResponse r3 = CPAdManager.getInstance(getContext()).getCpAdConfig(this.campaignId);     // Catch: Exception -> L29
        if (this.mContext == null) goto L25;
        if (r3 == null) goto L25;
        long r5 = System.currentTimeMillis();     // Catch: Exception -> L29
        CPAdMessager.getInstance().setListener(r3.getKey() + r5, new AnonymousClass2(this));     // Catch: Exception -> L29
        boolean r0 = DeviceUtils.isScreenLandscapeOrientation(getContext());     // Catch: Exception -> L29
        int r4 = 2;
        if (this.full_screen == 1) goto L20;
        DisplayMetrics r2 = GlobalTradPlus.getInstance().getContext().getResources().getDisplayMetrics();     // Catch: Exception -> L29
        Activity r8 = GlobalTradPlus.getInstance().getActivity();     // Catch: Exception -> L29
        if (r8 == null) goto L17;
        HalfScreenDialog r1 = new HalfScreenDialog(r8);     // Catch: Exception -> L29
        if (r0 == true) goto L16;
        r4 = 1;
    L16:
        r1.start(r3, r4, r5, this.adSourceId, true, r2.widthPixels, r2.heightPixels, this.direction);     // Catch: Exception -> L29
        r1.setCanceledOnTouchOutside(false);     // Catch: Exception -> L29
        r1.show();     // Catch: Exception -> L29
        return;
    L17:
        CPRewardVideoAdListener r6 = this.cpRewardVideoAdListener;     // Catch: Exception -> L29
        if (r6 == null) goto L37;
        r6.onVideoShowFailed(new CPError("100", "context = null!"));     // Catch: Exception -> L29
        return;
    L37:
        return;
    L20:
        Context r7 = getContext();     // Catch: Exception -> L29
        if (r0 == true) goto L24;
        r4 = 1;
    L24:
        CPAdActivity.start(r7, r3, r4, r5, this.adSourceId, 1, true, this.direction);     // Catch: Exception -> L29
        return;
    L25:
        CPRewardVideoAdListener r9 = this.cpRewardVideoAdListener;     // Catch: Exception -> L29
        if (r9 == null) goto L35;
        r9.onVideoShowFailed(CPErrorCode.get("301", "context = null!"));     // Catch: Exception -> L29
        EventSendMessageUtil.getInstance().sendShowEndAd(getContext(), this.campaignId, this.mAdId, "14", this.adSourceId);     // Catch: Exception -> L29
        return;
    L35:
        return;
    L29:
        e = move-exception;
        e.printStackTrace();
        CPRewardVideoAdListener r10 = this.cpRewardVideoAdListener;
        if (r10 == null) goto L40;
        r10.onVideoShowFailed(CPErrorCode.get("-9999", e.getMessage()));
        EventSendMessageUtil.getInstance().sendShowEndAd(getContext(), this.campaignId, this.mAdId, "2", this.adSourceId);
        return;
    }
}
