package com.tradplus.ads.open.nativead;

import android.content.Context;
import android.view.ViewGroup;
import com.tradplus.ads.base.common.TPTaskManager;
import com.tradplus.ads.mgr.autoload.AutoLoadManager;
import com.tradplus.ads.mgr.nativead.NativeMgr;
import com.tradplus.ads.mgr.nativead.TPCustomNativeAd;
import com.tradplus.ads.open.DownloadListener;
import com.tradplus.ads.open.LoadAdEveryLayerListener;
import com.tradplus.ads.open.LoadFailedListener;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class TPNative {
    private NativeAdListener a;
    private NativeMgr b;

    class a implements Runnable {
        final /* synthetic */ ViewGroup a;
        final /* synthetic */ int b;
        final /* synthetic */ TPNative c;

        a(TPNative r1, ViewGroup r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            TPNative.a(this.c).showAd(this.a, this.b);
        }
    }

    class b implements Runnable {
        final /* synthetic */ ViewGroup a;
        final /* synthetic */ int b;
        final /* synthetic */ String c;
        final /* synthetic */ TPNative d;

        b(TPNative r1, ViewGroup r2, int r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            TPNative.a(this.d).showAd(this.a, this.b, this.c);
        }
    }

    class c implements Runnable {
        final /* synthetic */ ViewGroup a;
        final /* synthetic */ TPNativeAdRender b;
        final /* synthetic */ String c;
        final /* synthetic */ TPNative d;

        c(TPNative r1, ViewGroup r2, TPNativeAdRender r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            TPNative.a(this.d).showAd(this.a, this.b, this.c);
        }
    }

    public TPNative(Context r2, String r3) {
        this.b = new NativeMgr(r2, r3);
        AutoLoadManager.getInstance().setNativeAutoLoad(r3, this);
    }

    static /* synthetic */ NativeMgr a(TPNative r0) {
        return r0.b;
    }

    public boolean entryAdScenario(String r2) {
        return this.b.entryAdScenario(r2);
    }

    public int getLoadedCount() {
        NativeMgr r0 = this.b;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getLoadedCount();
    }

    public NativeMgr getMgr() {
        return this.b;
    }

    public TPCustomNativeAd getNativeAd() {
        return this.b.getNativeAd();
    }

    public boolean isReady() {
        NativeMgr r0 = this.b;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.isReady();
    }

    public void loadAd() {
        this.b.loadAd(this.a, 6, 0.0f);
    }

    public void loadAd(float r4) {
        this.b.loadAd(this.a, 6, r4);
    }

    public void onDestroy() {
        this.b.onDestroy();
        this.a = null;
    }

    public void onPause() {
        NativeMgr r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.onPause();
    }

    public void onResume() {
        NativeMgr r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.onResume();
    }

    public void reloadAd() {
        NativeMgr r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.reload();
    }

    public void setAdListener(NativeAdListener r2) {
        this.a = r2;
        this.b.setAdListener(r2);
    }

    public void setAdSize(int r2, int r3) {
        this.b.setAdSize(r2, r3);
    }

    public void setAllAdLoadListener(LoadAdEveryLayerListener r2) {
        this.b.setAllAdLoadListener(r2);
    }

    public void setAutoLoadCallback(boolean r2) {
        NativeMgr r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setAutoLoadCallback(r2);
    }

    public void setCacheNumber(int r2) {
        NativeMgr r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setCacheNumber(r2);
    }

    public void setCustomParams(Map<String, Object> r2) {
        this.b.setCustomParams(r2);
    }

    public void setCustomShowData(Map<String, Object> r2) {
        NativeMgr r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setCustomShowData(r2);
    }

    public void setDownloadListener(DownloadListener r2) {
        this.b.setDownloadListener(r2);
    }

    public void setLoadFailedListener(LoadFailedListener r2) {
        this.b.setLoadFailedListener(r2);
    }

    public void setNetworkExtObj(Object r2) {
        NativeMgr r0 = this.b;
        if (r0 == null) goto L6;
        r0.setNetworkExtObj(r2);
        return;
    }

    public void showAd(ViewGroup r3, int r4) {
        TPTaskManager.getInstance().runOnMainThread(new a(this, r3, r4));
    }

    public void showAd(ViewGroup r3, int r4, String r5) {
        TPTaskManager.getInstance().runOnMainThread(new b(this, r3, r4, r5));
    }

    public void showAd(ViewGroup r3, TPNativeAdRender r4, String r5) {
        TPTaskManager.getInstance().runOnMainThread(new c(this, r3, r4, r5));
    }
}
