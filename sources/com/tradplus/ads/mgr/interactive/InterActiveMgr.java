package com.tradplus.ads.mgr.interactive;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.adapter.interactive.TPInterActiveAdapter;
import com.tradplus.ads.base.bean.TPAdError;
import com.tradplus.ads.base.bean.TPAdInfo;
import com.tradplus.ads.base.common.IntervalLock;
import com.tradplus.ads.base.common.TPAdInfoUtils;
import com.tradplus.ads.base.common.TPTaskManager;
import com.tradplus.ads.base.config.ConfigLoadManager;
import com.tradplus.ads.base.filter.FrequencyUtils;
import com.tradplus.ads.base.network.response.ConfigResponse;
import com.tradplus.ads.common.util.CustomLogUtils;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.ads.core.AdCacheManager;
import com.tradplus.ads.core.AdMediationManager;
import com.tradplus.ads.core.GlobalImpressionManager;
import com.tradplus.ads.core.cache.AdCache;
import com.tradplus.ads.core.track.LoadAdListener;
import com.tradplus.ads.core.track.LoadLifecycleCallback;
import com.tradplus.ads.core.track.ShowAdListener;
import com.tradplus.ads.mgr.autoload.AutoLoadManager;
import com.tradplus.ads.open.DownloadListener;
import com.tradplus.ads.open.LoadAdEveryLayerListener;
import com.tradplus.ads.open.interactive.InterActiveAdListener;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class InterActiveMgr {
    private InterActiveAdListener a;
    private IntervalLock b;
    private boolean c;
    private View d;
    private String e;
    private Map<String, Object> f;
    private DownloadListener g;
    private LoadAdEveryLayerListener h;
    private boolean i;
    private boolean j;
    private boolean k;
    private TPInterActiveAdapter l;
    private LoadAdListener m;
    private final InterActiveAdListener n;

    class a implements Runnable {
        final /* synthetic */ InterActiveMgr a;

        a(InterActiveMgr r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AdCache r0 = AdCacheManager.getInstance().getReadyAd(InterActiveMgr.a(this.a));
            InterActiveMgr.a(this.a, r0);
        }
    }

    class b implements Runnable {
        final /* synthetic */ AdCache a;
        final /* synthetic */ InterActiveMgr b;

        b(InterActiveMgr r1, AdCache r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            LogUtil.ownShow("InterstitialMgr onAdLoaded set loading false");
            LogUtil.ownShow("InterstitialMgr onAdLoaded set loadSuccessButNotShow true");
            AutoLoadManager.getInstance().loadAdLoaded(InterActiveMgr.a(this.b));
            if (InterActiveMgr.b(this.b) != null) goto L5;
        L13:
            InterActiveMgr.a(this.b, true);
            LogUtil.ownShow("InterstitialMgr onAdLoaded set 1s expired");
            InterActiveMgr.e(this.b).setExpireSecond(0);
            return;
        L5:
            if (InterActiveMgr.c(this.b) == false) goto L13;
            AdCache r0 = this.a;
            if (r0 != null) goto L9;
            TPBaseAdapter r1 = null;
        L10:
            if (r1 == null) goto L12;
            InterActiveMgr.a(this.b, (TPInterActiveAdapter) r1);
        L12:
            InterActiveMgr.b(this.b).onAdLoaded(TPAdInfoUtils.getTPAdInfo(InterActiveMgr.a(this.b), r1));
            goto L13
        L9:
            r1 = r0.getAdapter();
            goto L10
        }
    }

    class c extends LoadAdListener {
        final /* synthetic */ InterActiveMgr a;

        class a implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ c b;

            a(c r1, TPBaseAdapter r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (InterActiveMgr.f(this.b.a) == null) goto L6;
                InterActiveMgr.f(this.b.a).oneLayerLoadStart(TPAdInfoUtils.getTPAdInfo(InterActiveMgr.a(this.b.a), this.a));
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ c a;

            b(c r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (InterActiveMgr.f(this.a.a) == null) goto L6;
                InterActiveMgr.f(this.a.a).onAdStartLoad(InterActiveMgr.a(this.a.a));
                return;
            }
        }

        /* JADX INFO: renamed from: com.tradplus.ads.mgr.interactive.InterActiveMgr$c$c, reason: collision with other inner class name */
        class RunnableC0648c implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ String b;
            final /* synthetic */ String c;
            final /* synthetic */ c d;

            RunnableC0648c(c r1, TPBaseAdapter r2, String r3, String r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (InterActiveMgr.b(this.d.a) == null) goto L6;
                InterActiveMgr.b(this.d.a).onAdVideoError(TPAdInfoUtils.getTPAdInfo(InterActiveMgr.a(this.d.a), this.a), new TPAdError(this.b, this.c));
                return;
            }
        }

        class d implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ c b;

            d(c r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                LogUtil.ownShow("InterstitialMgr onAdLoadFailed set loading false");
                LogUtil.ownShow("InterstitialMgr onAdLoadFailed set allLoadFail false");
                LogUtil.ownShow("InterstitialMgr onAdLoadFailed set hasCallBackToDeveloper true");
                AutoLoadManager.getInstance().loadAdNoConnect(InterActiveMgr.a(this.b.a), this.a);
                if (InterActiveMgr.b(this.b.a) != null) goto L5;
                return;
            L5:
                if (InterActiveMgr.c(this.b.a) == false) goto L9;
                InterActiveMgr.b(this.b.a).onAdFailed(new TPAdError(this.a));
                return;
            }
        }

        class e implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ c b;

            e(c r1, TPBaseAdapter r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (InterActiveMgr.b(this.b.a) == null) goto L6;
                InterActiveMgr.b(this.b.a).onAdClicked(TPAdInfoUtils.getTPAdInfo(InterActiveMgr.a(this.b.a), this.a));
                return;
            }
        }

        class f implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ c b;

            f(c r1, TPBaseAdapter r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (InterActiveMgr.b(this.b.a) == null) goto L5;
                InterActiveMgr.b(this.b.a).onAdClosed(TPAdInfoUtils.getTPAdInfo(InterActiveMgr.a(this.b.a), this.a));
            L5:
                AutoLoadManager.getInstance().adClose(InterActiveMgr.a(this.b.a));
            }
        }

        class g implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ c b;

            g(c r1, TPAdInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                GlobalImpressionManager.getInstance().onAdImpression(this.a);
                if (InterActiveMgr.b(this.b.a) == null) goto L6;
                InterActiveMgr.b(this.b.a).onAdImpression(this.a);
                return;
            }
        }

        class h implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ c b;

            h(c r1, TPBaseAdapter r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (InterActiveMgr.b(this.b.a) == null) goto L6;
                InterActiveMgr.b(this.b.a).onAdVideoStart(TPAdInfoUtils.getTPAdInfo(InterActiveMgr.a(this.b.a), this.a));
                return;
            }
        }

        class i implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ c b;

            i(c r1, TPBaseAdapter r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (InterActiveMgr.b(this.b.a) == null) goto L6;
                InterActiveMgr.b(this.b.a).onAdVideoEnd(TPAdInfoUtils.getTPAdInfo(InterActiveMgr.a(this.b.a), this.a));
                return;
            }
        }

        class j implements Runnable {
            final /* synthetic */ boolean a;
            final /* synthetic */ c b;

            j(c r1, boolean r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (InterActiveMgr.f(this.b.a) == null) goto L6;
                InterActiveMgr.f(this.b.a).onAdAllLoaded(this.a);
                return;
            }
        }

        class k implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ String b;
            final /* synthetic */ TPBaseAdapter c;
            final /* synthetic */ c d;

            k(c r1, String r2, String r3, TPBaseAdapter r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (InterActiveMgr.f(this.d.a) == null) goto L6;
                InterActiveMgr.f(this.d.a).oneLayerLoadFailed(new TPAdError(this.a, this.b), TPAdInfoUtils.getTPAdInfo(InterActiveMgr.a(this.d.a), this.c));
                return;
            }
        }

        class l implements Runnable {
            final /* synthetic */ AdCache a;
            final /* synthetic */ c b;

            l(c r1, AdCache r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (InterActiveMgr.f(this.b.a) == null) goto L10;
                AdCache r0 = this.a;
                if (r0 != null) goto L7;
                TPBaseAdapter r1 = null;
            L8:
                InterActiveMgr.f(this.b.a).oneLayerLoaded(TPAdInfoUtils.getTPAdInfo(InterActiveMgr.a(this.b.a), r1));
                return;
            L7:
                r1 = r0.getAdapter();
                goto L8
            }
        }

        c(InterActiveMgr r1) {
            this.a = r1;
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdAllLoaded(boolean r2, boolean r3) {
            if (InterActiveMgr.f(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new j(this, r2));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdClicked(TPBaseAdapter r3) {
            if (InterActiveMgr.b(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new e(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdClosed(TPBaseAdapter r3) {
            if (InterActiveMgr.b(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new f(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdLoadFailed(String r3) {
            if (InterActiveMgr.d(this.a) == true) goto L6;
            InterActiveMgr.a(this.a, true);
            AdMediationManager r0 = AdMediationManager.getInstance(InterActiveMgr.a(this.a));
            r0.setLoading(false);
            r0.setAllLoadFail();
            TPTaskManager.getInstance().runOnMainThread(new d(this, r3));
            return;
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdLoaded(AdCache r2) {
            InterActiveMgr.a(this.a, r2);
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdShow(TPBaseAdapter r3) {
            TPAdInfo r4 = TPAdInfoUtils.getTPAdInfo(InterActiveMgr.a(this.a), r3);
            TPTaskManager.getInstance().runOnMainThread(new g(this, r4));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdStartLoad() {
            if (InterActiveMgr.f(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new b(this));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdVideoEnd(TPBaseAdapter r3) {
            TPTaskManager.getInstance().runOnMainThread(new i(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdVideoError(String r3, TPBaseAdapter r4, String r5) {
            if (InterActiveMgr.b(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new RunnableC0648c(this, r4, r3, r5));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdVideoStart(TPBaseAdapter r3) {
            TPTaskManager.getInstance().runOnMainThread(new h(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void oneLayerLoadFailed(String r3, TPBaseAdapter r4, String r5) {
            if (InterActiveMgr.f(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new k(this, r3, r5, r4));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void oneLayerLoadStart(TPBaseAdapter r3) {
            if (InterActiveMgr.f(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new a(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void oneLayerLoaded(AdCache r3) {
            if (InterActiveMgr.f(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new l(this, r3));
        }
    }

    class d implements InterActiveAdListener {
        final /* synthetic */ InterActiveMgr a;

        d(InterActiveMgr r1) {
            this.a = r1;
        }

        @Override // com.tradplus.ads.open.interactive.InterActiveAdListener
        public void onAdClicked(TPAdInfo r1) {
        }

        @Override // com.tradplus.ads.open.interactive.InterActiveAdListener
        public void onAdClosed(TPAdInfo r1) {
        }

        @Override // com.tradplus.ads.open.interactive.InterActiveAdListener
        public void onAdFailed(TPAdError r1) {
        }

        @Override // com.tradplus.ads.open.interactive.InterActiveAdListener
        public void onAdImpression(TPAdInfo r1) {
        }

        @Override // com.tradplus.ads.open.interactive.InterActiveAdListener
        public void onAdLoaded(TPAdInfo r1) {
        }

        @Override // com.tradplus.ads.open.interactive.InterActiveAdListener
        public void onAdVideoEnd(TPAdInfo r1) {
        }

        @Override // com.tradplus.ads.open.interactive.InterActiveAdListener
        public void onAdVideoError(TPAdInfo r1, TPAdError r2) {
        }

        @Override // com.tradplus.ads.open.interactive.InterActiveAdListener
        public void onAdVideoStart(TPAdInfo r1) {
        }
    }

    public InterActiveMgr(Context r3, String r4) {
        this.i = false;
        this.k = false;
        this.m = new c(this);
        this.n = new d(this);
        GlobalTradPlus.getInstance().refreshContext(r3);
        this.b = new IntervalLock(1000);
        this.e = r4;
    }

    static /* synthetic */ TPInterActiveAdapter a(InterActiveMgr r0, TPInterActiveAdapter r1) {
        r0.l = r1;
        return r1;
    }

    private LoadLifecycleCallback a(AdCache r3) {
        if (r3 == null) goto L8;
        if (r3.getCallback() == null) goto L8;
        r3.getCallback().refreshListener(this.m);
        return r3.getCallback();
    L8:
        return new LoadLifecycleCallback(this.e, this.m);
    }

    static /* synthetic */ String a(InterActiveMgr r0) {
        return r0.e;
    }

    private void a(float r9) {
        if (this.j == true) goto L6;
        return;
    L6:
        if (r9 <= 0.1f) goto L8;
        r9 = r9 - 0.1f;
    L8:
        long r3 = new Float(r9 * 1000.0f).longValue();
        if (r3 > 0) goto L16;
        ConfigResponse r1 = ConfigLoadManager.getInstance().getMemoryConfigResponse(this.e);
        if (r1 == null) goto L16;
        float r7 = r1.getLoadMaxWaitTime();
        float r2 = r1.getLoadMaxWaitTime();
        if (r7 <= 0.1f) goto L15;
        r2 = r2 - 0.1f;
    L15:
        long r0 = new Float(r2 * 1000.0f).longValue();
    L17:
        if (r3 <= 0) goto L19;
    L21:
        Handler r4 = TPTaskManager.getInstance().getRefreshThreadHandler();
        a r5 = new a(this);
        if (r3 > 0) goto L25;
        r3 = r0;
    L25:
        r4.postDelayed(r5, r3);
        return;
    L19:
        if (r0 > 0) goto L21;
        return;
    L16:
        r0 = 0;
        goto L17
    }

    private void a(int r2) {
        if (this.k == false) goto L5;
    L7:
        boolean r3 = false;
    L8:
        this.j = r3;
        return;
    L5:
        if (6 != r2) goto L7;
        r3 = true;
        goto L8
    }

    static /* synthetic */ void a(InterActiveMgr r0, AdCache r1) {
        r0.b(r1);
    }

    private boolean a() {
        if (this.k == false) goto L5;
        return true;
    L5:
        if (this.j == true) goto L10;
        return false;
    L10:
        return true;
    }

    static /* synthetic */ boolean a(InterActiveMgr r0, boolean r1) {
        r0.i = r1;
        return r1;
    }

    static /* synthetic */ InterActiveAdListener b(InterActiveMgr r0) {
        return r0.a;
    }

    private void b(AdCache r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.i == true) goto L8;
        AdMediationManager r0 = AdMediationManager.getInstance(this.e);
        r0.setLoading(false);
        r0.setLoadSuccess(true);
        TPTaskManager.getInstance().runOnMainThread(new b(this, r3));
        return;
    }

    static /* synthetic */ boolean c(InterActiveMgr r0) {
        return r0.a();
    }

    static /* synthetic */ boolean d(InterActiveMgr r0) {
        return r0.i;
    }

    static /* synthetic */ IntervalLock e(InterActiveMgr r0) {
        return r0.b;
    }

    static /* synthetic */ LoadAdEveryLayerListener f(InterActiveMgr r0) {
        return r0.h;
    }

    public View getInterActiveAd() {
        AdCache r0 = AdCacheManager.getInstance().getReadyAd(this.e);
        if (r0 != null) goto L7;
        return this.d;
    L7:
        if (r0.getAdapter() == null) goto L12;
        TPInterActiveAdapter r1 = (TPInterActiveAdapter) r0.getAdapter();
        if (r1 == null) goto L12;
        this.d = r1.getInterActiveView();
    L12:
        return this.d;
    }

    public boolean isReady() {
        if (this.b.isLocked() == true) goto L5;
        this.b.setExpireSecond(1);
        this.b.tryLock();
        AdCache r0 = AdCacheManager.getInstance().getReadyAd(this.e);
        a(r0).isReady(r0);
        CustomLogUtils r1 = CustomLogUtils.getInstance();
        CustomLogUtils.TradPlusLog r2 = CustomLogUtils.TradPlusLog.ISREADY_ACTION;
        StringBuilder r3 = new StringBuilder();
        r3.append(this.e);
        r3.append(" ");
        if (r0 == null) goto L9;
        boolean r6 = true;
    L10:
        r3.append(r6);
        r1.log(r2, r3.toString());
        if (r0 == null) goto L13;
        boolean r4 = true;
    L14:
        this.c = r4;
        if (r0 != null) goto L17;
    L20:
        AutoLoadManager.getInstance().isReadyFailed(this.e, 2);
        return false;
    L17:
        if (r0.isBottomWaterfall() == true) goto L20;
        return true;
    L13:
        r4 = false;
        goto L14
    L9:
        r6 = false;
        goto L10
    L5:
        return this.c;
    }

    public void loadAd(int r5) {
        a(r5);
        AdMediationManager r0 = AdMediationManager.getInstance(this.e);
        if (r0.checkIsLoading() == false) goto L12;
        LoadAdEveryLayerListener r6 = this.h;
        if (r6 == null) goto L7;
        r6.onAdIsLoading(this.e);
    L7:
        LoadLifecycleCallback r7 = r0.getLoadCallback();
        if (r7 == null) goto L10;
        r7.refreshListener(this.m);
    L10:
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.LOAD_LOADING_ADS, this.e);
        return;
    L12:
        this.i = false;
        r0.setLoading(true);
        r0.loadAd(new LoadLifecycleCallback(this.e, this.m), r5);
    }

    public void loadAd(InterActiveAdListener r2, int r3, float r4) {
        String r0 = this.e;
        if (r0 != null) goto L5;
    L12:
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.LOAD_FAILED_NULL_UNITID);
        return;
    L5:
        if (r0.length() <= 0) goto L12;
        this.e = this.e.trim();
        if (r2 != null) goto L10;
        r2 = this.n;
    L10:
        this.a = r2;
        a(r3);
        a(r4);
        loadAd(r3);
    }

    public void onDestroy() {
        this.a = null;
        this.h = null;
        LogUtil.ownShow("onDestroy:" + this.e);
    }

    public void setAdListener(InterActiveAdListener r1) {
        this.a = r1;
    }

    public void setAllAdLoadListener(LoadAdEveryLayerListener r1) {
        this.h = r1;
    }

    public void setAutoLoadCallback(boolean r1) {
        this.k = r1;
    }

    public void setCustomParams(Map<String, Object> r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.size() <= 0) goto L8;
        GlobalTradPlus.getInstance().setUserLoadParam(this.e, r3);
        return;
    }

    public void setCustomShowData(Map<String, Object> r1) {
        this.f = r1;
    }

    public void setDownloadListener(DownloadListener r1) {
        this.g = r1;
    }

    public void showAd(String r8) {
        if (FrequencyUtils.getInstance().needShowAd(this.e) == true) goto L6;
        LoadLifecycleCallback r0 = new LoadLifecycleCallback(this.e, this.m);
        r0.showAdStart(null, r8);
        r0.showAdEnd(null, r8, "4", "frequency limited");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.e + " frequency limited");
        return;
    L6:
        AdCache r1 = AdCacheManager.getInstance().getAdCacheToShow(this.e);
        LoadLifecycleCallback r2 = a(r1);
        r2.showAdStart(r1, r8);
        if (r1 == null) goto L9;
    L12:
        if (r1 != null) goto L14;
        TPBaseAdapter r3 = this.l;
    L16:
        if ((r3 instanceof TPInterActiveAdapter) == true) goto L19;
        r2.showAdEnd(r1, r8, "104", "cache is not interactive");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.e + " cache is not interactive");
        return;
    L19:
        r3.setCustomShowData(this.f);
        TPInterActiveAdapter r5 = (TPInterActiveAdapter) r3;
        if (r5.isReady() == true) goto L23;
        r2.showAdEnd(r1, r8, "5");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.e + " not ready");
        AutoLoadManager.getInstance().isReadyFailed(this.e, 3);
        return;
    L23:
        r5.setShowListener(new ShowAdListener(r2, r3, r8));
        View r4 = this.d;
        if (r4 == null) goto L26;
        r4.setVisibility(0);
    L26:
        r5.showAd();
        r2.showAdEnd(r1, r8, "1");
        FrequencyUtils.getInstance().addFrequencyShowCount(this.e);
        return;
    L14:
        r3 = r1.getAdapter();
        goto L16
    L9:
        if (this.l != null) goto L12;
        r2.showAdEnd(null, r8, "5", "cache is null");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.e + ", No Ad Ready 没有可用广告");
        AutoLoadManager.getInstance().isReadyFailed(this.e, 3);
    }
}
