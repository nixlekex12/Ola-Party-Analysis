package com.yy.socialplatform.platform.google.ad.appopen;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.h;
import com.yy.base.env.l;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.wallet.base.i;
import com.yy.socialplatform.platform.appsflyer.AppsFlyerAdRevenueManager;
import com.yy.socialplatform.platform.google.ad.GoogleAdHelperKt;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class GoogleAppOpenAdManager {

    @NotNull
    public static final GoogleAppOpenAdManager a = null;

    @Nullable
    private static com.yy.socialplatform.platform.google.ad.appopen.a b;
    private static long c;
    private static boolean d;
    private static boolean e;

    @NotNull
    private static final List<Pair<Function1<com.yy.socialplatform.platform.google.ad.appopen.a, Unit>, Function1<LoadAdError, Unit>>> f = null;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ com.yy.socialplatformbase.callback.c a;

        public a(com.yy.socialplatformbase.callback.c r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.socialplatformbase.callback.c r0 = this.a;
            if (r0 == null) goto L6;
            r0.d();
            return;
        }
    }

    public static final class b extends FullScreenContentCallback {
        private long a;
        final /* synthetic */ com.yy.socialplatformbase.callback.c b;
        final /* synthetic */ long c;
        final /* synthetic */ com.yy.socialplatform.platform.google.ad.appopen.a d;
        final /* synthetic */ com.yy.socialplatformbase.data.a e;

        b(com.yy.socialplatformbase.callback.c r1, long r2, com.yy.socialplatform.platform.google.ad.appopen.a r4, com.yy.socialplatformbase.data.a r5) {
            this.b = r1;
            this.c = r2;
            this.d = r4;
            this.e = r5;
            this.a = System.currentTimeMillis();
        }

        private final void a() {
            GoogleAppOpenAdManager.i(null);
            GoogleAppOpenAdManager.h(false);
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdClicked() {
            super.onAdClicked();
            GoogleAppOpenAdManager.f(GoogleAppOpenAdManager.a, true);
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 == null) goto L6;
            r0.onAdClicked();
            return;
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdDismissedFullScreenContent() {
            super.onAdDismissedFullScreenContent();
            a();
            GoogleAppOpenAdManager.f(GoogleAppOpenAdManager.a, true);
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 == null) goto L5;
            r0.a();
        L5:
            com.yy.socialplatformbase.callback.c r1 = this.b;
            if (r1 == null) goto L9;
            r1.f(this.a, System.currentTimeMillis());
            return;
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdFailedToShowFullScreenContent(@NotNull AdError r3) {
            Intrinsics.checkNotNullParameter(r3, "p0");
            super.onAdFailedToShowFullScreenContent(r3);
            a();
            GoogleAppOpenAdManager.f(GoogleAppOpenAdManager.a, false);
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 == null) goto L6;
            r0.onError(r3.getCode(), r3.getMessage());
            return;
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdShowedFullScreenContent() {
            super.onAdShowedFullScreenContent();
            m.l("FTAdvGoogle.GoogleAppOpenAdManager", "onAdShowedFullScreenContent " + (System.currentTimeMillis() - this.c) + " ms", new Object[0]);
            GoogleAppOpenAdManager r0 = GoogleAppOpenAdManager.a;
            GoogleAppOpenAdManager.f(r0, true);
            com.yy.socialplatformbase.callback.c r1 = this.b;
            if (r1 == null) goto L5;
            r1.h();
        L5:
            this.a = System.currentTimeMillis();
            if (GoogleAppOpenAdManager.e(r0) == false) goto L10;
            com.yy.socialplatformbase.callback.c r2 = this.b;
            if (r2 == null) goto L13;
            r2.e(this.d.b(), System.currentTimeMillis());
        L13:
            a();
            return;
        L10:
            com.yy.socialplatformbase.callback.c r3 = this.b;
            if (r3 == null) goto L13;
            r3.k(this.e);
            goto L13
        }
    }

    static {
        a = new GoogleAppOpenAdManager();
        f = new ArrayList();
    }

    private GoogleAppOpenAdManager() {
    }

    public static /* synthetic */ void a(com.yy.socialplatformbase.data.a r0, com.yy.socialplatform.platform.google.ad.appopen.a r1, AdValue r2) {
        w(r0, r1, r2);
    }

    public static final /* synthetic */ com.yy.socialplatform.platform.google.ad.appopen.a b() {
        return b;
    }

    public static final /* synthetic */ List c() {
        return f;
    }

    public static final /* synthetic */ boolean d() {
        return e;
    }

    public static final /* synthetic */ boolean e(GoogleAppOpenAdManager r0) {
        return r0.o();
    }

    public static final /* synthetic */ void f(GoogleAppOpenAdManager r0, boolean r1) {
        r0.r(r1);
    }

    public static final /* synthetic */ void g(boolean r0) {
        e = r0;
    }

    public static final /* synthetic */ void h(boolean r0) {
        d = r0;
    }

    public static final /* synthetic */ void i(com.yy.socialplatform.platform.google.ad.appopen.a r0) {
        b = r0;
    }

    public static final /* synthetic */ void j(long r0) {
        c = r0;
    }

    public static final /* synthetic */ void k(GoogleAppOpenAdManager r0, com.yy.socialplatform.platform.google.ad.appopen.a r1, com.yy.socialplatformbase.callback.c r2) {
        r0.v(r1, r2);
    }

    public static /* synthetic */ void m(GoogleAppOpenAdManager r0, String r1, com.yy.socialplatformbase.callback.a r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        r0.l(r1, r2);
    }

    private final boolean n(String r5) {
        com.yy.socialplatform.platform.google.ad.appopen.a r0 = b;
        if (r0 == null) goto L9;
        Intrinsics.e(r0);
        if (Intrinsics.c(r0.c(), r5) == false) goto L9;
        if ((System.currentTimeMillis() - c) >= 14400000) goto L9;
        return true;
    L9:
        return false;
    }

    private final boolean o() {
        return ((i) ServiceManagerProxy.getService(i.class)).M().isColdStart();
    }

    private final boolean p() {
        return !l.E;
    }

    private final boolean q() {
        if (ServiceManagerProxy.e() == false) goto L9;
        c0 r1 = ServiceManagerProxy.d();
        Intrinsics.e(r1);
        if (r1.b(i.class) == false) goto L9;
        if (((i) ServiceManagerProxy.getService(i.class)).M().isWaitToShow() == false) goto L9;
        return true;
    L9:
        return false;
    }

    private final void r(boolean r5) {
        m.l("FTAdvGoogle.GoogleAppOpenAdManager", "notifyShowed " + r5, new Object[0]);
        z.i().l(y.b(com.yy.appbase.notify.a.c1, j0.k(new Pair[]{o.a("isSuccess", Boolean.valueOf(r5)), o.a("platformId", 6)})));
    }

    private final void t(final Context r2, final String r3, final Function1<? super com.yy.socialplatform.platform.google.ad.appopen.a, Unit> r4, final Function1<? super LoadAdError, Unit> r5) {
        k.w(this, new GoogleAppOpenAdManager$requestAd$1(r4, r5, r3, r2));
    }

    private final void v(final com.yy.socialplatform.platform.google.ad.appopen.a r12, com.yy.socialplatformbase.callback.c r13) {
        m.l("FTAdvGoogle.GoogleAppOpenAdManager", "showOpenAd " + r12 + ", isAdShowing " + d + ", isHomeShowed " + p() + ", isWaitToShowFromBackground " + q(), new Object[0]);
        long r6 = System.currentTimeMillis();
        if (d == false) goto L6;
        return;
    L6:
        if (p() == true) goto L8;
    L19:
        d = true;
        FragmentActivity r1 = ((h) ServiceManagerProxy.getService(h.class)).mN().getActivity();
        final com.yy.socialplatformbase.data.a r2 = new com.yy.socialplatformbase.data.a(r12.c(), r12);
        r12.a().setFullScreenContentCallback(new b(r13, r6, r12, r2));
        r2.l(true);
        r12.a().setOnPaidEventListener(new com.yy.socialplatform.platform.google.ad.appopen.b(r2, r12));
        r12.a().show(r1);
        return;
    L8:
        if (q() == true) goto L19;
        m.d("FTAdvGoogle.GoogleAppOpenAdManager", "showOpenAd home showed, return", new Object[0]);
        r(false);
        if (o() == false) goto L13;
        if (r13 == null) goto L13;
        r13.c(r12.b(), System.currentTimeMillis());
    L13:
        if (r13 == null) goto L16;
        r13.onError(100000014, "home is showed");
    L16:
        if (g.f == false) goto L21;
        ToastUtils.n(g.b, "Dev:首页已经显示，不显示开屏");
        return;
    }

    private static final void w(com.yy.socialplatformbase.data.a r2, final com.yy.socialplatform.platform.google.ad.appopen.a r3, final AdValue r4) {
        Intrinsics.checkNotNullParameter(r2, "$adEntity");
        Intrinsics.checkNotNullParameter(r3, "$ad");
        Intrinsics.checkNotNullParameter(r4, "adValue");
        AppsFlyerAdRevenueManager.a.c(new GoogleAppOpenAdManager$showOpenAd$2$1(r3, r4));
        GoogleAdHelperKt.a(r4, r2, r3.a().getResponseInfo());
    }

    public final void l(@NotNull String r6, @Nullable final com.yy.socialplatformbase.callback.a r7) {
        Intrinsics.checkNotNullParameter(r6, "placementId");
        m.l("FTAdvGoogle.GoogleAppOpenAdManager", "cacheAd isAdRequesting " + e, new Object[0]);
        if (n(r6) == false) goto L9;
        m.l("FTAdvGoogle.GoogleAppOpenAdManager", "cacheAd ad available " + b, new Object[0]);
        if (r7 == null) goto L19;
        com.yy.socialplatform.platform.google.ad.appopen.a r1 = b;
        Intrinsics.e(r1);
        r7.n(new com.yy.socialplatformbase.data.a(r6, r1));
        return;
    L19:
        return;
    L9:
        if (d == false) goto L11;
    L15:
        m.l("FTAdvGoogle.GoogleAppOpenAdManager", "cacheAd isAdShowing " + d + " isAdRequesting " + e, new Object[0]);
        if (r7 == null) goto L20;
        r7.onError(-1, "cacheAd isAdShowing " + d + " isAdRequesting " + e);
        return;
    L20:
        return;
    L11:
        if (e == true) goto L15;
        Context r0 = g.b;
        Intrinsics.checkNotNullExpressionValue(r0, "sApplicationContext");
        t(r0, r6, new GoogleAppOpenAdManager$cacheAd$1(r6, r7), new GoogleAppOpenAdManager$cacheAd$2(r7));
    }

    public final void s() {
        String r0 = d1.p("google_app_open_placement_id", "");
        m.l("FTAdvGoogle.GoogleAppOpenAdManager", "preCacheAd id:" + r0, new Object[0]);
        if (CommonExtensionsKt.k(r0) == false) goto L6;
        Intrinsics.checkNotNullExpressionValue(r0, "placementId");
        m(this, r0, null, 2, null);
        return;
    }

    public final void u(@NotNull String r4, @NotNull Context r5, @Nullable final com.yy.socialplatformbase.callback.c r6) {
        Intrinsics.checkNotNullParameter(r4, "placementId");
        Intrinsics.checkNotNullParameter(r5, "context");
        m.l("FTAdvGoogle.GoogleAppOpenAdManager", "showAd isAdRequesting " + e + ", isAdShowing:" + d + ", ad " + b, new Object[0]);
        if (n(r4) == false) goto L5;
        com.yy.socialplatform.platform.google.ad.appopen.a r7 = b;
        Intrinsics.e(r7);
        v(r7, r6);
    L7:
        if (o() == false) goto L10;
        u.X(new a(r6), 0);
        return;
    L10:
        return;
    L5:
        t(r5, r4, new GoogleAppOpenAdManager$showAd$1(r6), GoogleAppOpenAdManager$showAd$2.INSTANCE);
        goto L7
    }
}
