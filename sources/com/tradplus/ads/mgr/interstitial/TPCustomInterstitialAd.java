package com.tradplus.ads.mgr.interstitial;

import android.app.Activity;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.adapter.interstitial.TPInterstitialAdapter;
import com.tradplus.ads.base.adapter.nativead.TPNativeAdapter;
import com.tradplus.ads.base.bean.TPAdInfo;
import com.tradplus.ads.base.common.EcpmUtils;
import com.tradplus.ads.base.filter.FrequencyUtils;
import com.tradplus.ads.base.network.response.ConfigResponse;
import com.tradplus.ads.common.util.CustomLogUtils;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.ads.core.AdMediationManager;
import com.tradplus.ads.core.cache.AdCache;
import com.tradplus.ads.core.track.DownloadAdListener;
import com.tradplus.ads.core.track.LoadAdListener;
import com.tradplus.ads.core.track.LoadLifecycleCallback;
import com.tradplus.ads.core.track.ShowAdListener;
import com.tradplus.ads.mgr.autoload.AutoLoadManager;
import com.tradplus.ads.mgr.interstitial.views.InterNativeActivity;
import com.tradplus.ads.mgr.interstitial.views.InterNativeInfo;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class TPCustomInterstitialAd {
    private AdCache a;
    private String b;
    private LoadAdListener c;
    private Map<String, Object> d;
    private Object e;

    public TPCustomInterstitialAd(String r1, AdCache r2, LoadAdListener r3) {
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

    private void a(TPBaseAdapter r3, LoadLifecycleCallback r4, AdCache r5, String r6) {
        TPInterstitialAdapter r0 = (TPInterstitialAdapter) r3;
        Object r1 = this.e;
        if (r1 == null) goto L6;
        r0.setNetworkExtObj(r1);
    L6:
        if (r0.isReady() == true) goto L9;
        r4.showAdEnd(r5, r6, "5");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.b + " not ready");
        AutoLoadManager.getInstance().isReadyFailed(this.b, 3);
        return;
    L9:
        r0.setShowListener(new ShowAdListener(r4, r3, r6));
        r0.setDownloadListener(new DownloadAdListener(r4, r3));
        r0.showAd();
    }

    private void b(TPBaseAdapter r3, LoadLifecycleCallback r4, AdCache r5, String r6) {
        InterNativeInfo r0 = new InterNativeInfo();
        r0.setAdUnitId(this.b);
        r0.setAdSceneId(r6);
        r0.setAdCache(r5);
        r0.setAdapter(r3);
        r0.setCallback(r4);
        ConfigResponse.WaterfallBean r7 = r5.getConfigBean();
        if (r7 == null) goto L5;
        int r8 = r7.getFull_screen_video();
    L6:
        r0.setFullScreen(r8);
        InterNativeMgr.getInstance().setAdUnitId(this.b, r0);
        InterNativeActivity.start(this.b);
        return;
    L5:
        r8 = 1;
        goto L6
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
        TPBaseAdapter r1 = r0.getAdapter();
        if (r1 != null) goto L9;
        return null;
    L9:
        return r1.getNetworkObjectAd();
    }

    public Map<String, Object> getCustomShowData() {
        return this.d;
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

    public void setCustomShowData(Map<String, Object> r1) {
        this.d = r1;
    }

    public void setNetworkExtObj(Object r1) {
        this.e = r1;
    }

    public void showAd(Activity r5, String r6) {
        GlobalTradPlus.getInstance().refreshContext(r5);
        GlobalTradPlus.getInstance().getContext();
        AdMediationManager.getInstance(this.b).setLoadSuccess(false);
        LogUtil.ownShow("InterstitialMgr showAd set loadSuccessButNotShow false");
        if (FrequencyUtils.getInstance().needShowAd(this.b) == true) goto L6;
        LoadLifecycleCallback r7 = new LoadLifecycleCallback(this.b, this.c);
        r7.showAdStart(null, r6);
        r7.showAdEnd(null, r6, "4");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.b + " frequency limited");
        return;
    L6:
        AdCache r8 = this.a;
        LoadLifecycleCallback r1 = a(r8);
        r1.showAdStart(r8, r6);
        if (r8 != null) goto L10;
        r1.showAdEnd(null, r6, "5", "cache is null");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.b + ": No Ad Ready 没有可用广告");
        AutoLoadManager.getInstance().isReadyFailed(this.b, 3);
        return;
    L10:
        TPBaseAdapter r0 = r8.getAdapter();
        if ((r0 instanceof TPInterstitialAdapter) == false) goto L13;
    L16:
        r0.setCustomShowData(this.d);
        if ((r0 instanceof TPNativeAdapter) == false) goto L19;
        b(r0, r1, r8, r6);
    L20:
        r1.showAdEnd(r8, r6, "1");
        EcpmUtils.putShowHighPrice(this.b, r0);
        FrequencyUtils.getInstance().addFrequencyShowCount(this.b);
        return;
    L19:
        a(r0, r1, r8, r6);
        goto L20
    L13:
        if ((r0 instanceof TPNativeAdapter) == true) goto L16;
        r1.showAdEnd(r8, r6, "5", "cache is not interstitial");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.b + " cache is not interstitial");
    }
}
