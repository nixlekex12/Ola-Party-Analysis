package com.tradplus.ads.mgr.nativead;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.adapter.nativead.TPNativeAdView;
import com.tradplus.ads.base.adapter.nativead.TPNativeAdapter;
import com.tradplus.ads.base.bean.TPAdInfo;
import com.tradplus.ads.base.bean.TPBaseAd;
import com.tradplus.ads.base.common.TPTaskManager;
import com.tradplus.ads.base.filter.FrequencyUtils;
import com.tradplus.ads.base.network.response.ConfigResponse;
import com.tradplus.ads.common.util.CustomLogUtils;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.ads.core.AdMediationManager;
import com.tradplus.ads.core.cache.AdCache;
import com.tradplus.ads.core.track.LoadAdListener;
import com.tradplus.ads.core.track.LoadLifecycleCallback;
import com.tradplus.ads.core.track.ShowAdListener;
import com.tradplus.ads.open.nativead.TPNativeAdRender;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class TPCustomNativeAd {
    private AdCache a;
    private String b;
    private LoadAdListener c;
    private Map<String, Object> d;

    class a implements Runnable {
        final /* synthetic */ ViewGroup a;
        final /* synthetic */ TPNativeAdRender b;
        final /* synthetic */ String c;
        final /* synthetic */ TPCustomNativeAd d;

        a(TPCustomNativeAd r1, ViewGroup r2, TPNativeAdRender r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.d.showAdOnMain(this.a, this.b, this.c);
        }
    }

    public TPCustomNativeAd(String r1, AdCache r2, LoadAdListener r3) {
        this.a = r2;
        this.b = r1;
        this.c = r3;
    }

    private LoadLifecycleCallback a(AdCache r3) {
        if (r3 == null) goto L8;
        if (r3.getCallback() == null) goto L8;
        r3.getCallback().refreshListener(this.c);
        return r3.getCallback();
    L8:
        return new LoadLifecycleCallback(this.b, this.c);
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
        if (r5.getAdChoicesContainer() == null) goto L20;
        r5.getAdChoicesContainer().setTag("tp_adchoices");
    L20:
        if (r4 == null) goto L23;
        r3.registerClickView((ViewGroup) r4, r5.getClickViews());
        return;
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

    public Object getCustomNetworkObj() {
        AdCache r0 = this.a;
        if (r0 != null) goto L5;
        return null;
    L5:
        TPBaseAd r1 = r0.getAdObj();
        if (r1 != null) goto L9;
        return null;
    L9:
        return r1.getNetworkObj();
    }

    public Map<String, Object> getCustomShowData() {
        return this.d;
    }

    public List<View> getDrawNativeAdList() {
        AdMediationManager.getInstance(this.b).setLoadSuccess(false);
        AdCache r0 = this.a;
        if (r0 != null) goto L5;
        return null;
    L5:
        LoadLifecycleCallback r1 = a(r0);
        TPBaseAd r2 = this.a.getAdObj();
        r2.setAdShowListener(new ShowAdListener(r1, this.a.getAdapter(), ""));
        r2.setAdShown();
    L10:
        e = move-exception;
        e.printStackTrace();
    L12:
        return null;
    L7:
        if (r2.getNativeAdType() != 2) goto L12;
        return r2.getMediaViews();
    }

    public List<Object> getDrawNativeAdObjectList() {
        AdMediationManager.getInstance(this.b).setLoadSuccess(false);
        AdCache r0 = this.a;
        if (r0 != null) goto L5;
        return null;
    L5:
        LoadLifecycleCallback r1 = a(r0);
        TPBaseAd r2 = this.a.getAdObj();
        r2.setAdShowListener(new ShowAdListener(r1, this.a.getAdapter(), ""));
        r2.setAdShown();
    L10:
        e = move-exception;
        e.printStackTrace();
    L12:
        return null;
    L7:
        if (r2.getNativeAdType() != 2) goto L12;
        return r2.getUnifiedDrawAdData();
    }

    public TPBaseAd getNativeAd() {
        AdCache r0 = this.a;
        if (r0 != null) goto L5;
        return null;
    L5:
        TPBaseAd r1 = r0.getAdObj();
        if (r1 != null) goto L8;
        return null;
    L8:
        return r1;
    }

    public TPNativeAdView getNativeAdView() {
        AdCache r0 = this.a;
        if (r0 != null) goto L5;
        return null;
    L5:
        TPBaseAd r1 = r0.getAdObj();
        if (r1 != null) goto L9;
        return null;
    L9:
        return r1.getTPNativeView();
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

    public void setDislikeListener(TPNativeAdapter.onDislikeListener r3) {
        AdCache r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        TPBaseAdapter r1 = r0.getAdapter();
        if (r1 != null) goto L8;
        return;
    L8:
        if ((r1 instanceof TPNativeAdapter) == false) goto L12;
        ((TPNativeAdapter) r1).setDislikeListener(r3);
        return;
    }

    public void showAd(ViewGroup r6, int r7, String r8) {
        if (r6 != null) goto L5;
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.b + " adContainer is null");
        return;
    L5:
        Context r0 = GlobalTradPlus.getInstance().getActivity();
        if (r0 != null) goto L8;
        r0 = GlobalTradPlus.getInstance().getContext();
    L8:
        ViewGroup r2 = null;
        r2 = (ViewGroup) ((LayoutInflater) r0.getSystemService("layout_inflater")).inflate(r7, null);     // Catch: Exception -> L11
    L13:
        showAd(r6, new TPNativeAdRenderImpl(r0, r2), r8);
        return;
    L11:
        e = move-exception;
        e.printStackTrace();
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.b + " layout inflate exception");
        goto L13
    }

    public void showAd(ViewGroup r3, TPNativeAdRender r4, String r5) {
        TPTaskManager.getInstance().runOnMainThread(new a(this, r3, r4, r5));
    }

    public void showAdOnMain(ViewGroup r7, TPNativeAdRender r8, String r9) {
        if (r7 != null) goto L4;
        return;
    L4:
        View r1 = null;
        if (FrequencyUtils.getInstance().needShowAd(this.b) == true) goto L8;
        LoadLifecycleCallback r10 = new LoadLifecycleCallback(this.b, null);
        r10.showAdStart(null, null);
        r10.showAdEnd(null, r9, "4");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.b + " frequency limited");
        return;
    L8:
        AdCache r0 = this.a;
        LoadLifecycleCallback r2 = a(r0);
        r2.showAdStart(r0, r9);
        if (r0 != null) goto L12;
        r2.showAdEnd(null, r9, "5");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.b + " , No Ad Ready 没有可用广告");
        return;
    L12:
        TPBaseAdapter r3 = r0.getAdapter();
        if ((r3 instanceof TPNativeAdapter) == true) goto L16;
        r2.showAdEnd(r0, r9, "104", "cache is not native");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.b + " cache is not native");
        return;
    L16:
        r3.setCustomShowData(this.d);
        TPBaseAd r4 = r0.getAdObj();
        r4.setAdShowListener(new ShowAdListener(r2, r3, r9));
        r4.beforeRender(r7);
    L27:
        e = move-exception;
        e.printStackTrace();
    L29:
        if (r1 != null) goto L32;
        r2.showAdEnd(r0, r9, "102", "layout view is null");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.b + " layout view is null");
        return;
    L32:
        r7.removeAllViews();
        ViewGroup r5 = r4.getCustomAdContainer();
        if (r1.getParent() == null) goto L35;
        ((ViewGroup) r1.getParent()).removeView(r1);
    L35:
        if (r5 != null) goto L37;
        r7.addView(r1);
    L41:
        r4.registerClickAfterRender(r7, r8.getClickViews());
        r2.showAdEnd(r0, r9, "1");
        GlobalTradPlus.getInstance().getContext();
        FrequencyUtils.getInstance().addFrequencyShowCount(this.b);
        r4.setAdShown();
        return;
    L37:
        if (r5.getParent() == null) goto L39;
        ((ViewGroup) r5.getParent()).removeView(r5);
    L39:
        r5.addView(r1);
        r7.addView(r5);
        goto L41
    L18:
        if (r4.getNativeAdType() != 0) goto L21;
        r1 = r8.renderAdView(r4.getTPNativeView());     // Catch: Exception -> L27
        a(r4, r1, r8);     // Catch: Exception -> L27
    L43:
        goto L29
    L21:
        if (r4.getNativeAdType() != 1) goto L24;
        r1 = r4.getRenderView();     // Catch: Exception -> L27
        goto L43
    L24:
        if (r4.getNativeAdType() != 2) goto L43;
        r1 = r4.getMediaViews().get(0);     // Catch: Exception -> L27
        goto L43
    }
}
