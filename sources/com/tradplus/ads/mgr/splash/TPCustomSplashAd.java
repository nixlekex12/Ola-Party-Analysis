package com.tradplus.ads.mgr.splash;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.adapter.interstitial.TPInterstitialAdapter;
import com.tradplus.ads.base.adapter.nativead.TPNativeAdapter;
import com.tradplus.ads.base.adapter.splash.TPSplashAdapter;
import com.tradplus.ads.base.bean.TPAdInfo;
import com.tradplus.ads.base.bean.TPBaseAd;
import com.tradplus.ads.base.common.TPTaskManager;
import com.tradplus.ads.base.common.Util;
import com.tradplus.ads.base.config.ConfigLoadManager;
import com.tradplus.ads.base.filter.FrequencyUtils;
import com.tradplus.ads.base.network.response.ConfigResponse;
import com.tradplus.ads.common.util.CustomLogUtils;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.ads.common.util.ResourceUtils;
import com.tradplus.ads.core.cache.AdCache;
import com.tradplus.ads.core.track.DownloadAdListener;
import com.tradplus.ads.core.track.LoadAdListener;
import com.tradplus.ads.core.track.LoadLifecycleCallback;
import com.tradplus.ads.core.track.ShowAdListener;
import com.tradplus.ads.mgr.autoload.AutoLoadManager;
import com.tradplus.ads.mgr.nativead.TPNativeAdRenderImpl;
import com.tradplus.ads.mgr.nativead.views.CountDownView;
import com.tradplus.ads.open.nativead.TPNativeAdRender;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class TPCustomSplashAd {
    private AdCache a;
    private String b;
    private LoadAdListener c;
    private Map<String, Object> d;
    private Object e;
    private TPNativeAdRender f;
    private ViewGroup g;

    class a implements Runnable {
        final /* synthetic */ ViewGroup a;
        final /* synthetic */ String b;
        final /* synthetic */ TPCustomSplashAd c;

        a(TPCustomSplashAd r1, ViewGroup r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            TPCustomSplashAd.a(this.c, this.a, this.b);     // Catch: Throwable -> L4
            return;
        }
    }

    public TPCustomSplashAd(String r2, AdCache r3, LoadAdListener r4, ViewGroup r5) {
        this.e = null;
        this.a = r3;
        this.b = r2;
        this.c = r4;
        this.g = r5;
    }

    private LoadLifecycleCallback a(AdCache r3) {
        if (r3 == null) goto L8;
        if (r3.getCallback() == null) goto L8;
        r3.getCallback().refreshListener(this.c);
        return r3.getCallback();
    L8:
        return new LoadLifecycleCallback(this.b, this.c);
    }

    private void a(ViewGroup r9, String r10) {
        if (FrequencyUtils.getInstance().needShowAd(this.b) == true) goto L6;
        LoadLifecycleCallback r11 = new LoadLifecycleCallback(this.b, this.c);
        r11.showAdStart(null, r10);
        r11.showAdEnd(null, r10, "4");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.b + " frequency limited");
        return;
    L6:
        LoadLifecycleCallback r0 = a(this.a);
        r0.showAdStart(this.a, r10);
        AdCache r2 = this.a;
        if (r2 != null) goto L10;
        r0.showAdEnd(null, r10, "5", "cache is null");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.b + ", No Ad Ready 没有可用广告");
        return;
    L10:
        TPBaseAdapter r3 = r2.getAdapter();
        if ((r3 instanceof TPSplashAdapter) == false) goto L13;
    L18:
        r3.setCustomShowData(this.d);
        Object r1 = this.e;
        if (r1 == null) goto L22;
        r3.setNetworkExtObj(r1);
    L22:
        if ((r3 instanceof TPSplashAdapter) == false) goto L25;
        b(r3, r0, this.a, r9, r10);
    L28:
        r0.showAdEnd(this.a, r10, "1");
        FrequencyUtils.getInstance().addFrequencyShowCount(this.b);
        Util.printLongStringLog("TPSplash", ConfigLoadManager.getInstance().getCurrentConfig(this.b));
        return;
    L25:
        if ((r3 instanceof TPInterstitialAdapter) == false) goto L27;
        a(r3, r0, this.a, r10);
        goto L28
    L27:
        a(r3, r0, this.a, r9, r10);
        goto L28
    L13:
        if ((r3 instanceof TPNativeAdapter) == true) goto L18;
        if ((r3 instanceof TPInterstitialAdapter) == true) goto L18;
        r0.showAdEnd(this.a, r10, "104", "cache is not splash");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.b + " cache is not splash");
    }

    private void a(TPBaseAdapter r7, LoadLifecycleCallback r8, AdCache r9, ViewGroup r10, String r11) {
        Context r0 = GlobalTradPlus.getInstance().getContext();
        TPBaseAd r1 = r9.getAdObj();
        r1.setAdShowListener(new ShowAdListener(r8, r7, r11));
        if (r10 != null) goto L5;
        r10 = this.g;
    L5:
        r1.beforeRender(r10);
        LayoutInflater r12 = (LayoutInflater) r0.getSystemService("layout_inflater");
        TPNativeAdRender r2 = this.f;
        View r3 = null;
        if (r2 == null) goto L42;
    L41:
    L24:
        e = move-exception;
        e.printStackTrace();
    L26:
        if (r3 != null) goto L29;
        r8.showAdEnd(r9, r11, "102", "layout view is null");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.b + " layout view is null");
        return;
    L29:
        r10.removeAllViews();
        ViewGroup r13 = r1.getCustomAdContainer();
        if (r3.getParent() == null) goto L32;
        ((ViewGroup) r3.getParent()).removeView(r3);
    L32:
        FrameLayout.LayoutParams r14 = new FrameLayout.LayoutParams(-1, -1);
        r14.gravity = 17;
        if (r13 != null) goto L35;
        r10.addView(r3, r14);
    L39:
        r1.registerClickAfterRender(r10, r2.getClickViews());
        return;
    L35:
        if (r13.getParent() == null) goto L37;
        ((ViewGroup) r13.getParent()).removeView(r13);
    L37:
        r13.addView(r3);
        r10.addView(r13, r14);
        goto L39
    L13:
        if (r1.getNativeAdType() != 0) goto L17;
        CountDownView r15 = new CountDownView(r0, 0);     // Catch: Exception -> L24
        View r4 = r2.renderAdView(r1.getTPNativeView());     // Catch: Exception -> L24
        a(r1, r4, r2);     // Catch: Exception -> L24
    L19:
        r3 = r15.setRenderAdView(r4, this.b, r9, r8);     // Catch: Exception -> L24
        goto L26
    L17:
        if (r1.getNativeAdType() != 1) goto L21;
        r15 = new CountDownView(r0, 1);     // Catch: Exception -> L24
        r4 = r1.getRenderView();     // Catch: Exception -> L24
        goto L19
    L21:
        if (r1.getNativeAdType() != 2) goto L26;
        r3 = r1.getMediaViews().get(0);     // Catch: Exception -> L24
        goto L26
    L42:
        r2 = new TPNativeAdRenderImpl(r0, (ViewGroup) r12.inflate(ResourceUtils.getLayoutIdByName(r0, "tp_native_splash_ad"), null));     // Catch: Exception -> L9
    L9:
        e = move-exception;
        e.printStackTrace();
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.b + " layout inflate exception");
    }

    private void a(TPBaseAdapter r3, LoadLifecycleCallback r4, AdCache r5, String r6) {
        TPInterstitialAdapter r0 = (TPInterstitialAdapter) r3;
        if (r0.isReady() == true) goto L6;
        r4.showAdEnd(r5, r6, "5");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.b + " not ready");
        AutoLoadManager.getInstance().isReadyFailed(this.b, 3);
        return;
    L6:
        r0.setShowListener(new ShowAdListener(r4, r3, r6));
        r0.setDownloadListener(new DownloadAdListener(r4, r3));
        r0.showAd();
    }

    private void a(TPBaseAd r3, View r4, TPNativeAdRender r5) {
        if (r5.getCallToActionView() == null) goto L6;
        r5.getCallToActionView().setTag("tp_action");
    L6:
        if (r5.getIconView() == null) goto L9;
        r5.getIconView().setTag("tp_icon");
    L9:
        if (r5.getImageView() == null) goto L12;
        r5.getImageView().setTag("tp_image");
    L12:
        if (r5.getTitleView() == null) goto L15;
        r5.getTitleView().setTag("tp_title");
    L15:
        if (r5.getSubTitleView() == null) goto L18;
        r5.getSubTitleView().setTag("tp_subtitle");
    L18:
        if (r5.getAdChoicesContainer() == null) goto L21;
        r5.getAdChoicesContainer().setTag("tp_adchoices");
    L21:
        if (r5.getAdChoiceView() == null) goto L23;
        r5.getAdChoiceView().setTag("tp_adchoices_image");
    L23:
        if (r4 == null) goto L26;
        r3.registerClickView((ViewGroup) r4, r5.getClickViews());
        return;
    }

    static /* synthetic */ void a(TPCustomSplashAd r0, ViewGroup r1, String r2) {
        r0.a(r1, r2);
    }

    private void b(TPBaseAdapter r6, LoadLifecycleCallback r7, AdCache r8, ViewGroup r9, String r10) {
        TPSplashAdapter r0 = (TPSplashAdapter) r6;
        ViewGroup r1 = r0.mAdContainerView;
        r6.setDownloadListener(new DownloadAdListener(r7, r6));
        if (r6.isReady() == true) goto L6;
        r7.showAdEnd(r8, r10, "5");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.b + " not ready");
        AutoLoadManager.getInstance().isReadyFailed(this.b, 3);
        return;
    L6:
        if (r1 != null) goto L10;
        r7.showAdEnd(r8, r10, "5", "container view is null");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.b + " container view is null");
        AutoLoadManager.getInstance().isReadyFailed(this.b, 3);
        return;
    L10:
        if (r1.getChildCount() <= 0) goto L12;
        r1.removeAllViews();
    L12:
        if (r9 != null) goto L14;
    L17:
        r0.setShowListener(new ShowAdListener(r7, r0, r10));
        r0.setDownloadListener(new DownloadAdListener(r7, r6));
        r0.showAd();
        return;
    L14:
        if (r1.getParent() == null) goto L16;
        ((ViewGroup) r1.getParent()).removeView(r1);
    L16:
        r1.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        r9.addView(r1);
        goto L17
    }

    public TPBaseAdapter getCustomAdapter() {
        AdCache r0 = this.a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getAdapter();
    }

    public String getCustomNetworkId() {
        AdCache r0 = this.a;
        if (r0 != null) goto L6;
        return null;
    L6:
        if (r0.getAdapter() != null) goto L9;
        return null;
    L9:
        return this.a.getAdapter().getNetworkId();
    }

    public String getCustomNetworkName() {
        AdCache r0 = this.a;
        if (r0 != null) goto L6;
        return null;
    L6:
        if (r0.getAdapter() != null) goto L9;
        return null;
    L9:
        return this.a.getAdapter().getNetworkName();
    }

    public Map<String, Object> getCustomShowData() {
        return this.d;
    }

    public Object getSplashAd() {
        AdCache r0 = this.a;
        if (r0 != null) goto L5;
        return null;
    L5:
        TPBaseAdapter r1 = r0.getAdapter();
        if (r1 != null) goto L9;
        return null;
    L9:
        return r1.getNetworkObjectAd();
    }

    public TPAdInfo getTPAdInfo() {
        if (getCustomAdapter() == null) goto L8;
        AdCache r0 = this.a;
        if (r0 == null) goto L10;
        r0.getCallback();
        return new TPAdInfo(this.b, getCustomAdapter());
    L10:
        return null;
    L8:
        return null;
    }

    public boolean isAdxNetwork() {
        TPBaseAdapter r0 = getCustomAdapter();
        if (r0 != null) goto L5;
        return false;
    L5:
        ConfigResponse.WaterfallBean r1 = r0.getWaterfallBean();
        if (r1 != null) goto L9;
        return false;
    L9:
        if (r1.getIs_adx() != 1) goto L12;
        return true;
    L12:
        return false;
    }

    public void onDestroy() {
        AdCache r0 = this.a;
        if (r0 != null) goto L9;
    L6:
        this.b = null;
        this.a = null;
        LogUtil.ownShow("onDestroy:" + this.b);
        return;
    L9:
        r0.getAdObj().clean();     // Catch: Exception -> L8
        goto L6
    }

    public void onPause() {
        AdCache r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        TPBaseAd r1 = r0.getAdObj();
        if (r1 == null) goto L9;
        r1.onPause();
        return;
    }

    public void onResume() {
        AdCache r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        TPBaseAd r1 = r0.getAdObj();
        if (r1 == null) goto L9;
        r1.onResume();
        return;
    }

    public void setCustomShowData(Map<String, Object> r1) {
        this.d = r1;
    }

    public void setNativeAdRender(TPNativeAdRender r1) {
        this.f = r1;
    }

    public void setNetworkExtObj(Object r1) {
        this.e = r1;
    }

    public void showAd(ViewGroup r2) {
        showAd(r2, null);
    }

    public void showAd(ViewGroup r3, String r4) {
        TPTaskManager.getInstance().runOnMainThread(new a(this, r3, r4));
    }
}
