package com.tradplus.ads.mgr.interstitial;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.adapter.interstitial.TPInterstitialAdapter;
import com.tradplus.ads.base.adapter.nativead.TPNativeAdapter;
import com.tradplus.ads.base.bean.TPAdError;
import com.tradplus.ads.base.bean.TPAdInfo;
import com.tradplus.ads.base.common.EcpmUtils;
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
import com.tradplus.ads.core.track.DownloadAdListener;
import com.tradplus.ads.core.track.LoadAdListener;
import com.tradplus.ads.core.track.LoadLifecycleCallback;
import com.tradplus.ads.core.track.ShowAdListener;
import com.tradplus.ads.mgr.autoload.AutoLoadManager;
import com.tradplus.ads.mgr.interstitial.views.InterNativeActivity;
import com.tradplus.ads.mgr.interstitial.views.InterNativeInfo;
import com.tradplus.ads.open.DownloadListener;
import com.tradplus.ads.open.LoadAdEveryLayerListener;
import com.tradplus.ads.open.LoadFailedListener;
import com.tradplus.ads.open.interstitial.InterstitialAdListener;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class InterstitialMgr {
    private InterstitialAdListener a;
    private IntervalLock b;
    private boolean c;
    private long d;
    private Object e;
    private DownloadListener f;
    private LoadFailedListener g;
    private String h;
    private Map<String, Object> i;
    private LoadAdEveryLayerListener j;
    private boolean k;
    private boolean l;
    private boolean m;
    private LoadAdListener n;
    private final InterstitialAdListener o;

    class a implements Runnable {
        final /* synthetic */ InterstitialMgr a;

        a(InterstitialMgr r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AdCache r0 = AdCacheManager.getInstance().getReadyAd(InterstitialMgr.a(this.a));
            InterstitialMgr.a(this.a, r0);
        }
    }

    class b implements Runnable {
        final /* synthetic */ Activity a;
        final /* synthetic */ String b;
        final /* synthetic */ InterstitialMgr c;

        b(InterstitialMgr r1, Activity r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.showAd(this.a, this.b);
        }
    }

    class c implements Runnable {
        final /* synthetic */ AdCache a;
        final /* synthetic */ InterstitialMgr b;

        c(InterstitialMgr r1, AdCache r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AutoLoadManager.getInstance().loadAdLoaded(InterstitialMgr.a(this.b));
            AdCache r0 = this.a;
            if (r0 != null) goto L5;
            TPBaseAdapter r1 = null;
        L6:
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(InterstitialMgr.a(this.b), r1);
            if (InterstitialMgr.b(this.b) != null) goto L9;
        L11:
            LogUtil.ownShow("InterstitialMgr onAdLoaded set 1s expired");
            InterstitialMgr.d(this.b).setExpireSecond(0);
            return;
        L9:
            if (InterstitialMgr.c(this.b) == false) goto L11;
            InterstitialMgr.b(this.b).onAdLoaded(r2);
            goto L11
        L5:
            r1 = r0.getAdapter();
            goto L6
        }
    }

    class d extends LoadAdListener {
        final /* synthetic */ InterstitialMgr a;

        class a implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ d b;

            a(d r1, TPBaseAdapter r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(InterstitialMgr.a(this.b.a), this.a);
                if (InterstitialMgr.g(this.b.a) == null) goto L6;
                InterstitialMgr.g(this.b.a).oneLayerLoadStart(r0);
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ d a;

            b(d r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (InterstitialMgr.g(this.a.a) == null) goto L6;
                InterstitialMgr.g(this.a.a).onAdStartLoad(InterstitialMgr.a(this.a.a));
                return;
            }
        }

        class c implements Runnable {
            final /* synthetic */ ConfigResponse.WaterfallBean a;
            final /* synthetic */ String b;
            final /* synthetic */ d c;

            c(d r1, ConfigResponse.WaterfallBean r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r7 = new TPAdInfo(InterstitialMgr.a(this.c.a), this.a, 0, this.b, false);
                if (InterstitialMgr.g(this.c.a) == null) goto L6;
                InterstitialMgr.g(this.c.a).onBiddingStart(r7);
                return;
            }
        }

        /* JADX INFO: renamed from: com.tradplus.ads.mgr.interstitial.InterstitialMgr$d$d, reason: collision with other inner class name */
        class RunnableC0649d implements Runnable {
            final /* synthetic */ ConfigResponse.WaterfallBean a;
            final /* synthetic */ long b;
            final /* synthetic */ String c;
            final /* synthetic */ boolean d;
            final /* synthetic */ String e;
            final /* synthetic */ d f;

            RunnableC0649d(d r1, ConfigResponse.WaterfallBean r2, long r3, String r5, boolean r6, String r7) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r5;
                this.d = r6;
                this.e = r7;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r7 = new TPAdInfo(InterstitialMgr.a(this.f.a), this.a, this.b, this.c, this.d);
                if (InterstitialMgr.g(this.f.a) == null) goto L6;
                InterstitialMgr.g(this.f.a).onBiddingEnd(r7, new TPAdError(this.e));
                return;
            }
        }

        class e implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ String b;
            final /* synthetic */ String c;
            final /* synthetic */ d d;

            e(d r1, TPBaseAdapter r2, String r3, String r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(InterstitialMgr.a(this.d.a), this.a);
                if (InterstitialMgr.b(this.d.a) == null) goto L6;
                InterstitialMgr.b(this.d.a).onAdVideoError(r0, new TPAdError(this.b, this.c));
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
                if (InterstitialMgr.h(this.f.a) == null) goto L6;
                InterstitialMgr.h(this.f.a).onDownloadStart(this.a, this.b, this.c, this.d, this.e);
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
                if (InterstitialMgr.h(this.g.a) == null) goto L6;
                InterstitialMgr.h(this.g.a).onDownloadUpdate(this.a, this.b, this.c, this.d, this.e, this.f);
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
                if (InterstitialMgr.h(this.f.a) == null) goto L6;
                InterstitialMgr.h(this.f.a).onDownloadPause(this.a, this.b, this.c, this.d, this.e);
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
                if (InterstitialMgr.h(this.f.a) == null) goto L6;
                InterstitialMgr.h(this.f.a).onDownloadFinish(this.a, this.b, this.c, this.d, this.e);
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
                if (InterstitialMgr.h(this.f.a) == null) goto L6;
                InterstitialMgr.h(this.f.a).onDownloadFail(this.a, this.b, this.c, this.d, this.e);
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
                LogUtil.ownShow("InterstitialMgr onAdLoadFailed set loading false");
                LogUtil.ownShow("InterstitialMgr onAdLoadFailed set allLoadFail false");
                LogUtil.ownShow("InterstitialMgr onAdLoadFailed set hasCallBackToDeveloper true");
                AutoLoadManager.getInstance().loadAdNoConnect(InterstitialMgr.a(this.b.a), this.a);
                TPAdError r0 = new TPAdError(this.a);
                if (InterstitialMgr.b(this.b.a) == null) goto L8;
                if (InterstitialMgr.c(this.b.a) == false) goto L8;
                InterstitialMgr.b(this.b.a).onAdFailed(r0);
            L8:
                if (InterstitialMgr.f(this.b.a) == null) goto L11;
                InterstitialMgr.f(this.b.a).onAdLoadFailed(r0, InterstitialMgr.a(this.b.a));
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
                if (InterstitialMgr.h(this.f.a) == null) goto L6;
                InterstitialMgr.h(this.f.a).onInstalled(this.a, this.b, this.c, this.d, this.e);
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
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(InterstitialMgr.a(this.b.a), this.a);
                if (InterstitialMgr.b(this.b.a) == null) goto L6;
                InterstitialMgr.b(this.b.a).onAdClicked(r0);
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
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(InterstitialMgr.a(this.b.a), this.a);
                if (InterstitialMgr.b(this.b.a) == null) goto L6;
                InterstitialMgr.b(this.b.a).onAdClosed(r0);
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
                GlobalImpressionManager.getInstance().onAdImpression(this.a);
                if (InterstitialMgr.b(this.b.a) == null) goto L6;
                InterstitialMgr.b(this.b.a).onAdImpression(this.a);
                return;
            }
        }

        class p implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ d b;

            p(d r1, TPBaseAdapter r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(InterstitialMgr.a(this.b.a), this.a);
                if (InterstitialMgr.b(this.b.a) == null) goto L6;
                InterstitialMgr.b(this.b.a).onAdVideoStart(r0);
                return;
            }
        }

        class q implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ d b;

            q(d r1, TPBaseAdapter r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(InterstitialMgr.a(this.b.a), this.a);
                if (InterstitialMgr.b(this.b.a) == null) goto L6;
                InterstitialMgr.b(this.b.a).onAdVideoEnd(r0);
                return;
            }
        }

        class r implements Runnable {
            final /* synthetic */ boolean a;
            final /* synthetic */ d b;

            r(d r1, boolean r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (InterstitialMgr.g(this.b.a) == null) goto L6;
                InterstitialMgr.g(this.b.a).onAdAllLoaded(this.a);
                return;
            }
        }

        class s implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ String b;
            final /* synthetic */ String c;
            final /* synthetic */ d d;

            s(d r1, TPBaseAdapter r2, String r3, String r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(InterstitialMgr.a(this.d.a), this.a);
                if (InterstitialMgr.g(this.d.a) == null) goto L6;
                InterstitialMgr.g(this.d.a).oneLayerLoadFailed(new TPAdError(this.b, this.c), r0);
                return;
            }
        }

        class t implements Runnable {
            final /* synthetic */ AdCache a;
            final /* synthetic */ d b;

            t(d r1, AdCache r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                AdCache r0 = this.a;
                if (r0 != null) goto L5;
                TPBaseAdapter r1 = null;
            L6:
                TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(InterstitialMgr.a(this.b.a), r1);
                if (InterstitialMgr.g(this.b.a) == null) goto L10;
                InterstitialMgr.g(this.b.a).oneLayerLoaded(r2);
                return;
            L10:
                return;
            L5:
                r1 = r0.getAdapter();
                goto L6
            }
        }

        d(InterstitialMgr r1) {
            this.a = r1;
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdAllLoaded(boolean r2, boolean r3) {
            if (r2 == true) goto L6;
            if (r3 == true) goto L6;
            AutoLoadManager.getInstance().loadAdFailed(InterstitialMgr.a(this.a));
        L6:
            if (InterstitialMgr.g(this.a) != null) goto L8;
            return;
        L8:
            TPTaskManager.getInstance().runOnMainThread(new r(this, r2));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdClicked(TPBaseAdapter r3) {
            if (InterstitialMgr.b(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new m(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdClosed(TPBaseAdapter r3) {
            AutoLoadManager.getInstance().adClose(InterstitialMgr.a(this.a));
            if (InterstitialMgr.b(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new n(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdLoadFailed(String r3) {
            if ("12" != r3) goto L6;
            AutoLoadManager.getInstance().loadAdFailed(InterstitialMgr.a(this.a));
        L6:
            if (InterstitialMgr.e(this.a) == true) goto L9;
            InterstitialMgr.a(this.a, true);
            AdMediationManager r0 = AdMediationManager.getInstance(InterstitialMgr.a(this.a));
            r0.setLoading(false);
            r0.setAllLoadFail();
            TPTaskManager.getInstance().runOnMainThread(new k(this, r3));
            return;
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdLoaded(AdCache r2) {
            InterstitialMgr.a(this.a, r2);
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdShow(TPBaseAdapter r4) {
            TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(InterstitialMgr.a(this.a), r4);
            InterstitialMgr.a(this.a, r4, r0, 1);
            TPTaskManager.getInstance().runOnMainThread(new o(this, r0));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdStartLoad() {
            if (InterstitialMgr.g(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new b(this));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdVideoEnd(TPBaseAdapter r3) {
            TPTaskManager.getInstance().runOnMainThread(new q(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdVideoError(String r3, TPBaseAdapter r4, String r5) {
            if (InterstitialMgr.b(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new e(this, r4, r3, r5));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdVideoStart(TPBaseAdapter r3) {
            TPTaskManager.getInstance().runOnMainThread(new p(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onBiddingEnd(ConfigResponse.WaterfallBean r12, long r13, boolean r15, String r16, String r17) {
            if (InterstitialMgr.g(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new RunnableC0649d(this, r12, r13, r17, r15, r16));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onBiddingStart(ConfigResponse.WaterfallBean r3, String r4) {
            if (InterstitialMgr.g(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new c(this, r3, r4));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onDownloadFail(TPBaseAdapter r13, long r14, long r16, String r18, String r19) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(InterstitialMgr.a(this.a), r13);
            if (InterstitialMgr.h(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new j(this, r2, r14, r16, r18, r19));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onDownloadFinish(TPBaseAdapter r13, long r14, long r16, String r18, String r19) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(InterstitialMgr.a(this.a), r13);
            if (InterstitialMgr.h(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new i(this, r2, r14, r16, r18, r19));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onDownloadPause(TPBaseAdapter r13, long r14, long r16, String r18, String r19) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(InterstitialMgr.a(this.a), r13);
            if (InterstitialMgr.h(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new h(this, r2, r14, r16, r18, r19));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onDownloadStart(TPBaseAdapter r13, long r14, long r16, String r18, String r19) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(InterstitialMgr.a(this.a), r13);
            if (InterstitialMgr.h(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new f(this, r2, r14, r16, r18, r19));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onDownloadUpdate(TPBaseAdapter r14, long r15, long r17, String r19, String r20, int r21) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(InterstitialMgr.a(this.a), r14);
            if (InterstitialMgr.h(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new g(this, r2, r15, r17, r19, r20, r21));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onInstalled(TPBaseAdapter r13, long r14, long r16, String r18, String r19) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(InterstitialMgr.a(this.a), r13);
            if (InterstitialMgr.h(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new l(this, r2, r14, r16, r18, r19));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void oneLayerLoadFailed(String r3, TPBaseAdapter r4, String r5) {
            if (InterstitialMgr.g(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new s(this, r4, r3, r5));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void oneLayerLoadStart(TPBaseAdapter r3) {
            if (InterstitialMgr.g(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new a(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void oneLayerLoaded(AdCache r3) {
            if (InterstitialMgr.g(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new t(this, r3));
        }
    }

    class e implements InterstitialAdListener {
        final /* synthetic */ InterstitialMgr a;

        e(InterstitialMgr r1) {
            this.a = r1;
        }

        @Override // com.tradplus.ads.open.interstitial.InterstitialAdListener
        public void onAdClicked(TPAdInfo r1) {
        }

        @Override // com.tradplus.ads.open.interstitial.InterstitialAdListener
        public void onAdClosed(TPAdInfo r1) {
        }

        @Override // com.tradplus.ads.open.interstitial.InterstitialAdListener
        public void onAdFailed(TPAdError r1) {
        }

        @Override // com.tradplus.ads.open.interstitial.InterstitialAdListener
        public void onAdImpression(TPAdInfo r1) {
        }

        @Override // com.tradplus.ads.open.interstitial.InterstitialAdListener
        public void onAdLoaded(TPAdInfo r1) {
        }

        @Override // com.tradplus.ads.open.interstitial.InterstitialAdListener
        public void onAdVideoEnd(TPAdInfo r1) {
        }

        @Override // com.tradplus.ads.open.interstitial.InterstitialAdListener
        public void onAdVideoError(TPAdInfo r1, TPAdError r2) {
        }

        @Override // com.tradplus.ads.open.interstitial.InterstitialAdListener
        public void onAdVideoStart(TPAdInfo r1) {
        }
    }

    public InterstitialMgr(Context r3, String r4) {
        this.e = null;
        this.l = false;
        this.m = false;
        this.n = new d(this);
        this.o = new e(this);
        GlobalTradPlus.getInstance().refreshContext(r3);
        this.h = r4;
        this.b = new IntervalLock(1000);
        this.d = System.currentTimeMillis();
    }

    private LoadLifecycleCallback a(AdCache r3) {
        if (r3 == null) goto L8;
        if (r3.getCallback() == null) goto L8;
        r3.getCallback().refreshListener(this.n);
        return r3.getCallback();
    L8:
        return new LoadLifecycleCallback(this.h, this.n);
    }

    static /* synthetic */ String a(InterstitialMgr r0) {
        return r0.h;
    }

    private void a(float r9) {
        if (this.k == true) goto L6;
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
        if (this.l == false) goto L5;
    L7:
        boolean r3 = false;
    L8:
        this.k = r3;
        return;
    L5:
        if (6 != r2) goto L7;
        r3 = true;
        goto L8
    }

    private void a(TPBaseAdapter r3, TPAdInfo r4, int r5) {
        new TPCallbackManager(this.h, r5, r3, r4).startCallbackRequest();
    }

    private void a(AdCache r3, TPBaseAdapter r4, LoadLifecycleCallback r5, String r6) {
        TPInterstitialAdapter r0 = (TPInterstitialAdapter) r4;
        Object r1 = this.e;
        if (r1 == null) goto L6;
        r0.setNetworkExtObj(r1);
    L6:
        if (r0.isReady() == true) goto L9;
        r5.showAdEnd(r3, r6, "5");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.h + " not ready");
        AutoLoadManager.getInstance().isReadyFailed(this.h, 3);
        return;
    L9:
        r0.setShowListener(new ShowAdListener(r5, r4, r6));
        r0.setDownloadListener(new DownloadAdListener(r5, r4));
        r0.showAd();
    }

    static /* synthetic */ void a(InterstitialMgr r0, TPBaseAdapter r1, TPAdInfo r2, int r3) {
        r0.a(r1, r2, r3);
    }

    static /* synthetic */ void a(InterstitialMgr r0, AdCache r1) {
        r0.b(r1);
    }

    private boolean a() {
        if (this.l == false) goto L5;
        return true;
    L5:
        if (this.k == true) goto L10;
        return false;
    L10:
        return true;
    }

    static /* synthetic */ boolean a(InterstitialMgr r0, boolean r1) {
        r0.m = r1;
        return r1;
    }

    static /* synthetic */ InterstitialAdListener b(InterstitialMgr r0) {
        return r0.a;
    }

    private void b(AdCache r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (this.m == true) goto L8;
        this.m = true;
        AdMediationManager r1 = AdMediationManager.getInstance(this.h);
        LogUtil.ownShow("InterstitialMgr onAdLoaded set loading false");
        LogUtil.ownShow("InterstitialMgr onAdLoaded set loadSuccessButNotShow true");
        r1.setLoading(false);
        r1.setLoadSuccess(true);
        TPTaskManager.getInstance().runOnMainThread(new c(this, r4));
        return;
    }

    private void b(AdCache r3, TPBaseAdapter r4, LoadLifecycleCallback r5, String r6) {
        InterNativeInfo r0 = new InterNativeInfo();
        r0.setAdUnitId(this.h);
        r0.setAdSceneId(r6);
        r0.setAdCache(r3);
        r0.setAdapter(r4);
        r0.setCallback(r5);
        ConfigResponse.WaterfallBean r7 = r3.getConfigBean();
        if (r7 == null) goto L5;
        int r8 = r7.getFull_screen_video();
    L6:
        r0.setFullScreen(r8);
        InterNativeMgr.getInstance().setAdUnitId(this.h, r0);
        InterNativeActivity.start(this.h);
        return;
    L5:
        r8 = 1;
        goto L6
    }

    static /* synthetic */ boolean c(InterstitialMgr r0) {
        return r0.a();
    }

    static /* synthetic */ IntervalLock d(InterstitialMgr r0) {
        return r0.b;
    }

    static /* synthetic */ boolean e(InterstitialMgr r0) {
        return r0.m;
    }

    static /* synthetic */ LoadFailedListener f(InterstitialMgr r0) {
        return r0.g;
    }

    static /* synthetic */ LoadAdEveryLayerListener g(InterstitialMgr r0) {
        return r0.j;
    }

    static /* synthetic */ DownloadListener h(InterstitialMgr r0) {
        return r0.f;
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

    public TPCustomInterstitialAd getCustomInterstitialAd() {
        AdMediationManager.getInstance(this.h).setLoadSuccess(false);
        AdCache r0 = AdCacheManager.getInstance().getAdCacheToShow(this.h);
        if (r0 != null) goto L7;
        return null;
    L7:
        return new TPCustomInterstitialAd(this.h, r0, this.n);
    }

    public Object getInterstitialAd() {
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
        LoadAdEveryLayerListener r6 = this.j;
        if (r6 == null) goto L7;
        r6.onAdIsLoading(this.h);
    L7:
        LoadLifecycleCallback r7 = r0.getLoadCallback();
        if (r7 == null) goto L10;
        r7.refreshListener(this.n);
    L10:
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.LOAD_LOADING_ADS, this.h);
        return;
    L12:
        r0.setLoading(true);
        LogUtil.ownShow("InterstitialMgr loadAd setLoading true");
        LogUtil.ownShow("InterstitialMgr loadAd set hasCallBackToDeveloper false");
        this.m = false;
        AutoLoadManager.getInstance().loadAdStart(this.h);
        r0.loadAd(new LoadLifecycleCallback(this.h, this.n), r5);
    }

    public void loadAd(InterstitialAdListener r2, int r3, float r4) {
        String r0 = this.h;
        if (r0 != null) goto L5;
    L12:
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.LOAD_FAILED_NULL_UNITID);
        return;
    L5:
        if (r0.length() <= 0) goto L12;
        this.h = this.h.trim();
        if (r2 != null) goto L10;
        r2 = this.o;
    L10:
        this.a = r2;
        a(r3);
        a(r4);
        loadAd(r3);
    }

    public void onDestroy() {
        this.a = null;
        this.j = null;
        this.g = null;
        LogUtil.ownShow("onDestroy:" + this.h);
    }

    public void reload() {
        AutoLoadManager.getInstance().checkReloadAdExpired(this.h, 7);
    }

    public void safeShowAd(Activity r3, String r4) {
        TPTaskManager.getInstance().runOnMainThread(new b(this, r3, r4));
    }

    public void setAdListener(InterstitialAdListener r1) {
        this.a = r1;
    }

    public void setAllAdLoadListener(LoadAdEveryLayerListener r1) {
        this.j = r1;
    }

    public void setAutoLoadCallback(boolean r1) {
        this.l = r1;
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
        this.f = r1;
    }

    public void setLoadFailedListener(LoadFailedListener r1) {
        this.g = r1;
    }

    public void setNetworkExtObj(Object r1) {
        this.e = r1;
    }

    public void showAd(Activity r5, String r6) {
        GlobalTradPlus.getInstance().refreshContext(r5);
        GlobalTradPlus.getInstance().getContext();
        AdMediationManager.getInstance(this.h).setLoadSuccess(false);
        LogUtil.ownShow("InterstitialMgr showAd set loadSuccessButNotShow false");
        if (FrequencyUtils.getInstance().needShowAd(this.h) == true) goto L6;
        LoadLifecycleCallback r7 = new LoadLifecycleCallback(this.h, this.n);
        r7.showAdStart(null, r6);
        r7.showAdEnd(null, r6, "4");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.h + " frequency limited");
        return;
    L6:
        AdCache r8 = AdCacheManager.getInstance().getAdCacheToShow(this.h);
        LoadLifecycleCallback r1 = a(r8);
        r1.showAdStart(r8, r6);
        if (r8 != null) goto L10;
        r1.showAdEnd(null, r6, "5", "cache is null");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.h + ": No Ad Ready 没有可用广告");
        AutoLoadManager.getInstance().isReadyFailed(this.h, 3);
        return;
    L10:
        TPBaseAdapter r0 = r8.getAdapter();
        if ((r0 instanceof TPInterstitialAdapter) == false) goto L13;
    L16:
        r0.setCustomShowData(this.i);
        if ((r0 instanceof TPNativeAdapter) == false) goto L19;
        b(r8, r0, r1, r6);
    L20:
        r1.showAdEnd(r8, r6, "1");
        EcpmUtils.putShowHighPrice(this.h, r0);
        FrequencyUtils.getInstance().addFrequencyShowCount(this.h);
        return;
    L19:
        a(r8, r0, r1, r6);
        goto L20
    L13:
        if ((r0 instanceof TPNativeAdapter) == true) goto L16;
        r1.showAdEnd(r8, r6, "5", "cache is not interstitial");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.h + " cache is not interstitial");
    }
}
