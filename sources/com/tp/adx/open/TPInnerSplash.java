package com.tp.adx.open;

import android.view.View;
import com.google.gson.e;
import com.tp.adx.sdk.InnerSplashMgr;
import com.tp.adx.sdk.common.InnerTaskManager;

/* JADX INFO: loaded from: classes4.dex */
public class TPInnerSplash {
    private InnerSplashMgr innerSplashMgr;

    public TPInnerSplash(String r2, String r3) {
        this.innerSplashMgr = new InnerSplashMgr(r2, r3);
    }

    public static /* synthetic */ InnerSplashMgr access$000(TPInnerSplash r0) {
        return r0.innerSplashMgr;
    }

    public String getBidCn() {
        Object r0 = this.innerSplashMgr.getBidCn();
        if (r0 != null) goto L7;
        return null;
    L7:
        return new e().u(r0);
    }

    public TPInnerNativeAd getInnerNativeAd() {
        return this.innerSplashMgr.getNativeAd();
    }

    public View getSplashView() {
        return this.innerSplashMgr.getSplashView();
    }

    public boolean isReady() {
        return this.innerSplashMgr.isReady();
    }

    public void loadAd() {
        InnerTaskManager.getInstance().runNormalTask(new AnonymousClass1(this));
    }

    public void onDestroy() {
        this.innerSplashMgr.onDestroy();
    }

    public void setAdListener(TPInnerAdListener r2) {
        this.innerSplashMgr.setAdListener(r2);
    }

    public void setAdOptions(TPAdOptions r2) {
        this.innerSplashMgr.setAdOption(r2);
    }
}
