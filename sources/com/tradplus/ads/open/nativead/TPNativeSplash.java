package com.tradplus.ads.open.nativead;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.FrameLayout;
import com.tradplus.ads.base.bean.TPBaseAd;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.ads.mgr.nativead.NativeSplashMgr;
import com.tradplus.ads.open.DownloadListener;
import com.tradplus.ads.open.LoadAdEveryLayerListener;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class TPNativeSplash extends FrameLayout {
    private NativeSplashAdListener a;
    private LoadAdEveryLayerListener b;
    private NativeSplashMgr c;
    private TPNativeAdRender d;
    private Object e;
    private boolean f;
    private boolean g;
    private HashMap<String, Object> h;
    private DownloadListener i;

    public TPNativeSplash(Context r1) {
        super(r1);
        this.f = false;
        this.g = true;
        this.h = new HashMap();
    }

    public TPNativeSplash(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.f = false;
        this.g = true;
        this.h = new HashMap();
    }

    public TPNativeSplash(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.f = false;
        this.g = true;
        this.h = new HashMap();
    }

    public void closeAutoShow() {
        this.f = true;
    }

    public TPBaseAd getBannerAd() {
        NativeSplashMgr r0 = this.c;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.getNativeSplashAd();
    }

    public TPNativeAdRender getNativeAdRender() {
        return this.d;
    }

    public boolean isReady() {
        NativeSplashMgr r0 = this.c;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.isReady();
    }

    public void loadAd(String r2) {
        loadAd(r2, 0.0f);
    }

    public void loadAd(String r4, float r5) {
        if (this.c != null) goto L5;
        this.c = new NativeSplashMgr(getContext(), r4, this);
    L5:
        this.c.setDownloadListener(this.i);
        LoadAdEveryLayerListener r6 = this.b;
        if (r6 == null) goto L9;
        this.c.setAllAdLoadListener(r6);
    L9:
        if (this.h.isEmpty() == true) goto L11;
        Log.i("setCustomParams", "hashMap : " + this.h);
        this.c.setCustomParams(this.h);
    L11:
        Object r7 = this.e;
        if (r7 == null) goto L14;
        this.c.setNetworkExtObj(r7);
    L14:
        this.c.loadAd(this.f, this.a, 6, r5);
    }

    public void onDestroy() {
        NativeSplashMgr r0 = this.c;
        if (r0 == null) goto L5;
        r0.onDestroy();
    L5:
        this.a = null;
        this.b = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LogUtil.ownShow("onDetachedFromWindow:", "TradPlus");
        NativeSplashMgr r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.g == false) goto L9;
        r0.onDestroy();
        return;
    }

    public void onPause() {
        NativeSplashMgr r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.onPause();
    }

    public void onResume() {
        NativeSplashMgr r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.onResume();
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int r1) {
        super.onWindowVisibilityChanged(r1);
    }

    public void setAdListener(NativeSplashAdListener r2) {
        this.a = r2;
        NativeSplashMgr r0 = this.c;
        if (r0 == null) goto L6;
        r0.setAdListener(r2);
        return;
    }

    public void setAllAdLoadListener(LoadAdEveryLayerListener r2) {
        this.b = r2;
        NativeSplashMgr r0 = this.c;
        if (r0 == null) goto L6;
        r0.setAllAdLoadListener(r2);
        return;
    }

    public void setAutoDestroy(boolean r1) {
        this.g = r1;
    }

    public void setAutoLoadCallback(boolean r2) {
        NativeSplashMgr r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setAutoLoadCallback(r2);
    }

    public void setCustomParams(Map<String, Object> r2) {
        if (r2.isEmpty() == true) goto L6;
        this.h.putAll(r2);
        return;
    }

    public void setCustomShowData(Map<String, Object> r2) {
        NativeSplashMgr r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setCustomShowData(r2);
    }

    public void setDownloadListener(DownloadListener r1) {
        this.i = r1;
    }

    public void setNativeAdRender(TPNativeAdRender r1) {
        this.d = r1;
    }

    public void setNetworkExtObj(Object r2) {
        this.e = r2;
        NativeSplashMgr r0 = this.c;
        if (r0 == null) goto L6;
        r0.setNetworkExtObj(r2);
        return;
    }

    @Override // android.view.View
    public void setVisibility(int r1) {
        super.setVisibility(r1);
    }

    public void showAd() {
        NativeSplashMgr r0 = this.c;
        if (r0 == null) goto L6;
        r0.safeShowAd();
        return;
    }
}
