package com.tradplus.ads.mgr.mediavideo;

import android.content.Context;
import android.os.Handler;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.adapter.mediavideo.TPMediaVideoAdapter;
import com.tradplus.ads.base.bean.TPAdError;
import com.tradplus.ads.base.bean.TPAdInfo;
import com.tradplus.ads.base.common.IntervalLock;
import com.tradplus.ads.base.common.TPAdInfoUtils;
import com.tradplus.ads.base.common.TPCallbackManager;
import com.tradplus.ads.base.common.TPTaskManager;
import com.tradplus.ads.base.config.ConfigLoadManager;
import com.tradplus.ads.base.network.response.ConfigResponse;
import com.tradplus.ads.common.util.CustomLogUtils;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.ads.common.util.ResourceUtils;
import com.tradplus.ads.core.AdCacheManager;
import com.tradplus.ads.core.AdMediationManager;
import com.tradplus.ads.core.GlobalImpressionManager;
import com.tradplus.ads.core.cache.AdCache;
import com.tradplus.ads.core.track.LoadAdListener;
import com.tradplus.ads.core.track.LoadLifecycleCallback;
import com.tradplus.ads.core.track.ShowAdListener;
import com.tradplus.ads.mgr.autoload.AutoLoadManager;
import com.tradplus.ads.open.LoadAdEveryLayerListener;
import com.tradplus.ads.open.LoadFailedListener;
import com.tradplus.ads.open.mediavideo.MediaVideoAdListener;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class MediaVideoMgr {
    private MediaVideoAdListener a;
    private IntervalLock b;
    private boolean c;
    private long d;
    private ViewGroup e;
    private Object f;
    private Object g;
    private String h;
    private LoadAdEveryLayerListener i;
    private LoadFailedListener j;
    private boolean k;
    private TPMediaVideoAdapter.OnIMAEventListener l;
    private boolean m;
    private boolean n;
    private LoadAdListener o;
    private final MediaVideoAdListener p;

    class a implements Runnable {
        final /* synthetic */ MediaVideoMgr a;

        a(MediaVideoMgr r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AdCache r0 = AdCacheManager.getInstance().getReadyAd(MediaVideoMgr.a(this.a));
            MediaVideoMgr.a(this.a, r0);
        }
    }

    class b implements Runnable {
        final /* synthetic */ AdCache a;
        final /* synthetic */ MediaVideoMgr b;

        b(MediaVideoMgr r1, AdCache r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AutoLoadManager.getInstance().loadAdLoaded(MediaVideoMgr.a(this.b));
            AdCache r0 = this.a;
            if (r0 != null) goto L5;
            TPBaseAdapter r1 = null;
        L6:
            TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(MediaVideoMgr.a(this.b), r1);
            if (MediaVideoMgr.c(this.b) != null) goto L9;
        L11:
            LogUtil.ownShow("MediaVideoMgr onAdLoaded set 1s expired");
            MediaVideoMgr.e(this.b).setExpireSecond(0);
            return;
        L9:
            if (MediaVideoMgr.d(this.b) == false) goto L11;
            MediaVideoMgr.c(this.b).onAdLoaded(r2);
            goto L11
        L5:
            r1 = r0.getAdapter();
            goto L6
        }
    }

    class c extends LoadAdListener {
        final /* synthetic */ MediaVideoMgr a;

        class a implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ c b;

            a(c r1, TPBaseAdapter r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(MediaVideoMgr.a(this.b.a), this.a);
                if (MediaVideoMgr.c(this.b.a) == null) goto L6;
                MediaVideoMgr.c(this.b.a).onAdTapped(r0);
                return;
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
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(MediaVideoMgr.a(this.b.a), this.a);
                if (MediaVideoMgr.b(this.b.a) == null) goto L6;
                MediaVideoMgr.b(this.b.a).oneLayerLoadStart(r0);
                return;
            }
        }

        /* JADX INFO: renamed from: com.tradplus.ads.mgr.mediavideo.MediaVideoMgr$c$c, reason: collision with other inner class name */
        class RunnableC0650c implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ String b;
            final /* synthetic */ String c;
            final /* synthetic */ c d;

            RunnableC0650c(c r1, TPBaseAdapter r2, String r3, String r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(MediaVideoMgr.a(this.d.a), this.a);
                if (MediaVideoMgr.c(this.d.a) == null) goto L6;
                MediaVideoMgr.c(this.d.a).onAdVideoError(r0, new TPAdError(this.b, this.c));
                return;
            }
        }

        class d implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ c b;

            d(c r1, TPBaseAdapter r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(MediaVideoMgr.a(this.b.a), this.a);
                if (MediaVideoMgr.c(this.b.a) == null) goto L6;
                MediaVideoMgr.c(this.b.a).onAdResume(r0);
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
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(MediaVideoMgr.a(this.b.a), this.a);
                if (MediaVideoMgr.c(this.b.a) == null) goto L6;
                MediaVideoMgr.c(this.b.a).onAdPause(r0);
                return;
            }
        }

        class f implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ float b;
            final /* synthetic */ double c;
            final /* synthetic */ c d;

            f(c r1, TPBaseAdapter r2, float r3, double r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(MediaVideoMgr.a(this.d.a), this.a);
                if (MediaVideoMgr.c(this.d.a) == null) goto L6;
                MediaVideoMgr.c(this.d.a).onAdProgress(r0, this.b, this.c);
                return;
            }
        }

        class g implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ c b;

            g(c r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                AutoLoadManager.getInstance().loadAdNoConnect(MediaVideoMgr.a(this.b.a), this.a);
                TPAdError r0 = new TPAdError(this.a);
                if (MediaVideoMgr.c(this.b.a) == null) goto L8;
                if (MediaVideoMgr.d(this.b.a) == false) goto L8;
                MediaVideoMgr.c(this.b.a).onAdFailed(r0);
            L8:
                if (MediaVideoMgr.j(this.b.a) == null) goto L11;
                MediaVideoMgr.j(this.b.a).onAdLoadFailed(r0, MediaVideoMgr.a(this.b.a));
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
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(MediaVideoMgr.a(this.b.a), this.a);
                if (MediaVideoMgr.c(this.b.a) == null) goto L6;
                MediaVideoMgr.c(this.b.a).onAdClicked(r0);
                return;
            }
        }

        class i implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ c b;

            i(c r1, TPAdInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                GlobalImpressionManager.getInstance().onAdImpression(this.a);
                if (MediaVideoMgr.c(this.b.a) == null) goto L6;
                MediaVideoMgr.c(this.b.a).onAdVideoStart(this.a);
                return;
            }
        }

        class j implements Runnable {
            final /* synthetic */ TPAdInfo a;
            final /* synthetic */ c b;

            j(c r1, TPAdInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (MediaVideoMgr.c(this.b.a) == null) goto L6;
                MediaVideoMgr.c(this.b.a).onAdVideoEnd(this.a);
                return;
            }
        }

        class k implements Runnable {
            final /* synthetic */ c a;

            k(c r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (MediaVideoMgr.b(this.a.a) == null) goto L6;
                MediaVideoMgr.b(this.a.a).onAdStartLoad(MediaVideoMgr.a(this.a.a));
                return;
            }
        }

        class l implements Runnable {
            final /* synthetic */ boolean a;
            final /* synthetic */ c b;

            l(c r1, boolean r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (MediaVideoMgr.b(this.b.a) == null) goto L6;
                MediaVideoMgr.b(this.b.a).onAdAllLoaded(this.a);
                return;
            }
        }

        class m implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ String b;
            final /* synthetic */ String c;
            final /* synthetic */ c d;

            m(c r1, TPBaseAdapter r2, String r3, String r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(MediaVideoMgr.a(this.d.a), this.a);
                if (MediaVideoMgr.b(this.d.a) == null) goto L6;
                MediaVideoMgr.b(this.d.a).oneLayerLoadFailed(new TPAdError(this.b, this.c), r0);
                return;
            }
        }

        class n implements Runnable {
            final /* synthetic */ AdCache a;
            final /* synthetic */ c b;

            n(c r1, AdCache r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                AdCache r0 = this.a;
                if (r0 != null) goto L5;
                TPBaseAdapter r1 = null;
            L6:
                TPAdInfo r2 = TPAdInfoUtils.getTPAdInfo(MediaVideoMgr.a(this.b.a), r1);
                if (MediaVideoMgr.b(this.b.a) == null) goto L10;
                MediaVideoMgr.b(this.b.a).oneLayerLoaded(r2);
                return;
            L10:
                return;
            L5:
                r1 = r0.getAdapter();
                goto L6
            }
        }

        class o implements Runnable {
            final /* synthetic */ TPBaseAdapter a;
            final /* synthetic */ c b;

            o(c r1, TPBaseAdapter r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(MediaVideoMgr.a(this.b.a), this.a);
                if (MediaVideoMgr.c(this.b.a) == null) goto L6;
                MediaVideoMgr.c(this.b.a).onAdSkiped(r0);
                return;
            }
        }

        c(MediaVideoMgr r1) {
            this.a = r1;
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdAllLoaded(boolean r2, boolean r3) {
            if (r2 == true) goto L6;
            if (r3 == true) goto L6;
            AutoLoadManager.getInstance().loadAdFailed(MediaVideoMgr.a(this.a));
        L6:
            if (MediaVideoMgr.b(this.a) != null) goto L8;
            return;
        L8:
            TPTaskManager.getInstance().runOnMainThread(new l(this, r2));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdClicked(TPBaseAdapter r3) {
            if (MediaVideoMgr.c(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new h(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdLoadFailed(String r3) {
            if (MediaVideoMgr.i(this.a) == true) goto L6;
            MediaVideoMgr.a(this.a, true);
            AdMediationManager r0 = AdMediationManager.getInstance(MediaVideoMgr.a(this.a));
            r0.setLoading(false);
            LogUtil.ownShow("MediaVideoMgr onAdLoadFailed set loading false");
            LogUtil.ownShow("MediaVideoMgr onAdLoadFailed set allLoadFail false");
            LogUtil.ownShow("MediaVideoMgr onAdLoadFailed set hasCallBackToDeveloper true");
            r0.setAllLoadFail();
            TPTaskManager.getInstance().runOnMainThread(new g(this, r3));
            return;
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        public void onAdLoaded(AdCache r2) {
            MediaVideoMgr.a(this.a, r2);
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdPause(TPBaseAdapter r3) {
            if (MediaVideoMgr.c(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new e(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdProgress(TPBaseAdapter r9, float r10, double r11) {
            if (MediaVideoMgr.c(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new f(this, r9, r10, r11));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdResume(TPBaseAdapter r3) {
            if (MediaVideoMgr.c(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new d(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdSkiped(TPBaseAdapter r3) {
            TPTaskManager.getInstance().runOnMainThread(new o(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdStartLoad() {
            if (MediaVideoMgr.b(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new k(this));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdTapped(TPBaseAdapter r3) {
            TPTaskManager.getInstance().runOnMainThread(new a(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdVideoEnd(TPBaseAdapter r3) {
            TPAdInfo r4 = TPAdInfoUtils.getTPAdInfo(MediaVideoMgr.a(this.a), r3);
            TPTaskManager.getInstance().runOnMainThread(new j(this, r4));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdVideoError(String r3, TPBaseAdapter r4, String r5) {
            if (MediaVideoMgr.c(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new RunnableC0650c(this, r4, r3, r5));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onAdVideoStart(TPBaseAdapter r4) {
            TPAdInfo r0 = TPAdInfoUtils.getTPAdInfo(MediaVideoMgr.a(this.a), r4);
            MediaVideoMgr.a(this.a, r4, r0, 1);
            TPTaskManager.getInstance().runOnMainThread(new i(this, r0));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void onLoadBefor(LoadLifecycleCallback r4, TPBaseAdapter r5) {
            if ((r5 instanceof TPMediaVideoAdapter) == false) goto L9;
            TPMediaVideoAdapter r0 = (TPMediaVideoAdapter) r5;
            r0.setAdContainerView(MediaVideoMgr.f(this.a));
            if (MediaVideoMgr.g(this.a) == null) goto L7;
            r0.setOnIMAEventListener(MediaVideoMgr.g(this.a));
        L7:
            r0.setAdVideoPlayer(MediaVideoMgr.h(this.a));
            r0.setShowListener(new ShowAdListener(r4, r5, ""));
            return;
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void oneLayerLoadFailed(String r3, TPBaseAdapter r4, String r5) {
            if (MediaVideoMgr.b(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new m(this, r4, r3, r5));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void oneLayerLoadStart(TPBaseAdapter r3) {
            if (MediaVideoMgr.b(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new b(this, r3));
        }

        @Override // com.tradplus.ads.core.track.LoadAdListener
        protected void oneLayerLoaded(AdCache r3) {
            if (MediaVideoMgr.b(this.a) != null) goto L5;
            return;
        L5:
            TPTaskManager.getInstance().runOnMainThread(new n(this, r3));
        }
    }

    class d implements MediaVideoAdListener {
        final /* synthetic */ MediaVideoMgr a;

        d(MediaVideoMgr r1) {
            this.a = r1;
        }

        @Override // com.tradplus.ads.open.mediavideo.MediaVideoAdListener
        public void onAdClicked(TPAdInfo r1) {
        }

        @Override // com.tradplus.ads.open.mediavideo.MediaVideoAdListener
        public void onAdFailed(TPAdError r1) {
        }

        @Override // com.tradplus.ads.open.mediavideo.MediaVideoAdListener
        public void onAdLoaded(TPAdInfo r1) {
        }

        @Override // com.tradplus.ads.open.mediavideo.MediaVideoAdListener
        public void onAdPause(TPAdInfo r1) {
        }

        @Override // com.tradplus.ads.open.mediavideo.MediaVideoAdListener
        public void onAdProgress(TPAdInfo r1, float r2, double r3) {
        }

        @Override // com.tradplus.ads.open.mediavideo.MediaVideoAdListener
        public void onAdResume(TPAdInfo r1) {
        }

        @Override // com.tradplus.ads.open.mediavideo.MediaVideoAdListener
        public void onAdSkiped(TPAdInfo r1) {
        }

        @Override // com.tradplus.ads.open.mediavideo.MediaVideoAdListener
        public void onAdTapped(TPAdInfo r1) {
        }

        @Override // com.tradplus.ads.open.mediavideo.MediaVideoAdListener
        public void onAdVideoEnd(TPAdInfo r1) {
        }

        @Override // com.tradplus.ads.open.mediavideo.MediaVideoAdListener
        public void onAdVideoError(TPAdInfo r1, TPAdError r2) {
        }

        @Override // com.tradplus.ads.open.mediavideo.MediaVideoAdListener
        public void onAdVideoStart(TPAdInfo r1) {
        }
    }

    public MediaVideoMgr(Context r3, String r4) {
        this.k = false;
        this.n = false;
        this.o = new c(this);
        this.p = new d(this);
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

    static /* synthetic */ String a(MediaVideoMgr r0) {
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

    static /* synthetic */ void a(MediaVideoMgr r0, TPBaseAdapter r1, TPAdInfo r2, int r3) {
        r0.a(r1, r2, r3);
    }

    static /* synthetic */ void a(MediaVideoMgr r0, AdCache r1) {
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

    static /* synthetic */ boolean a(MediaVideoMgr r0, boolean r1) {
        r0.k = r1;
        return r1;
    }

    static /* synthetic */ LoadAdEveryLayerListener b(MediaVideoMgr r0) {
        return r0.i;
    }

    private void b(AdCache r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (this.k == true) goto L8;
        this.k = true;
        AdMediationManager r1 = AdMediationManager.getInstance(this.h);
        LogUtil.ownShow("MediaVideoMgr onAdLoaded set loading false");
        LogUtil.ownShow("MediaVideoMgr onAdLoaded set loadSuccessButNotShow true");
        r1.setLoading(false);
        r1.setLoadSuccess(true);
        TPTaskManager.getInstance().runOnMainThread(new b(this, r4));
        return;
    }

    static /* synthetic */ MediaVideoAdListener c(MediaVideoMgr r0) {
        return r0.a;
    }

    static /* synthetic */ boolean d(MediaVideoMgr r0) {
        return r0.a();
    }

    static /* synthetic */ IntervalLock e(MediaVideoMgr r0) {
        return r0.b;
    }

    static /* synthetic */ ViewGroup f(MediaVideoMgr r0) {
        return r0.e;
    }

    static /* synthetic */ TPMediaVideoAdapter.OnIMAEventListener g(MediaVideoMgr r0) {
        return r0.l;
    }

    static /* synthetic */ Object h(MediaVideoMgr r0) {
        return r0.f;
    }

    static /* synthetic */ boolean i(MediaVideoMgr r0) {
        return r0.k;
    }

    static /* synthetic */ LoadFailedListener j(MediaVideoMgr r0) {
        return r0.j;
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

    public Object getAdDisplayContainer() {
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

    public TPCustomMediaVideoAd getVideoAd() {
        AdMediationManager.getInstance(this.h).setLoadSuccess(false);
        AdCache r0 = AdCacheManager.getInstance().getAdCacheToShow(this.h);
        if (r0 != null) goto L7;
        return null;
    L7:
        return new TPCustomMediaVideoAd(this.h, r0, this.o);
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
        LoadAdEveryLayerListener r6 = this.i;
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
        LogUtil.ownShow("MediaVideoMgr loadAd setLoading true");
        LogUtil.ownShow("MediaVideoMgr loadAd set hasCallBackToDeveloper false");
        this.k = false;
        AutoLoadManager.getInstance().loadAdStart(this.h);
        r0.loadAd(new LoadLifecycleCallback(this.h, this.o), r5);
    }

    public void loadAd(ViewGroup r2, Object r3, MediaVideoAdListener r4, int r5, float r6) {
        String r0 = this.h;
        if (r0 != null) goto L5;
    L15:
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.LOAD_FAILED_NULL_UNITID);
        return;
    L5:
        if (r0.length() <= 0) goto L15;
        this.h = this.h.trim();
        if (r4 != null) goto L10;
        r4 = this.p;
    L10:
        this.a = r4;
        this.e = r2;
        this.f = r3;
        if (r2 != null) goto L13;
        Context r7 = GlobalTradPlus.getInstance().getContext();
        FrameLayout r8 = new FrameLayout(r7);
        this.e = r8;
        r8.setId(ResourceUtils.getViewIdByName(r7, "tp_mediavideo_container_id"));
    L13:
        a(r5);
        a(r6);
        loadAd(r5);
    }

    public void onDestroy() {
        this.a = null;
        this.i = null;
        this.e = null;
        this.f = null;
        this.l = null;
        LogUtil.ownShow("onDestroy:" + this.h);
    }

    public void setAdListener(MediaVideoAdListener r1) {
        this.a = r1;
    }

    public void setAllAdLoadListener(LoadAdEveryLayerListener r1) {
        this.i = r1;
    }

    public void setAutoLoadCallback(boolean r1) {
        this.n = r1;
    }

    public void setContentProgress(Object r1) {
        this.g = r1;
    }

    public void setCustomParams(Map<String, Object> r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.size() <= 0) goto L8;
        GlobalTradPlus.getInstance().setUserLoadParam(this.h, r3);
        return;
    }

    public void setIMAEventListener(TPMediaVideoAdapter.OnIMAEventListener r1) {
        this.l = r1;
    }

    public void setLoadFailedListener(LoadFailedListener r1) {
        this.j = r1;
    }
}
