package com.yy.hiyo.gamelist.home.gamelisttop;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.hiyo.newhome.v5.GameListTopUserInfoData;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.wallet.base.pay.bean.BalanceKvoInfo;
import com.yy.hiyo.wallet.base.pay.bean.CurrencyInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.appconfigcenter.ActivityBannerInfo;
import net.ihago.money.api.appconfigcenter.EBannerLocation;
import net.ihago.money.api.appconfigcenter.GetActivityBannerInfoV2Req;
import net.ihago.money.api.appconfigcenter.GetActivityBannerInfoV2Rsp;
import net.ihago.money.api.appconfigcenter.GetTabBannersForActivityReq;
import net.ihago.money.api.appconfigcenter.GetTabBannersForActivityRes;
import net.ihago.money.api.appconfigcenter.RoomBanner;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class GameListTopUserInfoService implements com.yy.hiyo.newhome.v5.a, com.yy.hiyo.wallet.base.revenue.pay.a {

    @NotNull
    private final com.yy.base.event.kvo.helper.a a;

    @Nullable
    private com.yy.hiyo.newhome.v5.a.InterfaceC2203a b;

    @NotNull
    private final GameListTopUserInfoData c;
    private boolean d;
    private boolean f;
    private boolean g;

    public static final class a extends k<GetActivityBannerInfoV2Rsp> {
        final /* synthetic */ GameListTopUserInfoService g;

        a(GameListTopUserInfoService r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetActivityBannerInfoV2Rsp) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r5, int r6) {
            m.l("GameListTopUserInfoService", "requestActivityInfo onError " + r6 + ", " + r5, new Object[0]);
            super.u(r5, r6);
            GameListTopUserInfoService.e(this.g, false);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetActivityBannerInfoV2Rsp) r1, r2, r4);
        }

        public void x(@NotNull GetActivityBannerInfoV2Rsp r6, long r7, @Nullable String r9) {
            Intrinsics.checkNotNullParameter(r6, "res");
            List<ActivityBannerInfo> r0 = r6.infos;
            Intrinsics.checkNotNullExpressionValue(r0, "res.infos");
            ActivityBannerInfo r1 = (ActivityBannerInfo) r.j0(r0);
            m.l("GameListTopUserInfoService", "requestActivityInfo onSucceed " + r7 + ", " + r9 + ", " + r1, new Object[0]);
            super.w(r6, r7, r9);
            GameListTopUserInfoService.e(this.g, false);
            GameListTopUserInfoService.d(this.g).setValue("activity", r1);
        }
    }

    @SourceDebugExtension
    public static final class b<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public b(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(com.yy.hiyo.wallet.base.m.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    @SourceDebugExtension
    public static final class c extends k<GetTabBannersForActivityRes> {
        final /* synthetic */ GameListTopUserInfoService g;

        c(GameListTopUserInfoService r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetTabBannersForActivityRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r5, int r6) {
            m.l("GameListTopUserInfoService", "requestActivityInfo onError " + r6 + ", " + r5, new Object[0]);
            super.u(r5, r6);
            GameListTopUserInfoService.h(this.g, false);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetTabBannersForActivityRes) r1, r2, r4);
        }

        public void x(@NotNull GetTabBannersForActivityRes r6, long r7, @Nullable String r9) {
            Intrinsics.checkNotNullParameter(r6, "res");
            super.w(r6, r7, r9);
            int r0 = d1.l("key_banner_max_id", -1);
            List<RoomBanner> r8 = r6.banners;
            Intrinsics.checkNotNullExpressionValue(r8, "res.banners");
            Iterator<T> r10 = r8.iterator();
            int r1 = r0;
        L4:
            if (r10.hasNext() == false) goto L8;
            RoomBanner r2 = (RoomBanner) r10.next();
            Integer r3 = r2.id;
            Intrinsics.checkNotNullExpressionValue(r3, "it.id");
            if (r3.intValue() <= r1) goto L4;
            Integer r4 = r2.id;
            Intrinsics.checkNotNullExpressionValue(r4, "it.id");
            r1 = r4.intValue();
            goto L4
        L8:
            if (r1 <= r0) goto L10;
            GameListTopUserInfoService.d(this.g).setRedPoint(true);
            GameListTopUserInfoService.d(this.g).setMaxActId(r1);
        L10:
            m.l("GameListTopUserInfoService", "requestTabBannerActivityInfo onSucceed " + r7 + ", " + r9 + ", newId " + r1 + " id " + r0, new Object[0]);
            GameListTopUserInfoService.h(this.g, false);
        }
    }

    @SourceDebugExtension
    public static final class d<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public d(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(com.yy.hiyo.wallet.base.m.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    public GameListTopUserInfoService() {
        this.a = new com.yy.base.event.kvo.helper.a(this);
        ServiceManagerProxy.b(new d(new AnonymousClass1(this)));
        this.c = new GameListTopUserInfoData();
    }

    private final void Uu() {
        if (this.d == false) goto L5;
        return;
    L5:
        this.d = true;
        GetActivityBannerInfoV2Req.Builder r1 = new GetActivityBannerInfoV2Req.Builder();
        r1.sequence = System.currentTimeMillis();
        r1.location = 27;
        r1.multi_infos = true;
        r1.app_filter_time = true;
        GetActivityBannerInfoV2Req r0 = r1.build();
        com.yy.hiyo.proto.r.o().M(r0, new a(this));
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a c(GameListTopUserInfoService r0) {
        return r0.a;
    }

    public static final /* synthetic */ GameListTopUserInfoData d(GameListTopUserInfoService r0) {
        return r0.c;
    }

    public static final /* synthetic */ void e(GameListTopUserInfoService r0, boolean r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void f(GameListTopUserInfoService r0, boolean r1) {
        r0.f = r1;
    }

    public static final /* synthetic */ void h(GameListTopUserInfoService r0, boolean r1) {
        r0.g = r1;
    }

    private final void i() {
        if (this.f == false) goto L5;
        return;
    L5:
        this.f = true;
        ServiceManagerProxy.b(new b(new GameListTopUserInfoService$requestBalance$1(this)));
    }

    private final void n() {
        if (this.g == false) goto L5;
        return;
    L5:
        this.g = true;
        GetTabBannersForActivityReq.Builder r0 = new GetTabBannersForActivityReq.Builder();
        r0.location = EBannerLocation.LocationGameListPage.getValue();
        GetTabBannersForActivityReq r1 = r0.build();
        com.yy.hiyo.proto.r.o().M(r1, new c(this));
    }

    @Override // com.yy.hiyo.newhome.v5.a
    @Nullable
    public com.yy.hiyo.newhome.v5.a.InterfaceC2203a MB() {
        return this.b;
    }

    @Override // com.yy.hiyo.newhome.v5.a
    @NotNull
    public GameListTopUserInfoData aE() {
        return this.c;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.pay.a
    public void b(@NotNull List<? extends CurrencyInfo> r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "accountList");
        Intrinsics.checkNotNullParameter(r3, "originJson");
        m.l("GameListTopUserInfoService", "onCurrencyChanged originJson=" + r3, new Object[0]);
        i();
    }

    public final void l() {
        m.l("GameListTopUserInfoService", "requestData", new Object[0]);
        i();
        Uu();
        n();
        this.c.notifyAccountChange();
    }

    @Override // com.yy.hiyo.newhome.v5.a
    public void sd(@Nullable com.yy.hiyo.newhome.v5.a.InterfaceC2203a r1) {
        this.b = r1;
    }

    @KvoMethodAnnotation(name = "kvo_game_amount", sourceClass = BalanceKvoInfo.class, thread = 1)
    public final void updateBalance(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        BalanceKvoInfo r5 = ((com.yy.hiyo.wallet.base.m) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.m.class)).Sf();
        this.c.setValue("coin", Long.valueOf(r5.getGameAmount()));
    }
}
