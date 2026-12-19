package com.tradplus.crosspro.network.rewardvideo;

import android.content.Context;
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
import com.tradplus.crosspro.ui.CPAdActivity;

/* JADX INFO: loaded from: classes4.dex */
public class CPRewardVideoAd extends CPBaseAd {
    private CPRewardVideoAdListener cpRewardVideoAdListener;
    private int direction;
    private String mAdId;

    class a implements CPAdConfigController.OnConfigListener {
        final /* synthetic */ CPRewardVideoAd a;

        /* JADX INFO: renamed from: com.tradplus.crosspro.network.rewardvideo.CPRewardVideoAd$a$a, reason: collision with other inner class name */
        class C0663a implements CPLoader.CPLoaderListener {
            final /* synthetic */ a a;

            C0663a(a r1) {
                this.a = r1;
            }

            @Override // com.tradplus.crosspro.manager.resource.CPLoader.CPLoaderListener
            public void onFailed(CPError r2) {
                if (CPRewardVideoAd.access$600(this.a.a) == null) goto L6;
                CPRewardVideoAd.access$600(this.a.a).onInterstitialFailed(CPErrorUtil.getTradPlusErrorCode(r2));
                return;
            }

            @Override // com.tradplus.crosspro.manager.resource.CPLoader.CPLoaderListener
            public void onSuccess() {
                if (CPRewardVideoAd.access$600(this.a.a) == null) goto L6;
                CPRewardVideoAd.access$600(this.a.a).onInterstitialLoaded();
                return;
            }
        }

        a(CPRewardVideoAd r1) {
            this.a = r1;
        }

        @Override // com.tradplus.crosspro.manager.CPAdConfigController.OnConfigListener
        public void onError(int r7, String r8) {
            if (CPRewardVideoAd.access$600(this.a) == null) goto L6;
            EventSendMessageUtil.getInstance().sendOpenAPIStart(this.a.getContext(), "", CPRewardVideoAd.access$800(this.a), "");
            EventSendMessageUtil.getInstance().sendLoadAdNetworkStart(this.a.getContext(), CPRewardVideoAd.access$900(this.a), CPRewardVideoAd.access$1000(this.a));
            EventLoadEndRequest r0 = new EventLoadEndRequest(this.a.getContext(), EventPushMessageUtils.EventPushStats.EV_LOAD_AD_END.getValue());
            r0.setCampaign_id(CPRewardVideoAd.access$1100(this.a));
            r0.setAsu_id(CPRewardVideoAd.access$1200(this.a));
            r0.setError_code(TPError.parseErrorCode(r7));
            r0.setLoad_time(RequestUtils.getInstance().countRuntime(r0.getCreateTime()) + "");
            TPPushCenter.getInstance().saveCrossEvent(r0);
            CPRewardVideoAd.access$600(this.a).onInterstitialFailed(CPErrorUtil.getErrorCode(r7, r8));
            return;
        }

        @Override // com.tradplus.crosspro.manager.CPAdConfigController.OnConfigListener
        public void onSuccess(String r4) {
            CPRewardVideoAd r5 = this.a;
            CPRewardVideoAd.access$002(r5, CPAdManager.getInstance(r5.getContext()).getCpAdConfig(CPRewardVideoAd.access$100(this.a)).getAd_id());
            TPDataManager.getInstance().putIds(CPRewardVideoAd.access$200(this.a));
            EventSendMessageUtil.getInstance().sendLoadAdNetworkStart(this.a.getContext(), CPRewardVideoAd.access$300(this.a), CPRewardVideoAd.access$400(this.a));
            CPAdManager.getInstance(this.a.getContext()).load(CPRewardVideoAd.access$500(this.a), new C0663a(this), CPRewardVideoAd.access$700(this.a));
        }
    }

    public CPRewardVideoAd(Context r1, String r2, String r3, String r4) {
        super(r1, r2, r3, r4);
    }

    static /* synthetic */ String access$002(CPRewardVideoAd r0, String r1) {
        r0.mAdId = r1;
        return r1;
    }

    static /* synthetic */ String access$100(CPRewardVideoAd r0) {
        return r0.campaignId;
    }

    static /* synthetic */ String access$1000(CPRewardVideoAd r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ String access$1100(CPRewardVideoAd r0) {
        return r0.campaignId;
    }

    static /* synthetic */ String access$1200(CPRewardVideoAd r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ String access$200(CPRewardVideoAd r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ String access$300(CPRewardVideoAd r0) {
        return r0.campaignId;
    }

    static /* synthetic */ String access$400(CPRewardVideoAd r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ String access$500(CPRewardVideoAd r0) {
        return r0.campaignId;
    }

    static /* synthetic */ CPRewardVideoAdListener access$600(CPRewardVideoAd r0) {
        return r0.cpRewardVideoAdListener;
    }

    static /* synthetic */ String access$700(CPRewardVideoAd r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ String access$800(CPRewardVideoAd r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ String access$900(CPRewardVideoAd r0) {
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
        r1.loadConfig(getContext(), this.campaignId, this.adUnitId, this.adSourceId, "5", 0);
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
        CPAdResponse r3 = CPAdManager.getInstance(getContext()).getCpAdConfig(this.campaignId);     // Catch: Exception -> L16
        if (this.mContext == null) goto L12;
        if (r3 == null) goto L12;
        long r5 = System.currentTimeMillis();     // Catch: Exception -> L16
        CPAdMessager.getInstance().setListener(r3.getKey() + r5, new AnonymousClass2(this));     // Catch: Exception -> L16
        boolean r0 = DeviceUtils.isScreenLandscapeOrientation(getContext());     // Catch: Exception -> L16
        Context r2 = getContext();     // Catch: Exception -> L16
        if (r0 == false) goto L10;
        int r4 = 2;
    L11:
        CPAdActivity.start(r2, r3, r4, r5, this.adSourceId, 1, false, this.direction);     // Catch: Exception -> L16
        return;
    L10:
        r4 = 1;
    L12:
        CPRewardVideoAdListener r1 = this.cpRewardVideoAdListener;     // Catch: Exception -> L16
        if (r1 == null) goto L22;
        r1.onVideoShowFailed(CPErrorCode.get("301", "context = null!"));     // Catch: Exception -> L16
        EventSendMessageUtil.getInstance().sendShowEndAd(getContext(), this.campaignId, this.mAdId, "14", this.adSourceId);     // Catch: Exception -> L16
        return;
    L22:
        return;
    L16:
        e = move-exception;
        e.printStackTrace();
        CPRewardVideoAdListener r6 = this.cpRewardVideoAdListener;
        if (r6 == null) goto L24;
        r6.onVideoShowFailed(CPErrorCode.get("-9999", e.getMessage()));
        EventSendMessageUtil.getInstance().sendShowEndAd(getContext(), this.campaignId, this.mAdId, "2", this.adSourceId);
        return;
    }
}
