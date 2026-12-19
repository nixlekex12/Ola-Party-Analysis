package com.tradplus.crosspro.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.live.party.R;
import com.tradplus.ads.base.TradPlus;
import com.tradplus.ads.base.common.TPDataManager;
import com.tradplus.ads.base.network.response.CPAdResponse;
import com.tradplus.ads.base.network.util.ImageLoader;
import com.tradplus.ads.base.network.util.ResourceEntry;
import com.tradplus.ads.common.TaskUtils;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.ads.common.util.ResourceUtils;
import com.tradplus.ads.pushcenter.event.EventSendMessageUtil;
import com.tradplus.ads.pushcenter.event.request.EventShowEndRequest;
import com.tradplus.ads.pushcenter.event.utils.EventPushMessageUtils;
import com.tradplus.crosspro.manager.CPAdManager;
import com.tradplus.crosspro.manager.CPClickController;
import com.tradplus.crosspro.network.splash.CPSplashAd;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SplashView extends LinearLayout {
    private String adsourceId;
    private Context context;
    private Runnable countDownRunnable;
    private int countdown_time;
    private CPAdResponse cpAdResponse;
    private CPClickController cpClickController;
    private Button cp_view_close;
    private int direction;
    private Handler handler;
    private ImageView img_bg;
    private ImageView img_endcard;
    private ImageView img_tips;
    private boolean isClicked;
    private boolean isClicking;
    private boolean isShowView;
    private boolean isSkip;
    private EndCardView.OnEndCardListener mListener;
    private int mScreenHeight;
    private int mScreenWidth;
    private CPSplashAd.OnSplashShownListener onSplashShownListener;
    private Button view_countdown;
    private Button view_skip;

    class a implements View.OnClickListener {
        final /* synthetic */ SplashView a;

        a(SplashView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            SplashView.access$000(this.a);
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ Context a;
        final /* synthetic */ String b;
        final /* synthetic */ SplashView c;

        b(SplashView r1, Context r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r7) {
            SplashView.access$102(this.c, true);
            if (SplashView.access$200(this.c) == null) goto L6;
            EventSendMessageUtil.getInstance().sendAdVideoClose(this.a, SplashView.access$300(this.c).getCampaign_id(), SplashView.access$300(this.c).getAd_id(), "", this.b);
            SplashView.access$200(this.c).onCloseEndCard();
            return;
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ Context a;
        final /* synthetic */ String b;
        final /* synthetic */ SplashView c;

        c(SplashView r1, Context r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r7) {
            SplashView.access$400(this.c);
            SplashView.access$102(this.c, true);
            if (SplashView.access$200(this.c) == null) goto L6;
            EventSendMessageUtil.getInstance().sendAdVideoClose(this.a, SplashView.access$300(this.c).getCampaign_id(), SplashView.access$300(this.c).getAd_id(), "", this.b);
            SplashView.access$200(this.c).onCloseEndCard();
            return;
        }
    }

    class d implements Runnable {
        final /* synthetic */ SplashView a;

        d(SplashView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            SplashView.access$500(this.a).setVisibility(0);
            SplashView.access$610(this.a);
            SplashView.access$500(this.a).setText(SplashView.access$600(this.a) + "");
            if (SplashView.access$600(this.a) <= 0) goto L8;
            if (SplashView.access$100(this.a) == true) goto L8;
            SplashView.access$700(this.a);
            return;
        L8:
            if (SplashView.access$200(this.a) != null) goto L10;
        L14:
            SplashView.access$1100(this.a).setVisibility(8);
            SplashView.access$500(this.a).setVisibility(8);
            SplashView.access$1200(this.a).setVisibility(0);
            return;
        L10:
            if (SplashView.access$100(this.a) == true) goto L14;
            if (SplashView.access$800(this.a) == true) goto L14;
            EventSendMessageUtil.getInstance().sendAdVideoClose(SplashView.access$900(this.a), SplashView.access$300(this.a).getCampaign_id(), SplashView.access$300(this.a).getAd_id(), "1", SplashView.access$1000(this.a));
            SplashView.access$200(this.a).onCloseEndCard();
        }
    }

    class e implements ImageLoader.ImageLoaderListener {
        final /* synthetic */ CPAdResponse a;
        final /* synthetic */ SplashView b;

        e(SplashView r1, CPAdResponse r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.tradplus.ads.base.network.util.ImageLoader.ImageLoaderListener
        public void onFail(String r1, String r2) {
        }

        @Override // com.tradplus.ads.base.network.util.ImageLoader.ImageLoaderListener
        public void onSuccess(String r4, Bitmap r5) {
            SplashView.access$1300(this.b).setImageBitmap(r5);
            SplashView r6 = this.b;
            SplashView.access$1400(r6, SplashView.access$900(r6), false);
            EventShowEndRequest r7 = new EventShowEndRequest(SplashView.access$900(this.b), EventPushMessageUtils.EventPushStats.EV_SHOW_PUSH_FAILED.getValue());
            r7.setCampaign_id(this.a.getCampaign_id());
            r7.setAd_id(this.a.getAd_id());
            r7.setAsu_id(SplashView.access$1000(this.b));
            EventSendMessageUtil.getInstance().pushTrackToServer(SplashView.access$900(this.b), SplashView.access$1500(this.b, this.a.getImp_track_url_list()), r7);
            if (SplashView.access$1600(this.b) == null) goto L6;
            SplashView.access$1600(this.b).onShown();
        L6:
            if (SplashView.access$600(this.b) <= 0) goto L9;
            SplashView.access$700(this.b);
            return;
        }
    }

    class f implements CPClickController.ClickStatusCallback {
        final /* synthetic */ SplashView a;

        class a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ f b;

            a(f r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                CPAdManager.getInstance(SplashView.access$900(this.b.a)).startDownloadApp(SplashView.access$300(this.b.a).getCampaign_id(), SplashView.access$300(this.b.a), this.a, SplashView.access$1000(this.b.a));
            }
        }

        f(SplashView r1) {
            this.a = r1;
        }

        @Override // com.tradplus.crosspro.manager.CPClickController.ClickStatusCallback
        public void clickEnd() {
            SplashView.access$1702(this.a, false);
        }

        @Override // com.tradplus.crosspro.manager.CPClickController.ClickStatusCallback
        public void clickStart() {
            SplashView.access$1702(this.a, true);
        }

        @Override // com.tradplus.crosspro.manager.CPClickController.ClickStatusCallback
        public void downloadApp(String r2) {
            TaskUtils.runOnUiThread(new a(this, r2));
        }
    }

    class g implements ViewTreeObserver.OnGlobalFocusChangeListener {
        final /* synthetic */ SplashView a;

        g(SplashView r1) {
            this.a = r1;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
        public void onGlobalFocusChanged(View r1, View r2) {
            if (SplashView.access$1800(this.a) == true) goto L6;
            SplashView.access$1802(this.a, true);
            return;
        }
    }

    public SplashView(Context r2) {
        super(r2);
        this.countDownRunnable = new d(this);
        init(r2);
    }

    public SplashView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.countDownRunnable = new d(this);
        init(r1);
    }

    static /* synthetic */ void access$000(SplashView r0) {
        r0.clickToClose();
    }

    static /* synthetic */ boolean access$100(SplashView r0) {
        return r0.isSkip;
    }

    static /* synthetic */ String access$1000(SplashView r0) {
        return r0.adsourceId;
    }

    static /* synthetic */ boolean access$102(SplashView r0, boolean r1) {
        r0.isSkip = r1;
        return r1;
    }

    static /* synthetic */ Button access$1100(SplashView r0) {
        return r0.view_skip;
    }

    static /* synthetic */ Button access$1200(SplashView r0) {
        return r0.cp_view_close;
    }

    static /* synthetic */ ImageView access$1300(SplashView r0) {
        return r0.img_endcard;
    }

    static /* synthetic */ void access$1400(SplashView r0, Context r1, boolean r2) {
        r0.sendTrackStart(r1, r2);
    }

    static /* synthetic */ List access$1500(SplashView r0, List r1) {
        return r0.replanceTrackIds(r1);
    }

    static /* synthetic */ CPSplashAd.OnSplashShownListener access$1600(SplashView r0) {
        return r0.onSplashShownListener;
    }

    static /* synthetic */ boolean access$1702(SplashView r0, boolean r1) {
        r0.isClicking = r1;
        return r1;
    }

    static /* synthetic */ boolean access$1800(SplashView r0) {
        return r0.isShowView;
    }

    static /* synthetic */ boolean access$1802(SplashView r0, boolean r1) {
        r0.isShowView = r1;
        return r1;
    }

    static /* synthetic */ EndCardView.OnEndCardListener access$200(SplashView r0) {
        return r0.mListener;
    }

    static /* synthetic */ CPAdResponse access$300(SplashView r0) {
        return r0.cpAdResponse;
    }

    static /* synthetic */ void access$400(SplashView r0) {
        r0.onClick();
    }

    static /* synthetic */ Button access$500(SplashView r0) {
        return r0.view_countdown;
    }

    static /* synthetic */ int access$600(SplashView r0) {
        return r0.countdown_time;
    }

    static /* synthetic */ int access$610(SplashView r2) {
        int r0 = r2.countdown_time;
        r2.countdown_time = r0 - 1;
        return r0;
    }

    static /* synthetic */ void access$700(SplashView r0) {
        r0.countDown();
    }

    static /* synthetic */ boolean access$800(SplashView r0) {
        return r0.isClicked;
    }

    static /* synthetic */ Context access$900(SplashView r0) {
        return r0.context;
    }

    private void clickToClose() {
        EventSendMessageUtil.getInstance().sendAdVideoClose(this.context, this.cpAdResponse.getCampaign_id(), this.cpAdResponse.getAd_id(), "1", this.adsourceId);
        this.mListener.onCloseEndCard();
    }

    private void countDown() {
        TaskUtils.runOnUiThread(this.countDownRunnable, 1000);
    }

    private void getScreenParams(Context r2) {
        DisplayMetrics r3 = r2.getResources().getDisplayMetrics();
        this.mScreenWidth = r3.widthPixels;
        this.mScreenHeight = r3.heightPixels;
    }

    private void init(Context r1) {
        this.context = r1;
        getScreenParams(r1);
    }

    private void loadBitmap(CPAdResponse r6) {
        String r0 = r6.getEnd_card().get(0).getUrl();     // Catch: Throwable -> L4 OutOfMemoryError -> L6
        ImageLoader.getInstance(getContext()).load(new ResourceEntry(1, r0), this.mScreenWidth, this.mScreenHeight, new e(this, r6));     // Catch: Throwable -> L4 OutOfMemoryError -> L6
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }

    private void onClick() {
        LogUtil.ownShow("click 。。。。。");
        EventSendMessageUtil.getInstance().sendClickAd(this.context, this.cpAdResponse.getCampaign_id(), this.cpAdResponse.getAd_id(), this.adsourceId);
        if (this.isClicking == false) goto L7;
        LogUtil.ownShow("during click 。。。。。");
        return;
    L7:
        if (this.cpAdResponse != null) goto L9;
        return;
    L9:
        EndCardView.OnEndCardListener r0 = this.mListener;
        if (r0 == null) goto L12;
        r0.onClickEndCard();
    L12:
        Context r1 = this.context;
        if (r1 != null) goto L15;
        return;
    L15:
        if (this.cpAdResponse == null) goto L17;
        sendTrackStart(r1, true);
        EventShowEndRequest r2 = new EventShowEndRequest(this.context, EventPushMessageUtils.EventPushStats.EV_CLICK_PUSH_FAILED.getValue());
        r2.setCampaign_id(this.cpAdResponse.getCampaign_id());
        r2.setAd_id(this.cpAdResponse.getAd_id());
        r2.setAsu_id(this.adsourceId);
        EventSendMessageUtil.getInstance().pushTrackToServer(this.context, replanceTrackIds(this.cpAdResponse.getClick_track_url_list()), r2);
    L17:
        this.isClicked = true;
        CPClickController r3 = new CPClickController(this.context, this.cpAdResponse, this.adsourceId);
        this.cpClickController = r3;
        r3.startClick("", new f(this));
    }

    private List<String> replanceTrackIds(List<String> r7) {
        ArrayList r0 = new ArrayList();
        TPDataManager r1 = TPDataManager.getInstance();
        if (r7 == null) goto L8;
        int r2 = 0;
    L6:
        if (r2 >= r7.size()) goto L8;
        String r3 = r7.get(r2).replace("__TP_REQ_ID__", r1.getIds(this.adsourceId).getRequest_id()).replace("__TP_IMP_ID__", r1.getIds(this.adsourceId).getImpression_id()).replace("__TP_CLK_ID__", r1.getIds(this.adsourceId).getClick_id());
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
        EventSendMessageUtil.getInstance().sendThirdCheckStart(r11, this.cpAdResponse.getCampaign_id(), this.cpAdResponse.getAd_id(), this.adsourceId, r12, r2.get(r3));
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

    private void setClickableBackground() {
        if (TradPlus.invoker().getChinaHandler() == null) goto L5;
        this.view_skip.setBackgroundResource(R.drawable.cp_btn_skip_zh_pressed);
        ImageView r0 = this.img_tips;
        int r1 = R.drawable.cp_ad_cn;
    L6:
        r0.setBackgroundResource(r1);
        return;
    L5:
        this.view_skip.setBackgroundResource(R.drawable.cp_btn_skip_pressed);
        r0 = this.img_tips;
        r1 = R.drawable.cp_ad;
        goto L6
    }

    private void setGlobalFocusChange() {
        getViewTreeObserver().addOnGlobalFocusChangeListener(new g(this));
    }

    public void initView(Context r7, String r8, int r9, int r10, int r11, String r12, EndCardView.OnEndCardListener r13, CPSplashAd.OnSplashShownListener r14) {
        this.countdown_time = r9;
        this.direction = r11;
        this.mListener = r13;
        this.adsourceId = r12;
        this.onSplashShownListener = r14;
        this.handler = new Handler();
        View.inflate(r7, ResourceUtils.getLayoutIdByName(r7, "cp_layout_splash"), this);
        this.img_endcard = (ImageView) findViewById(ResourceUtils.getViewIdByName(r7, "cp_img_end"));
        this.view_countdown = (Button) findViewById(ResourceUtils.getViewIdByName(r7, "cp_view_countdown"));
        this.img_bg = (ImageView) findViewById(ResourceUtils.getViewIdByName(r7, "cp_img_bg"));
        this.img_tips = (ImageView) findViewById(ResourceUtils.getViewIdByName(r7, "cp_img_tips"));
        this.view_skip = (Button) findViewById(ResourceUtils.getViewIdByName(r7, "cp_view_skip"));
        this.cp_view_close = (Button) findViewById(ResourceUtils.getViewIdByName(r7, "cp_view_close"));
        this.view_countdown.setText(this.countdown_time + "");
        setClickableBackground();
        setGlobalFocusChange();
        this.cp_view_close.setOnClickListener(new a(this));
        if (r10 != 1) goto L5;
        this.view_skip.setVisibility(0);
        this.view_skip.setOnClickListener(new b(this, r7, r12));
    L5:
        this.img_endcard.setOnClickListener(new c(this, r7, r12));
        this.cpAdResponse = CPAdManager.getInstance(getContext()).getCpAdConfig(r8);
        EventSendMessageUtil.getInstance().sendShowAdStart(getContext(), r8, this.cpAdResponse.getAd_id(), r12);
        loadBitmap(this.cpAdResponse);
        EventSendMessageUtil.getInstance().sendShowEndAd(r7, this.cpAdResponse.getCampaign_id(), this.cpAdResponse.getAd_id(), "1", r12);
    }
}
