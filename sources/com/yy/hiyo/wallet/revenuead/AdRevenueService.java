package com.yy.hiyo.wallet.revenuead;

import android.content.Context;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.m0;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import com.yy.hiyo.wallet.base.revenue.ad.AdModuleData;
import com.yy.hiyo.wallet.base.revenue.ad.Motion3dExpandData;
import com.yy.hiyo.wallet.base.revenue.ad.Seat3dExpandData;
import com.yy.yylite.commonbase.hiido.i;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.ad3d.Ad;
import net.ihago.money.api.ad3d.Ad3DMsg;
import net.ihago.money.api.ad3d.GetMotionReq;
import net.ihago.money.api.ad3d.GetMotionRes;
import net.ihago.money.api.ad3d.GetSeatReq;
import net.ihago.money.api.ad3d.GetSeatRes;
import net.ihago.money.api.ad3d.Motion;
import net.ihago.money.api.ad3d.Seat;
import net.ihago.money.api.reward.Reward;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class AdRevenueService implements com.yy.hiyo.wallet.base.revenue.ad.c {

    @NotNull
    public static final a i = null;

    @NotNull
    private final net.ihago.money.api.ad3d.a a;

    @NotNull
    private final AdModuleData b;

    @NotNull
    private final List<WeakReference<com.yy.appbase.push.pushhiido.a<Ad3DMsg>>> c;

    @NotNull
    private h d;

    @Nullable
    private Context f;

    @NotNull
    private String g;

    @NotNull
    private final j h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.socialplatformbase.callback.c {
        final /* synthetic */ AdRevenueService a;
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.ad.a b;
        final /* synthetic */ com.yy.appbase.push.pushhiido.a<Boolean> c;

        b(AdRevenueService r1, com.yy.hiyo.wallet.base.revenue.ad.a r2, com.yy.appbase.push.pushhiido.a<Boolean> r3) {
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
        public void h() {
            com.yy.socialplatformbase.callback.b.n(this);
            h r0 = AdRevenueService.e(this.a);
            if (r0 == null) goto L5;
            r0.a();
        L5:
            m.l("AdRevenueService", "loadAd onLoggingImpression  id = " + this.b.c(), new Object[0]);
        }

        @Override // com.yy.socialplatformbase.callback.c
        @NotNull
        public String i() {
            return this.b.b();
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
        public int l() {
            return (int) this.b.a();
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void m() {
            com.yy.socialplatformbase.callback.b.m(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void n(@Nullable com.yy.socialplatformbase.data.a r3) {
            m.l("AdRevenueService", "loadAd success ", new Object[0]);
            AdRevenueService.e(this.a).a();
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onAdClicked() {
            com.yy.socialplatformbase.callback.b.j(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r3, @Nullable String r4) {
            m.l("AdRevenueService", "loadAd onError code:" + r3 + ",  error:" + r4, new Object[0]);
            h r5 = AdRevenueService.e(this.a);
            if (r5 == null) goto L5;
            r5.a();
        L5:
            ToastUtils.n(AdRevenueService.c(this.a), x0.k(R.string.gift_decs_ad_load_error));
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onInterstitialDismissed() {
            com.yy.socialplatformbase.callback.b.l(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void onRewardedVideoClosed() {
            com.yy.socialplatformbase.callback.b.p(this);
            AdRevenueService.e(this.a).a();
            com.yy.appbase.push.pushhiido.a<Boolean> r0 = this.c;
            if (r0 == null) goto L5;
            r0.onSuccess(Boolean.TRUE);
        L5:
            m.l("AdRevenueService", "loadAd onRewardedVideoClosed  id = " + this.b.c(), new Object[0]);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void onRewardedVideoCompleted() {
            com.yy.socialplatformbase.callback.b.q(this);
            m.l("AdRevenueService", "loadAd onRewardedVideoCompleted  id = " + this.b.c(), new Object[0]);
        }
    }

    public static final class c implements com.yy.socialplatformbase.callback.c {
        final /* synthetic */ int a;
        final /* synthetic */ Ref$BooleanRef b;
        final /* synthetic */ AdRevenueService c;

        c(int r1, Ref$BooleanRef r2, AdRevenueService r3) {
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
        public void h() {
            com.yy.socialplatformbase.callback.b.n(this);
            m.l("AdRevenueService", "loadAd onLoggingImpression  id = " + this.a + " cache " + this.b.element, new Object[0]);
            AdRevenueService.b(this.c, this.a, this.b.element);
            this.b.element = true;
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
            m.l("AdRevenueService", "loadAd success id = " + this.a + " cache " + this.b.element, new Object[0]);
            AdRevenueService.b(this.c, this.a, this.b.element);
            this.b.element = true;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onAdClicked() {
            com.yy.socialplatformbase.callback.b.j(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r3, @Nullable String r4) {
            m.l("AdRevenueService", "loadAd onError code:" + r3 + ",  error:" + r4 + " cache " + this.b.element, new Object[0]);
            if (r3 != 99999986) goto L5;
            Context r5 = g.b;
            int r6 = R.string.toast_gift_ad_quick;
        L9:
            ToastUtils.n(r5, x0.k(r6));
            AdRevenueService.b(this.c, this.a, this.b.element);
            this.b.element = true;
            return;
        L5:
            if (r3 == 99999990) goto L7;
            r5 = g.b;
            r6 = R.string.toast_gift_ad_error;
            goto L9
        L7:
            r5 = g.b;
            r6 = R.string.tip_limit_gift_decs_ad;
            goto L9
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onInterstitialDismissed() {
            com.yy.socialplatformbase.callback.b.l(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void onRewardedVideoClosed() {
            com.yy.socialplatformbase.callback.b.p(this);
            m.l("AdRevenueService", "loadAd onRewardedVideoClosed  id = " + this.a + " cache " + this.b.element, new Object[0]);
            AdRevenueService.b(this.c, this.a, this.b.element);
            this.b.element = true;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void onRewardedVideoCompleted() {
            com.yy.socialplatformbase.callback.b.q(this);
            m.l("AdRevenueService", "loadAd onRewardedVideoCompleted  id = " + this.a + " cache " + this.b.element, new Object[0]);
            AdRevenueService.b(this.c, this.a, this.b.element);
            this.b.element = true;
        }
    }

    public static final class d implements com.duowan.hiyo.virtualscene.gamevirtual.ad.g {
        final /* synthetic */ AdRevenueService a;
        final /* synthetic */ IComGameCallAppCallBack b;

        d(AdRevenueService r1, IComGameCallAppCallBack r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.duowan.hiyo.virtualscene.gamevirtual.ad.g
        public void a(@NotNull Seat3dExpandData r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            h r0 = AdRevenueService.e(this.a);
            if (r0 == null) goto L5;
            r0.a();
        L5:
            IComGameCallAppCallBack r1 = this.b;
            com.yy.hiyo.wallet.base.revenue.ad.b r2 = new com.yy.hiyo.wallet.base.revenue.ad.b();
            r2.a(1);
            r1.callGame(r2);
            com.yy.hiyo.wallet.base.revenue.ad.c.a.c(this.a, r4.getAd(), null, 2, null);
        }

        @Override // com.duowan.hiyo.virtualscene.gamevirtual.ad.g
        public void onClose() {
            h r0 = AdRevenueService.e(this.a);
            if (r0 == null) goto L5;
            r0.a();
        L5:
            IComGameCallAppCallBack r1 = this.b;
            com.yy.hiyo.wallet.base.revenue.ad.b r2 = new com.yy.hiyo.wallet.base.revenue.ad.b();
            r2.a(0);
            r1.callGame(r2);
        }
    }

    static {
        i = new a(null);
    }

    public AdRevenueService() {
        p0.a r0 = p0.a;
        Object r1 = net.ihago.money.api.ad3d.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        this.a = (net.ihago.money.api.ad3d.a) ((l) r1);
        this.b = new AdModuleData();
        this.c = new ArrayList();
        this.g = "";
        this.h = k.b(AdRevenueService$mLoadingDialog$2.INSTANCE);
        this.d = new h(((com.yy.appbase.service.h) ServiceManagerProxy.getService(com.yy.appbase.service.h.class)).mN().getContext());
    }

    public static final /* synthetic */ void b(AdRevenueService r0, int r1, boolean r2) {
        r0.i(r1, r2);
    }

    public static final /* synthetic */ Context c(AdRevenueService r0) {
        return r0.f;
    }

    public static final /* synthetic */ AdModuleData d(AdRevenueService r0) {
        return r0.b;
    }

    public static final /* synthetic */ h e(AdRevenueService r0) {
        return r0.d;
    }

    public static final /* synthetic */ List f(AdRevenueService r0, List r1) {
        return r0.p(r1);
    }

    public static final /* synthetic */ List h(AdRevenueService r0, List r1) {
        return r0.s(r1);
    }

    private final void i(int r2, boolean r3) {
        this.d.a();
        if (r3 == true) goto L6;
        ((com.yy.hiyo.wallet.base.h) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.h.class)).YC(r2, null);
        return;
    }

    private final m0 l() {
        return (m0) this.h.getValue();
    }

    private final void n(String r4, String r5) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "seat_click").p("seat_id", r4).p("room_id", r5));
    }

    private final List<Motion3dExpandData> p(List<Motion> r8) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r9 = r8.iterator();
    L4:
        if (r9.hasNext() == false) goto L6;
        Motion r1 = (Motion) r9.next();
        Ad r3 = r1.ad;
        Intrinsics.checkNotNullExpressionValue(r3, "it.ad");
        com.yy.hiyo.wallet.base.revenue.ad.a r4 = q(r3);
        Reward r5 = r1.reward;
        Intrinsics.checkNotNullExpressionValue(r5, "it.reward");
        Long r2 = r1.count_down;
        Intrinsics.checkNotNullExpressionValue(r2, "it.count_down");
        r0.add(new Motion3dExpandData(r4, r5, r2.longValue()));
        goto L4
    L6:
        return r0;
    }

    private final com.yy.hiyo.wallet.base.revenue.ad.a q(Ad r8) {
        Long r0 = r8.loc_id;
        Intrinsics.checkNotNullExpressionValue(r0, "loc_id");
        long r1 = r0.longValue();
        Long r2 = r8.act_id;
        Intrinsics.checkNotNullExpressionValue(r2, "act_id");
        long r3 = r2.longValue();
        String r5 = r8.cus_param;
        Intrinsics.checkNotNullExpressionValue(r5, "cus_param");
        return new com.yy.hiyo.wallet.base.revenue.ad.a(r1, r3, r5);
    }

    private final List<Seat3dExpandData> s(List<Seat> r8) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r9 = r8.iterator();
    L4:
        if (r9.hasNext() == false) goto L6;
        Seat r1 = (Seat) r9.next();
        Long r3 = r1.seat_id;
        Intrinsics.checkNotNullExpressionValue(r3, "it.seat_id");
        long r4 = r3.longValue();
        Ad r5 = r1.ad;
        Intrinsics.checkNotNullExpressionValue(r5, "it.ad");
        Seat3dExpandData r2 = new Seat3dExpandData(r4, q(r5));
        r2.setStatus((int) r1.status.longValue());
        r0.add(r2);
        goto L4
    L6:
        return r0;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.ad.c
    public void AD(int r4) {
        m.l("AdRevenueService", "loadAd location " + r4, new Object[0]);
        this.d.x(l());
        ((com.yy.hiyo.wallet.base.h) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.h.class)).cx(r4, new c(r4, new Ref$BooleanRef(), this));
    }

    @Override // com.yy.hiyo.wallet.base.revenue.ad.c
    @Nullable
    public Seat3dExpandData E6(long r6) {
        Iterator<T> r0 = this.b.getSeats().iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        Object r1 = r0.next();
        if (r6 != ((Seat3dExpandData) r1).getSeatId()) goto L8;
        boolean r2 = true;
    L9:
        if (r2 == false) goto L4;
    L13:
        return (Seat3dExpandData) r1;
    L8:
        r2 = false;
        goto L9
    L11:
        r1 = null;
        goto L13
    }

    @Override // com.yy.hiyo.wallet.base.revenue.ad.c
    public void UL(@NotNull String r4, @NotNull Seat3dExpandData r5, @NotNull IComGameCallAppCallBack r6) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r6, "callback");
        if (this.f != null) goto L5;
    L9:
        com.yy.hiyo.wallet.base.revenue.ad.b r7 = new com.yy.hiyo.wallet.base.revenue.ad.b();
        r7.a(-1);
        r6.callGame(r7);
        return;
    L5:
        if (this.d == null) goto L9;
        n(String.valueOf(r5.getSeatId()), this.g);
        Context r1 = this.f;
        Intrinsics.e(r1);
        com.duowan.hiyo.virtualscene.gamevirtual.ad.d r8 = new com.duowan.hiyo.virtualscene.gamevirtual.ad.d.a(r1, r4, r5, new d(this, r6)).o();
        h r9 = this.d;
        Intrinsics.e(r9);
        r9.x(r8);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.ad.c
    public void cd(@NotNull String r3, @Nullable final com.yy.appbase.push.pushhiido.a<GetMotionRes> r4) {
        Intrinsics.checkNotNullParameter(r3, "roomId");
        this.a.a(new GetMotionReq()).d(r3).a().a(new AdRevenueService$getMotion$1(this, r4)).a(new AdRevenueService$getMotion$2(r4));
    }

    @Override // com.yy.hiyo.wallet.base.revenue.ad.c
    public void destroy() {
        this.c.clear();
        this.b.clear();
        this.f = null;
        this.g = "";
    }

    @Override // com.yy.hiyo.wallet.base.revenue.ad.c
    @NotNull
    public AdModuleData getData() {
        return this.b;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.ad.c
    public void r9(@NotNull String r2, @NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        Intrinsics.checkNotNullParameter(r3, "context");
        this.f = r3;
        this.g = r2;
        com.yy.hiyo.wallet.base.revenue.ad.c.a.b(this, r2, null, 2, null);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.ad.c
    public void uy(@NotNull String r3, @Nullable final com.yy.appbase.push.pushhiido.a<GetSeatRes> r4) {
        Intrinsics.checkNotNullParameter(r3, "roomId");
        this.a.b(new GetSeatReq()).d(r3).a().a(new AdRevenueService$getSeat$1(this, r4)).a(new AdRevenueService$getSeat$2(r4));
    }

    @Override // com.yy.hiyo.wallet.base.revenue.ad.c
    public void ze(@NotNull com.yy.hiyo.wallet.base.revenue.ad.a r4, @Nullable com.yy.appbase.push.pushhiido.a<Boolean> r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        m.l("AdRevenueService", "loadAd = " + r4, new Object[0]);
        this.d.x(l());
        ((com.yy.hiyo.wallet.base.h) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.h.class)).Mj((int) r4.c(), new b(this, r4, r5));
    }
}
