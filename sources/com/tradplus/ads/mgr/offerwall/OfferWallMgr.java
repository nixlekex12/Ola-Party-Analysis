package com.tradplus.ads.mgr.offerwall;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPBalanceAdapterListener;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.adapter.offerwall.TPOfferWallAdapter;
import com.tradplus.ads.base.bean.TPAdError;
import com.tradplus.ads.base.bean.TPAdInfo;
import com.tradplus.ads.base.common.IntervalLock;
import com.tradplus.ads.base.common.TPAdInfoUtils;
import com.tradplus.ads.base.common.TPCallbackManager;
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
import com.tradplus.ads.open.LoadFailedListener;
import com.tradplus.ads.open.offerwall.OffWallBalanceListener;
import com.tradplus.ads.open.offerwall.OfferWallAdListener;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class OfferWallMgr {
    private OfferWallAdListener a;
    private IntervalLock b;
    private boolean c;
    private long d;
    private TPOfferWallAdapter e;
    private OffWallBalanceListener f;
    private LoadFailedListener g;
    private String h;
    private Map<String, Object> i;
    private DownloadListener j;
    private LoadAdEveryLayerListener k;
    private boolean l;
    private boolean m;
    private boolean n;
    private TPBalanceAdapterListener o;
    private LoadAdListener p;
    private final OfferWallAdListener q;

    class a implements Runnable {
        final /* synthetic */ OfferWallMgr a;

        a(OfferWallMgr r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AdCache r0 = AdCacheManager.getInstance().getReadyAd(OfferWallMgr.a(this.a));
            OfferWallMgr.a(this.a, r0);
        }
    }

    class b implements Runnable {
        final /* synthetic */ Activity a;
        final /* synthetic */ String b;
        final /* synthetic */ OfferWallMgr c;

        b(OfferWallMgr r1, Activity r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.showAd(this.a, this.b);
        }
    }

    class c implements TPBalanceAdapterListener {
        final /* synthetic */ OfferWallMgr a;

        c(OfferWallMgr r1) {
            this.a = r1;
        }

        @Override // com.tradplus.ads.base.adapter.TPBalanceAdapterListener
        public void awardCurrencyFailed(String r2) {
            if (OfferWallMgr.c(this.a) == null) goto L6;
            OfferWallMgr.c(this.a).awardCurrencyFailed(r2);
            return;
        }

        @Override // com.tradplus.ads.base.adapter.TPBalanceAdapterListener
        public void awardCurrencySuccess(int r2, String r3) {
            if (OfferWallMgr.c(this.a) == null) goto L6;
            OfferWallMgr.c(this.a).awardCurrencySuccess(r2, r3);
            return;
        }

        @Override // com.tradplus.ads.base.adapter.TPBalanceAdapterListener
        public void currencyBalanceFailed(String r2) {
            if (OfferWallMgr.c(this.a) == null) goto L6;
            OfferWallMgr.c(this.a).currencyBalanceFailed(r2);
            return;
        }

        @Override // com.tradplus.ads.base.adapter.TPBalanceAdapterListener
        public void currencyBalanceSuccess(int r2, String r3) {
            if (OfferWallMgr.c(this.a) == null) goto L6;
            OfferWallMgr.c(this.a).currencyBalanceSuccess(r2, r3);
            return;
        }

        @Override // com.tradplus.ads.base.adapter.TPBalanceAdapterListener
        public void setUserIdFailed(String r2) {
            if (OfferWallMgr.c(this.a) == null) goto L6;
            OfferWallMgr.c(this.a).setUserIdFailed(r2);
            return;
        }

        @Override // com.tradplus.ads.base.adapter.TPBalanceAdapterListener
        public void setUserIdSuccess() {
            if (OfferWallMgr.c(this.a) == null) goto L6;
            OfferWallMgr.c(this.a).setUserIdSuccess();
            return;
        }

        @Override // com.tradplus.ads.base.adapter.TPBalanceAdapterListener
        public void spendCurrencyFailed(String r2) {
            if (OfferWallMgr.c(this.a) == null) goto L6;
            OfferWallMgr.c(this.a).spendCurrencyFailed(r2);
            return;
        }

        @Override // com.tradplus.ads.base.adapter.TPBalanceAdapterListener
        public void spendCurrencySuccess(int r2, String r3) {
            if (OfferWallMgr.c(this.a) == null) goto L6;
            OfferWallMgr.c(this.a).spendCurrencySuccess(r2, r3);
            return;
        }
    }

    class d implements Runnable {
        final /* synthetic */ AdCache a;
        final /* synthetic */ OfferWallMgr b;

        d(OfferWallMgr r1, AdCache r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AutoLoadManager.getInstance().loadAdLoaded(OfferWallMgr.a(this.b));
            OfferWallMgr r0 = this.b;
            AdCache r1 = this.a;
            if (r1 != null) goto L6;
        L8:
            TPOfferWallAdapter r2 = null;
        L9:
            OfferWallMgr.a(r0, r2);
            if (OfferWallMgr.d(this.b) == null) goto L13;
            OfferWallMgr.d(this.b).setBalanceListener(OfferWallMgr.e(this.b));
        L13:
            if (OfferWallMgr.f(this.b) != null) goto L15;
        L17:
            LogUtil.ownShow("OfferWallMgr onAdLoaded set 1s expired");
            OfferWallMgr.h(this.b).setExpireSecond(0);
            return;
        L15:
            if (OfferWallMgr.g(this.b) == false) goto L17;
            OfferWallMgr.f(this.b).onAdLoaded(TPAdInfoUtils.getTPAdInfo(OfferWallMgr.a(this.b), OfferWallMgr.d(this.b)));
            goto L17
        L6:
            if ((r1.getAdapter() instanceof TPOfferWallAdapter) == false) goto L8;
            r2 = (TPOfferWallAdapter) this.a.getAdapter();
            goto L9
        }
    }

    class e extends LoadAdListener {
        final /* synthetic */ OfferWallMgr a;

        class a implements Runnable {
            final /* synthetic */ e a;

            a(e r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (OfferWallMgr.b(this.a.a) == null) goto L6;
                OfferWallMgr.b(this.a.a).onAdStartLoad(OfferWallMgr.a(this.a.a));
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ ConfigResponse.WaterfallBean a;
            final /* synthetic */ String b;
            final /* synthetic */ e c;

            b(e r1, ConfigResponse.WaterfallBean r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (OfferWallMgr.b(this.c.a) == null) goto L6;
                OfferWallMgr.b(this.c.a).onBiddingStart(new TPAdInfo(OfferWallMgr.a(this.c.a), this.a, 0, this.b, false));
                return;
            }
        }

        class c implements Runnable {
            final /* synthetic */ ConfigResponse.WaterfallBean a;
            final /* synthetic */ long b;
            final /* synthetic */ String c;
            final /* synthetic */ boolean d;
            final /* synthetic */ String e;
            final /* synthetic */ e f;

            c(e r1, ConfigResponse.WaterfallBean r2, long r3, String r5, boolean r6, String r7) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r5;
                this.d = r6;
                this.e = r7;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (OfferWallMgr.b(this.f.a) == null) goto L6;
                OfferWallMgr.b(this.f.a).onBiddingEnd(new TPAdInfo(OfferWallMgr.a(this.f.a), this.a, this.b, this.c, this.d), new TPAdError(this.e));
                return;
            }
        }

        class d implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ String b;
            final /* synthetic */ String c;
            final /* synthetic */ e d;

            d(e r1, TPBaseAdapter r2, String r3, String r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (OfferWallMgr.f(this.d.a) == null) goto L6;
                OfferWallMgr.f(this.d.a).onAdVideoError(TPAdInfoUtils.getTPAdInfo(OfferWallMgr.a(this.d.a), this.a), new TPAdError(this.b, this.c));
                return;
            }
        }

        /* JADX INFO: renamed from: com.tradplus.ads.mgr.offerwall.OfferWallMgr$e$e, reason: collision with other inner class name */
        class RunnableC0654e implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ e b;

            RunnableC0654e(e r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                AutoLoadManager.getInstance().loadAdNoConnect(OfferWallMgr.a(this.b.a), this.a);
                TPAdError r0 = new TPAdError(this.a);
                if (OfferWallMgr.f(this.b.a) == null) goto L8;
                if (OfferWallMgr.g(this.b.a) == false) goto L8;
                OfferWallMgr.f(this.b.a).onAdFailed(r0);
            L8:
                if (OfferWallMgr.j(this.b.a) == null) goto L11;
                OfferWallMgr.j(this.b.a).onAdLoadFailed(r0, OfferWallMgr.a(this.b.a));
                return;
            }
        }

        class f implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ e b;

            f(e r1, TPBaseAdapter r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (OfferWallMgr.f(this.b.a) == null) goto L6;
                OfferWallMgr.f(this.b.a).onAdClicked(TPAdInfoUtils.getTPAdInfo(OfferWallMgr.a(this.b.a), this.a));
                return;
            }
        }

        class g implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ e b;

            g(e r1, TPBaseAdapter r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (OfferWallMgr.f(this.b.a) == null) goto L6;
                OfferWallMgr.f(this.b.a).onAdClosed(TPAdInfoUtils.getTPAdInfo(OfferWallMgr.a(this.b.a), this.a));
                return;
            }
        }

        class h implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ e b;

            h(e r1, TPAdInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                GlobalImpressionManager.getInstance().onAdImpression(this.a);
                if (OfferWallMgr.f(this.b.a) == null) goto L6;
                OfferWallMgr.f(this.b.a).onAdImpression(this.a);
                return;
            }
        }

        class i implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ String b;
            final /* synthetic */ int c;
            final /* synthetic */ e d;

            i(e r1, TPBaseAdapter r2, String r3, int r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (OfferWallMgr.f(this.d.a) == null) goto L6;
                OfferWallMgr.f(this.d.a).onAdReward(TPAdInfoUtils.getTPAdInfo(OfferWallMgr.a(this.d.a), this.a, this.b, this.c));
                return;
            }
        }

        class j implements Runnable {
            final /* synthetic */ boolean a;
            final /* synthetic */ e b;

            j(e r1, boolean r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (OfferWallMgr.b(this.b.a) == null) goto L6;
                OfferWallMgr.b(this.b.a).onAdAllLoaded(this.a);
                return;
            }
        }

        class k implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ String b;
            final /* synthetic */ TPBaseAdapter c;
            final /* synthetic */ e d;

            k(e r1, String r2, String r3, TPBaseAdapter r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (OfferWallMgr.b(this.d.a) == null) goto L6;
                OfferWallMgr.b(this.d.a).oneLayerLoadFailed(new TPAdError(this.a, this.b), TPAdInfoUtils.getTPAdInfo(OfferWallMgr.a(this.d.a), this.c));
                return;
            }
        }

        class l implements Runnable {
            final /* synthetic */ AdCache a;
            final /* synthetic */ e b;

            l(e r1, AdCache r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (OfferWallMgr.b(this.b.a) == null) goto L10;
                AdCache r0 = this.a;
                if (r0 != null) goto L7;
                TPBaseAdapter r1 = null;
            L8:
                OfferWallMgr.b(this.b.a).oneLayerLoaded(TPAdInfoUtils.getTPAdInfo(OfferWallMgr.a(this.b.a), r1));
                return;
            L7:
                r1 = r0.getAdapter();
                goto L8
            }
        }

        class m implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ e b;

            m(e r1, TPBaseAdapter r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (OfferWallMgr.b(this.b.a) == null) goto L6;
                OfferWallMgr.b(this.b.a).oneLayerLoadStart(TPAdInfoUtils.getTPAdInfo(OfferWallMgr.a(this.b.a), this.a));
                return;
            }
        }

        e(OfferWallMgr r1) {
            this.a = r1;
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdAllLoaded(boolean r2, boolean r3) {
            if (r2 == true) goto L6;
            if (r3 == true) goto L6;
            AutoLoadManager.getInstance().loadAdFailed(OfferWallMgr.a(this.a));
        L6:
            if (OfferWallMgr.b(this.a) != null) goto L8;
            return;
        L8:
            TPTaskManager.getInstance().runOnMainThread(new j(this, r2));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdClicked(TPBaseAdapter r3) {
            if (OfferWallMgr.f(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new f(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdClosed(TPBaseAdapter r3) {
            AutoLoadManager.getInstance().adClose(OfferWallMgr.a(this.a));
            if (OfferWallMgr.f(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new g(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdLoadFailed(String r3) {
            if ("12" != r3) goto L6;
            AutoLoadManager.getInstance().loadAdFailed(OfferWallMgr.a(this.a));
        L6:
            if (OfferWallMgr.i(this.a) == true) goto L9;
            OfferWallMgr.a(this.a, true);
            AdMediationManager r0 = AdMediationManager.getInstance(OfferWallMgr.a(this.a));
            r0.setLoading(false);
            LogUtil.ownShow("OfferWallMgr onAdLoadFailed set loading false");
            LogUtil.ownShow("OfferWallMgr onAdLoadFailed set allLoadFail false");
            LogUtil.ownShow("OfferWallMgr onAdLoadFailed set hasCallBackToDeveloper true");
            r0.setAllLoadFail();
            TPTaskManager.getInstance().runOnMainThread(new RunnableC0654e(this, r3));
            return;
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdLoaded(AdCache r2) {
            OfferWallMgr.a(this.a, r2);
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdShow(TPBaseAdapter r4) {
            TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(OfferWallMgr.a(this.a), r4);
            OfferWallMgr.a(this.a, r4, r0, 1);
            TPTaskManager.getInstance().runOnMainThread(new h(this, r0));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdStartLoad() {
            if (OfferWallMgr.b(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new a(this));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdVideoError(String r3, TPBaseAdapter r4, String r5) {
            if (OfferWallMgr.f(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new d(this, r4, r3, r5));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onBiddingEnd(ConfigResponse.WaterfallBean r12, long r13, boolean r15, String r16, String r17) {
            if (OfferWallMgr.b(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new c(this, r12, r13, r17, r15, r16));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onBiddingStart(ConfigResponse.WaterfallBean r3, String r4) {
            if (OfferWallMgr.b(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new b(this, r3, r4));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onReward(TPBaseAdapter r3, String r4, int r5) {
            if (OfferWallMgr.f(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new i(this, r3, r4, r5));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void oneLayerLoadFailed(String r3, TPBaseAdapter r4, String r5) {
            if (r4 == null) goto L5;
            OfferWallMgr.a(this.a, (TPOfferWallAdapter) r4);
        L5:
            if (OfferWallMgr.d(this.a) == null) goto L8;
            OfferWallMgr.d(this.a).setBalanceListener(OfferWallMgr.e(this.a));
        L8:
            if (OfferWallMgr.b(this.a) != null) goto L10;
            return;
        L10:
            TPTaskManager.getInstance().runOnMainThread(new k(this, r3, r5, r4));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void oneLayerLoadStart(TPBaseAdapter r3) {
            if (OfferWallMgr.b(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new m(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void oneLayerLoaded(AdCache r3) {
            if (OfferWallMgr.b(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new l(this, r3));
        }
    }

    class f implements OfferWallAdListener {
        final /* synthetic */ OfferWallMgr a;

        f(OfferWallMgr r1) {
            this.a = r1;
        }

        @Override // com.tradplus.ads.open.offerwall.OfferWallAdListener
        public void onAdClicked(TPAdInfo r1) {
        }

        @Override // com.tradplus.ads.open.offerwall.OfferWallAdListener
        public void onAdClosed(TPAdInfo r1) {
        }

        @Override // com.tradplus.ads.open.offerwall.OfferWallAdListener
        public void onAdFailed(TPAdError r1) {
        }

        @Override // com.tradplus.ads.open.offerwall.OfferWallAdListener
        public void onAdImpression(TPAdInfo r1) {
        }

        @Override // com.tradplus.ads.open.offerwall.OfferWallAdListener
        public void onAdLoaded(TPAdInfo r1) {
        }

        @Override // com.tradplus.ads.open.offerwall.OfferWallAdListener
        public void onAdReward(TPAdInfo r1) {
        }

        @Override // com.tradplus.ads.open.offerwall.OfferWallAdListener
        public void onAdVideoError(TPAdInfo r1, TPAdError r2) {
        }
    }

    public OfferWallMgr(Context r3, String r4) {
        this.m = false;
        this.n = false;
        this.o = new c(this);
        this.p = new e(this);
        this.q = new f(this);
        GlobalTradPlus.getInstance().refreshContext(r3);
        this.h = r4;
        this.b = new IntervalLock(1000);
        this.d = System.currentTimeMillis();
    }

    static /* synthetic */ TPOfferWallAdapter a(OfferWallMgr r0, TPOfferWallAdapter r1) {
        r0.e = r1;
        return r1;
    }

    private LoadLifecycleCallback a(AdCache r3) {
        if (r3 == null) goto L8;
        if (r3.getCallback() == null) goto L8;
        r3.getCallback().refreshListener(this.p);
        return r3.getCallback();
    L8:
        return new LoadLifecycleCallback(this.h, this.p);
    }

    static /* synthetic */ String a(OfferWallMgr r0) {
        return r0.h;
    }

    private void a(float r9) {
        if (this.l == true) goto L6;
        return;
    L6:
        if (r9 <= 0.1f) goto L8;
        r9 = r9 - 0.1f;
    L8:
        long r3 = new Float(r9 * 1000.0f).longValue();
        if (r3 > 0) goto L16;
        ConfigResponse r1 = ConfigLoadManager.getInstance().getMemoryConfigResponse(this.h);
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
        if (this.m == false) goto L5;
    L7:
        boolean r3 = false;
    L8:
        this.l = r3;
        return;
    L5:
        if (6 != r2) goto L7;
        r3 = true;
        goto L8
    }

    private void a(TPBaseAdapter r3, TPAdInfo r4, int r5) {
        new TPCallbackManager(this.h, r5, r3, r4).startCallbackRequest();
    }

    static /* synthetic */ void a(OfferWallMgr r0, TPBaseAdapter r1, TPAdInfo r2, int r3) {
        r0.a(r1, r2, r3);
    }

    static /* synthetic */ void a(OfferWallMgr r0, AdCache r1) {
        r0.b(r1);
    }

    private boolean a() {
        if (this.m == false) goto L5;
        return true;
    L5:
        if (this.l == true) goto L10;
        return false;
    L10:
        return true;
    }

    static /* synthetic */ boolean a(OfferWallMgr r0, boolean r1) {
        r0.n = r1;
        return r1;
    }

    static /* synthetic */ LoadAdEveryLayerListener b(OfferWallMgr r0) {
        return r0.k;
    }

    private void b(AdCache r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (this.n == true) goto L8;
        this.n = true;
        AdMediationManager r1 = AdMediationManager.getInstance(this.h);
        LogUtil.ownShow("OfferWallMgr onAdLoaded set loading false");
        LogUtil.ownShow("OfferWallMgr onAdLoaded set loadSuccessButNotShow true");
        r1.setLoading(false);
        r1.setLoadSuccess(true);
        TPTaskManager.getInstance().runOnMainThread(new d(this, r4));
        return;
    }

    static /* synthetic */ OffWallBalanceListener c(OfferWallMgr r0) {
        return r0.f;
    }

    static /* synthetic */ TPOfferWallAdapter d(OfferWallMgr r0) {
        return r0.e;
    }

    static /* synthetic */ TPBalanceAdapterListener e(OfferWallMgr r0) {
        return r0.o;
    }

    static /* synthetic */ OfferWallAdListener f(OfferWallMgr r0) {
        return r0.a;
    }

    static /* synthetic */ boolean g(OfferWallMgr r0) {
        return r0.a();
    }

    static /* synthetic */ IntervalLock h(OfferWallMgr r0) {
        return r0.b;
    }

    static /* synthetic */ boolean i(OfferWallMgr r0) {
        return r0.n;
    }

    static /* synthetic */ LoadFailedListener j(OfferWallMgr r0) {
        return r0.g;
    }

    public void awardCurrency(int r2) {
        TPOfferWallAdapter r0 = this.e;
        if (r0 == null) goto L6;
        r0.awardCurrency(r2);
        return;
    }

    public boolean entryAdScenario(String r5) {
        AdCache r0 = AdCacheManager.getInstance().getReadyAd(this.h);
        a(r0).entryScenario(r5, r0, this.d);
        AutoLoadManager.getInstance().checkReloadAdExpired(this.h, 9);
        if (r0 != null) goto L6;
        return false;
    L6:
        return true;
    }

    public void getCurrencyBalance() {
        TPOfferWallAdapter r0 = this.e;
        if (r0 == null) goto L6;
        r0.getCurrencyBalance();
        return;
    }

    public boolean isReady() {
        if (this.b.isLocked() == true) goto L5;
        this.b.setExpireSecond(1);
        this.b.tryLock();
        AdCache r0 = AdCacheManager.getInstance().getReadyAd(this.h);
        a(r0).isReady(r0);
        CustomLogUtils r1 = CustomLogUtils.getInstance();
        CustomLogUtils.TradPlusLog r2 = CustomLogUtils.TradPlusLog.ISREADY_ACTION;
        StringBuilder r3 = new StringBuilder();
        r3.append(this.h);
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
        AutoLoadManager.getInstance().isReadyFailed(this.h, 2);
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
        AdMediationManager r0 = AdMediationManager.getInstance(this.h);
        if (r0.checkIsLoading() == false) goto L12;
        LoadAdEveryLayerListener r6 = this.k;
        if (r6 == null) goto L7;
        r6.onAdIsLoading(this.h);
    L7:
        LoadLifecycleCallback r7 = r0.getLoadCallback();
        if (r7 == null) goto L10;
        r7.refreshListener(this.p);
    L10:
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.LOAD_LOADING_ADS, this.h);
        return;
    L12:
        r0.setLoading(true);
        LogUtil.ownShow("OfferWallMgr loadAd setLoading true");
        LogUtil.ownShow("OfferWallMgr loadAd set hasCallBackToDeveloper false");
        this.n = false;
        AutoLoadManager.getInstance().loadAdStart(this.h);
        r0.loadAd(new LoadLifecycleCallback(this.h, this.p), r5);
    }

    public void loadAd(OfferWallAdListener r2, int r3, float r4) {
        String r0 = this.h;
        if (r0 != null) goto L5;
    L12:
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.LOAD_FAILED_NULL_UNITID);
        return;
    L5:
        if (r0.length() <= 0) goto L12;
        this.h = this.h.trim();
        if (r2 != null) goto L10;
        r2 = this.q;
    L10:
        this.a = r2;
        a(r3);
        a(r4);
        loadAd(r3);
    }

    public void onDestroy() {
        this.a = null;     // Catch: Exception -> L6
        this.k = null;     // Catch: Exception -> L6
    L4:
        LogUtil.ownShow("onDestroy:" + this.h);
    }

    public void reload() {
        AutoLoadManager.getInstance().checkReloadAdExpired(this.h, 7);
    }

    public void safeShowAd(Activity r3, String r4) {
        TPTaskManager.getInstance().runOnMainThread(new b(this, r3, r4));
    }

    public void setAdListener(OfferWallAdListener r1) {
        this.a = r1;
    }

    public void setAllAdLoadListener(LoadAdEveryLayerListener r1) {
        this.k = r1;
    }

    public void setAutoLoadCallback(boolean r1) {
        this.m = r1;
    }

    public void setCustomParams(Map<String, Object> r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.size() <= 0) goto L8;
        GlobalTradPlus.getInstance().setUserLoadParam(this.h, r3);
        return;
    }

    public void setCustomShowData(Map<String, Object> r1) {
        this.i = r1;
    }

    public void setDownloadListener(DownloadListener r1) {
        this.j = r1;
    }

    public void setLoadFailedListener(LoadFailedListener r1) {
        this.g = r1;
    }

    public void setOffWallBalanceListener(OffWallBalanceListener r1) {
        this.f = r1;
    }

    public void setUserId(String r2) {
        TPOfferWallAdapter r0 = this.e;
        if (r0 == null) goto L6;
        r0.setUserId(r2);
        return;
    }

    public void showAd(Activity r7, String r8) {
        GlobalTradPlus.getInstance().refreshContext(r7);
        GlobalTradPlus.getInstance().getContext();
        AdMediationManager.getInstance(this.h).setLoadSuccess(false);
        LogUtil.ownShow("OfferWallMgr showAd set loadSuccessButNotShow false");
        if (FrequencyUtils.getInstance().needShowAd(this.h) == true) goto L6;
        LoadLifecycleCallback r9 = new LoadLifecycleCallback(this.h, this.p);
        r9.showAdStart(null, r8);
        r9.showAdEnd(null, r8, "4");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.h + " frequency limited");
        return;
    L6:
        AdCache r10 = AdCacheManager.getInstance().getAdCacheToShow(this.h);
        LoadLifecycleCallback r1 = a(r10);
        r1.showAdStart(r10, r8);
        if (r10 != null) goto L10;
        r1.showAdEnd(null, r8, "5", "cache is null");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.h + " cache is null");
        AutoLoadManager.getInstance().isReadyFailed(this.h, 3);
        return;
    L10:
        TPBaseAdapter r0 = r10.getAdapter();
        if ((r0 instanceof TPOfferWallAdapter) == true) goto L14;
        r1.showAdEnd(r10, r8, "104", "cache is not OfferWall");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.h + " cache is not OfferWall");
        return;
    L14:
        r0.setCustomShowData(this.i);
        TPOfferWallAdapter r4 = (TPOfferWallAdapter) r0;
        if (r4.isReady() == true) goto L18;
        r1.showAdEnd(r10, r8, "5");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.h + " not ready");
        AutoLoadManager.getInstance().isReadyFailed(this.h, 3);
        return;
    L18:
        r4.setShowListener(new ShowAdListener(r1, r0, r8));
        r4.showAd();
        r1.showAdEnd(r10, r8, "1");
        FrequencyUtils.getInstance().addFrequencyShowCount(this.h);
    }

    public void spendCurrency(int r2) {
        TPOfferWallAdapter r0 = this.e;
        if (r0 == null) goto L6;
        r0.spendCurrency(r2);
        return;
    }
}
