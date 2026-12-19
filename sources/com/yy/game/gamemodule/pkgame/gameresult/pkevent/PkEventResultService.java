package com.yy.game.gamemodule.pkgame.gameresult.pkevent;

import com.live.party.R;
import com.squareup.wire.ProtoAdapter;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.bean.GameDef;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.game.service.v;
import com.yy.hiyo.proto.i0;
import com.yy.hiyo.proto.p0;
import com.yy.hiyo.proto.r0;
import commodity.CommodityType;
import commodity.EntityType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.financecenter.BagCommodity;
import net.ihago.money.api.financecenter.GetBagCommodityReq;
import net.ihago.money.api.financecenter.GetBagCommodityRes;
import net.ihago.ymicro.api.pkgameactivity.CardInfo;
import net.ihago.ymicro.api.pkgameactivity.DanInfo;
import net.ihago.ymicro.api.pkgameactivity.ErrCode;
import net.ihago.ymicro.api.pkgameactivity.GetDanConfReq;
import net.ihago.ymicro.api.pkgameactivity.GetDanConfRes;
import net.ihago.ymicro.api.pkgameactivity.GetGameResultReq;
import net.ihago.ymicro.api.pkgameactivity.GetGameResultRes;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class PkEventResultService {

    @NotNull
    private final com.yy.game.gamemodule.pkgame.gameresult.l a;

    @NotNull
    private final net.ihago.ymicro.api.pkgameactivity.a b;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[GameDef.GameResult.values().length];
            r0[GameDef.GameResult.GAME_WIN.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[GameDef.GameResult.GAME_DRAW.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ PkEventResultService a;
        final /* synthetic */ Function0 b;
        final /* synthetic */ Function0 c;

        public b(PkEventResultService r1, Function0 r2, Function0 r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.base.logger.m.l("PkEventResultService", "checkCoins start", new Object[0]);
            if (((v) ServiceManagerProxy.getService(v.class)).M().getCoinsForPk() <= 0) goto L6;
            int r0 = ((v) ServiceManagerProxy.getService(v.class)).M().getCoinsForPk();
        L5:
            int r7 = r0;
        L12:
            p0.a r1 = p0.a;
            Object r2 = net.ihago.money.api.financecenter.a.class.newInstance();
            Intrinsics.checkNotNullExpressionValue(r2, "T::class.java.newInstance()");
            GetBagCommodityReq r3 = new GetBagCommodityReq.Builder().app_name("olaparty").entity_type(EntityType.EntityTypeUser).entity_id(String.valueOf(com.yy.appbase.account.b.n())).commodity_type(CommodityType.CommodityTypeGameCurrency).commodity_id(1827L).build();
            Intrinsics.checkNotNullExpressionValue(r3, "Builder()\n              …\n                .build()");
            GetBagCommodityRes r4 = (GetBagCommodityRes) ((net.ihago.money.api.financecenter.a) ((com.yy.hiyo.proto.l) r2)).a(r3).e().getRes();
            if (r4 == null) goto L17;
            BagCommodity r5 = r4.item;
            if (r5 == null) goto L17;
            Long r6 = r5.count;
        L19:
            if (r6 != null) goto L21;
            long r8 = 0;
        L22:
            com.yy.base.logger.m.l("PkEventResultService", "checkCoins, minCoins: " + r7 + ", myCoins: " + r8, new Object[0]);
            u.X(new c(r8, r7, this.b, this.c), 0);
            return;
        L21:
            r8 = r6.longValue();
        L17:
            r6 = null;
            goto L19
        L6:
            GetDanConfRes r9 = (GetDanConfRes) PkEventResultService.a(this.a).a(new GetDanConfReq()).e().getRes();
            if (r9 == null) goto L11;
            Long r10 = r9.coin_for_pk;
            if (r10 == null) goto L11;
            r0 = (int) r10.longValue();
        L11:
            r7 = 1;
            goto L12
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ int b;
        final /* synthetic */ Function0 c;
        final /* synthetic */ Function0 d;

        public c(long r1, int r3, Function0 r4, Function0 r5) {
            this.a = r1;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a < this.b) goto L5;
            Function0 r0 = this.c;
        L6:
            r0.invoke();
            return;
        L5:
            r0 = this.d;
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ PkEventResultService a;
        final /* synthetic */ GameDef.GameResult b;
        final /* synthetic */ Function1 c;

        public d(PkEventResultService r1, GameDef.GameResult r2, Function1 r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String r0 = PkEventResultService.b(this.a).xa().getGameInfo().gid;
            if (r0 != null) goto L5;
            String r3 = "";
        L6:
            String r1 = PkEventResultService.b(this.a).xa().getRoomid();
            if (r1 != null) goto L9;
            String r4 = "";
        L10:
            com.yy.base.logger.m.l("PkEventResultService", "requestResult gid " + r3 + ", pkId " + r4, new Object[0]);
            PkEventResultService.c(this.a, r3, r4, this.b, new Ref$IntRef(), this.c);
            return;
        L9:
            r4 = r1;
            goto L10
        L5:
            r3 = r0;
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ Function1 a;
        final /* synthetic */ com.yy.game.gamemodule.pkgame.gameresult.pkevent.f b;

        public e(Function1 r1, com.yy.game.gamemodule.pkgame.gameresult.pkevent.f r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke(this.b);
        }
    }

    @SourceDebugExtension
    public static final class f implements Runnable {
        final /* synthetic */ Function1 a;
        final /* synthetic */ com.yy.game.gamemodule.pkgame.gameresult.pkevent.f b;

        public f(Function1 r1, com.yy.game.gamemodule.pkgame.gameresult.pkevent.f r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke(this.b);
            ToastUtils.r(x0.k(R.string.unknown_error_occurred));
        }
    }

    public PkEventResultService(@NotNull com.yy.game.gamemodule.pkgame.gameresult.l r2) {
        Intrinsics.checkNotNullParameter(r2, "uiCallbacks");
        this.a = r2;
        p0.a r3 = p0.a;
        Object r4 = net.ihago.ymicro.api.pkgameactivity.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r4, "T::class.java.newInstance()");
        this.b = (net.ihago.ymicro.api.pkgameactivity.a) ((com.yy.hiyo.proto.l) r4);
    }

    public static final /* synthetic */ net.ihago.ymicro.api.pkgameactivity.a a(PkEventResultService r0) {
        return r0.b;
    }

    public static final /* synthetic */ com.yy.game.gamemodule.pkgame.gameresult.l b(PkEventResultService r0) {
        return r0.a;
    }

    public static final /* synthetic */ void c(PkEventResultService r0, String r1, String r2, GameDef.GameResult r3, Ref$IntRef r4, Function1 r5) {
        i(r0, r1, r2, r3, r4, r5);
    }

    public static final /* synthetic */ void d(PkEventResultService r0) {
        r0.k();
    }

    private final void f(Function0<Unit> r5, Function0<Unit> r6) {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new b(this, r5, r6), 0, r0.a());
    }

    private static final void i(PkEventResultService r26, String r27, String r28, GameDef.GameResult r29, Ref$IntRef r30, Function1<? super com.yy.game.gamemodule.pkgame.gameresult.pkevent.f, Unit> r31) {
        net.ihago.ymicro.api.pkgameactivity.a r4 = r26.b;
        GetGameResultReq r5 = new GetGameResultReq.Builder().gid(r27).room_id(r28).build();
        Intrinsics.checkNotNullExpressionValue(r5, "Builder()\n              …                 .build()");
        i0<RES> r6 = r4.b(r5).e();
        StringBuilder r7 = new StringBuilder();
        r7.append("requestResult, rpcResult ");
        GetGameResultRes r8 = (GetGameResultRes) r6.getRes();
        String r9 = null;
        if (r8 == null) goto L5;
        String r10 = s.a(r8);
    L6:
        r7.append(r10);
        com.yy.base.logger.m.l("PkEventResultService", r7.toString(), new Object[0]);
        if ((r6 instanceof r0) == false) goto L48;
        Object r2 = ((r0) r6).f();
        Intrinsics.e(r2);
        GetGameResultRes r3 = (GetGameResultRes) r2;
        CardInfo r15 = r3.use_prop;
        Intrinsics.checkNotNullExpressionValue(r15, "it.use_prop");
        Boolean r11 = r3.is_win;
        Intrinsics.checkNotNullExpressionValue(r11, "it.is_win");
        if (r11.booleanValue() == false) goto L11;
    L16:
        boolean r16 = true;
    L17:
        int r12 = (int) r3.dan_diff.longValue();
        if (r12 == (-1)) goto L22;
        if (r12 == 1) goto L21;
        com.yy.game.gamemodule.pkgame.gameresult.pkevent.b r13 = com.yy.game.gamemodule.pkgame.gameresult.pkevent.b.C0892b.a;
    L23:
        com.yy.game.gamemodule.pkgame.gameresult.pkevent.b r17 = r13;
        DanInfo r14 = r3.dan;
        Intrinsics.checkNotNullExpressionValue(r14, "it.dan");
        Boolean r18 = r3.is_win;
        Intrinsics.checkNotNullExpressionValue(r18, "it.is_win");
        if (r18.booleanValue() == false) goto L28;
        Long r19 = r3.win_streak;
        Intrinsics.checkNotNullExpressionValue(r19, "it.win_streak");
        if (r19.longValue() <= 1) goto L28;
        boolean r110 = true;
    L29:
        int r20 = (int) r3.win_streak.longValue();
        long r111 = r3.current_integral.longValue();
        Long r21 = r3.this_game_integral;
        Intrinsics.checkNotNullExpressionValue(r21, "it.this_game_integral");
        com.yy.game.gamemodule.pkgame.gameresult.pkevent.f r22 = new com.yy.game.gamemodule.pkgame.gameresult.pkevent.f(r15, r16, r17, r14, r110, r20, (int) (r111 - r21.longValue()), (int) r3.current_integral.longValue(), (int) r3.next_dan_integral.longValue(), (int) r3.win_rate.longValue());
        com.yy.base.logger.m.l("PkEventResultService", "requestResult, success " + r22, new Object[0]);
        u.X(new e(r31, r22), 0);
        com.yy.game.module.matchgame.service.a r23 = com.yy.game.module.matchgame.service.a.a;
        int r1 = a.a[r29.ordinal()];
        if (r1 != 1) goto L32;
        String r24 = "1";
    L36:
        String r25 = r24;
        Long r32 = r3.dan_diff;
        Intrinsics.checkNotNullExpressionValue(r32, "it.dan_diff");
        if (r32.longValue() <= 0) goto L39;
        boolean r33 = true;
    L40:
        com.yy.hiyo.game.service.bean.j r0 = r26.a.K2();
        if (r0 == null) goto L45;
        UserInfoKS r34 = r0.getOtherUserInfo();
        if (r34 == null) goto L45;
        long r112 = r34.uid;
    L46:
        r23.g(r25, r33, r28, r112);
        return;
    L45:
        r112 = 0;
        goto L46
    L39:
        r33 = false;
        goto L40
    L32:
        if (r1 == 2) goto L34;
        r24 = "-1";
        goto L36
    L34:
        r24 = "0";
    L28:
        r110 = false;
        goto L29
    L21:
        r13 = com.yy.game.gamemodule.pkgame.gameresult.pkevent.b.c.a;
        goto L23
    L22:
        r13 = com.yy.game.gamemodule.pkgame.gameresult.pkevent.b.a.a;
        goto L23
    L11:
        if (r29 == GameDef.GameResult.GAME_WIN) goto L16;
        if (r29 == GameDef.GameResult.GAME_DRAW) goto L16;
        r16 = false;
        goto L17
    L48:
        if ((r6 instanceof com.yy.hiyo.proto.g) == false) goto L60;
        StringBuilder r35 = new StringBuilder();
        r35.append("requestResult, fail code ");
        com.yy.hiyo.proto.g r36 = (com.yy.hiyo.proto.g) r6;
        r35.append(r36.a());
        r35.append(", msg ");
        r35.append(r36.b());
        r35.append(", ");
        GetGameResultRes r37 = (GetGameResultRes) r6.getRes();
        if (r37 == null) goto L52;
        r9 = s.a(r37);
    L52:
        r35.append(r9);
        com.yy.base.logger.m.d("PkEventResultService", r35.toString(), new Object[0]);
        if (((int) r36.a()) != ErrCode.GAME_RESULT_NOT_FOUND.getValue()) goto L57;
        int r38 = r30.element;
        if (r38 >= 15) goto L57;
        r30.element = r38 + 1;
        com.yy.base.logger.m.w("PkEventResultService", "requestResult, 还没有结果，delay 查询, 第 " + r30.element + " 次", new Object[0]);
        Thread.yield();
        Thread.sleep(300);
        i(r26, r27, r28, r29, r30, r31);
        return;
    L57:
        com.yy.base.logger.m.d("PkEventResultService", "requestResult, 服务器异常", new Object[0]);
        ProtoAdapter<CardInfo> r39 = CardInfo.ADAPTER;
        ByteString r40 = ByteString.EMPTY;
        CardInfo r113 = r39.decode(r40).newBuilder().icon("").id(0L).content("").build();
        Intrinsics.checkNotNullExpressionValue(r113, "ADAPTER.decode(ByteStrin…                 .build()");
        com.yy.game.gamemodule.pkgame.gameresult.pkevent.b.C0892b r114 = com.yy.game.gamemodule.pkgame.gameresult.pkevent.b.C0892b.a;
        DanInfo r41 = DanInfo.ADAPTER.decode(r40);
        Intrinsics.checkNotNullExpressionValue(r41, "ADAPTER.decode(ByteString.EMPTY)");
        u.X(new f(r31, new com.yy.game.gamemodule.pkgame.gameresult.pkevent.f(r113, false, r114, r41, false, 0, 100, 100, 100, 0)), 0);
        return;
    L60:
        return;
    L5:
        r10 = null;
        goto L6
    }

    private final void k() {
        com.yy.base.logger.m.l("PkEventResultService", "startMatch", new Object[0]);
        com.yy.hiyo.game.service.bean.i r0 = new com.yy.hiyo.game.service.bean.i(GameContextDef$JoinFrom.FROM_HOME_GAME_H5_TAB_EVENT_RESULT);
        r0.addAllExtendValue(this.a.K2().getExtendData());
        r0.addExtendValue("first_ent_type", 17);
        r0.addExtendValue("second_ent_type", 1);
        r0.addExtendValue("third_ent_type", 1);
        ((com.yy.hiyo.game.service.f) ServiceManagerProxy.getService(com.yy.hiyo.game.service.f.class)).R6(this.a.xa().getGameInfo(), r0, null);
    }

    public final void e() {
        com.yy.base.logger.m.l("PkEventResultService", "changeGame", new Object[0]);
        ((com.yy.appbase.service.h) ServiceManagerProxy.getService(com.yy.appbase.service.h.class)).mN().k2().o(true);
        ((h0) ServiceManagerProxy.getService(h0.class)).Ih("home_game_h5_tab", com.yy.appbase.web.h.x, "{}");
        com.yy.game.module.matchgame.service.a.c(com.yy.game.module.matchgame.service.a.a, "pk_change_game_click", null, 2, null);
    }

    public final void g() {
        com.yy.base.logger.m.l("PkEventResultService", "playAgain", new Object[0]);
        f(new PkEventResultService$playAgain$1(this), PkEventResultService$playAgain$2.INSTANCE);
        com.yy.game.module.matchgame.service.a.c(com.yy.game.module.matchgame.service.a.a, "pk_play_again_click", null, 2, null);
    }

    public final void h(@NotNull GameDef.GameResult r5, @NotNull Function1<? super com.yy.game.gamemodule.pkgame.gameresult.pkevent.f, Unit> r6) {
        Intrinsics.checkNotNullParameter(r5, "gameResult");
        Intrinsics.checkNotNullParameter(r6, "next");
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new d(this, r5, r6), 0, r0.a());
    }

    public final void j(@NotNull com.yy.game.gamemodule.pkgame.gameresult.pkevent.f r10, boolean r11, boolean r12, int r13, @NotNull String r14, int r15) {
        Intrinsics.checkNotNullParameter(r10, "result");
        Intrinsics.checkNotNullParameter(r14, "level");
        PkEventResultService_ShareKt.l(this, this.a, r10, r11, r12, r13, r14, r15);
    }
}
