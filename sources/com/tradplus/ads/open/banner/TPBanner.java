package com.tradplus.ads.open.banner;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.tradplus.ads.base.bean.TPBaseAd;
import com.tradplus.ads.common.util.CustomLogUtils;
import com.tradplus.ads.mgr.banner.BannerMgr;
import com.tradplus.ads.open.DownloadListener;
import com.tradplus.ads.open.LoadAdEveryLayerListener;
import com.tradplus.ads.open.LoadFailedListener;
import com.tradplus.ads.open.nativead.TPNativeAdRender;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class TPBanner extends FrameLayout {
    private BannerAdListener a;
    private LoadAdEveryLayerListener b;
    private BannerMgr c;
    private Object d;
    private HashMap<String, Object> e;
    private boolean f;
    private boolean g;
    private boolean h;
    private TPNativeAdRender i;
    private LoadFailedListener j;
    private DownloadListener k;

    public TPBanner(Context r2) {
        super(r2);
        this.e = new HashMap();
        this.f = false;
        this.g = true;
        this.h = false;
    }

    public TPBanner(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.e = new HashMap();
        this.f = false;
        this.g = true;
        this.h = false;
    }

    public TPBanner(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.e = new HashMap();
        this.f = false;
        this.g = true;
        this.h = false;
    }

    public void closeAutoShow() {
        this.f = true;
    }

    public boolean entryAdScenario(String r2) {
        BannerMgr r0 = this.c;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.entryAdScenario(r2);
    }

    public TPBaseAd getBannerAd() {
        BannerMgr r0 = this.c;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.getBannerAd();
    }

    public BannerMgr getMgr() {
        return this.c;
    }

    public TPNativeAdRender getNativeAdRender() {
        return this.i;
    }

    public boolean isOpenAutoRefresh() {
        if (this.c != null) goto L6;
        return false;
    L6:
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.IS_OPEN_REFRESH, " : " + this.c.isOpenAutoRefresh());
        return this.c.isOpenAutoRefresh();
    }

    public boolean isReady() {
        BannerMgr r0 = this.c;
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
        this.c = new BannerMgr(getContext(), r8, this);
    L5:
        this.c.setDownloadListener(this.k);
        LoadAdEveryLayerListener r11 = this.b;
        if (r11 == null) goto L8;
        this.c.setAllAdLoadListener(r11);
    L8:
        LoadFailedListener r12 = this.j;
        if (r12 == null) goto L12;
        this.c.setLoadFailedListener(r12);
    L12:
        if (this.e.isEmpty() == true) goto L14;
        Log.i("setCustomParams", "hashMap : " + this.e);
        this.c.setCustomParams(this.e);
    L14:
        Object r13 = this.d;
        if (r13 == null) goto L17;
        this.c.setNetworkExtObj(r13);
    L17:
        this.c.setAutoLoadCallback(this.h);
        this.c.loadAd(this.f, r9, this.a, 6, r10);
    }

    public void onDestroy() {
        BannerMgr r0 = this.c;
        if (r0 == null) goto L5;
        r0.onDestroy();
    L5:
        this.i = null;
        this.a = null;
        this.b = null;
        this.j = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        BannerMgr r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.g == false) goto L9;
        r0.adapterRelease();
        return;
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View r1, int r2) {
        super.onVisibilityChanged(r1, r2);
        BannerMgr r3 = this.c;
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
        BannerMgr r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r2 != 0) goto L8;
        r0.bannerVisibleChange();
        return;
    }

    public void setAdListener(BannerAdListener r2) {
        this.a = r2;
        BannerMgr r0 = this.c;
        if (r0 == null) goto L6;
        r0.setAdListener(r2);
        return;
    }

    public void setAllAdLoadListener(LoadAdEveryLayerListener r2) {
        this.b = r2;
        BannerMgr r0 = this.c;
        if (r0 == null) goto L6;
        r0.setAllAdLoadListener(r2);
        return;
    }

    public void setAutoDestroy(boolean r1) {
        this.g = r1;
    }

    public void setAutoLoadCallback(boolean r1) {
        this.h = r1;
    }

    public void setCustomParams(Map<String, Object> r2) {
        if (r2.isEmpty() == true) goto L6;
        this.e.putAll(r2);
        return;
    }

    public void setCustomShowData(Map<String, Object> r2) {
        BannerMgr r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setCustomShowData(r2);
    }

    public void setDownloadListener(DownloadListener r1) {
        this.k = r1;
    }

    public void setLoadFailedListener(LoadFailedListener r1) {
        this.j = r1;
    }

    public void setNativeAdRender(TPNativeAdRender r1) {
        this.i = r1;
    }

    public void setNetworkExtObj(Object r2) {
        this.d = r2;
        BannerMgr r0 = this.c;
        if (r0 == null) goto L6;
        r0.setNetworkExtObj(r2);
        return;
    }

    public void showAd() {
        showAd("");
    }

    public void showAd(String r2) {
        BannerMgr r0 = this.c;
        if (r0 == null) goto L6;
        r0.safeShowAd(r2);
        return;
    }
}
