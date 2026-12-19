package com.yy.game.module.share;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.service.c0;
import com.yy.base.logger.m;
import com.yy.hiyo.wallet.base.h;
import com.yy.socialplatformbase.data.AdvertiseType;
import java.util.Calendar;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import net.ihago.ymicro.srv.adstrategy.GetJointOpGameAdStategyReq;
import net.ihago.ymicro.srv.adstrategy.GetJointOpGameAdStategyRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class CoopGameShareAdHelper {

    @NotNull
    private final String a;
    private final long b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    @NotNull
    private final com.yy.appbase.cache.a<String, GetJointOpGameAdStategyRes> e;

    @NotNull
    private final j f;

    @NotNull
    private final j g;

    public static final class a implements com.yy.socialplatformbase.callback.c {
        final /* synthetic */ CoopGameShareAdHelper a;
        final /* synthetic */ int b;

        a(CoopGameShareAdHelper r1, int r2) {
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
            m.l(CoopGameShareAdHelper.d(this.a), "ad:" + this.b + " cache success", new Object[0]);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onAdClicked() {
            com.yy.socialplatformbase.callback.b.j(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r4, @Nullable String r5) {
            m.d(CoopGameShareAdHelper.d(this.a), "ad: " + this.b + " cache failed , code: " + r4 + " , error: " + r5, new Object[0]);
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

    public static final class b implements com.yy.socialplatformbase.callback.c {
        final /* synthetic */ CoopGameShareAdHelper a;

        b(CoopGameShareAdHelper r1) {
            this.a = r1;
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
        public void m() {
            CoopGameShareAdHelper.e(this.a);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void n(@Nullable com.yy.socialplatformbase.data.a r1) {
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onAdClicked() {
            com.yy.socialplatformbase.callback.b.j(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public /* synthetic */ void onError(int r1, String r2) {
            com.yy.socialplatformbase.callback.d.a(this, r1, r2);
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

    public CoopGameShareAdHelper(@NotNull final c0 r10) {
        Intrinsics.checkNotNullParameter(r10, "serviceManager");
        this.a = "CoopGameShareAdHelper";
        if (com.yy.appbase.envsetting.a.j().k() == false) goto L5;
        long r0 = 1016;
    L6:
        this.b = r0;
        this.c = "ad_last_show_time_" + r0;
        this.d = "ad_today_show_count_" + r0;
        this.e = new com.yy.appbase.cache.b(0, null, null, null, null, 31, null).a();
        LazyThreadSafetyMode r1 = LazyThreadSafetyMode.NONE;
        this.f = k.a(r1, CoopGameShareAdHelper$adConfigRpcService$2.INSTANCE);
        this.g = k.a(r1, new CoopGameShareAdHelper$adService$2(r10));
        return;
    L5:
        r0 = 9998;
        goto L6
    }

    public static final /* synthetic */ String a(CoopGameShareAdHelper r0, String r1) {
        return r0.f(r1);
    }

    public static final /* synthetic */ void b(CoopGameShareAdHelper r0, GetJointOpGameAdStategyRes r1) {
        r0.g(r1);
    }

    public static final /* synthetic */ com.yy.appbase.cache.a c(CoopGameShareAdHelper r0) {
        return r0.e;
    }

    public static final /* synthetic */ String d(CoopGameShareAdHelper r0) {
        return r0.a;
    }

    public static final /* synthetic */ void e(CoopGameShareAdHelper r0) {
        r0.m();
    }

    private final String f(String r3) {
        StringBuilder r4 = new StringBuilder();
        r4.append(this.b);
        r4.append('_');
        r4.append(com.yy.appbase.account.b.n());
        return r4.toString();
    }

    private final void g(GetJointOpGameAdStategyRes r4) {
        int r1 = (int) r4.location_id.longValue();
        if (h(r4) == true) goto L7;
        m.l(this.a, "can not show ad , do not cache ad", new Object[0]);
        return;
    L7:
        if (j().z6(r1) == false) goto L10;
        m.l(this.a, "ad already cached, do not cache again", new Object[0]);
        return;
    L10:
        j().el(r1, AdvertiseType.interstitial.getValue(), new a(this, r1));
    }

    private final boolean h(GetJointOpGameAdStategyRes r14) {
        Boolean r0 = r14.no_need_to_play_ads;
        Intrinsics.checkNotNullExpressionValue(r0, "config.no_need_to_play_ads");
        if (r0.booleanValue() == false) goto L5;
        return false;
    L5:
        long r5 = com.yy.appbase.account.a.a().getLong(this.c, 0);
        long r7 = System.currentTimeMillis();
        if ((r7 - r5) >= (r14.play_interval.longValue() * 1000)) goto L9;
        return false;
    L9:
        if (com.yy.base.utils.m.s(Calendar.getInstance(), r7) == true) goto L11;
        com.yy.appbase.account.a.a().putLong(this.d, 0);
    L11:
        long r2 = com.yy.appbase.account.a.a().getLong(this.d, 0);
        Long r15 = r14.daily_play_limit;
        Intrinsics.checkNotNullExpressionValue(r15, "config.daily_play_limit");
        if (r2 < r15.longValue()) goto L14;
        return false;
    L14:
        return true;
    }

    private final net.ihago.ymicro.srv.adstrategy.a i() {
        return (net.ihago.ymicro.srv.adstrategy.a) this.f.getValue();
    }

    private final h j() {
        return (h) this.g.getValue();
    }

    private final void m() {
        com.yy.appbase.account.a.a().putLong(this.c, System.currentTimeMillis());
        long r0 = com.yy.appbase.account.a.a().getLong(this.d, 0);
        com.yy.appbase.account.a.a().putLong(this.d, r0 + 1);
    }

    public final void k(@NotNull final String r4) {
        Intrinsics.checkNotNullParameter(r4, "gameId");
        GetJointOpGameAdStategyReq r0 = new GetJointOpGameAdStategyReq.Builder().current_gid(r4).location_id(Long.valueOf(this.b)).build();
        net.ihago.ymicro.srv.adstrategy.a r1 = i();
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        r1.a(r0).a().a(new CoopGameShareAdHelper$loadConfigAndCacheAd$1(this, r4)).a(new CoopGameShareAdHelper$loadConfigAndCacheAd$2(this));
    }

    public final void l(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "gameId");
        GetJointOpGameAdStategyRes r0 = this.e.get(f(r5));
        if (r0 != null) goto L7;
        m.d(this.a, "ad config is null , do not play ad", new Object[0]);
        return;
    L7:
        if (h(r0) == true) goto L10;
        m.l(this.a, "can not show ad , do not play ad", new Object[0]);
        return;
    L10:
        int r1 = (int) r0.location_id.longValue();
        if (j().z6(r1) == true) goto L14;
        m.l(this.a, "ad not cached , do not play ad", new Object[0]);
        return;
    L14:
        j().cx(r1, new b(this));
        this.e.remove(f(r5));
    }
}
