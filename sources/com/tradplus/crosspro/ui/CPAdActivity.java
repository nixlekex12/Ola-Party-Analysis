package com.tradplus.crosspro.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.KeyEvent;
import android.widget.RelativeLayout;
import com.tradplus.ads.base.CommonUtil;
import com.tradplus.ads.base.network.response.CPAdResponse;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.ads.pushcenter.event.EventSendMessageUtil;

/* JADX INFO: loaded from: classes4.dex */
public class CPAdActivity extends Activity {
    private static final String TAG = "CPAdActivity";
    private static String adId;
    private static String campaignId;
    private String adSourceId;
    private CPAdResponse cpAdResponse;
    private InterstitialView interstitialView;
    private CPAdResponse mCPAdResponse;
    private int mOrientation;
    private RelativeLayout mRoot;
    private int mScreenHeight;
    private int mScreenWidth;
    private int mfullScreen;

    class a implements InterstitialView.OnViewFinish {
        final /* synthetic */ CPAdActivity a;

        a(CPAdActivity r1) {
            this.a = r1;
        }

        @Override // com.tradplus.crosspro.ui.InterstitialView.OnViewFinish
        public void onFinish() {
            this.a.finish();
        }
    }

    static {
    }

    public CPAdActivity() {
    }

    private int getLayoutIdByAdFormat() {
        return CommonUtil.getResId(this, "cp_activity_ad", "layout");
    }

    private void getScreenParams() {
        DisplayMetrics r0 = getResources().getDisplayMetrics();
        int r1 = r0.widthPixels;
        this.mScreenWidth = r1;
        int r2 = r0.heightPixels;
        this.mScreenHeight = r2;
        if (r1 <= r2) goto L5;
        int r3 = 0;
    L6:
        setRequestedOrientation(r3);
        return;
    L5:
        r3 = 1;
        goto L6
    }

    private void init() {
        getScreenParams();
        this.cpAdResponse = (CPAdResponse) getIntent().getSerializableExtra("extra_adResponse_ad");
        this.mOrientation = getIntent().getIntExtra("extra_orientation", 0);
        this.mfullScreen = getIntent().getIntExtra("extra_full_screen", 0);
        this.adSourceId = getIntent().getStringExtra("extra_adsourceid");
        boolean r0 = getIntent().getBooleanExtra("extra_isinterstitial", false);
        long r3 = getIntent().getLongExtra("timeStamp", 0);
        int r1 = getIntent().getIntExtra("extra_direction", 0);
        this.mRoot = (RelativeLayout) findViewById(CommonUtil.getResId(this, "cp_rl_root", "id"));
        InterstitialView r2 = new InterstitialView(this);
        this.interstitialView = r2;
        r2.setCpAdResponse(this.cpAdResponse);
        this.interstitialView.setmOrientation(this.mOrientation);
        this.interstitialView.setAdSourceId(this.adSourceId);
        this.interstitialView.setInterstitial(r0);
        this.interstitialView.setTimeStamp(r3);
        this.interstitialView.setMfullScreen(this.mfullScreen);
        this.interstitialView.setmScreenWidth(this.mScreenWidth);
        this.interstitialView.setDirection(r1);
        this.interstitialView.setmScreenHeight(this.mScreenHeight);
        this.interstitialView.setOnViewFinish(new a(this));
        this.interstitialView.initView();
        this.mRoot.addView(this.interstitialView);
    }

    private void readSaveInstance(Bundle r3) {
        if (r3 == null) goto L7;
        InterstitialView r0 = this.interstitialView;
        if (r0 == null) goto L8;
        r0.setShowEndCard(r3.getBoolean("extra_is_show_end_card"));
        return;
    L8:
        return;
    }

    public static void start(Context r9, CPAdResponse r10, int r11, long r12, String r14) {
        start(r9, r10, r11, r12, r14, 1, false, 0);
    }

    public static void start(Context r2, CPAdResponse r3, int r4, long r5, String r7, int r8, boolean r9, int r10) {
        Intent r0 = new Intent();
        campaignId = r3.getCampaign_id();
        adId = r3.getAd_id();
        r0.setClass(r2, CPAdActivity.class);
        r0.putExtra("extra_adResponse_ad", r3);
        r0.putExtra("timeStamp", r5);
        r0.putExtra("extra_orientation", r4);
        r0.putExtra("extra_adsourceid", r7);
        r0.putExtra("extra_full_screen", r8);
        r0.putExtra("extra_isinterstitial", r9);
        r0.putExtra("extra_direction", r10);
        r0.addFlags(268435456);
        r2.startActivity(r0);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle r1) {
        super.onCreate(r1);
        readSaveInstance(r1);
        setContentView(getLayoutIdByAdFormat());
        init();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        Log.i("CrossPro", "onDestroy: ");
        InterstitialView r0 = this.interstitialView;
        if (r0 != null) goto L5;
    L15:
        super.onDestroy();
        return;
    L5:
        if (r0.getCpClickController() == null) goto L8;
        this.interstitialView.getCpClickController().cancelClick();
    L8:
        if (this.interstitialView.getVideoPlayFinish() == 0) goto L10;
    L14:
        EventSendMessageUtil.getInstance().sendAdVideoClose(this, this.cpAdResponse.getCampaign_id(), this.cpAdResponse.getAd_id(), "1", this.adSourceId);
        goto L15
    L10:
        if (this.interstitialView.getVideoPlayCompletion() != 0) goto L14;
        if (TextUtils.isEmpty(this.cpAdResponse.getVideo_url()) == true) goto L14;
        EventSendMessageUtil.getInstance().sendAdVideoClose(this, campaignId, adId, "1", this.adSourceId);
        goto L15
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int r2, KeyEvent r3) {
        if (4 != r2) goto L7;
        return true;
    L7:
        return super.onKeyDown(r2, r3);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        Log.i("CrossPro", "onResume: ");
        InterstitialView r0 = this.interstitialView;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getmPlayerView() == null) goto L9;
        this.interstitialView.getmPlayerView().pause();
        return;
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        Log.i("CrossPro", "onResume: ");
        InterstitialView r0 = this.interstitialView;     // Catch: Exception -> L11
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.getmPlayerView() != null) goto L8;
        return;
    L8:
        if (this.interstitialView.getmPlayerView().isPlaying() == true) goto L18;
        this.interstitialView.getmPlayerView().start();     // Catch: Exception -> L11
        return;
    L18:
        return;
    L11:
        e = move-exception;
        e.printStackTrace();
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle r3) {
        super.onSaveInstanceState(r3);
        LogUtil.ownShow("onSaveInstanceState...");
        InterstitialView r0 = this.interstitialView;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isShowEndCard() == false) goto L9;
        LogUtil.ownShow("onSaveInstanceState... mIsShowEndCard - true");
        r3.putBoolean("extra_is_show_end_card", true);
        return;
    }
}
