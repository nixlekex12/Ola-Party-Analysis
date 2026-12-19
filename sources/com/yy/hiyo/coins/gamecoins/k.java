package com.yy.hiyo.coins.gamecoins;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Message;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.GameHistoryBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.dialog.k0;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.g1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.game.base.FilterRunnable;
import com.yy.hiyo.game.base.bean.CheckGoinConifg;
import com.yy.hiyo.game.base.bean.CoinGradeInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.gamemode.IGameFliterInterface;
import common.Header;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.act.api.goldcoingame.BaseRsp;
import net.ihago.act.api.goldcoingame.BatchGetUserCoinInfoRsp;
import net.ihago.act.api.goldcoingame.DoubleProcessCoinInfo;
import net.ihago.act.api.goldcoingame.DoubleProcessState;
import net.ihago.act.api.goldcoingame.DoubleProcessStatusNotify;
import net.ihago.act.api.goldcoingame.DoubleProssStatus;
import net.ihago.act.api.goldcoingame.GameResult;
import net.ihago.act.api.goldcoingame.GameResultState;
import net.ihago.act.api.goldcoingame.GameType;
import net.ihago.act.api.goldcoingame.GetDoubleProcessStatusRsp;
import net.ihago.act.api.goldcoingame.GetUserResultCoinInfoRsp;
import net.ihago.act.api.goldcoingame.GoldCoinGameUri;
import net.ihago.act.api.goldcoingame.NotifyCode;
import net.ihago.act.api.goldcoingame.ProcessOverCode;
import net.ihago.act.api.goldcoingame.RetCode;
import net.ihago.act.api.goldcoingame.StartDoubleProcessRsp;
import net.ihago.act.api.goldcoingame.SystemAwardInfo;
import net.ihago.act.api.goldcoingame.UpdateDoubleProcessStatusRsp;
import net.ihago.act.api.goldcoingame.UserCoinInfo;
import net.ihago.act.api.goldcoingame.UserResultInfo;
import net.ihago.rec.srv.home.GoldCoinGradeType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class k extends com.yy.framework.core.l {
    private boolean A;

    @NotNull
    private final List<Runnable> B;

    @Nullable
    private k0 C;
    private w D;
    private boolean E;

    @NotNull
    private final Runnable F;

    @NotNull
    private Runnable G;

    @NotNull
    private final j H;

    @NotNull
    private final a I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @NotNull
    private final f f959J;

    @NotNull
    private final d K;

    @NotNull
    private final c L;

    @NotNull
    private final e M;

    @NotNull
    private final b N;

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @Nullable
    private GameInfo d;

    @Nullable
    private com.yy.hiyo.game.service.bean.a f;

    @Nullable
    private GameCoinsWindow g;

    @Nullable
    private Runnable h;

    @NotNull
    private final LinkedHashMap<Long, com.yy.hiyo.coins.gamecoins.bean.b> i;
    private boolean j;

    @Nullable
    private List<Long> k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private long q;
    private int r;

    @Nullable
    private String s;

    @Nullable
    private String t;
    private boolean u;
    private boolean v;
    private int w;
    private long x;
    private int y;

    @Nullable
    private Runnable z;

    public static final class a implements com.yy.appbase.callback.b<UpdateDoubleProcessStatusRsp> {
        final /* synthetic */ k a;

        a(k r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(UpdateDoubleProcessStatusRsp r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.base.logger.m.d(k.bP(this.a), "update double state error!!!" + r2, new Object[0]);
        }

        public void a(@Nullable UpdateDoubleProcessStatusRsp r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.base.logger.m.l(k.bP(this.a), "update double state success," + r3, new Object[0]);
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.hiyo.proto.callback.f<DoubleProcessStatusNotify> {
        final /* synthetic */ k a;

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a = null;

            static {
                int[] r0 = new int[DoubleProcessState.values().length];
                r0[DoubleProcessState.kOver.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
            L4:
                a = r0;
            }
        }

        b(k r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(DoubleProcessStatusNotify r0, k r1) {
            d(r0, r1);
        }

        public static /* synthetic */ void b(DoubleProssStatus r0, int r1, k r2) {
            e(r0, r1, r2);
        }

        private static final void d(DoubleProcessStatusNotify r26, final k r27) {
            Intrinsics.checkNotNullParameter(r26, "$notify");
            Intrinsics.checkNotNullParameter(r27, "this$0");
            if (r26.uri == GoldCoinGameUri.UriDoubleProcessStatusNotify) goto L5;
            return;
        L5:
            if (Intrinsics.c(r26.header.roomid, k.KO(r27)) == true) goto L8;
            com.yy.base.logger.m.d(k.bP(r27), "RoomId not equal!!!, cur:" + k.KO(r27) + ", input:" + r26.header.roomid, new Object[0]);
            return;
        L8:
            final DoubleProssStatus r0 = r26.status;
            int r2 = r0.code.getValue();
            if (r2 != NotifyCode.kNotEnoughPerson.getValue()) goto L12;
            com.yy.base.logger.m.d(k.bP(r27), "user not enough to play", new Object[0]);
            com.yy.base.taskexecutor.u.Y(k.RO(r27));
            ToastUtils.l(k.WO(r27), R.string.tips_unknown_error);
            k.EO(r27, false);
            return;
        L12:
            com.yy.base.taskexecutor.u.Y(k.SO(r27));
            com.yy.base.taskexecutor.u.X(k.SO(r27), 8000);
            k.XO(r27).a();
            Integer r4 = r0.round;
            Intrinsics.checkNotNullExpressionValue(r4, "status.round");
            k.sP(r27, r4.intValue());
            Integer r5 = r0.step;
            Intrinsics.checkNotNullExpressionValue(r5, "status.step");
            k.vP(r27, r5.intValue());
            DoubleProcessCoinInfo r6 = r0.coin;
            DoubleProcessState r7 = r0.next_state;
            Integer r8 = r6.unit;
            Integer r9 = r6.ratio;
            Intrinsics.checkNotNullExpressionValue(r9, "ratio");
            k.qP(r27, r9.intValue());
            k.uP(r27, r0.next_state.getValue());
            Long r10 = r0.sequence;
            Intrinsics.checkNotNullExpressionValue(r10, "status.sequence");
            k.tP(r27, r10.longValue());
            k.pP(r27, r0.over_code.getValue());
            int r11 = r9.intValue();
            Intrinsics.checkNotNullExpressionValue(r8, "unit");
            final int r12 = r11 * r8.intValue();
            Long r13 = r0.last_player;
            Long r14 = r0.next_player;
            GameCoinsWindow r15 = k.ZO(r27);
            if (r15 == null) goto L15;
            Intrinsics.checkNotNullExpressionValue(r13, "lastPlayer");
            long r16 = r13.longValue();
            int r17 = r9.intValue();
            Boolean r18 = r0.is_last_double;
            Intrinsics.checkNotNullExpressionValue(r18, "status.is_last_double");
            r15.A9(r16, new com.yy.hiyo.coins.gamecoins.bean.a(r17, r18.booleanValue(), r12, r2));
        L15:
            Long r3 = r0.next_player;
            Intrinsics.checkNotNullExpressionValue(r3, "status.next_player");
            long r19 = k.FO(r27, r3.longValue()).a();
            Map<Long, Long> r20 = r0.accounts;
            Intrinsics.checkNotNullExpressionValue(r20, "status.accounts");
            Iterator<Map.Entry<Long, Long>> r21 = r20.entrySet().iterator();
        L17:
            if (r21.hasNext() == false) goto L24;
            Map.Entry<Long, Long> r110 = r21.next();
            Long r111 = r110.getKey();
            Intrinsics.checkNotNullExpressionValue(r111, "it.key");
            com.yy.hiyo.coins.gamecoins.bean.b r112 = k.FO(r27, r111.longValue());
            Long r113 = r110.getValue();
            Intrinsics.checkNotNullExpressionValue(r113, "it.value");
            long r114 = r19;
            r112.c(r113.longValue());
            if (k.aP(r27) == 0) goto L22;
            Long r115 = r110.getValue();
            Intrinsics.checkNotNullExpressionValue(r115, "it.value");
            if (r115.longValue() < k.aP(r27)) goto L22;
        L23:
            r19 = r114;
        L22:
            Long r116 = r110.getValue();
            Intrinsics.checkNotNullExpressionValue(r116, "it.value");
            k.AP(r27, r116.longValue());
            goto L23
        L24:
            long r117 = r19;
            k.oP(r27, r8.intValue() * r9.intValue());
            int r22 = r8.intValue() * r9.intValue();
            if (k.eP(r27) == false) goto L34;
            CoinGradeInfo r118 = k.GO(r27);
            if (r118 == null) goto L29;
            List<Integer> r119 = r118.getMagnifications();
        L31:
            if (com.yy.base.utils.r.f(r119) == true) goto L33;
            Intrinsics.e(r119);
            int r120 = r119.get(0).intValue();
        L35:
            int r23 = r22 * r120;
            GameInfo r121 = k.HO(r27);
            if (r121 != null) goto L38;
        L40:
            boolean r122 = false;
        L41:
            if (r122 == false) goto L43;
            r23 = r23 / 3;
        L43:
            long r123 = r23;
            if (k.aP(r27) < r123) goto L46;
            boolean r124 = true;
        L47:
            com.yy.hiyo.coins.gamecoins.bean.b r24 = (com.yy.hiyo.coins.gamecoins.bean.b) k.dP(r27).get(Long.valueOf(com.yy.appbase.account.b.n()));
            if (r24 == null) goto L50;
            long r125 = r24.a();
        L52:
            if (r125 < r123) goto L54;
            boolean r25 = true;
        L55:
            GameCoinsWindow r126 = k.ZO(r27);
            if (r126 == null) goto L58;
            Intrinsics.checkNotNullExpressionValue(r14, "nextPlayer");
            r126.J6(r124, r14.longValue(), k.LO(r27));
        L58:
            GameCoinsWindow r28 = k.ZO(r27);
            if (r28 == null) goto L61;
            int r29 = r8.intValue() * r9.intValue();
            long r210 = k.aP(r27);
            Intrinsics.checkNotNullExpressionValue(r14, "nextPlayer");
            r28.u4(r29, r210, r14.longValue());
        L61:
            com.yy.base.logger.m.l(k.bP(r27), "notify data: code:" + r2 + ", overcode:" + r0.over_code + " round:" + k.LO(r27) + ", step:" + k.OO(r27) + ", unit:" + r8 + ", ratio:" + r9 + ", lastUid:" + r13 + ", lastDouble:" + r0.is_last_double + ", nextUid:" + r14 + ", seqId:" + k.MO(r27) + ", currentState:" + k.NO(r27) + " , nextPlayerCoins:" + r117, new Object[0]);
            if (r7 != null) goto L64;
            int r30 = -1;
        L66:
            if (r30 != 1) goto L68;
            Runnable r31 = new m(r0, r12, r27);
            long r32 = 2000;
        L69:
            com.yy.base.taskexecutor.u.X(r31, r32);
            GameCoinsWindow r33 = k.ZO(r27);
            if (r33 == null) goto L90;
            String r34 = "";
            if (r0.over_code.getValue() != ProcessOverCode.kOverNormal.getValue()) goto L89;
            long r35 = com.yy.appbase.account.b.n();
            if (r14 != null) goto L77;
        L78:
            int r36 = R.string.tips_double_wait;
        L79:
            r34 = x0.k(r36);
            goto L89
        L77:
            if (r14.longValue() != r35) goto L78;
            if (r25 == false) goto L86;
            if (r124 == false) goto L86;
            if (k.LO(r27) != 2) goto L89;
            r36 = R.string.tips_double_again;
        L86:
            if (r25 == false) goto L88;
            r36 = R.string.tips_coins_not_enough;
            goto L79
        L88:
            r36 = R.string.tips_my_coins_not_enough_to_double;
        L89:
            Intrinsics.checkNotNullExpressionValue(r34, "when (status.over_code.v…                        }");
            r33.u0(r34);
        L90:
            Intrinsics.checkNotNullExpressionValue(r0, "status");
            k.jP(r27, r0);
            return;
        L68:
            com.yy.base.taskexecutor.u.Y(k.cP(r27));
            r31 = k.cP(r27);
            r32 = 6000;
            goto L69
        L64:
            r30 = a.a[r7.ordinal()];
            goto L66
        L54:
            r25 = false;
            goto L55
        L50:
            r125 = 0;
            goto L52
        L46:
            r124 = false;
            goto L47
        L38:
            if (r121.getGameMode() != 4) goto L40;
            r122 = true;
            goto L41
        L33:
            r120 = 1;
            goto L35
        L29:
            r119 = null;
            goto L31
        L34:
            r120 = 2;
            goto L35
        }

        private static final void e(DoubleProssStatus r3, int r4, k r5) {
            Intrinsics.checkNotNullParameter(r5, "this$0");
            if (r3.type.getValue() != GameType.k1V1.getValue()) goto L5;
            int r6 = r4;
        L6:
            GameCoinsWindow r0 = k.ZO(r5);
            if (r0 == null) goto L9;
            r0.Hb(r4, r4, r6);
        L9:
            k.lP(r5, 3);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20030225").p("function_id", "coin_finish_pg_show"));
            com.yy.base.taskexecutor.u.W(k.RO(r5));
            com.yy.base.logger.m.l(k.bP(r5), "over double, lose:" + r6 + ", win:" + r4, new Object[0]);
            return;
        L5:
            r6 = r4 / 3;
            goto L6
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void c(@NotNull final DoubleProcessStatusNotify r4) {
            Intrinsics.checkNotNullParameter(r4, "notify");
            final k r0 = this.a;
            Runnable r1 = new com.yy.hiyo.coins.gamecoins.l(r4, r0);
            List r5 = k.VO(this.a);
            k r2 = this.a;
            monitor-enter(r5);
        L10:
            th = move-exception;
            throw th;
        L5:
            if (k.UO(r2) == false) goto L7;
            r1.run();     // Catch: Throwable -> L10
            Unit r3 = Unit.a;     // Catch: Throwable -> L10
        L8:
            monitor-exit(r5);
            return;
        L7:
            k.VO(r2).add(r1);     // Catch: Throwable -> L10
            goto L8
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.act.api.goldcoingame";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            c((DoubleProcessStatusNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public static final class c implements com.yy.hiyo.coins.gamecoins.interfaces.c {
        final /* synthetic */ k a;

        c(k r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.coins.gamecoins.interfaces.c
        @Nullable
        public CoinGradeInfo a() {
            return k.GO(this.a);
        }

        @Override // com.yy.hiyo.coins.gamecoins.interfaces.c
        public int b() {
            return k.IO(this.a);
        }

        @Override // com.yy.hiyo.coins.gamecoins.interfaces.c
        public void c(boolean r13) {
            com.yy.base.logger.m.l(k.bP(this.a), "on self double,result: " + r13, new Object[0]);
            GameCoinsWindow r0 = k.ZO(this.a);
            if (r0 == null) goto L5;
            r0.p5();
        L5:
            w r1 = k.YO(this.a);
            if (r1 != null) goto L8;
            Intrinsics.x("mGameDataModle");
            r1 = null;
        L8:
            w r2 = r1;
            GameInfo r3 = k.HO(this.a);
            if (r3 == null) goto L11;
            int r4 = r3.getGameMode();
        L12:
            r2.L(false, r13, r4, k.LO(this.a), k.OO(this.a), k.JO(this.a), k.NO(this.a), k.MO(this.a), k.PO(this.a));
            return;
        L11:
            r4 = 1;
            goto L12
        }

        @Override // com.yy.hiyo.coins.gamecoins.interfaces.c
        public void d(int r15) {
            com.yy.base.logger.m.l(k.bP(this.a), "onMultiClick,multiple: " + r15, new Object[0]);
            GameCoinsWindow r0 = k.ZO(this.a);
            if (r0 == null) goto L5;
            r0.p5();
        L5:
            w r1 = k.YO(this.a);
            if (r1 != null) goto L8;
            Intrinsics.x("mGameDataModle");
            r1 = null;
        L8:
            w r3 = r1;
            if (r15 == 1) goto L11;
            boolean r5 = true;
        L12:
            GameInfo r2 = k.HO(this.a);
            if (r2 == null) goto L15;
            int r6 = r2.getGameMode();
        L16:
            r3.L(true, r5, r6, k.LO(this.a), k.OO(this.a), r15, k.NO(this.a), k.MO(this.a), k.PO(this.a));
            return;
        L15:
            r6 = 1;
            goto L16
        L11:
            r5 = false;
            goto L12
        }

        @Override // com.yy.hiyo.coins.gamecoins.interfaces.c
        public long e() {
            return k.aP(this.a);
        }

        @Override // com.yy.hiyo.coins.gamecoins.interfaces.c
        public boolean f() {
            if (k.ZO(this.a) == null) goto L7;
            GameCoinsWindow r0 = k.ZO(this.a);
            Intrinsics.e(r0);
            if (r0.isAnimating() == false) goto L7;
            return true;
        L7:
            return false;
        }
    }

    public static final class d implements IGameFliterInterface {
        final /* synthetic */ k a;

        d(k r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.base.gamemode.IGameFliterInterface
        public boolean filter(@Nullable FilterRunnable r6) {
            com.yy.base.logger.m.l(k.bP(this.a), "filter isHandling:" + k.hP(this.a), new Object[0]);
            if (k.hP(this.a) == false) goto L5;
            return false;
        L5:
            k.yP(this.a, true);
            k.kP(this.a);
            k.dP(this.a).clear();
            k.wP(this.a, r6);
            k r0 = this.a;
            if (r6 == null) goto L8;
            GameInfo r3 = r6.gameInfo;
        L9:
            k.nP(r0, r3);
            k r1 = this.a;
            if (r6 == null) goto L12;
            com.yy.hiyo.game.service.bean.a r7 = r6.gameContext;
        L13:
            k.xP(r1, r7);
            com.yy.hiyo.game.service.bean.a r8 = k.TO(this.a);
            if ((r8 instanceof com.yy.hiyo.game.service.bean.j) == false) goto L16;
            com.yy.hiyo.game.service.bean.j r9 = (com.yy.hiyo.game.service.bean.j) r8;
        L17:
            if (r9 == null) goto L23;
            k r2 = this.a;
            ((com.yy.hiyo.coins.base.g) r2.getServiceManager().U(com.yy.hiyo.coins.base.g.class)).wi().h(r9.getPlayerSessionId());
            k.rP(r2, r9.getPlayerSessionId());
            GameInfo r4 = r9.getGameInfo();
            if (r4 == null) goto L21;
            String r5 = r4.gid;
        L22:
            k.mP(r2, r5);
            com.yy.base.logger.m.l(k.bP(r2), "enter roomId:" + r9.getPlayerSessionId(), new Object[0]);
            goto L23
        L21:
            r5 = null;
        L23:
            com.yy.hiyo.game.service.bean.a r10 = k.TO(this.a);
            if ((r10 instanceof com.yy.hiyo.game.service.bean.teamgame.a) == false) goto L26;
            com.yy.hiyo.game.service.bean.teamgame.a r11 = (com.yy.hiyo.game.service.bean.teamgame.a) r10;
        L27:
            if (r11 == null) goto L29;
            com.yy.base.logger.m.l(k.bP(this.a), "enterteamId:" + r11, new Object[0]);
        L29:
            k r12 = this.a;
            boolean r13 = k.fP(r12);
            if (r13 == false) goto L32;
            k.iP(r12);
        L33:
            com.yy.base.logger.m.l(k.bP(r12), "handle coin game,handle:" + r13, new Object[0]);
            return r13;
        L32:
            k.wP(r12, null);
            k.nP(r12, null);
            k.xP(r12, null);
            k.yP(r12, false);
            goto L33
        L26:
            r11 = null;
            goto L27
        L16:
            r9 = null;
            goto L17
        L12:
            r7 = null;
            goto L13
        L8:
            r3 = null;
            goto L9
        }

        @Override // com.yy.hiyo.game.base.gamemode.IGameFliterInterface
        public int getFilterPriority() {
            return 1;
        }
    }

    @SourceDebugExtension
    public static final class e implements com.yy.hiyo.coins.gamecoins.interfaces.f {
        final /* synthetic */ k a;

        e(k r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.coins.gamecoins.interfaces.f
        public void a(@NotNull Map<Long, ? extends GameHistoryBean> r10) {
            Intrinsics.checkNotNullParameter(r10, "map");
            ArrayList r0 = new ArrayList();
            Iterator<T> r1 = r10.keySet().iterator();
            int r3 = 0;
        L4:
            if (r1.hasNext() == false) goto L15;
            Object r4 = r1.next();
            int r5 = r3 + 1;
            if (r3 >= 0) goto L8;
            kotlin.collections.r.v();
        L8:
            long r6 = ((Number) r4).longValue();
            long r7 = com.yy.appbase.account.b.n();
            GameHistoryBean r8 = r10.get(Long.valueOf(r6));
            if (r6 == r7) goto L12;
            if (r8 == null) goto L14;
            r0.add(0, r8);
        L14:
            r3 = r5;
            goto L4
        L12:
            if (r8 == null) goto L14;
            r0.add(r8);
            goto L14
        L15:
            GameCoinsWindow r11 = k.ZO(this.a);
            if (r11 == null) goto L24;
            r11.setGameHistory(r0);
            return;
        }

        @Override // com.yy.hiyo.coins.gamecoins.interfaces.f
        public void onError(int r1, @NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        }
    }

    public static final class f extends com.yy.hiyo.game.service.protocol.a {
        final /* synthetic */ k a;

        f(k r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onGameExited(@Nullable com.yy.hiyo.game.service.bean.j r2, int r3) {
            super.onGameExited(r2, r3);
            if (k.gP(this.a) == false) goto L6;
            ((com.yy.hiyo.coins.base.g) this.a.getServiceManager().U(com.yy.hiyo.coins.base.g.class)).wi().i(k.gP(this.a));
            ((com.yy.hiyo.coins.base.g) this.a.getServiceManager().U(com.yy.hiyo.coins.base.g.class)).wi().g(k.gP(this.a));
            return;
        }
    }

    public static final class g implements com.yy.appbase.callback.b<GetUserResultCoinInfoRsp> {
        final /* synthetic */ k a;
        final /* synthetic */ com.yy.appbase.callback.b<com.yy.hiyo.game.coins.a> b;

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a = null;

            static {
                int[] r0 = new int[GameResultState.values().length];
                r0[GameResultState.kStateNotEnoughCanAward.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
            L9:
                r0[GameResultState.kStateNotEngouhNoAward.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
            L5:
                a = r0;
            }
        }

        g(k r1, com.yy.appbase.callback.b<com.yy.hiyo.game.coins.a> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetUserResultCoinInfoRsp r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r5, @Nullable String r6, @NotNull Object... r7) {
            Intrinsics.checkNotNullParameter(r7, "ext");
            com.yy.base.logger.m.d(k.bP(this.a), "getUserResultCoinInfo err:" + r5, new Object[0]);
            com.yy.appbase.callback.b<com.yy.hiyo.game.coins.a> r0 = this.b;
            if (r0 == null) goto L6;
            r0.W8(r5, r6, new Object[]{r7});
            return;
        }

        public void a(@Nullable GetUserResultCoinInfoRsp r10, @NotNull Object... r11) {
            Intrinsics.checkNotNullParameter(r11, "ext");
            int r12 = -1;
            if (r10 == null) goto L9;
            BaseRsp r0 = r10.base;
            if (r0 == null) goto L9;
            RetCode r1 = r0.code;
            if (r1 == null) goto L9;
            int r2 = r1.getValue();
        L10:
            String r3 = null;
            GameResultState r4 = null;
            r3 = null;
            if (r10 == null) goto L13;
            Long r5 = r10.balance;
        L14:
            if (r10 == null) goto L16;
            Long r6 = r10.inc_coins;
        L17:
            com.yy.hiyo.game.coins.a r7 = new com.yy.hiyo.game.coins.a();
            if (r10 == null) goto L20;
            Map<Long, UserResultInfo> r8 = r10.others;
        L21:
            r7.l(r8);
            long r9 = 0;
            if (r5 == null) goto L24;
            long r13 = r5.longValue();
        L25:
            r7.h(r13);
            if (r6 == null) goto L28;
            long r14 = r6.longValue();
        L29:
            r7.g(r14);
            if (r10 == null) goto L32;
            Long r15 = r10.login_award;
        L33:
            if (r15 == null) goto L36;
            r9 = r15.longValue();
        L36:
            r7.k(r9);
            if (r10 == null) goto L41;
            GameResult r16 = r10.ret;
            if (r16 == null) goto L41;
            int r17 = r16.getValue();
        L42:
            r7.j(r17);
            if (r10 == null) goto L45;
            Boolean r18 = r10.is_first_coingame;
        L46:
            if (r18 != null) goto L48;
            boolean r19 = false;
        L49:
            r7.i(r19);
            if (r10 == null) goto L54;
            GameResultState r20 = r10.state;
            if (r20 == null) goto L54;
            int r21 = r20.getValue();
        L55:
            r7.m(r21);
            com.yy.hiyo.game.coins.a.C1824a r22 = new com.yy.hiyo.game.coins.a.C1824a();
            if (r10 == null) goto L60;
            SystemAwardInfo r23 = r10.award;
            if (r23 == null) goto L60;
            Integer r24 = r23.coins;
        L61:
            if (r24 != null) goto L63;
            int r25 = 0;
        L64:
            r22.d(r25);
            if (r10 == null) goto L69;
            SystemAwardInfo r26 = r10.award;
            if (r26 == null) goto L69;
            Boolean r27 = r26.done;
        L70:
            if (r27 != null) goto L72;
            boolean r28 = false;
        L73:
            r22.e(r28);
            if (r10 == null) goto L78;
            SystemAwardInfo r29 = r10.award;
            if (r29 == null) goto L78;
            Integer r30 = r29.times;
        L79:
            if (r30 != null) goto L81;
            int r31 = 0;
        L82:
            r22.f(r31);
            if (r10 == null) goto L87;
            SystemAwardInfo r32 = r10.award;
            if (r32 == null) goto L87;
            Integer r33 = r32.total;
        L88:
            if (r33 != null) goto L90;
            int r34 = 0;
        L91:
            r22.g(r34);
            r7.n(r22);
            com.yy.base.logger.m.l(k.bP(this.a), "getUserResultCoinInfo success,code:" + r2 + ", result:" + r7, new Object[0]);
            if (r2 != RetCode.kRetCodeOk.getValue()) goto L108;
            com.yy.appbase.callback.b<com.yy.hiyo.game.coins.a> r35 = this.b;
            if (r35 == null) goto L96;
            r35.O1(r7, new Object[0]);
        L96:
            if (r10 == null) goto L98;
            r4 = r10.state;
        L98:
            if (r4 == null) goto L102;
            r12 = a.a[r4.ordinal()];
        L102:
            if (r12 != 1) goto L104;
            k r110 = this.a;
            int r111 = r22.a();
            StringBuilder r36 = new StringBuilder();
            r36.append(r22.b());
            r36.append('/');
            r36.append(r22.c());
            k.CP(r110, r111, r36.toString(), r22.b());
            return;
        L104:
            if (r12 != 2) goto L117;
            k.BP(this.a, r7.d(), r22.b());
            return;
        L117:
            return;
        L108:
            com.yy.base.logger.m.d(k.bP(this.a), "getUserResultCoinInfo rsp error", new Object[0]);
            if (r10 == null) goto L113;
            BaseRsp r112 = r10.base;
            if (r112 == null) goto L113;
            r3 = r112.msg;
        L113:
            W8(r2, r3, new Object[0]);
            return;
        L90:
            r34 = r33.intValue();
        L87:
            r33 = null;
            goto L88
        L81:
            r31 = r30.intValue();
        L78:
            r30 = null;
            goto L79
        L72:
            r28 = r27.booleanValue();
        L69:
            r27 = null;
            goto L70
        L63:
            r25 = r24.intValue();
        L60:
            r24 = null;
        L54:
            r21 = 0;
            goto L55
        L48:
            r19 = r18.booleanValue();
            goto L49
        L45:
            r18 = null;
        L41:
            r17 = 0;
            goto L42
        L32:
            r15 = null;
            goto L33
        L28:
            r14 = 0;
            goto L29
        L24:
            r13 = 0;
            goto L25
        L20:
            r8 = null;
            goto L21
        L16:
            r6 = null;
            goto L17
        L13:
            r5 = null;
        L9:
            r2 = -1;
            goto L10
        }
    }

    @SourceDebugExtension
    public static final class h implements com.yy.appbase.callback.b<BatchGetUserCoinInfoRsp> {
        final /* synthetic */ k a;
        final /* synthetic */ CheckGoinConifg b;
        final /* synthetic */ com.yy.appbase.callback.b c;
        final /* synthetic */ List<Long> d;

        h(k r1, CheckGoinConifg r2, com.yy.appbase.callback.b r3, List<Long> r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(BatchGetUserCoinInfoRsp r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r5, @Nullable String r6, @NotNull Object... r7) {
            Intrinsics.checkNotNullParameter(r7, "ext");
            com.yy.base.logger.m.d(k.bP(this.a), "get user coins fail, uid:" + this.d, new Object[0]);
            com.yy.appbase.callback.b r0 = this.c;
            if (r0 == null) goto L6;
            r0.W8(r5, r6, new Object[]{r7});
            return;
        }

        public void a(@Nullable BatchGetUserCoinInfoRsp r11, @NotNull Object... r12) {
            Intrinsics.checkNotNullParameter(r12, "ext");
            w r13 = k.YO(this.a);
            if (r13 != null) goto L5;
            Intrinsics.x("mGameDataModle");
            r13 = null;
        L5:
            int r14 = r13.u(this.b.gameInfo);
            long r1 = 0;
            if (r11 == null) goto L32;
            Map<Long, UserCoinInfo> r15 = r11.infos;
            if (r15 == null) goto L32;
            Iterator<Map.Entry<Long, UserCoinInfo>> r16 = r15.entrySet().iterator();
        L10:
            long r3 = 0;
        L12:
            if (r16.hasNext() == false) goto L31;
            Map.Entry<Long, UserCoinInfo> r5 = r16.next();
            if (r3 == 0) goto L24;
            UserCoinInfo r7 = r5.getValue();
            if (r7 == null) goto L18;
            Long r8 = r7.balance;
        L19:
            if (r8 != null) goto L21;
            long r9 = 0;
        L23:
            if (r9 >= r3) goto L12;
        L21:
            Intrinsics.checkNotNullExpressionValue(r8, "it.value?.balance ?: 0");
            r9 = r8.longValue();
            goto L23
        L18:
            r8 = null;
        L24:
            UserCoinInfo r4 = r5.getValue();
            if (r4 == null) goto L27;
            Long r6 = r4.balance;
        L28:
            if (r6 == null) goto L10;
            Intrinsics.checkNotNullExpressionValue(r6, "it.value?.balance ?: 0");
            r3 = r6.longValue();
            goto L12
        L27:
            r6 = null;
            goto L28
        L31:
            r1 = r3;
        L32:
            com.yy.base.logger.m.l(k.bP(this.a), "get user coins success,balance:" + r1 + ", least:" + r14, new Object[0]);
            CheckGoinConifg r17 = this.b;
            if (r1 < r14) goto L35;
            int r18 = 1;
        L36:
            r17.status = r18;
            com.yy.appbase.callback.b r19 = this.c;
            if (r19 == null) goto L49;
            r19.O1(r17, new Object[0]);
            return;
        L49:
            return;
        L35:
            r18 = 2;
            goto L36
        }
    }

    public static final class i implements com.yy.appbase.callback.b<GetUserResultCoinInfoRsp> {
        final /* synthetic */ k a;
        final /* synthetic */ String b;

        i(k r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetUserResultCoinInfoRsp r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r3, @Nullable String r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            com.yy.base.logger.m.l(k.bP(this.a), "report last force exit fail,roomId:" + this.b + ", code:" + r3 + ",msg:" + r4, new Object[0]);
        }

        public void a(@Nullable GetUserResultCoinInfoRsp r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            String r5 = k.bP(this.a);
            StringBuilder r0 = new StringBuilder();
            r0.append("report last force exit success,roomId:");
            r0.append(this.b);
            r0.append(", state:");
            if (r3 == null) goto L7;
            GameResultState r6 = r3.state;
            if (r6 == null) goto L7;
            Integer r7 = Integer.valueOf(r6.getValue());
        L8:
            r0.append(r7);
            com.yy.base.logger.m.l(r5, r0.toString(), new Object[0]);
            return;
        L7:
            r7 = null;
            goto L8
        }
    }

    public static final class j implements com.yy.appbase.callback.b<StartDoubleProcessRsp> {
        final /* synthetic */ k a;

        j(k r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(StartDoubleProcessRsp r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.base.logger.m.d(k.bP(this.a), "start double process fail!!!, " + r2, new Object[0]);
        }

        public void a(@Nullable StartDoubleProcessRsp r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            String r5 = k.bP(this.a);
            StringBuilder r0 = new StringBuilder();
            r0.append("start double process success,uid:");
            if (r3 == null) goto L5;
            List<Long> r1 = r3.round_uids;
        L6:
            r0.append(r1);
            com.yy.base.logger.m.l(r5, r0.toString(), new Object[0]);
            k r6 = this.a;
            Intrinsics.e(r3);
            List<Long> r7 = r3.round_uids;
            Intrinsics.checkNotNullExpressionValue(r7, "data!!.round_uids");
            k.DP(r6, r7);
            k.zP(this.a, true);
            return;
        L5:
            r1 = null;
            goto L6
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.coins.gamecoins.k$k, reason: collision with other inner class name */
    public static final class C1780k implements com.yy.appbase.callback.b<GetDoubleProcessStatusRsp> {
        final /* synthetic */ k a;

        C1780k(k r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetDoubleProcessStatusRsp r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r3, @Nullable String r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            com.yy.base.logger.m.d(k.bP(this.a), "timeout task: on fail!!!code:" + r3 + ", msg:" + r4, new Object[0]);
            k.EO(this.a, false);
        }

        public void a(@Nullable GetDoubleProcessStatusRsp r6, @NotNull Object... r7) {
            Intrinsics.checkNotNullParameter(r7, "ext");
            int r8 = k.OO(this.a);
            DoubleProssStatus r0 = null;
            Integer r1 = null;
            r1 = null;
            if (r6 == null) goto L7;
            DoubleProssStatus r2 = r6.status;
            if (r2 == null) goto L7;
            Integer r3 = r2.step;
        L9:
            if (r3 != null) goto L11;
            int r4 = 0;
        L13:
            if (r8 < r4) goto L21;
            String r9 = k.bP(this.a);
            StringBuilder r5 = new StringBuilder();
            r5.append("timeout task:current status is running, do not intercept the status!!!,status:");
            r5.append(k.NO(this.a));
            r5.append(", roomId:");
            r5.append(k.KO(this.a));
            r5.append(", repStep:");
            if (r6 == null) goto L19;
            DoubleProssStatus r10 = r6.status;
            if (r10 == null) goto L19;
            r1 = r10.step;
        L19:
            r5.append(r1);
            r5.append(", currentStep:");
            r5.append(k.OO(this.a));
            com.yy.base.logger.m.l(r9, r5.toString(), new Object[0]);
            return;
        L21:
            String r11 = k.bP(this.a);
            StringBuilder r12 = new StringBuilder();
            r12.append("query status back,current status:");
            if (r6 == null) goto L26;
            DoubleProssStatus r13 = r6.status;
            if (r13 == null) goto L26;
            DoubleProcessState r14 = r13.next_state;
        L27:
            r12.append(r14);
            r12.append(", roomId:");
            r12.append(k.KO(this.a));
            com.yy.base.logger.m.l(r11, r12.toString(), new Object[0]);
            if (r6 == null) goto L34;
            DoubleProssStatus r15 = r6.status;
            if (r15 == null) goto L34;
            DoubleProcessState r16 = r15.next_state;
            if (r16 == null) goto L34;
            Integer r17 = Integer.valueOf(r16.getValue());
        L35:
            int r18 = DoubleProcessState.kWaitPlayer.getValue();
            boolean r19 = true;
            if (r17 != null) goto L39;
        L41:
            int r20 = DoubleProcessState.kNoneState.getValue();
            if (r17 != null) goto L45;
        L47:
            boolean r21 = false;
        L48:
            if (r21 == true) goto L57;
            int r22 = DoubleProcessState.kWaitGame.getValue();
            if (r17 != null) goto L54;
        L56:
            r19 = false;
            goto L57
        L54:
            if (r17.intValue() != r22) goto L56;
        L57:
            if (r19 == false) goto L59;
            com.yy.base.logger.m.l(k.bP(this.a), "exit double!!!", new Object[0]);
            k.EO(this.a, false);
            return;
        L59:
            com.yy.base.logger.m.l(k.bP(this.a), "update double progress!!!", new Object[0]);
            if (k.KO(this.a) != null) goto L62;
            String r23 = "";
        L63:
            Header.Builder r24 = new Header.Builder().roomid(r23);
            b r25 = k.QO(this.a);
            DoubleProcessStatusNotify.Builder r26 = new DoubleProcessStatusNotify.Builder();
            if (r6 == null) goto L66;
            r0 = r6.status;
        L66:
            DoubleProcessStatusNotify r27 = r26.status(r0).uri(GoldCoinGameUri.UriDoubleProcessStatusNotify).header(r24.build()).build();
            Intrinsics.checkNotNullExpressionValue(r27, "Builder().status(\n      …                ).build()");
            r25.c(r27);
            return;
        L62:
            r23 = k.KO(this.a);
            Intrinsics.e(r23);
            goto L63
        L45:
            if (r17.intValue() != r20) goto L47;
        L40:
            r21 = true;
            goto L48
        L39:
            if (r17.intValue() != r18) goto L41;
        L34:
            r17 = null;
        L26:
            r14 = null;
            goto L27
        L11:
            r4 = r3.intValue();
        L7:
            r3 = null;
            goto L9
        }
    }

    @SourceDebugExtension
    public static final class l implements com.yy.appbase.callback.b<BatchGetUserCoinInfoRsp> {
        final /* synthetic */ k a;

        l(k r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(BatchGetUserCoinInfoRsp r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.base.logger.m.d(k.bP(this.a), "getBatchUserCoinInfo error!!! errcode:" + r2, new Object[0]);
        }

        public void a(@Nullable BatchGetUserCoinInfoRsp r9, @NotNull Object... r10) {
            Intrinsics.checkNotNullParameter(r10, "ext");
            String r11 = k.bP(this.a);
            StringBuilder r0 = new StringBuilder();
            r0.append("getBatchUserCoinInfo success,");
            if (r9 == null) goto L5;
            Map<Long, UserCoinInfo> r1 = r9.infos;
        L6:
            r0.append(r1);
            com.yy.base.logger.m.d(r11, r0.toString(), new Object[0]);
            if (r9 == null) goto L22;
            Map<Long, UserCoinInfo> r12 = r9.infos;
            if (r12 == null) goto L30;
            k r13 = this.a;
            Iterator<Map.Entry<Long, UserCoinInfo>> r14 = r12.entrySet().iterator();
        L12:
            if (r14.hasNext() == false) goto L31;
            Map.Entry<Long, UserCoinInfo> r2 = r14.next();
            GameCoinsWindow r3 = k.ZO(r13);
            if (r3 == null) goto L16;
            Long r4 = r2.getKey();
            Intrinsics.checkNotNullExpressionValue(r4, "it.key");
            long r5 = r4.longValue();
            Long r6 = r2.getValue().balance;
            Intrinsics.checkNotNullExpressionValue(r6, "it.value.balance");
            r3.ub(r5, r6.longValue());
        L16:
            Long r7 = r2.getKey();
            Intrinsics.checkNotNullExpressionValue(r7, "it.key");
            if (r7.longValue() <= 0) goto L12;
            com.yy.hiyo.coins.gamecoins.bean.b r8 = (com.yy.hiyo.coins.gamecoins.bean.b) k.dP(r13).get(r2.getKey());
            if (r8 == null) goto L12;
            Long r15 = r2.getValue().balance;
            Intrinsics.checkNotNullExpressionValue(r15, "it.value.balance");
            r8.c(r15.longValue());
            goto L12
        L31:
            return;
        L30:
            return;
        L22:
            return;
        L5:
            r1 = null;
            goto L6
        }
    }

    public k(@NotNull com.yy.framework.core.m r4) {
        Intrinsics.checkNotNullParameter(r4, "env");
        super(r4);
        this.a = "CoinGameMatchFinishController";
        this.b = "coin_game_has_force_exit";
        this.c = "coin_game_has_force_exit_gid";
        this.i = new LinkedHashMap();
        this.r = -1;
        this.w = ProcessOverCode.kOverNormal.getValue();
        this.B = new ArrayList();
        this.F = new com.yy.hiyo.coins.gamecoins.a(this);
        this.G = new com.yy.hiyo.coins.gamecoins.b(this);
        this.H = new j(this);
        this.I = new a(this);
        f r5 = new f(this);
        this.f959J = r5;
        d r0 = new d(this);
        this.K = r0;
        this.L = new c(this);
        this.M = new e(this);
        com.yy.hiyo.game.service.f r1 = (com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class);
        r1.Ki(4, r0);
        r1.registerGameLifecycle(r5);
        Object r6 = ((com.yy.hiyo.coins.base.g) getServiceManager().U(com.yy.hiyo.coins.base.g.class)).kn();
        Intrinsics.f(r6, "null cannot be cast to non-null type com.yy.hiyo.coins.gamecoins.GameCoinsDataModel");
        this.D = (w) r6;
        this.z = new com.yy.hiyo.coins.gamecoins.c(this);
        this.N = new b(this);
    }

    public static /* synthetic */ void AO(k r0) {
        UP(r0);
    }

    public static final /* synthetic */ void AP(k r0, long r1) {
        r0.x = r1;
    }

    public static /* synthetic */ void BO(k r0) {
        LP(r0);
    }

    public static final /* synthetic */ void BP(k r0, long r1, int r3) {
        r0.QP(r1, r3);
    }

    public static /* synthetic */ void CO() {
        RP();
    }

    public static final /* synthetic */ void CP(k r0, int r1, String r2, int r3) {
        r0.SP(r1, r2, r3);
    }

    private static final void DO(k r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.base.logger.m.l(r3.a, "entering game count down " + r3.l, new Object[0]);
        com.yy.base.taskexecutor.u.Z(r3.z);
        int r0 = r3.l;
        if (r0 < 0) goto L9;
        GameCoinsWindow r1 = r3.g;
        if (r1 == null) goto L7;
        r1.z8(r3.w, r0);
    L7:
        r3.l--;
        com.yy.base.taskexecutor.u.X(r3.z, 1000);
    L9:
        if (r3.l >= 0) goto L14;
        r3.mDialogLinkManager.a();
        r3.EP(true);
        Runnable r4 = r3.h;
        if (r4 == null) goto L15;
        r4.run();
        return;
    L15:
        return;
    }

    public static final /* synthetic */ void DP(k r0, List r1) {
        r0.WP(r1);
    }

    public static final /* synthetic */ void EO(k r0, boolean r1) {
        r0.EP(r1);
    }

    private final void EP(boolean r4) {
        this.v = true;
        SharedPreferences.Editor r0 = g1.d().edit();
        Intrinsics.checkNotNullExpressionValue(r0, "editor");
        r0.putString(this.b, "");
        r0.putString(this.c, "");
        r0.apply();
        GameCoinsWindow r1 = this.g;
        if (r1 == null) goto L14;
        if (r4 == true) goto L6;
        this.mWindowMgr.p(false, r1);
        this.g = null;
    L6:
        com.yy.base.taskexecutor.u.Y(this.G);
        com.yy.base.taskexecutor.u.Y(this.F);
        List<Runnable> r5 = this.B;
        monitor-enter(r5);
        this.B.clear();     // Catch: Throwable -> L11
        Unit r2 = Unit.a;     // Catch: Throwable -> L11
        monitor-exit(r5);
    L11:
        th = move-exception;
        throw th;
    L14:
        this.E = false;
    }

    public static final /* synthetic */ com.yy.hiyo.coins.gamecoins.bean.b FO(k r0, long r1) {
        return r0.HP(r1);
    }

    private static final void FP(final k r7) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        if (r7.getCurrentWindow() == r7.g) goto L5;
        return;
    L5:
        if (r7.mDialogLinkManager.m() == true) goto L9;
        k0 r0 = new k0(x0.k(R.string.tip_coin_game_normal_quit), x0.k(R.string.single_game_exit_game_sure), x0.b(R.color.color_ffc102), true, new com.yy.hiyo.coins.gamecoins.j(r7));
        r7.C = r0;
        r0.f(false);
        r7.mDialogLinkManager.x(r7.C);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20030225").p("function_id", "dou_pg_exit_show"));
        return;
    }

    public static final /* synthetic */ CoinGradeInfo GO(k r0) {
        return r0.IP();
    }

    private static final void GP(k r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        w r0 = r2.D;
        if (r0 != null) goto L5;
        Intrinsics.x("mGameDataModle");
        r0 = null;
    L5:
        r0.G(r2.s);
        com.yy.base.taskexecutor.u.Y(r2.z);
        r2.EP(false);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20030225").p("function_id", "dou_pg_exit_click"));
    }

    public static final /* synthetic */ GameInfo HO(k r0) {
        return r0.d;
    }

    private final com.yy.hiyo.coins.gamecoins.bean.b HP(long r5) {
        com.yy.hiyo.coins.gamecoins.bean.b r0 = this.i.get(Long.valueOf(r5));
        if (r0 != null) goto L6;
        UserInfoKS r1 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r5);
        Intrinsics.checkNotNullExpressionValue(r1, "serviceOf<IUserInfoService>().getUserInfo(uid)");
        com.yy.hiyo.coins.gamecoins.bean.b r2 = new com.yy.hiyo.coins.gamecoins.bean.b(r1, 0);
        Long r6 = Long.valueOf(r5);
        this.i.put(r6, r2);
        return r2;
    L6:
        return r0;
    }

    public static final /* synthetic */ int IO(k r0) {
        return r0.y;
    }

    private final CoinGradeInfo IP() {
        com.yy.hiyo.game.service.bean.a r0 = this.f;
        if (r0 == null) goto L5;
        Object r1 = r0.getExtendValue("coin_grade", null);
    L7:
        if ((r1 instanceof CoinGradeInfo) == true) goto L9;
        return null;
    L9:
        return (CoinGradeInfo) r1;
    L5:
        r1 = null;
        goto L7
    }

    public static final /* synthetic */ int JO(k r0) {
        return r0.o;
    }

    private final boolean JP() {
        CoinGradeInfo r0 = IP();
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.getGradType() == GoldCoinGradeType.GOLD_COIN_GRADE_NONE.getValue()) goto L7;
        return true;
    }

    public static final /* synthetic */ String KO(k r0) {
        return r0.s;
    }

    private final boolean KP() {
        com.yy.hiyo.game.service.bean.a r0 = this.f;
        Boolean r1 = null;
        if (r0 == null) goto L5;
        Object r2 = r0.getExtendValue("isGoldGame", Boolean.FALSE);
    L7:
        if ((r2 instanceof Boolean) == false) goto L9;
        r1 = (Boolean) r2;
    L9:
        if (r1 == null) goto L11;
        boolean r3 = r1.booleanValue();
    L12:
        this.j = r3;
        return r3;
    L11:
        r3 = false;
        goto L12
    L5:
        r2 = null;
        goto L7
    }

    public static final /* synthetic */ int LO(k r0) {
        return r0.m;
    }

    private static final void LP(k r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        String r0 = g1.d().getString(r5.b, "");
        if (p1.G(r0) == false) goto L9;
        String r1 = g1.d().getString(r5.c, "");
        SharedPreferences.Editor r3 = g1.d().edit();
        Intrinsics.checkNotNullExpressionValue(r3, "editor");
        r3.putString(r5.b, "");
        r3.putString(r5.c, "");
        r3.apply();
        com.yy.base.logger.m.l(r5.a, "report last force ,roomId:" + r0, new Object[0]);
        w r2 = r5.D;
        if (r2 != null) goto L7;
        Intrinsics.x("mGameDataModle");
        r2 = null;
    L7:
        r2.x(r0, true, r1, new i(r5, r0));
        return;
    }

    public static final /* synthetic */ long MO(k r2) {
        return r2.q;
    }

    private final void MP() {
        com.yy.yylite.commonbase.hiido.a r1 = com.yy.yylite.commonbase.hiido.a.o().d("20030225").p("function_id", "coin_mode_pg_show");
        CoinGradeInfo r2 = IP();
        w r3 = null;
        if (r2 == null) goto L5;
        String r4 = Integer.valueOf(r2.getGradType()).toString();
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r1.p("grade_type", r4));
        int r5 = 0;
        this.o = 0;
        SharedPreferences.Editor r6 = g1.d().edit();
        Intrinsics.checkNotNullExpressionValue(r6, "editor");
        r6.putString(this.b, this.s);
        r6.putString(this.c, this.t);
        r6.apply();
        if (this.g != null) goto L9;
        Context r7 = this.mContext;
        GameInfo r8 = this.d;
        Intrinsics.e(r8);
        this.g = new GameCoinsWindow(r7, this, "GameCoinsWindow", r8, this.f);
    L9:
        this.mWindowMgr.r(this.g, true);
        Map<Integer, Integer> r9 = ((com.yy.hiyo.coins.base.g) getServiceManager().U(com.yy.hiyo.coins.base.g.class)).wi().a();
        if (r9 == null) goto L14;
        GameInfo r10 = this.d;
        Intrinsics.e(r10);
        Integer r11 = r9.get(Integer.valueOf(r10.getGameMode()));
        if (r11 == null) goto L14;
        r5 = r11.intValue();
    L14:
        GameCoinsWindow r12 = this.g;
        if (r12 == null) goto L17;
        GameInfo r13 = this.d;
        Intrinsics.e(r13);
        r12.G4(r5, r13, this.L);
    L17:
        ArrayList r14 = new ArrayList();
        com.yy.hiyo.game.service.bean.a r15 = this.f;
        if ((r15 instanceof com.yy.hiyo.game.service.bean.j) == false) goto L23;
        Intrinsics.f(r15, "null cannot be cast to non-null type com.yy.hiyo.game.service.bean.GamePlayContext");
        Collection<UserInfoKS> r16 = ((com.yy.hiyo.game.service.bean.j) r15).getAllUsers();
        Intrinsics.checkNotNullExpressionValue(r16, "gameContext as GamePlayContext).allUsers");
        Iterator<T> r17 = r16.iterator();
    L21:
        if (r17.hasNext() == false) goto L23;
        r14.add(Long.valueOf(((UserInfoKS) r17.next()).uid));
    L23:
        com.yy.hiyo.proto.r.o().B(this.N);
        w r18 = this.D;
        if (r18 != null) goto L26;
        Intrinsics.x("mGameDataModle");
        r18 = null;
    L26:
        r18.J(r14, JP(), this.H);
        ((com.yy.hiyo.coins.base.g) getServiceManager().U(com.yy.hiyo.coins.base.g.class)).Dj(true, true);
        if (JP() == false) goto L35;
        w r0 = this.D;
        if (r0 != null) goto L31;
        Intrinsics.x("mGameDataModle");
    L32:
        r3.t(kotlin.collections.r.V0(r14), this.t, this.M);
        return;
    L31:
        r3 = r0;
        goto L32
    L35:
        return;
    L5:
        r4 = null;
        goto L6
    }

    public static final /* synthetic */ int NO(k r0) {
        return r0.p;
    }

    private static final void NP(k r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r3.v == false) goto L8;
        GameCoinsWindow r0 = r3.g;
        if (r0 == null) goto L9;
        r3.mWindowMgr.p(false, r0);
        r3.g = null;
        return;
    L9:
        return;
    }

    public static final /* synthetic */ int OO(k r0) {
        return r0.n;
    }

    private static final void OP(k r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        List<Runnable> r0 = r3.B;
        monitor-enter(r0);
        Iterator r1 = kotlin.collections.r.U0(r3.B).iterator();     // Catch: Throwable -> L11
    L6:
        if (r1.hasNext() == false) goto L8;
        ((Runnable) r1.next()).run();     // Catch: Throwable -> L11
        goto L6
    L8:
        r3.A = true;     // Catch: Throwable -> L11
        r3.B.clear();     // Catch: Throwable -> L11
        Unit r4 = Unit.a;     // Catch: Throwable -> L11
        monitor-exit(r0);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public static final /* synthetic */ a PO(k r0) {
        return r0.I;
    }

    private final void PP(DoubleProssStatus r7) {
        Long r0 = r7.last_player;
        Intrinsics.checkNotNullExpressionValue(r0, "status.last_player");
        String r2 = "gameCoinDouble0";
        if (r0.longValue() > 0) goto L5;
        r2 = "";
    L20:
        if (TextUtils.isEmpty(r2) == true) goto L23;
        ((com.yy.hiyo.game.service.e) getServiceManager().U(com.yy.hiyo.game.service.e.class)).play(r2);
        return;
    L23:
        return;
    L5:
        Boolean r8 = r7.is_last_double;
        Intrinsics.checkNotNullExpressionValue(r8, "status.is_last_double");
        if (r8.booleanValue() == false) goto L18;
        int r9 = this.r + 1;
        this.r = r9;
        if (r9 == 0) goto L20;
        if (r9 != 1) goto L11;
        r2 = "gameCoinDouble1";
        goto L20
    L11:
        if (r9 != 2) goto L13;
        r2 = "gameCoinDouble2";
        goto L20
    L13:
        if (r9 != 3) goto L20;
        r2 = "gameCoinDouble3";
        goto L20
    L18:
        r2 = "gameCoinDoublePass";
        goto L20
    }

    public static final /* synthetic */ b QO(k r0) {
        return r0.N;
    }

    private final void QP(long r3, int r5) {
        this.mDialogLinkManager.x(new com.yy.hiyo.coins.gamecoins.dialog.i(r3, new com.yy.hiyo.coins.gamecoins.g()));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "subsidy_notenough_window_show"));
    }

    public static final /* synthetic */ Runnable RO(k r0) {
        return r0.z;
    }

    private static final void RP() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "subsidy_notenough_window_btn_click"));
    }

    public static final /* synthetic */ Runnable SO(k r0) {
        return r0.F;
    }

    private final void SP(int r4, String r5, final int r6) {
        this.mDialogLinkManager.x(new com.yy.hiyo.coins.gamecoins.dialog.h(r4, r5, new com.yy.hiyo.coins.gamecoins.h(this, r6)));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "subsidy_window_show").p("subsidy_times", String.valueOf(r6)));
    }

    public static final /* synthetic */ com.yy.hiyo.game.service.bean.a TO(k r0) {
        return r0.f;
    }

    private static final void TP(k r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.base.logger.m.l(r2.a, "on system award ok click", new Object[0]);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "subsidy_window_btn_click").p("subsidy_times", String.valueOf(r3)));
    }

    public static final /* synthetic */ boolean UO(k r0) {
        return r0.A;
    }

    private static final void UP(final k r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Runnable r0 = new com.yy.hiyo.coins.gamecoins.i(r4);
        boolean r1 = com.yy.hiyo.proto.r.o().v();
        String r5 = r4.a;
        if (r1 != true) goto L5;
        com.yy.base.logger.m.d(r5, "ws connect!,query status task", new Object[0]);
        r0.run();
        return;
    L5:
        com.yy.base.logger.m.d(r5, "ws not connect!,when check when ws connect", new Object[0]);
    }

    public static final /* synthetic */ List VO(k r0) {
        return r0.B;
    }

    private static final void VP(k r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        w r0 = r3.D;
        if (r0 != null) goto L5;
        Intrinsics.x("mGameDataModle");
        r0 = null;
    L5:
        r0.p(r3.JP(), new C1780k(r3));
    }

    public static final /* synthetic */ Context WO(k r0) {
        return r0.mContext;
    }

    private final void WP(List<Long> r12) {
        this.k = r12;
        ArrayList r0 = new ArrayList();
        ArrayList r1 = new ArrayList();
        ArrayList r2 = new ArrayList();
        ArrayList r3 = new ArrayList();
        Iterator<T> r13 = r12.iterator();
        boolean r5 = false;
    L4:
        if (r13.hasNext() == false) goto L12;
        long r6 = ((Number) r13.next()).longValue();
        r3.add(Long.valueOf(r6));
        if (r6 != com.yy.appbase.account.b.n()) goto L8;
        r5 = true;
    L8:
        com.yy.hiyo.coins.gamecoins.bean.b r7 = HP(r6);
        if (r5 == true) goto L10;
        r2.add(r7);
        goto L4
    L10:
        r1.add(r7);
        goto L4
    L12:
        w r8 = null;
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(r3, null);
        r0.addAll(r1);
        r0.addAll(r2);
        if (r0.size() <= 0) goto L17;
        GameCoinsWindow r14 = this.g;
        if (r14 == null) goto L20;
        r14.Cb(r0);
    L20:
        w r15 = this.D;
        if (r15 != null) goto L23;
        Intrinsics.x("mGameDataModle");
    L24:
        r8.m(this.k, new l(this));
        return;
    L23:
        r8 = r15;
        goto L24
    L17:
        com.yy.base.logger.m.l(this.a, "game user is empty!!!", new Object[0]);
        Runnable r16 = this.h;
        if (r16 == null) goto L20;
        r16.run();
        goto L20
    }

    public static final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h XO(k r0) {
        return r0.mDialogLinkManager;
    }

    public static final /* synthetic */ w YO(k r0) {
        return r0.D;
    }

    public static final /* synthetic */ GameCoinsWindow ZO(k r0) {
        return r0.g;
    }

    public static final /* synthetic */ long aP(k r2) {
        return r2.x;
    }

    public static final /* synthetic */ String bP(k r0) {
        return r0.a;
    }

    public static final /* synthetic */ Runnable cP(k r0) {
        return r0.G;
    }

    public static final /* synthetic */ LinkedHashMap dP(k r0) {
        return r0.i;
    }

    public static final /* synthetic */ boolean eP(k r0) {
        return r0.JP();
    }

    public static final /* synthetic */ boolean fP(k r0) {
        return r0.KP();
    }

    public static final /* synthetic */ boolean gP(k r0) {
        return r0.j;
    }

    public static final /* synthetic */ boolean hP(k r0) {
        return r0.E;
    }

    public static final /* synthetic */ void iP(k r0) {
        r0.MP();
    }

    public static final /* synthetic */ void jP(k r0, DoubleProssStatus r1) {
        r0.PP(r1);
    }

    public static final /* synthetic */ void kP(k r0) {
        r0.resetData();
    }

    public static final /* synthetic */ void lP(k r0, int r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void mP(k r0, String r1) {
        r0.t = r1;
    }

    public static final /* synthetic */ void nP(k r0, GameInfo r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void oP(k r0, int r1) {
        r0.y = r1;
    }

    public static final /* synthetic */ void pP(k r0, int r1) {
        r0.w = r1;
    }

    public static final /* synthetic */ void qP(k r0, int r1) {
        r0.o = r1;
    }

    public static final /* synthetic */ void rP(k r0, String r1) {
        r0.s = r1;
    }

    private final void resetData() {
        this.s = null;
        this.t = null;
        this.p = 0;
        this.r = -1;
        this.A = false;
        this.u = false;
        this.v = false;
    }

    public static final /* synthetic */ void sP(k r0, int r1) {
        r0.m = r1;
    }

    public static /* synthetic */ void tO(k r0) {
        DO(r0);
    }

    public static final /* synthetic */ void tP(k r0, long r1) {
        r0.q = r1;
    }

    public static /* synthetic */ void uO(k r0) {
        NP(r0);
    }

    public static final /* synthetic */ void uP(k r0, int r1) {
        r0.p = r1;
    }

    public static /* synthetic */ void vO(k r0) {
        OP(r0);
    }

    public static final /* synthetic */ void vP(k r0, int r1) {
        r0.n = r1;
    }

    public static /* synthetic */ void wO(k r0, int r1) {
        TP(r0, r1);
    }

    public static final /* synthetic */ void wP(k r0, Runnable r1) {
        r0.h = r1;
    }

    public static /* synthetic */ void xO(k r0) {
        FP(r0);
    }

    public static final /* synthetic */ void xP(k r0, com.yy.hiyo.game.service.bean.a r1) {
        r0.f = r1;
    }

    public static /* synthetic */ void yO(k r0) {
        VP(r0);
    }

    public static final /* synthetic */ void yP(k r0, boolean r1) {
        r0.E = r1;
    }

    public static /* synthetic */ void zO(k r0) {
        GP(r0);
    }

    public static final /* synthetic */ void zP(k r0, boolean r1) {
        r0.u = r1;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r7) {
        super.handleMessage(r7);
        w r0 = null;
        String r1 = null;
        if (r7 == null) goto L5;
        Integer r2 = Integer.valueOf(r7.what);
    L6:
        int r3 = com.yy.hiyo.game.a.C1819a.d;
        if (r2 != null) goto L10;
    L30:
        int r4 = com.yy.hiyo.game.a.C1819a.e;
        if (r2 != null) goto L34;
        return;
    L34:
        if (r2.intValue() != r4) goto L49;
        Object r8 = r7.obj;
        if ((r8 instanceof CheckGoinConifg) == false) goto L38;
        CheckGoinConifg r9 = (CheckGoinConifg) r8;
    L39:
        if (r9 == null) goto L50;
        List<Long> r5 = r9.uids;
        com.yy.appbase.callback.b r6 = r9.callback;
        w r10 = this.D;
        if (r10 != null) goto L43;
        Intrinsics.x("mGameDataModle");
    L44:
        r0.m(r5, new h(this, r9, r6, r5));
        return;
    L43:
        r0 = r10;
        goto L44
    L50:
        return;
    L38:
        r9 = null;
        goto L39
    L49:
        return;
    L10:
        if (r2.intValue() != r3) goto L30;
        if ((this.f instanceof com.yy.hiyo.game.service.bean.j) == true) goto L14;
        return;
    L14:
        if (this.j == false) goto L47;
        Object r11 = r7.obj;
        if ((r11 instanceof com.yy.appbase.callback.b) == false) goto L18;
        com.yy.appbase.callback.b r12 = (com.yy.appbase.callback.b) r11;
    L19:
        boolean r13 = true;
        if (r7.arg1 == 1) goto L23;
        r13 = false;
    L23:
        w r14 = this.D;
        if (r14 != null) goto L26;
        Intrinsics.x("mGameDataModle");
        r14 = null;
    L26:
        com.yy.hiyo.game.service.bean.a r15 = this.f;
        Intrinsics.f(r15, "null cannot be cast to non-null type com.yy.hiyo.game.service.bean.GamePlayContext");
        String r16 = ((com.yy.hiyo.game.service.bean.j) r15).getPlayerSessionId();
        com.yy.hiyo.game.service.bean.a r17 = this.f;
        Intrinsics.f(r17, "null cannot be cast to non-null type com.yy.hiyo.game.service.bean.GamePlayContext");
        GameInfo r18 = ((com.yy.hiyo.game.service.bean.j) r17).getGameInfo();
        if (r18 == null) goto L29;
        r1 = r18.gid;
    L29:
        r14.x(r16, r13, r1, new g(this, r12));
        return;
    L18:
        r12 = null;
        goto L19
    L47:
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.framework.core.b
    @NotNull
    public Object handleMessageSync(@Nullable Message r8) {
        if (r8 == null) goto L4;
        Integer r0 = Integer.valueOf(r8.what);
    L5:
        int r1 = com.yy.hiyo.game.a.C1819a.f;
        if (r0 != null) goto L9;
    L21:
        int r2 = com.yy.hiyo.game.a.C1819a.c;
        if (r0 != null) goto L25;
    L27:
        int r3 = com.yy.hiyo.game.a.C1819a.g;
        if (r0 != null) goto L31;
    L33:
        Object r9 = super.handleMessageSync(r8);
    L34:
        Intrinsics.checkNotNullExpressionValue(r9, "when (msg?.what) {\n     …)\n            }\n        }");
        return r9;
    L31:
        if (r0.intValue() != r3) goto L33;
        r9 = Long.valueOf(((com.yy.hiyo.coins.base.g) getServiceManager().U(com.yy.hiyo.coins.base.g.class)).BA());
        goto L34
    L25:
        if (r0.intValue() != r2) goto L27;
        r9 = Boolean.valueOf(this.j);
        goto L34
    L9:
        if (r0.intValue() != r1) goto L21;
        if (this.j == false) goto L20;
        com.google.gson.h r10 = new com.google.gson.h();
        Iterator<Map.Entry<Long, com.yy.hiyo.coins.gamecoins.bean.b>> r4 = this.i.entrySet().iterator();
    L14:
        if (r4.hasNext() == false) goto L18;
        Map.Entry<Long, com.yy.hiyo.coins.gamecoins.bean.b> r5 = r4.next();
        if (r5.getKey().longValue() <= 0) goto L14;
        com.google.gson.m r6 = new com.google.gson.m();
        r6.n("uid", r5.getKey());
        r6.n("coins", Long.valueOf(r5.getValue().a()));
        r10.l(r6);
        goto L14
    L18:
        com.yy.base.logger.m.l(this.a, "get user coins:" + r10, new Object[0]);
        return r10;
    L20:
        r9 = Unit.a;
        goto L34
    L4:
        r0 = null;
        goto L5
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r3) {
        super.notify(r3);
        if (r3 == null) goto L5;
        Integer r4 = Integer.valueOf(r3.a);
    L6:
        int r0 = com.yy.framework.core.a0.D;
        if (r4 != null) goto L10;
    L16:
        int r1 = com.yy.framework.core.e.h;
        if (r4 != null) goto L20;
        return;
    L20:
        if (r4.intValue() != r1) goto L26;
        com.yy.base.taskexecutor.u.X(new com.yy.hiyo.coins.gamecoins.d(this), 200);
        return;
    L26:
        return;
    L10:
        if (r4.intValue() != r0) goto L16;
        if (this.j == true) goto L14;
        return;
    L14:
        if (this.u == false) goto L24;
        this.G.run();
        return;
    L24:
        return;
    L5:
        r4 = null;
        goto L6
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(@Nullable AbstractWindow r3) {
        super.onWindowAttach(r3);
        com.yy.base.logger.m.l(this.a, "on window attach", new Object[0]);
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        return true;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        resetData();
        this.g = null;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowHidden(@Nullable AbstractWindow r1) {
        super.onWindowHidden(r1);
        com.yy.base.taskexecutor.u.W(new com.yy.hiyo.coins.gamecoins.e(this));
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(@Nullable AbstractWindow r3) {
        super.onWindowShown(r3);
        com.yy.base.logger.m.l(this.a, "on window show", new Object[0]);
        com.yy.base.taskexecutor.u.X(new com.yy.hiyo.coins.gamecoins.f(this), 2000);
    }
}
