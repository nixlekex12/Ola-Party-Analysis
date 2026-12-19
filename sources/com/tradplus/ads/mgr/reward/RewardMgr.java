package com.tradplus.ads.mgr.reward;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.adapter.reward.TPRewardAdapter;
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
import com.tradplus.ads.open.DownloadListener;
import com.tradplus.ads.open.LoadAdEveryLayerListener;
import com.tradplus.ads.open.LoadFailedListener;
import com.tradplus.ads.open.RewardAdExListener;
import com.tradplus.ads.open.reward.RewardAdListener;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class RewardMgr {
    private RewardAdListener a;
    private IntervalLock b;
    private boolean c;
    private long d;
    private Object e;
    private RewardAdExListener f;
    private LoadFailedListener g;
    private String h;
    private Map<String, Object> i;
    private DownloadListener j;
    private LoadAdEveryLayerListener k;
    private boolean l;
    private boolean m;
    private boolean n;
    private LoadAdListener o;
    private final RewardAdListener p;

    class a implements Runnable {
        final /* synthetic */ RewardMgr a;

        a(RewardMgr r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AdCache r0 = AdCacheManager.getInstance().getReadyAd(RewardMgr.a(this.a));
            RewardMgr.a(this.a, r0);
        }
    }

    class b implements Runnable {
        final /* synthetic */ Activity a;
        final /* synthetic */ String b;
        final /* synthetic */ RewardMgr c;

        b(RewardMgr r1, Activity r2, String r3) {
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
        final /* synthetic */ RewardMgr b;

        c(RewardMgr r1, AdCache r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AutoLoadManager.getInstance().loadAdLoaded(RewardMgr.a(this.b));
            AdCache r0 = this.a;
            if (r0 != null) goto L5;
            TPBaseAdapter r1 = null;
        L6:
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(RewardMgr.a(this.b), r1);
            if (RewardMgr.c(this.b) != null) goto L9;
        L11:
            LogUtil.ownShow("RewardMgr onAdLoaded set 1s expired");
            RewardMgr.e(this.b).setExpireSecond(0);
            return;
        L9:
            if (RewardMgr.d(this.b) == false) goto L11;
            RewardMgr.c(this.b).onAdLoaded(r2);
            goto L11
        L5:
            r1 = r0.getAdapter();
            goto L6
        }
    }

    class d extends LoadAdListener {
        final /* synthetic */ RewardMgr a;

        class a implements Runnable {
            final /* synthetic */ d a;

            a(d r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (RewardMgr.h(this.a.a) == null) goto L6;
                RewardMgr.h(this.a.a).onAdStartLoad(RewardMgr.a(this.a.a));
                return;
            }
        }

        class a0 implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ d b;

            a0(d r1, TPAdInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (RewardMgr.c(this.b.a) == null) goto L6;
                RewardMgr.c(this.b.a).onAdVideoEnd(this.a);
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ boolean a;
            final /* synthetic */ d b;

            b(d r1, boolean r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (RewardMgr.h(this.b.a) == null) goto L6;
                RewardMgr.h(this.b.a).onAdAllLoaded(this.a);
                return;
            }
        }

        class b0 implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ d b;

            b0(d r1, TPAdInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (RewardMgr.c(this.b.a) == null) goto L6;
                RewardMgr.c(this.b.a).onAdReward(this.a);
                return;
            }
        }

        class c implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ String b;
            final /* synthetic */ String c;
            final /* synthetic */ d d;

            c(d r1, TPBaseAdapter r2, String r3, String r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(RewardMgr.a(this.d.a), this.a);
                if (RewardMgr.h(this.d.a) == null) goto L6;
                RewardMgr.h(this.d.a).oneLayerLoadFailed(new TPAdError(this.b, this.c), r0);
                return;
            }
        }

        class c0 implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ d b;

            c0(d r1, TPAdInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (RewardMgr.c(this.b.a) == null) goto L6;
                RewardMgr.c(this.b.a).onAdReward(this.a);
                return;
            }
        }

        /* JADX INFO: renamed from: com.tradplus.ads.mgr.reward.RewardMgr$d$d, reason: collision with other inner class name */
        class RunnableC0655d implements Runnable {
            final /* synthetic */ AdCache a;
            final /* synthetic */ d b;

            RunnableC0655d(d r1, AdCache r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                AdCache r0 = this.a;
                if (r0 != null) goto L5;
                TPBaseAdapter r1 = null;
            L6:
                TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(RewardMgr.a(this.b.a), r1);
                if (RewardMgr.h(this.b.a) == null) goto L10;
                RewardMgr.h(this.b.a).oneLayerLoaded(r2);
                return;
            L10:
                return;
            L5:
                r1 = r0.getAdapter();
                goto L6
            }
        }

        class d0 implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ d b;

            d0(d r1, TPAdInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (RewardMgr.c(this.b.a) == null) goto L6;
                RewardMgr.c(this.b.a).onAdReward(this.a);
                return;
            }
        }

        class e implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ d b;

            e(d r1, TPBaseAdapter r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(RewardMgr.a(this.b.a), this.a);
                if (RewardMgr.h(this.b.a) == null) goto L6;
                RewardMgr.h(this.b.a).oneLayerLoadStart(r0);
                return;
            }
        }

        class f implements Runnable {
            final /* synthetic */ ConfigResponse.WaterfallBean a;
            final /* synthetic */ String b;
            final /* synthetic */ d c;

            f(d r1, ConfigResponse.WaterfallBean r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r7 = new TPAdInfo(RewardMgr.a(this.c.a), this.a, 0, this.b, false);
                if (RewardMgr.h(this.c.a) == null) goto L6;
                RewardMgr.h(this.c.a).onBiddingStart(r7);
                return;
            }
        }

        class g implements Runnable {
            final /* synthetic */ ConfigResponse.WaterfallBean a;
            final /* synthetic */ long b;
            final /* synthetic */ String c;
            final /* synthetic */ boolean d;
            final /* synthetic */ String e;
            final /* synthetic */ d f;

            g(d r1, ConfigResponse.WaterfallBean r2, long r3, String r5, boolean r6, String r7) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r5;
                this.d = r6;
                this.e = r7;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r7 = new TPAdInfo(RewardMgr.a(this.f.a), this.a, this.b, this.c, this.d);
                if (RewardMgr.h(this.f.a) == null) goto L6;
                RewardMgr.h(this.f.a).onBiddingEnd(r7, new TPAdError(this.e));
                return;
            }
        }

        class h implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ String b;
            final /* synthetic */ String c;
            final /* synthetic */ d d;

            h(d r1, TPBaseAdapter r2, String r3, String r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(RewardMgr.a(this.d.a), this.a);
                if (RewardMgr.c(this.d.a) == null) goto L6;
                RewardMgr.c(this.d.a).onAdVideoError(r0, new TPAdError(this.b, this.c));
                return;
            }
        }

        class i implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ d b;

            i(d r1, TPAdInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (RewardMgr.i(this.b.a) == null) goto L6;
                RewardMgr.i(this.b.a).onAdPlayAgainReward(this.a);
                return;
            }
        }

        class j implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ d b;

            j(d r1, TPAdInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (RewardMgr.i(this.b.a) == null) goto L6;
                RewardMgr.i(this.b.a).onAdPlayAgainReward(this.a);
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
                AutoLoadManager.getInstance().loadAdNoConnect(RewardMgr.a(this.b.a), this.a);
                TPAdError r0 = new TPAdError(this.a);
                if (RewardMgr.c(this.b.a) == null) goto L8;
                if (RewardMgr.d(this.b.a) == false) goto L8;
                RewardMgr.c(this.b.a).onAdFailed(r0);
            L8:
                if (RewardMgr.g(this.b.a) == null) goto L11;
                RewardMgr.g(this.b.a).onAdLoadFailed(r0, RewardMgr.a(this.b.a));
                return;
            }
        }

        class l implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ d b;

            l(d r1, TPAdInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (RewardMgr.i(this.b.a) == null) goto L6;
                RewardMgr.i(this.b.a).onAdPlayAgainReward(this.a);
                return;
            }
        }

        class m implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ d b;

            m(d r1, TPAdInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                GlobalImpressionManager.getInstance().onAdImpression(this.a);
                if (RewardMgr.i(this.b.a) == null) goto L6;
                RewardMgr.i(this.b.a).onAdAgainImpression(this.a);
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
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(RewardMgr.a(this.b.a), this.a);
                if (RewardMgr.i(this.b.a) == null) goto L6;
                RewardMgr.i(this.b.a).onAdAgainVideoStart(r0);
                return;
            }
        }

        class o implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ d b;

            o(d r1, TPBaseAdapter r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(RewardMgr.a(this.b.a), this.a);
                if (RewardMgr.i(this.b.a) == null) goto L6;
                RewardMgr.i(this.b.a).onAdAgainVideoEnd(r0);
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
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(RewardMgr.a(this.b.a), this.a);
                if (RewardMgr.i(this.b.a) == null) goto L6;
                RewardMgr.i(this.b.a).onAdAgainVideoClicked(r0);
                return;
            }
        }

        class q implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ long b;
            final /* synthetic */ long c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;
            final /* synthetic */ d f;

            q(d r1, TPAdInfo r2, long r3, long r5, String r7, String r8) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r5;
                this.d = r7;
                this.e = r8;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (RewardMgr.b(this.f.a) == null) goto L6;
                RewardMgr.b(this.f.a).onDownloadStart(this.a, this.b, this.c, this.d, this.e);
                return;
            }
        }

        class r implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ long b;
            final /* synthetic */ long c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;
            final /* synthetic */ int f;
            final /* synthetic */ d g;

            r(d r1, TPAdInfo r2, long r3, long r5, String r7, String r8, int r9) {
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
                if (RewardMgr.b(this.g.a) == null) goto L6;
                RewardMgr.b(this.g.a).onDownloadUpdate(this.a, this.b, this.c, this.d, this.e, this.f);
                return;
            }
        }

        class s implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ long b;
            final /* synthetic */ long c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;
            final /* synthetic */ d f;

            s(d r1, TPAdInfo r2, long r3, long r5, String r7, String r8) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r5;
                this.d = r7;
                this.e = r8;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (RewardMgr.b(this.f.a) == null) goto L6;
                RewardMgr.b(this.f.a).onDownloadPause(this.a, this.b, this.c, this.d, this.e);
                return;
            }
        }

        class t implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ long b;
            final /* synthetic */ long c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;
            final /* synthetic */ d f;

            t(d r1, TPAdInfo r2, long r3, long r5, String r7, String r8) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r5;
                this.d = r7;
                this.e = r8;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (RewardMgr.b(this.f.a) == null) goto L6;
                RewardMgr.b(this.f.a).onDownloadFinish(this.a, this.b, this.c, this.d, this.e);
                return;
            }
        }

        class u implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ long b;
            final /* synthetic */ long c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;
            final /* synthetic */ d f;

            u(d r1, TPAdInfo r2, long r3, long r5, String r7, String r8) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r5;
                this.d = r7;
                this.e = r8;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (RewardMgr.b(this.f.a) == null) goto L6;
                RewardMgr.b(this.f.a).onDownloadFail(this.a, this.b, this.c, this.d, this.e);
                return;
            }
        }

        class v implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ d b;

            v(d r1, TPBaseAdapter r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(RewardMgr.a(this.b.a), this.a);
                if (RewardMgr.c(this.b.a) == null) goto L6;
                RewardMgr.c(this.b.a).onAdClicked(r0);
                return;
            }
        }

        class w implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ long b;
            final /* synthetic */ long c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;
            final /* synthetic */ d f;

            w(d r1, TPAdInfo r2, long r3, long r5, String r7, String r8) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r5;
                this.d = r7;
                this.e = r8;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (RewardMgr.b(this.f.a) == null) goto L6;
                RewardMgr.b(this.f.a).onInstalled(this.a, this.b, this.c, this.d, this.e);
                return;
            }
        }

        class x implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ d b;

            x(d r1, TPBaseAdapter r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(RewardMgr.a(this.b.a), this.a);
                if (RewardMgr.c(this.b.a) == null) goto L6;
                RewardMgr.c(this.b.a).onAdClosed(r0);
                return;
            }
        }

        class y implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ d b;

            y(d r1, TPAdInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                GlobalImpressionManager.getInstance().onAdImpression(this.a);
                if (RewardMgr.c(this.b.a) == null) goto L6;
                RewardMgr.c(this.b.a).onAdImpression(this.a);
                return;
            }
        }

        class z implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ d b;

            z(d r1, TPAdInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (RewardMgr.c(this.b.a) == null) goto L6;
                RewardMgr.c(this.b.a).onAdVideoStart(this.a);
                return;
            }
        }

        d(RewardMgr r1) {
            this.a = r1;
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdAgainShow(TPBaseAdapter r4) {
            TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(RewardMgr.a(this.a), r4);
            RewardMgr.a(this.a, r4, r0, 1);
            TPTaskManager.getInstance().runOnMainThread(new m(this, r0));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdAgainVideoClicked(TPBaseAdapter r3) {
            if (RewardMgr.i(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new p(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdAgainVideoEnd(TPBaseAdapter r3) {
            if (RewardMgr.i(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new o(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdAgainVideoStart(TPBaseAdapter r3) {
            if (RewardMgr.i(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new n(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdAllLoaded(boolean r2, boolean r3) {
            if (r2 == true) goto L6;
            if (r3 == true) goto L6;
            AutoLoadManager.getInstance().loadAdFailed(RewardMgr.a(this.a));
        L6:
            if (RewardMgr.h(this.a) != null) goto L8;
            return;
        L8:
            TPTaskManager.getInstance().runOnMainThread(new b(this, r2));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdClicked(TPBaseAdapter r3) {
            if (RewardMgr.c(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new v(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdClosed(TPBaseAdapter r3) {
            AutoLoadManager.getInstance().adClose(RewardMgr.a(this.a));
            if (RewardMgr.c(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new x(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdLoadFailed(String r3) {
            if ("12" != r3) goto L6;
            AutoLoadManager.getInstance().loadAdFailed(RewardMgr.a(this.a));
        L6:
            if (RewardMgr.f(this.a) == true) goto L9;
            RewardMgr.a(this.a, true);
            AdMediationManager r0 = AdMediationManager.getInstance(RewardMgr.a(this.a));
            r0.setLoading(false);
            LogUtil.ownShow("RewardMgr onAdLoadFailed set loading false");
            LogUtil.ownShow("RewardMgr onAdLoadFailed set allLoadFail false");
            LogUtil.ownShow("RewardMgr onAdLoadFailed set hasCallBackToDeveloper true");
            r0.setAllLoadFail();
            TPTaskManager.getInstance().runOnMainThread(new k(this, r3));
            return;
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdLoaded(AdCache r2) {
            RewardMgr.a(this.a, r2);
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdShow(TPBaseAdapter r4) {
            TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(RewardMgr.a(this.a), r4);
            RewardMgr.a(this.a, r4, r0, 1);
            TPTaskManager.getInstance().runOnMainThread(new y(this, r0));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdStartLoad() {
            if (RewardMgr.h(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new a(this));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdVideoEnd(TPBaseAdapter r3) {
            TPAdInfo r4 = TPAdInfoUtils.getTPAdInfo(RewardMgr.a(this.a), r3);
            TPTaskManager.getInstance().runOnMainThread(new a0(this, r4));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdVideoError(String r3, TPBaseAdapter r4, String r5) {
            if (RewardMgr.c(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new h(this, r4, r3, r5));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdVideoStart(TPBaseAdapter r3) {
            TPAdInfo r4 = TPAdInfoUtils.getTPAdInfo(RewardMgr.a(this.a), r3);
            TPTaskManager.getInstance().runOnMainThread(new z(this, r4));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onBiddingEnd(ConfigResponse.WaterfallBean r12, long r13, boolean r15, String r16, String r17) {
            if (RewardMgr.h(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new g(this, r12, r13, r17, r15, r16));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onBiddingStart(ConfigResponse.WaterfallBean r3, String r4) {
            if (RewardMgr.h(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new f(this, r3, r4));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onDownloadFail(TPBaseAdapter r13, long r14, long r16, String r18, String r19) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(RewardMgr.a(this.a), r13);
            if (RewardMgr.b(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new u(this, r2, r14, r16, r18, r19));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onDownloadFinish(TPBaseAdapter r13, long r14, long r16, String r18, String r19) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(RewardMgr.a(this.a), r13);
            if (RewardMgr.b(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new t(this, r2, r14, r16, r18, r19));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onDownloadPause(TPBaseAdapter r13, long r14, long r16, String r18, String r19) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(RewardMgr.a(this.a), r13);
            if (RewardMgr.b(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new s(this, r2, r14, r16, r18, r19));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onDownloadStart(TPBaseAdapter r13, long r14, long r16, String r18, String r19) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(RewardMgr.a(this.a), r13);
            if (RewardMgr.b(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new q(this, r2, r14, r16, r18, r19));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onDownloadUpdate(TPBaseAdapter r14, long r15, long r17, String r19, String r20, int r21) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(RewardMgr.a(this.a), r14);
            if (RewardMgr.b(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new r(this, r2, r15, r17, r19, r20, r21));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onInstalled(TPBaseAdapter r13, long r14, long r16, String r18, String r19) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(RewardMgr.a(this.a), r13);
            if (RewardMgr.b(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new w(this, r2, r14, r16, r18, r19));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onPlayAgainReward(TPBaseAdapter r4) {
            TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(RewardMgr.a(this.a), r4);
            RewardMgr.a(this.a, r4, r0, 0);
            if (RewardMgr.i(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new i(this, r0));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onPlayAgainReward(TPBaseAdapter r2, String r3, int r4) {
            TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(RewardMgr.a(this.a), r2);
            r0.setRewardInfo(r3, r4);
            RewardMgr.a(this.a, r2, r0, 0);
            if (RewardMgr.i(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new j(this, r0));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onPlayAgainReward(TPBaseAdapter r3, Map<String, Object> r4) {
            TPAdInfo r5 = TPAdInfoUtils.getTPAdInfo(RewardMgr.a(this.a), r3, r4);
            RewardMgr.a(this.a, r3, r5, 0);
            if (RewardMgr.i(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new l(this, r5));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onReward(TPBaseAdapter r4) {
            TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(RewardMgr.a(this.a), r4);
            RewardMgr.a(this.a, r4, r0, 0);
            if (RewardMgr.c(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new b0(this, r0));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onReward(TPBaseAdapter r2, String r3, int r4) {
            TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(RewardMgr.a(this.a), r2);
            r0.setRewardInfo(r3, r4);
            RewardMgr.a(this.a, r2, r0, 0);
            if (RewardMgr.c(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new c0(this, r0));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onReward(TPBaseAdapter r3, Map<String, Object> r4) {
            TPAdInfo r5 = TPAdInfoUtils.getTPAdInfo(RewardMgr.a(this.a), r3, r4);
            RewardMgr.a(this.a, r3, r5, 0);
            if (RewardMgr.c(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new d0(this, r5));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void oneLayerLoadFailed(String r3, TPBaseAdapter r4, String r5) {
            if (RewardMgr.h(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new c(this, r4, r3, r5));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void oneLayerLoadStart(TPBaseAdapter r3) {
            if (RewardMgr.h(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new e(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void oneLayerLoaded(AdCache r3) {
            if (RewardMgr.h(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new RunnableC0655d(this, r3));
        }
    }

    class e implements RewardAdListener {
        final /* synthetic */ RewardMgr a;

        e(RewardMgr r1) {
            this.a = r1;
        }

        @Override // com.tradplus.ads.open.reward.RewardAdListener
        public void onAdClicked(TPAdInfo r1) {
        }

        @Override // com.tradplus.ads.open.reward.RewardAdListener
        public void onAdClosed(TPAdInfo r1) {
        }

        @Override // com.tradplus.ads.open.reward.RewardAdListener
        public void onAdFailed(TPAdError r1) {
        }

        @Override // com.tradplus.ads.open.reward.RewardAdListener
        public void onAdImpression(TPAdInfo r1) {
        }

        @Override // com.tradplus.ads.open.reward.RewardAdListener
        public void onAdLoaded(TPAdInfo r1) {
        }

        @Override // com.tradplus.ads.open.reward.RewardAdListener
        public void onAdReward(TPAdInfo r1) {
        }

        @Override // com.tradplus.ads.open.reward.RewardAdListener
        public void onAdVideoEnd(TPAdInfo r1) {
        }

        @Override // com.tradplus.ads.open.reward.RewardAdListener
        public void onAdVideoError(TPAdInfo r1, TPAdError r2) {
        }

        @Override // com.tradplus.ads.open.reward.RewardAdListener
        public void onAdVideoStart(TPAdInfo r1) {
        }
    }

    public RewardMgr(Context r3, String r4) {
        this.e = null;
        this.l = false;
        this.n = false;
        this.o = new d(this);
        this.p = new e(this);
        GlobalTradPlus.getInstance().refreshContext(r3);
        this.h = r4;
        this.b = new IntervalLock(1000);
        this.d = System.currentTimeMillis();
    }

    private LoadLifecycleCallback a(AdCache r3) {
        if (r3 == null) goto L8;
        if (r3.getCallback() == null) goto L8;
        r3.getCallback().refreshListener(this.o);
        return r3.getCallback();
    L8:
        return new LoadLifecycleCallback(this.h, this.o);
    }

    static /* synthetic */ String a(RewardMgr r0) {
        return r0.h;
    }

    private void a(float r9) {
        if (this.m == true) goto L6;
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
        if (this.n == false) goto L5;
    L7:
        boolean r3 = false;
    L8:
        this.m = r3;
        return;
    L5:
        if (6 != r2) goto L7;
        r3 = true;
        goto L8
    }

    private void a(TPBaseAdapter r3, TPAdInfo r4, int r5) {
        new TPCallbackManager(this.h, r5, r3, r4).startCallbackRequest();
    }

    static /* synthetic */ void a(RewardMgr r0, TPBaseAdapter r1, TPAdInfo r2, int r3) {
        r0.a(r1, r2, r3);
    }

    static /* synthetic */ void a(RewardMgr r0, AdCache r1) {
        r0.b(r1);
    }

    private boolean a() {
        if (this.n == false) goto L5;
        return true;
    L5:
        if (this.m == true) goto L10;
        return false;
    L10:
        return true;
    }

    static /* synthetic */ boolean a(RewardMgr r0, boolean r1) {
        r0.l = r1;
        return r1;
    }

    static /* synthetic */ DownloadListener b(RewardMgr r0) {
        return r0.j;
    }

    private void b(AdCache r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (this.l == true) goto L8;
        this.l = true;
        AdMediationManager r1 = AdMediationManager.getInstance(this.h);
        LogUtil.ownShow("RewardMgr onAdLoaded set loading false");
        LogUtil.ownShow("RewardMgr onAdLoaded set loadSuccessButNotShow true");
        r1.setLoading(false);
        r1.setLoadSuccess(true);
        TPTaskManager.getInstance().runOnMainThread(new c(this, r4));
        return;
    }

    static /* synthetic */ RewardAdListener c(RewardMgr r0) {
        return r0.a;
    }

    static /* synthetic */ boolean d(RewardMgr r0) {
        return r0.a();
    }

    static /* synthetic */ IntervalLock e(RewardMgr r0) {
        return r0.b;
    }

    static /* synthetic */ boolean f(RewardMgr r0) {
        return r0.l;
    }

    static /* synthetic */ LoadFailedListener g(RewardMgr r0) {
        return r0.g;
    }

    static /* synthetic */ LoadAdEveryLayerListener h(RewardMgr r0) {
        return r0.k;
    }

    static /* synthetic */ RewardAdExListener i(RewardMgr r0) {
        return r0.f;
    }

    public void clearCacheAd() {
        int r0 = AdCacheManager.getInstance().getReadyAdNum(this.h);
        AdCacheManager.getInstance().removeEndCache(this.h, r0);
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

    public TPCustomRewardAd getCustomRewardAd() {
        AdMediationManager.getInstance(this.h).setLoadSuccess(false);
        AdCache r0 = AdCacheManager.getInstance().getAdCacheToShow(this.h);
        if (r0 != null) goto L7;
        return null;
    L7:
        return new TPCustomRewardAd(this.h, r0, this.o);
    }

    public Object getRewardAd() {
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
        LoadAdEveryLayerListener r6 = this.k;
        if (r6 == null) goto L7;
        r6.onAdIsLoading(this.h);
    L7:
        LoadLifecycleCallback r7 = r0.getLoadCallback();
        if (r7 == null) goto L10;
        r7.refreshListener(this.o);
    L10:
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.LOAD_LOADING_ADS, this.h);
        return;
    L12:
        r0.setLoading(true);
        LogUtil.ownShow("RewardMgr loadAd setLoading true");
        LogUtil.ownShow("RewardMrg loadAd set hasCallBackToDeveloper false");
        this.l = false;
        AutoLoadManager.getInstance().loadAdStart(this.h);
        r0.loadAd(new LoadLifecycleCallback(this.h, this.o), r5);
    }

    public void loadAd(RewardAdListener r2, int r3, float r4) {
        String r0 = this.h;
        if (r0 != null) goto L5;
    L12:
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.LOAD_FAILED_NULL_UNITID);
        return;
    L5:
        if (r0.length() <= 0) goto L12;
        this.h = this.h.trim();
        if (r2 != null) goto L10;
        r2 = this.p;
    L10:
        this.a = r2;
        a(r3);
        a(r4);
        loadAd(r3);
    }

    public void onDestroy() {
        this.a = null;
        this.k = null;
        LogUtil.ownShow("onDestroy:" + this.h);
    }

    public void reload() {
        AutoLoadManager.getInstance().checkReloadAdExpired(this.h, 7);
    }

    public void safeShowAd(Activity r3, String r4) {
        TPTaskManager.getInstance().runOnMainThread(new b(this, r3, r4));
    }

    public void setAdListener(RewardAdListener r1) {
        this.a = r1;
    }

    public void setAllAdLoadListener(LoadAdEveryLayerListener r1) {
        this.k = r1;
    }

    public void setAutoLoadCallback(boolean r1) {
        this.n = r1;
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

    public void setNetworkExtObj(Object r1) {
        this.e = r1;
    }

    public void setRewardAdExListener(RewardAdExListener r1) {
        this.f = r1;
    }

    public void showAd(Activity r7, String r8) {
        GlobalTradPlus.getInstance().refreshContext(r7);
        GlobalTradPlus.getInstance().getContext();
        AdMediationManager.getInstance(this.h).setLoadSuccess(false);
        LogUtil.ownShow("RewardMgr showAd set loadSuccessButNotShow false");
        if (FrequencyUtils.getInstance().needShowAd(this.h) == true) goto L6;
        LoadLifecycleCallback r9 = new LoadLifecycleCallback(this.h, this.o);
        r9.showAdStart(null, r8);
        r9.showAdEnd(null, r8, "4", "frequency limited");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.h + " frequency limited");
        return;
    L6:
        AdCache r10 = AdCacheManager.getInstance().getAdCacheToShow(this.h);
        LoadLifecycleCallback r1 = a(r10);
        r1.showAdStart(r10, r8);
        if (r10 != null) goto L10;
        r1.showAdEnd(null, r8, "5", "cache is null");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.h + ", No Ad Ready 没有可用广告");
        AutoLoadManager.getInstance().isReadyFailed(this.h, 3);
        return;
    L10:
        TPBaseAdapter r0 = r10.getAdapter();
        if ((r0 instanceof TPRewardAdapter) == true) goto L14;
        r1.showAdEnd(r10, r8, "104", "cache is not reward");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.h + " cache is not reward");
        return;
    L14:
        r0.setCustomShowData(this.i);
        TPRewardAdapter r4 = (TPRewardAdapter) r0;
        Object r5 = this.e;
        if (r5 == null) goto L18;
        r4.setNetworkExtObj(r5);
    L18:
        if (r4.isReady() == true) goto L21;
        r1.showAdEnd(r10, r8, "5");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.h + " not ready");
        AutoLoadManager.getInstance().isReadyFailed(this.h, 3);
        return;
    L21:
        r4.setShowListener(new ShowAdListener(r1, r0, r8));
        r4.setDownloadListener(new DownloadAdListener(r1, r0));
        r4.showAd();
        r1.showAdEnd(r10, r8, "1");
        EcpmUtils.putShowHighPrice(this.h, r0);
        FrequencyUtils.getInstance().addFrequencyShowCount(this.h);
    }
}
