package com.tradplus.ads.mgr.nativead;

import android.content.Context;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.adapter.nativead.TPNativeAdapter;
import com.tradplus.ads.base.bean.TPAdError;
import com.tradplus.ads.base.bean.TPAdInfo;
import com.tradplus.ads.base.bean.TPBaseAd;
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
import com.tradplus.ads.open.nativead.NativeAdListener;
import com.tradplus.ads.open.nativead.TPNativeAdRender;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class NativeMgr {
    private NativeAdListener a;
    private boolean b;
    private HashMap<AdCache, Void> c;
    private long d;
    private Object e;
    private IntervalLock f;
    private boolean g;
    private String h;
    private Map<String, Object> i;
    private DownloadListener j;
    private LoadFailedListener k;
    private LoadAdEveryLayerListener l;
    private boolean m;
    private boolean n;
    private LoadAdListener o;

    class a implements Runnable {
        final /* synthetic */ NativeMgr a;

        a(NativeMgr r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AdCache r0 = AdCacheManager.getInstance().getReadyAd(NativeMgr.a(this.a));
            NativeMgr.a(this.a, r0);
        }
    }

    class b implements Runnable {
        final /* synthetic */ AdCache a;
        final /* synthetic */ NativeMgr b;

        b(NativeMgr r1, AdCache r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AutoLoadManager.getInstance().loadAdLoaded(NativeMgr.a(this.b));
            AdCache r0 = this.a;
            TPBaseAd r1 = null;
            if (r0 != null) goto L5;
            TPBaseAdapter r2 = null;
        L6:
            AdCache r3 = this.a;
            if (r3 == null) goto L10;
            r1 = r3.getAdObj();
        L10:
            TPAdInfo r4 = TPAdInfoUtils.getTPAdInfo(NativeMgr.a(this.b), r2);
            if (NativeMgr.b(this.b) != null) goto L13;
        L15:
            NativeMgr.d(this.b).setExpireSecond(0);
            return;
        L13:
            if (NativeMgr.c(this.b) == false) goto L15;
            NativeMgr.b(this.b).onAdLoaded(r4, r1);
            goto L15
        L5:
            r2 = r0.getAdapter();
            goto L6
        }
    }

    class c extends LoadAdListener {
        final /* synthetic */ NativeMgr a;

        class a implements Runnable {
            final /* synthetic */ AdCache a;
            final /* synthetic */ c b;

            a(c r1, AdCache r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                AdCache r0 = this.a;
                if (r0 != null) goto L5;
                TPBaseAdapter r1 = null;
            L6:
                TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(NativeMgr.a(this.b.a), r1);
                if (NativeMgr.g(this.b.a) == null) goto L10;
                NativeMgr.g(this.b.a).oneLayerLoaded(r2);
                return;
            L10:
                return;
            L5:
                r1 = r0.getAdapter();
                goto L6
            }
        }

        class b implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ c b;

            b(c r1, TPBaseAdapter r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(NativeMgr.a(this.b.a), this.a);
                if (NativeMgr.g(this.b.a) == null) goto L6;
                NativeMgr.g(this.b.a).oneLayerLoadStart(r0);
                return;
            }
        }

        /* JADX INFO: renamed from: com.tradplus.ads.mgr.nativead.NativeMgr$c$c, reason: collision with other inner class name */
        class RunnableC0652c implements Runnable {
            final /* synthetic */ c a;

            RunnableC0652c(c r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (NativeMgr.g(this.a.a) == null) goto L6;
                NativeMgr.g(this.a.a).onAdStartLoad(NativeMgr.a(this.a.a));
                return;
            }
        }

        class d implements Runnable {
            final /* synthetic */ ConfigResponse.WaterfallBean a;
            final /* synthetic */ String b;
            final /* synthetic */ c c;

            d(c r1, ConfigResponse.WaterfallBean r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r7 = new TPAdInfo(NativeMgr.a(this.c.a), this.a, 0, this.b, false);
                if (NativeMgr.g(this.c.a) == null) goto L6;
                NativeMgr.g(this.c.a).onBiddingStart(r7);
                return;
            }
        }

        class e implements Runnable {
            final /* synthetic */ ConfigResponse.WaterfallBean a;
            final /* synthetic */ long b;
            final /* synthetic */ String c;
            final /* synthetic */ boolean d;
            final /* synthetic */ String e;
            final /* synthetic */ c f;

            e(c r1, ConfigResponse.WaterfallBean r2, long r3, String r5, boolean r6, String r7) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r5;
                this.d = r6;
                this.e = r7;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r7 = new TPAdInfo(NativeMgr.a(this.f.a), this.a, this.b, this.c, this.d);
                if (NativeMgr.g(this.f.a) == null) goto L6;
                NativeMgr.g(this.f.a).onBiddingEnd(r7, new TPAdError(this.e));
                return;
            }
        }

        class f implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ long b;
            final /* synthetic */ long c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;
            final /* synthetic */ c f;

            f(c r1, TPAdInfo r2, long r3, long r5, String r7, String r8) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r5;
                this.d = r7;
                this.e = r8;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (NativeMgr.h(this.f.a) == null) goto L6;
                NativeMgr.h(this.f.a).onDownloadStart(this.a, this.b, this.c, this.d, this.e);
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
            final /* synthetic */ c g;

            g(c r1, TPAdInfo r2, long r3, long r5, String r7, String r8, int r9) {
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
                if (NativeMgr.h(this.g.a) == null) goto L6;
                NativeMgr.h(this.g.a).onDownloadUpdate(this.a, this.b, this.c, this.d, this.e, this.f);
                return;
            }
        }

        class h implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ long b;
            final /* synthetic */ long c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;
            final /* synthetic */ c f;

            h(c r1, TPAdInfo r2, long r3, long r5, String r7, String r8) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r5;
                this.d = r7;
                this.e = r8;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (NativeMgr.h(this.f.a) == null) goto L6;
                NativeMgr.h(this.f.a).onDownloadPause(this.a, this.b, this.c, this.d, this.e);
                return;
            }
        }

        class i implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ long b;
            final /* synthetic */ long c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;
            final /* synthetic */ c f;

            i(c r1, TPAdInfo r2, long r3, long r5, String r7, String r8) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r5;
                this.d = r7;
                this.e = r8;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (NativeMgr.h(this.f.a) == null) goto L6;
                NativeMgr.h(this.f.a).onDownloadFinish(this.a, this.b, this.c, this.d, this.e);
                return;
            }
        }

        class j implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ long b;
            final /* synthetic */ long c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;
            final /* synthetic */ c f;

            j(c r1, TPAdInfo r2, long r3, long r5, String r7, String r8) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r5;
                this.d = r7;
                this.e = r8;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (NativeMgr.h(this.f.a) == null) goto L6;
                NativeMgr.h(this.f.a).onDownloadFail(this.a, this.b, this.c, this.d, this.e);
                return;
            }
        }

        class k implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ c b;

            k(c r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                NativeMgr.a(this.b.a, true);
                AutoLoadManager.getInstance().loadAdNoConnect(NativeMgr.a(this.b.a), this.a);
                TPAdError r0 = new TPAdError(this.a);
                if (NativeMgr.b(this.b.a) == null) goto L8;
                if (NativeMgr.c(this.b.a) == false) goto L8;
                NativeMgr.b(this.b.a).onAdLoadFailed(r0);
            L8:
                if (NativeMgr.f(this.b.a) == null) goto L11;
                NativeMgr.f(this.b.a).onAdLoadFailed(r0, NativeMgr.a(this.b.a));
                return;
            }
        }

        class l implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ long b;
            final /* synthetic */ long c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;
            final /* synthetic */ c f;

            l(c r1, TPAdInfo r2, long r3, long r5, String r7, String r8) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r5;
                this.d = r7;
                this.e = r8;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (NativeMgr.h(this.f.a) == null) goto L6;
                NativeMgr.h(this.f.a).onInstalled(this.a, this.b, this.c, this.d, this.e);
                return;
            }
        }

        class m implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ c b;

            m(c r1, TPBaseAdapter r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(NativeMgr.a(this.b.a), this.a);
                if (NativeMgr.b(this.b.a) == null) goto L6;
                NativeMgr.b(this.b.a).onAdClicked(r0);
                return;
            }
        }

        class n implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ c b;

            n(c r1, TPBaseAdapter r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(NativeMgr.a(this.b.a), this.a);
                if (NativeMgr.b(this.b.a) == null) goto L6;
                NativeMgr.b(this.b.a).onAdClosed(r0);
                return;
            }
        }

        class o implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ c b;

            o(c r1, TPAdInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                GlobalImpressionManager.getInstance().onAdImpression(this.a);
                if (NativeMgr.b(this.b.a) == null) goto L6;
                NativeMgr.b(this.b.a).onAdImpression(this.a);
                return;
            }
        }

        class p implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ c b;

            p(c r1, TPBaseAdapter r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(NativeMgr.a(this.b.a), this.a);
                if (NativeMgr.b(this.b.a) == null) goto L6;
                NativeMgr.b(this.b.a).onAdVideoStart(r0);
                return;
            }
        }

        class q implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ c b;

            q(c r1, TPBaseAdapter r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(NativeMgr.a(this.b.a), this.a);
                if (NativeMgr.b(this.b.a) == null) goto L6;
                NativeMgr.b(this.b.a).onAdVideoEnd(r0);
                return;
            }
        }

        class r implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ String b;
            final /* synthetic */ String c;
            final /* synthetic */ c d;

            r(c r1, TPBaseAdapter r2, String r3, String r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(NativeMgr.a(this.d.a), this.a);
                if (NativeMgr.b(this.d.a) == null) goto L6;
                NativeMgr.b(this.d.a).onAdShowFailed(new TPAdError(this.b, this.c), r0);
                return;
            }
        }

        class s implements Runnable {
            final /* synthetic */ boolean a;
            final /* synthetic */ c b;

            s(c r1, boolean r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (NativeMgr.g(this.b.a) == null) goto L6;
                NativeMgr.g(this.b.a).onAdAllLoaded(this.a);
                return;
            }
        }

        class t implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ String b;
            final /* synthetic */ String c;
            final /* synthetic */ c d;

            t(c r1, TPBaseAdapter r2, String r3, String r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(NativeMgr.a(this.d.a), this.a);
                if (NativeMgr.g(this.d.a) == null) goto L6;
                NativeMgr.g(this.d.a).oneLayerLoadFailed(new TPAdError(this.b, this.c), r0);
                return;
            }
        }

        c(NativeMgr r1) {
            this.a = r1;
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdAllLoaded(boolean r2, boolean r3) {
            if (r2 == true) goto L6;
            if (r3 == true) goto L6;
            AutoLoadManager.getInstance().loadAdFailed(NativeMgr.a(this.a));
        L6:
            if (NativeMgr.g(this.a) != null) goto L8;
            return;
        L8:
            TPTaskManager.getInstance().runOnMainThread(new s(this, r2));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdClicked(TPBaseAdapter r3) {
            if (NativeMgr.b(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new m(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdClosed(TPBaseAdapter r3) {
            if (NativeMgr.b(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new n(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdLoadFailed(String r3) {
            if ("12" != r3) goto L6;
            AutoLoadManager.getInstance().loadAdFailed(NativeMgr.a(this.a));
        L6:
            if (NativeMgr.e(this.a) == true) goto L9;
            NativeMgr.a(this.a, true);
            AdMediationManager r0 = AdMediationManager.getInstance(NativeMgr.a(this.a));
            r0.setLoading(false);
            r0.setAllLoadFail();
            TPTaskManager.getInstance().runOnMainThread(new k(this, r3));
            return;
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdLoaded(AdCache r2) {
            NativeMgr.a(this.a, r2);
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdShow(TPBaseAdapter r4) {
            AutoLoadManager.getInstance().adClose(NativeMgr.a(this.a));
            TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(NativeMgr.a(this.a), r4);
            NativeMgr.a(this.a, r4, r0, 1);
            TPTaskManager.getInstance().runOnMainThread(new o(this, r0));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdStartLoad() {
            if (NativeMgr.g(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new RunnableC0652c(this));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdVideoEnd(TPBaseAdapter r3) {
            TPTaskManager.getInstance().runOnMainThread(new q(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdVideoError(String r3, TPBaseAdapter r4, String r5) {
            if (NativeMgr.b(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new r(this, r4, r3, r5));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdVideoStart(TPBaseAdapter r3) {
            TPTaskManager.getInstance().runOnMainThread(new p(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onBiddingEnd(ConfigResponse.WaterfallBean r12, long r13, boolean r15, String r16, String r17) {
            if (NativeMgr.g(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new e(this, r12, r13, r17, r15, r16));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onBiddingStart(ConfigResponse.WaterfallBean r3, String r4) {
            if (NativeMgr.g(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new d(this, r3, r4));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onDownloadFail(TPBaseAdapter r13, long r14, long r16, String r18, String r19) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(NativeMgr.a(this.a), r13);
            if (NativeMgr.h(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new j(this, r2, r14, r16, r18, r19));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onDownloadFinish(TPBaseAdapter r13, long r14, long r16, String r18, String r19) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(NativeMgr.a(this.a), r13);
            if (NativeMgr.h(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new i(this, r2, r14, r16, r18, r19));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onDownloadPause(TPBaseAdapter r13, long r14, long r16, String r18, String r19) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(NativeMgr.a(this.a), r13);
            if (NativeMgr.h(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new h(this, r2, r14, r16, r18, r19));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onDownloadStart(TPBaseAdapter r13, long r14, long r16, String r18, String r19) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(NativeMgr.a(this.a), r13);
            if (NativeMgr.h(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new f(this, r2, r14, r16, r18, r19));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onDownloadUpdate(TPBaseAdapter r14, long r15, long r17, String r19, String r20, int r21) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(NativeMgr.a(this.a), r14);
            if (NativeMgr.h(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new g(this, r2, r15, r17, r19, r20, r21));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onInstalled(TPBaseAdapter r13, long r14, long r16, String r18, String r19) {
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(NativeMgr.a(this.a), r13);
            if (NativeMgr.h(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new l(this, r2, r14, r16, r18, r19));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void oneLayerLoadFailed(String r3, TPBaseAdapter r4, String r5) {
            if (NativeMgr.g(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new t(this, r4, r3, r5));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void oneLayerLoadStart(TPBaseAdapter r3) {
            if (NativeMgr.g(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new b(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void oneLayerLoaded(AdCache r3) {
            if (NativeMgr.g(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new a(this, r3));
        }
    }

    public NativeMgr(Context r3, String r4) {
        this.b = false;
        this.c = new HashMap();
        this.e = null;
        this.n = false;
        this.o = new c(this);
        GlobalTradPlus.getInstance().refreshContext(r3);
        this.h = r4;
        this.f = new IntervalLock(1000);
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

    static /* synthetic */ String a(NativeMgr r0) {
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

    static /* synthetic */ void a(NativeMgr r0, TPBaseAdapter r1, TPAdInfo r2, int r3) {
        r0.a(r1, r2, r3);
    }

    static /* synthetic */ void a(NativeMgr r0, AdCache r1) {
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

    static /* synthetic */ boolean a(NativeMgr r0, boolean r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ NativeAdListener b(NativeMgr r0) {
        return r0.a;
    }

    private void b(AdCache r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (this.b == true) goto L8;
        this.b = true;
        AdMediationManager r1 = AdMediationManager.getInstance(this.h);
        r1.setLoading(false);
        r1.setLoadSuccess(true);
        TPTaskManager.getInstance().runOnMainThread(new b(this, r4));
        return;
    }

    static /* synthetic */ boolean c(NativeMgr r0) {
        return r0.a();
    }

    static /* synthetic */ IntervalLock d(NativeMgr r0) {
        return r0.f;
    }

    static /* synthetic */ boolean e(NativeMgr r0) {
        return r0.b;
    }

    static /* synthetic */ LoadFailedListener f(NativeMgr r0) {
        return r0.k;
    }

    static /* synthetic */ LoadAdEveryLayerListener g(NativeMgr r0) {
        return r0.l;
    }

    static /* synthetic */ DownloadListener h(NativeMgr r0) {
        return r0.j;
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

    public int getLoadedCount() {
        return AdCacheManager.getInstance().getIncludeBottomReadyNum(this.h);
    }

    public TPCustomNativeAd getNativeAd() {
        AdMediationManager.getInstance(this.h).setLoadSuccess(false);
        AdCache r0 = AdCacheManager.getInstance().getAdCacheToShow(this.h);
        if (r0 != null) goto L7;
        return null;
    L7:
        return new TPCustomNativeAd(this.h, r0, this.o);
    }

    public boolean isReady() {
        if (this.f.isLocked() == true) goto L5;
        this.f.setExpireSecond(1);
        this.f.tryLock();
        if (AdCacheManager.getInstance().getIncludeBottomReadyNum(this.h) <= 0) goto L9;
        boolean r0 = true;
    L10:
        this.g = r0;
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.ISREADY_ACTION, this.h + " " + r0);
        if (r0 == true) goto L13;
        AutoLoadManager.getInstance().isReadyFailed(this.h, 2);
    L13:
        return r0;
    L9:
        r0 = false;
        goto L10
    L5:
        return this.g;
    }

    public void loadAd(int r5) {
        a(r5);
        AdMediationManager r0 = AdMediationManager.getInstance(this.h);
        if (r0.checkIsLoading() == false) goto L12;
        LoadAdEveryLayerListener r6 = this.l;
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
        this.b = false;
        AutoLoadManager.getInstance().loadAdStart(this.h);
        r0.loadAd(new LoadLifecycleCallback(this.h, this.o), r5);
    }

    public void loadAd(NativeAdListener r2, int r3, float r4) {
        String r0 = this.h;
        if (r0 != null) goto L5;
    L12:
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.LOAD_FAILED_NULL_UNITID);
        return;
    L5:
        if (r0.length() <= 0) goto L12;
        this.h = this.h.trim();
        if (r2 != null) goto L10;
        r2 = new NativeAdListener();
    L10:
        this.a = r2;
        a(r3);
        a(r4);
        loadAd(r3);
    }

    public void onDestroy() {
        Iterator<AdCache> r0 = this.c.keySet().iterator();     // Catch: Exception -> L17
    L4:
        if (r0.hasNext() == false) goto L14;
        AdCache r1 = r0.next();     // Catch: Exception -> L17
        if (r1 == null) goto L4;
        TPBaseAdapter r2 = r1.getAdapter();     // Catch: Exception -> L17
        TPBaseAd r3 = r1.getAdObj();     // Catch: Exception -> L17
        if (r2 == null) goto L11;
        r2.clean();     // Catch: Exception -> L17
    L11:
        if (r3 == null) goto L13;
        r3.clean();     // Catch: Exception -> L17
    L13:
        r0.remove();     // Catch: Exception -> L17
        goto L4
    L14:
        this.a = null;     // Catch: Exception -> L17
        this.l = null;     // Catch: Exception -> L17
    L15:
        LogUtil.ownShow("onDestroy:" + this.h);
    }

    public void onPause() {
        Iterator<AdCache> r0 = this.c.keySet().iterator();     // Catch: Exception -> L13
    L4:
        if (r0.hasNext() == false) goto L24;
        AdCache r1 = r0.next();     // Catch: Exception -> L13
        if (r1 == null) goto L4;
        TPBaseAd r2 = r1.getAdObj();     // Catch: Exception -> L13
        if (r2 == null) goto L4;
        r2.onPause();     // Catch: Exception -> L13
    L24:
        return;
    }

    public void onResume() {
        Iterator<AdCache> r0 = this.c.keySet().iterator();     // Catch: Exception -> L13
    L4:
        if (r0.hasNext() == false) goto L24;
        AdCache r1 = r0.next();     // Catch: Exception -> L13
        if (r1 == null) goto L4;
        TPBaseAd r2 = r1.getAdObj();     // Catch: Exception -> L13
        if (r2 == null) goto L4;
        r2.onResume();     // Catch: Exception -> L13
    L24:
        return;
    }

    public void reload() {
        AutoLoadManager.getInstance().checkReloadAdExpired(this.h, 7);
    }

    public void setAdListener(NativeAdListener r1) {
        this.a = r1;
    }

    public void setAdSize(int r3, int r4) {
        HashMap r0 = new HashMap();
        r0.put("com_tp_ad_width", Integer.valueOf(r3));
        r0.put("com_tp_ad_height", Integer.valueOf(r4));
        GlobalTradPlus.getInstance().setUserLoadParam(this.h, r0);
    }

    public void setAllAdLoadListener(LoadAdEveryLayerListener r1) {
        this.l = r1;
    }

    public void setAutoLoadCallback(boolean r1) {
        this.n = r1;
    }

    public void setCacheNumber(int r2) {
        AdMediationManager.getInstance(this.h).setCacheNumber(r2);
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
        this.k = r1;
    }

    public void setNetworkExtObj(Object r1) {
        this.e = r1;
    }

    public void showAd(ViewGroup r2, int r3) {
        showAd(r2, r3, "");
    }

    public void showAd(ViewGroup r6, int r7, String r8) {
        if (this.a != null) goto L5;
        this.a = new NativeAdListener();
    L5:
        ViewGroup r0 = null;
        if (r6 != null) goto L9;
        this.a.onAdShowFailed(new TPAdError("101"), new TPAdInfo(this.h, null));
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.h + " adContainer is null");
        return;
    L9:
        Context r1 = GlobalTradPlus.getInstance().getActivity();
        if (r1 != null) goto L19;
        r1 = GlobalTradPlus.getInstance().getContext();
    L19:
        r0 = (ViewGroup) ((LayoutInflater) r1.getSystemService("layout_inflater")).inflate(r7, null);     // Catch: Exception -> L15
    L17:
        showAd(r6, new TPNativeAdRenderImpl(r1, r0), r8);
        return;
    L15:
        e = move-exception;
        e.printStackTrace();
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.h + " layout inflate exception");
        goto L17
    }

    public void showAd(ViewGroup r9, TPNativeAdRender r10, String r11) {
        if (this.a != null) goto L5;
        this.a = new NativeAdListener();
    L5:
        GlobalTradPlus.getInstance().getContext();
        if (r9 != null) goto L9;
        this.a.onAdShowFailed(new TPAdError("101"), new TPAdInfo(this.h, null));
        return;
    L9:
        AdMediationManager.getInstance(this.h).setLoadSuccess(false);
        if (FrequencyUtils.getInstance().needShowAd(this.h) == true) goto L13;
        LoadLifecycleCallback r12 = new LoadLifecycleCallback(this.h, this.o);
        r12.showAdStart(null, r11);
        r12.showAdEnd(null, r11, "4");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.h + " frequency limited");
        return;
    L13:
        AdCache r1 = AdCacheManager.getInstance().getAdCacheToShow(this.h);
        LoadLifecycleCallback r3 = a(r1);
        r3.showAdStart(r1, r11);
        if (r1 != null) goto L17;
        r3.showAdEnd(null, r11, "5", "cache is null");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.h + ", No Ad Ready 没有可用广告");
        return;
    L17:
        TPBaseAdapter r4 = r1.getAdapter();
        if ((r4 instanceof TPNativeAdapter) == true) goto L21;
        r3.showAdEnd(r1, r11, "104", "cache is not native");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.h + " cache is not native");
        return;
    L21:
        TPBaseAd r5 = r1.getAdObj();
        r4.setCustomShowData(this.i);
        r5.setAdShowListener(new ShowAdListener(r3, r4, r11));
        r4.setDownloadListener(new DownloadAdListener(r3, r4));
        r5.beforeRender(r9);
        Object r6 = this.e;
        if (r6 == null) goto L59;
        r5.setNetworkExtObj(r6);
    L59:
    L40:
        e = e;
        View r2 = null;
    L42:
        e.printStackTrace();
    L43:
        if (r2 != null) goto L46;
        r3.showAdEnd(r1, r11, "102", "layout view is null");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.h + " layout view is null");
        return;
    L46:
        r9.removeAllViews();
        ViewGroup r7 = r5.getCustomAdContainer();
        if (r2.getParent() == null) goto L49;
        ((ViewGroup) r2.getParent()).removeView(r2);
    L49:
        if (r7 != null) goto L51;
        r9.addView(r2);
    L55:
        if (r10 == null) goto L57;
        r5.registerClickAfterRender(r9, r10.getClickViews());
    L57:
        r3.showAdEnd(r1, r11, "1");
        EcpmUtils.putShowHighPrice(this.h, r4);
        FrequencyUtils.getInstance().addFrequencyShowCount(this.h);
        r5.setAdShown();
        this.c.put(r1, null);
        return;
    L51:
        if (r7.getParent() == null) goto L53;
        ((ViewGroup) r7.getParent()).removeView(r7);
    L53:
        r7.addView(r2);
        r9.addView(r7);
        goto L55
    L25:
        if (r5.getNativeAdType() != 0) goto L33;
        if (r10 == null) goto L39;
        r2 = r10.renderAdView(r5.getTPNativeView());     // Catch: Exception -> L40
        a(r5, r2, r10);     // Catch: Exception -> L30
    L30:
        e = e;
    L39:
        r2 = null;
        goto L43
    L33:
        if (r5.getNativeAdType() != 1) goto L36;
        r2 = r5.getRenderView();     // Catch: Exception -> L40
        goto L43
    L36:
        if (r5.getNativeAdType() != 2) goto L39;
        r2 = r5.getMediaViews().get(0);     // Catch: Exception -> L40
        goto L43
    }
}
