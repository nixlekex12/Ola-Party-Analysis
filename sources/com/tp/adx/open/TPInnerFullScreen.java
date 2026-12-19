package com.tp.adx.open;

import com.tp.adx.sdk.InnerFullScreenMgr;
import com.tp.adx.sdk.common.InnerTaskManager;

/* JADX INFO: loaded from: classes4.dex */
public class TPInnerFullScreen {
    private InnerFullScreenMgr innerFullScreenMgr;

    public TPInnerFullScreen(String r2, String r3) {
        this.innerFullScreenMgr = new InnerFullScreenMgr(r2, r3);
    }

    public static /* synthetic */ InnerFullScreenMgr access$000(TPInnerFullScreen r0) {
        return r0.innerFullScreenMgr;
    }

    public boolean isReady() {
        return this.innerFullScreenMgr.isReady();
    }

    public void loadAd() {
        InnerTaskManager.getInstance().runNormalTask(new AnonymousClass1(this));
    }

    public void setAdListener(TPInnerAdListener r2) {
        this.innerFullScreenMgr.setAdListener(r2);
    }

    public void setAdOptions(TPAdOptions r2) {
        this.innerFullScreenMgr.setAdOption(r2);
    }

    public void show() {
        this.innerFullScreenMgr.show();
    }
}
