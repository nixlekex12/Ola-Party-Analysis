package com.tradplus.crosspro.ui;

import android.R;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.tradplus.ads.base.CommonUtil;
import com.tradplus.ads.base.TradPlus;
import com.tradplus.ads.base.common.TPDataManager;
import com.tradplus.ads.base.network.response.CPAdResponse;
import com.tradplus.ads.common.TaskUtils;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.ads.common.util.ResourceUtils;
import com.tradplus.ads.pushcenter.event.EventSendMessageUtil;
import com.tradplus.ads.pushcenter.event.request.EventShowEndRequest;
import com.tradplus.ads.pushcenter.event.utils.EventPushMessageUtils;
import com.tradplus.crosspro.manager.CPAdManager;
import com.tradplus.crosspro.manager.CPAdMessager;
import com.tradplus.crosspro.manager.CPClickController;
import com.tradplus.crosspro.network.base.CPError;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class InterstitialView extends LinearLayout {
    private static final String TAG = null;
    private String adSourceId;
    private BannerView bannerView;
    private Context context;
    private CPAdResponse cpAdResponse;
    private CPClickController cpClickController;
    private int direction;
    private EndCardBannerView endCardBannerView;
    private EndCardView endCardView;
    private boolean isClicking;
    private boolean isInterstitial;
    private boolean isNative;
    private boolean isShowEndCard;
    private CPAdMessager.OnEventListener mListener;
    private LoadingView mLoadingView;
    private int mOrientation;
    private PlayerView mPlayerView;
    private RelativeLayout mRoot;
    private int mScreenHeight;
    private int mScreenWidth;
    private int mfullScreen;
    private OnViewFinish onViewFinish;
    private long timeStamp;
    private RelativeLayout unFullRoot;
    int videoPlayCompletion;
    int videoPlayFinish;
    int videoProgress30SToReward;

    public interface OnViewFinish {
        void onFinish();
    }

    class a implements BannerView.OnBannerClickListener {
        final /* synthetic */ InterstitialView a;

        a(InterstitialView r1) {
            this.a = r1;
        }

        @Override // com.tradplus.crosspro.ui.BannerView.OnBannerClickListener
        public void onClick() {
            InterstitialView.access$000(this.a);
        }
    }

    class b implements BannerView.OnBannerClickListener {
        final /* synthetic */ InterstitialView a;

        b(InterstitialView r1) {
            this.a = r1;
        }

        @Override // com.tradplus.crosspro.ui.BannerView.OnBannerClickListener
        public void onClick() {
            InterstitialView.access$000(this.a);
        }
    }

    class c implements PlayerView.OnPlayerListener {
        final /* synthetic */ InterstitialView a;

        c(InterstitialView r1) {
            this.a = r1;
        }

        @Override // com.tradplus.crosspro.ui.PlayerView.OnPlayerListener
        public void onVideoClick() {
            if (InterstitialView.access$200(this.a) != null) goto L5;
            return;
        L5:
            if (InterstitialView.access$200(this.a).getVideo_click() != 1) goto L9;
            InterstitialView.access$000(this.a);
            return;
        }

        @Override // com.tradplus.crosspro.ui.PlayerView.OnPlayerListener
        public void onVideoCloseClick() {
            if (InterstitialView.access$1000(this.a) == null) goto L5;
            InterstitialView.access$1000(this.a).stop();
        L5:
            InterstitialView.access$1100(this.a);
        }

        @Override // com.tradplus.crosspro.ui.PlayerView.OnPlayerListener
        public void onVideoPlayCompletion() {
            InterstitialView.access$600(this.a, false);
        }

        @Override // com.tradplus.crosspro.ui.PlayerView.OnPlayerListener
        public void onVideoPlayEnd() {
            this.a.videoPlayCompletion = 1;
            LogUtil.ownShow("onVideoPlayEnd...");
        }

        @Override // com.tradplus.crosspro.ui.PlayerView.OnPlayerListener
        public void onVideoPlayProgress(int r5) {
            if (r5 != 25) goto L5;
            LogUtil.ownShow("onVideoProgress25.......");
            EventSendMessageUtil.getInstance().sendAdVideoProgress25(InterstitialView.access$100(this.a), InterstitialView.access$200(this.a).getCampaign_id(), InterstitialView.access$200(this.a).getAd_id(), InterstitialView.access$300(this.a));
            return;
        L5:
            if (r5 != 50) goto L7;
            LogUtil.ownShow("onVideoProgress50.......");
            EventSendMessageUtil.getInstance().sendAdVideoProgress50(InterstitialView.access$100(this.a), InterstitialView.access$200(this.a).getCampaign_id(), InterstitialView.access$200(this.a).getAd_id(), InterstitialView.access$300(this.a));
            return;
        L7:
            if (r5 != 75) goto L15;
            LogUtil.ownShow("onVideoProgress75.......");
            EventSendMessageUtil.getInstance().sendAdVideoProgress75(InterstitialView.access$100(this.a), InterstitialView.access$200(this.a).getCampaign_id(), InterstitialView.access$200(this.a).getAd_id(), InterstitialView.access$300(this.a));
            return;
        }

        @Override // com.tradplus.crosspro.ui.PlayerView.OnPlayerListener
        public void onVideoPlayStart() {
            LogUtil.ownShow("onVideoPlayStart...");
            EventSendMessageUtil.getInstance().sendAdVideoStart(InterstitialView.access$100(this.a), InterstitialView.access$200(this.a).getCampaign_id(), InterstitialView.access$200(this.a).getAd_id(), InterstitialView.access$300(this.a));
            EventSendMessageUtil.getInstance().sendShowEndAd(InterstitialView.access$100(this.a), InterstitialView.access$200(this.a).getCampaign_id(), InterstitialView.access$200(this.a).getAd_id(), "1", InterstitialView.access$300(this.a));
            InterstitialView.access$400(this.a);
            InterstitialView.access$500(this.a);
        }

        @Override // com.tradplus.crosspro.ui.PlayerView.OnPlayerListener
        public void onVideoShowFailed(CPError r4) {
            InterstitialView.access$700(this.a, r4);
            Log.i(InterstitialView.access$800(), "onVideoShowFailed: errorCode :" + r4.getCode() + ", errorMsg :" + r4.getDesc());
            InterstitialView.access$900(this.a, r4);
        }

        @Override // com.tradplus.crosspro.ui.PlayerView.OnPlayerListener
        public void onVideoSkip() {
            InterstitialView.access$1000(this.a).stop();
            InterstitialView.access$600(this.a, true);
        }

        @Override // com.tradplus.crosspro.ui.PlayerView.OnPlayerListener
        public void onVideoUpdateProgress(int r2) {
            if (r2 > 0) goto L4;
            return;
        L4:
            if ((r2 / 1000) < 30) goto L10;
            InterstitialView r3 = this.a;
            if (r3.videoProgress30SToReward != 0) goto L11;
            r3.videoProgress30SToReward = 1;
            return;
        L11:
            return;
        }
    }

    class d implements EndCardView.OnEndCardListener {
        final /* synthetic */ InterstitialView a;

        d(InterstitialView r1) {
            this.a = r1;
        }

        @Override // com.tradplus.crosspro.ui.EndCardView.OnEndCardListener
        public void onClickEndCard() {
            LogUtil.ownShow("onClickEndCard: ");
            if (InterstitialView.access$200(this.a) != null) goto L5;
            return;
        L5:
            if (TextUtils.equals(InterstitialView.access$200(this.a).getEnd_card_click_area(), "0") == false) goto L9;
            InterstitialView.access$000(this.a);
            return;
        }

        @Override // com.tradplus.crosspro.ui.EndCardView.OnEndCardListener
        public void onCloseEndCard() {
            LogUtil.ownShow("onCloseEndCard.......");
            if (InterstitialView.access$1200(this.a) == null) goto L6;
            InterstitialView.access$1200(this.a).onClose();
        L6:
            if (InterstitialView.access$1300(this.a) == null) goto L9;
            InterstitialView.access$1300(this.a).onFinish();
            return;
        }
    }

    class e implements CPClickController.ClickStatusCallback {
        final /* synthetic */ InterstitialView a;

        class a implements Runnable {
            final /* synthetic */ e a;

            a(e r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                InterstitialView.access$1600(this.a.a);
            }
        }

        class b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ e b;

            b(e r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                InterstitialView.access$1600(this.b.a);
                CPAdManager.getInstance(InterstitialView.access$100(this.b.a)).startDownloadApp(InterstitialView.access$200(this.b.a).getCampaign_id(), InterstitialView.access$200(this.b.a), this.a, InterstitialView.access$300(this.b.a));
            }
        }

        e(InterstitialView r1) {
            this.a = r1;
        }

        @Override // com.tradplus.crosspro.manager.CPClickController.ClickStatusCallback
        public void clickEnd() {
            InterstitialView.access$1402(this.a, false);
            TaskUtils.runOnUiThread(new a(this));
        }

        @Override // com.tradplus.crosspro.manager.CPClickController.ClickStatusCallback
        public void clickStart() {
            InterstitialView.access$1402(this.a, true);
            InterstitialView.access$1500(this.a);
        }

        @Override // com.tradplus.crosspro.manager.CPClickController.ClickStatusCallback
        public void downloadApp(String r2) {
            TaskUtils.runOnUiThread(new b(this, r2));
        }
    }

    static {
        TAG = CPAdActivity.class.getSimpleName();
    }

    public InterstitialView(Context r1) {
        super(r1);
        this.context = r1;
    }

    public InterstitialView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.context = r1;
    }

    public InterstitialView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.context = r1;
    }

    static /* synthetic */ void access$000(InterstitialView r0) {
        r0.onClick();
    }

    static /* synthetic */ Context access$100(InterstitialView r0) {
        return r0.context;
    }

    static /* synthetic */ PlayerView access$1000(InterstitialView r0) {
        return r0.mPlayerView;
    }

    static /* synthetic */ void access$1100(InterstitialView r0) {
        r0.showEndCard();
    }

    static /* synthetic */ CPAdMessager.OnEventListener access$1200(InterstitialView r0) {
        return r0.mListener;
    }

    static /* synthetic */ OnViewFinish access$1300(InterstitialView r0) {
        return r0.onViewFinish;
    }

    static /* synthetic */ boolean access$1402(InterstitialView r0, boolean r1) {
        r0.isClicking = r1;
        return r1;
    }

    static /* synthetic */ void access$1500(InterstitialView r0) {
        r0.showLoading();
    }

    static /* synthetic */ void access$1600(InterstitialView r0) {
        r0.hideLoading();
    }

    static /* synthetic */ CPAdResponse access$200(InterstitialView r0) {
        return r0.cpAdResponse;
    }

    static /* synthetic */ String access$300(InterstitialView r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ void access$400(InterstitialView r0) {
        r0.notifyShow();
    }

    static /* synthetic */ void access$500(InterstitialView r0) {
        r0.notifyVideoPlayStart();
    }

    static /* synthetic */ void access$600(InterstitialView r0, boolean r1) {
        r0.videoEnd(r1);
    }

    static /* synthetic */ void access$700(InterstitialView r0, CPError r1) {
        r0.notifyShowFailedAndFinish(r1);
    }

    static /* synthetic */ String access$800() {
        return TAG;
    }

    static /* synthetic */ void access$900(InterstitialView r0, CPError r1) {
        r0.showFailed(r1);
    }

    private boolean checkBannerViewIsEmpty() {
        if (TextUtils.isEmpty(this.cpAdResponse.getTitle()) == false) goto L6;
        return false;
    L6:
        return true;
    }

    private void hideLoading() {
        LoadingView r0 = this.mLoadingView;
        if (r0 == null) goto L6;
        r0.hide();
        return;
    }

    private void init() {
        this.mRoot = (RelativeLayout) findViewById(CommonUtil.getResId(this.context, "cp_rl_root", "id"));
        if (this.cpAdResponse != null) goto L8;
        OnViewFinish r0 = this.onViewFinish;
        if (r0 == null) goto L17;
        r0.onFinish();
        return;
    L17:
        return;
    L8:
        this.mListener = CPAdMessager.getInstance().getListener(this.cpAdResponse.getKey() + this.timeStamp);
        if (TextUtils.isEmpty(this.cpAdResponse.getVideo_url()) == false) goto L12;
        showEndCard();
        EventSendMessageUtil.getInstance().sendShowEndAd(this.context, this.cpAdResponse.getCampaign_id(), this.cpAdResponse.getAd_id(), "1", this.adSourceId);
        notifyShow();
    L15:
        initBannerView();
        initEndCardBannerView();
        return;
    L12:
        if (this.isShowEndCard == false) goto L14;
        showEndCard();
        goto L15
    L14:
        initPlayer();
        goto L15
    }

    private void initBannerView() {
        if (this.mfullScreen == 1) goto L5;
        return;
    L5:
        if (checkBannerViewIsEmpty() == false) goto L9;
        BannerView r0 = new BannerView(this.context, new a(this));
        this.bannerView = r0;
        r0.initView(this.mRoot, this.cpAdResponse);
        return;
    }

    private void initEndCardBannerView() {
        if (this.mfullScreen == 1) goto L5;
        return;
    L5:
        if (isInterstitial() == false) goto L9;
        EndCardBannerView r0 = new EndCardBannerView(this.context, new b(this));
        this.endCardBannerView = r0;
        r0.initView(this.mRoot, this.cpAdResponse);
        return;
    }

    private void initPlayer() {
        if (this.mfullScreen != 1) goto L5;
        this.mRoot.setBackgroundColor(getResources().getColor(R.color.black));
    L5:
        RelativeLayout r4 = this.mRoot;
        c r5 = new c(this);
        if (TradPlus.invoker().getChinaHandler() == null) goto L8;
        boolean r6 = true;
    L9:
        PlayerView r0 = new PlayerView(r4, r5, r6, this.isInterstitial, this.isNative);
        this.mPlayerView = r0;
        r0.setSetting(this.cpAdResponse);
        this.mPlayerView.load(this.cpAdResponse.getVideo_url());
        return;
    L8:
        r6 = false;
        goto L9
    }

    private void notifyShow() {
        if (this.cpAdResponse == null) goto L7;
        Context r0 = this.context;
        if (r0 == null) goto L7;
        sendTrackStart(r0, false);
        EventShowEndRequest r1 = new EventShowEndRequest(this.context, EventPushMessageUtils.EventPushStats.EV_SHOW_PUSH_FAILED.getValue());
        r1.setCampaign_id(this.cpAdResponse.getCampaign_id());
        r1.setAd_id(this.cpAdResponse.getAd_id());
        r1.setAsu_id(this.adSourceId);
        EventSendMessageUtil.getInstance().pushTrackToServer(this.context, replanceTrackIds(this.cpAdResponse.getImp_track_url_list()), r1);
    L7:
        CPAdMessager.OnEventListener r2 = this.mListener;
        if (r2 == null) goto L11;
        r2.onShow();
        return;
    }

    private void notifyShowFailedAndFinish(CPError r2) {
        CPAdMessager.OnEventListener r0 = this.mListener;
        if (r0 == null) goto L5;
        r0.onVideoShowFailed(r2);
    L5:
        OnViewFinish r3 = this.onViewFinish;
        if (r3 == null) goto L9;
        r3.onFinish();
        return;
    }

    private void notifyVideoPlayStart() {
        CPAdMessager.OnEventListener r0 = this.mListener;
        if (r0 == null) goto L6;
        r0.onVideoPlayStart();
        return;
    }

    private void onClick() {
        LogUtil.ownShow("click 。。。。。");
        EventSendMessageUtil.getInstance().sendClickAd(this.context, this.cpAdResponse.getCampaign_id(), this.cpAdResponse.getAd_id(), this.adSourceId);
        if (this.isClicking == false) goto L7;
        LogUtil.ownShow("during click 。。。。。");
        return;
    L7:
        if (this.cpAdResponse != null) goto L9;
        return;
    L9:
        CPAdMessager.OnEventListener r0 = this.mListener;
        if (r0 == null) goto L13;
        r0.onClick();
    L13:
        if (this.cpAdResponse == null) goto L17;
        Context r1 = this.context;
        if (r1 == null) goto L17;
        sendTrackStart(r1, true);
        EventShowEndRequest r2 = new EventShowEndRequest(this.context, EventPushMessageUtils.EventPushStats.EV_CLICK_PUSH_FAILED.getValue());
        r2.setCampaign_id(this.cpAdResponse.getCampaign_id());
        r2.setAd_id(this.cpAdResponse.getAd_id());
        r2.setAsu_id(this.adSourceId);
        EventSendMessageUtil.getInstance().pushTrackToServer(this.context, replanceTrackIds(this.cpAdResponse.getClick_track_url_list()), r2);
    L17:
        CPClickController r3 = new CPClickController(this.context, this.cpAdResponse, this.adSourceId);
        this.cpClickController = r3;
        r3.startClick("", new e(this));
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

    private void showEndCard() {
        LogUtil.ownShow("showEndCard.......");
        this.isShowEndCard = true;
        this.endCardView = new EndCardView(this.mRoot, this.mScreenWidth, this.mScreenHeight, this.cpAdResponse, this.mOrientation, new d(this), this.direction);
        PlayerView r1 = this.mPlayerView;
        if (r1 == null) goto L6;
        this.mRoot.removeView(r1);
        this.mPlayerView = null;
    L6:
        if (this.mfullScreen == 1) goto L8;
        return;
    L8:
        if (isInterstitial() == false) goto L19;
        BannerView r0 = this.bannerView;
        if (r0 == null) goto L12;
        r0.setVisibility(8);
    L12:
        EndCardBannerView r2 = this.endCardBannerView;
        if (r2 != null) goto L15;
        return;
    L15:
        if (r2.canShow() == false) goto L21;
        this.endCardBannerView.setVisibility(0);
        return;
    L21:
        return;
    }

    private void showFailed(CPError r8) {
        if (r8.getCode().equals("401") == false) goto L7;
        EventSendMessageUtil r1 = EventSendMessageUtil.getInstance();
        Context r2 = this.context;
        String r3 = this.cpAdResponse.getCampaign_id();
        String r4 = this.cpAdResponse.getAd_id();
        String r6 = this.adSourceId;
        String r5 = "20";
    L5:
        r1.sendShowEndAd(r2, r3, r4, r5, r6);
        return;
    L7:
        if (r8.getCode().equals("402") == false) goto L10;
        r1 = EventSendMessageUtil.getInstance();
        r2 = this.context;
        r3 = this.cpAdResponse.getCampaign_id();
        r4 = this.cpAdResponse.getAd_id();
        r6 = this.adSourceId;
        r5 = "24";
        goto L5
    L10:
        if (r8.getCode().equals("201") == false) goto L13;
        r1 = EventSendMessageUtil.getInstance();
        r2 = this.context;
        r3 = this.cpAdResponse.getCampaign_id();
        r4 = this.cpAdResponse.getAd_id();
        r6 = this.adSourceId;
        r5 = "3";
        goto L5
    L13:
        if (r8.getCode().equals("301") == false) goto L17;
        EventSendMessageUtil.getInstance().sendShowEndAd(this.context, this.cpAdResponse.getCampaign_id(), this.cpAdResponse.getAd_id(), "5", this.adSourceId);
        return;
    }

    private void showLoading() {
        if (this.mLoadingView != null) goto L5;
        this.mLoadingView = new LoadingView(this.mRoot);
    L5:
        this.mLoadingView.startLoading();
    }

    private void videoEnd(boolean r5) {
        this.videoPlayFinish = 1;
        this.videoPlayCompletion = 1;
        LogUtil.ownShow("onVideoPlayCompletion...isSkip：" + r5);
        if (r5 == false) goto L30;
        PlayerView r6 = this.mPlayerView;
        if (r6 == null) goto L8;
        this.mRoot.removeView(r6);
        this.mPlayerView = null;
    L8:
        if (this.mfullScreen != 1) goto L20;
        if (isInterstitial() == false) goto L20;
        BannerView r7 = this.bannerView;
        if (r7 == null) goto L14;
        r7.setVisibility(8);
    L14:
        EndCardBannerView r8 = this.endCardBannerView;
        if (r8 == null) goto L20;
        if (r8.canShow() == false) goto L20;
        this.endCardBannerView.setVisibility(0);
    L20:
        if (this.mListener != null) goto L22;
    L27:
        OnViewFinish r9 = this.onViewFinish;
        if (r9 == null) goto L37;
        r9.onFinish();
        return;
    L37:
        return;
    L22:
        if (this.videoProgress30SToReward == 1) goto L24;
    L26:
        this.mListener.onClose();
        goto L27
    L24:
        if (this.isInterstitial == true) goto L26;
        EventSendMessageUtil.getInstance().sendAdVideoReward(this.context, this.cpAdResponse.getCampaign_id(), this.cpAdResponse.getAd_id(), this.adSourceId);
        this.mListener.onReward();
        goto L26
    L30:
        CPAdMessager.OnEventListener r10 = this.mListener;
        if (r10 == null) goto L35;
        r10.onVideoPlayEnd();
        if (this.isInterstitial == true) goto L35;
        EventSendMessageUtil.getInstance().sendAdVideoReward(this.context, this.cpAdResponse.getCampaign_id(), this.cpAdResponse.getAd_id(), this.adSourceId);
        this.mListener.onReward();
    L35:
        showEndCard();
    }

    public String getAdSourceId() {
        return this.adSourceId;
    }

    public CPAdResponse getCpAdResponse() {
        return this.cpAdResponse;
    }

    public CPClickController getCpClickController() {
        return this.cpClickController;
    }

    public int getDirection() {
        return this.direction;
    }

    public OnViewFinish getOnViewFinish() {
        return this.onViewFinish;
    }

    public long getTimeStamp() {
        return this.timeStamp;
    }

    public int getVideoPlayCompletion() {
        return this.videoPlayCompletion;
    }

    public int getVideoPlayFinish() {
        return this.videoPlayFinish;
    }

    public int getmOrientation() {
        return this.mOrientation;
    }

    public PlayerView getmPlayerView() {
        return this.mPlayerView;
    }

    public int getmScreenHeight() {
        return this.mScreenHeight;
    }

    public int getmScreenWidth() {
        return this.mScreenWidth;
    }

    public void initView() {
        Context r0 = this.context;
        View.inflate(r0, ResourceUtils.getLayoutIdByName(r0, "cp_activity_ad"), this);
        init();
    }

    public boolean isInterstitial() {
        return this.isInterstitial;
    }

    public boolean isShowEndCard() {
        return this.isShowEndCard;
    }

    public void setAdSourceId(String r1) {
        this.adSourceId = r1;
    }

    public void setCpAdResponse(CPAdResponse r1) {
        this.cpAdResponse = r1;
    }

    public void setCpClickController(CPClickController r1) {
        this.cpClickController = r1;
    }

    public void setDirection(int r1) {
        this.direction = r1;
    }

    public void setInterstitial(boolean r1) {
        this.isInterstitial = r1;
    }

    public void setMfullScreen(int r1) {
        this.mfullScreen = r1;
    }

    public void setOnViewFinish(OnViewFinish r1) {
        this.onViewFinish = r1;
    }

    public void setShowEndCard(boolean r1) {
        this.isShowEndCard = r1;
    }

    public void setTimeStamp(long r1) {
        this.timeStamp = r1;
    }

    public void setVideoPlayCompletion(int r1) {
        this.videoPlayCompletion = r1;
    }

    public void setVideoPlayFinish(int r1) {
        this.videoPlayFinish = r1;
    }

    public void setmOrientation(int r1) {
        this.mOrientation = r1;
    }

    public void setmPlayerView(PlayerView r1) {
        this.mPlayerView = r1;
    }

    public void setmScreenHeight(int r1) {
        this.mScreenHeight = r1;
    }

    public void setmScreenWidth(int r1) {
        this.mScreenWidth = r1;
    }
}
