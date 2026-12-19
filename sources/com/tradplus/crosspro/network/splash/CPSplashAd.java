package com.tradplus.crosspro.network.splash;

import android.content.Context;
import android.view.View;
import com.tradplus.ads.base.common.TPDataManager;
import com.tradplus.ads.base.common.TPError;
import com.tradplus.ads.base.event.TPPushCenter;
import com.tradplus.ads.base.network.response.CPAdResponse;
import com.tradplus.ads.network.CPErrorUtil;
import com.tradplus.ads.pushcenter.event.EventSendMessageUtil;
import com.tradplus.ads.pushcenter.event.request.EventLoadEndRequest;
import com.tradplus.ads.pushcenter.event.utils.EventPushMessageUtils;
import com.tradplus.ads.pushcenter.utils.RequestUtils;
import com.tradplus.crosspro.manager.CPAdConfigController;
import com.tradplus.crosspro.manager.CPAdManager;
import com.tradplus.crosspro.manager.resource.CPLoader;
import com.tradplus.crosspro.network.base.CPBaseAd;
import com.tradplus.crosspro.network.base.CPError;
import com.tradplus.crosspro.ui.EndCardView;
import com.tradplus.crosspro.ui.SplashView;

/* JADX INFO: loaded from: classes4.dex */
public class CPSplashAd extends CPBaseAd {
    private int countdown_time;
    private CPSplashAdListener cpSplashAdListener;
    private int direction;
    private int is_skipable;
    private String mAdId;

    public interface OnSplashShownListener {
        void onShown();
    }

    class a implements CPAdConfigController.OnConfigListener {
        final /* synthetic */ CPSplashAd a;

        /* JADX INFO: renamed from: com.tradplus.crosspro.network.splash.CPSplashAd$a$a, reason: collision with other inner class name */
        class C0664a implements CPLoader.CPLoaderListener {
            final /* synthetic */ a a;

            C0664a(a r1) {
                this.a = r1;
            }

            @Override // com.tradplus.crosspro.manager.resource.CPLoader.CPLoaderListener
            public void onFailed(CPError r2) {
                if (CPSplashAd.access$600(this.a.a) == null) goto L6;
                CPSplashAd.access$600(this.a.a).onInterstitialFailed(CPErrorUtil.getTradPlusErrorCode(r2));
                return;
            }

            @Override // com.tradplus.crosspro.manager.resource.CPLoader.CPLoaderListener
            public void onSuccess() {
                if (CPSplashAd.access$600(this.a.a) == null) goto L6;
                CPSplashAd.access$600(this.a.a).onInterstitialLoaded();
                return;
            }
        }

        a(CPSplashAd r1) {
            this.a = r1;
        }

        @Override // com.tradplus.crosspro.manager.CPAdConfigController.OnConfigListener
        public void onError(int r7, String r8) {
            if (CPSplashAd.access$600(this.a) == null) goto L6;
            EventSendMessageUtil.getInstance().sendOpenAPIStart(this.a.getContext(), "", CPSplashAd.access$800(this.a), "");
            EventSendMessageUtil.getInstance().sendLoadAdNetworkStart(this.a.getContext(), CPSplashAd.access$900(this.a), CPSplashAd.access$1000(this.a));
            EventLoadEndRequest r0 = new EventLoadEndRequest(this.a.getContext(), EventPushMessageUtils.EventPushStats.EV_LOAD_AD_END.getValue());
            r0.setCampaign_id(CPSplashAd.access$1100(this.a));
            r0.setAsu_id(CPSplashAd.access$1200(this.a));
            r0.setError_code(TPError.parseErrorCode(r7));
            r0.setError_message(r8);
            r0.setLoad_time(RequestUtils.getInstance().countRuntime(r0.getCreateTime()) + "");
            TPPushCenter.getInstance().saveCrossEvent(r0);
            CPSplashAd.access$600(this.a).onInterstitialFailed(CPErrorUtil.getErrorCode(r7, r8));
            return;
        }

        @Override // com.tradplus.crosspro.manager.CPAdConfigController.OnConfigListener
        public void onSuccess(String r4) {
            CPSplashAd r5 = this.a;
            CPSplashAd.access$002(r5, CPAdManager.getInstance(r5.getContext()).getCpAdConfig(CPSplashAd.access$100(this.a)).getAd_id());
            TPDataManager.getInstance().putIds(CPSplashAd.access$200(this.a));
            EventSendMessageUtil.getInstance().sendLoadAdNetworkStart(this.a.getContext(), CPSplashAd.access$300(this.a), CPSplashAd.access$400(this.a));
            CPAdManager.getInstance(this.a.getContext()).load(CPSplashAd.access$500(this.a), new C0664a(this), CPSplashAd.access$700(this.a));
        }
    }

    class b implements EndCardView.OnEndCardListener {
        final /* synthetic */ CPSplashAd a;

        b(CPSplashAd r1) {
            this.a = r1;
        }

        @Override // com.tradplus.crosspro.ui.EndCardView.OnEndCardListener
        public void onClickEndCard() {
            if (CPSplashAd.access$600(this.a) == null) goto L6;
            CPSplashAd.access$600(this.a).onInterstitialClicked();
            return;
        }

        @Override // com.tradplus.crosspro.ui.EndCardView.OnEndCardListener
        public void onCloseEndCard() {
            if (CPSplashAd.access$600(this.a) == null) goto L6;
            CPSplashAd.access$600(this.a).onInterstitialDismissed();
            return;
        }
    }

    public CPSplashAd(Context r1, String r2, String r3, String r4, int r5, int r6, int r7) {
        super(r1, r2, r3, r4);
        this.countdown_time = r5;
        this.is_skipable = r6;
        this.direction = r7;
    }

    static /* synthetic */ String access$002(CPSplashAd r0, String r1) {
        r0.mAdId = r1;
        return r1;
    }

    static /* synthetic */ String access$100(CPSplashAd r0) {
        return r0.campaignId;
    }

    static /* synthetic */ String access$1000(CPSplashAd r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ String access$1100(CPSplashAd r0) {
        return r0.campaignId;
    }

    static /* synthetic */ String access$1200(CPSplashAd r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ String access$200(CPSplashAd r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ String access$300(CPSplashAd r0) {
        return r0.campaignId;
    }

    static /* synthetic */ String access$400(CPSplashAd r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ String access$500(CPSplashAd r0) {
        return r0.campaignId;
    }

    static /* synthetic */ CPSplashAdListener access$600(CPSplashAd r0) {
        return r0.cpSplashAdListener;
    }

    static /* synthetic */ String access$700(CPSplashAd r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ String access$800(CPSplashAd r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ String access$900(CPSplashAd r0) {
        return r0.campaignId;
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

    public View getSplashView(OnSplashShownListener r11) {
        SplashView r9 = new SplashView(this.mContext);
        r9.initView(this.mContext, this.campaignId, this.countdown_time, this.is_skipable, this.direction, this.adSourceId, new b(this), r11);
        return r9;
    }

    @Override // com.tradplus.crosspro.network.base.ICPAd
    public boolean isReady() {
        return true;
    }

    @Override // com.tradplus.crosspro.network.base.ICPAd
    public void load() {
        CPAdConfigController r0 = new CPAdConfigController();
        r0.setOnConfigListener(new a(this));
        r0.loadConfig(getContext(), this.campaignId, this.adUnitId, this.adSourceId, "3", this.direction, -1);
    }

    public void setCpSplashAdListener(CPSplashAdListener r1) {
        this.cpSplashAdListener = r1;
    }

    @Override // com.tradplus.crosspro.network.base.ICPAd
    public void show() {
    }
}
