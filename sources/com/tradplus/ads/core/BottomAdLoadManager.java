package com.tradplus.ads.core;

import android.os.Handler;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.adapter.TPLoadAdapterListener;
import com.tradplus.ads.base.bean.TPBaseAd;
import com.tradplus.ads.base.common.LoadMode;
import com.tradplus.ads.base.common.TPError;
import com.tradplus.ads.base.common.TPTaskManager;
import com.tradplus.ads.base.filter.NetWorkFrequencyUtils;
import com.tradplus.ads.base.network.response.ConfigResponse;
import com.tradplus.ads.common.util.DeviceUtils;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.ads.core.cache.AdCache;
import com.tradplus.ads.core.factory.CustomEventFactory;
import com.tradplus.ads.core.track.LoadLifecycleCallback;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class BottomAdLoadManager {
    private float bottomLoadedCallbackTime;
    private volatile int currentIndex;
    private LoadMode loadMode;
    private String mAdUnitId;
    private HashMap<ConfigResponse.WaterfallBean, Integer> mLoadFinishLayers;
    private ConcurrentHashMap<String, Runnable> mOverTimeMap;
    private Handler mThreadHandler;
    private ArrayList<ConfigResponse.WaterfallBean> mWaterfallBeans;
    private int op;
    private long startLoadAdTime;

    class a implements Runnable {
        final /* synthetic */ TPBaseAdapter a;
        final /* synthetic */ LoadLifecycleCallback b;
        final /* synthetic */ ConfigResponse.WaterfallBean c;
        final /* synthetic */ BottomAdLoadManager d;

        a(BottomAdLoadManager r1, TPBaseAdapter r2, LoadLifecycleCallback r3, ConfigResponse.WaterfallBean r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomAdLoadManager.access$000(this.d, this.a, this.b, this.c);
        }
    }

    class b implements Runnable {
        final /* synthetic */ TPBaseAdapter a;
        final /* synthetic */ LoadLifecycleCallback b;
        final /* synthetic */ ConfigResponse.WaterfallBean c;
        final /* synthetic */ BottomAdLoadManager d;

        b(BottomAdLoadManager r1, TPBaseAdapter r2, LoadLifecycleCallback r3, ConfigResponse.WaterfallBean r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomAdLoadManager.access$000(this.d, this.a, this.b, this.c);
        }
    }

    class c implements Runnable {
        final /* synthetic */ ConfigResponse.WaterfallBean a;
        final /* synthetic */ TPBaseAdapter b;
        final /* synthetic */ LoadLifecycleCallback c;
        final /* synthetic */ BottomAdLoadManager d;

        c(BottomAdLoadManager r1, ConfigResponse.WaterfallBean r2, TPBaseAdapter r3, LoadLifecycleCallback r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomAdLoadManager.access$100(this.d, this.a.getAdsource_placement_id());
            if (BottomAdLoadManager.access$200(this.d).containsKey(this.b.getWaterfallBean()) == true) goto L7;
            AdIntervalManager r0 = AdIntervalManager.getInstance(this.b.getWaterfallBean());
            if (r0 == null) goto L7;
            r0.loadWaterfallFailed();
        L7:
            BottomAdLoadManager r1 = this.d;
            BottomAdLoadManager.access$400(r1, this.a, this.b, this.c, "3", BottomAdLoadManager.access$300(r1), 0);
        }
    }

    private class d implements TPLoadAdapterListener {
        TPBaseAdapter a;
        LoadLifecycleCallback b;
        final /* synthetic */ BottomAdLoadManager c;

        class a implements Runnable {
            final /* synthetic */ TPBaseAd a;
            final /* synthetic */ AdCache b;
            final /* synthetic */ long c;
            final /* synthetic */ d d;

            a(d r1, TPBaseAd r2, AdCache r3, long r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                d r0 = this.d;
                BottomAdLoadManager.access$700(r0.c, this.a, r0.a, r0.b, this.b, this.c);
            }
        }

        class b implements Runnable {
            final /* synthetic */ TPError a;
            final /* synthetic */ long b;
            final /* synthetic */ d c;

            b(d r1, TPError r2, long r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (BottomAdLoadManager.access$200(this.c.c).containsKey(this.c.a.getWaterfallBean()) == true) goto L7;
                AdIntervalManager r0 = AdIntervalManager.getInstance(this.c.a.getWaterfallBean());
                if (r0 == null) goto L7;
                r0.loadWaterfallFailed();
            L7:
                d r1 = this.c;
                BottomAdLoadManager r2 = r1.c;
                ConfigResponse.WaterfallBean r3 = r1.a.getWaterfallBean();
                d r4 = this.c;
                BottomAdLoadManager.access$400(r2, r3, r4.a, r4.b, this.a.getTpErrorCode(), this.a.getEmsg(), this.b);
            }
        }

        d(BottomAdLoadManager r1, TPBaseAdapter r2, LoadLifecycleCallback r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        private boolean a() {
            if (this.b.isLoadAllNetwork() == false) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.tradplus.ads.base.adapter.TPLoadAdapterListener
        public void loadAdapterLoadFailed(TPError r5) {
            long r0 = System.currentTimeMillis() - BottomAdLoadManager.access$600(this.c);
            TPTaskManager.getInstance().getLoadThreadHandler().post(new b(this, r5, r0));
        }

        @Override // com.tradplus.ads.base.adapter.TPLoadAdapterListener
        public void loadAdapterLoaded(TPBaseAd r10) {
            AdCache r6 = BottomAdLoadManager.access$500(this.c, r10, this.a, this.b);
            long r7 = System.currentTimeMillis() - BottomAdLoadManager.access$600(this.c);
            Handler r0 = TPTaskManager.getInstance().getLoadThreadHandler();
            a r1 = new a(this, r10, r6, r7);
            if (a() == false) goto L5;
            long r2 = 0;
        L6:
            r0.postDelayed(r1, r2);
            return;
        L5:
            r2 = BottomAdLoadManager.access$800(this.c);
            goto L6
        }
    }

    BottomAdLoadManager(String r1, ArrayList<ConfigResponse.WaterfallBean> r2, int r3, LoadMode r4, float r5) {
        this.mWaterfallBeans = r2;
        this.mAdUnitId = r1;
        this.mThreadHandler = TPTaskManager.getInstance().getThresholdThreadHandler();
        this.mOverTimeMap = new ConcurrentHashMap();
        this.op = r3;
        this.loadMode = r4;
        float r6 = r5 - 0.1f;
        if (r6 <= 0.0f) goto L5;
        r5 = r6;
    L5:
        this.bottomLoadedCallbackTime = r5 * 1000.0f;
        this.startLoadAdTime = System.currentTimeMillis();
        this.mLoadFinishLayers = new HashMap();
    }

    static /* synthetic */ void access$000(BottomAdLoadManager r0, TPBaseAdapter r1, LoadLifecycleCallback r2, ConfigResponse.WaterfallBean r3) {
        r0.loadAd(r1, r2, r3);
    }

    static /* synthetic */ void access$100(BottomAdLoadManager r0, String r1) {
        r0.endOverTimeRunnable(r1);
    }

    static /* synthetic */ HashMap access$200(BottomAdLoadManager r0) {
        return r0.mLoadFinishLayers;
    }

    static /* synthetic */ String access$300(BottomAdLoadManager r0) {
        return r0.getErrorMessage();
    }

    static /* synthetic */ void access$400(BottomAdLoadManager r0, ConfigResponse.WaterfallBean r1, TPBaseAdapter r2, LoadLifecycleCallback r3, String r4, String r5, long r6) {
        r0.loadAdLoadFailed(r1, r2, r3, r4, r5, r6);
    }

    static /* synthetic */ AdCache access$500(BottomAdLoadManager r0, TPBaseAd r1, TPBaseAdapter r2, LoadLifecycleCallback r3) {
        return r0.saveBottomCache(r1, r2, r3);
    }

    static /* synthetic */ long access$600(BottomAdLoadManager r2) {
        return r2.startLoadAdTime;
    }

    static /* synthetic */ void access$700(BottomAdLoadManager r0, TPBaseAd r1, TPBaseAdapter r2, LoadLifecycleCallback r3, AdCache r4, long r5) {
        r0.loadAdLoaded(r1, r2, r3, r4, r5);
    }

    static /* synthetic */ long access$800(BottomAdLoadManager r2) {
        return r2.getCallbackTime();
    }

    private void currentLayerHasCache(AdCache r1, ConfigResponse.WaterfallBean r2, LoadLifecycleCallback r3) {
        r3.currentBottomLayerHasCache(r1);
        this.mLoadFinishLayers.put(r2, 2);
    }

    private void endOverTimeRunnable(String r3) {
        Runnable r0 = this.mOverTimeMap.get(r3);
        if (r0 == null) goto L5;
        this.mThreadHandler.removeCallbacks(r0);
    L5:
        this.mOverTimeMap.remove(r3);
    }

    private long getCallbackTime() {
        long r0 = this.startLoadAdTime;
        float r2 = this.bottomLoadedCallbackTime;
        long r3 = 0;
        if (r2 <= 0.0f) goto L7;
        long r5 = Float.valueOf(r2).longValue() - (System.currentTimeMillis() - r0);
        LogUtil.ownShow("tradpluslog endTimeCount = " + r5 + " loadTime = " + r0);
        if (r5 <= 0) goto L7;
        r3 = r5;
    L7:
        LogUtil.ownShow("tradpluslog callbackTime = " + r3);
        return r3;
    }

    private String getErrorMessage() {
        if (DeviceUtils.isNetworkAvailable(GlobalTradPlus.getInstance().getContext()) == true) goto L6;
        TPError r0 = new TPError();
        r0.setErrorMessage("Network is unavailable.");
        r0.setErrorCode("7");
        return r0.getEmsg();
    L6:
        return null;
    }

    private void loadAd(TPBaseAdapter r10, LoadLifecycleCallback r11, ConfigResponse.WaterfallBean r12) {
        startOverTimeRunnable(r10, r11, r12);     // Catch: Throwable -> L4
        r11.loadNetWorkStart(r10);     // Catch: Throwable -> L4
        r10.loadAd();     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        th.printStackTrace();
        loadAdLoadFailed(r12, r10, r11, "18", null, 0);
    }

    private synchronized void loadAdLoadFailed(ConfigResponse.WaterfallBean r11, TPBaseAdapter r12, LoadLifecycleCallback r13, String r14, String r15, long r16) {
        monitor-enter(this);
        if (r11 != null) goto L8;
        this.mLoadFinishLayers.put(new ConfigResponse.WaterfallBean(), 0);     // Catch: Throwable -> L15
    L12:
        r13.loadBottomNetWorkEnd(null, r11, r12, r14, r15, r16);     // Catch: Throwable -> L15
        int r0 = this.currentIndex;     // Catch: Throwable -> L15
        this.currentIndex = r0 + 1;     // Catch: Throwable -> L15
        loadLayerAd(r0, r13);     // Catch: Throwable -> L15
        monitor-exit(this);
        return;
    L8:
        if (this.mLoadFinishLayers.containsKey(r11) == false) goto L11;
        monitor-exit(this);
        return;
    L11:
        this.mLoadFinishLayers.put(r11, 0);     // Catch: Throwable -> L15
        endOverTimeRunnable(r11.getAdsource_placement_id());     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    }

    private synchronized void loadAdLoaded(TPBaseAd r9, TPBaseAdapter r10, LoadLifecycleCallback r11, AdCache r12, long r13) {
        monitor-enter(this);
        ConfigResponse.WaterfallBean r14 = r10.getWaterfallBean();     // Catch: Throwable -> L10
        if (this.mLoadFinishLayers.containsKey(r14) == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        this.mLoadFinishLayers.put(r14, 1);     // Catch: Throwable -> L10
        endOverTimeRunnable(r10.getAdSourcePid());     // Catch: Throwable -> L10
        r11.loadBottomNetWorkEnd(r12, r10.getWaterfallBean(), r10, "1", null, r13);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    private void loadAdapterOnMainThread(TPBaseAdapter r3, LoadLifecycleCallback r4, ConfigResponse.WaterfallBean r5) {
        TPTaskManager.getInstance().runOnMainThread(new a(this, r3, r4, r5));
    }

    private void loadAdapterOnThread(TPBaseAdapter r3, LoadLifecycleCallback r4, ConfigResponse.WaterfallBean r5) {
        TPTaskManager.getInstance().runDyCorePool(new b(this, r3, r4, r5));
    }

    private void loadLayerAd(int r11, LoadLifecycleCallback r12) {
        if (r11 < this.mWaterfallBeans.size()) goto L5;
        return;
    L5:
        ConfigResponse.WaterfallBean r1 = this.mWaterfallBeans.get(r11);
        if (r1 != null) goto L10;
        loadAdLoadFailed(null, null, r12, "9", null, 0);
        return;
    L10:
        if (NetWorkFrequencyUtils.getInstance().checkNetworkFrequency(r1) == true) goto L14;
        loadAdLoadFailed(r1, null, r12, "4", null, 0);
        return;
    L14:
        if (NetWorkFrequencyUtils.getInstance().checkAdSourceFilter(r1) == true) goto L17;
        loadAdLoadFailed(r1, null, r12, "4", null, 0);
        return;
    L17:
        AdCache r13 = AdCacheManager.getInstance().isExistCache(this.mAdUnitId, r1);
        if (r13 == null) goto L21;
        currentLayerHasCache(r13, r1, r12);
        return;
    L21:
        TPBaseAdapter r14 = CustomEventFactory.create(r1.getCustomClassName());
        if (r14 != null) goto L25;
        loadAdLoadFailed(r1, null, r12, "13", null, 0);
        return;
    L25:
        AdIntervalManager r0 = AdIntervalManager.getInstance(r1);
        if (r0 != null) goto L28;
    L31:
        d r2 = new d(this, r14, r12);
        int r3 = this.mWaterfallBeans.indexOf(r1);
        r14.setRequestId(r12.getRequestId());
        r14.initAdapter(this.mAdUnitId, r1, r3, r2);
        r1.setBottomWaterfall(true);
        if (r1.getIs_main_thread() != 0) goto L34;
        loadAdapterOnThread(r14, r12, r1);
        return;
    L34:
        loadAdapterOnMainThread(r14, r12, r1);
        return;
    L28:
        if (r0.canLoadToWaterfall() == true) goto L31;
        loadAdLoadFailed(r1, null, r12, "1107", null, 0);
    }

    private AdCache saveBottomCache(TPBaseAd r5, TPBaseAdapter r6, LoadLifecycleCallback r7) {
        ConfigResponse.WaterfallBean r0 = r6.getWaterfallBean();
        AdCache r1 = new AdCache();
        r1.setAdapter(r6);
        r1.setAdObj(r5);
        r1.setCallback(r7);
        r1.setConfigBean(r0);
        r1.setStatus(0);
        r1.setBottomWaterfall(true);
        r1.setLoadMode(this.loadMode);
        r1.setEffectTime(System.currentTimeMillis() + getCallbackTime());
        if (r7.isLoadAllNetwork() == false) goto L5;
        r1.setEffectTime(0);
    L5:
        AdCacheManager.getInstance().saveBottomCache(this.mAdUnitId, r1);
        return r1;
    }

    private void startOverTimeRunnable(TPBaseAdapter r4, LoadLifecycleCallback r5, ConfigResponse.WaterfallBean r6) {
        float r0 = r6.getLoadTimeout();
        if (r0 > 0.0f) goto L5;
    L7:
        long r1 = 60000;
    L8:
        c r2 = new c(this, r6, r4, r5);
        LogUtil.ownShow("AdLoadManager startOverTimeRunnable timeout:" + r1);
        this.mThreadHandler.postDelayed(r2, r1);
        this.mOverTimeMap.put(r6.getAdsource_placement_id(), r2);
        return;
    L5:
        if (r0 > 300.0f) goto L7;
        r1 = (long) (r0 * 1000.0f);
        goto L8
    }

    void loadWaterfall(LoadLifecycleCallback r3) {
        this.currentIndex = 0;
        this.mLoadFinishLayers.clear();
        int r0 = this.currentIndex;
        this.currentIndex = r0 + 1;
        loadLayerAd(r0, r3);
    }
}
