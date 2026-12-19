package com.tp.adx.open;

import android.view.ViewGroup;
import com.tp.ads.a;
import com.tp.adx.sdk.InnerMediaVideoMgr;
import com.tp.adx.sdk.common.InnerTaskManager;

/* JADX INFO: loaded from: classes4.dex */
public class TPInnerMediaVideo {
    private InnerMediaVideoMgr innerMediaVideoMgr;

    public TPInnerMediaVideo(String r2, String r3) {
        this.innerMediaVideoMgr = new InnerMediaVideoMgr(r2, r3);
    }

    public static /* synthetic */ InnerMediaVideoMgr access$000(TPInnerMediaVideo r0) {
        return r0.innerMediaVideoMgr;
    }

    public a.InterfaceC0633a getVideoCallback() {
        return this.innerMediaVideoMgr.getInnerVideoAdPlayerCallback();
    }

    public boolean isReady() {
        return this.innerMediaVideoMgr.isReady();
    }

    public void loadAd() {
        InnerTaskManager.getInstance().runNormalTask(new AnonymousClass1(this));
    }

    public void onDestroy() {
        this.innerMediaVideoMgr.stop();
    }

    public void onPause() {
        this.innerMediaVideoMgr.pause();
    }

    public void onResume() {
        this.innerMediaVideoMgr.start();
    }

    public void setAdContainerView(ViewGroup r2) {
        this.innerMediaVideoMgr.setAdContainerView(r2);
    }

    public void setAdListener(TPInnerAdListener r2) {
        this.innerMediaVideoMgr.setAdListener(r2);
    }

    public void setAdOptions(TPAdOptions r2) {
        this.innerMediaVideoMgr.setAdOption(r2);
    }

    public void setDetailLayoutId(String r2) {
        this.innerMediaVideoMgr.setDetailLayoutId(r2);
    }

    public void setInnerVideoAdPlayer(a r2) {
        this.innerMediaVideoMgr.setInnerVideoAdPlayer(r2);
    }

    public void setPreload(boolean r2) {
        this.innerMediaVideoMgr.setPreload(r2);
    }

    public void start() {
        this.innerMediaVideoMgr.start();
    }
}
