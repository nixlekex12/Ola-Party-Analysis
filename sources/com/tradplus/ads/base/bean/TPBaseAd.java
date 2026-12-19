package com.tradplus.ads.base.bean;

import android.view.View;
import android.view.ViewGroup;
import com.tradplus.ads.base.adapter.TPShowAdapterListener;
import com.tradplus.ads.base.adapter.nativead.TPNativeAdView;
import com.tradplus.ads.base.adapter.nativead.TPNativeStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class TPBaseAd {
    protected ArrayList<String> downloadImgUrls;
    protected List<Object> drawAdObject;
    private boolean hasShown;
    protected TPShowAdapterListener mShowListener;

    public TPBaseAd() {
        this.downloadImgUrls = new ArrayList();
        this.drawAdObject = new ArrayList();
        this.hasShown = false;
    }

    public void beforeRender(ViewGroup r1) {
    }

    public abstract void clean();

    public abstract ViewGroup getCustomAdContainer();

    public ArrayList<String> getDownloadImgUrls() {
        return this.downloadImgUrls;
    }

    public abstract List<View> getMediaViews();

    public abstract int getNativeAdType();

    public TPNativeStream getNativeStream() {
        return null;
    }

    public abstract Object getNetworkObj();

    public abstract View getRenderView();

    public abstract TPNativeAdView getTPNativeView();

    public List<Object> getUnifiedDrawAdData() {
        return this.drawAdObject;
    }

    public boolean hasShown() {
        return this.hasShown;
    }

    public void onPause() {
    }

    public void onResume() {
    }

    public void onStop() {
    }

    public void pause() {
    }

    public void registerClickAfterRender(ViewGroup r1, ArrayList<View> r2) {
    }

    public abstract void registerClickView(ViewGroup r1, ArrayList<View> r2);

    public void registerFriendlyObstruction(View r1, int r2, String r3) {
    }

    public void resume() {
    }

    public final void setAdShowListener(TPShowAdapterListener r1) {
        this.mShowListener = r1;
    }

    public void setAdShown() {
        this.hasShown = true;
    }

    public void setNetworkExtObj(Object r1) {
    }

    public void start() {
    }

    public void unregisterAllFriendlyObstructions() {
    }
}
