package com.tradplus.ads.open.nativead;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.tradplus.ads.base.bean.TPBaseAd;
import com.tradplus.ads.common.util.CustomLogUtils;
import com.tradplus.ads.mgr.nativead.NativeBannerMgr;
import com.tradplus.ads.open.DownloadListener;
import com.tradplus.ads.open.LoadAdEveryLayerListener;
import com.tradplus.ads.open.banner.BannerAdListener;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class TPNativeBanner extends FrameLayout {
    private BannerAdListener a;
    private LoadAdEveryLayerListener b;
    private NativeBannerMgr c;
    private Object d;
    private TPNativeAdRender e;
    private HashMap<String, Object> f;
    private boolean g;
    private boolean h;
    private DownloadListener i;
    private boolean j;

    public TPNativeBanner(Context r2) {
        super(r2);
        this.f = new HashMap();
        this.g = false;
        this.h = true;
        this.j = false;
    }

    public TPNativeBanner(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.f = new HashMap();
        this.g = false;
        this.h = true;
        this.j = false;
    }

    public TPNativeBanner(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.f = new HashMap();
        this.g = false;
        this.h = true;
        this.j = false;
    }

    public void closeAutoShow() {
        this.g = true;
    }

    public boolean entryAdScenario(String r2) {
        NativeBannerMgr r0 = this.c;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.entryAdScenario(r2);
    }

    public TPBaseAd getBannerAd() {
        NativeBannerMgr r0 = this.c;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.getBannerAd();
    }

    public NativeBannerMgr getMgr() {
        return this.c;
    }

    public TPNativeAdRender getNativeAdRender() {
        return this.e;
    }

    public boolean isOpenAutoRefresh() {
        if (this.c != null) goto L6;
        return false;
    L6:
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.IS_OPEN_REFRESH, " : " + this.c.isOpenAutoRefresh());
        return this.c.isOpenAutoRefresh();
    }

    public boolean isReady() {
        NativeBannerMgr r0 = this.c;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.isReady();
    }

    public void loadAd(String r3) {
        loadAd(r3, "", 0.0f);
    }

    public void loadAd(String r2, String r3) {
        loadAd(r2, r3, 0.0f);
    }

    public void loadAd(String r8, String r9, float r10) {
        if (this.c != null) goto L5;
        this.c = new NativeBannerMgr(getContext(), r8, this);
    L5:
        this.c.setDownloadListener(this.i);
        LoadAdEveryLayerListener r11 = this.b;
        if (r11 == null) goto L9;
        this.c.setAllAdLoadListener(r11);
    L9:
        if (this.f.isEmpty() == true) goto L11;
        Log.i("setCustomParams", "hashMap : " + this.f);
        this.c.setCustomParams(this.f);
    L11:
        Object r12 = this.d;
        if (r12 == null) goto L14;
        this.c.setNetworkExtObj(r12);
    L14:
        this.c.setAutoLoadCallback(this.j);
        this.c.loadAd(this.g, r9, this.a, 6, r10);
    }

    public void onDestroy() {
        NativeBannerMgr r0 = this.c;
        if (r0 == null) goto L5;
        r0.onDestroy();
    L5:
        this.a = null;
        this.b = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        NativeBannerMgr r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.h == false) goto L9;
        r0.adapterRelease();
        return;
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View r1, int r2) {
        super.onVisibilityChanged(r1, r2);
        NativeBannerMgr r3 = this.c;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r2 != 0) goto L8;
        r3.bannerVisibleChange();
        return;
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int r2) {
        super.onWindowVisibilityChanged(r2);
        NativeBannerMgr r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r2 != 0) goto L8;
        r0.bannerVisibleChange();
        return;
    }

    public void setAdListener(BannerAdListener r2) {
        this.a = r2;
        NativeBannerMgr r0 = this.c;
        if (r0 == null) goto L6;
        r0.setAdListener(r2);
        return;
    }

    public void setAllAdLoadListener(LoadAdEveryLayerListener r2) {
        this.b = r2;
        NativeBannerMgr r0 = this.c;
        if (r0 == null) goto L6;
        r0.setAllAdLoadListener(r2);
        return;
    }

    public void setAutoDestroy(boolean r1) {
        this.h = r1;
    }

    public void setAutoLoadCallback(boolean r1) {
        this.j = r1;
    }

    public void setCustomParams(Map<String, Object> r2) {
        if (r2.isEmpty() == true) goto L6;
        this.f.putAll(r2);
        return;
    }

    public void setCustomShowData(Map<String, Object> r2) {
        NativeBannerMgr r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setCustomShowData(r2);
    }

    public void setDownloadListener(DownloadListener r1) {
        this.i = r1;
    }

    public void setNativeAdRender(TPNativeAdRender r1) {
        this.e = r1;
    }

    public void setNetworkExtObj(Object r2) {
        this.d = r2;
        NativeBannerMgr r0 = this.c;
        if (r0 == null) goto L6;
        r0.setNetworkExtObj(r2);
        return;
    }

    public void showAd() {
        showAd("");
    }

    public void showAd(String r2) {
        NativeBannerMgr r0 = this.c;
        if (r0 == null) goto L6;
        r0.safeShowAd(r2);
        return;
    }
}
