package com.tradplus.ads.core;

import android.os.Handler;
import android.text.TextUtils;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.adapter.TPLoadAdapterListener;
import com.tradplus.ads.base.bean.TPBaseAd;
import com.tradplus.ads.base.common.TPError;
import com.tradplus.ads.base.common.TPTaskManager;
import com.tradplus.ads.base.network.response.ConfigResponse;
import com.tradplus.ads.core.cache.AdCache;
import com.tradplus.ads.core.factory.CustomEventFactory;
import com.tradplus.ads.core.track.LoadLifecycleCallback;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class HbLoadManager {
    private int cacheNum;
    private int currentIndex;
    private int hbCacheNum;
    private String mAdUnitId;
    private ConcurrentHashMap<ConfigResponse.WaterfallBean, Boolean> mLoadFinishLayers;
    private HashMap<String, Runnable> mOverTimeMap;
    private Handler mThreadHandler;
    private ArrayList<ConfigResponse.WaterfallBean> mWaterfallBeans;

    class a implements Runnable {
        final /* synthetic */ LoadLifecycleCallback a;
        final /* synthetic */ HbLoadManager b;

        a(HbLoadManager r1, LoadLifecycleCallback r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            HbLoadManager.access$000(this.b, this.a);
        }
    }

    class b implements Runnable {
        final /* synthetic */ TPBaseAdapter a;
        final /* synthetic */ LoadLifecycleCallback b;
        final /* synthetic */ ConfigResponse.WaterfallBean c;
        final /* synthetic */ HbLoadManager d;

        b(HbLoadManager r1, TPBaseAdapter r2, LoadLifecycleCallback r3, ConfigResponse.WaterfallBean r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            HbLoadManager.access$100(this.d, this.a, this.b, this.c);     // Catch: Exception -> L4
            this.b.loadNetWorkStart(this.a);     // Catch: Exception -> L4
            this.a.loadAd();     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            e.printStackTrace();
            HbLoadManager.access$200(this.d, this.c, this.a, this.b, "18", null);
        }
    }

    class c implements Runnable {
        final /* synthetic */ ConfigResponse.WaterfallBean a;
        final /* synthetic */ TPBaseAdapter b;
        final /* synthetic */ LoadLifecycleCallback c;
        final /* synthetic */ HbLoadManager d;

        c(HbLoadManager r1, ConfigResponse.WaterfallBean r2, TPBaseAdapter r3, LoadLifecycleCallback r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            HbLoadManager.access$300(this.d, this.a.getAdsource_placement_id());
            HbLoadManager.access$200(this.d, this.a, this.b, this.c, "3", null);
        }
    }

    private class d implements TPLoadAdapterListener {
        TPBaseAdapter a;
        LoadLifecycleCallback b;
        final /* synthetic */ HbLoadManager c;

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
                HbLoadManager.access$400(r0.c, this.a, r0.a, r0.b);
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
                d r0 = this.b;
                HbLoadManager r1 = r0.c;
                ConfigResponse.WaterfallBean r2 = r0.a.getWaterfallBean();
                d r3 = this.b;
                HbLoadManager.access$200(r1, r2, r3.a, r3.b, this.a.getTpErrorCode(), this.a.getEmsg());
            }
        }

        d(HbLoadManager r1, TPBaseAdapter r2, LoadLifecycleCallback r3) {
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

    protected HbLoadManager(String r1, ArrayList<ConfigResponse.WaterfallBean> r2, int r3, int r4) {
        this.mAdUnitId = r1;
        this.mWaterfallBeans = r2;
        this.cacheNum = r3;
        this.hbCacheNum = r4;
        this.mThreadHandler = TPTaskManager.getInstance().getThresholdThreadHandler();
        this.mOverTimeMap = new HashMap();
        this.mLoadFinishLayers = new ConcurrentHashMap();
    }

    static /* synthetic */ void access$000(HbLoadManager r0, LoadLifecycleCallback r1) {
        r0.loadHbWaterfall(r1);
    }

    static /* synthetic */ void access$100(HbLoadManager r0, TPBaseAdapter r1, LoadLifecycleCallback r2, ConfigResponse.WaterfallBean r3) {
        r0.startOverTimeRunnable(r1, r2, r3);
    }

    static /* synthetic */ void access$200(HbLoadManager r0, ConfigResponse.WaterfallBean r1, TPBaseAdapter r2, LoadLifecycleCallback r3, String r4, String r5) {
        r0.loadAdLoadFailed(r1, r2, r3, r4, r5);
    }

    static /* synthetic */ void access$300(HbLoadManager r0, String r1) {
        r0.endOverTimeRunnable(r1);
    }

    static /* synthetic */ void access$400(HbLoadManager r0, TPBaseAd r1, TPBaseAdapter r2, LoadLifecycleCallback r3) {
        r0.loadAdLoaded(r1, r2, r3);
    }

    private void checkAndLoadLayerAd(int r5, LoadLifecycleCallback r6) {
        if (r5 >= this.mWaterfallBeans.size()) goto L5;
        ConfigResponse.WaterfallBean r7 = this.mWaterfallBeans.get(r5);
        if (r7 != null) goto L14;
        return;
    L14:
        if (r7.getNew_sort_type() != 9) goto L19;
        AdCache r0 = AdCacheManager.getInstance().isExistHbCache(this.mAdUnitId, r7);
        if (r0 != null) goto L18;
        loadHbLayerAd(r7, r6);
        return;
    L18:
        this.mLoadFinishLayers.put(r7, Boolean.TRUE);
        checkIsOver(r0, true, r6);
        return;
    L19:
        AdCache r8 = AdCacheManager.getInstance().isExistCache(this.mAdUnitId, r7);
        if (r8 != null) goto L22;
        int r9 = this.currentIndex + 1;
        this.currentIndex = r9;
        checkAndLoadLayerAd(r9, r6);
        return;
    L22:
        checkIsOver(r8, false, r6);
        return;
    L5:
        if (getLoadSuccessNum() <= 0) goto L7;
        String r10 = "1";
    L8:
        r6.loadAllNetwork(r10, false, 0, 0);
        return;
    L7:
        r10 = "11";
        goto L8
    }

    private void checkIsOver(AdCache r4, boolean r5, LoadLifecycleCallback r6) {
        saveHighPrice(r4.getConfigBean());
        String r7 = "1";
        if (r5 == true) goto L12;
        int r8 = AdCacheManager.getInstance().getReadyAdNum(this.mAdUnitId);
        if (r8 >= this.cacheNum) goto L7;
        int r9 = this.currentIndex + 1;
        this.currentIndex = r9;
        checkAndLoadLayerAd(r9, r6);
        return;
    L7:
        if (r8 > 0) goto L10;
        r7 = "11";
    L10:
        r6.loadAllNetwork(r7, false, 0, 0);
        return;
    L12:
        int r10 = getLoadSuccessNum();
        if (r10 >= this.hbCacheNum) goto L15;
        int r11 = this.currentIndex + 1;
        this.currentIndex = r11;
        checkAndLoadLayerAd(r11, r6);
        return;
    L15:
        if (r10 > 0) goto L18;
        r7 = "11";
    L18:
        r6.loadAllNetwork(r7, false, 0, 0);
    }

    private synchronized void endOverTimeRunnable(String r3) {
        monitor-enter(this);
        Runnable r0 = this.mOverTimeMap.get(r3);     // Catch: Throwable -> L9
        if (r0 == null) goto L6;
        this.mThreadHandler.removeCallbacks(r0);     // Catch: Throwable -> L9
    L6:
        this.mOverTimeMap.remove(r3);     // Catch: Throwable -> L9
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    private int getLoadSuccessNum() {
        Iterator<Map.Entry<ConfigResponse.WaterfallBean, Boolean>> r0 = this.mLoadFinishLayers.entrySet().iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L8;
        if (r0.next().getValue().booleanValue() == false) goto L4;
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

    private synchronized void loadAdLoadFailed(ConfigResponse.WaterfallBean r7, TPBaseAdapter r8, LoadLifecycleCallback r9, String r10, String r11) {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.mLoadFinishLayers.containsKey(r7) == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        this.mLoadFinishLayers.put(r7, Boolean.FALSE);     // Catch: Throwable -> L14
        endOverTimeRunnable(r7.getAdsource_placement_id());     // Catch: Throwable -> L14
        if (r7.getPayLoadInfo() == null) goto L11;
        if (r8 == null) goto L11;
        HbTokenManager.sendLosNotification("1", r7, r9);     // Catch: Throwable -> L14
    L11:
        r9.loadNetWorkEnd(null, r7, r8, r10, r11);     // Catch: Throwable -> L14
        int r12 = this.currentIndex + 1;     // Catch: Throwable -> L14
        this.currentIndex = r12;     // Catch: Throwable -> L14
        checkAndLoadLayerAd(r12, r9);     // Catch: Throwable -> L14
        monitor-exit(this);
    }

    private synchronized void loadAdLoaded(TPBaseAd r9, TPBaseAdapter r10, LoadLifecycleCallback r11) {
        monitor-enter(this);
        ConfigResponse.WaterfallBean r0 = r10.getWaterfallBean();     // Catch: Throwable -> L13
        if (this.mLoadFinishLayers.containsKey(r0) == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        this.mLoadFinishLayers.put(r0, Boolean.TRUE);     // Catch: Throwable -> L13
        endOverTimeRunnable(r10.getAdSourcePid());     // Catch: Throwable -> L13
        AdCache r1 = new AdCache();     // Catch: Throwable -> L13
        r1.setAdapter(r10);     // Catch: Throwable -> L13
        r1.setAdObj(r9);     // Catch: Throwable -> L13
        r1.setCallback(r11);     // Catch: Throwable -> L13
        r1.setConfigBean(r0);     // Catch: Throwable -> L13
        r1.setStatus(0);     // Catch: Throwable -> L13
        AdCacheManager.getInstance().saveHbCache(this.mAdUnitId, r1);     // Catch: Throwable -> L13
        if (r0.getPayLoadInfo() == null) goto L10;
        HbTokenManager.sendWinOrDisplayNotification(true, r10, r11);     // Catch: Throwable -> L13
    L10:
        r11.loadNetWorkEnd(r1, r10.getWaterfallBean(), r10, "1", null);     // Catch: Throwable -> L13
        checkIsOver(r1, true, r11);     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L13:
        th = move-exception;
        throw th;
    }

    private void loadAdapterOnThread(TPBaseAdapter r3, LoadLifecycleCallback r4, ConfigResponse.WaterfallBean r5) {
        TPTaskManager.getInstance().runOnMainThread(new b(this, r3, r4, r5));
    }

    private void loadHbLayerAd(ConfigResponse.WaterfallBean r8, LoadLifecycleCallback r9) {
        TPBaseAdapter r0 = CustomEventFactory.create(r8.getCustomClassName());
        if (r0 != null) goto L6;
        loadAdLoadFailed(r8, null, r9, "13", null);
        return;
    L6:
        d r1 = new d(this, r0, r9);
        r0.initAdapter(this.mAdUnitId, r8, -1, r1);
        loadAdapterOnThread(r0, r9, r8);
    }

    private void loadHbWaterfall(LoadLifecycleCallback r3) {
        ArrayList<ConfigResponse.WaterfallBean> r0 = this.mWaterfallBeans;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() <= 0) goto L10;
        this.currentIndex = 0;
        this.mLoadFinishLayers.clear();
        checkAndLoadLayerAd(0, r3);
        return;
    }

    private void saveHighPrice(ConfigResponse.WaterfallBean r6) {
        int r0 = this.mWaterfallBeans.indexOf(r6);
    L18:
        th = move-exception;
        th.printStackTrace();
        return;
    L4:
        if (r6.getPayLoadInfo() != null) goto L6;
        double r1 = r6.getEcpm();     // Catch: Throwable -> L18
    L7:
        String r2 = String.valueOf(r1);     // Catch: Throwable -> L18
    L8:
        if (r0 >= (this.mWaterfallBeans.size() - 1)) goto L29;
        r0 = r0 + 1;     // Catch: Throwable -> L18
        ConfigResponse.WaterfallBean r3 = this.mWaterfallBeans.get(r0);     // Catch: Throwable -> L18
        if (r3.getPayLoadInfo() == null) goto L8;
        float r4 = Float.valueOf(r2).floatValue();     // Catch: Throwable -> L18
        if (r3.getPayLoadInfo().getHighPrice() == null) goto L16;
        r4 = Math.max(r4, Float.valueOf(r3.getPayLoadInfo().getHighPrice()).floatValue());     // Catch: Throwable -> L18
    L16:
        r3.getPayLoadInfo().setHighPrice(String.valueOf(r4));     // Catch: Throwable -> L18
        r3.getPayLoadInfo().setHighaspid(r6.getAdsource_placement_id());     // Catch: Throwable -> L18
        goto L8
    L29:
        return;
    L6:
        r1 = r6.getPayLoadInfo().getPrice();     // Catch: Throwable -> L18
        goto L7
    }

    private synchronized void startOverTimeRunnable(TPBaseAdapter r4, LoadLifecycleCallback r5, ConfigResponse.WaterfallBean r6) {
        monitor-enter(this);
        c r0 = new c(this, r6, r4, r5);     // Catch: Throwable -> L6
        this.mThreadHandler.postDelayed(r0, 60000);     // Catch: Throwable -> L6
        this.mOverTimeMap.put(r6.getAdsource_placement_id(), r0);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    protected void loadHbAd(LoadLifecycleCallback r3) {
        TPTaskManager.getInstance().runNormalTask(new a(this, r3));
    }
}
