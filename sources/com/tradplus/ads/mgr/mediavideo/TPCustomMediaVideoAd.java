package com.tradplus.ads.mgr.mediavideo;

import android.view.View;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.adapter.mediavideo.TPMediaVideoAdapter;
import com.tradplus.ads.base.bean.TPBaseAd;
import com.tradplus.ads.base.filter.FrequencyUtils;
import com.tradplus.ads.common.util.CustomLogUtils;
import com.tradplus.ads.core.AdCacheManager;
import com.tradplus.ads.core.cache.AdCache;
import com.tradplus.ads.core.track.LoadAdListener;
import com.tradplus.ads.core.track.LoadLifecycleCallback;
import com.tradplus.ads.core.track.ShowAdListener;
import com.tradplus.ads.mgr.autoload.AutoLoadManager;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class TPCustomMediaVideoAd {
    private AdCache a;
    private String b;
    private LoadAdListener c;
    private Object d;
    private Map<String, Object> e;

    public TPCustomMediaVideoAd(String r2, AdCache r3, LoadAdListener r4) {
        this.d = null;
        this.a = r3;
        this.b = r2;
        this.c = r4;
    }

    private LoadLifecycleCallback a(AdCache r3) {
        if (r3 == null) goto L8;
        if (r3.getCallback() == null) goto L8;
        r3.getCallback().refreshListener(this.c);
        return r3.getCallback();
    L8:
        return new LoadLifecycleCallback(this.b, this.c);
    }

    public Object getAdDisplayContainer() {
        AdCache r0 = AdCacheManager.getInstance().getReadyAd(this.b);
        if (r0 != null) goto L5;
        return null;
    L5:
        TPBaseAdapter r1 = r0.getAdapter();
        if (r1 != null) goto L9;
        return null;
    L9:
        return r1.getNetworkObjectAd();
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
        return this.e;
    }

    public void onDestroy() {
        AdCache r0 = this.a;
        if (r0 != null) goto L9;
    L6:
        this.b = null;
        this.a = null;
        return;
    L9:
        r0.getAdObj().clean();     // Catch: Exception -> L8
        goto L6
    }

    public void pause() {
        AdCache r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        TPBaseAd r1 = r0.getAdObj();
        if (r1 == null) goto L9;
        r1.pause();
        return;
    }

    public void registerFriendlyObstruction(View r2, int r3, String r4) {
        AdCache r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        TPBaseAd r1 = r0.getAdObj();
        if (r1 == null) goto L9;
        r1.registerFriendlyObstruction(r2, r3, r4);
        return;
    }

    public void resume() {
        AdCache r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        TPBaseAd r1 = r0.getAdObj();
        if (r1 == null) goto L9;
        r1.resume();
        return;
    }

    public void setCustomShowData(Map<String, Object> r1) {
        this.e = r1;
    }

    @Deprecated
    public void setIMAEventListener(TPMediaVideoAdapter.OnIMAEventListener r3) {
        AdCache r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        TPBaseAdapter r1 = r0.getAdapter();
        if (r1 != null) goto L8;
        return;
    L8:
        if ((r1 instanceof TPMediaVideoAdapter) == false) goto L12;
        ((TPMediaVideoAdapter) r1).setOnIMAEventListener(r3);
        return;
    }

    public void setNetworkExtObj(Object r1) {
        this.d = r1;
    }

    public void start(String r8) {
        AdCache r0 = this.a;
        LoadLifecycleCallback r1 = a(r0);
        r1.showAdStart(r0, r8);
        if (r0 != null) goto L7;
        r1.showAdEnd(null, r8, "5");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.b + " , No Ad Ready 没有可用广告");
        return;
    L7:
        if (FrequencyUtils.getInstance().needShowAd(this.b) == true) goto L10;
        LoadLifecycleCallback r2 = new LoadLifecycleCallback(this.b, null);
        r2.showAdStart(null, null);
        r2.showAdEnd(null, r8, "4");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.b + " frequency limited");
        return;
    L10:
        TPBaseAdapter r3 = r0.getAdapter();
        if ((r3 instanceof TPMediaVideoAdapter) == true) goto L14;
        r1.showAdEnd(r0, r8, "104", "cache is not mediavideo");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.b + " cache is not mediavideo");
        return;
    L14:
        TPBaseAd r4 = r0.getAdObj();
        TPMediaVideoAdapter r5 = (TPMediaVideoAdapter) r3;
        Object r6 = this.d;
        if (r6 == null) goto L18;
        r5.setNetworkExtObj(r6);
    L18:
        if (r5.isReady() == true) goto L21;
        r1.showAdEnd(r0, r8, "5");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.b + " not ready");
        AutoLoadManager.getInstance().isReadyFailed(this.b, 3);
        return;
    L21:
        r4.setAdShown();
        r3.setCustomShowData(this.e);
        r5.setShowListener(new ShowAdListener(r1, r3, r8));
        r4.start();
        r1.showAdEnd(r0, r8, "1");
        FrequencyUtils.getInstance().addFrequencyShowCount(this.b);
    }

    public void unregisterAllFriendlyObstructions() {
        AdCache r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        TPBaseAd r1 = r0.getAdObj();
        if (r1 == null) goto L9;
        r1.unregisterAllFriendlyObstructions();
        return;
    }
}
