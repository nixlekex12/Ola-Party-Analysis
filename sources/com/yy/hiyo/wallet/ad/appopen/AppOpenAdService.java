package com.yy.hiyo.wallet.ad.appopen;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.w;
import com.yy.appbase.deeplink.DeepLinkService;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q;
import com.yy.appbase.unifyconfig.config.r;
import com.yy.appbase.wake.AppWakeStat;
import com.yy.base.event.kvo.e;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.wallet.ad.AdConfigureManager;
import com.yy.hiyo.wallet.ad.AdStatisHelper;
import com.yy.hiyo.wallet.base.AppOpenAdModuleData;
import com.yy.hiyo.wallet.base.h;
import com.yy.hiyo.wallet.base.i;
import com.yy.socialplatformbase.data.AdvertiseType;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class AppOpenAdService implements i {

    @NotNull
    private final AppOpenAdModuleData a;

    @NotNull
    private final AppOpenAdRecord b;

    @NotNull
    private com.yy.hiyo.wallet.ad.appopen.a c;
    private boolean d;
    private boolean f;

    @NotNull
    private final j g;

    public static final class a implements com.yy.socialplatformbase.callback.c {
        final /* synthetic */ int a;
        final /* synthetic */ AppOpenAdService b;
        final /* synthetic */ Function0<Unit> c;

        a(int r1, AppOpenAdService r2, Function0<Unit> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void a() {
            com.yy.socialplatformbase.callback.b.i(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void b(com.yy.socialplatformbase.data.a r1) {
            com.yy.socialplatformbase.callback.b.k(this, r1);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void c(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.d(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void d() {
            com.yy.socialplatformbase.callback.b.e(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void e(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.f(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void f(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.h(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ Map g() {
            return com.yy.socialplatformbase.callback.b.c(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void h() {
            com.yy.socialplatformbase.callback.b.n(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ String i() {
            return com.yy.socialplatformbase.callback.b.b(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void j() {
            com.yy.socialplatformbase.callback.b.o(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void k(com.yy.socialplatformbase.data.a r1) {
            com.yy.socialplatformbase.callback.b.g(this, r1);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ int l() {
            return com.yy.socialplatformbase.callback.b.a(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void m() {
            com.yy.socialplatformbase.callback.b.m(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void n(@NotNull com.yy.socialplatformbase.data.a r12) {
            Intrinsics.checkNotNullParameter(r12, "adEntity");
            m.l("FTAdv.AppOpenAdService", "cacheNextAd, onAdLoadSuccess, adId = " + this.a + ", adEntity = " + r12, new Object[0]);
            AppOpenAdService.i(this.b, new com.yy.hiyo.wallet.ad.appopen.a(this.a, true, r12, 0, 8, null));
            AppOpenAdService.l(this.b, false);
            this.c.invoke();
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onAdClicked() {
            com.yy.socialplatformbase.callback.b.j(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r9, @Nullable String r10) {
            m.d("FTAdv.AppOpenAdService", "cacheNextAd, onError, adId = " + this.a + ", code = " + r9 + ", error = " + r10, new Object[0]);
            AppOpenAdService.l(this.b, false);
            if (r9 != 100000007) goto L5;
            AppOpenAdService.i(this.b, new com.yy.hiyo.wallet.ad.appopen.a(this.a, true, null, 0, 8, null));
        L5:
            this.c.invoke();
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onInterstitialDismissed() {
            com.yy.socialplatformbase.callback.b.l(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onRewardedVideoClosed() {
            com.yy.socialplatformbase.callback.b.p(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onRewardedVideoCompleted() {
            com.yy.socialplatformbase.callback.b.q(this);
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ AppOpenAdService a;

        public b(AppOpenAdService r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.y().setWaitToShow(false);
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.socialplatformbase.callback.c {
        final /* synthetic */ AppOpenAdService a;
        final /* synthetic */ FrameLayout b;
        final /* synthetic */ int c;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ AppOpenAdService b;

            public a(int r1, AppOpenAdService r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Lifecycle.State r0 = com.yy.hiyo.mvp.base.c.b.a().getLifecycle().b();
                Intrinsics.checkNotNullExpressionValue(r0, "AppLifeCycleOwner.get().lifecycle.currentState");
                StringBuilder r1 = new StringBuilder();
                r1.append("onAdClickClose, delay, ");
                r1.append(this.a);
                r1.append(", state = ");
                r1.append(r0);
                r1.append(", AppWakeState.foreground ");
                AppWakeStat r2 = AppWakeStat.a;
                r1.append(r2.s());
                m.l("FTAdv.AppOpenAdService", r1.toString(), new Object[0]);
                if (r2.s() == false) goto L6;
                AppOpenAdService.h(this.b, false);
                return;
            }
        }

        c(AppOpenAdService r1, FrameLayout r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void a() {
            com.yy.socialplatformbase.callback.b.i(this);
            FrameLayout r0 = this.b;
            if (r0.getParent() != null) goto L5;
        L13:
            u.X(new a(this.c, this.a), 2000);
            return;
        L5:
            if ((r0.getParent() instanceof ViewGroup) == false) goto L13;
            ViewParent r1 = r0.getParent();     // Catch: Exception -> L8
            Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
            ((ViewGroup) r1).removeView(r0);     // Catch: Exception -> L8
        L8:
            e = move-exception;
            m.e("removeSelfFromParent", e);
            if (g.f == false) goto L13;
            throw e;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void b(com.yy.socialplatformbase.data.a r1) {
            com.yy.socialplatformbase.callback.b.k(this, r1);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void c(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.d(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void d() {
            com.yy.socialplatformbase.callback.b.e(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void e(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.f(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void f(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.h(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ Map g() {
            return com.yy.socialplatformbase.callback.b.c(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void h() {
            com.yy.socialplatformbase.callback.b.n(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ String i() {
            return com.yy.socialplatformbase.callback.b.b(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void j() {
            com.yy.socialplatformbase.callback.b.o(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void k(com.yy.socialplatformbase.data.a r1) {
            com.yy.socialplatformbase.callback.b.g(this, r1);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ int l() {
            return com.yy.socialplatformbase.callback.b.a(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void m() {
            com.yy.socialplatformbase.callback.b.m(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void n(@NotNull com.yy.socialplatformbase.data.a r2) {
            Intrinsics.checkNotNullParameter(r2, "adEntity");
            AppOpenAdService.e(this.a).addView(this.b);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onAdClicked() {
            com.yy.socialplatformbase.callback.b.j(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r2, @Nullable String r3) {
            FrameLayout r4 = this.b;
            if (r4.getParent() != null) goto L5;
            return;
        L5:
            if ((r4.getParent() instanceof ViewGroup) == false) goto L16;
            ViewParent r5 = r4.getParent();     // Catch: Exception -> L8
            Intrinsics.f(r5, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
            ((ViewGroup) r5).removeView(r4);     // Catch: Exception -> L8
            return;
        L8:
            e = move-exception;
            m.e("removeSelfFromParent", e);
            if (g.f == false) goto L18;
            throw e;
        L18:
            return;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onInterstitialDismissed() {
            com.yy.socialplatformbase.callback.b.l(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onRewardedVideoClosed() {
            com.yy.socialplatformbase.callback.b.p(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onRewardedVideoCompleted() {
            com.yy.socialplatformbase.callback.b.q(this);
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ AppOpenAdService a;

        public d(AppOpenAdService r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AppOpenAdService.f(this.a);
        }
    }

    public AppOpenAdService() {
        this.a = new AppOpenAdModuleData();
        this.b = new AppOpenAdRecord();
        this.c = new com.yy.hiyo.wallet.ad.appopen.a(0, false, null, 0, 8, null);
        this.g = k.b(AppOpenAdService$adService$2.INSTANCE);
        u.X(new d(this), 20000);
    }

    private final void A(int r13) {
        AdStatisHelper.p(r13, com.yy.hiyo.wallet.ad.a.d().b(r13), AdConfigureManager.INSTANCE.getLocalAdPlacementMap().get(Integer.valueOf(r13)), "openad_hot_noshow_nocache", "", 0, 0, j0.e(o.a("window", v())), null);
    }

    private final boolean C(int r9) {
        StringBuilder r0 = new StringBuilder();
        r0.append("isAdIntervalValid, adId = ");
        r0.append(r9);
        r0.append(", adRecord = ");
        r0.append(this.b.d().getRecord(r9));
        r0.append(", bossConfig = ");
        Iterator<T> r1 = u().a().iterator();
    L3:
        Object r3 = null;
        if (r1.hasNext() == false) goto L11;
        Object r2 = r1.next();
        if (((com.yy.appbase.unifyconfig.config.i) r2).a() != r9) goto L8;
        boolean r6 = true;
    L9:
        if (r6 == false) goto L3;
    L12:
        r0.append(r2);
        r0.append(",now ");
        r0.append(System.currentTimeMillis());
        m.l("FTAdv.AppOpenAdService", r0.toString(), new Object[0]);
        Record r4 = this.b.d().getRecord(r9);
        Iterator<T> r5 = u().a().iterator();
    L14:
        if (r5.hasNext() == false) goto L21;
        Object r7 = r5.next();
        if (((com.yy.appbase.unifyconfig.config.i) r7).a() != r9) goto L18;
        boolean r8 = true;
    L19:
        if (r8 == false) goto L14;
        r3 = r7;
        goto L21
    L18:
        r8 = false;
    L21:
        com.yy.appbase.unifyconfig.config.i r10 = (com.yy.appbase.unifyconfig.config.i) r3;
        if (r10 != null) goto L25;
        return false;
    L25:
        if ((System.currentTimeMillis() - r4.getShowAt()) > (r10.c() * 1000)) goto L39;
        return false;
    L39:
        return true;
    L8:
        r6 = false;
        goto L9
    L11:
        r2 = null;
        goto L12
    }

    private final void D() {
        m.l("FTAdv.AppOpenAdService", "observeAppBackgroundEvent", new Object[0]);
        w.h().getLifecycle().a(new AppOpenAdService$observeAppBackgroundEvent$1(this));
    }

    private final void H(int r5) {
        m.l("FTAdv.AppOpenAdService", "showAd, ad = " + r5, new Object[0]);
        this.f = true;
        y().setWaitToShow(true);
        FrameLayout r0 = new FrameLayout(x().getContext());
        r0.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        t().b4(r5, r0, AdvertiseType.AppOpen.type, new c(this, r0, r5));
        this.b.h(r5);
        u.X(new b(this), 10000);
    }

    public static final /* synthetic */ void b(AppOpenAdService r0, Function0 r1) {
        r0.n(r1);
    }

    public static final /* synthetic */ r c(AppOpenAdService r0) {
        return r0.u();
    }

    public static final /* synthetic */ com.yy.hiyo.wallet.ad.appopen.a d(AppOpenAdService r0) {
        return r0.c;
    }

    public static final /* synthetic */ ViewGroup e(AppOpenAdService r0) {
        return r0.x();
    }

    public static final /* synthetic */ void f(AppOpenAdService r0) {
        r0.D();
    }

    public static final /* synthetic */ void h(AppOpenAdService r0, boolean r1) {
        r0.f = r1;
    }

    public static final /* synthetic */ void i(AppOpenAdService r0, com.yy.hiyo.wallet.ad.appopen.a r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void l(AppOpenAdService r0, boolean r1) {
        r0.d = r1;
    }

    private final void n(Function0<Unit> r13) {
        m.l("FTAdv.AppOpenAdService", "afterBossUpdate, call next", new Object[0]);
        int r1 = s();
        if (r1 > 0) goto L7;
        m.w("FTAdv.AppOpenAdService", "cacheNextAd, no ad id", new Object[0]);
        r13.invoke();
        return;
    L7:
        if (r1 != this.c.a()) goto L11;
        if (this.c.c() == false) goto L11;
    L12:
        m.w("FTAdv.AppOpenAdService", "cacheNextAd, cacheAd = " + this.c + ", isRequesting = " + this.d + ", firstAd " + r1, new Object[0]);
        r13.invoke();
        return;
    L11:
        if (this.d == true) goto L12;
        m.l("FTAdv.AppOpenAdService", "cacheNextAd, adId = " + r1, new Object[0]);
        this.d = true;
        this.c = new com.yy.hiyo.wallet.ad.appopen.a(r1, false, null, 0, 8, null);
        t().el(r1, AdvertiseType.AppOpen.type, new a(r1, this, r13));
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void p(AppOpenAdService r0, Function0 r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = AppOpenAdService$cacheNextAd$1.INSTANCE;
    L5:
        r0.n(r1);
    }

    private final boolean q(com.yy.appbase.unifyconfig.config.i r5) {
        if (this.b.d().getRecord(r5.a()).getCount() >= r5.b()) goto L5;
        boolean r0 = true;
    L6:
        m.l("FTAdv.AppOpenAdService", "canShowAd = " + r0 + ", item = " + r5 + ", record " + this.b.d().getRecord(r5.a()), new Object[0]);
        return r0;
    L5:
        r0 = false;
        goto L6
    }

    private final int s() {
        if (this.b.d().getTotalCount() < u().d()) goto L7;
        m.w("FTAdv.AppOpenAdService", "findFirstAdId, totalCount = " + this.b.d().getTotalCount() + ", maxShowCount = " + u().d(), new Object[0]);
        return 0;
    L7:
        if (this.b.d().getMyTotalCount() < u().e()) goto L10;
        m.w("FTAdv.AppOpenAdService", "findFirstAdId, myTotalCount = " + this.b.d().getMyTotalCount() + ", maxShowCountPerUser = " + u().e(), new Object[0]);
        return 0;
    L10:
        Iterator<T> r0 = u().a().iterator();
    L12:
        if (r0.hasNext() == false) goto L16;
        Object r1 = r0.next();
        if (q((com.yy.appbase.unifyconfig.config.i) r1) == false) goto L12;
    L17:
        com.yy.appbase.unifyconfig.config.i r2 = (com.yy.appbase.unifyconfig.config.i) r1;
        if (r2 != null) goto L20;
        return 0;
    L20:
        return r2.a();
    L16:
        r1 = null;
        goto L17
    }

    private final h t() {
        return (h) this.g.getValue();
    }

    private final r u() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.APP_OPEN_AD);
        if ((r0 instanceof q) == false) goto L5;
        q r1 = (q) r0;
    L6:
        if (r1 == null) goto L10;
        r r2 = r1.a();
        if (r2 == null) goto L10;
        return r2;
    L10:
        return new r();
    L5:
        r1 = null;
        goto L6
    }

    private final String v() {
        String r0 = ((com.yy.appbase.service.h) ServiceManagerProxy.getService(com.yy.appbase.service.h.class)).mN().k2().f().getName();
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    private final ViewGroup x() {
        ViewGroup r0 = ((com.yy.appbase.service.h) ServiceManagerProxy.getService(com.yy.appbase.service.h.class)).mN().k2().f().getBaseLayer();
        Intrinsics.checkNotNullExpressionValue(r0, "serviceOf<IBaseEnvServic…r.currentWindow.baseLayer");
        return r0;
    }

    private final void z(int r13) {
        AdStatisHelper.p(r13, com.yy.hiyo.wallet.ad.a.d().b(r13), ((h) ServiceManagerProxy.getService(h.class)).se(r13), "openad_hot_noshow_cached", "", 0, 0, j0.e(o.a("window", v())), null);
    }

    public final void E() {
        m.l("FTAdv.AppOpenAdService", "onBackFromBackground cacheAd " + this.c + ", isAdShowing " + this.f, new Object[0]);
        if (u().c().contains(v()) == true) goto L8;
        m.w("FTAdv.AppOpenAdService", "onBackFromBackground, 当前窗口不支持开屏广告", new Object[0]);
        if (this.c.c() == false) goto L25;
        z(this.c.a());
        return;
    L25:
        return;
    L8:
        StringBuilder r0 = new StringBuilder();
        r0.append("onBackFromBackground, DeepLinkService.getDeepLink() = ");
        DeepLinkService r2 = DeepLinkService.a;
        r0.append(r2.o());
        m.l("FTAdv.AppOpenAdService", r0.toString(), new Object[0]);
        if (r2.o() == null) goto L13;
        m.w("FTAdv.AppOpenAdService", "onBackFromBackground, 有 deeplink，不显示开屏广告", new Object[0]);
        return;
    L13:
        if (this.c.c() == true) goto L17;
        m.w("FTAdv.AppOpenAdService", "onBackFromBackground, 没有缓存的广告", new Object[0]);
        A(this.c.a());
        return;
    L17:
        if (this.f == false) goto L21;
        m.w("FTAdv.AppOpenAdService", "onBackFromBackground, 广告正在显示", new Object[0]);
        return;
    L21:
        if (C(this.c.a()) == false) goto L23;
        H(this.c.a());
        this.c = new com.yy.hiyo.wallet.ad.appopen.a(0, false, null, 0, 8, null);
        return;
    L23:
        m.w("FTAdv.AppOpenAdService", "onBackFromBackground, 广告间隔不满足", new Object[0]);
    }

    @Override // com.yy.appbase.service.x
    public /* bridge */ /* synthetic */ e M() {
        return y();
    }

    @NotNull
    public AppOpenAdModuleData y() {
        return this.a;
    }
}
