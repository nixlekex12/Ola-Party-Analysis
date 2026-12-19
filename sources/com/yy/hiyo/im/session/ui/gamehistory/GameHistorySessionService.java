package com.yy.hiyo.im.session.ui.gamehistory;

import android.content.Context;
import biz.UserInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.unifyconfig.config.LcAdConfig;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.framework.core.a0;
import com.yy.framework.core.m;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.bean.j;
import com.yy.hiyo.im.session.base.data.GameHistoryData;
import com.yy.hiyo.newhome.v5.HomeData;
import com.yy.hiyo.newhome.v5.HomeNaviType;
import com.yy.hiyo.newhome.v5.NaviItemV5;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import com.yy.hiyo.wallet.base.h;
import com.yy.hiyo.wallet.base.x;
import com.yy.socialplatformbase.data.AdvertiseType;
import java.util.Calendar;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.game.srv.gameinfo.GetPlayTogetherUsersReq;
import net.ihago.game.srv.gameinfo.PlayTogetherUserInfo;
import net.ihago.ymicro.srv.adstrategy.GetJointOpGameAdStategyReq;
import net.ihago.ymicro.srv.adstrategy.GetJointOpGameAdStategyRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class GameHistorySessionService extends com.yy.hiyo.game.service.protocol.a implements com.yy.hiyo.im.session.base.service.c, t {

    @NotNull
    public static final a l = null;

    @Nullable
    private final m a;

    @NotNull
    private final com.yy.base.event.kvo.helper.a b;

    @NotNull
    private final net.ihago.game.srv.gameinfo.a c;

    @NotNull
    private final net.ihago.ymicro.srv.adstrategy.a d;

    @NotNull
    private GameHistoryData f;

    @NotNull
    private HomeNaviType g;
    private boolean h;
    private long i;
    private int j;

    @NotNull
    private String k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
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
            r4.d(com.yy.hiyo.game.service.f.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    @SourceDebugExtension
    public static final class c<T> implements com.yy.base.callback.a {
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

        public c(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(com.yy.hiyo.newhome.v5.d.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    public static final class d implements com.yy.socialplatformbase.callback.c {
        final /* synthetic */ GameHistorySessionService a;
        final /* synthetic */ int b;

        d(GameHistorySessionService r1, int r2) {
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
        public void n(@NotNull com.yy.socialplatformbase.data.a r3) {
            Intrinsics.checkNotNullParameter(r3, "adEntity");
            GameHistorySessionService.q(this.a, this.b);
            com.yy.base.logger.m.l("GameHistorySessionService", p1.p("cache interstitial ad success,adid:%d", new Object[]{Integer.valueOf(this.b)}), new Object[0]);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onAdClicked() {
            com.yy.socialplatformbase.callback.b.j(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "error");
            if (r3 != 0) goto L5;
            r3 = 200000;
        L5:
            String r5 = p1.p("cache interstitial ad fail!!!,code:%d, error:%s, adid:%d", new Object[]{Integer.valueOf(r3), r4, Integer.valueOf(GameHistorySessionService.i(this.a))});
            GameHistorySessionService.q(this.a, 0);
            com.yy.base.logger.m.d("GameHistorySessionService", r5, new Object[0]);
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

    public static final class e implements com.yy.socialplatformbase.callback.c {
        final /* synthetic */ GameHistorySessionService a;

        e(GameHistorySessionService r1) {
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
            com.yy.socialplatformbase.callback.b.m(this);
            com.yy.base.logger.m.l("GameHistorySessionService", "onInterstitialDisplayed", new Object[0]);
            GameHistorySessionService.h(this.a);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void n(@NotNull com.yy.socialplatformbase.data.a r2) {
            Intrinsics.checkNotNullParameter(r2, "adEntity");
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onAdClicked() {
            com.yy.socialplatformbase.callback.b.j(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r5, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, "error");
            com.yy.base.logger.m.l("GameHistorySessionService", "load onError code " + r5 + " error " + r6, new Object[0]);
            String r7 = p1.p("load banner ad fail,code:%d,error:%s,adid:%s, tag", new Object[]{Integer.valueOf(r5), r6, Integer.valueOf(GameHistorySessionService.i(this.a))});
            if (com.yy.base.g.f == false) goto L10;
            m r8 = this.a.getEnv();
            if (r8 == null) goto L7;
            Context r9 = r8.getContext();
        L8:
            ToastUtils.q(r9, r7, 0);
            return;
        L7:
            r9 = null;
            goto L8
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void onInterstitialDismissed() {
            com.yy.socialplatformbase.callback.b.l(this);
            com.yy.base.logger.m.l("GameHistorySessionService", "onInterstitialDismissed", new Object[0]);
            GameHistorySessionService.h(this.a);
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
    public static final class f implements Runnable {
        final /* synthetic */ GameHistorySessionService a;

        public f(GameHistorySessionService r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            final GameHistorySessionService r1 = this.a;
            ServiceManagerProxy.b(new b(new GameHistorySessionService$1$1(r1)));
            final GameHistorySessionService r2 = this.a;
            ServiceManagerProxy.b(new c(new GameHistorySessionService$1$2(r2)));
        }
    }

    static {
        l = new a(null);
    }

    public GameHistorySessionService(@Nullable m r3) {
        this.a = r3;
        this.b = new com.yy.base.event.kvo.helper.a(this);
        p0.a r4 = p0.a;
        Object r5 = net.ihago.game.srv.gameinfo.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r5, "T::class.java.newInstance()");
        this.c = (net.ihago.game.srv.gameinfo.a) ((l) r5);
        Object r6 = net.ihago.ymicro.srv.adstrategy.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r6, "T::class.java.newInstance()");
        this.d = (net.ihago.ymicro.srv.adstrategy.a) ((l) r6);
        this.f = new GameHistoryData();
        this.g = HomeNaviType.CHANNEL;
        this.k = "";
        z.i().p(com.yy.framework.core.e.l, this);
        z.i().p(com.yy.framework.core.e.s, this);
        z.i().p(com.yy.framework.core.e.r, this);
        z.i().p(com.yy.framework.core.e.q, this);
        z.i().p(a0.H0, this);
        u.X(new f(this), 5000);
    }

    private final void A(HomeNaviType r1) {
        this.g = r1;
        u();
    }

    private final com.yy.hiyo.im.session.base.data.e C(PlayTogetherUserInfo r10) {
        UserInfo r1 = r10.user;
        Intrinsics.checkNotNullExpressionValue(r1, "user");
        Integer r0 = r10.status;
        Intrinsics.checkNotNullExpressionValue(r0, "status");
        int r2 = r0.intValue();
        String r3 = r10.gid;
        Intrinsics.checkNotNullExpressionValue(r3, "gid");
        String r4 = r10.room_id;
        Intrinsics.checkNotNullExpressionValue(r4, "room_id");
        Long r5 = r10.play_times;
        Intrinsics.checkNotNullExpressionValue(r5, "play_times");
        long r6 = r5.longValue();
        String r7 = r10.last_play_gid;
        Intrinsics.checkNotNullExpressionValue(r7, "last_play_gid");
        return new com.yy.hiyo.im.session.base.data.e(r1, r2, r3, r4, r6, r7);
    }

    public static final /* synthetic */ void h(GameHistorySessionService r0) {
        r0.t();
    }

    public static final /* synthetic */ int i(GameHistorySessionService r0) {
        return r0.j;
    }

    public static final /* synthetic */ GameHistoryData l(GameHistorySessionService r0) {
        return r0.f;
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a n(GameHistorySessionService r0) {
        return r0.b;
    }

    @KvoMethodAnnotation(name = "selectedItem", sourceClass = HomeData.class)
    private final void onTabSelected(com.yy.base.event.kvo.b r1) {
        NaviItemV5 r2 = (NaviItemV5) r1.o();
        if (r2 == null) goto L6;
        A(r2.getType());
        return;
    }

    public static final /* synthetic */ void p(GameHistorySessionService r0, GetJointOpGameAdStategyRes r1, String r2) {
        r0.v(r1, r2);
    }

    public static final /* synthetic */ void q(GameHistorySessionService r0, int r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ com.yy.hiyo.im.session.base.data.e s(GameHistorySessionService r0, PlayTogetherUserInfo r1) {
        return r0.C(r1);
    }

    private final void t() {
        if (this.j > 0) goto L5;
        return;
    L5:
        long r0 = com.yy.appbase.account.a.a().getLong("AD_TODAY_SHOW_TIME", 0);
        com.yy.base.logger.m.l("GameHistorySessionService", "addAdShowTime time " + r0, new Object[0]);
        com.yy.appbase.account.a.a().putLong("AD_LAST_SHOW_TIME", System.currentTimeMillis());
        com.yy.appbase.account.a.a().putLong("AD_TODAY_SHOW_TIME", r0 + 1);
        this.j = 0;
    }

    private final void u() {
        if (this.g != HomeNaviType.CHAT) goto L8;
        if ((System.currentTimeMillis() - this.i) <= 60000) goto L8;
        this.h = true;
    L8:
        if (this.h == false) goto L11;
        mh();
        return;
    }

    private final void v(GetJointOpGameAdStategyRes r10, String r11) {
        if (r10 != null) goto L4;
        return;
    L4:
        Boolean r0 = r10.no_need_to_play_ads;
        Intrinsics.checkNotNullExpressionValue(r0, "gameAdCache.no_need_to_play_ads");
        if (r0.booleanValue() == false) goto L7;
        return;
    L7:
        long r4 = com.yy.appbase.account.a.a().getLong("AD_LAST_SHOW_TIME", 0);
        if (com.yy.base.utils.m.s(Calendar.getInstance(), r4) == true) goto L10;
        com.yy.appbase.account.a.a().putLong("AD_LAST_SHOW_TIME", System.currentTimeMillis());
        com.yy.appbase.account.a.a().putLong("AD_TODAY_SHOW_TIME", 0);
    L10:
        long r1 = com.yy.appbase.account.a.a().getLong("AD_TODAY_SHOW_TIME", 0);
        com.yy.base.logger.m.l("GameHistorySessionService", "totalShowTime " + r1 + " lastShowTime " + r4, new Object[0]);
        if ((System.currentTimeMillis() - r4) >= (r10.play_interval.longValue() * ((long) 1000))) goto L13;
        return;
    L13:
        Long r2 = r10.daily_play_limit;
        Intrinsics.checkNotNullExpressionValue(r2, "gameAdCache.daily_play_limit");
        if (r1 < r2.longValue()) goto L16;
        return;
    L16:
        this.k = r11;
        int r12 = (int) r10.location_id.longValue();
        h r13 = (h) ServiceManagerProxy.getService(h.class);
        if (r13 == null) goto L20;
        r13.el(r12, AdvertiseType.interstitial.getValue(), new d(this, r12));
        return;
    }

    private final void x(LcAdConfig r3) {
        com.yy.base.imageloader.g.g0(com.yy.base.g.b, r3.getImageUrl(), Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    private final void y(String r5) {
        boolean r1 = false;
        com.yy.base.logger.m.l("GameHistorySessionService", "gid " + r5 + " adGid " + this.k + " adId " + this.j, new Object[0]);
        if (this.k.length() <= 0) goto L5;
        r1 = true;
    L5:
        if (r1 == true) goto L7;
    L9:
        LcAdConfig r6 = com.yy.appbase.unifyconfig.config.g.c.d(r5);
        if (r6 == null) goto L13;
        this.k = "";
        z(r6);
    L13:
        if (this.j > 0) goto L15;
        return;
    L15:
        this.k = "";
        h r7 = (h) ServiceManagerProxy.getService(h.class);
        if (r7 == null) goto L19;
        r7.cx(this.j, new e(this));
        return;
    L19:
        return;
    L7:
        if (Intrinsics.c(r5, this.k) == true) goto L9;
    }

    private final void z(LcAdConfig r2) {
        x.a.a(r2);
    }

    @Override // com.yy.hiyo.im.session.base.service.c
    @NotNull
    public GameHistoryData Zi() {
        return this.f;
    }

    @Nullable
    public final m getEnv() {
        return this.a;
    }

    @Override // com.yy.hiyo.im.session.base.service.c
    public void mh() {
        if (com.yy.appbase.account.b.n() > 0) goto L6;
        com.yy.base.logger.m.l("GameHistorySessionService", "uid is 0", new Object[0]);
        return;
    L6:
        this.h = false;
        this.i = System.currentTimeMillis();
        this.c.a(new GetPlayTogetherUsersReq()).a().a(new GameHistorySessionService$getPlayTogetherUsers$1(this)).a(GameHistorySessionService$getPlayTogetherUsers$2.INSTANCE);
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r4) {
        if (r4 == null) goto L4;
        Integer r0 = Integer.valueOf(r4.a);
    L5:
        int r1 = com.yy.framework.core.e.l;
        if (r0 != null) goto L9;
    L11:
        int r2 = com.yy.framework.core.e.r;
        if (r0 != null) goto L15;
    L17:
        int r3 = com.yy.framework.core.e.q;
        if (r0 != null) goto L21;
    L23:
        int r5 = a0.H0;
        if (r0 != null) goto L27;
        return;
    L27:
        if (r0.intValue() != r5) goto L34;
        Object r6 = r4.b;
        if ((r6 instanceof String) == false) goto L35;
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.String");
        y((String) r6);
        return;
    L35:
        return;
    L34:
        return;
    L21:
        if (r0.intValue() != r3) goto L23;
    L10:
        mh();
        return;
    L15:
        if (r0.intValue() != r2) goto L17;
        this.f.reset();
        return;
    L9:
        if (r0.intValue() != r1) goto L11;
    L4:
        r0 = null;
        goto L5
    }

    @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
    public void onGameExited(@Nullable j r4, int r5) {
        super.onGameExited(r4, r5);
        StringBuilder r6 = new StringBuilder();
        r6.append("onGameExited gid ");
        if (r4 == null) goto L7;
        GameInfo r0 = r4.getGameInfo();
        if (r0 == null) goto L7;
        String r1 = r0.gid;
    L8:
        r6.append(r1);
        boolean r2 = false;
        com.yy.base.logger.m.l("GameHistorySessionService", r6.toString(), new Object[0]);
        if (r4 == null) goto L15;
        GameInfo r7 = r4.getGameInfo();
        if (r7 == null) goto L15;
        if (r7.isPkGame() != true) goto L15;
        r2 = true;
    L15:
        if (r2 == false) goto L18;
        this.h = true;
        u();
        return;
    L18:
        return;
    L7:
        r1 = null;
        goto L8
    }

    @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
    public void onPreloadGame(@Nullable final j r6) {
        super.onPreloadGame(r6);
        Integer r0 = null;
        if (r6 == null) goto L7;
        GameInfo r1 = r6.getGameInfo();
        if (r1 == null) goto L7;
        String r2 = r1.gid;
    L8:
        StringBuilder r3 = new StringBuilder();
        r3.append("onPreloadGame gid ");
        r3.append(r2);
        r3.append(" gameMode ");
        if (r6 == null) goto L13;
        GameInfo r4 = r6.getGameInfo();
        if (r4 == null) goto L13;
        r0 = Integer.valueOf(r4.getGameMode());
    L13:
        r3.append(r0);
        String r5 = r3.toString();
        boolean r7 = false;
        com.yy.base.logger.m.l("GameHistorySessionService", r5, new Object[0]);
        this.j = 0;
        this.k = "";
        if (r2 != null) goto L16;
        return;
    L16:
        LcAdConfig r8 = com.yy.appbase.unifyconfig.config.g.c.d(r2);
        if (r8 == null) goto L20;
        this.k = r2;
        x(r8);
        return;
    L20:
        GameInfo r9 = r6.getGameInfo();
        if (r9 != null) goto L23;
    L25:
        if (r7 == true) goto L27;
        return;
    L27:
        if (com.yy.appbase.abtest.newab.d.l.t().matchB() == false) goto L32;
        this.d.a(new GetJointOpGameAdStategyReq(r2, 0L)).a().a(new AnonymousClass2(r6, this)).a(AnonymousClass3.INSTANCE);
        return;
    L32:
        return;
    L23:
        if (r9.getGameMode() != 9) goto L25;
        r7 = true;
    L7:
        r2 = null;
        goto L8
    }
}
