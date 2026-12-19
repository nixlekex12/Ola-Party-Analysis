package com.tradplus.ads.core;

import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.adapter.TPLoadAdapterListener;
import com.tradplus.ads.base.bean.TPBaseAd;
import com.tradplus.ads.base.common.LoadMode;
import com.tradplus.ads.base.common.TPError;
import com.tradplus.ads.base.common.TPTaskManager;
import com.tradplus.ads.base.config.ConfigLoadManager;
import com.tradplus.ads.base.config.response.BiddingResponse;
import com.tradplus.ads.base.filter.NetWorkFrequencyUtils;
import com.tradplus.ads.base.network.response.ConfigResponse;
import com.tradplus.ads.common.util.DeviceUtils;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.ads.core.cache.AdCache;
import com.tradplus.ads.core.factory.CustomEventFactory;
import com.tradplus.ads.core.track.LoadLifecycleCallback;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class AdLoadManager {
    private int[] cacheIndex;
    private volatile int currentIndex;
    private boolean isloadAllNetwork;
    private LoadMode loadMode;
    private String mAdUnitId;
    private HashMap<ConfigResponse.WaterfallBean, Integer> mLoadFinishLayers;
    private int mMinCache;
    private ConcurrentHashMap<String, Runnable> mOverTimeMap;
    private int mParallelNum;
    private Handler mThreadHandler;
    private ArrayList<ConfigResponse.WaterfallBean> mWaterfallBeans;
    private boolean noBidMode;
    private int op;

    class a implements Runnable {
        final /* synthetic */ TPBaseAdapter a;
        final /* synthetic */ LoadLifecycleCallback b;
        final /* synthetic */ ConfigResponse.WaterfallBean c;
        final /* synthetic */ AdLoadManager d;

        a(AdLoadManager r1, TPBaseAdapter r2, LoadLifecycleCallback r3, ConfigResponse.WaterfallBean r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            AdLoadManager.access$000(this.d, this.a, this.b, this.c);     // Catch: Throwable -> L4
            this.b.loadNetWorkStart(this.a);     // Catch: Throwable -> L4
            this.a.loadAd();     // Catch: Throwable -> L4
            return;
        L4:
            th = move-exception;
            th.printStackTrace();
            AdLoadManager.access$100(this.d, this.c, this.a, this.b, "18", null);
        }
    }

    class b implements Runnable {
        final /* synthetic */ TPBaseAdapter a;
        final /* synthetic */ LoadLifecycleCallback b;
        final /* synthetic */ ConfigResponse.WaterfallBean c;
        final /* synthetic */ AdLoadManager d;

        b(AdLoadManager r1, TPBaseAdapter r2, LoadLifecycleCallback r3, ConfigResponse.WaterfallBean r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            AdLoadManager.access$000(this.d, this.a, this.b, this.c);     // Catch: Throwable -> L4
            this.b.loadNetWorkStart(this.a);     // Catch: Throwable -> L4
            this.a.loadAd();     // Catch: Throwable -> L4
            return;
        L4:
            th = move-exception;
            th.printStackTrace();
            AdLoadManager.access$100(this.d, this.c, this.a, this.b, "18", null);
        }
    }

    class c implements Runnable {
        final /* synthetic */ ConfigResponse.WaterfallBean a;
        final /* synthetic */ TPBaseAdapter b;
        final /* synthetic */ LoadLifecycleCallback c;
        final /* synthetic */ AdLoadManager d;

        c(AdLoadManager r1, ConfigResponse.WaterfallBean r2, TPBaseAdapter r3, LoadLifecycleCallback r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            AdLoadManager.access$200(this.d, this.a.getAdsource_placement_id());
            if (AdLoadManager.access$300(this.d).containsKey(this.b.getWaterfallBean()) == true) goto L7;
            AdIntervalManager r0 = AdIntervalManager.getInstance(this.b.getWaterfallBean());
            if (r0 == null) goto L7;
            r0.loadWaterfallFailed();
        L7:
            AdLoadManager r1 = this.d;
            AdLoadManager.access$100(r1, this.a, this.b, this.c, "3", AdLoadManager.access$400(r1));
        }
    }

    private class d implements TPLoadAdapterListener {
        TPBaseAdapter a;
        LoadLifecycleCallback b;
        final /* synthetic */ AdLoadManager c;

        class a implements Runnable {
            final /* synthetic */ TPBaseAd a;
            final /* synthetic */ d b;

            a(d r1, TPBaseAd r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                d r0 = this.b;
                AdLoadManager.access$500(r0.c, this.a, r0.a, r0.b);
            }
        }

        class b implements Runnable {
            final /* synthetic */ TPError a;
            final /* synthetic */ d b;

            b(d r1, TPError r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                ConfigResponse.WaterfallBean r2 = this.b.a.getWaterfallBean();
                if (AdLoadManager.access$300(this.b.c).containsKey(r2) == true) goto L7;
                AdIntervalManager r0 = AdIntervalManager.getInstance(r2);
                if (r0 == null) goto L7;
                r0.loadWaterfallFailed();
            L7:
                d r1 = this.b;
                AdLoadManager.access$100(r1.c, r2, r1.a, r1.b, this.a.getTpErrorCode(), this.a.getEmsg());
            }
        }

        d(AdLoadManager r1, TPBaseAdapter r2, LoadLifecycleCallback r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.tradplus.ads.base.adapter.TPLoadAdapterListener
        public void loadAdapterLoadFailed(TPError r3) {
            TPTaskManager.getInstance().getLoadThreadHandler().post(new b(this, r3));
        }

        @Override // com.tradplus.ads.base.adapter.TPLoadAdapterListener
        public void loadAdapterLoaded(TPBaseAd r3) {
            TPTaskManager.getInstance().getLoadThreadHandler().post(new a(this, r3));
        }
    }

    AdLoadManager(String r1, ArrayList<ConfigResponse.WaterfallBean> r2, int r3, int r4, int r5, LoadMode r6, boolean r7) {
        this.mWaterfallBeans = r2;
        this.mParallelNum = r3;
        this.mMinCache = r4;
        this.mAdUnitId = r1;
        this.mThreadHandler = TPTaskManager.getInstance().getThresholdThreadHandler();
        this.mOverTimeMap = new ConcurrentHashMap();
        this.mLoadFinishLayers = new HashMap();
        this.op = r5;
        this.loadMode = r6;
        this.noBidMode = r7;
    }

    static /* synthetic */ void access$000(AdLoadManager r0, TPBaseAdapter r1, LoadLifecycleCallback r2, ConfigResponse.WaterfallBean r3) {
        r0.startOverTimeRunnable(r1, r2, r3);
    }

    static /* synthetic */ void access$100(AdLoadManager r0, ConfigResponse.WaterfallBean r1, TPBaseAdapter r2, LoadLifecycleCallback r3, String r4, String r5) {
        r0.loadAdLoadFailed(r1, r2, r3, r4, r5);
    }

    static /* synthetic */ void access$200(AdLoadManager r0, String r1) {
        r0.endOverTimeRunnable(r1);
    }

    static /* synthetic */ HashMap access$300(AdLoadManager r0) {
        return r0.mLoadFinishLayers;
    }

    static /* synthetic */ String access$400(AdLoadManager r0) {
        return r0.getErrorMessage();
    }

    static /* synthetic */ void access$500(AdLoadManager r0, TPBaseAd r1, TPBaseAdapter r2, LoadLifecycleCallback r3) {
        r0.loadAdLoaded(r1, r2, r3);
    }

    private void checkParallelNum(int r3, LoadLifecycleCallback r4) {
        if (r3 <= 0) goto L7;
        int r0 = this.mMinCache - r3;
        if (this.mParallelNum <= r0) goto L7;
        this.mParallelNum = r0;
    L7:
        if (this.mParallelNum <= this.mWaterfallBeans.size()) goto L9;
        this.mParallelNum = this.mWaterfallBeans.size();
    L9:
        LogUtil.ownShow("AdLoadManager 该轮并行数currentNume = " + this.mParallelNum + ", 已缓存readyAdNum:" + r3 + " ,最小缓存数MinCache :" + this.mMinCache);
        int r5 = 0;
    L11:
        if (r5 >= this.mParallelNum) goto L13;
        int r1 = this.currentIndex;
        this.currentIndex = r1 + 1;
        loadLayerAd(r1, r4);
        r5 = r5 + 1;
        goto L11
    }

    private boolean currentCache(AdCache r5, ConfigResponse.WaterfallBean r6, LoadLifecycleCallback r7) {
        LoadMode r0 = this.loadMode;
        LoadMode r1 = LoadMode.SPEED;
        if (r0 == r1) goto L5;
    L7:
        this.mLoadFinishLayers.put(r6, 2);
        int r8 = getLoadSuccessNum();
        int r2 = AdCacheManager.getInstance().getReadyAdNum(this.mAdUnitId);
        saveHighPrice(r6);
        LogUtil.ownShow("AdLoadManager currentCache = " + r8 + ", mMinCache :" + this.mMinCache);
        if (this.loadMode != r1) goto L13;
        if (r2 == this.mMinCache) goto L14;
    L15:
        boolean r9 = false;
    L16:
        if (r9 == false) goto L18;
    L26:
        loadAllNetwork(r7, r8);
        return false;
    L18:
        if (this.mLoadFinishLayers.size() == this.mWaterfallBeans.size()) goto L26;
        if (AdMediationManager.isReload(this.op) == true) goto L26;
        if (this.currentIndex < this.mWaterfallBeans.size()) goto L25;
        return false;
    L25:
        return true;
    L14:
        r9 = true;
        goto L16
    L13:
        if (r8 != this.mParallelNum) goto L15;
    L5:
        if (this.noBidMode == true) goto L7;
        r7.currentLayerHasCache(r5);
        goto L7
    }

    private void currentLayerHasCache(AdCache r1, ConfigResponse.WaterfallBean r2, LoadLifecycleCallback r3) {
        if (currentCache(r1, r2, r3) == false) goto L6;
        int r4 = this.currentIndex;
        this.currentIndex = r4 + 1;
        loadLayerAd(r4, r3);
        return;
    }

    private void endOverTimeRunnable(String r3) {
        Runnable r0 = this.mOverTimeMap.get(r3);
        if (r0 == null) goto L5;
        this.mThreadHandler.removeCallbacks(r0);
    L5:
        this.mOverTimeMap.remove(r3);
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

    private int getLoadSuccessNum() {
        Iterator<Map.Entry<ConfigResponse.WaterfallBean, Integer>> r0 = this.mLoadFinishLayers.entrySet().iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L8;
        if (r0.next().getValue().intValue() != 1) goto L4;
        r1 = r1 + 1;
        goto L4
    L8:
        return r1;
    }

    private int isFindWaterfall(ArrayList<ConfigResponse.WaterfallBean> r4, ConfigResponse.WaterfallBean r5) {
        int r0 = 0;
    L4:
        if (r0 >= r4.size()) goto L9;
        if (TextUtils.equals(r4.get(r0).getAdsource_placement_id(), r5.getAdsource_placement_id()) == true) goto L7;
        r0 = r0 + 1;
        goto L4
    L7:
        return r0;
    L9:
        return -1;
    }

    private synchronized void loadAdLoadFailed(ConfigResponse.WaterfallBean r8, TPBaseAdapter r9, LoadLifecycleCallback r10, String r11, String r12) {
        monitor-enter(this);
        if (r8 != null) goto L7;
        this.mLoadFinishLayers.put(new ConfigResponse.WaterfallBean(), 0);     // Catch: Throwable -> L56
    L22:
        r10.loadNetWorkEnd(null, r8, r9, r11, r12);     // Catch: Throwable -> L56
        if (this.mLoadFinishLayers.size() != this.mWaterfallBeans.size()) goto L50;
        Iterator<Map.Entry<ConfigResponse.WaterfallBean, Integer>> r13 = this.mLoadFinishLayers.entrySet().iterator();     // Catch: Throwable -> L56
    L26:
        if (r13.hasNext() == false) goto L34;
        Map.Entry<ConfigResponse.WaterfallBean, Integer> r14 = r13.next();     // Catch: Throwable -> L56
        if (r14.getValue().intValue() == 1) goto L31;
        if (r14.getValue().intValue() != 2) goto L26;
    L31:
        loadAllNetwork(r10, getLoadSuccessNum());     // Catch: Throwable -> L56
        monitor-exit(this);
        return;
    L34:
        AdCache r15 = AdCacheManager.getInstance().getBottomCacheAd(this.mAdUnitId);     // Catch: Throwable -> L56
        String r16 = "11";
        if (r15 != null) goto L37;
    L40:
        if (r8 == null) goto L46;
        BiddingResponse.PayLoadInfo r17 = r8.getPayLoadInfo();     // Catch: Throwable -> L56
        if (r17 == null) goto L46;
        if (r17.getIs_exclusive() != 1) goto L46;
        r16 = "105";
    L46:
        LogUtil.ownShow("AdLoadManager loadAdLoadFailed loadAllNetwork:");     // Catch: Throwable -> L56
        r10.loadAllNetwork(r16, AdMediationManager.isReload(this.op), this.op, getLoadSuccessNum());     // Catch: Throwable -> L56
        HbTokenManager.removeUnLoadBiddingPayload(this.mAdUnitId, 0, this.mWaterfallBeans, r10);     // Catch: Throwable -> L56
        monitor-exit(this);
        return;
    L37:
        if (r15.isBottomWaterfall() == false) goto L39;
        r15.setEffectTime(0);     // Catch: Throwable -> L56
        r10.loadAdLoaded(r15);     // Catch: Throwable -> L56
    L39:
        r16 = "1";
        goto L40
    L50:
        if (this.currentIndex < this.mWaterfallBeans.size()) goto L53;
        monitor-exit(this);
        return;
    L53:
        int r18 = this.currentIndex;     // Catch: Throwable -> L56
        this.currentIndex = r18 + 1;     // Catch: Throwable -> L56
        loadLayerAd(r18, r10);     // Catch: Throwable -> L56
        monitor-exit(this);
        return;
    L7:
        if (this.mLoadFinishLayers.containsKey(r8) == false) goto L11;
        monitor-exit(this);
        return;
    L11:
        if ("3".equals(r11) == false) goto L14;
        HashMap<ConfigResponse.WaterfallBean, Integer> r1 = this.mLoadFinishLayers;     // Catch: Throwable -> L56
        int r2 = 3;     // Catch: Throwable -> L56
    L13:
        r1.put(r8, r2);     // Catch: Throwable -> L56
        endOverTimeRunnable(r8.getAdsource_placement_id());     // Catch: Throwable -> L56
        if (r8.getPayLoadInfo() == null) goto L22;
        if (r8.getC2sAdapter() != null) goto L22;
        if (TextUtils.equals("2", r11) == false) goto L22;
        HbTokenManager.sendLosNotification("1", r8, r10);     // Catch: Throwable -> L56
        r8.setPayLoadInfo(null);     // Catch: Throwable -> L56
        goto L22
    L14:
        r1 = this.mLoadFinishLayers;     // Catch: Throwable -> L56
        r2 = 0;     // Catch: Throwable -> L56
    L56:
        th = move-exception;
        throw th;
    }

    private synchronized void loadAdLoaded(TPBaseAd r11, TPBaseAdapter r12, LoadLifecycleCallback r13) {
        monitor-enter(this);
        ConfigResponse.WaterfallBean r0 = r12.getWaterfallBean();     // Catch: Throwable -> L46
        boolean r2 = false;
        if (this.mLoadFinishLayers.containsKey(r0) == true) goto L6;
        this.mLoadFinishLayers.put(r0, 1);     // Catch: Throwable -> L46
        endOverTimeRunnable(r12.getAdSourcePid());     // Catch: Throwable -> L46
        saveHighPrice(r0);     // Catch: Throwable -> L46
        AdIntervalManager r1 = AdIntervalManager.getInstance(r0);     // Catch: Throwable -> L46
        if (r1 == null) goto L16;
        r1.loadWaterfallLoaded();     // Catch: Throwable -> L46
    L16:
        if (AdMediationManager.isReload(this.op) == false) goto L22;
        ConfigResponse r3 = ConfigLoadManager.getInstance().getLocalConfigResponse(this.mAdUnitId);     // Catch: Throwable -> L46
        if (r3 == null) goto L22;
        if (AdCacheManager.getInstance().getReadyAdNum(this.mAdUnitId) <= r3.getMinCache()) goto L22;
        AdCacheManager.getInstance().removeEndCache(this.mAdUnitId, 1);     // Catch: Throwable -> L46
    L22:
        AdCache r5 = new AdCache();     // Catch: Throwable -> L46
        r5.setAdapter(r12);     // Catch: Throwable -> L46
        r5.setAdObj(r11);     // Catch: Throwable -> L46
        r5.setCallback(r13);     // Catch: Throwable -> L46
        r5.setConfigBean(r0);     // Catch: Throwable -> L46
        r5.setStatus(0);     // Catch: Throwable -> L46
        AdCacheManager.getInstance().saveWaterfallCache(this.mAdUnitId, r5, this.mWaterfallBeans.indexOf(r0));     // Catch: Throwable -> L46
        r13.loadNetWorkEnd(r5, r12.getWaterfallBean(), r12, "1", null);     // Catch: Throwable -> L46
        if (TextUtils.isEmpty(r12.getPayLoadStr()) == true) goto L25;
    L26:
        HbTokenManager.sendWinOrDisplayNotification(true, r12, r13);     // Catch: Throwable -> L46
    L27:
        int r14 = AdCacheManager.getInstance().getReadyAdNum(this.mAdUnitId);     // Catch: Throwable -> L46
        int r15 = getLoadSuccessNum();     // Catch: Throwable -> L46
        if (this.loadMode != LoadMode.SPEED) goto L33;
        if (r14 == this.mMinCache) goto L34;
    L35:
        if (r2 == false) goto L37;
    L38:
        loadAllNetwork(r13, r15);     // Catch: Throwable -> L46
    L39:
        LogUtil.ownShow("AdLoadManager loadAdLoaded tempHasCache:" + r14 + ", ParallelNum:" + this.mParallelNum + ", MinCache:" + this.mMinCache);     // Catch: Throwable -> L46
        int r16 = this.mParallelNum;     // Catch: Throwable -> L46
        int r4 = this.mMinCache;     // Catch: Throwable -> L46
        if (r16 < r4) goto L42;
    L44:
        monitor-exit(this);
        return;
    L42:
        if ((r14 + (r16 - 1)) >= r4) goto L44;
        int r17 = this.currentIndex;     // Catch: Throwable -> L46
        this.currentIndex = r17 + 1;     // Catch: Throwable -> L46
        loadLayerAd(r17, r13);     // Catch: Throwable -> L46
        goto L44
    L37:
        if (this.mLoadFinishLayers.size() != this.mWaterfallBeans.size()) goto L39;
    L34:
        r2 = true;
        goto L35
    L33:
        if (r15 != this.mParallelNum) goto L35;
    L25:
        if (r0.getC2sAdapter() == null) goto L27;
    L6:
        if (3 == this.mLoadFinishLayers.get(r0).intValue()) goto L8;
    L10:
        monitor-exit(this);
        return;
    L8:
        if (AdCacheManager.getInstance().isExistCache(this.mAdUnitId, r0) != null) goto L10;
        AdCache r6 = new AdCache();     // Catch: Throwable -> L46
        r6.setAdapter(r12);     // Catch: Throwable -> L46
        r6.setAdObj(r11);     // Catch: Throwable -> L46
        r6.setCallback(r13);     // Catch: Throwable -> L46
        r6.setConfigBean(r0);     // Catch: Throwable -> L46
        r6.setStatus(0);     // Catch: Throwable -> L46
        AdCacheManager.getInstance().saveWaterfallCache(this.mAdUnitId, r6, this.mWaterfallBeans.indexOf(r0));     // Catch: Throwable -> L46
        r13.loadNetWorkTimeoutSuccess(r0, r12);     // Catch: Throwable -> L46
    L46:
        th = move-exception;
        throw th;
    }

    private void loadAdapterOnMainThread(TPBaseAdapter r3, LoadLifecycleCallback r4, ConfigResponse.WaterfallBean r5) {
        TPTaskManager.getInstance().runOnMainThread(new a(this, r3, r4, r5));
    }

    private void loadAdapterOnThread(TPBaseAdapter r3, LoadLifecycleCallback r4, ConfigResponse.WaterfallBean r5) {
        TPTaskManager.getInstance().runDyCorePool(new b(this, r3, r4, r5));
    }

    private synchronized void loadAllNetwork(LoadLifecycleCallback r4, int r5) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.isloadAllNetwork == true) goto L6;
        r4.loadAllNetwork("1", AdMediationManager.isReload(this.op), this.op, r5);     // Catch: Throwable -> L8
        HbTokenManager.removeUnLoadBiddingPayload(this.mAdUnitId, this.currentIndex, this.mWaterfallBeans, r4);     // Catch: Throwable -> L8
        this.isloadAllNetwork = true;     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }

    private void loadLayerAd(int r8, LoadLifecycleCallback r9) {
        if (r8 < this.mWaterfallBeans.size()) goto L5;
        return;
    L5:
        ConfigResponse.WaterfallBean r2 = this.mWaterfallBeans.get(r8);
        int[] r0 = this.cacheIndex;
        if (r0 != null) goto L8;
    L11:
        if (r2 != null) goto L15;
        loadAdLoadFailed(null, null, r9, "9", null);
        return;
    L15:
        if (NetWorkFrequencyUtils.getInstance().checkNetworkFrequency(r2) == true) goto L19;
        loadAdLoadFailed(r2, null, r9, "4", null);
        return;
    L19:
        if (NetWorkFrequencyUtils.getInstance().checkAdSourceFilter(r2) == true) goto L22;
        loadAdLoadFailed(r2, null, r9, "4", null);
        return;
    L22:
        AdCache r10 = AdCacheManager.getInstance().isExistCache(this.mAdUnitId, r2);
        if (r10 == null) goto L26;
        currentLayerHasCache(r10, r2, r9);
        return;
    L26:
        String r11 = r2.getCustomClassName();
        if (r2.getC2sAdapter() == null) goto L29;
        TPBaseAdapter r12 = r2.getC2sAdapter();
    L30:
        if (r12 != null) goto L34;
        loadAdLoadFailed(r2, null, r9, "13", null);
        return;
    L34:
        if (HbTokenManager.checkPayLoadInfoExist(r2) == true) goto L37;
        loadAdLoadFailed(r2, null, r9, "17", null);
        return;
    L37:
        AdIntervalManager r1 = AdIntervalManager.getInstance(r2);
        if (r1 != null) goto L40;
    L43:
        d r3 = new d(this, r12, r9);
        int r4 = this.mWaterfallBeans.indexOf(r2);
        r12.setRequestId(r9.getRequestId());
        r12.initAdapter(this.mAdUnitId, r2, r4, r3);
        if (r2.getIs_main_thread() != 0) goto L46;
        loadAdapterOnThread(r12, r9, r2);
        return;
    L46:
        loadAdapterOnMainThread(r12, r9, r2);
        return;
    L40:
        if (r1.canLoadToWaterfall() == true) goto L43;
        loadAdLoadFailed(r2, null, r9, "1107", null);
        return;
    L29:
        r12 = CustomEventFactory.create(r11);
        goto L30
    L8:
        if (r0[r8] != 1) goto L11;
        int r13 = this.currentIndex;
        this.currentIndex = r13 + 1;
        loadLayerAd(r13, r9);
    }

    private void saveHighPrice(ConfigResponse.WaterfallBean r12) {
        int r1 = this.mWaterfallBeans.indexOf(r12);     // Catch: Exception -> L45
        BiddingResponse.PayLoadInfo r2 = r12.getPayLoadInfo();     // Catch: Exception -> L45
        String r4 = null;
        if (r2 != null) goto L7;
        String r5 = String.valueOf(r12.getEcpm());     // Catch: Exception -> L45
        float r6 = (float) r12.getEcpm_cny();     // Catch: Exception -> L45
    L10:
        int r7 = r1;
    L12:
        if (r7 >= (this.mWaterfallBeans.size() - 1)) goto L26;
        r7 = r7 + 1;     // Catch: Exception -> L45
        BiddingResponse.PayLoadInfo r8 = this.mWaterfallBeans.get(r7).getPayLoadInfo();     // Catch: Exception -> L45
        if (r8 == null) goto L12;
        String r9 = r8.getHighPrice();     // Catch: Exception -> L45
        if (r9 != null) goto L19;
    L22:
        r8.setHighPrice(r5);     // Catch: Exception -> L45
        r8.setHighaspid(r12.getAdsource_placement_id());     // Catch: Exception -> L45
    L24:
        if (r6 == 0.0f) goto L12;
        r8.setPrice_cny(r6);     // Catch: Exception -> L45
        goto L12
    L19:
        if (r9.length() <= 0) goto L22;
        if (r9.equals("0") == false) goto L24;
    L26:
        Log.i("BiddingPayload", "saveHighPrice beanPrice: " + r5);     // Catch: Exception -> L45
        if (r2 != null) goto L29;
        return;
    L29:
        int r3 = r1 + 1;     // Catch: Exception -> L45
        if (r3 >= this.mWaterfallBeans.size()) goto L43;
        ConfigResponse.WaterfallBean r13 = this.mWaterfallBeans.get(r3);     // Catch: Exception -> L45
        if (r13 != null) goto L34;
        return;
    L34:
        BiddingResponse.PayLoadInfo r10 = r13.getPayLoadInfo();     // Catch: Exception -> L45
        if (r10 != null) goto L37;
    L39:
        if (r10 != null) goto L42;
        String r11 = String.valueOf(r13.getEcpm());     // Catch: Exception -> L45
    L41:
        r4 = r11;
    L42:
        r2.setSecondPrice(r4);     // Catch: Exception -> L45
        r2.setSecondAspid(r13.getAdsource_placement_id());     // Catch: Exception -> L45
        goto L43
    L37:
        if (r10.getExt() == null) goto L39;
        r11 = String.valueOf(r10.getExt().getValue());     // Catch: Exception -> L45
    L43:
        Log.i("BiddingPayload", "saveSecondBeanPrice: " + r4);     // Catch: Exception -> L45
        return;
    L7:
        if (r2.getExt() == null) goto L9;
        r5 = String.valueOf(r2.getExt().getValue());     // Catch: Exception -> L45
        r6 = r2.getPrice_cny();     // Catch: Exception -> L45
        goto L10
    L9:
        r5 = null;
        r6 = 0.0f;
    }

    private void startOverTimeRunnable(TPBaseAdapter r4, LoadLifecycleCallback r5, ConfigResponse.WaterfallBean r6) {
        c r0 = new c(this, r6, r4, r5);
        float r7 = r6.getLoadTimeout();
        if (r7 > 0.0f) goto L5;
    L7:
        long r8 = 60000;
    L8:
        LogUtil.ownShow("AdLoadManager startOverTimeRunnable timeout:" + r8);
        this.mThreadHandler.postDelayed(r0, r8);
        this.mOverTimeMap.put(r6.getAdsource_placement_id(), r0);
        return;
    L5:
        if (r7 > 300.0f) goto L7;
        r8 = (long) (r7 * 1000.0f);
        goto L8
    }

    public void checkCacheIndex(LoadLifecycleCallback r5) {
        if (this.loadMode == LoadMode.SPEED) goto L5;
        return;
    L5:
        int r0 = 0;
    L7:
        if (r0 >= this.mWaterfallBeans.size()) goto L15;
        ConfigResponse.WaterfallBean r1 = this.mWaterfallBeans.get(r0);
        AdCache r2 = AdCacheManager.getInstance().isExistCache(this.mAdUnitId, r1);
        if (r2 == null) goto L14;
        if (this.cacheIndex != null) goto L13;
        this.cacheIndex = new int[this.mWaterfallBeans.size()];
    L13:
        currentCache(r2, r1, r5);
        this.cacheIndex[r0] = 1;
    L14:
        r0 = r0 + 1;
        goto L7
    }

    void loadWaterfall(LoadLifecycleCallback r6) {
        int r0 = 0;
        this.currentIndex = 0;
        this.mLoadFinishLayers.clear();
        int r1 = AdCacheManager.getInstance().getReadyAdNum(this.mAdUnitId);
        if (r1 <= 0) goto L5;
        AdCacheManager.getInstance().sortWaterfallCacheByResult(this.mAdUnitId, this.mWaterfallBeans);
    L5:
        checkCacheIndex(r6);
        if (r1 <= 0) goto L12;
        int r2 = this.mMinCache;
        int r3 = r2 - r1;
        int r4 = this.mParallelNum;
        if (r4 < r2) goto L10;
        this.mParallelNum = r3;
        goto L12
    L10:
        this.mParallelNum = Math.min(r4, r3);
    L12:
        if (this.mParallelNum <= this.mWaterfallBeans.size()) goto L14;
        this.mParallelNum = this.mWaterfallBeans.size();
    L14:
        LogUtil.ownShow("AdLoadManager 该轮并行数currentNume = " + this.mParallelNum + ", 已缓存readyAdNum:" + r1 + " ,最小缓存数MinCache :" + this.mMinCache);
    L16:
        if (r0 >= this.mParallelNum) goto L18;
        int r5 = this.currentIndex;
        this.currentIndex = r5 + 1;
        loadLayerAd(r5, r6);
        r0 = r0 + 1;
        goto L16
    }
}
