package com.tradplus.crosspro.network.banner;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.tradplus.ads.base.common.TPDataManager;
import com.tradplus.ads.base.common.TPError;
import com.tradplus.ads.base.common.TPImageLoader;
import com.tradplus.ads.base.common.TPTaskManager;
import com.tradplus.ads.base.event.TPPushCenter;
import com.tradplus.ads.base.network.response.CPAdResponse;
import com.tradplus.ads.base.util.PrivacyDataInfo;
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
import com.tradplus.crosspro.network.banner.views.BannerHtmlWebView;
import com.tradplus.crosspro.network.banner.views.BaseWebView;
import com.tradplus.crosspro.network.banner.views.NativeBannerFactory;
import com.tradplus.crosspro.network.base.CPBaseAd;
import com.tradplus.crosspro.network.base.CPError;
import com.tradplus.crosspro.ui.util.ViewUtil;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class CPBannerMgr extends CPBaseAd {
    private FrameLayout bannerView;
    private CPAdResponse cpAdResponse;
    private int height;
    private int isShowClose;
    private String mAdId;
    private CPBannerAdListener mCPBannerAdListener;
    private boolean mIsShowing;
    View.OnClickListener onClickListener;
    private int width;

    class a implements CPAdConfigController.OnConfigListener {
        final /* synthetic */ CPBannerMgr a;

        /* JADX INFO: renamed from: com.tradplus.crosspro.network.banner.CPBannerMgr$a$a, reason: collision with other inner class name */
        class C0660a implements CPLoader.CPLoaderListener {
            final /* synthetic */ boolean a;
            final /* synthetic */ a b;

            C0660a(a r1, boolean r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.tradplus.crosspro.manager.resource.CPLoader.CPLoaderListener
            public void onFailed(CPError r2) {
                if (CPBannerMgr.access$700(this.b.a) == null) goto L6;
                CPBannerMgr.access$700(this.b.a).onAdLoadFailed(CPErrorUtil.getTradPlusErrorCode(r2));
                return;
            }

            @Override // com.tradplus.crosspro.manager.resource.CPLoader.CPLoaderListener
            public void onSuccess() {
                if (CPBannerMgr.access$700(this.b.a) != null) goto L5;
                return;
            L5:
                if (this.a == true) goto L9;
                Log.i("CrossProBanner", "CPAdManager load onAdLoaded: ");
                CPBannerMgr.access$700(this.b.a).onAdLoaded();
                return;
            }
        }

        a(CPBannerMgr r1) {
            this.a = r1;
        }

        @Override // com.tradplus.crosspro.manager.CPAdConfigController.OnConfigListener
        public void onError(int r7, String r8) {
            if (CPBannerMgr.access$700(this.a) == null) goto L6;
            EventSendMessageUtil.getInstance().sendOpenAPIStart(this.a.getContext(), "", CPBannerMgr.access$1200(this.a), "");
            EventSendMessageUtil.getInstance().sendLoadAdNetworkStart(this.a.getContext(), CPBannerMgr.access$1300(this.a), CPBannerMgr.access$1400(this.a));
            EventLoadEndRequest r0 = new EventLoadEndRequest(this.a.getContext(), EventPushMessageUtils.EventPushStats.EV_LOAD_AD_END.getValue());
            r0.setCampaign_id(CPBannerMgr.access$1500(this.a));
            r0.setAsu_id(CPBannerMgr.access$1600(this.a));
            r0.setError_code(TPError.parseErrorCode(r7));
            r0.setLoad_time(RequestUtils.getInstance().countRuntime(r0.getCreateTime()) + "");
            TPPushCenter.getInstance().saveCrossEvent(r0);
            CPBannerMgr.access$700(this.a).onAdLoadFailed(CPErrorUtil.getErrorCode(r7, r8));
            return;
        }

        @Override // com.tradplus.crosspro.manager.CPAdConfigController.OnConfigListener
        public void onSuccess(String r5) {
            CPBannerMgr r6 = this.a;
            CPBannerMgr.access$002(r6, CPAdManager.getInstance(r6.getContext()).getCpAdConfig(CPBannerMgr.access$100(this.a)));
            TPDataManager.getInstance().putIds(CPBannerMgr.access$200(this.a));
            EventSendMessageUtil.getInstance().sendLoadAdNetworkStart(this.a.getContext(), CPBannerMgr.access$300(this.a), CPBannerMgr.access$400(this.a));
            if (CPBannerMgr.access$000(this.a) != null) goto L8;
            EventLoadEndRequest r7 = new EventLoadEndRequest(this.a.getContext(), EventPushMessageUtils.EventPushStats.EV_LOAD_AD_END.getValue());
            r7.setCampaign_id(CPBannerMgr.access$500(this.a));
            r7.setAsu_id(CPBannerMgr.access$600(this.a));
            r7.setError_code("必传素材为空");
            r7.setLoad_time(RequestUtils.getInstance().countRuntime(r7.getCreateTime()) + "");
            TPPushCenter.getInstance().saveCrossEvent(r7);
            if (CPBannerMgr.access$700(this.a) == null) goto L10;
            CPBannerMgr.access$700(this.a).onAdLoadFailed(new TPError("必传素材为空"));
            return;
        L10:
            return;
        L8:
            CPBannerMgr r8 = this.a;
            CPBannerMgr.access$802(r8, CPBannerMgr.access$000(r8).getAd_id());
            CPBannerMgr r9 = this.a;
            CPAdManager.getInstance(this.a.getContext()).load(CPBannerMgr.access$1000(this.a), new C0660a(this, CPBannerMgr.access$900(r9, CPBannerMgr.access$000(r9))), CPBannerMgr.access$1100(this.a));
        }
    }

    class b implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ CPBannerMgr b;

        class a implements BaseWebView.InnerHtmlLoadListener {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // com.tradplus.crosspro.network.banner.views.BaseWebView.InnerHtmlLoadListener
            public void onClicked() {
                this.a.b.adClicked();
            }

            @Override // com.tradplus.crosspro.network.banner.views.BaseWebView.InnerHtmlLoadListener
            public void onDestory() {
            }

            @Override // com.tradplus.crosspro.network.banner.views.BaseWebView.InnerHtmlLoadListener
            public void onJump(String r1) {
            }

            @Override // com.tradplus.crosspro.network.banner.views.BaseWebView.InnerHtmlLoadListener
            public void onLoaded() {
                if (CPBannerMgr.access$700(this.a.b) == null) goto L6;
                CPBannerMgr.access$700(this.a.b).onAdLoaded();
                return;
            }
        }

        b(CPBannerMgr r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            BannerHtmlWebView r0 = new BannerHtmlWebView(this.b.getContext());
            r0.setLoadListener(new a(this));
            r0.loadHtmlResponse(this.a);
            CPBannerMgr.access$1700(this.b, r0, null, null);
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ ViewGroup a;
        final /* synthetic */ CPBannerMgr b;

        c(CPBannerMgr r1, ViewGroup r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r7) {
            EventSendMessageUtil.getInstance().sendAdVideoClose(this.b.getContext(), CPBannerMgr.access$1800(this.b), CPBannerMgr.access$800(this.b), "1", CPBannerMgr.access$1900(this.b));
            if (CPBannerMgr.access$700(this.b) == null) goto L5;
            CPBannerMgr.access$700(this.b).onAdClosed();
        L5:
            ViewGroup r8 = this.a;
            if (r8 == null) goto L9;
            r8.removeAllViews();
            return;
        }
    }

    class d implements View.OnClickListener {
        final /* synthetic */ ViewGroup a;
        final /* synthetic */ CPBannerMgr b;

        d(CPBannerMgr r1, ViewGroup r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r7) {
            EventSendMessageUtil.getInstance().sendAdVideoClose(this.b.getContext(), CPBannerMgr.access$2000(this.b), CPBannerMgr.access$800(this.b), "1", CPBannerMgr.access$2100(this.b));
            if (CPBannerMgr.access$700(this.b) == null) goto L5;
            CPBannerMgr.access$700(this.b).onAdClosed();
        L5:
            ViewGroup r8 = this.a;
            if (r8 == null) goto L9;
            r8.removeAllViews();
            return;
        }
    }

    class e implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ ViewTreeObserver a;
        final /* synthetic */ CPBannerMgr b;

        e(CPBannerMgr r1, ViewTreeObserver r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (this.a.isAlive() == false) goto L5;
            this.a.removeOnGlobalLayoutListener(this);
        L5:
            CPBannerMgr.access$2200(this.b);
        }
    }

    class f implements View.OnClickListener {
        final /* synthetic */ CPBannerMgr a;

        f(CPBannerMgr r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.adClicked();     // Catch: Throwable -> L4
            return;
        }
    }

    class g implements CPClickController.ClickStatusCallback {
        final /* synthetic */ boolean[] a;
        final /* synthetic */ CPBannerMgr b;

        class a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ g b;

            a(g r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                CPAdManager.getInstance(this.b.b.getContext()).startDownloadApp(CPBannerMgr.access$2500(this.b.b), CPBannerMgr.access$000(this.b.b), this.a, CPBannerMgr.access$2600(this.b.b));
            }
        }

        g(CPBannerMgr r1, boolean[] r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.tradplus.crosspro.manager.CPClickController.ClickStatusCallback
        public void clickEnd() {
            this.a[0] = false;
        }

        @Override // com.tradplus.crosspro.manager.CPClickController.ClickStatusCallback
        public void clickStart() {
            EventSendMessageUtil.getInstance().sendClickAd(this.b.getContext(), CPBannerMgr.access$2300(this.b), CPBannerMgr.access$000(this.b).getAd_id(), CPBannerMgr.access$2400(this.b));
            this.a[0] = true;
        }

        @Override // com.tradplus.crosspro.manager.CPClickController.ClickStatusCallback
        public void downloadApp(String r2) {
            TaskUtils.runOnUiThread(new a(this, r2));
        }
    }

    public CPBannerMgr(Context r1, FrameLayout r2, String r3, String r4, String r5) {
        super(r1, r3, r4, r5);
        this.isShowClose = 1;
        this.onClickListener = new f(this);
        this.bannerView = r2;
    }

    static /* synthetic */ CPAdResponse access$000(CPBannerMgr r0) {
        return r0.cpAdResponse;
    }

    static /* synthetic */ CPAdResponse access$002(CPBannerMgr r0, CPAdResponse r1) {
        r0.cpAdResponse = r1;
        return r1;
    }

    static /* synthetic */ String access$100(CPBannerMgr r0) {
        return r0.campaignId;
    }

    static /* synthetic */ String access$1000(CPBannerMgr r0) {
        return r0.campaignId;
    }

    static /* synthetic */ String access$1100(CPBannerMgr r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ String access$1200(CPBannerMgr r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ String access$1300(CPBannerMgr r0) {
        return r0.campaignId;
    }

    static /* synthetic */ String access$1400(CPBannerMgr r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ String access$1500(CPBannerMgr r0) {
        return r0.campaignId;
    }

    static /* synthetic */ String access$1600(CPBannerMgr r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ void access$1700(CPBannerMgr r0, ViewGroup r1, ImageView r2, ArrayList r3) {
        r0.addViewToBanner(r1, r2, r3);
    }

    static /* synthetic */ String access$1800(CPBannerMgr r0) {
        return r0.campaignId;
    }

    static /* synthetic */ String access$1900(CPBannerMgr r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ String access$200(CPBannerMgr r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ String access$2000(CPBannerMgr r0) {
        return r0.campaignId;
    }

    static /* synthetic */ String access$2100(CPBannerMgr r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ void access$2200(CPBannerMgr r0) {
        r0.notifyShow();
    }

    static /* synthetic */ String access$2300(CPBannerMgr r0) {
        return r0.campaignId;
    }

    static /* synthetic */ String access$2400(CPBannerMgr r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ String access$2500(CPBannerMgr r0) {
        return r0.campaignId;
    }

    static /* synthetic */ String access$2600(CPBannerMgr r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ String access$300(CPBannerMgr r0) {
        return r0.campaignId;
    }

    static /* synthetic */ String access$400(CPBannerMgr r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ String access$500(CPBannerMgr r0) {
        return r0.campaignId;
    }

    static /* synthetic */ String access$600(CPBannerMgr r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ CPBannerAdListener access$700(CPBannerMgr r0) {
        return r0.mCPBannerAdListener;
    }

    static /* synthetic */ String access$800(CPBannerMgr r0) {
        return r0.mAdId;
    }

    static /* synthetic */ String access$802(CPBannerMgr r0, String r1) {
        r0.mAdId = r1;
        return r1;
    }

    static /* synthetic */ boolean access$900(CPBannerMgr r0, CPAdResponse r1) {
        return r0.parseAssets(r1);
    }

    private void addViewToBanner(ViewGroup r8, ImageView r9, ArrayList<View> r10) {
        if (this.width > 0) goto L5;
    L7:
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-1, -2);
    L8:
        r0.gravity = 17;
        LogUtil.ownShow("addViewToBanner width:" + this.width + ", height :" + this.height, "CrossProBanner");
        FrameLayout r1 = this.bannerView;
        if (r1 == null) goto L12;
        r1.addView(r8, r0);
    L12:
        if (r9 == null) goto L14;
        r9.setOnClickListener(new c(this, r8));
    L17:
        if (r9 != null) goto L23;
        ImageView r11 = new ImageView(getContext());
        r11.setBackgroundResource(R.drawable.cp_bg_banner_ad);
        RelativeLayout r2 = new RelativeLayout(getContext());
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(ViewUtil.dp2px(getContext(), 16.0f), ViewUtil.dp2px(getContext(), 10.0f));
        r3.addRule(12);
        r3.addRule(11);
        r2.addView(r11, r3);
        if (r8 == null) goto L21;
        r8.addView(r2);
    L21:
        if (r10 == null) goto L23;
        r10.add(r11);
    L23:
        if (r10 == null) goto L26;
        registerView(r8, r10);
        return;
    L26:
        return;
    L14:
        ImageView r4 = new ImageView(getContext());
        r4.setOnClickListener(new d(this, r8));
        r4.setBackgroundResource(R.drawable.cp_bg_banner_close);
        RelativeLayout r5 = new RelativeLayout(getContext());
        RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams(ViewUtil.dp2px(getContext(), 15.0f), ViewUtil.dp2px(getContext(), 15.0f));
        r6.addRule(10);
        r6.addRule(11);
        r5.addView(r4, r6);
        if (r8 == null) goto L17;
        r8.addView(r5);
        goto L17
    L5:
        if (this.height <= 0) goto L7;
        r0 = new FrameLayout.LayoutParams(ViewUtil.dp2px(getContext(), this.width), ViewUtil.dp2px(getContext(), this.height));
        goto L8
    }

    private void decodeHtmlBanner(String r5) {
        if (TextUtils.isEmpty(r5) == true) goto L10;
        byte[] r1 = new byte[0];
        if (PrivacyDataInfo.getInstance().getOSVersion() < 19) goto L7;
        r1 = r5.getBytes(StandardCharsets.UTF_8);
    L7:
        byte[] r6 = Base64.decode(r1, 0);
        if (PrivacyDataInfo.getInstance().getOSVersion() < 19) goto L10;
        String r0 = new String(r6, StandardCharsets.UTF_8);
    L11:
        LogUtil.ownShow("use htmlurl to show banner:" + r0, "CrossProBanner");
        if (TextUtils.isEmpty(r0) == true) goto L15;
        showHtmlBanner(r0);
        return;
    L15:
        return;
    L10:
        r0 = "";
        goto L11
    }

    private void notifyShow() {
        if (this.mIsShowing == false) goto L5;
        return;
    L5:
        EventSendMessageUtil.getInstance().sendShowAdStart(getContext(), this.campaignId, this.mAdId, this.adSourceId);
        this.mIsShowing = true;
        if (this.cpAdResponse != null) goto L8;
    L10:
        EventSendMessageUtil.getInstance().sendShowEndAd(getContext(), this.campaignId, this.mAdId, "1", this.adSourceId);
        CPBannerAdListener r0 = this.mCPBannerAdListener;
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

    private boolean parseAssets(CPAdResponse r9) {
        int r0 = r9.getAd_size();
        setBannerWidthAndHeight(r0);
        int r1 = r9.getMaterial_type();
        if (1 != r1) goto L23;
        String r2 = calculateAdSize(String.valueOf(r0));
        Iterator<CPAdResponse.EndCardBean> r3 = r9.getEnd_card().iterator();
        String r4 = "";
        String r5 = "";
    L6:
        if (r3.hasNext() == false) goto L17;
        CPAdResponse.EndCardBean r6 = r3.next();
        if (r6 == null) goto L6;
        String r7 = r6.getType();
        if (TextUtils.isEmpty(r7) == true) goto L6;
        if (r2.equals(r7) == false) goto L15;
        r4 = r6.getUrl();
    L15:
        if ("11".equals(r7) == false) goto L6;
        r5 = r6.getUrl();
        goto L6
    L17:
        LogUtil.ownShow("materialType:" + r1 + ", materialSize :" + r2, "CrossProBanner");
        if (TextUtils.isEmpty(r4) == false) goto L21;
        LogUtil.ownShow("use endCardBigPic to nativebanner:" + r5, "CrossProBanner");
        showNativeBanner(r2, r5, r9);
        return false;
    L21:
        LogUtil.ownShow("use endCardUrl to Media banner:" + r4, "CrossProBanner");
        showImageBanner(r4);
        return false;
    L23:
        decodeHtmlBanner(r9.getHtml_content());
        return true;
    }

    private void registerView(ViewGroup r8, ArrayList<View> r9) {
        if (r8 != null) goto L12;
        CPBannerAdListener r10 = this.mCPBannerAdListener;
        if (r10 == null) goto L6;
        r10.onShowFailed(new TPError("registerView viewGroup is null"));
    L6:
        EventSendMessageUtil.getInstance().sendShowEndAd(getContext(), this.campaignId, this.mAdId, "14", this.adSourceId);
        return;
    L12:
        ArrayList<View> r0 = new ArrayList();     // Catch: Exception -> L11
        getAllChildByViewGroup(r8, r0);     // Catch: Exception -> L11
        registerViewClick(r0, r9, this.onClickListener);     // Catch: Exception -> L11
    L9:
        visibilityTracker(r8);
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

    private void setBannerWidthAndHeight(int r4) {
        if (r4 != 1) goto L5;
        this.width = 320;
        int r5 = 50;
    L16:
        this.height = r5;
        return;
    L5:
        if (r4 != 2) goto L7;
        this.width = 320;
    L14:
        this.height = 90;
        return;
    L7:
        if (r4 != 3) goto L9;
        this.width = 300;
        r5 = 250;
        goto L16
    L9:
        if (r4 != 4) goto L19;
        this.width = 728;
        goto L14
    }

    private void showHtmlBanner(String r3) {
        TPTaskManager.getInstance().runOnMainThread(new b(this, r3));
        visibilityTracker(this.bannerView);
    }

    private void showImageBanner(String r3) {
        ImageView r0 = new ImageView(getContext());
        TPImageLoader.getInstance().loadImage(r0, r3);
        ViewGroup r4 = new FrameLayout(getContext());
        r4.addView(r0);
        ArrayList<View> r1 = new ArrayList();
        r1.add(r0);
        addViewToBanner(r4, null, r1);
    }

    private void showNativeBanner(String r4, String r5, CPAdResponse r6) {
        NativeBannerFactory r0 = new NativeBannerFactory();
        boolean r2 = true;
        if (this.isShowClose == 1) goto L6;
        r2 = false;
    L6:
        r0.setShowClose(r2);
        ViewGroup r7 = r0.createNativeBanner(getContext(), r6, r5, r4);
        if (r7 == null) goto L9;
        addViewToBanner(r7, r0.getCloseImageView(), r0.getClickViews());
        return;
    L9:
        if (this.mCPBannerAdListener == null) goto L14;
        TPError r8 = new TPError("Third-party network failed to provide an ad.");
        r8.setErrorMessage("nativeBannerFactory adLayout == null or context == null");
        this.mCPBannerAdListener.onAdLoadFailed(r8);
        return;
    }

    private void visibilityTracker(ViewGroup r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        ViewTreeObserver r3 = r2.getViewTreeObserver();
        if (r3.isAlive() == true) goto L7;
        return;
    L7:
        r3.addOnGlobalLayoutListener(new e(this, r3));
    }

    public void adClicked() {
        new CPClickController(getContext(), this.cpAdResponse, this.adSourceId).startClick("", new g(this, new boolean[]{true}));
        if (this.cpAdResponse != null) goto L5;
    L7:
        CPBannerAdListener r0 = this.mCPBannerAdListener;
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

    public String calculateAdSize(String r2) {
        if ("2".equals(r2) == false) goto L7;
        return "8";
    L7:
        if ("3".equals(r2) == false) goto L11;
        return "9";
    L11:
        if ("4".equals(r2) == false) goto L14;
        return "10";
    L14:
        return "7";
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

    public CPBannerAdListener getCPBannerAdListener() {
        return this.mCPBannerAdListener;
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
        r1.loadConfig(getContext(), this.campaignId, this.adUnitId, this.adSourceId, "4", 0);
    }

    public void onDestroy() {
        FrameLayout r0 = this.bannerView;
        if (r0 == null) goto L6;
        r0.removeAllViews();
        this.bannerView = null;
        return;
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

    public void setCPBannerAdListener(CPBannerAdListener r1) {
        this.mCPBannerAdListener = r1;
    }

    @Override // com.tradplus.crosspro.network.base.ICPAd
    public void show() {
    }
}
