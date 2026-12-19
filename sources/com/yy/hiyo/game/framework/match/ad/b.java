package com.yy.hiyo.game.framework.match.ad;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.abtest.ABConfig;
import com.yy.appbase.abtest.i;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.GameLoadingNativeAdData;
import com.yy.appbase.unifyconfig.config.n4;
import com.yy.base.logger.m;
import com.yy.base.utils.a1;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.socialplatformbase.callback.c;
import com.yy.socialplatformbase.callback.d;
import com.yy.socialplatformbase.data.AdShowConfigData;
import com.yy.socialplatformbase.data.AdvertiseType;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import kotlin.text.h;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class b {

    public static final class a implements c {
        final /* synthetic */ Function0<Unit> a;
        final /* synthetic */ Function0<Unit> b;

        a(Function0<Unit> r1, Function0<Unit> r2) {
            this.a = r1;
            this.b = r2;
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
        public void n(@Nullable com.yy.socialplatformbase.data.a r3) {
            m.l("MatchGameNativeAdService", "requestAd success: " + r3, new Object[0]);
            this.a.invoke();
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onAdClicked() {
            com.yy.socialplatformbase.callback.b.j(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r6, @Nullable String r7) {
            d.a(this, r6, r7);
            if (r6 != 100000007) goto L5;
            m.l("MatchGameNativeAdService", "requestAd error: " + r6 + ", " + r7 + ", but not expired, so onSuccess", new Object[0]);
            Function0<Unit> r8 = this.a;
        L6:
            r8.invoke();
            return;
        L5:
            m.d("MatchGameNativeAdService", "requestAd error: " + r6 + ", " + r7, new Object[0]);
            r8 = this.b;
            goto L6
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

    /* JADX INFO: renamed from: com.yy.hiyo.game.framework.match.ad.b$b, reason: collision with other inner class name */
    public static final class C1833b implements c {
        final /* synthetic */ Function0<Unit> a;
        final /* synthetic */ Function0<Unit> b;

        C1833b(Function0<Unit> r1, Function0<Unit> r2) {
            this.a = r1;
            this.b = r2;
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
        public void n(@Nullable com.yy.socialplatformbase.data.a r3) {
            m.l("MatchGameNativeAdService", "showAd success: " + r3, new Object[0]);
            this.a.invoke();
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onAdClicked() {
            com.yy.socialplatformbase.callback.b.j(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r3, @Nullable String r4) {
            d.a(this, r3, r4);
            m.l("MatchGameNativeAdService", "showAd error: " + r3 + ", " + r4, new Object[0]);
            this.b.invoke();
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

    public static final /* synthetic */ FrameLayout a(ViewGroup r0) {
        return f(r0);
    }

    public static final /* synthetic */ com.yy.hiyo.game.framework.match.ad.a b(boolean r0) {
        return h(r0);
    }

    public static final /* synthetic */ void c(int r0, Function0 r1, Function0 r2) {
        i(r0, r1, r2);
    }

    public static final /* synthetic */ void d(int r0, List r1, ViewGroup r2, Function0 r3, Function0 r4) {
        j(r0, r1, r2, r3, r4);
    }

    public static final /* synthetic */ void e(com.yy.hiyo.game.framework.match.ad.a r0, long r1, long r3, boolean r5) {
        k(r0, r1, r3, r5);
    }

    private static final FrameLayout f(ViewGroup r5) {
        StringBuilder r0 = new StringBuilder();
        r0.append("addViewContainer, LANDSCAPE ");
        if (a1.h() != 2) goto L5;
        boolean r1 = true;
    L6:
        r0.append(r1);
        r0.append(",screen{width:");
        r0.append(w0.i());
        r0.append(" x height:");
        r0.append(w0.f());
        r0.append('}');
        m.l("MatchGameNativeAdService", r0.toString(), new Object[0]);
        int r2 = Math.min(w0.i(), w0.f());
        FrameLayout r3 = new FrameLayout(r5.getContext());
        RelativeLayout.LayoutParams r4 = new RelativeLayout.LayoutParams(r2, -2);
        r4.addRule(12);
        r4.addRule(14);
        r4.alignWithParent = true;
        r5.addView(r3, r4);
        return r3;
    L5:
        r1 = false;
        goto L6
    }

    private static final Pair<Boolean, Long> g(com.yy.hiyo.game.framework.match.ad.a r16, long r17, long r19, boolean r21) {
        String r6 = d1.p("game_load_native_ad_show_count." + r17 + '.' + r16.a() + '.' + r21, "0|0");
        Intrinsics.checkNotNullExpressionValue(r6, "getStringValue(\"$KEY_AD_….$adId.$isPkGame\", \"0|0\")");
        List r4 = h.J0(r6, new String[]{HiAnalyticsConstant.REPORT_VAL_SEPARATOR}, false, 0, 6, null);
        boolean r5 = false;
        String r7 = (String) r.k0(r4, 0);
        long r8 = 0;
        if (r7 == null) goto L5;
        long r9 = Long.parseLong(r7);
    L6:
        String r10 = (String) r.k0(r4, 1);
        if (r10 == null) goto L9;
        long r11 = Long.parseLong(r10);
    L10:
        long r13 = TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis());
        m.l("MatchGameNativeAdService", "canShowToday: uid " + r17 + ", day " + r9 + ", count " + r11 + "; today " + r13 + ", maxCount " + r19 + ", " + r16, new Object[0]);
        if (r9 == r13) goto L13;
    L15:
        Boolean r1 = Boolean.valueOf(!r5);
        if (r9 != r13) goto L19;
        r8 = r11;
    L19:
        return o.a(r1, Long.valueOf(r8));
    L13:
        if (r11 < r19) goto L15;
        r5 = true;
        goto L15
    L9:
        r11 = 0;
        goto L10
    L5:
        r9 = 0;
        goto L6
    }

    private static final com.yy.hiyo.game.framework.match.ad.a h(boolean r11) {
        ABConfig<i> r1 = com.yy.appbase.abtest.newab.d.m0;
        m.l("MatchGameNativeAdService", "initBannerAd %s", new Object[]{r1});
        if (r1.matchB() == true) goto L6;
        m.l("MatchGameNativeAdService", "initBannerAd not match AB test B", new Object[0]);
        return null;
    L6:
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GAME_LOADING_NATIVE_AD);
        if ((r0 instanceof n4) == false) goto L9;
        n4 r2 = (n4) r0;
    L10:
        if (r2 == null) goto L19;
        GameLoadingNativeAdData r3 = r2.a(r11);
        if (r3 == null) goto L21;
        com.yy.hiyo.game.framework.match.ad.a r10 = new com.yy.hiyo.game.framework.match.ad.a(r3.getAd_id(), r3);
        Pair<Boolean, Long> r12 = g(r10, com.yy.appbase.account.b.n(), r10.b().getMaxShowPerDay(), r11);
        boolean r4 = r12.component1().booleanValue();
        long r5 = r12.component2().longValue();
        if (r4 == false) goto L17;
        r10.d(r5);
        return r10;
    L17:
        m.l("MatchGameNativeAdService", "initBannerAd can not show, " + r10, new Object[0]);
        return null;
    L21:
        return null;
    L19:
        return null;
    L9:
        r2 = null;
        goto L10
    }

    private static final void i(int r3, Function0<Unit> r4, Function0<Unit> r5) {
        m.l("MatchGameNativeAdService", "requestAd: " + r3, new Object[0]);
        ((com.yy.hiyo.wallet.base.h) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.h.class)).el(r3, AdvertiseType.nativeAd.type, new a(r4, r5));
    }

    private static final void j(int r7, List<String> r8, ViewGroup r9, Function0<Unit> r10, Function0<Unit> r11) {
        r9.setTag("GAME_LOADING_BANNER");
        AdShowConfigData r6 = new AdShowConfigData();
        r6.setBannerType(4);
        r6.setUrls(r8);
        ((com.yy.hiyo.wallet.base.h) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.h.class)).xc(r7, r9, new C1833b(r10, r11), false, r6);
    }

    private static final void k(com.yy.hiyo.game.framework.match.ad.a r5, long r6, long r8, boolean r10) {
        long r0 = TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis());
        String r11 = "game_load_native_ad_show_count." + r6 + '.' + r5.a() + '.' + r10;
        StringBuilder r2 = new StringBuilder();
        r2.append(r0);
        r2.append('|');
        r2.append(r8);
        d1.y(r11, r2.toString());
        m.l("MatchGameNativeAdService", "updateShowCount: uid " + r6 + ", today|count=" + r0 + '|' + r8 + ", " + r5, new Object[0]);
    }
}
