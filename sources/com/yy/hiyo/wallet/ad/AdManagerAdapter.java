package com.yy.hiyo.wallet.ad;

import android.view.ViewGroup;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.wallet.ad.v3.AdManagerV3;
import com.yy.socialplatformbase.data.AdShowConfigData;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.matrix.advert.api.admin.CacheTimingType;
import net.matrix.advert.api.mgr.AdLocationStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class AdManagerAdapter {

    @NotNull
    public static final AdManagerAdapter a = null;

    @NotNull
    private static final AdManagerV3 b = null;

    @NotNull
    private static final AdManager c = null;

    public static final class a extends n {
        final /* synthetic */ int b;
        final /* synthetic */ Function0<Unit> c;

        a(com.yy.socialplatformbase.callback.c r1, int r2, Function0<Unit> r3) {
            this.b = r2;
            this.c = r3;
            super(r1);
        }

        @Override // com.yy.hiyo.wallet.ad.n, com.yy.socialplatformbase.callback.e
        public void onError(int r2, @Nullable String r3) {
            if (r2 != 10086) goto L5;
            this.c.invoke();
            return;
        L5:
            super.onError(r2, r3);
        }
    }

    public static final class b implements com.yy.socialplatformbase.callback.c {
        final /* synthetic */ int a;
        final /* synthetic */ Function0<Unit> b;

        b(int r1, Function0<Unit> r2) {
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
        public void n(@Nullable com.yy.socialplatformbase.data.a r1) {
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onAdClicked() {
            com.yy.socialplatformbase.callback.b.j(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r1, @Nullable String r2) {
            if (r1 != 10086) goto L6;
            this.b.invoke();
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

    static {
        a = new AdManagerAdapter();
        b = new AdManagerV3();
        c = AdManager.INSTANCE;
    }

    private AdManagerAdapter() {
    }

    private final void d(int r2, String r3) {
        com.yy.socialplatformbase.a r4 = com.yy.socialplatformbase.c.c().d(r2);
        if (r4 == null) goto L6;
        r4.c(r3);
        return;
    }

    private final com.yy.socialplatformbase.callback.c m(int r2, com.yy.socialplatformbase.callback.c r3, Function0<Unit> r4) {
        if (r3 == null) goto L5;
        return new a(r3, r2, r4);
    L5:
        return new b(r2, r4);
    }

    private final void q(int r2, String r3) {
        com.yy.socialplatformbase.a r4 = com.yy.socialplatformbase.c.c().d(r2);
        if (r4 == null) goto L6;
        r4.x(r3);
        return;
    }

    private final void t(int r2, String r3) {
        com.yy.socialplatformbase.a r4 = com.yy.socialplatformbase.c.c().d(r2);
        if (r4 == null) goto L6;
        r4.y(r3);
        return;
    }

    public final void a(final int r9, final int r10, final boolean r11, final boolean r12, @Nullable final com.yy.socialplatformbase.callback.c r13) {
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == false) goto L5;
        b.r(r9, r10, r11, r12, m(r9, r13, new AdManagerAdapter$cacheAd$1(r9, r10, r11, r12, r13)));
        return;
    L5:
        if (com.yy.base.g.f == false) goto L7;
        ToastUtils.q(com.yy.base.g.b, "Network unavailable", 0);
    L7:
        if (r13 == null) goto L9;
        r13.onError(100000013, "no network");
    L9:
        com.yy.base.featurelog.d.b("FTAdv.AdManagerAdapter", "AdManager no network localAdId=%d", new Object[]{Integer.valueOf(r9)});
    }

    public final void b() {
        c.clearAdCache();
        b.w();
    }

    public final void c(int r4) {
        if (b.x(r4) != null) goto L8;
        com.yy.hiyo.wallet.base.bean.a r5 = c.getAdConfigBeanByLocalAdId(r4);
        if (r5 == null) goto L9;
        AdManagerAdapter r0 = a;
        int r1 = r5.d();
        String r6 = r5.e();
        Intrinsics.checkNotNullExpressionValue(r6, "it.placementId");
        r0.d(r1, r6);
        return;
    L9:
        return;
    }

    @Nullable
    public final com.yy.hiyo.wallet.base.bean.a e(int r2) {
        com.yy.hiyo.wallet.base.bean.a r0 = b.x(r2);
        if (r0 == null) goto L5;
        return r0;
    L5:
        return c.getAdConfigBeanByLocalAdId(r2);
    }

    @NotNull
    public final AdManager f() {
        return c;
    }

    public final int g(int r2) {
        Integer r3 = b.y(r2);
        if (r3 == null) goto L6;
        return r3.intValue();
    L6:
        return AdLocationStatus.AdLocationStatusNone.getValue();
    }

    public final long h(int r3) {
        return b.z(r3);
    }

    public final boolean i(int r2) {
        return AdCachePool.a.h(r2);
    }

    public final void j() {
        c.init();
        AdManagerV3 r0 = b;
        r0.A();
        AdCachePool.a.o(r0);
    }

    public final void k(final int r11, @Nullable final ViewGroup r12, final int r13, @Nullable final com.yy.socialplatformbase.callback.c r14, final boolean r15, final boolean r16, @Nullable final AdShowConfigData r17) {
        b.B(r11, r12, r13, m(r11, r14, new AdManagerAdapter$loadAd$1(r11, r12, r13, r14, r15, r16, r17)), r15, r16, r17);
    }

    public final void l(final int r9, @Nullable final ViewGroup r10, final int r11, @Nullable final com.yy.socialplatformbase.callback.c r12, @Nullable final AdShowConfigData r13) {
        b.D(r9, r10, r11, m(r9, r12, new AdManagerAdapter$loadAdForceUseCache$1(r9, r10, r11, r12, r13)), r13);
    }

    public final void n(@NotNull CacheTimingType r2) {
        Intrinsics.checkNotNullParameter(r2, "cacheTimingType");
        b.F(r2);
    }

    public final void o() {
        b.A();
    }

    public final void p(int r4) {
        if (b.x(r4) != null) goto L8;
        com.yy.hiyo.wallet.base.bean.a r5 = c.getAdConfigBeanByLocalAdId(r4);
        if (r5 == null) goto L9;
        AdManagerAdapter r0 = a;
        int r1 = r5.d();
        String r6 = r5.e();
        Intrinsics.checkNotNullExpressionValue(r6, "it.placementId");
        r0.q(r1, r6);
        return;
    L9:
        return;
    }

    public final void r(int r2) {
        AdCachePool.a.l(r2);
    }

    public final void s(int r4) {
        if (b.x(r4) != null) goto L8;
        com.yy.hiyo.wallet.base.bean.a r5 = c.getAdConfigBeanByLocalAdId(r4);
        if (r5 == null) goto L9;
        AdManagerAdapter r0 = a;
        int r1 = r5.d();
        String r6 = r5.e();
        Intrinsics.checkNotNullExpressionValue(r6, "it.placementId");
        r0.t(r1, r6);
        return;
    L9:
        return;
    }
}
