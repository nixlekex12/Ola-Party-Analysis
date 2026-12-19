package com.tradplus.ads.mgr.nativead;

import android.content.Context;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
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
import com.tradplus.ads.common.util.CustomLogUtils;
import com.tradplus.ads.common.util.LogUtil;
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
import com.tradplus.ads.mgr.nativead.views.CountDownView;
import com.tradplus.ads.open.DownloadListener;
import com.tradplus.ads.open.LoadAdEveryLayerListener;
import com.tradplus.ads.open.nativead.NativeSplashAdListener;
import com.tradplus.ads.open.nativead.TPNativeAdRender;
import com.tradplus.ads.open.nativead.TPNativeSplash;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class NativeSplashMgr {
    private NativeSplashAdListener a;
    private HashMap<TPBaseAd, Void> b;
    private FrameLayout c;
    private boolean d;
    private long e;
    private Object f;
    private CountDownView g;
    private String h;
    private Map<String, Object> i;
    private DownloadListener j;
    private LoadAdEveryLayerListener k;
    private boolean l;
    private boolean m;
    private boolean n;
    private LoadAdListener o;
    private Runnable p;

    class a implements Runnable {
        final /* synthetic */ NativeSplashMgr a;

        a(NativeSplashMgr r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AdCache r0 = AdCacheManager.getInstance().getReadyAd(NativeSplashMgr.a(this.a));
            NativeSplashMgr.a(this.a, r0);
        }
    }

    class b implements Runnable {
        final /* synthetic */ NativeSplashMgr a;

        b(NativeSplashMgr r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.showAd();
        }
    }

    class c implements Runnable {
        final /* synthetic */ AdCache a;
        final /* synthetic */ NativeSplashMgr b;

        c(NativeSplashMgr r1, AdCache r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (NativeSplashMgr.c(this.b) == true) goto L5;
            this.b.showAd();
        L5:
            AdCache r0 = this.a;
            if (r0 != null) goto L8;
            TPBaseAdapter r1 = null;
        L9:
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(NativeSplashMgr.a(this.b), r1);
            if (NativeSplashMgr.d(this.b) != null) goto L12;
            return;
        L12:
            if (NativeSplashMgr.e(this.b) == false) goto L16;
            NativeSplashMgr.d(this.b).onAdLoaded(r2);
            return;
        L16:
            return;
        L8:
            r1 = r0.getAdapter();
            goto L9
        }
    }

    class d extends LoadAdListener {
        final /* synthetic */ NativeSplashMgr a;

        class a implements Runnable {
            final /* synthetic */ d a;

            a(d r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (NativeSplashMgr.i(this.a.a) == null) goto L6;
                NativeSplashMgr.i(this.a.a).onAdStartLoad(NativeSplashMgr.a(this.a.a));
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ ConfigResponse.WaterfallBean a;
            final /* synthetic */ String b;
            final /* synthetic */ d c;

            b(d r1, ConfigResponse.WaterfallBean r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r7 = new TPAdInfo(NativeSplashMgr.a(this.c.a), this.a, 0, this.b, false);
                if (NativeSplashMgr.i(this.c.a) == null) goto L6;
                NativeSplashMgr.i(this.c.a).onBiddingStart(r7);
                return;
            }
        }

        class c implements Runnable {
            final /* synthetic */ ConfigResponse.WaterfallBean a;
            final /* synthetic */ long b;
            final /* synthetic */ String c;
            final /* synthetic */ boolean d;
            final /* synthetic */ String e;
            final /* synthetic */ d f;

            c(d r1, ConfigResponse.WaterfallBean r2, long r3, String r5, boolean r6, String r7) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r5;
                this.d = r6;
                this.e = r7;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r7 = new TPAdInfo(NativeSplashMgr.a(this.f.a), this.a, this.b, this.c, this.d);
                if (NativeSplashMgr.i(this.f.a) == null) goto L6;
                NativeSplashMgr.i(this.f.a).onBiddingEnd(r7, new TPAdError(this.e));
                return;
            }
        }

        /* JADX INFO: renamed from: com.tradplus.ads.mgr.nativead.NativeSplashMgr$d$d, reason: collision with other inner class name */
        class RunnableC0653d implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ d b;

            RunnableC0653d(d r1, TPBaseAdapter r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(NativeSplashMgr.a(this.b.a), this.a);
                if (NativeSplashMgr.d(this.b.a) != null) goto L5;
                return;
            L5:
                if (NativeSplashMgr.g(this.b.a) == true) goto L9;
                NativeSplashMgr.d(this.b.a).onShowSkip(r0);
                return;
            }
        }

        class e implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ int b;
            final /* synthetic */ d c;

            e(d r1, TPBaseAdapter r2, int r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(NativeSplashMgr.a(this.c.a), this.a);
                if (NativeSplashMgr.d(this.c.a) != null) goto L5;
                return;
            L5:
                if (NativeSplashMgr.g(this.c.a) == true) goto L9;
                NativeSplashMgr.d(this.c.a).onCountDown(r0, this.b);
                return;
            }
        }

        class f implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ d b;

            f(d r1, TPBaseAdapter r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(NativeSplashMgr.a(this.b.a), this.a);
                if (NativeSplashMgr.d(this.b.a) != null) goto L5;
                return;
            L5:
                if (NativeSplashMgr.g(this.b.a) == true) goto L9;
                NativeSplashMgr.d(this.b.a).onClickSkip(r0);
                return;
            }
        }

        class g implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ long b;
            final /* synthetic */ long c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;
            final /* synthetic */ d f;

            g(d r1, TPAdInfo r2, long r3, long r5, String r7, String r8) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r5;
                this.d = r7;
                this.e = r8;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (NativeSplashMgr.b(this.f.a) == null) goto L6;
                NativeSplashMgr.b(this.f.a).onDownloadStart(this.a, this.b, this.c, this.d, this.e);
                return;
            }
        }

        class h implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ long b;
            final /* synthetic */ long c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;
            final /* synthetic */ int f;
            final /* synthetic */ d g;

            h(d r1, TPAdInfo r2, long r3, long r5, String r7, String r8, int r9) {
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
                if (NativeSplashMgr.b(this.g.a) == null) goto L6;
                NativeSplashMgr.b(this.g.a).onDownloadUpdate(this.a, this.b, this.c, this.d, this.e, this.f);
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
                if (NativeSplashMgr.b(this.f.a) == null) goto L6;
                NativeSplashMgr.b(this.f.a).onDownloadPause(this.a, this.b, this.c, this.d, this.e);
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
                if (NativeSplashMgr.b(this.f.a) == null) goto L6;
                NativeSplashMgr.b(this.f.a).onDownloadFinish(this.a, this.b, this.c, this.d, this.e);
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
                AutoLoadManager.getInstance().loadAdNoConnect(NativeSplashMgr.a(this.b.a), this.a);
                TPAdError r0 = new TPAdError(this.a);
                if (NativeSplashMgr.d(this.b.a) != null) goto L5;
                return;
            L5:
                if (NativeSplashMgr.e(this.b.a) == false) goto L9;
                NativeSplashMgr.d(this.b.a).onAdLoadFailed(r0);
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
                if (NativeSplashMgr.b(this.f.a) == null) goto L6;
                NativeSplashMgr.b(this.f.a).onDownloadFail(this.a, this.b, this.c, this.d, this.e);
                return;
            }
        }

        class m implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ long b;
            final /* synthetic */ long c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;
            final /* synthetic */ d f;

            m(d r1, TPAdInfo r2, long r3, long r5, String r7, String r8) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r5;
                this.d = r7;
                this.e = r8;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (NativeSplashMgr.b(this.f.a) == null) goto L6;
                NativeSplashMgr.b(this.f.a).onInstalled(this.a, this.b, this.c, this.d, this.e);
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
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(NativeSplashMgr.a(this.b.a), this.a);
                if (NativeSplashMgr.d(this.b.a) == null) goto L6;
                NativeSplashMgr.d(this.b.a).onAdClicked(r0);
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
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(NativeSplashMgr.a(this.b.a), this.a);
                if (NativeSplashMgr.d(this.b.a) != null) goto L5;
                return;
            L5:
                if (NativeSplashMgr.g(this.b.a) == true) goto L11;
                NativeSplashMgr.d(this.b.a).onAdClosed(r0);
                if (NativeSplashMgr.h(this.b.a) == null) goto L12;
                NativeSplashMgr.h(this.b.a).setClose(true);
                return;
            L12:
                return;
            }
        }

        class p implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ d b;

            p(d r1, TPAdInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                GlobalImpressionManager.getInstance().onAdImpression(this.a);
                if (NativeSplashMgr.d(this.b.a) == null) goto L6;
                NativeSplashMgr.d(this.b.a).onAdImpression(this.a);
                return;
            }
        }

        class q implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ String b;
            final /* synthetic */ String c;
            final /* synthetic */ d d;

            q(d r1, TPBaseAdapter r2, String r3, String r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(NativeSplashMgr.a(this.d.a), this.a);
                if (NativeSplashMgr.d(this.d.a) == null) goto L6;
                NativeSplashMgr.d(this.d.a).onAdShowFailed(new TPAdError(this.b, this.c), r0);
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
                if (NativeSplashMgr.i(this.b.a) == null) goto L6;
                NativeSplashMgr.i(this.b.a).onAdAllLoaded(this.a);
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
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(NativeSplashMgr.a(this.d.a), this.a);
                if (NativeSplashMgr.i(this.d.a) == null) goto L6;
                NativeSplashMgr.i(this.d.a).oneLayerLoadFailed(new TPAdError(this.b, this.c), r0);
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
                TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(NativeSplashMgr.a(this.b.a), r1);
                if (NativeSplashMgr.i(this.b.a) == null) goto L10;
                NativeSplashMgr.i(this.b.a).oneLayerLoaded(r2);
                return;
            L10:
                return;
            L5:
                r1 = r0.getAdapter();
                goto L6
            }
        }

        class u implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ d b;

            u(d r1, TPBaseAdapter r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(NativeSplashMgr.a(this.b.a), this.a);
                if (NativeSplashMgr.i(this.b.a) == null) goto L6;
                NativeSplashMgr.i(this.b.a).oneLayerLoadStart(r0);
                return;
            }
        }

        d(NativeSplashMgr r1) {
            this.a = r1;
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdAllLoaded(boolean r2, boolean r3) {
            if (NativeSplashMgr.i(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new r(this, r2));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdClicked(TPBaseAdapter r3) {
            if (NativeSplashMgr.d(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new n(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdClosed(TPBaseAdapter r3) {
            if (NativeSplashMgr.d(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new o(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdLoadFailed(String r3) {
            if (NativeSplashMgr.f(this.a) == true) goto L6;
            NativeSplashMgr.a(this.a, true);
            AdMediationManager r0 = AdMediationManager.getInstance(NativeSplashMgr.a(this.a));
            r0.setLoading(false);
            r0.setAllLoadFail();
            TPTaskManager.getInstance().runOnMainThread(new k(this, r3));
            return;
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdLoaded(AdCache r2) {
            NativeSplashMgr.a(this.a, r2);
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdShow(TPBaseAdapter r4) {
            TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(NativeSplashMgr.a(this.a), r4);
            NativeSplashMgr.a(this.a, r4, r0, 1);
            TPTaskManager.getInstance().runOnMainThread(new p(this, r0));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdStartLoad() {
            if (NativeSplashMgr.i(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new a(this));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdVideoError(String r3, TPBaseAdapter r4, String r5) {
            if (NativeSplashMgr.d(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new q(this, r4, r3, r5));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onBiddingEnd(ConfigResponse.WaterfallBean r12, long r13, boolean r15, String r16, String r17) {
            if (NativeSplashMgr.i(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new c(this, r12, r13, r17, r15, r16));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onBiddingStart(ConfigResponse.WaterfallBean r3, String r4) {
            if (NativeSplashMgr.i(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new b(this, r3, r4));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onClickSkip(TPBaseAdapter r3) {
            if (NativeSplashMgr.d(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new f(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onCountDown(TPBaseAdapter r3, int r4) {
            if (NativeSplashMgr.d(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new e(this, r3, r4));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onDownloadFail(TPBaseAdapter r13, long r14, long r16, String r18, String r19) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(NativeSplashMgr.a(this.a), r13);
            if (NativeSplashMgr.b(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new l(this, r2, r14, r16, r18, r19));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onDownloadFinish(TPBaseAdapter r13, long r14, long r16, String r18, String r19) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(NativeSplashMgr.a(this.a), r13);
            if (NativeSplashMgr.b(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new j(this, r2, r14, r16, r18, r19));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onDownloadPause(TPBaseAdapter r13, long r14, long r16, String r18, String r19) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(NativeSplashMgr.a(this.a), r13);
            if (NativeSplashMgr.b(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new i(this, r2, r14, r16, r18, r19));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onDownloadStart(TPBaseAdapter r13, long r14, long r16, String r18, String r19) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(NativeSplashMgr.a(this.a), r13);
            if (NativeSplashMgr.b(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new g(this, r2, r14, r16, r18, r19));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onDownloadUpdate(TPBaseAdapter r14, long r15, long r17, String r19, String r20, int r21) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(NativeSplashMgr.a(this.a), r14);
            if (NativeSplashMgr.b(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new h(this, r2, r15, r17, r19, r20, r21));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onInstalled(TPBaseAdapter r13, long r14, long r16, String r18, String r19) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(NativeSplashMgr.a(this.a), r13);
            if (NativeSplashMgr.b(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new m(this, r2, r14, r16, r18, r19));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onShowSkip(TPBaseAdapter r3) {
            if (NativeSplashMgr.d(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new RunnableC0653d(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void oneLayerLoadFailed(String r3, TPBaseAdapter r4, String r5) {
            if (NativeSplashMgr.i(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new s(this, r4, r3, r5));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void oneLayerLoadStart(TPBaseAdapter r3) {
            if (NativeSplashMgr.i(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new u(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void oneLayerLoaded(AdCache r3) {
            if (NativeSplashMgr.i(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new t(this, r3));
        }
    }

    class e implements Runnable {
        final /* synthetic */ NativeSplashMgr a;

        e(NativeSplashMgr r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            NativeSplashMgr.a(this.a, 11);
        }
    }

    public NativeSplashMgr(Context r3, String r4, FrameLayout r5) {
        this.b = new HashMap();
        this.d = false;
        this.f = null;
        this.l = false;
        this.n = false;
        this.o = new d(this);
        this.p = new e(this);
        GlobalTradPlus.getInstance().refreshContext(r3);
        this.h = r4;
        this.c = r5;
        this.e = System.currentTimeMillis();
    }

    private LoadLifecycleCallback a(AdCache r3) {
        if (r3 == null) goto L8;
        if (r3.getCallback() == null) goto L8;
        r3.getCallback().refreshListener(this.o);
        return r3.getCallback();
    L8:
        return new LoadLifecycleCallback(this.h, this.o);
    }

    static /* synthetic */ String a(NativeSplashMgr r0) {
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

    static /* synthetic */ void a(NativeSplashMgr r0, int r1) {
        r0.b(r1);
    }

    static /* synthetic */ void a(NativeSplashMgr r0, TPBaseAdapter r1, TPAdInfo r2, int r3) {
        r0.a(r1, r2, r3);
    }

    static /* synthetic */ void a(NativeSplashMgr r0, AdCache r1) {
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

    static /* synthetic */ boolean a(NativeSplashMgr r0, boolean r1) {
        r0.l = r1;
        return r1;
    }

    static /* synthetic */ DownloadListener b(NativeSplashMgr r0) {
        return r0.j;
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
        r7.refreshListener(this.o);
    L10:
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.LOAD_LOADING_ADS, this.h);
        return;
    L12:
        r0.setLoading(true);
        this.l = false;
        AutoLoadManager.getInstance().loadAdStart(this.h);
        r0.loadAd(new LoadLifecycleCallback(this.h, this.o), r5);
    }

    private void b(AdCache r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.l == true) goto L8;
        this.l = true;
        AdMediationManager.getInstance(this.h).setLoading(false);
        TPTaskManager.getInstance().runOnMainThread(new c(this, r3));
        return;
    }

    private boolean b() {
        CountDownView r0 = this.g;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.isClose();
    }

    static /* synthetic */ boolean c(NativeSplashMgr r0) {
        return r0.d;
    }

    static /* synthetic */ NativeSplashAdListener d(NativeSplashMgr r0) {
        return r0.a;
    }

    static /* synthetic */ boolean e(NativeSplashMgr r0) {
        return r0.a();
    }

    static /* synthetic */ boolean f(NativeSplashMgr r0) {
        return r0.l;
    }

    static /* synthetic */ boolean g(NativeSplashMgr r0) {
        return r0.b();
    }

    static /* synthetic */ CountDownView h(NativeSplashMgr r0) {
        return r0.g;
    }

    static /* synthetic */ LoadAdEveryLayerListener i(NativeSplashMgr r0) {
        return r0.k;
    }

    public boolean entryAdScenario(String r5) {
        AdCache r0 = AdCacheManager.getInstance().getReadyAd(this.h);
        a(r0).entryScenario(r5, r0, this.e);
        AutoLoadManager.getInstance().checkReloadAdExpired(this.h, 9);
        if (r0 != null) goto L6;
        return false;
    L6:
        return true;
    }

    public TPBaseAd getNativeSplashAd() {
        AdCache r0 = AdCacheManager.getInstance().getAdCacheToShow(this.h);
        if (r0 != null) goto L5;
        return null;
    L5:
        LoadLifecycleCallback r2 = a(r0);
        TPBaseAd r3 = r0.getAdObj();
        TPBaseAdapter r1 = r0.getAdapter();
        if ((r1 instanceof TPNativeAdapter) == true) goto L8;
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.h + " cache is not native");
    L8:
        if (r3 == null) goto L10;
        r3.setAdShown();
        r3.setAdShowListener(new ShowAdListener(r2, r1, null));
        r1.setDownloadListener(new DownloadAdListener(r2, r1));
    L10:
        return r3;
    }

    public boolean isReady() {
        if (AdCacheManager.getInstance().getIncludeBottomReadyNum(this.h) <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    public void loadAd(boolean r2, NativeSplashAdListener r3, int r4, float r5) {
        this.c.removeAllViews();
        String r0 = this.h;
        if (r0 != null) goto L5;
    L12:
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.LOAD_FAILED_NULL_UNITID);
        return;
    L5:
        if (r0.length() <= 0) goto L12;
        this.h = this.h.trim();
        if (r3 != null) goto L10;
        r3 = new NativeSplashAdListener();
    L10:
        this.a = r3;
        this.d = r2;
        a(r4);
        a(r5);
        b(r4);
    }

    public void onDestroy() {
        Iterator<TPBaseAd> r0 = this.b.keySet().iterator();     // Catch: Exception -> L12
    L4:
        if (r0.hasNext() == false) goto L9;
        TPBaseAd r1 = r0.next();     // Catch: Exception -> L12
        if (r1 == null) goto L4;
        r1.clean();     // Catch: Exception -> L12
        r0.remove();     // Catch: Exception -> L12
        goto L4
    L9:
        this.a = null;     // Catch: Exception -> L12
        this.k = null;     // Catch: Exception -> L12
    L10:
        stopRefreshAd();
        LogUtil.ownShow("onDestroy:" + this.h);
    }

    public void onPause() {
        Iterator<TPBaseAd> r0 = this.b.keySet().iterator();     // Catch: Exception -> L11
    L4:
        if (r0.hasNext() == false) goto L20;
        TPBaseAd r1 = r0.next();     // Catch: Exception -> L11
        if (r1 == null) goto L4;
        r1.onPause();     // Catch: Exception -> L11
    L20:
        return;
    }

    public void onResume() {
        Iterator<TPBaseAd> r0 = this.b.keySet().iterator();     // Catch: Exception -> L11
    L4:
        if (r0.hasNext() == false) goto L20;
        TPBaseAd r1 = r0.next();     // Catch: Exception -> L11
        if (r1 == null) goto L4;
        r1.onResume();     // Catch: Exception -> L11
    L20:
        return;
    }

    public void reload() {
        AutoLoadManager.getInstance().checkReloadAdExpired(this.h, 7);
    }

    public void safeShowAd() {
        TPTaskManager.getInstance().runOnMainThread(new b(this));
    }

    public void setAdListener(NativeSplashAdListener r1) {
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

    public void setNetworkExtObj(Object r1) {
        this.f = r1;
    }

    public void showAd() {
        if (this.a != null) goto L5;
        this.a = new NativeSplashAdListener();
    L5:
        Context r0 = GlobalTradPlus.getInstance().getActivity();
        if (r0 != null) goto L9;
        r0 = GlobalTradPlus.getInstance().getContext();
    L9:
        if (FrequencyUtils.getInstance().needShowAd(this.h) == true) goto L12;
        LoadLifecycleCallback r1 = new LoadLifecycleCallback(this.h, this.o);
        r1.showAdStart(null, null);
        r1.showAdEnd(null, null, "4");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.h + " frequency limited");
        return;
    L12:
        LayoutInflater r2 = (LayoutInflater) r0.getSystemService("layout_inflater");
        TPNativeAdRender r3 = ((TPNativeSplash) this.c).getNativeAdRender();
        if (r3 == null) goto L59;
    L19:
        AdCache r4 = AdCacheManager.getInstance().getAdCacheToShow(this.h);
        LoadLifecycleCallback r5 = a(r4);
        r5.showAdStart(r4, null);
        if (r4 != null) goto L23;
        r5.showAdEnd(null, null, "5", "cache is null");
        this.c.removeAllViews();
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.h + ", No Ad Ready 没有可用广告");
        return;
    L23:
        TPBaseAdapter r6 = r4.getAdapter();
        if ((r6 instanceof TPNativeAdapter) == true) goto L27;
        r5.showAdEnd(r4, null, "104", "cache is not native");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.h + " cache is not native");
        return;
    L27:
        r6.setCustomShowData(this.i);
        TPBaseAd r7 = r4.getAdObj();
        r7.setAdShowListener(new ShowAdListener(r5, r6, null));
        r7.beforeRender(this.c);
        Object r8 = this.f;
        if (r8 == null) goto L61;
        r7.setNetworkExtObj(r8);
    L61:
    L41:
        e = move-exception;
        e.printStackTrace();
    L43:
        View r9 = null;
    L44:
        if (r9 != null) goto L47;
        r5.showAdEnd(r4, null, "102", "layout view is null");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.h + " layout view is null");
        return;
    L47:
        this.c.removeAllViews();
        ViewGroup r10 = r7.getCustomAdContainer();
        if (r9.getParent() == null) goto L50;
        ((ViewGroup) r9.getParent()).removeView(r9);
    L50:
        FrameLayout.LayoutParams r11 = new FrameLayout.LayoutParams(-1, -1);
        r11.gravity = 17;
        if (r10 != null) goto L53;
        this.c.addView(r9, r11);
    L57:
        r7.registerClickAfterRender(this.c, r3.getClickViews());
        r5.showAdEnd(r4, null, "1");
        EcpmUtils.putShowHighPrice(this.h, r6);
        FrequencyUtils.getInstance().addFrequencyShowCount(this.h);
        r7.setAdShown();
        this.b.put(r7, null);
        return;
    L53:
        if (r10.getParent() == null) goto L55;
        ((ViewGroup) r10.getParent()).removeView(r10);
    L55:
        r10.addView(r9);
        this.c.addView(r10, r11);
        goto L57
    L31:
        if (r7.getNativeAdType() != 0) goto L35;
        CountDownView r12 = new CountDownView(r0, 0);     // Catch: Exception -> L41
        View r13 = r3.renderAdView(r7.getTPNativeView());     // Catch: Exception -> L41
        a(r7, r13, r3);     // Catch: Exception -> L41
        String r14 = this.h;     // Catch: Exception -> L41
    L33:
        r9 = r12.setRenderAdView(r13, r14, r4, r5);     // Catch: Exception -> L41
        goto L44
    L35:
        if (r7.getNativeAdType() != 1) goto L38;
        r12 = new CountDownView(r0, 1);     // Catch: Exception -> L41
        this.g = r12;     // Catch: Exception -> L41
        r13 = r7.getRenderView();     // Catch: Exception -> L41
        r14 = this.h;     // Catch: Exception -> L41
        goto L33
    L38:
        if (r7.getNativeAdType() != 2) goto L43;
        r9 = r7.getMediaViews().get(0);     // Catch: Exception -> L41
        goto L44
    L59:
        r3 = new TPNativeAdRenderImpl(r0, (ViewGroup) r2.inflate(ResourceUtils.getLayoutIdByName(r0, "tp_native_splash_ad"), null));     // Catch: Exception -> L16
    L16:
        e = move-exception;
        e.printStackTrace();
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.h + " layout inflate exception");
    }

    public void stopRefreshAd() {
        TPTaskManager.getInstance().getRefreshThreadHandler().removeCallbacks(this.p);
    }
}
