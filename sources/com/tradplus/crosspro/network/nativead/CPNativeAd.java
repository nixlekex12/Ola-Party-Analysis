package com.tradplus.crosspro.network.nativead;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import com.tradplus.ads.base.TradPlus;
import com.tradplus.ads.base.common.TPDataManager;
import com.tradplus.ads.base.common.TPError;
import com.tradplus.ads.base.event.TPPushCenter;
import com.tradplus.ads.base.network.response.CPAdResponse;
import com.tradplus.ads.common.TaskUtils;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.ads.network.CPErrorUtil;
import com.tradplus.ads.pushcenter.event.EventSendMessageUtil;
import com.tradplus.ads.pushcenter.event.request.EventLoadEndRequest;
import com.tradplus.ads.pushcenter.event.request.EventShowEndRequest;
import com.tradplus.ads.pushcenter.event.utils.EventPushMessageUtils;
import com.tradplus.ads.pushcenter.utils.RequestUtils;
import com.tradplus.crosspro.manager.CPAdConfigController;
import com.tradplus.crosspro.manager.CPAdManager;
import com.tradplus.crosspro.manager.CPClickController;
import com.tradplus.crosspro.manager.resource.CPLoader;
import com.tradplus.crosspro.network.base.CPBaseAd;
import com.tradplus.crosspro.network.base.CPError;
import com.tradplus.crosspro.ui.PlayerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class CPNativeAd extends CPBaseAd {
    private CPAdResponse cpAdResponse;
    private CPNativeAdListener cpNativeAdListener;
    private boolean isNative;
    private String mAdId;
    private boolean mIsShowing;
    protected NativeAd mNativeAd;
    View.OnClickListener onClickListener;
    private boolean videoMute;

    class a implements CPAdConfigController.OnConfigListener {
        final /* synthetic */ CPNativeAd a;

        /* JADX INFO: renamed from: com.tradplus.crosspro.network.nativead.CPNativeAd$a$a, reason: collision with other inner class name */
        class C0662a implements CPLoader.CPLoaderListener {
            final /* synthetic */ NativeAd a;
            final /* synthetic */ a b;

            C0662a(a r1, NativeAd r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.tradplus.crosspro.manager.resource.CPLoader.CPLoaderListener
            public void onFailed(CPError r2) {
                if (CPNativeAd.access$900(this.b.a) == null) goto L6;
                CPNativeAd.access$900(this.b.a).onAdLoadFailed(CPErrorUtil.getTradPlusErrorCode(r2));
                return;
            }

            @Override // com.tradplus.crosspro.manager.resource.CPLoader.CPLoaderListener
            public void onSuccess() {
                if (CPNativeAd.access$900(this.b.a) == null) goto L6;
                CPNativeAd.access$900(this.b.a).onAdLoaded(this.a);
                return;
            }
        }

        a(CPNativeAd r1) {
            this.a = r1;
        }

        @Override // com.tradplus.crosspro.manager.CPAdConfigController.OnConfigListener
        public void onError(int r7, String r8) {
            if (CPNativeAd.access$900(this.a) == null) goto L6;
            EventSendMessageUtil.getInstance().sendOpenAPIStart(this.a.getContext(), "", CPNativeAd.access$1200(this.a), "");
            EventSendMessageUtil.getInstance().sendLoadAdNetworkStart(this.a.getContext(), CPNativeAd.access$1300(this.a), CPNativeAd.access$1400(this.a));
            EventLoadEndRequest r0 = new EventLoadEndRequest(this.a.getContext(), EventPushMessageUtils.EventPushStats.EV_LOAD_AD_END.getValue());
            r0.setCampaign_id(CPNativeAd.access$1500(this.a));
            r0.setAsu_id(CPNativeAd.access$1600(this.a));
            r0.setError_code(TPError.parseErrorCode(r7));
            r0.setLoad_time(RequestUtils.getInstance().countRuntime(r0.getCreateTime()) + "");
            TPPushCenter.getInstance().saveCrossEvent(r0);
            CPNativeAd.access$900(this.a).onAdLoadFailed(CPErrorUtil.getErrorCode(r7, r8));
            return;
        }

        @Override // com.tradplus.crosspro.manager.CPAdConfigController.OnConfigListener
        public void onSuccess(String r5) {
            CPNativeAd r6 = this.a;
            CPNativeAd.access$002(r6, CPAdManager.getInstance(r6.getContext()).getCpAdConfig(CPNativeAd.access$100(this.a)));
            CPNativeAd r7 = this.a;
            CPNativeAd.access$202(r7, CPNativeAd.access$000(r7).getAd_id());
            TPDataManager.getInstance().putIds(CPNativeAd.access$300(this.a));
            EventSendMessageUtil.getInstance().sendLoadAdNetworkStart(this.a.getContext(), CPNativeAd.access$400(this.a), CPNativeAd.access$500(this.a));
            CPNativeAd r8 = this.a;
            NativeAd r9 = CPNativeAd.access$600(r8, CPNativeAd.access$000(r8));
            if (r9 != null) goto L8;
            EventLoadEndRequest r10 = new EventLoadEndRequest(this.a.getContext(), EventPushMessageUtils.EventPushStats.EV_LOAD_AD_END.getValue());
            r10.setCampaign_id(CPNativeAd.access$700(this.a));
            r10.setAsu_id(CPNativeAd.access$800(this.a));
            r10.setError_code("必传素材为空");
            r10.setLoad_time(RequestUtils.getInstance().countRuntime(r10.getCreateTime()) + "");
            TPPushCenter.getInstance().saveCrossEvent(r10);
            if (CPNativeAd.access$900(this.a) == null) goto L10;
            CPNativeAd.access$900(this.a).onAdLoadFailed(new TPError("必传素材为空"));
            return;
        L10:
            return;
        L8:
            CPAdManager.getInstance(this.a.getContext()).load(CPNativeAd.access$1000(this.a), new C0662a(this, r9), CPNativeAd.access$1100(this.a));
        }
    }

    class b implements PlayerView.OnPlayerListener {
        final /* synthetic */ CPAdResponse a;
        final /* synthetic */ CPNativeAd b;

        b(CPNativeAd r1, CPAdResponse r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.tradplus.crosspro.ui.PlayerView.OnPlayerListener
        public void onVideoClick() {
            if (this.a == null) goto L6;
            this.b.adClicked();
            return;
        }

        @Override // com.tradplus.crosspro.ui.PlayerView.OnPlayerListener
        public void onVideoCloseClick() {
        }

        @Override // com.tradplus.crosspro.ui.PlayerView.OnPlayerListener
        public void onVideoPlayCompletion() {
        }

        @Override // com.tradplus.crosspro.ui.PlayerView.OnPlayerListener
        public void onVideoPlayEnd() {
        }

        @Override // com.tradplus.crosspro.ui.PlayerView.OnPlayerListener
        public void onVideoPlayProgress(int r5) {
            if (r5 != 25) goto L5;
            LogUtil.ownShow("onVideoProgress25.......");
            EventSendMessageUtil.getInstance().sendAdVideoProgress25(this.b.getContext(), CPNativeAd.access$2100(this.b), CPNativeAd.access$200(this.b), CPNativeAd.access$2200(this.b));
            return;
        L5:
            if (r5 != 50) goto L7;
            LogUtil.ownShow("onVideoProgress50.......");
            EventSendMessageUtil.getInstance().sendAdVideoProgress50(this.b.getContext(), CPNativeAd.access$2300(this.b), CPNativeAd.access$200(this.b), CPNativeAd.access$2400(this.b));
            return;
        L7:
            if (r5 != 75) goto L15;
            LogUtil.ownShow("onVideoProgress75.......");
            EventSendMessageUtil.getInstance().sendAdVideoProgress75(this.b.getContext(), CPNativeAd.access$2500(this.b), CPNativeAd.access$200(this.b), CPNativeAd.access$2600(this.b));
            return;
        }

        @Override // com.tradplus.crosspro.ui.PlayerView.OnPlayerListener
        public void onVideoPlayStart() {
            LogUtil.ownShow("onVideoPlayStart...");
            EventSendMessageUtil.getInstance().sendAdVideoStart(this.b.getContext(), CPNativeAd.access$1700(this.b), CPNativeAd.access$200(this.b), CPNativeAd.access$1800(this.b));
            CPNativeAd.access$1900(this.b);
        }

        @Override // com.tradplus.crosspro.ui.PlayerView.OnPlayerListener
        public void onVideoShowFailed(CPError r4) {
            if (CPNativeAd.access$900(this.b) == null) goto L5;
            CPNativeAd.access$900(this.b).onShowFailed(new TPError(r4.getDesc()));
        L5:
            Log.i("CrossPro", "onVideoShowFailed: errorCode :" + r4.getCode() + ", errorMsg :" + r4.getDesc());
            CPNativeAd.access$2000(this.b, r4);
        }

        @Override // com.tradplus.crosspro.ui.PlayerView.OnPlayerListener
        public void onVideoSkip() {
        }

        @Override // com.tradplus.crosspro.ui.PlayerView.OnPlayerListener
        public void onVideoUpdateProgress(int r1) {
        }
    }

    class c implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ ViewTreeObserver a;
        final /* synthetic */ CPNativeAd b;

        c(CPNativeAd r1, ViewTreeObserver r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (this.a.isAlive() == false) goto L5;
            this.a.removeOnGlobalLayoutListener(this);
        L5:
            Log.i("CrossPro", "mIsShowing = " + CPNativeAd.access$2700(this.b));
            CPNativeAd.access$1900(this.b);
        }
    }

    class d implements View.OnClickListener {
        final /* synthetic */ CPNativeAd a;

        d(CPNativeAd r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.adClicked();     // Catch: Exception -> L4
            return;
        }
    }

    class e implements CPClickController.ClickStatusCallback {
        final /* synthetic */ boolean[] a;
        final /* synthetic */ CPNativeAd b;

        class a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ e b;

            a(e r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                CPAdManager.getInstance(this.b.b.getContext()).startDownloadApp(CPNativeAd.access$3000(this.b.b), CPNativeAd.access$000(this.b.b), this.a, CPNativeAd.access$3100(this.b.b));
            }
        }

        e(CPNativeAd r1, boolean[] r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.tradplus.crosspro.manager.CPClickController.ClickStatusCallback
        public void clickEnd() {
            this.a[0] = false;
        }

        @Override // com.tradplus.crosspro.manager.CPClickController.ClickStatusCallback
        public void clickStart() {
            EventSendMessageUtil.getInstance().sendClickAd(this.b.getContext(), CPNativeAd.access$2800(this.b), CPNativeAd.access$000(this.b).getAd_id(), CPNativeAd.access$2900(this.b));
            this.a[0] = true;
        }

        @Override // com.tradplus.crosspro.manager.CPClickController.ClickStatusCallback
        public void downloadApp(String r2) {
            TaskUtils.runOnUiThread(new a(this, r2));
        }
    }

    public CPNativeAd(Context r1, String r2, String r3, String r4) {
        super(r1, r2, r3, r4);
        this.isNative = true;
        this.videoMute = true;
        this.onClickListener = new d(this);
    }

    static /* synthetic */ CPAdResponse access$000(CPNativeAd r0) {
        return r0.cpAdResponse;
    }

    static /* synthetic */ CPAdResponse access$002(CPNativeAd r0, CPAdResponse r1) {
        r0.cpAdResponse = r1;
        return r1;
    }

    static /* synthetic */ String access$100(CPNativeAd r0) {
        return r0.campaignId;
    }

    static /* synthetic */ String access$1000(CPNativeAd r0) {
        return r0.campaignId;
    }

    static /* synthetic */ String access$1100(CPNativeAd r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ String access$1200(CPNativeAd r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ String access$1300(CPNativeAd r0) {
        return r0.campaignId;
    }

    static /* synthetic */ String access$1400(CPNativeAd r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ String access$1500(CPNativeAd r0) {
        return r0.campaignId;
    }

    static /* synthetic */ String access$1600(CPNativeAd r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ String access$1700(CPNativeAd r0) {
        return r0.campaignId;
    }

    static /* synthetic */ String access$1800(CPNativeAd r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ void access$1900(CPNativeAd r0) {
        r0.notifyShow();
    }

    static /* synthetic */ String access$200(CPNativeAd r0) {
        return r0.mAdId;
    }

    static /* synthetic */ void access$2000(CPNativeAd r0, CPError r1) {
        r0.showFailed(r1);
    }

    static /* synthetic */ String access$202(CPNativeAd r0, String r1) {
        r0.mAdId = r1;
        return r1;
    }

    static /* synthetic */ String access$2100(CPNativeAd r0) {
        return r0.campaignId;
    }

    static /* synthetic */ String access$2200(CPNativeAd r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ String access$2300(CPNativeAd r0) {
        return r0.campaignId;
    }

    static /* synthetic */ String access$2400(CPNativeAd r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ String access$2500(CPNativeAd r0) {
        return r0.campaignId;
    }

    static /* synthetic */ String access$2600(CPNativeAd r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ boolean access$2700(CPNativeAd r0) {
        return r0.mIsShowing;
    }

    static /* synthetic */ String access$2800(CPNativeAd r0) {
        return r0.campaignId;
    }

    static /* synthetic */ String access$2900(CPNativeAd r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ String access$300(CPNativeAd r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ String access$3000(CPNativeAd r0) {
        return r0.campaignId;
    }

    static /* synthetic */ String access$3100(CPNativeAd r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ String access$400(CPNativeAd r0) {
        return r0.campaignId;
    }

    static /* synthetic */ String access$500(CPNativeAd r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ NativeAd access$600(CPNativeAd r0, CPAdResponse r1) {
        return r0.checkCPAdNativeAd(r1);
    }

    static /* synthetic */ String access$700(CPNativeAd r0) {
        return r0.campaignId;
    }

    static /* synthetic */ String access$800(CPNativeAd r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ CPNativeAdListener access$900(CPNativeAd r0) {
        return r0.cpNativeAdListener;
    }

    private NativeAd checkCPAdNativeAd(CPAdResponse r7) {
        this.mNativeAd = new NativeAd();
        String r0 = r7.getButton();
        if (TextUtils.isEmpty(r0) == true) goto L5;
        this.mNativeAd.setButton(r0);
    L5:
        String r1 = r7.getIcon();
        if (TextUtils.isEmpty(r1) == true) goto L8;
        this.mNativeAd.setIcon(r1);
    L8:
        String r2 = r7.getTitle();
        if (TextUtils.isEmpty(r2) == true) goto L11;
        this.mNativeAd.setTitle(r2);
    L11:
        String r3 = r7.getDescription();
        if (TextUtils.isEmpty(r3) == true) goto L14;
        this.mNativeAd.setDescription(r3);
    L14:
        String r4 = r7.getVideo_url();
        if (TextUtils.isEmpty(r4) == true) goto L17;
        this.mNativeAd.setVideo_url(r4);
        setPlayerVideo(r7, this.mNativeAd);
    L17:
        List<CPAdResponse.EndCardBean> r8 = r7.getEnd_card();
        if (r8 == null) goto L23;
        String r9 = r8.get(0).getUrl();
        if (TextUtils.isEmpty(r9) == true) goto L23;
        this.mNativeAd.setEndCard(r9);
    L23:
        if (TextUtils.isEmpty(r0) == false) goto L33;
        if (TextUtils.isEmpty(r1) == false) goto L33;
        if (TextUtils.isEmpty(r2) == false) goto L33;
        if (TextUtils.isEmpty(r3) == false) goto L33;
        return null;
    L33:
        return this.mNativeAd;
    }

    private void notifyShow() {
        if (this.mIsShowing == false) goto L5;
        return;
    L5:
        this.mIsShowing = true;
        if (this.cpAdResponse != null) goto L8;
    L10:
        CPNativeAdListener r0 = this.cpNativeAdListener;
        if (r0 == null) goto L14;
        r0.onAdImpression();
        return;
    L14:
        return;
    L8:
        if (getContext() == null) goto L10;
        sendTrackStart(getContext(), false);
        EventShowEndRequest r1 = new EventShowEndRequest(getContext(), EventPushMessageUtils.EventPushStats.EV_SHOW_PUSH_FAILED.getValue());
        r1.setCampaign_id(this.campaignId);
        r1.setAd_id(this.mAdId);
        r1.setAsu_id(this.adSourceId);
        EventSendMessageUtil.getInstance().pushTrackToServer(getContext(), replanceTrackIds(this.cpAdResponse.getImp_track_url_list()), r1);
        goto L10
    }

    private List<String> replanceTrackIds(List<String> r7) {
        ArrayList r0 = new ArrayList();
        TPDataManager r1 = TPDataManager.getInstance();
        if (r7 == null) goto L8;
        int r2 = 0;
    L6:
        if (r2 >= r7.size()) goto L8;
        String r3 = r7.get(r2).replace("__TP_REQ_ID__", r1.getIds(this.adSourceId).getRequest_id()).replace("__TP_IMP_ID__", r1.getIds(this.adSourceId).getImpression_id()).replace("__TP_CLK_ID__", r1.getIds(this.adSourceId).getClick_id());
        LogUtil.ownShow("cross pro url = " + r3);
        r0.add(r3);
        r2 = r2 + 1;
    L8:
        return r0;
    }

    private void sendTrackStart(Context r11, boolean r12) {
        CPAdResponse r0 = this.cpAdResponse;
        if (r12 == false) goto L5;
        List<String> r1 = r0.getClick_track_url_list();
    L6:
        List<String> r2 = replanceTrackIds(r1);
        if (r2 == null) goto L12;
        int r3 = 0;
    L10:
        if (r3 >= r2.size()) goto L14;
        EventSendMessageUtil.getInstance().sendThirdCheckStart(r11, this.cpAdResponse.getCampaign_id(), this.cpAdResponse.getAd_id(), this.adSourceId, r12, r2.get(r3));
        r3 = r3 + 1;
        goto L10
    L14:
        return;
    L12:
        return;
    L5:
        r1 = r0.getImp_track_url_list();
        goto L6
    }

    private void setPlayerVideo(CPAdResponse r8, NativeAd r9) {
        RelativeLayout r1 = new RelativeLayout(getContext());
        b r2 = new b(this, r8);
        if (TradPlus.invoker().getChinaHandler() == null) goto L5;
        boolean r3 = true;
    L6:
        r9.setPlayerView(new PlayerView(r1, r2, r3, false, this.isNative));
        return;
    L5:
        r3 = false;
        goto L6
    }

    private void showFailed(CPError r8) {
        if (r8.getCode().equals("401") == false) goto L7;
        EventSendMessageUtil r1 = EventSendMessageUtil.getInstance();
        Context r2 = getContext();
        String r3 = this.campaignId;
        String r4 = this.mAdId;
        String r6 = this.adSourceId;
        String r5 = "20";
    L5:
        r1.sendShowEndAd(r2, r3, r4, r5, r6);
        return;
    L7:
        if (r8.getCode().equals("402") == false) goto L10;
        r1 = EventSendMessageUtil.getInstance();
        r2 = getContext();
        r3 = this.campaignId;
        r4 = this.mAdId;
        r6 = this.adSourceId;
        r5 = "24";
        goto L5
    L10:
        if (r8.getCode().equals("201") == false) goto L13;
        r1 = EventSendMessageUtil.getInstance();
        r2 = getContext();
        r3 = this.campaignId;
        r4 = this.mAdId;
        r6 = this.adSourceId;
        r5 = "3";
        goto L5
    L13:
        if (r8.getCode().equals("301") == false) goto L17;
        EventSendMessageUtil.getInstance().sendShowEndAd(getContext(), this.campaignId, this.mAdId, "5", this.adSourceId);
        return;
    }

    private void visibilityTracker(ViewGroup r2) {
        ViewTreeObserver r3 = r2.getViewTreeObserver();
        if (r3.isAlive() == true) goto L5;
        return;
    L5:
        r3.addOnGlobalLayoutListener(new c(this, r3));
    }

    public void adClicked() {
        new CPClickController(getContext(), this.cpAdResponse, this.adSourceId).startClick("", new e(this, new boolean[]{true}));
        if (this.cpAdResponse != null) goto L5;
    L7:
        CPNativeAdListener r0 = this.cpNativeAdListener;
        if (r0 == null) goto L11;
        r0.onAdClicked();
        return;
    L11:
        return;
    L5:
        if (getContext() == null) goto L7;
        sendTrackStart(getContext(), true);
        EventShowEndRequest r1 = new EventShowEndRequest(getContext(), EventPushMessageUtils.EventPushStats.EV_CLICK_PUSH_FAILED.getValue());
        r1.setCampaign_id(this.cpAdResponse.getCampaign_id());
        r1.setAd_id(this.cpAdResponse.getAd_id());
        r1.setAsu_id(this.adSourceId);
        EventSendMessageUtil.getInstance().pushTrackToServer(getContext(), replanceTrackIds(this.cpAdResponse.getClick_track_url_list()), r1);
        goto L7
    }

    protected void getAllChildByViewGroup(ViewGroup r4, ArrayList<View> r5) {
        int r0 = 0;
    L4:
        if (r0 >= r4.getChildCount()) goto L9;
        View r1 = r4.getChildAt(r0);
        if ((r1 instanceof ViewGroup) == false) goto L8;
        getAllChildByViewGroup((ViewGroup) r1, r5);
    L8:
        r5.add(r1);
        r0 = r0 + 1;
        goto L4
    }

    public CPNativeAdListener getCpNativeAdListener() {
        return this.cpNativeAdListener;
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
        return true;
    }

    @Override // com.tradplus.crosspro.network.base.ICPAd
    public void load() {
        LogUtil.ownShow("OpenAPIStart...");
        CPAdConfigController r1 = new CPAdConfigController();
        r1.setOnConfigListener(new a(this));
        r1.loadConfig(getContext(), this.campaignId, this.adUnitId, this.adSourceId, "1", 0);
    }

    public void registerView(ViewGroup r9, List<View> r10) {
        EventSendMessageUtil.getInstance().sendShowAdStart(getContext(), this.campaignId, this.mAdId, this.adSourceId);
        if (r9 != null) goto L19;
        CPNativeAdListener r11 = this.cpNativeAdListener;
        if (r11 == null) goto L7;
        r11.onShowFailed(new TPError("registerView adLayout is null"));
    L7:
        EventSendMessageUtil.getInstance().sendShowEndAd(getContext(), this.campaignId, this.mAdId, "14", this.adSourceId);
        return;
    L19:
        ArrayList<View> r0 = new ArrayList();     // Catch: Exception -> L18
        getAllChildByViewGroup(r9, r0);     // Catch: Exception -> L18
        Iterator<View> r1 = r0.iterator();     // Catch: Exception -> L18
    L11:
        if (r1.hasNext() == false) goto L15;
        View r2 = r1.next();     // Catch: Exception -> L18
        if ((r2 instanceof PlayerView) == false) goto L11;
        ((PlayerView) r2).setSetting(this.cpAdResponse);     // Catch: Exception -> L18
        ((PlayerView) r2).load(this.cpAdResponse.getVideo_url());     // Catch: Exception -> L18
        ((PlayerView) r2).setVideoMute(this.videoMute);     // Catch: Exception -> L18
    L15:
        registerViewClick(r0, r10, this.onClickListener);     // Catch: Exception -> L18
    L16:
        visibilityTracker(r9);
        EventSendMessageUtil.getInstance().sendShowEndAd(getContext(), this.campaignId, this.mAdId, "1", this.adSourceId);
    }

    protected void registerViewClick(ArrayList<View> r3, List<View> r4, View.OnClickListener r5) {
        if (r4 == null) goto L11;
        Iterator<View> r6 = r4.iterator();
    L5:
        if (r6.hasNext() == false) goto L10;
        View r0 = r6.next();
        if (r3.contains(r0) == false) goto L5;
        r0.setOnClickListener(r5);
        goto L5
    L10:
        return;
    L11:
        Iterator<View> r7 = r3.iterator();
    L13:
        if (r7.hasNext() == false) goto L15;
        r7.next().setOnClickListener(r5);
        goto L13
    }

    public void setCpNativeAdListener(CPNativeAdListener r1) {
        this.cpNativeAdListener = r1;
    }

    public void setVideoMute(boolean r1) {
        this.videoMute = r1;
    }

    @Override // com.tradplus.crosspro.network.base.ICPAd
    public void show() {
    }
}
