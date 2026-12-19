package com.tradplus.ads.mgr.banner;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.adapter.banner.TPBannerAdapter;
import com.tradplus.ads.base.adapter.nativead.TPNativeAdapter;
import com.tradplus.ads.base.bean.TPAdError;
import com.tradplus.ads.base.bean.TPAdInfo;
import com.tradplus.ads.base.bean.TPBaseAd;
import com.tradplus.ads.base.common.EcpmUtils;
import com.tradplus.ads.base.common.TPAdInfoUtils;
import com.tradplus.ads.base.common.TPCallbackManager;
import com.tradplus.ads.base.common.TPTaskManager;
import com.tradplus.ads.base.config.ConfigLoadManager;
import com.tradplus.ads.base.filter.FrequencyUtils;
import com.tradplus.ads.base.network.response.ConfigResponse;
import com.tradplus.ads.base.util.TestDeviceUtil;
import com.tradplus.ads.common.util.CustomLogUtils;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.ads.common.util.ResourceUtils;
import com.tradplus.ads.common.util.Views;
import com.tradplus.ads.core.AdCacheManager;
import com.tradplus.ads.core.AdMediationManager;
import com.tradplus.ads.core.GlobalImpressionManager;
import com.tradplus.ads.core.cache.AdCache;
import com.tradplus.ads.core.track.DownloadAdListener;
import com.tradplus.ads.core.track.LoadAdListener;
import com.tradplus.ads.core.track.LoadLifecycleCallback;
import com.tradplus.ads.core.track.ShowAdListener;
import com.tradplus.ads.mgr.nativead.TPNativeAdRenderImpl;
import com.tradplus.ads.open.DownloadListener;
import com.tradplus.ads.open.LoadAdEveryLayerListener;
import com.tradplus.ads.open.LoadFailedListener;
import com.tradplus.ads.open.banner.BannerAdListener;
import com.tradplus.ads.open.banner.TPBanner;
import com.tradplus.ads.open.nativead.TPNativeAdRender;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class BannerMgr {
    private BannerAdListener a;
    private HashMap<AdCache, Void> b;
    private FrameLayout c;
    private boolean d;
    private long e;
    private Object f;
    private boolean g;
    private boolean h;
    private boolean i;
    private int j;
    private Runnable k;
    private String l;
    private Map<String, Object> m;
    private DownloadListener n;
    private LoadFailedListener o;
    private LoadAdEveryLayerListener p;
    private String q;
    private boolean r;
    private boolean s;
    private boolean t;
    private boolean u;
    private LoadAdListener v;

    class a implements Runnable {
        final /* synthetic */ BannerMgr a;

        a(BannerMgr r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AdCache r0 = AdCacheManager.getInstance().getReadyAd(BannerMgr.a(this.a));
            BannerMgr.a(this.a, r0);
        }
    }

    class b implements Runnable {
        final /* synthetic */ BannerMgr a;

        b(BannerMgr r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.showAd();
        }
    }

    class c implements Runnable {
        final /* synthetic */ BannerMgr a;

        c(BannerMgr r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean r0 = BannerMgr.k(this.a);
            if (r0 == true) goto L9;
            if (BannerMgr.m(this.a) == false) goto L9;
            BannerMgr.d(this.a, true);
        L14:
            LogUtil.ownShow("BannerMgr isVisible = " + r0 + ", notReadyUntilTime :" + BannerMgr.n(this.a));
            this.a.startRefreshAd();
            return;
        L9:
            if (this.a.isReady() == false) goto L11;
            BannerMgr.c(this.a, false);
            this.a.safeShowAd(null);
            goto L14
        L11:
            BannerMgr.c(this.a, true);
            if (BannerMgr.o(this.a) >= 6) goto L14;
            LogUtil.ownShow("===== BannerMgr autoRefreshTask loadAd =====");
            this.a.loadAd(11);
            goto L14
        }
    }

    class d implements Runnable {
        final /* synthetic */ AdCache a;
        final /* synthetic */ BannerMgr b;

        d(BannerMgr r1, AdCache r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            LogUtil.testShow("BannerMgr onAdLoaded closeAutoShow = " + BannerMgr.q(this.b) + ", notReadyUntilTime = " + BannerMgr.n(this.b) + ", autoRefreshTask = " + BannerMgr.r(this.b));
            AdCache r0 = this.a;
            if (r0 != null) goto L5;
            TPBaseAdapter r1 = null;
        L6:
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(BannerMgr.a(this.b), r1);
            if (BannerMgr.s(this.b) == null) goto L12;
            if (BannerMgr.b(this.b) == false) goto L12;
            BannerMgr.s(this.b).onAdLoaded(r2);
        L12:
            if (BannerMgr.q(this.b) == true) goto L17;
            if (BannerMgr.c(this.b) == true) goto L17;
            this.b.showAd();
        L17:
            if (BannerMgr.c(this.b) == false) goto L22;
            if (BannerMgr.r(this.b) != null) goto L22;
            this.b.showAd();
        L22:
            if (BannerMgr.c(this.b) == false) goto L27;
            if (BannerMgr.n(this.b) == false) goto L27;
            BannerMgr.c(this.b, false);
            this.b.showAd();
        L27:
            if (BannerMgr.c(this.b) == true) goto L29;
            return;
        L29:
            if (BannerMgr.d(this.b) == false) goto L33;
            this.b.stopRefreshAd();
            this.b.showAd();
            return;
        L33:
            return;
        L5:
            r1 = r0.getAdapter();
            goto L6
        }
    }

    class e extends LoadAdListener {
        final /* synthetic */ BannerMgr a;

        class a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ e b;

            /* JADX INFO: renamed from: com.tradplus.ads.mgr.banner.BannerMgr$e$a$a, reason: collision with other inner class name */
            class RunnableC0646a implements Runnable {
                final /* synthetic */ a a;

                RunnableC0646a(a r1) {
                    this.a = r1;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (BannerMgr.k(this.a.b.a) == false) goto L7;
                    String r0 = "BannerMgr Visible onAdLoadFailed 10S to Load";
                L5:
                    LogUtil.ownShow(r0);
                    this.a.b.a.stopRefreshAd();
                    BannerMgr.g(this.a.b.a);
                    return;
                L7:
                    if (BannerMgr.o(this.a.b.a) >= 6) goto L9;
                    BannerMgr.p(this.a.b.a);
                    r0 = "BannerMgr notVisible onAdLoadFailed 10S to Load , loadErrorNum :" + BannerMgr.o(this.a.b.a);
                    goto L5
                L9:
                    LogUtil.ownShow("Banner is not visible and the number of refreshes exceeds 6 times, stop refreshing");
                    Log.i("TradPlusLog", "Banner is not visible and the number of refreshes exceeds 6 times, stop refreshing");
                }
            }

            a(e r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                BannerMgr.b(this.b.a, false);
                if ("15".equals(this.a) == true) goto L5;
                TPTaskManager.getInstance().getRefreshThreadHandler().postDelayed(new RunnableC0646a(this), 10000);
                LogUtil.ownShow("BannerMgr onAdLoadFailed");
            L5:
                TPAdError r0 = new TPAdError(this.a);
                if (BannerMgr.s(this.b.a) == null) goto L11;
                if (BannerMgr.b(this.b.a) == false) goto L11;
                BannerMgr.s(this.b.a).onAdLoadFailed(r0);
            L11:
                if (BannerMgr.h(this.b.a) == null) goto L14;
                BannerMgr.h(this.b.a).onAdLoadFailed(r0, BannerMgr.a(this.b.a));
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ e a;

            b(e r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (BannerMgr.j(this.a.a) == null) goto L6;
                BannerMgr.j(this.a.a).onAdStartLoad(BannerMgr.a(this.a.a));
                return;
            }
        }

        class c implements Runnable {
            final /* synthetic */ ConfigResponse.WaterfallBean a;
            final /* synthetic */ String b;
            final /* synthetic */ e c;

            c(e r1, ConfigResponse.WaterfallBean r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r7 = new TPAdInfo(BannerMgr.a(this.c.a), this.a, 0, this.b, false);
                if (BannerMgr.j(this.c.a) == null) goto L6;
                BannerMgr.j(this.c.a).onBiddingStart(r7);
                return;
            }
        }

        class d implements Runnable {
            final /* synthetic */ ConfigResponse.WaterfallBean a;
            final /* synthetic */ long b;
            final /* synthetic */ String c;
            final /* synthetic */ boolean d;
            final /* synthetic */ String e;
            final /* synthetic */ e f;

            d(e r1, ConfigResponse.WaterfallBean r2, long r3, String r5, boolean r6, String r7) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r5;
                this.d = r6;
                this.e = r7;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r7 = new TPAdInfo(BannerMgr.a(this.f.a), this.a, this.b, this.c, this.d);
                if (BannerMgr.j(this.f.a) == null) goto L6;
                BannerMgr.j(this.f.a).onBiddingEnd(r7, new TPAdError(this.e));
                return;
            }
        }

        /* JADX INFO: renamed from: com.tradplus.ads.mgr.banner.BannerMgr$e$e, reason: collision with other inner class name */
        class RunnableC0647e implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ long b;
            final /* synthetic */ long c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;
            final /* synthetic */ e f;

            RunnableC0647e(e r1, TPAdInfo r2, long r3, long r5, String r7, String r8) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r5;
                this.d = r7;
                this.e = r8;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (BannerMgr.l(this.f.a) == null) goto L6;
                BannerMgr.l(this.f.a).onDownloadStart(this.a, this.b, this.c, this.d, this.e);
                return;
            }
        }

        class f implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ long b;
            final /* synthetic */ long c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;
            final /* synthetic */ int f;
            final /* synthetic */ e g;

            f(e r1, TPAdInfo r2, long r3, long r5, String r7, String r8, int r9) {
                this.g = r1;
                this.a = r2;
                this.b = r3;
                this.c = r5;
                this.d = r7;
                this.e = r8;
                this.f = r9;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (BannerMgr.l(this.g.a) == null) goto L6;
                BannerMgr.l(this.g.a).onDownloadUpdate(this.a, this.b, this.c, this.d, this.e, this.f);
                return;
            }
        }

        class g implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ long b;
            final /* synthetic */ long c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;
            final /* synthetic */ e f;

            g(e r1, TPAdInfo r2, long r3, long r5, String r7, String r8) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r5;
                this.d = r7;
                this.e = r8;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (BannerMgr.l(this.f.a) == null) goto L6;
                BannerMgr.l(this.f.a).onDownloadPause(this.a, this.b, this.c, this.d, this.e);
                return;
            }
        }

        class h implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ long b;
            final /* synthetic */ long c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;
            final /* synthetic */ e f;

            h(e r1, TPAdInfo r2, long r3, long r5, String r7, String r8) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r5;
                this.d = r7;
                this.e = r8;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (BannerMgr.l(this.f.a) == null) goto L6;
                BannerMgr.l(this.f.a).onDownloadFinish(this.a, this.b, this.c, this.d, this.e);
                return;
            }
        }

        class i implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ long b;
            final /* synthetic */ long c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;
            final /* synthetic */ e f;

            i(e r1, TPAdInfo r2, long r3, long r5, String r7, String r8) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r5;
                this.d = r7;
                this.e = r8;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (BannerMgr.l(this.f.a) == null) goto L6;
                BannerMgr.l(this.f.a).onDownloadFail(this.a, this.b, this.c, this.d, this.e);
                return;
            }
        }

        class j implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ long b;
            final /* synthetic */ long c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;
            final /* synthetic */ e f;

            j(e r1, TPAdInfo r2, long r3, long r5, String r7, String r8) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r5;
                this.d = r7;
                this.e = r8;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (BannerMgr.l(this.f.a) == null) goto L6;
                BannerMgr.l(this.f.a).onInstalled(this.a, this.b, this.c, this.d, this.e);
                return;
            }
        }

        class k implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ e b;

            k(e r1, TPBaseAdapter r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(BannerMgr.a(this.b.a), this.a);
                if (BannerMgr.s(this.b.a) == null) goto L6;
                BannerMgr.s(this.b.a).onAdClicked(r0);
            L6:
                if (BannerMgr.i(this.b.a) == false) goto L8;
                this.b.a.stopRefreshAd();
                this.b.a.loadAd(11);
                BannerMgr.g(this.b.a);
                return;
            L8:
                CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.CLOSE_BANNER_CLICK_REFRESH, "adUnitID：" + BannerMgr.a(this.b.a));
            }
        }

        class l implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ e b;

            l(e r1, TPBaseAdapter r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(BannerMgr.a(this.b.a), this.a);
                if (BannerMgr.s(this.b.a) == null) goto L6;
                BannerMgr.s(this.b.a).onAdClosed(r0);
                return;
            }
        }

        class m implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ e b;

            m(e r1, TPAdInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                GlobalImpressionManager.getInstance().onAdImpression(this.a);
                if (BannerMgr.s(this.b.a) == null) goto L6;
                BannerMgr.s(this.b.a).onAdImpression(this.a);
                return;
            }
        }

        class n implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ String b;
            final /* synthetic */ String c;
            final /* synthetic */ e d;

            n(e r1, TPBaseAdapter r2, String r3, String r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(BannerMgr.a(this.d.a), this.a);
                if (BannerMgr.s(this.d.a) == null) goto L6;
                BannerMgr.s(this.d.a).onAdShowFailed(new TPAdError(this.b, this.c), r0);
                return;
            }
        }

        class o implements Runnable {
            final /* synthetic */ boolean a;
            final /* synthetic */ e b;

            o(e r1, boolean r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (BannerMgr.j(this.b.a) == null) goto L6;
                BannerMgr.j(this.b.a).onAdAllLoaded(this.a);
                return;
            }
        }

        class p implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ String b;
            final /* synthetic */ String c;
            final /* synthetic */ e d;

            p(e r1, TPBaseAdapter r2, String r3, String r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(BannerMgr.a(this.d.a), this.a);
                if (BannerMgr.j(this.d.a) == null) goto L6;
                BannerMgr.j(this.d.a).oneLayerLoadFailed(new TPAdError(this.b, this.c), r0);
                return;
            }
        }

        class q implements Runnable {
            final /* synthetic */ AdCache a;
            final /* synthetic */ e b;

            q(e r1, AdCache r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                AdCache r0 = this.a;
                if (r0 != null) goto L5;
                TPBaseAdapter r1 = null;
            L6:
                TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(BannerMgr.a(this.b.a), r1);
                if (BannerMgr.j(this.b.a) == null) goto L10;
                BannerMgr.j(this.b.a).oneLayerLoaded(r2);
                return;
            L10:
                return;
            L5:
                r1 = r0.getAdapter();
                goto L6
            }
        }

        class r implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ e b;

            r(e r1, TPBaseAdapter r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(BannerMgr.a(this.b.a), this.a);
                if (BannerMgr.j(this.b.a) == null) goto L6;
                BannerMgr.j(this.b.a).oneLayerLoadStart(r0);
                return;
            }
        }

        e(BannerMgr r1) {
            this.a = r1;
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdAllLoaded(boolean r2, boolean r3) {
            if (BannerMgr.j(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new o(this, r2));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdClicked(TPBaseAdapter r3) {
            if (BannerMgr.s(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new k(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdClosed(TPBaseAdapter r3) {
            if (BannerMgr.s(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new l(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdLoadFailed(String r3) {
            if (BannerMgr.f(this.a) == true) goto L6;
            BannerMgr.a(this.a, true);
            AdMediationManager r0 = AdMediationManager.getInstance(BannerMgr.a(this.a));
            r0.setLoading(false);
            r0.setAllLoadFail();
            TPTaskManager.getInstance().runOnMainThread(new a(this, r3));
            return;
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdLoaded(AdCache r2) {
            BannerMgr.a(this.a, r2);
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdShow(TPBaseAdapter r4) {
            TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(BannerMgr.a(this.a), r4);
            BannerMgr.a(this.a, r4, r0, 1);
            TPTaskManager.getInstance().runOnMainThread(new m(this, r0));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdStartLoad() {
            if (BannerMgr.j(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new b(this));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdVideoError(String r3, TPBaseAdapter r4, String r5) {
            if (BannerMgr.s(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new n(this, r4, r3, r5));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onBiddingEnd(ConfigResponse.WaterfallBean r12, long r13, boolean r15, String r16, String r17) {
            if (BannerMgr.j(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new d(this, r12, r13, r17, r15, r16));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onBiddingStart(ConfigResponse.WaterfallBean r3, String r4) {
            if (BannerMgr.j(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new c(this, r3, r4));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onDownloadFail(TPBaseAdapter r13, long r14, long r16, String r18, String r19) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(BannerMgr.a(this.a), r13);
            if (BannerMgr.l(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new i(this, r2, r14, r16, r18, r19));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onDownloadFinish(TPBaseAdapter r13, long r14, long r16, String r18, String r19) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(BannerMgr.a(this.a), r13);
            if (BannerMgr.l(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new h(this, r2, r14, r16, r18, r19));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onDownloadPause(TPBaseAdapter r13, long r14, long r16, String r18, String r19) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(BannerMgr.a(this.a), r13);
            if (BannerMgr.l(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new g(this, r2, r14, r16, r18, r19));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onDownloadStart(TPBaseAdapter r13, long r14, long r16, String r18, String r19) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(BannerMgr.a(this.a), r13);
            if (BannerMgr.l(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new RunnableC0647e(this, r2, r14, r16, r18, r19));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onDownloadUpdate(TPBaseAdapter r14, long r15, long r17, String r19, String r20, int r21) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(BannerMgr.a(this.a), r14);
            if (BannerMgr.l(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new f(this, r2, r15, r17, r19, r20, r21));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onInstalled(TPBaseAdapter r13, long r14, long r16, String r18, String r19) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(BannerMgr.a(this.a), r13);
            if (BannerMgr.l(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new j(this, r2, r14, r16, r18, r19));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onLoadBefor(LoadLifecycleCallback r1, TPBaseAdapter r2) {
            if ((r2 instanceof TPBannerAdapter) == false) goto L6;
            ((TPBannerAdapter) r2).setAdContainerView(BannerMgr.e(this.a));
            return;
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void oneLayerLoadFailed(String r3, TPBaseAdapter r4, String r5) {
            if (BannerMgr.j(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new p(this, r4, r3, r5));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void oneLayerLoadStart(TPBaseAdapter r3) {
            if (BannerMgr.j(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new r(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void oneLayerLoaded(AdCache r3) {
            if (BannerMgr.j(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new q(this, r3));
        }
    }

    public BannerMgr(Context r3, String r4, FrameLayout r5) {
        this.b = new HashMap();
        this.d = false;
        this.f = null;
        this.g = false;
        this.h = false;
        this.i = false;
        this.j = 0;
        this.k = null;
        this.r = false;
        this.t = false;
        this.u = false;
        this.v = new e(this);
        GlobalTradPlus.getInstance().refreshContext(r3);
        this.l = r4;
        this.c = r5;
        this.e = System.currentTimeMillis();
    }

    private LoadLifecycleCallback a(AdCache r3) {
        if (r3 == null) goto L8;
        if (r3.getCallback() == null) goto L8;
        r3.getCallback().refreshListener(this.v);
        return r3.getCallback();
    L8:
        return new LoadLifecycleCallback(this.l, this.v);
    }

    static /* synthetic */ String a(BannerMgr r0) {
        return r0.l;
    }

    private void a(float r9) {
        if (this.s == true) goto L6;
        return;
    L6:
        if (r9 <= 0.1f) goto L8;
        r9 = r9 - 0.1f;
    L8:
        long r3 = new Float(r9 * 1000.0f).longValue();
        if (r3 > 0) goto L16;
        ConfigResponse r1 = ConfigLoadManager.getInstance().getMemoryConfigResponse(this.l);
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

    private void a(int r3) {
        if (this.t == false) goto L5;
    L7:
        this.s = false;
    L8:
        Log.i("flutter", "needManualLoaded = " + this.s);
        return;
    L5:
        if (6 != r3) goto L7;
        this.j = 0;
        this.s = true;
        goto L8
    }

    private void a(TPBaseAdapter r3, TPAdInfo r4, int r5) {
        new TPCallbackManager(this.l, r5, r3, r4).startCallbackRequest();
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

    static /* synthetic */ void a(BannerMgr r0, TPBaseAdapter r1, TPAdInfo r2, int r3) {
        r0.a(r1, r2, r3);
    }

    static /* synthetic */ void a(BannerMgr r0, AdCache r1) {
        r0.b(r1);
    }

    private boolean a() {
        if (this.t == false) goto L5;
    L8:
        Log.i("flutter", "canCallbackLoadedOrFailed = true");
        return true;
    L5:
        if (this.s == true) goto L8;
        Log.i("flutter", "canCallbackLoadedOrFailed = false");
        return false;
    }

    static /* synthetic */ boolean a(BannerMgr r0, boolean r1) {
        r0.u = r1;
        return r1;
    }

    private void b() {
        if (isOpenAutoRefresh() == true) goto L5;
        return;
    L5:
        LogUtil.ownShow("===== BannerMgr checkAndStartRefreshAd loadAd =====");
        loadAd(11);
        if (this.k == null) goto L8;
        return;
    L8:
        this.k = new c(this);
        startRefreshAd();
    }

    private void b(AdCache r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.u == true) goto L8;
        this.u = true;
        AdMediationManager.getInstance(this.l).setLoading(false);
        TPTaskManager.getInstance().runOnMainThread(new d(this, r3));
        return;
    }

    static /* synthetic */ boolean b(BannerMgr r0) {
        return r0.a();
    }

    static /* synthetic */ boolean b(BannerMgr r0, boolean r1) {
        r0.i = r1;
        return r1;
    }

    private boolean c() {
        Activity r0 = GlobalTradPlus.getInstance().getActivity();
        if (r0 == null) goto L5;
        boolean r1 = Views.getLocalVisibleRect(r0, this.c);
    L6:
        if (r1 == false) goto L8;
        r1 = this.c.getLocalVisibleRect(new Rect());
    L8:
        if (r1 == false) goto L10;
        r1 = this.c.isShown();
    L10:
        if (r1 == false) goto L12;
        this.j = 0;
    L12:
        return r1;
    L5:
        r1 = false;
        goto L6
    }

    static /* synthetic */ boolean c(BannerMgr r0) {
        return r0.r;
    }

    static /* synthetic */ boolean c(BannerMgr r0, boolean r1) {
        r0.g = r1;
        return r1;
    }

    private boolean d() {
    L8:
        th = move-exception;
        th.printStackTrace();
        return true;
    L3:
        if (TestDeviceUtil.getInstance().isNeedTestDevice() == false) goto L14;
        if (this.d == false) goto L15;
        return false;
    L15:
        return true;
    L14:
        return true;
    }

    static /* synthetic */ boolean d(BannerMgr r0) {
        return r0.e();
    }

    static /* synthetic */ boolean d(BannerMgr r0, boolean r1) {
        r0.h = r1;
        return r1;
    }

    static /* synthetic */ FrameLayout e(BannerMgr r0) {
        return r0.c;
    }

    private boolean e() {
        if (this.t == true) goto L9;
        if (this.s == true) goto L12;
        LogUtil.ownShow("BannerMgr reFreshCallbackLoadedOrFailed = false");
        return false;
    L12:
        LogUtil.ownShow("BannerMgr reFreshCallbackLoadedOrFailed = true");
        return true;
    L9:
        if (this.s == true) goto L12;
        LogUtil.ownShow("BannerMgr reFreshCallbackLoadedOrFailed = false");
        return false;
    }

    static /* synthetic */ boolean f(BannerMgr r0) {
        return r0.u;
    }

    static /* synthetic */ void g(BannerMgr r0) {
        r0.b();
    }

    static /* synthetic */ LoadFailedListener h(BannerMgr r0) {
        return r0.o;
    }

    static /* synthetic */ boolean i(BannerMgr r0) {
        return r0.d();
    }

    static /* synthetic */ LoadAdEveryLayerListener j(BannerMgr r0) {
        return r0.p;
    }

    static /* synthetic */ boolean k(BannerMgr r0) {
        return r0.c();
    }

    static /* synthetic */ DownloadListener l(BannerMgr r0) {
        return r0.n;
    }

    static /* synthetic */ boolean m(BannerMgr r0) {
        return r0.i;
    }

    static /* synthetic */ boolean n(BannerMgr r0) {
        return r0.g;
    }

    static /* synthetic */ int o(BannerMgr r0) {
        return r0.j;
    }

    static /* synthetic */ int p(BannerMgr r2) {
        int r0 = r2.j;
        r2.j = r0 + 1;
        return r0;
    }

    static /* synthetic */ boolean q(BannerMgr r0) {
        return r0.d;
    }

    static /* synthetic */ Runnable r(BannerMgr r0) {
        return r0.k;
    }

    static /* synthetic */ BannerAdListener s(BannerMgr r0) {
        return r0.a;
    }

    public void adapterRelease() {
        Iterator<AdCache> r0 = this.b.keySet().iterator();     // Catch: Throwable -> L15
    L3:
        if (r0.hasNext() == false) goto L26;
        AdCache r1 = r0.next();     // Catch: Throwable -> L15
        if (r1 == null) goto L3;
        TPBaseAdapter r2 = r1.getAdapter();     // Catch: Throwable -> L15
        TPBaseAd r3 = r1.getAdObj();     // Catch: Throwable -> L15
        if (r2 == null) goto L11;
        r2.clean();     // Catch: Throwable -> L15
    L11:
        if (r3 == null) goto L13;
        r3.clean();     // Catch: Throwable -> L15
    L13:
        r0.remove();     // Catch: Throwable -> L15
        goto L3
    L26:
        return;
    L15:
        th = move-exception;
        th.printStackTrace();
    }

    public void bannerVisibleChange() {
        if (c() == true) goto L5;
        return;
    L5:
        if (this.h == false) goto L12;
        this.h = false;
        if (isReady() == false) goto L9;
        this.g = false;
        safeShowAd(null);
        return;
    L9:
        this.g = true;
        LogUtil.ownShow("===== BannerMgr bannerVisibleChange loadAd =====");
        loadAd(11);
        return;
    }

    public boolean entryAdScenario(String r5) {
        AdCache r0 = AdCacheManager.getInstance().getReadyAd(this.l);
        a(r0).entryScenario(r5, r0, this.e);
        if (r0 != null) goto L6;
        return false;
    L6:
        return true;
    }

    public TPBaseAd getBannerAd() {
        AdCache r0 = AdCacheManager.getInstance().getAdCacheToShow(this.l);
        if (r0 != null) goto L5;
        return null;
    L5:
        LoadLifecycleCallback r2 = a(r0);
        TPBaseAd r3 = r0.getAdObj();
        TPBaseAdapter r1 = r0.getAdapter();
        if ((r1 instanceof TPBannerAdapter) == true) goto L9;
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.l + " cache is not banner");
        return null;
    L9:
        if (r3 == null) goto L11;
        r3.setAdShown();
        r3.setAdShowListener(new ShowAdListener(r2, r1, null));
        r1.setDownloadListener(new DownloadAdListener(r2, r1));
    L11:
        return r3;
    }

    public boolean isOpenAutoRefresh() {
        if (ConfigLoadManager.getInstance().getLocalRefreshTime(this.l) > 0) goto L7;
        boolean r0 = false;
    L5:
        this.r = r0;
        return r0;
    L7:
        r0 = true;
        goto L5
    }

    public boolean isReady() {
        if (AdCacheManager.getInstance().getIncludeBottomReadyNum(this.l) <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    public void loadAd(int r5) {
        a(r5);
        AdMediationManager r0 = AdMediationManager.getInstance(this.l);
        if (r0.checkIsLoading() == false) goto L12;
        LoadAdEveryLayerListener r6 = this.p;
        if (r6 == null) goto L7;
        r6.onAdIsLoading(this.l);
    L7:
        LoadLifecycleCallback r7 = r0.getLoadCallback();
        if (r7 == null) goto L10;
        r7.refreshListener(this.v);
    L10:
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.LOAD_LOADING_ADS, this.l);
        return;
    L12:
        r0.setLoading(true);
        this.u = false;
        r0.loadAd(new LoadLifecycleCallback(this.l, this.v), r5);
    }

    public void loadAd(boolean r2, String r3, BannerAdListener r4, int r5, float r6) {
        if (TextUtils.isEmpty(r3) == true) goto L5;
        this.q = r3;
    L5:
        String r7 = this.l;
        if (r7 != null) goto L8;
    L15:
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.LOAD_FAILED_NULL_UNITID);
        return;
    L8:
        if (r7.length() <= 0) goto L15;
        this.l = this.l.trim();
        if (r4 != null) goto L13;
        r4 = new BannerAdListener();
    L13:
        this.a = r4;
        this.d = r2;
        a(r5);
        a(r6);
        loadAd(r5);
    }

    public void onDestroy() {
        adapterRelease();
        this.a = null;
        this.p = null;
        this.v = null;
        this.o = null;
        stopRefreshAd();
        LogUtil.ownShow("onDestroy:" + this.l);
    }

    public void safeShowAd(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L5;
        this.q = r2;
    L5:
        TPTaskManager.getInstance().runOnMainThread(new b(this));
    }

    public void setAdListener(BannerAdListener r1) {
        this.a = r1;
    }

    public void setAllAdLoadListener(LoadAdEveryLayerListener r1) {
        this.p = r1;
    }

    public void setAutoLoadCallback(boolean r2) {
        this.t = r2;
        Log.i("flutter", "setAutoLoadCallback = " + this.t);
    }

    public void setCustomParams(Map<String, Object> r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.size() <= 0) goto L8;
        GlobalTradPlus.getInstance().setUserLoadParam(this.l, r3);
        return;
    }

    public void setCustomShowData(Map<String, Object> r1) {
        this.m = r1;
    }

    public void setDownloadListener(DownloadListener r1) {
        this.n = r1;
    }

    public void setLoadFailedListener(LoadFailedListener r1) {
        this.o = r1;
    }

    public void setNetworkExtObj(Object r1) {
        this.f = r1;
    }

    public void showAd() {
        if (this.a != null) goto L5;
        this.a = new BannerAdListener();
    L5:
        Context r0 = GlobalTradPlus.getInstance().getContext();
        if (FrequencyUtils.getInstance().needShowAd(this.l) == true) goto L9;
        LoadLifecycleCallback r1 = new LoadLifecycleCallback(this.l, this.v);
        r1.showAdStart(null, this.q);
        r1.showAdEnd(null, this.q, "4", "frequency limited");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.l + " frequency limited");
        return;
    L9:
        AdCache r2 = AdCacheManager.getInstance().getAdCacheToShow(this.l);
        LoadLifecycleCallback r3 = a(r2);
        r3.showAdStart(r2, this.q);
        if (r2 != null) goto L13;
        r3.showAdEnd(null, this.q, "5", "cache is null");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.l + ", No Ad Ready 没有可用广告");
        return;
    L13:
        TPBaseAdapter r4 = r2.getAdapter();
        if (r4 == null) goto L19;
        Object r5 = this.f;
        if (r5 == null) goto L19;
        r4.setNetworkExtObj(r5);
    L19:
        if ((r4 instanceof TPBannerAdapter) == false) goto L21;
    L24:
        r4.setCustomShowData(this.m);
        TPBaseAd r6 = r2.getAdObj();
        r6.setAdShowListener(new ShowAdListener(r3, r4, this.q));
        r4.setDownloadListener(new DownloadAdListener(r3, r4));
    L52:
        th = th;
        View r8 = null;
        TPNativeAdRender r9 = null;
    L54:
        th.printStackTrace();
        View r7 = r8;
    L55:
        if (r7 != null) goto L58;
        r3.showAdEnd(r2, this.q, "101", "ad view is null");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.l + " ad view is null");
        return;
    L58:
        this.c.removeAllViews();
        ViewGroup r10 = r6.getCustomAdContainer();
        if (r7.getParent() == null) goto L61;
        ((ViewGroup) r7.getParent()).removeView(r7);
    L61:
        FrameLayout.LayoutParams r11 = new FrameLayout.LayoutParams(-1, -1);
        r11.gravity = 17;
        if (r10 != null) goto L64;
        this.c.addView(r7, r11);
    L68:
        if (r9 == null) goto L70;
        r6.registerClickAfterRender(this.c, r9.getClickViews());
    L70:
        r3.showAdEnd(r2, this.q, "1");
        FrequencyUtils.getInstance().addFrequencyShowCount(this.l);
        EcpmUtils.putShowHighPrice(this.l, r4);
        r4.showBannerAd();
        r6.setAdShown();
        this.b.put(r2, null);
        this.i = true;
        this.j = 0;
        b();
        return;
    L64:
        if (r10.getParent() == null) goto L66;
        ((ViewGroup) r10.getParent()).removeView(r10);
    L66:
        r10.addView(r7);
        this.c.addView(r10, r11);
        goto L68
    L26:
        if (r6.getNativeAdType() != 0) goto L45;
        LayoutInflater r12 = (LayoutInflater) r0.getSystemService("layout_inflater");     // Catch: Throwable -> L52
        r9 = ((TPBanner) this.c).getNativeAdRender();     // Catch: Throwable -> L52
        if (r9 == null) goto L76;
    L34:
        r6.beforeRender(this.c);     // Catch: Throwable -> L42
        Object r13 = this.f;     // Catch: Throwable -> L42
        if (r13 == null) goto L37;
        r6.setNetworkExtObj(r13);     // Catch: Throwable -> L42
    L37:
        r7 = r9.renderAdView(r6.getTPNativeView());     // Catch: Throwable -> L42
        a(r6, r7, r9);     // Catch: Throwable -> L40
    L40:
        th = move-exception;
        r8 = r7;
        th = th;
        goto L54
    L76:
        r9 = new TPNativeAdRenderImpl(r0, (ViewGroup) r12.inflate(ResourceUtils.getLayoutIdByName(r0, "tp_native_banner_ad_unit"), null));     // Catch: Exception -> L31 Throwable -> L42
        goto L34
    L31:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L42
        r3.showAdEnd(null, this.q, "1000", "layout inflate exception :" + e.getLocalizedMessage());     // Catch: Throwable -> L42
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.l + " layout inflate exception");     // Catch: Throwable -> L42
        return;
    L42:
        th = th;
        r8 = null;
        goto L54
    L45:
        if (r6.getNativeAdType() != 1) goto L48;
        r7 = r6.getRenderView();     // Catch: Throwable -> L52
    L50:
        r9 = null;
        goto L55
    L48:
        if (r6.getNativeAdType() != 2) goto L51;
        r7 = r6.getMediaViews().get(0);     // Catch: Throwable -> L52
        goto L50
    L51:
        r7 = null;
        r9 = null;
        goto L55
    L21:
        if ((r4 instanceof TPNativeAdapter) == true) goto L24;
        r3.showAdEnd(null, this.q, "104", "cache is not banner");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.l + " cache is not banner");
    }

    public void startRefreshAd() {
        long r0 = ConfigLoadManager.getInstance().getLocalRefreshTime(this.l);
        if (r0 > 0) goto L5;
        return;
    L5:
        long r1 = r0 * 1000;
        LogUtil.ownShow("BannerMgr startRefreshAd bannerHasShown = " + this.i + " closeAutoShow = " + this.d);
        if (this.i == true) goto L8;
    L10:
        TPTaskManager.getInstance().getRefreshThreadHandler().removeCallbacks(this.k);
        TPTaskManager.getInstance().getRefreshThreadHandler().postDelayed(this.k, r1);
        return;
    L8:
        if (this.d == false) goto L10;
        this.d = false;
        goto L10
    }

    public void stopRefreshAd() {
        if (this.k == null) goto L6;
        TPTaskManager.getInstance().getRefreshThreadHandler().removeCallbacks(this.k);
        this.k = null;
        return;
    }
}
