package com.tradplus.ads.mgr.reward;

import android.app.Activity;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.adapter.reward.TPRewardAdapter;
import com.tradplus.ads.base.bean.TPAdInfo;
import com.tradplus.ads.base.common.EcpmUtils;
import com.tradplus.ads.base.filter.FrequencyUtils;
import com.tradplus.ads.common.util.CustomLogUtils;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.ads.core.AdMediationManager;
import com.tradplus.ads.core.cache.AdCache;
import com.tradplus.ads.core.track.DownloadAdListener;
import com.tradplus.ads.core.track.LoadAdListener;
import com.tradplus.ads.core.track.LoadLifecycleCallback;
import com.tradplus.ads.core.track.ShowAdListener;
import com.tradplus.ads.mgr.autoload.AutoLoadManager;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class TPCustomRewardAd {
    private AdCache a;
    private String b;
    private LoadAdListener c;
    private Map<String, Object> d;
    private Object e;

    public TPCustomRewardAd(String r1, AdCache r2, LoadAdListener r3) {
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

    public void showAd(Activity r7, String r8) {
        GlobalTradPlus.getInstance().refreshContext(r7);
        GlobalTradPlus.getInstance().getContext();
        AdMediationManager.getInstance(this.b).setLoadSuccess(false);
        LogUtil.ownShow("RewardMgr showAd set loadSuccessButNotShow false");
        if (FrequencyUtils.getInstance().needShowAd(this.b) == true) goto L6;
        LoadLifecycleCallback r9 = new LoadLifecycleCallback(this.b, this.c);
        r9.showAdStart(null, r8);
        r9.showAdEnd(null, r8, "4", "frequency limited");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.b + " frequency limited");
        return;
    L6:
        AdCache r10 = this.a;
        LoadLifecycleCallback r1 = a(r10);
        r1.showAdStart(r10, r8);
        if (r10 != null) goto L10;
        r1.showAdEnd(null, r8, "5", "cache is null");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.b + ", No Ad Ready 没有可用广告");
        AutoLoadManager.getInstance().isReadyFailed(this.b, 3);
        return;
    L10:
        TPBaseAdapter r0 = r10.getAdapter();
        if ((r0 instanceof TPRewardAdapter) == true) goto L14;
        r1.showAdEnd(r10, r8, "104", "cache is not reward");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.b + " cache is not reward");
        return;
    L14:
        r0.setCustomShowData(this.d);
        TPRewardAdapter r4 = (TPRewardAdapter) r0;
        Object r5 = this.e;
        if (r5 == null) goto L18;
        r4.setNetworkExtObj(r5);
    L18:
        if (r4.isReady() == true) goto L21;
        r1.showAdEnd(r10, r8, "5");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.b + " not ready");
        AutoLoadManager.getInstance().isReadyFailed(this.b, 3);
        return;
    L21:
        r4.setShowListener(new ShowAdListener(r1, r0, r8));
        r4.setDownloadListener(new DownloadAdListener(r1, r0));
        r4.showAd();
        r1.showAdEnd(r10, r8, "1");
        EcpmUtils.putShowHighPrice(this.b, r0);
        FrequencyUtils.getInstance().addFrequencyShowCount(this.b);
    }
}
