package com.tradplus.ads.mgr.nativead;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.text.TextUtils;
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
import com.tradplus.ads.open.DownloadListener;
import com.tradplus.ads.open.LoadAdEveryLayerListener;
import com.tradplus.ads.open.banner.BannerAdListener;
import com.tradplus.ads.open.nativead.TPNativeAdRender;
import com.tradplus.ads.open.nativead.TPNativeBanner;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class NativeBannerMgr {
    private BannerAdListener a;
    private boolean b;
    private WeakHashMap<TPBaseAd, Void> c;
    private FrameLayout d;
    private boolean e;
    private long f;
    private Object g;
    private boolean h;
    private boolean i;
    private Runnable j;
    private String k;
    private Map<String, Object> l;
    private DownloadListener m;
    private LoadAdEveryLayerListener n;
    private String o;
    private boolean p;
    private boolean q;
    private LoadAdListener r;

    class a implements Runnable {
        final /* synthetic */ NativeBannerMgr a;

        a(NativeBannerMgr r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AdCache r0 = AdCacheManager.getInstance().getReadyAd(NativeBannerMgr.a(this.a));
            NativeBannerMgr.a(this.a, r0);
        }
    }

    class b implements Runnable {
        final /* synthetic */ NativeBannerMgr a;

        b(NativeBannerMgr r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.showAd();
        }
    }

    class c implements Runnable {
        final /* synthetic */ NativeBannerMgr a;

        class a implements Runnable {
            final /* synthetic */ c a;

            a(c r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.a.adapterRelease();
            }
        }

        c(NativeBannerMgr r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean r0 = NativeBannerMgr.e(this.a);
            LogUtil.ownShow("NativeBannerMgr  isVisible = " + r0);
            if (r0 == false) goto L5;
        L8:
            TPTaskManager.getInstance().runOnMainThread(new a(this));
            this.a.loadAd(11);
        L9:
            this.a.startRefreshAd();
            return;
        L5:
            if (NativeBannerMgr.f(this.a) == false) goto L8;
            NativeBannerMgr.b(this.a, true);
            goto L9
        }
    }

    class d implements Runnable {
        final /* synthetic */ AdCache a;
        final /* synthetic */ NativeBannerMgr b;

        d(NativeBannerMgr r1, AdCache r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (NativeBannerMgr.g(this.b) == true) goto L5;
            this.b.showAd();
        L5:
            AdCache r0 = this.a;
            if (r0 != null) goto L8;
            TPBaseAdapter r1 = null;
        L9:
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(NativeBannerMgr.a(this.b), r1);
            if (NativeBannerMgr.h(this.b) != null) goto L12;
            return;
        L12:
            if (NativeBannerMgr.i(this.b) == false) goto L16;
            NativeBannerMgr.h(this.b).onAdLoaded(r2);
            return;
        L16:
            return;
        L8:
            r1 = r0.getAdapter();
            goto L9
        }
    }

    class e extends LoadAdListener {
        final /* synthetic */ NativeBannerMgr a;

        class a implements Runnable {
            final /* synthetic */ e a;

            a(e r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (NativeBannerMgr.c(this.a.a) == null) goto L6;
                NativeBannerMgr.c(this.a.a).onAdStartLoad(NativeBannerMgr.a(this.a.a));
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
                TPAdInfo r7 = new TPAdInfo(NativeBannerMgr.a(this.c.a), this.a, 0, this.b, false);
                if (NativeBannerMgr.c(this.c.a) == null) goto L6;
                NativeBannerMgr.c(this.c.a).onBiddingStart(r7);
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
                TPAdInfo r7 = new TPAdInfo(NativeBannerMgr.a(this.f.a), this.a, this.b, this.c, this.d);
                if (NativeBannerMgr.c(this.f.a) == null) goto L6;
                NativeBannerMgr.c(this.f.a).onBiddingEnd(r7, new TPAdError(this.e));
                return;
            }
        }

        class d implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ long b;
            final /* synthetic */ long c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;
            final /* synthetic */ e f;

            d(e r1, TPAdInfo r2, long r3, long r5, String r7, String r8) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r5;
                this.d = r7;
                this.e = r8;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (NativeBannerMgr.d(this.f.a) == null) goto L6;
                NativeBannerMgr.d(this.f.a).onDownloadStart(this.a, this.b, this.c, this.d, this.e);
                return;
            }
        }

        /* JADX INFO: renamed from: com.tradplus.ads.mgr.nativead.NativeBannerMgr$e$e, reason: collision with other inner class name */
        class RunnableC0651e implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ long b;
            final /* synthetic */ long c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;
            final /* synthetic */ int f;
            final /* synthetic */ e g;

            RunnableC0651e(e r1, TPAdInfo r2, long r3, long r5, String r7, String r8, int r9) {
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
                if (NativeBannerMgr.d(this.g.a) == null) goto L6;
                NativeBannerMgr.d(this.g.a).onDownloadUpdate(this.a, this.b, this.c, this.d, this.e, this.f);
                return;
            }
        }

        class f implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ long b;
            final /* synthetic */ long c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;
            final /* synthetic */ e f;

            f(e r1, TPAdInfo r2, long r3, long r5, String r7, String r8) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r5;
                this.d = r7;
                this.e = r8;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (NativeBannerMgr.d(this.f.a) == null) goto L6;
                NativeBannerMgr.d(this.f.a).onDownloadPause(this.a, this.b, this.c, this.d, this.e);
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
                if (NativeBannerMgr.d(this.f.a) == null) goto L6;
                NativeBannerMgr.d(this.f.a).onDownloadFinish(this.a, this.b, this.c, this.d, this.e);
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
                if (NativeBannerMgr.d(this.f.a) == null) goto L6;
                NativeBannerMgr.d(this.f.a).onDownloadFail(this.a, this.b, this.c, this.d, this.e);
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
                if (NativeBannerMgr.d(this.f.a) == null) goto L6;
                NativeBannerMgr.d(this.f.a).onInstalled(this.a, this.b, this.c, this.d, this.e);
                return;
            }
        }

        class j implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ e b;

            j(e r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                NativeBannerMgr.a(this.b.a, false);
                NativeBannerMgr.k(this.b.a);
                TPAdError r0 = new TPAdError(this.a);
                if (NativeBannerMgr.h(this.b.a) != null) goto L5;
                return;
            L5:
                if (NativeBannerMgr.i(this.b.a) == false) goto L9;
                NativeBannerMgr.h(this.b.a).onAdLoadFailed(r0);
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
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(NativeBannerMgr.a(this.b.a), this.a);
                if (NativeBannerMgr.h(this.b.a) == null) goto L6;
                NativeBannerMgr.h(this.b.a).onAdClicked(r0);
            L6:
                if (NativeBannerMgr.b(this.b.a) == false) goto L8;
                this.b.a.stopRefreshAd();
                this.b.a.loadAd(11);
                NativeBannerMgr.k(this.b.a);
                return;
            L8:
                CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.CLOSE_BANNER_CLICK_REFRESH, "adUnitID：" + NativeBannerMgr.a(this.b.a));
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
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(NativeBannerMgr.a(this.b.a), this.a);
                if (NativeBannerMgr.h(this.b.a) == null) goto L6;
                NativeBannerMgr.h(this.b.a).onAdClosed(r0);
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
                if (NativeBannerMgr.h(this.b.a) == null) goto L6;
                NativeBannerMgr.h(this.b.a).onAdImpression(this.a);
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
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(NativeBannerMgr.a(this.d.a), this.a);
                if (NativeBannerMgr.h(this.d.a) == null) goto L6;
                NativeBannerMgr.h(this.d.a).onAdShowFailed(new TPAdError(this.b, this.c), r0);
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
                if (NativeBannerMgr.c(this.b.a) == null) goto L6;
                NativeBannerMgr.c(this.b.a).onAdAllLoaded(this.a);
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
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(NativeBannerMgr.a(this.d.a), this.a);
                if (NativeBannerMgr.c(this.d.a) == null) goto L6;
                NativeBannerMgr.c(this.d.a).oneLayerLoadFailed(new TPAdError(this.b, this.c), r0);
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
                TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(NativeBannerMgr.a(this.b.a), r1);
                if (NativeBannerMgr.c(this.b.a) == null) goto L10;
                NativeBannerMgr.c(this.b.a).oneLayerLoaded(r2);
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
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(NativeBannerMgr.a(this.b.a), this.a);
                if (NativeBannerMgr.c(this.b.a) == null) goto L6;
                NativeBannerMgr.c(this.b.a).oneLayerLoadStart(r0);
                return;
            }
        }

        e(NativeBannerMgr r1) {
            this.a = r1;
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdAllLoaded(boolean r2, boolean r3) {
            if (NativeBannerMgr.c(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new o(this, r2));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdClicked(TPBaseAdapter r3) {
            if (NativeBannerMgr.h(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new k(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdClosed(TPBaseAdapter r3) {
            if (NativeBannerMgr.h(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new l(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdLoadFailed(String r3) {
            if (NativeBannerMgr.j(this.a) == true) goto L6;
            NativeBannerMgr.c(this.a, true);
            AdMediationManager r0 = AdMediationManager.getInstance(NativeBannerMgr.a(this.a));
            r0.setLoading(false);
            r0.setAllLoadFail();
            TPTaskManager.getInstance().runOnMainThread(new j(this, r3));
            return;
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdLoaded(AdCache r2) {
            NativeBannerMgr.a(this.a, r2);
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdShow(TPBaseAdapter r4) {
            TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(NativeBannerMgr.a(this.a), r4);
            NativeBannerMgr.a(this.a, r4, r0, 1);
            TPTaskManager.getInstance().runOnMainThread(new m(this, r0));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdStartLoad() {
            if (NativeBannerMgr.c(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new a(this));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdVideoError(String r3, TPBaseAdapter r4, String r5) {
            if (NativeBannerMgr.h(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new n(this, r4, r3, r5));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onBiddingEnd(ConfigResponse.WaterfallBean r12, long r13, boolean r15, String r16, String r17) {
            if (NativeBannerMgr.c(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new c(this, r12, r13, r17, r15, r16));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onBiddingStart(ConfigResponse.WaterfallBean r3, String r4) {
            if (NativeBannerMgr.c(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new b(this, r3, r4));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onDownloadFail(TPBaseAdapter r13, long r14, long r16, String r18, String r19) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(NativeBannerMgr.a(this.a), r13);
            if (NativeBannerMgr.d(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new h(this, r2, r14, r16, r18, r19));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onDownloadFinish(TPBaseAdapter r13, long r14, long r16, String r18, String r19) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(NativeBannerMgr.a(this.a), r13);
            if (NativeBannerMgr.d(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new g(this, r2, r14, r16, r18, r19));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onDownloadPause(TPBaseAdapter r13, long r14, long r16, String r18, String r19) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(NativeBannerMgr.a(this.a), r13);
            if (NativeBannerMgr.d(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new f(this, r2, r14, r16, r18, r19));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onDownloadStart(TPBaseAdapter r13, long r14, long r16, String r18, String r19) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(NativeBannerMgr.a(this.a), r13);
            if (NativeBannerMgr.d(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new d(this, r2, r14, r16, r18, r19));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onDownloadUpdate(TPBaseAdapter r14, long r15, long r17, String r19, String r20, int r21) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(NativeBannerMgr.a(this.a), r14);
            if (NativeBannerMgr.d(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new RunnableC0651e(this, r2, r15, r17, r19, r20, r21));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onInstalled(TPBaseAdapter r13, long r14, long r16, String r18, String r19) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(NativeBannerMgr.a(this.a), r13);
            if (NativeBannerMgr.d(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new i(this, r2, r14, r16, r18, r19));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void oneLayerLoadFailed(String r3, TPBaseAdapter r4, String r5) {
            if (NativeBannerMgr.c(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new p(this, r4, r3, r5));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void oneLayerLoadStart(TPBaseAdapter r3) {
            if (NativeBannerMgr.c(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new r(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void oneLayerLoaded(AdCache r3) {
            if (NativeBannerMgr.c(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new q(this, r3));
        }
    }

    public NativeBannerMgr(Context r3, String r4, FrameLayout r5) {
        this.b = false;
        this.c = new WeakHashMap();
        this.e = false;
        this.g = null;
        this.h = false;
        this.i = false;
        this.j = null;
        this.q = false;
        this.r = new e(this);
        GlobalTradPlus.getInstance().refreshContext(r3);
        this.k = r4;
        this.d = r5;
        this.f = System.currentTimeMillis();
    }

    private LoadLifecycleCallback a(AdCache r3) {
        if (r3 == null) goto L8;
        if (r3.getCallback() == null) goto L8;
        r3.getCallback().refreshListener(this.r);
        return r3.getCallback();
    L8:
        return new LoadLifecycleCallback(this.k, this.r);
    }

    static /* synthetic */ String a(NativeBannerMgr r0) {
        return r0.k;
    }

    private void a(float r9) {
        if (this.p == true) goto L6;
        return;
    L6:
        if (r9 <= 0.1f) goto L8;
        r9 = r9 - 0.1f;
    L8:
        long r3 = new Float(r9 * 1000.0f).longValue();
        if (r3 > 0) goto L16;
        ConfigResponse r1 = ConfigLoadManager.getInstance().getMemoryConfigResponse(this.k);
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
        if (this.q == false) goto L5;
    L7:
        boolean r3 = false;
    L8:
        this.p = r3;
        return;
    L5:
        if (6 != r2) goto L7;
        r3 = true;
        goto L8
    }

    private void a(TPBaseAdapter r3, TPAdInfo r4, int r5) {
        new TPCallbackManager(this.k, r5, r3, r4).startCallbackRequest();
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

    static /* synthetic */ void a(NativeBannerMgr r0, TPBaseAdapter r1, TPAdInfo r2, int r3) {
        r0.a(r1, r2, r3);
    }

    static /* synthetic */ void a(NativeBannerMgr r0, AdCache r1) {
        r0.b(r1);
    }

    private boolean a() {
        if (this.q == false) goto L5;
        return true;
    L5:
        if (this.p == true) goto L10;
        return false;
    L10:
        return true;
    }

    static /* synthetic */ boolean a(NativeBannerMgr r0, boolean r1) {
        r0.i = r1;
        return r1;
    }

    private void b() {
        if (this.j == null) goto L5;
        return;
    L5:
        this.j = new c(this);
        startRefreshAd();
    }

    private void b(AdCache r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.b == true) goto L8;
        this.b = true;
        AdMediationManager.getInstance(this.k).setLoading(false);
        TPTaskManager.getInstance().runOnMainThread(new d(this, r3));
        return;
    }

    static /* synthetic */ boolean b(NativeBannerMgr r0) {
        return r0.d();
    }

    static /* synthetic */ boolean b(NativeBannerMgr r0, boolean r1) {
        r0.h = r1;
        return r1;
    }

    static /* synthetic */ LoadAdEveryLayerListener c(NativeBannerMgr r0) {
        return r0.n;
    }

    private boolean c() {
        Activity r0 = GlobalTradPlus.getInstance().getActivity();
        if (r0 == null) goto L5;
        boolean r1 = Views.getLocalVisibleRect(r0, this.d);
    L6:
        if (r1 == false) goto L8;
        r1 = this.d.getLocalVisibleRect(new Rect());
    L8:
        if (r1 == true) goto L10;
        return r1;
    L10:
        return this.d.isShown();
    L5:
        r1 = false;
        goto L6
    }

    static /* synthetic */ boolean c(NativeBannerMgr r0, boolean r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ DownloadListener d(NativeBannerMgr r0) {
        return r0.m;
    }

    private boolean d() {
    L8:
        th = move-exception;
        th.printStackTrace();
        return true;
    L3:
        if (TestDeviceUtil.getInstance().isNeedTestDevice() == false) goto L14;
        if (this.e == false) goto L15;
        return false;
    L15:
        return true;
    L14:
        return true;
    }

    static /* synthetic */ boolean e(NativeBannerMgr r0) {
        return r0.c();
    }

    static /* synthetic */ boolean f(NativeBannerMgr r0) {
        return r0.i;
    }

    static /* synthetic */ boolean g(NativeBannerMgr r0) {
        return r0.e;
    }

    static /* synthetic */ BannerAdListener h(NativeBannerMgr r0) {
        return r0.a;
    }

    static /* synthetic */ boolean i(NativeBannerMgr r0) {
        return r0.a();
    }

    static /* synthetic */ boolean j(NativeBannerMgr r0) {
        return r0.b;
    }

    static /* synthetic */ void k(NativeBannerMgr r0) {
        r0.b();
    }

    public void adapterRelease() {
        Iterator<TPBaseAd> r0 = this.c.keySet().iterator();     // Catch: Exception -> L11
    L4:
        if (r0.hasNext() == false) goto L20;
        TPBaseAd r1 = r0.next();     // Catch: Exception -> L11
        if (r1 == null) goto L4;
        r1.clean();     // Catch: Exception -> L11
        r0.remove();     // Catch: Exception -> L11
    L20:
        return;
    }

    public void bannerVisibleChange() {
        if (c() == true) goto L5;
        return;
    L5:
        if (this.h == false) goto L9;
        this.h = false;
        loadAd(11);
        return;
    }

    public boolean entryAdScenario(String r5) {
        AdCache r0 = AdCacheManager.getInstance().getReadyAd(this.k);
        a(r0).entryScenario(r5, r0, this.f);
        if (r0 != null) goto L6;
        return false;
    L6:
        return true;
    }

    public TPBaseAd getBannerAd() {
        AdCache r0 = AdCacheManager.getInstance().getAdCacheToShow(this.k);
        if (r0 != null) goto L6;
        return null;
    L6:
        LoadLifecycleCallback r1 = a(r0);
        TPBaseAd r2 = r0.getAdObj();
        TPBaseAdapter r3 = r0.getAdapter();
        if ((r3 instanceof TPNativeAdapter) == true) goto L9;
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.k + " cache is not native");
    L9:
        if (r2 == null) goto L11;
        r2.setAdShown();
        r2.setAdShowListener(new ShowAdListener(r1, r3, this.o));
        r3.setDownloadListener(new DownloadAdListener(r1, r3));
    L11:
        return r2;
    }

    public boolean isOpenAutoRefresh() {
        ConfigResponse r0 = ConfigLoadManager.getInstance().getLocalConfigResponse(this.k);
        if (r0 != null) goto L6;
        return false;
    L6:
        if ((r0.getRefreshTime() * 1000) > 0) goto L8;
        return false;
    L8:
        return true;
    }

    public boolean isReady() {
        if (AdCacheManager.getInstance().getIncludeBottomReadyNum(this.k) <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    public void loadAd(int r5) {
        a(r5);
        AdMediationManager r0 = AdMediationManager.getInstance(this.k);
        if (r0.checkIsLoading() == false) goto L12;
        LoadAdEveryLayerListener r6 = this.n;
        if (r6 == null) goto L7;
        r6.onAdIsLoading(this.k);
    L7:
        LoadLifecycleCallback r7 = r0.getLoadCallback();
        if (r7 == null) goto L10;
        r7.refreshListener(this.r);
    L10:
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.LOAD_LOADING_ADS, this.k);
        return;
    L12:
        r0.setLoading(true);
        this.b = false;
        r0.loadAd(new LoadLifecycleCallback(this.k, this.r), r5);
    }

    public void loadAd(boolean r2, String r3, BannerAdListener r4, int r5, float r6) {
        if (TextUtils.isEmpty(r3) == true) goto L5;
        this.o = r3;
    L5:
        String r7 = this.k;
        if (r7 != null) goto L8;
    L15:
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.LOAD_FAILED_NULL_UNITID);
        return;
    L8:
        if (r7.length() <= 0) goto L15;
        this.k = this.k.trim();
        if (r4 != null) goto L13;
        r4 = new BannerAdListener();
    L13:
        this.a = r4;
        this.e = r2;
        a(r5);
        a(r6);
        loadAd(r5);
    }

    public void onDestroy() {
        adapterRelease();
        this.a = null;
        this.n = null;
        stopRefreshAd();
        LogUtil.ownShow("onDestroy:" + this.k);
    }

    public void safeShowAd(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L5;
        this.o = r2;
    L5:
        TPTaskManager.getInstance().runOnMainThread(new b(this));
    }

    public void setAdListener(BannerAdListener r1) {
        this.a = r1;
    }

    public void setAllAdLoadListener(LoadAdEveryLayerListener r1) {
        this.n = r1;
    }

    public void setAutoLoadCallback(boolean r1) {
        this.q = r1;
    }

    public void setCustomParams(Map<String, Object> r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.size() <= 0) goto L8;
        GlobalTradPlus.getInstance().setUserLoadParam(this.k, r3);
        return;
    }

    public void setCustomShowData(Map<String, Object> r1) {
        this.l = r1;
    }

    public void setDownloadListener(DownloadListener r1) {
        this.m = r1;
    }

    public void setNetworkExtObj(Object r1) {
        this.g = r1;
    }

    public void showAd() {
        if (this.a != null) goto L5;
        this.a = new BannerAdListener();
    L5:
        Context r0 = GlobalTradPlus.getInstance().getActivity();
        if (r0 != null) goto L8;
        r0 = GlobalTradPlus.getInstance().getContext();
    L8:
        LoadLifecycleCallback r1 = new LoadLifecycleCallback(this.k, this.r);
        if (FrequencyUtils.getInstance().needShowAd(this.k) == true) goto L12;
        r1.showAdStart(null, this.o);
        r1.showAdEnd(null, this.o, "4", "frequency limited");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.k + " frequency limited");
        return;
    L12:
        LayoutInflater r2 = (LayoutInflater) r0.getSystemService("layout_inflater");
        TPNativeAdRender r4 = ((TPNativeBanner) this.d).getNativeAdRender();
        if (r4 == null) goto L69;
    L19:
        AdCache r3 = AdCacheManager.getInstance().getAdCacheToShow(this.k);
        LoadLifecycleCallback r5 = a(r3);
        r5.showAdStart(r3, this.o);
        if (r3 != null) goto L23;
        r5.showAdEnd(null, this.o, "5", "cache is null");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.k + ", No Ad Ready 没有可用广告");
        return;
    L23:
        TPBaseAd r6 = r3.getAdObj();
        TPBaseAdapter r7 = r3.getAdapter();
        if ((r7 instanceof TPNativeAdapter) == true) goto L27;
        r5.showAdEnd(null, this.o, "104", "cache is not nativebanner");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.k + " cache is not nativebanner");
        return;
    L27:
        r7.setCustomShowData(this.l);
        r6.setAdShowListener(new ShowAdListener(r5, r7, this.o));
        r7.setDownloadListener(new DownloadAdListener(r5, r7));
        r6.beforeRender(this.d);
        Object r8 = this.g;
        if (r8 == null) goto L65;
        r6.setNetworkExtObj(r8);
    L65:
    L46:
        e = e;
        View r9 = null;
    L48:
        e.printStackTrace();
    L49:
        if (r9 != null) goto L52;
        r5.showAdEnd(r3, this.o, "102", "layout view is null");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.k + " layout view is null");
        return;
    L52:
        this.d.removeAllViews();
        ViewGroup r10 = r6.getCustomAdContainer();
        if (r9.getParent() == null) goto L55;
        ((ViewGroup) r9.getParent()).removeView(r9);
    L55:
        FrameLayout.LayoutParams r11 = new FrameLayout.LayoutParams(-1, -1);
        r11.gravity = 17;
        if (r10 != null) goto L58;
        this.d.addView(r9, r11);
    L62:
        r6.registerClickAfterRender(this.d, r4.getClickViews());
        r5.showAdEnd(r3, this.o, "1");
        EcpmUtils.putShowHighPrice(this.k, r7);
        FrequencyUtils.getInstance().addFrequencyShowCount(this.k);
        r6.setAdShown();
        this.c.put(r6, null);
        this.i = true;
        b();
        return;
    L58:
        if (r10.getParent() == null) goto L60;
        ((ViewGroup) r10.getParent()).removeView(r10);
    L60:
        r10.addView(r9);
        this.d.addView(r10, r11);
        goto L62
    L32:
        if (r6.getNativeAdType() != 0) goto L39;
        r9 = r4.renderAdView(r6.getTPNativeView());     // Catch: Exception -> L46
        a(r6, r9, r4);     // Catch: Exception -> L36
    L64:
    L36:
        e = e;
        goto L48
    L39:
        if (r6.getNativeAdType() != 1) goto L42;
        r9 = r6.getRenderView();     // Catch: Exception -> L46
        goto L64
    L42:
        if (r6.getNativeAdType() != 2) goto L45;
        r9 = r6.getMediaViews().get(0);     // Catch: Exception -> L46
        goto L64
    L45:
        r9 = null;
        goto L64
    L69:
        r4 = new TPNativeAdRenderImpl(r0, (ViewGroup) r2.inflate(ResourceUtils.getLayoutIdByName(r0, "tp_native_banner_ad_unit"), null));     // Catch: Exception -> L16
    L16:
        e = move-exception;
        e.printStackTrace();
        r1.showAdEnd(null, this.o, "1000", "layout inflate exception :" + e.getLocalizedMessage());
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.k + " layout inflate exception");
    }

    public void startRefreshAd() {
        ConfigResponse r0 = ConfigLoadManager.getInstance().getLocalConfigResponse(this.k);
        if (r0 == null) goto L5;
        long r3 = r0.getRefreshTime() * 1000;
    L7:
        if (r3 > 0) goto L9;
        return;
    L9:
        TPTaskManager.getInstance().getRefreshThreadHandler().removeCallbacks(this.j);
        TPTaskManager.getInstance().getRefreshThreadHandler().postDelayed(this.j, r3);
        return;
    L5:
        r3 = 0;
        goto L7
    }

    public void stopRefreshAd() {
        if (this.j == null) goto L6;
        TPTaskManager.getInstance().getRefreshThreadHandler().removeCallbacks(this.j);
        this.j = null;
        return;
    }
}
