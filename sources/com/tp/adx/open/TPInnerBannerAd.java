package com.tp.adx.open;

import android.content.Context;
import android.widget.FrameLayout;
import com.tp.adx.sdk.InnerBannerMgr;
import com.tp.adx.sdk.common.InnerTaskManager;

/* JADX INFO: loaded from: classes4.dex */
public class TPInnerBannerAd extends FrameLayout {
    private InnerBannerMgr innerBannerMgr;

    public TPInnerBannerAd(Context r1, String r2, String r3) {
        super(r1);
        this.innerBannerMgr = new InnerBannerMgr(r2, this, r3);
    }

    public static /* synthetic */ InnerBannerMgr access$000(TPInnerBannerAd r0) {
        return r0.innerBannerMgr;
    }

    public void loadAd() {
        InnerTaskManager.getInstance().runNormalTask(new AnonymousClass1(this));
    }

    public void needPrivacyIcon(boolean r2) {
        this.innerBannerMgr.needPrivacyIcon(r2);
    }

    public void onDestroy() {
        this.innerBannerMgr.onDestroy();
    }

    public void setAdListener(TPInnerAdListener r2) {
        this.innerBannerMgr.setAdListener(r2);
    }

    public void setAdOptions(TPAdOptions r2) {
        this.innerBannerMgr.setAdOption(r2);
    }

    public void showAd() {
        InnerTaskManager.getInstance().runOnMainThread(new AnonymousClass2(this));
    }
}
