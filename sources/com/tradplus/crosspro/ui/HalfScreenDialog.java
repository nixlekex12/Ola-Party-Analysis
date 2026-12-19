package com.tradplus.crosspro.ui;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import com.tradplus.ads.base.CommonUtil;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.network.response.CPAdResponse;
import com.tradplus.ads.common.util.ResourceUtils;
import com.tradplus.ads.pushcenter.event.EventSendMessageUtil;

/* JADX INFO: loaded from: classes4.dex */
public class HalfScreenDialog extends Dialog {
    private View.OnClickListener confirmClickListener;
    private Context context;
    private InterstitialView interstitialView;
    private RelativeLayout mRoot;

    class a implements InterstitialView.OnViewFinish {
        final /* synthetic */ CPAdResponse a;
        final /* synthetic */ String b;
        final /* synthetic */ HalfScreenDialog c;

        a(HalfScreenDialog r1, CPAdResponse r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.tradplus.crosspro.ui.InterstitialView.OnViewFinish
        public void onFinish() {
            EventSendMessageUtil.getInstance().sendAdVideoClose(HalfScreenDialog.access$000(this.c), this.a.getCampaign_id(), this.a.getAd_id(), "1", this.b);
            this.c.dismiss();
        }
    }

    public HalfScreenDialog(Context r1) {
        super(r1);
        this.context = r1;
    }

    public HalfScreenDialog(Context r1, int r2) {
        super(r1, r2);
        this.context = r1;
    }

    static /* synthetic */ Context access$000(HalfScreenDialog r0) {
        return r0.context;
    }

    private void setWindowSize() {
        DisplayMetrics r0 = new DisplayMetrics();
        Activity r1 = GlobalTradPlus.getInstance().getActivity();
        if (r1 != null) goto L5;
        int r2 = 1920;
        int r3 = 1080;
    L6:
        WindowManager.LayoutParams r4 = getWindow().getAttributes();
        r4.height = (int) (((double) r2) * 0.7d);
        r4.width = (int) (((double) r3) * 0.7d);
        r4.dimAmount = 0.5f;
        getWindow().setAttributes(r4);
        return;
    L5:
        r1.getWindowManager().getDefaultDisplay().getMetrics(r0);
        int r5 = r0.heightPixels;
        r3 = r0.widthPixels;
        r2 = r5;
        goto L6
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle r3) {
        super.onCreate(r3);
        setContentView(ResourceUtils.getLayoutIdByName(this.context, "cp_activity_ad"));
        RelativeLayout r4 = (RelativeLayout) findViewById(CommonUtil.getResId(this.context, "cp_rl_root", "id"));
        this.mRoot = r4;
        r4.addView(this.interstitialView);
        setWindowSize();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int r2, KeyEvent r3) {
        if (4 != r2) goto L7;
        return true;
    L7:
        return super.onKeyDown(r2, r3);
    }

    public void start(CPAdResponse r3, int r4, long r5, String r7, boolean r8, int r9, int r10, int r11) {
        InterstitialView r0 = new InterstitialView(this.context);
        this.interstitialView = r0;
        r0.setCpAdResponse(r3);
        this.interstitialView.setmOrientation(r4);
        this.interstitialView.setAdSourceId(r7);
        this.interstitialView.setInterstitial(r8);
        this.interstitialView.setTimeStamp(r5);
        this.interstitialView.setDirection(r11);
        this.interstitialView.setmScreenWidth(r9);
        this.interstitialView.setmScreenHeight(r10);
        this.interstitialView.setOnViewFinish(new a(this, r3, r7));
        this.interstitialView.initView();
    }
}
