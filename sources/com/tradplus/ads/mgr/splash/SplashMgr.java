package com.tradplus.ads.mgr.splash;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.adapter.interstitial.TPInterstitialAdapter;
import com.tradplus.ads.base.adapter.nativead.TPNativeAdapter;
import com.tradplus.ads.base.adapter.splash.TPSplashAdapter;
import com.tradplus.ads.base.bean.TPAdError;
import com.tradplus.ads.base.bean.TPAdInfo;
import com.tradplus.ads.base.bean.TPBaseAd;
import com.tradplus.ads.base.common.EcpmUtils;
import com.tradplus.ads.base.common.IntervalLock;
import com.tradplus.ads.base.common.TPAdInfoUtils;
import com.tradplus.ads.base.common.TPCallbackManager;
import com.tradplus.ads.base.common.TPTaskManager;
import com.tradplus.ads.base.common.Util;
import com.tradplus.ads.base.config.ConfigLoadManager;
import com.tradplus.ads.base.filter.FrequencyUtils;
import com.tradplus.ads.base.network.response.ConfigResponse;
import com.tradplus.ads.common.util.CustomLogUtils;
import com.tradplus.ads.common.util.ResourceUtils;
import com.tradplus.ads.core.AdCacheManager;
import com.tradplus.ads.core.AdMediationManager;
import com.tradplus.ads.core.GlobalImpressionManager;
import com.tradplus.ads.core.cache.AdCache;
import com.tradplus.ads.core.track.DownloadAdListener;
import com.tradplus.ads.core.track.LoadAdListener;
import com.tradplus.ads.core.track.LoadLifecycleCallback;
import com.tradplus.ads.core.track.ShowAdListener;
import com.tradplus.ads.mgr.autoload.AutoLoadManager;
import com.tradplus.ads.mgr.nativead.TPNativeAdRenderImpl;
import com.tradplus.ads.mgr.nativead.views.CountDownView;
import com.tradplus.ads.open.DownloadListener;
import com.tradplus.ads.open.LoadAdEveryLayerListener;
import com.tradplus.ads.open.LoadFailedListener;
import com.tradplus.ads.open.nativead.TPNativeAdRender;
import com.tradplus.ads.open.splash.SplashAdListener;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class SplashMgr {
    private SplashAdListener a;
    private ViewGroup b;
    private String c;
    private IntervalLock d;
    private boolean e;
    private Object f;
    private long g;
    private String h;
    private Map<String, Object> i;
    private DownloadListener j;
    private LoadAdEveryLayerListener k;
    private LoadFailedListener l;
    private TPNativeAdRender m;
    private boolean n;
    private boolean o;
    private boolean p;
    private LoadAdListener q;

    class a implements Runnable {
        final /* synthetic */ SplashMgr a;

        a(SplashMgr r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AdCache r0 = AdCacheManager.getInstance().getReadyAd(SplashMgr.a(this.a));
            SplashMgr.a(this.a, r0);
        }
    }

    class b implements Runnable {
        final /* synthetic */ ViewGroup a;
        final /* synthetic */ String b;
        final /* synthetic */ SplashMgr c;

        b(SplashMgr r1, ViewGroup r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            SplashMgr.a(this.c, this.a, this.b);     // Catch: Exception -> L4
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ AdCache a;
        final /* synthetic */ SplashMgr b;

        c(SplashMgr r1, AdCache r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AdCache r0 = this.a;
            TPBaseAd r1 = null;
            if (r0 != null) goto L5;
            TPBaseAdapter r2 = null;
        L6:
            AdCache r3 = this.a;
            if (r3 == null) goto L10;
            r1 = r3.getAdObj();
        L10:
            TPAdInfo r4 = TPAdInfoUtils.getTPAdInfo(SplashMgr.a(this.b), r2);
            if (SplashMgr.d(this.b) != null) goto L13;
        L15:
            SplashMgr.f(this.b).setExpireSecond(0);
            return;
        L13:
            if (SplashMgr.e(this.b) == false) goto L15;
            SplashMgr.d(this.b).onAdLoaded(r4, r1);
            goto L15
        L5:
            r2 = r0.getAdapter();
            goto L6
        }
    }

    class d extends LoadAdListener {
        final /* synthetic */ SplashMgr a;

        class a implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ d b;

            a(d r1, TPBaseAdapter r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(SplashMgr.a(this.b.a), this.a);
                if (SplashMgr.d(this.b.a) == null) goto L6;
                SplashMgr.d(this.b.a).onZoomOutStart(r0);
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ d b;

            b(d r1, TPBaseAdapter r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(SplashMgr.a(this.b.a), this.a);
                if (SplashMgr.b(this.b.a) == null) goto L6;
                SplashMgr.b(this.b.a).oneLayerLoadStart(r0);
                return;
            }
        }

        class c implements Runnable {
            final /* synthetic */ d a;

            c(d r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (SplashMgr.b(this.a.a) == null) goto L6;
                SplashMgr.b(this.a.a).onAdStartLoad(SplashMgr.a(this.a.a));
                return;
            }
        }

        /* JADX INFO: renamed from: com.tradplus.ads.mgr.splash.SplashMgr$d$d, reason: collision with other inner class name */
        class RunnableC0656d implements Runnable {
            final /* synthetic */ ConfigResponse.WaterfallBean a;
            final /* synthetic */ String b;
            final /* synthetic */ d c;

            RunnableC0656d(d r1, ConfigResponse.WaterfallBean r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r7 = new TPAdInfo(SplashMgr.a(this.c.a), this.a, 0, this.b, false);
                if (SplashMgr.b(this.c.a) == null) goto L6;
                SplashMgr.b(this.c.a).onBiddingStart(r7);
                return;
            }
        }

        class e implements Runnable {
            final /* synthetic */ ConfigResponse.WaterfallBean a;
            final /* synthetic */ long b;
            final /* synthetic */ String c;
            final /* synthetic */ boolean d;
            final /* synthetic */ String e;
            final /* synthetic */ d f;

            e(d r1, ConfigResponse.WaterfallBean r2, long r3, String r5, boolean r6, String r7) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r5;
                this.d = r6;
                this.e = r7;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r7 = new TPAdInfo(SplashMgr.a(this.f.a), this.a, this.b, this.c, this.d);
                if (SplashMgr.b(this.f.a) == null) goto L6;
                SplashMgr.b(this.f.a).onBiddingEnd(r7, new TPAdError(this.e));
                return;
            }
        }

        class f implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ long b;
            final /* synthetic */ long c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;
            final /* synthetic */ d f;

            f(d r1, TPAdInfo r2, long r3, long r5, String r7, String r8) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r5;
                this.d = r7;
                this.e = r8;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (SplashMgr.c(this.f.a) == null) goto L6;
                SplashMgr.c(this.f.a).onDownloadStart(this.a, this.b, this.c, this.d, this.e);
                return;
            }
        }

        class g implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ long b;
            final /* synthetic */ long c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;
            final /* synthetic */ int f;
            final /* synthetic */ d g;

            g(d r1, TPAdInfo r2, long r3, long r5, String r7, String r8, int r9) {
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
                if (SplashMgr.c(this.g.a) == null) goto L6;
                SplashMgr.c(this.g.a).onDownloadUpdate(this.a, this.b, this.c, this.d, this.e, this.f);
                return;
            }
        }

        class h implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ long b;
            final /* synthetic */ long c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;
            final /* synthetic */ d f;

            h(d r1, TPAdInfo r2, long r3, long r5, String r7, String r8) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r5;
                this.d = r7;
                this.e = r8;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (SplashMgr.c(this.f.a) == null) goto L6;
                SplashMgr.c(this.f.a).onDownloadPause(this.a, this.b, this.c, this.d, this.e);
                return;
            }
        }

        class i implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ long b;
            final /* synthetic */ long c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;
            final /* synthetic */ d f;

            i(d r1, TPAdInfo r2, long r3, long r5, String r7, String r8) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r5;
                this.d = r7;
                this.e = r8;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (SplashMgr.c(this.f.a) == null) goto L6;
                SplashMgr.c(this.f.a).onDownloadFinish(this.a, this.b, this.c, this.d, this.e);
                return;
            }
        }

        class j implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ long b;
            final /* synthetic */ long c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;
            final /* synthetic */ d f;

            j(d r1, TPAdInfo r2, long r3, long r5, String r7, String r8) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r5;
                this.d = r7;
                this.e = r8;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (SplashMgr.c(this.f.a) == null) goto L6;
                SplashMgr.c(this.f.a).onDownloadFail(this.a, this.b, this.c, this.d, this.e);
                return;
            }
        }

        class k implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ d b;

            k(d r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                AutoLoadManager.getInstance().loadAdNoConnect(SplashMgr.a(this.b.a), this.a);
                TPAdError r0 = new TPAdError(this.a);
                if (SplashMgr.d(this.b.a) == null) goto L8;
                if (SplashMgr.e(this.b.a) == false) goto L8;
                SplashMgr.d(this.b.a).onAdLoadFailed(r0);
            L8:
                if (SplashMgr.i(this.b.a) == null) goto L11;
                SplashMgr.i(this.b.a).onAdLoadFailed(r0, SplashMgr.a(this.b.a));
                return;
            }
        }

        class l implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ long b;
            final /* synthetic */ long c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;
            final /* synthetic */ d f;

            l(d r1, TPAdInfo r2, long r3, long r5, String r7, String r8) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r5;
                this.d = r7;
                this.e = r8;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (SplashMgr.c(this.f.a) == null) goto L6;
                SplashMgr.c(this.f.a).onInstalled(this.a, this.b, this.c, this.d, this.e);
                return;
            }
        }

        class m implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ d b;

            m(d r1, TPBaseAdapter r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(SplashMgr.a(this.b.a), this.a);
                if (SplashMgr.d(this.b.a) == null) goto L6;
                SplashMgr.d(this.b.a).onAdClicked(r0);
                return;
            }
        }

        class n implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ d b;

            n(d r1, TPBaseAdapter r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(SplashMgr.a(this.b.a), this.a);
                if (SplashMgr.d(this.b.a) == null) goto L6;
                SplashMgr.d(this.b.a).onAdClosed(r0);
                return;
            }
        }

        class o implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ d b;

            o(d r1, TPAdInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (SplashMgr.d(this.b.a) == null) goto L6;
                SplashMgr.d(this.b.a).onAdImpression(this.a);
                return;
            }
        }

        class p implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ String b;
            final /* synthetic */ String c;
            final /* synthetic */ d d;

            p(d r1, TPBaseAdapter r2, String r3, String r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(SplashMgr.a(this.d.a), this.a);
                if (SplashMgr.d(this.d.a) == null) goto L6;
                SplashMgr.d(this.d.a).onAdShowFailed(r0, new TPAdError(this.b, this.c));
                return;
            }
        }

        class q implements Runnable {
            final /* synthetic */ boolean a;
            final /* synthetic */ d b;

            q(d r1, boolean r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (SplashMgr.b(this.b.a) == null) goto L6;
                SplashMgr.b(this.b.a).onAdAllLoaded(this.a);
                return;
            }
        }

        class r implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ String b;
            final /* synthetic */ String c;
            final /* synthetic */ d d;

            r(d r1, TPBaseAdapter r2, String r3, String r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(SplashMgr.a(this.d.a), this.a);
                if (SplashMgr.b(this.d.a) == null) goto L6;
                SplashMgr.b(this.d.a).oneLayerLoadFailed(new TPAdError(this.b, this.c), r0);
                return;
            }
        }

        class s implements Runnable {
            final /* synthetic */ AdCache a;
            final /* synthetic */ d b;

            s(d r1, AdCache r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                AdCache r0 = this.a;
                if (r0 != null) goto L5;
                TPBaseAdapter r1 = null;
            L6:
                TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(SplashMgr.a(this.b.a), r1);
                if (SplashMgr.b(this.b.a) == null) goto L10;
                SplashMgr.b(this.b.a).oneLayerLoaded(r2);
                return;
            L10:
                return;
            L5:
                r1 = r0.getAdapter();
                goto L6
            }
        }

        class t implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ d b;

            t(d r1, TPBaseAdapter r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(SplashMgr.a(this.b.a), this.a);
                if (SplashMgr.d(this.b.a) == null) goto L6;
                SplashMgr.d(this.b.a).onZoomOutEnd(r0);
                return;
            }
        }

        d(SplashMgr r1) {
            this.a = r1;
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdAllLoaded(boolean r2, boolean r3) {
            TPTaskManager.getInstance().runOnMainThread(new q(this, r2));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdClicked(TPBaseAdapter r3) {
            TPTaskManager.getInstance().runOnMainThread(new m(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdClosed(TPBaseAdapter r3) {
            TPTaskManager.getInstance().runOnMainThread(new n(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdLoadFailed(String r3) {
            if (SplashMgr.h(this.a) == true) goto L6;
            SplashMgr.a(this.a, true);
            AdMediationManager r0 = AdMediationManager.getInstance(SplashMgr.a(this.a));
            r0.setLoading(false);
            r0.setAllLoadFail();
            TPTaskManager.getInstance().runOnMainThread(new k(this, r3));
            return;
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdLoaded(AdCache r2) {
            SplashMgr.a(this.a, r2);
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdShow(TPBaseAdapter r4) {
            TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(SplashMgr.a(this.a), r4);
            SplashMgr.a(this.a, r4, r0, 1);
            GlobalImpressionManager.getInstance().onAdImpression(r0);
            if (SplashMgr.d(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new o(this, r0));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdStartLoad() {
            TPTaskManager.getInstance().runOnMainThread(new c(this));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdVideoError(String r3, TPBaseAdapter r4, String r5) {
            TPTaskManager.getInstance().runOnMainThread(new p(this, r4, r3, r5));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onBiddingEnd(ConfigResponse.WaterfallBean r11, long r12, boolean r14, String r15, String r16) {
            TPTaskManager.getInstance().runOnMainThread(new e(this, r11, r12, r16, r14, r15));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onBiddingStart(ConfigResponse.WaterfallBean r3, String r4) {
            TPTaskManager.getInstance().runOnMainThread(new RunnableC0656d(this, r3, r4));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onDownloadFail(TPBaseAdapter r13, long r14, long r16, String r18, String r19) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(SplashMgr.a(this.a), r13);
            if (SplashMgr.c(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new j(this, r2, r14, r16, r18, r19));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onDownloadFinish(TPBaseAdapter r13, long r14, long r16, String r18, String r19) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(SplashMgr.a(this.a), r13);
            if (SplashMgr.c(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new i(this, r2, r14, r16, r18, r19));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onDownloadPause(TPBaseAdapter r13, long r14, long r16, String r18, String r19) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(SplashMgr.a(this.a), r13);
            if (SplashMgr.c(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new h(this, r2, r14, r16, r18, r19));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onDownloadStart(TPBaseAdapter r13, long r14, long r16, String r18, String r19) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(SplashMgr.a(this.a), r13);
            if (SplashMgr.c(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new f(this, r2, r14, r16, r18, r19));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onDownloadUpdate(TPBaseAdapter r14, long r15, long r17, String r19, String r20, int r21) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(SplashMgr.a(this.a), r14);
            if (SplashMgr.c(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new g(this, r2, r15, r17, r19, r20, r21));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onInstalled(TPBaseAdapter r13, long r14, long r16, String r18, String r19) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(SplashMgr.a(this.a), r13);
            if (SplashMgr.c(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new l(this, r2, r14, r16, r18, r19));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onLoadBefor(LoadLifecycleCallback r4, TPBaseAdapter r5) {
            if ((r5 instanceof TPSplashAdapter) == false) goto L6;
            TPSplashAdapter r0 = (TPSplashAdapter) r5;
            r0.setAdContainerView(SplashMgr.g(this.a));
            r0.setShowListener(new ShowAdListener(r4, r5, ""));
            return;
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onZoomOutEnd(TPBaseAdapter r3) {
            TPTaskManager.getInstance().runOnMainThread(new t(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onZoomOutStart(TPBaseAdapter r3) {
            TPTaskManager.getInstance().runOnMainThread(new a(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void oneLayerLoadFailed(String r3, TPBaseAdapter r4, String r5) {
            TPTaskManager.getInstance().runOnMainThread(new r(this, r4, r3, r5));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void oneLayerLoadStart(TPBaseAdapter r3) {
            TPTaskManager.getInstance().runOnMainThread(new b(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void oneLayerLoaded(AdCache r3) {
            TPTaskManager.getInstance().runOnMainThread(new s(this, r3));
        }
    }

    public SplashMgr(Context r3, String r4) {
        this.f = null;
        this.o = false;
        this.p = false;
        this.q = new d(this);
        GlobalTradPlus.getInstance().refreshContext(r3);
        this.h = r4;
        this.d = new IntervalLock(1000);
        this.g = System.currentTimeMillis();
    }

    private LoadLifecycleCallback a(AdCache r3) {
        if (r3 == null) goto L8;
        if (r3.getCallback() == null) goto L8;
        r3.getCallback().refreshListener(this.q);
        return r3.getCallback();
    L8:
        return new LoadLifecycleCallback(this.h, this.q);
    }

    static /* synthetic */ String a(SplashMgr r0) {
        return r0.h;
    }

    private void a(float r9) {
        if (this.n == true) goto L6;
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
        if (this.o == false) goto L5;
    L7:
        boolean r3 = false;
    L8:
        this.n = r3;
        return;
    L5:
        if (6 != r2) goto L7;
        r3 = true;
        goto L8
    }

    private void a(ViewGroup r10, String r11) {
        if (FrequencyUtils.getInstance().needShowAd(this.h) == true) goto L6;
        LoadLifecycleCallback r12 = new LoadLifecycleCallback(this.h, this.q);
        r12.showAdStart(null, r11);
        r12.showAdEnd(null, r11, "4");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.h + " frequency limited");
        return;
    L6:
        AdCache r0 = AdCacheManager.getInstance().getAdCacheToShow(this.h);
        LoadLifecycleCallback r2 = a(r0);
        r2.showAdStart(r0, r11);
        if (r0 != null) goto L10;
        r2.showAdEnd(null, r11, "5", "cache is null");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.h + ", No Ad Ready 没有可用广告");
        return;
    L10:
        TPBaseAdapter r4 = r0.getAdapter();
        if ((r4 instanceof TPSplashAdapter) == false) goto L13;
    L18:
        r4.setCustomShowData(this.i);
        Object r1 = this.f;
        if (r1 == null) goto L22;
        r4.setNetworkExtObj(r1);
    L22:
        if ((r4 instanceof TPSplashAdapter) == false) goto L25;
        boolean r13 = b(r4, r2, r0, r10, r11);
    L28:
        if (r13 == false) goto L30;
        r2.showAdEnd(r0, r11, "1");
        FrequencyUtils.getInstance().addFrequencyShowCount(this.h);
    L30:
        Util.printLongStringLog("TPSplash", ConfigLoadManager.getInstance().getCurrentConfig(this.h));
        return;
    L25:
        if ((r4 instanceof TPInterstitialAdapter) == false) goto L27;
        r13 = a(r4, r2, r0, r11);
        goto L28
    L27:
        r13 = a(r4, r2, r0, r10, r11);
        goto L28
    L13:
        if ((r4 instanceof TPNativeAdapter) == true) goto L18;
        if ((r4 instanceof TPInterstitialAdapter) == true) goto L18;
        r2.showAdEnd(r0, r11, "104", "cache is not splash");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.h + " cache is not splash");
    }

    private void a(TPBaseAdapter r3, TPAdInfo r4, int r5) {
        new TPCallbackManager(this.h, r5, r3, r4).startCallbackRequest();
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

    static /* synthetic */ void a(SplashMgr r0, ViewGroup r1, String r2) {
        r0.a(r1, r2);
    }

    static /* synthetic */ void a(SplashMgr r0, TPBaseAdapter r1, TPAdInfo r2, int r3) {
        r0.a(r1, r2, r3);
    }

    static /* synthetic */ void a(SplashMgr r0, AdCache r1) {
        r0.b(r1);
    }

    private boolean a() {
        if (this.o == false) goto L5;
        return true;
    L5:
        if (this.n == true) goto L10;
        return false;
    L10:
        return true;
    }

    private boolean a(TPBaseAdapter r9, LoadLifecycleCallback r10, AdCache r11, ViewGroup r12, String r13) {
        Context r0 = GlobalTradPlus.getInstance().getContext();
        TPBaseAd r1 = r11.getAdObj();
        r1.setAdShowListener(new ShowAdListener(r10, r9, r13));
        if (r12 != null) goto L5;
        r12 = this.b;
    L5:
        r1.beforeRender(r12);
        LayoutInflater r2 = (LayoutInflater) r0.getSystemService("layout_inflater");
        TPNativeAdRender r3 = this.m;
        View r4 = null;
        if (r3 != null) goto L41;
        r3 = new TPNativeAdRenderImpl(r0, (ViewGroup) r2.inflate(ResourceUtils.getLayoutIdByName(r0, "tp_native_splash_ad"), null));     // Catch: Exception -> L9
    L9:
        e = move-exception;
        e.printStackTrace();
        CustomLogUtils r14 = CustomLogUtils.getInstance();
        CustomLogUtils.TradPlusLog r15 = CustomLogUtils.TradPlusLog.SHOW_ACTION;
        StringBuilder r16 = new StringBuilder();
        r16.append(this.h);
        String r17 = " layout inflate exception";
    L11:
        r16.append(r17);
        r14.log(r15, r16.toString());
        return false;
    L41:
    L25:
        e = move-exception;
        e.printStackTrace();
    L27:
        if (r4 != null) goto L29;
        r10.showAdEnd(r11, r13, "102", "layout view is null");
        r14 = CustomLogUtils.getInstance();
        r15 = CustomLogUtils.TradPlusLog.SHOW_ACTION;
        r16 = new StringBuilder();
        r16.append(this.h);
        r17 = " layout view is null";
        goto L11
    L29:
        r12.removeAllViews();
        ViewGroup r18 = r1.getCustomAdContainer();
        if (r4.getParent() == null) goto L32;
        ((ViewGroup) r4.getParent()).removeView(r4);
    L32:
        FrameLayout.LayoutParams r19 = new FrameLayout.LayoutParams(-1, -1);
        r19.gravity = 17;
        if (r18 != null) goto L35;
        r12.addView(r4, r19);
    L39:
        r1.registerClickAfterRender(r12, r3.getClickViews());
        EcpmUtils.putShowHighPrice(this.h, r9);
        return true;
    L35:
        if (r18.getParent() == null) goto L37;
        ((ViewGroup) r18.getParent()).removeView(r18);
    L37:
        r18.addView(r4);
        r12.addView(r18, r19);
        goto L39
    L15:
        if (r1.getNativeAdType() != 0) goto L19;
        CountDownView r6 = new CountDownView(r0, 0);     // Catch: Exception -> L25
        View r5 = r3.renderAdView(r1.getTPNativeView());     // Catch: Exception -> L25
        a(r1, r5, r3);     // Catch: Exception -> L25
        String r7 = this.h;     // Catch: Exception -> L25
    L17:
        View r8 = r6.setRenderAdView(r5, r7, r11, r10);     // Catch: Exception -> L25
    L24:
        r4 = r8;
        goto L27
    L19:
        if (r1.getNativeAdType() != 1) goto L22;
        r6 = new CountDownView(r0, 1);     // Catch: Exception -> L25
        r5 = r1.getRenderView();     // Catch: Exception -> L25
        r7 = this.h;     // Catch: Exception -> L25
        goto L17
    L22:
        if (r1.getNativeAdType() != 2) goto L27;
        r8 = r1.getMediaViews().get(0);     // Catch: Exception -> L25
        goto L24
    }

    private boolean a(TPBaseAdapter r3, LoadLifecycleCallback r4, AdCache r5, String r6) {
        TPInterstitialAdapter r0 = (TPInterstitialAdapter) r3;
        if (r0.isReady() == true) goto L6;
        r4.showAdEnd(r5, r6, "5");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.h + " not ready");
        AutoLoadManager.getInstance().isReadyFailed(this.h, 3);
        return false;
    L6:
        r0.setShowListener(new ShowAdListener(r4, r3, r6));
        r0.setDownloadListener(new DownloadAdListener(r4, r3));
        EcpmUtils.putShowHighPrice(this.h, r3);
        r0.showAd();
        return true;
    }

    static /* synthetic */ boolean a(SplashMgr r0, boolean r1) {
        r0.p = r1;
        return r1;
    }

    static /* synthetic */ LoadAdEveryLayerListener b(SplashMgr r0) {
        return r0.k;
    }

    private void b(int r5) {
        a(r5);
        AdMediationManager r0 = AdMediationManager.getInstance(this.h);
        if (r0.checkIsLoading() == false) goto L12;
        LoadAdEveryLayerListener r6 = this.k;
        if (r6 == null) goto L7;
        r6.onAdIsLoading(this.h);
    L7:
        LoadLifecycleCallback r7 = r0.getLoadCallback();
        if (r7 == null) goto L10;
        r7.refreshListener(this.q);
    L10:
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.LOAD_LOADING_ADS, this.h);
        return;
    L12:
        r0.setLoading(true);
        this.p = false;
        ConfigLoadManager.getInstance().setDefaultConfig(this.h, this.c);
        r0.loadAd(new LoadLifecycleCallback(this.h, this.q), r5);
    }

    private void b(AdCache r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.p == true) goto L8;
        this.p = true;
        AdMediationManager.getInstance(this.h).setLoading(false);
        TPTaskManager.getInstance().runOnMainThread(new c(this, r3));
        return;
    }

    private boolean b(TPBaseAdapter r7, LoadLifecycleCallback r8, AdCache r9, ViewGroup r10, String r11) {
        TPSplashAdapter r0 = (TPSplashAdapter) r7;
        ViewGroup r1 = r0.mAdContainerView;
        r7.setDownloadListener(new DownloadAdListener(r8, r7));
        if (r7.isReady() == true) goto L7;
        r8.showAdEnd(r9, r11, "5");
        CustomLogUtils r12 = CustomLogUtils.getInstance();
        CustomLogUtils.TradPlusLog r13 = CustomLogUtils.TradPlusLog.SHOW_ACTION;
        StringBuilder r14 = new StringBuilder();
        r14.append(this.h);
        String r15 = " not ready";
    L5:
        r14.append(r15);
        r12.log(r13, r14.toString());
        AutoLoadManager.getInstance().isReadyFailed(this.h, 3);
        return false;
    L7:
        if (r1 != null) goto L10;
        r8.showAdEnd(r9, r11, "5", "container view is null");
        r12 = CustomLogUtils.getInstance();
        r13 = CustomLogUtils.TradPlusLog.SHOW_ACTION;
        r14 = new StringBuilder();
        r14.append(this.h);
        r15 = " container view is null";
        goto L5
    L10:
        if (r1.getChildCount() <= 0) goto L12;
        r1.removeAllViews();
    L12:
        if (r10 != null) goto L14;
    L17:
        r0.setShowListener(new ShowAdListener(r8, r0, r11));
        r0.setDownloadListener(new DownloadAdListener(r8, r7));
        EcpmUtils.putShowHighPrice(this.h, r7);
        r0.showAd();
        return true;
    L14:
        if (r1.getParent() == null) goto L16;
        ((ViewGroup) r1.getParent()).removeView(r1);
    L16:
        r1.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        r10.addView(r1);
        goto L17
    }

    static /* synthetic */ DownloadListener c(SplashMgr r0) {
        return r0.j;
    }

    static /* synthetic */ SplashAdListener d(SplashMgr r0) {
        return r0.a;
    }

    static /* synthetic */ boolean e(SplashMgr r0) {
        return r0.a();
    }

    static /* synthetic */ IntervalLock f(SplashMgr r0) {
        return r0.d;
    }

    static /* synthetic */ ViewGroup g(SplashMgr r0) {
        return r0.b;
    }

    static /* synthetic */ boolean h(SplashMgr r0) {
        return r0.p;
    }

    static /* synthetic */ LoadFailedListener i(SplashMgr r0) {
        return r0.l;
    }

    public boolean entryAdScenario(String r5) {
        AdCache r0 = AdCacheManager.getInstance().getReadyAd(this.h);
        a(r0).entryScenario(r5, r0, this.g);
        if (r0 != null) goto L6;
        return false;
    L6:
        return true;
    }

    public TPCustomSplashAd getCustomSplashAd() {
        AdMediationManager.getInstance(this.h).setLoadSuccess(false);
        AdCache r0 = AdCacheManager.getInstance().getAdCacheToShow(this.h);
        if (r0 != null) goto L7;
        return null;
    L7:
        return new TPCustomSplashAd(this.h, r0, this.q, this.b);
    }

    public Object getSplashAd() {
        AdCache r0 = AdCacheManager.getInstance().getReadyAd(this.h);
        if (r0 != null) goto L5;
        return null;
    L5:
        TPBaseAdapter r1 = r0.getAdapter();
        if (r1 != null) goto L9;
        return null;
    L9:
        return r1.getNetworkObjectAd();
    }

    public boolean isReady() {
        if (this.d.isLocked() == true) goto L5;
        this.d.setExpireSecond(1);
        this.d.tryLock();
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
        this.e = r4;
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
        return this.e;
    }

    public void loadAd(ViewGroup r2, SplashAdListener r3, int r4, float r5) {
        String r0 = this.h;
        if (r0 != null) goto L5;
    L15:
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.LOAD_FAILED_NULL_UNITID);
        return;
    L5:
        if (r0.length() <= 0) goto L15;
        this.h = this.h.trim();
        if (r3 != null) goto L10;
        r3 = new SplashAdListener();
    L10:
        this.a = r3;
        this.b = r2;
        if (r2 != null) goto L13;
        Context r6 = GlobalTradPlus.getInstance().getContext();
        FrameLayout r7 = new FrameLayout(r6);
        this.b = r7;
        r7.setId(ResourceUtils.getViewIdByName(r6, "tp_splash_container_id"));
    L13:
        a(r4);
        a(r5);
        b(r4);
    }

    public void setAdListener(SplashAdListener r1) {
        this.a = r1;
    }

    public void setAllAdLoadListener(LoadAdEveryLayerListener r1) {
        this.k = r1;
    }

    public void setAutoLoadCallback(boolean r1) {
        this.o = r1;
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

    public void setDefaultConfig(String r3) {
        if (r3 != null) goto L4;
    L5:
        Log.i("tradplus", "SplashMgr setDefaultConfig config is null!");
    L6:
        this.c = r3;
        return;
    L4:
        if (r3.length() > 0) goto L6;
        goto L5
    }

    public void setDownloadListener(DownloadListener r1) {
        this.j = r1;
    }

    public void setLoadFailedListener(LoadFailedListener r1) {
        this.l = r1;
    }

    public void setNativeAdRender(TPNativeAdRender r1) {
        this.m = r1;
    }

    public void setNetworkExtObj(Object r1) {
        this.f = r1;
    }

    public void showAd(ViewGroup r3, String r4) {
        TPTaskManager.getInstance().runOnMainThread(new b(this, r3, r4));
    }
}
