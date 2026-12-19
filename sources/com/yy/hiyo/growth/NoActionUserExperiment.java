package com.yy.hiyo.growth;

import android.content.SharedPreferences;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.growth.AbsExperiment;
import com.yy.appbase.growth.GrowthExperimentController;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.home.PageType;
import com.yy.appbase.service.i0;
import com.yy.base.logger.m;
import com.yy.base.utils.g1;
import com.yy.base.utils.l;
import com.yy.base.utils.p1;
import com.yy.framework.core.a0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.y;
import com.yy.hiyo.annotations.GrowthExperimentCreator;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.t;
import com.yy.hiyo.coins.base.GameCoinStateData;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.bean.GameContextDef$GameFrom;
import com.yy.hiyo.game.service.callback.u;
import com.yy.hiyo.module.homepage.noactionuser.NoActionUserActiveStatic;
import com.yy.hiyo.module.homepage.noactionuser.g;
import com.yy.hiyo.module.homepage.noactionuser.h;
import com.yy.hiyo.module.homepage.noactionuser.i;
import com.yy.hiyo.proto.callback.k;
import java.util.Calendar;
import java.util.Iterator;
import kotlin.LazyThreadSafetyMode;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import net.ihago.act.api.lowactive.EStrategy;
import net.ihago.act.api.lowactive.Game;
import net.ihago.act.api.lowactive.ReportLoginRsp;
import net.ihago.act.api.lowactive.Social;
import net.ihago.act.api.lowactive.VoiceRoom;
import net.ihago.act.api.returnusers.ActionInfo;
import net.ihago.act.api.returnusers.ActionType;
import net.ihago.act.api.returnusers.GetAwardRsp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class NoActionUserExperiment extends AbsExperiment {

    @NotNull
    public static final a u = null;
    private static boolean v;
    private static boolean w;

    @Nullable
    private static String x;

    @Nullable
    private static String y;
    private int l;

    @Nullable
    private com.yy.hiyo.module.homepage.noactionuser.b m;

    @Nullable
    private g n;

    @NotNull
    private final j o;
    private int p;

    @Nullable
    private ActionInfo q;

    @Nullable
    private com.yy.hiyo.module.homepage.returnuser.f r;

    @Nullable
    private GameInfo s;

    @NotNull
    private final j t;

    @GrowthExperimentCreator
    public static final class NoActionUserExperimentCreator extends com.yy.appbase.growth.d {
        public NoActionUserExperimentCreator() {
        }

        private final boolean A() {
            String r0 = l.a(Calendar.getInstance().getTime(), "yyyy-MM-dd");
            if (NoActionUserExperiment.a0() != null) goto L6;
            NoActionUserExperiment.l0(g1.d().getString("no_action_user_report_time" + com.yy.appbase.account.b.n(), ""));
            m.l("NoActionUserExperiment", "checkNoActionPrecondition reportTime: " + NoActionUserExperiment.a0() + ", currentDate: " + r0, new Object[0]);
        L6:
            return !p1.n(r0, NoActionUserExperiment.a0());
        }

        private final boolean B() {
            String r0 = l.a(Calendar.getInstance().getTime(), "yyyy-MM-dd");
            if (NoActionUserExperiment.b0() != null) goto L6;
            NoActionUserExperiment.m0(g1.d().getString("key_report_time_" + com.yy.appbase.account.b.n(), ""));
            m.l("NoActionUserExperiment", "checkReturnUserPrecondition reportTime: " + NoActionUserExperiment.b0() + ", currentDate: " + r0, new Object[0]);
        L6:
            return !p1.n(r0, NoActionUserExperiment.b0());
        }

        @Override // com.yy.appbase.growth.d
        @NotNull
        protected AbsExperiment p() {
            return new NoActionUserExperiment();
        }

        @Override // com.yy.appbase.growth.d
        protected boolean s() {
            return true;
        }

        @Override // com.yy.appbase.growth.d
        public boolean t() {
            return true;
        }

        @Override // com.yy.appbase.growth.d
        public boolean w() {
            return true;
        }

        @Override // com.yy.appbase.growth.d
        protected void x() {
            m.l("NoActionUserExperiment", "onRecycle", new Object[0]);
            NoActionUserExperiment.n0(false);
            NoActionUserExperiment.o0(false);
            NoActionUserExperiment.l0(null);
            NoActionUserExperiment.m0(null);
        }

        @Override // com.yy.appbase.growth.d
        protected boolean y() {
            if (com.yy.base.env.l.R != 2) goto L5;
            return false;
        L5:
            a r0 = NoActionUserExperiment.u;
            NoActionUserExperiment.n0(A());
            NoActionUserExperiment.o0(B());
            if (NoActionUserExperiment.c0() == false) goto L8;
        L9:
            return true;
        L8:
            if (NoActionUserExperiment.d0() == true) goto L9;
            return false;
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends k<GetAwardRsp> {
        final /* synthetic */ NoActionUserExperiment g;

        b(NoActionUserExperiment r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetAwardRsp) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            m.d("NoActionUserExperiment", "getAward retryWhenError code: " + r4 + " reason: " + r3, new Object[0]);
            NoActionUserExperiment.e0(this.g);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetAwardRsp) r1, r2, r4);
        }

        public void x(@NotNull GetAwardRsp r8, long r9, @Nullable String r11) {
            Intrinsics.checkNotNullParameter(r8, "res");
            if (q(r9) == false) goto L8;
            Long r10 = r8.balance;
            Intrinsics.checkNotNullExpressionValue(r10, "res.balance");
            if (r10.longValue() <= 0) goto L7;
            m.l("NoActionUserExperiment", "getAward update coins: %s  type: %s", new Object[]{r8.balance, Integer.valueOf(NoActionUserExperiment.X(this.g))});
            GameCoinStateData r12 = ((com.yy.hiyo.coins.base.g) ServiceManagerProxy.getService(com.yy.hiyo.coins.base.g.class)).CL();
            Long r13 = r8.balance;
            Intrinsics.checkNotNullExpressionValue(r13, "res.balance");
            r12.saveGameCoinCount(r13.longValue());
        L7:
            NoActionUserExperiment.p0(this.g);
            return;
        L8:
            m.d("NoActionUserExperiment", "getAward retryWhenError code: " + r9 + " reason: " + r11, new Object[0]);
            NoActionUserExperiment.e0(this.g);
        }
    }

    public static final class c extends k<ReportLoginRsp> {
        final /* synthetic */ NoActionUserExperiment g;

        c(NoActionUserExperiment r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ReportLoginRsp) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            m.d("NoActionUserExperiment", "handleNoAction onResponse err code: " + r4 + " msg: " + r3, new Object[0]);
            NoActionUserExperiment.n0(false);
            NoActionUserExperiment.T(this.g);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ReportLoginRsp) r1, r2, r4);
        }

        public void x(@NotNull ReportLoginRsp r6, long r7, @Nullable String r9) {
            Intrinsics.checkNotNullParameter(r6, "res");
            if (q(r7) == false) goto L8;
            Calendar r8 = Calendar.getInstance();
            a r10 = NoActionUserExperiment.u;
            NoActionUserExperiment.l0(l.a(r8.getTime(), "yyyy-MM-dd"));
            SharedPreferences.Editor r11 = g1.d().edit().putString("no_action_user_report_time" + com.yy.appbase.account.b.n(), NoActionUserExperiment.a0());
            if (r11 == null) goto L7;
            r11.apply();
        L7:
            m.l("NoActionUserExperiment", "handleNoAction updateReportTime date: " + NoActionUserExperiment.a0(), new Object[0]);
            NoActionUserExperiment.g0(this.g, r6);
            return;
        L8:
            m.d("NoActionUserExperiment", "handleNoAction onResponse err code: " + r7 + " msg: " + r9, new Object[0]);
            NoActionUserExperiment.n0(false);
            NoActionUserExperiment.T(this.g);
        }
    }

    public static final class d extends k<net.ihago.act.api.returnusers.ReportLoginRsp> {
        final /* synthetic */ NoActionUserExperiment g;

        d(NoActionUserExperiment r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((net.ihago.act.api.returnusers.ReportLoginRsp) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            m.d("NoActionUserExperiment", "handleReturnUser onResponse err code: " + r4 + " msg: " + r3, new Object[0]);
            NoActionUserExperiment.o0(false);
            NoActionUserExperiment.T(this.g);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((net.ihago.act.api.returnusers.ReportLoginRsp) r1, r2, r4);
        }

        public void x(@NotNull net.ihago.act.api.returnusers.ReportLoginRsp r6, long r7, @Nullable String r9) {
            Intrinsics.checkNotNullParameter(r6, "res");
            if (q(r7) == false) goto L5;
            Calendar r8 = Calendar.getInstance();
            a r10 = NoActionUserExperiment.u;
            NoActionUserExperiment.m0(l.a(r8.getTime(), "yyyy-MM-dd"));
            g1.d().edit().putString("key_report_time_" + com.yy.appbase.account.b.n(), NoActionUserExperiment.b0()).apply();
            m.l("NoActionUserExperiment", "handleReturnUser updateReportTime date: " + NoActionUserExperiment.b0(), new Object[0]);
            NoActionUserExperiment.h0(this.g, r6);
            return;
        L5:
            m.d("NoActionUserExperiment", "handleReturnUser onResponse err code: " + r7 + " msg: " + r9, new Object[0]);
            NoActionUserExperiment.o0(false);
            NoActionUserExperiment.T(this.g);
        }
    }

    public static final class e implements com.yy.hiyo.module.homepage.returnuser.a {
        final /* synthetic */ Ref$BooleanRef a;
        final /* synthetic */ NoActionUserExperiment b;

        e(Ref$BooleanRef r1, NoActionUserExperiment r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.module.homepage.returnuser.a
        public void a() {
            m.l("NoActionUserExperiment", "dismissAwardView actionType: %s", new Object[]{Integer.valueOf(NoActionUserExperiment.X(this.b))});
            NoActionUserExperiment.e0(this.b);
        }

        @Override // com.yy.hiyo.module.homepage.returnuser.a
        public void d() {
            this.a.element = false;
            ActionInfo r0 = NoActionUserExperiment.W(this.b);
            if (r0 != null) goto L5;
        L20:
            m.d("NoActionUserExperiment", "onBtnClick data error", new Object[0]);
            NoActionUserExperiment.V(this.b);
            return;
        L5:
            if (NoActionUserExperiment.X(this.b) == ActionType.kActionTypeNone.getValue()) goto L20;
            m.l("NoActionUserExperiment", "onBtnClick type: %s", new Object[]{Integer.valueOf(NoActionUserExperiment.X(this.b))});
            Integer r4 = r0.diamonds;
            Intrinsics.checkNotNullExpressionValue(r4, "actionInfo.diamonds");
            if (r4.intValue() > 0) goto L13;
            Integer r5 = r0.coins;
            Intrinsics.checkNotNullExpressionValue(r5, "actionInfo.coins");
            if (r5.intValue() > 0) goto L13;
            NoActionUserExperiment.e0(this.b);
        L14:
            NoActionUserActiveStatic r1 = NoActionUserActiveStatic.a;
            ActionInfo r2 = NoActionUserExperiment.W(this.b);
            Integer r3 = Integer.valueOf(NoActionUserExperiment.X(this.b));
            GameInfo r6 = NoActionUserExperiment.Y(this.b);
            if (r6 == null) goto L17;
            String r7 = r6.gid;
        L18:
            r1.g("return_windows_go_click", r2, r3, r7);
            return;
        L17:
            r7 = null;
        L13:
            m.l("NoActionUserExperiment", "onBtnClick need getAward coin: %s diamonds: %s", new Object[]{r0.coins, r0.diamonds});
            NoActionUserExperiment.f0(this.b);
            goto L14
        }

        @Override // com.yy.hiyo.module.homepage.returnuser.a
        public void onClose() {
            this.a.element = false;
            NoActionUserExperiment.V(this.b);
            NoActionUserActiveStatic r0 = NoActionUserActiveStatic.a;
            ActionInfo r1 = NoActionUserExperiment.W(this.b);
            Integer r2 = Integer.valueOf(NoActionUserExperiment.X(this.b));
            GameInfo r3 = NoActionUserExperiment.Y(this.b);
            if (r3 == null) goto L5;
            String r4 = r3.gid;
        L6:
            r0.g("return_windows_close_click", r1, r2, r4);
            return;
        L5:
            r4 = null;
            goto L6
        }
    }

    public static final class f implements com.yy.framework.core.ui.l.e {
        final /* synthetic */ Ref$BooleanRef a;
        final /* synthetic */ NoActionUserExperiment b;

        f(Ref$BooleanRef r1, NoActionUserExperiment r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.l.e
        public void N8(@Nullable com.yy.framework.core.ui.l r1, boolean r2) {
        }

        @Override // com.yy.framework.core.ui.l.e
        public void Yd(@Nullable com.yy.framework.core.ui.l r1, boolean r2) {
        }

        @Override // com.yy.framework.core.ui.l.e
        public void o9(@Nullable com.yy.framework.core.ui.l r5) {
            if (this.a.element == false) goto L9;
            NoActionUserActiveStatic r6 = NoActionUserActiveStatic.a;
            ActionInfo r0 = NoActionUserExperiment.W(this.b);
            Integer r1 = Integer.valueOf(NoActionUserExperiment.X(this.b));
            GameInfo r2 = NoActionUserExperiment.Y(this.b);
            if (r2 == null) goto L7;
            String r3 = r2.gid;
        L8:
            r6.g("return_windows_back_click", r0, r1, r3);
            goto L9
        L7:
            r3 = null;
        L9:
            NoActionUserExperiment.V(this.b);
        }

        @Override // com.yy.framework.core.ui.l.e
        public void t3(@Nullable com.yy.framework.core.ui.l r1) {
        }

        @Override // com.yy.framework.core.ui.l.e
        public /* synthetic */ void w5() {
            com.yy.framework.core.ui.m.a(this);
        }
    }

    static {
        u = new a(null);
    }

    public NoActionUserExperiment() {
        LazyThreadSafetyMode r0 = LazyThreadSafetyMode.NONE;
        this.o = kotlin.k.a(r0, new NoActionUserExperiment$mStrategyHandlerCallback$2(this));
        this.t = kotlin.k.a(r0, new NoActionUserExperiment$mOnGameInfoChangedListener$2(this));
        m("NoActionUserExperiment");
    }

    private final void A0() {
        NoActionUserActiveStatic.a.e(w());
        GrowthExperimentController r0 = r();
        if (r0 == null) goto L6;
        r0.JO(new c(this));
        return;
    }

    private final void B0(ReportLoginRsp r13) {
        NoActionUserActiveStatic.WindowType r0 = NoActionUserActiveStatic.WindowType.UNKONWN;
        int r1 = r13.getStrategyValue();
        this.l = r1;
        if (r1 == EStrategy.EStrategy_Unknown.getValue()) goto L5;
    L7:
        int r2 = this.l;
        String r3 = "";
        if (r2 != EStrategy.EStrategy_Game.getValue()) goto L16;
        if (D() == false) goto L12;
        Game r14 = new Game.Builder().game_id("guppy_yn_dl").game_name("骨牌游戏").uid(101622016L).avatar("https://o-id.ihago.net/ikxd/5d9cb639f237951f298899d8a876e43d.png").name("老王").before_time(10).build();
    L13:
        Intrinsics.checkNotNullExpressionValue(r14, "responseGame");
        com.yy.hiyo.module.homepage.noactionuser.a r4 = new com.yy.hiyo.module.homepage.noactionuser.a(r14);
        this.m = r4;
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.module.homepage.noactionuser.Game");
        r3 = r4.b();
        com.yy.hiyo.module.homepage.noactionuser.b r5 = this.m;
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.module.homepage.noactionuser.Game");
        String r9 = String.valueOf(((com.yy.hiyo.module.homepage.noactionuser.a) r5).f());
        NoActionUserActiveStatic.WindowType r10 = NoActionUserActiveStatic.WindowType.GAME;
    L14:
        String r6 = r3;
    L26:
        NoActionUserActiveStatic r7 = NoActionUserActiveStatic.a;
        if (this.l <= 0) goto L29;
        boolean r8 = true;
    L30:
        r7.a(r8, r6, "", "", r9, r10, w());
        L();
        F0();
        return;
    L29:
        r8 = false;
        goto L30
    L12:
        r14 = r13.game;
        goto L13
    L16:
        if (r2 != EStrategy.EStrategy_VoiceRoom.getValue()) goto L23;
        VoiceRoom r15 = r13.voice_room;
        Intrinsics.checkNotNullExpressionValue(r15, "response.voice_room");
        i r11 = new i(r15);
        this.m = r11;
        Intrinsics.f(r11, "null cannot be cast to non-null type com.yy.hiyo.module.homepage.noactionuser.VoiceRoom");
        Iterator<Long> r16 = r11.e().iterator();
        String r12 = "";
    L19:
        if (r16.hasNext() == false) goto L21;
        r12 = r12 + '#' + r16.next().longValue();
        goto L19
    L21:
        r10 = NoActionUserActiveStatic.WindowType.VOICE_ROOM;
        r9 = r12;
        goto L14
    L23:
        if (r2 != EStrategy.EStrategy_Social.getValue()) goto L25;
        Social r17 = r13.social;
        Intrinsics.checkNotNullExpressionValue(r17, "response.social");
        this.m = new h(r17);
        r0 = NoActionUserActiveStatic.WindowType.SOCIAL;
    L25:
        r10 = r0;
        r6 = "";
        r9 = r6;
        goto L26
    L5:
        if (D() == false) goto L7;
        this.l = EStrategy.EStrategy_Game.getValue();
        goto L7
    }

    private final void C0() {
        NoActionUserActiveStatic.a.f(w());
        GrowthExperimentController r0 = r();
        if (r0 == null) goto L6;
        r0.KO(new d(this));
        return;
    }

    private final void D0(net.ihago.act.api.returnusers.ReportLoginRsp r8) {
        m.l("NoActionUserExperiment", "handleUserReturnAction onResponse actionType: %s  jumpUrl: %s", new Object[]{Integer.valueOf(r8.getActionValue()), r8.info.jump_url});
        ActionInfo r5 = r8.info;
        m.l("NoActionUserExperiment", "handleUserReturnAction coin: %s  diamond: %s  roomId: %s  gameId: %s", new Object[]{r5.coins, r5.diamonds, r5.room_id, r5.game_id});
        int r0 = r8.getActionValue();
        this.p = r0;
        this.q = r8.info;
        if (r0 == ActionType.kActionTypeNone.getValue()) goto L13;
        if (this.p != ActionType.kActionTypeGame.getValue()) goto L7;
    L10:
        ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).addGameInfoListener(w0(), true);
    L11:
        L();
    L16:
        NoActionUserActiveStatic r9 = NoActionUserActiveStatic.a;
        ActionInfo r1 = this.q;
        Integer r2 = Integer.valueOf(this.p);
        GameInfo r3 = this.s;
        if (r3 == null) goto L19;
        String r4 = r3.gid;
    L20:
        r9.g("get_server_return_user_info", r1, r2, r4);
        return;
    L19:
        r4 = null;
        goto L20
    L7:
        if (this.p == ActionType.kActionTypeGameCoin.getValue()) goto L10;
        G0();
        goto L11
    L13:
        if (D() == false) goto L15;
        this.p = ActionType.kActionTypeChannel.getValue();
        this.q = new ActionInfo.Builder().avatar("https://o-id.ihago.net/ikxd/5d9cb639f237951f298899d8a876e43d.png").room_id("sdfsdfsdfsdfsdf").room_invite_uid(101622016L).room_invite_name("joker").jump_url("https://test.ihago.net/a/tacit-qa/index.html").build();
        G0();
        goto L16
    L15:
        w = false;
        s0();
        goto L16
    }

    private final void E0() {
        com.yy.hiyo.module.homepage.returnuser.f r0 = this.r;
        ActionInfo r1 = this.q;
        boolean r2 = false;
        if (r0 == null) goto L13;
        if (r1 == null) goto L13;
        Integer r3 = r1.coins;
        Intrinsics.checkNotNullExpressionValue(r3, "actionInfo.coins");
        if (r3.intValue() <= 0) goto L8;
        Integer r4 = r1.coins;
    L9:
        Integer r5 = r1.coins;
        Intrinsics.checkNotNullExpressionValue(r5, "actionInfo.coins");
        if (r5.intValue() <= 0) goto L12;
        r2 = true;
    L12:
        Intrinsics.checkNotNullExpressionValue(r4, "count");
        r0.Z(r2, r4.intValue());
        return;
    L8:
        r4 = r1.diamonds;
    L13:
        m.l("NoActionUserExperiment", "mPanel is null!!!", new Object[0]);
        y0();
    }

    private final void F0() {
        m.l("NoActionUserExperiment", "showNoActionPanel, strategy: " + this.l + ", data: " + this.m, new Object[0]);
        if (this.m != null) goto L5;
    L19:
        v = false;
        s0();
        return;
    L5:
        if (this.l <= 0) goto L19;
        if (w() == false) goto L21;
        int r0 = this.l;
        if (r0 != EStrategy.EStrategy_Game.getValue()) goto L13;
        com.yy.hiyo.module.homepage.noactionuser.strategy.game.e r1 = com.yy.hiyo.module.homepage.noactionuser.strategy.game.e.c.a(x0());
        com.yy.hiyo.module.homepage.noactionuser.b r2 = this.m;
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.hiyo.module.homepage.noactionuser.Game");
        r1.f((com.yy.hiyo.module.homepage.noactionuser.a) r2);
        return;
    L13:
        if (r0 != EStrategy.EStrategy_VoiceRoom.getValue()) goto L16;
        com.yy.hiyo.module.homepage.noactionuser.strategy.voiceroom.e r3 = com.yy.hiyo.module.homepage.noactionuser.strategy.voiceroom.e.c.a(x0());
        com.yy.hiyo.module.homepage.noactionuser.b r4 = this.m;
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.module.homepage.noactionuser.VoiceRoom");
        r3.e((i) r4);
        return;
    L16:
        if (r0 != EStrategy.EStrategy_Social.getValue()) goto L24;
        com.yy.hiyo.module.homepage.noactionuser.strategy.social.e r5 = com.yy.hiyo.module.homepage.noactionuser.strategy.social.e.c.a(x0());
        com.yy.hiyo.module.homepage.noactionuser.b r6 = this.m;
        Intrinsics.f(r6, "null cannot be cast to non-null type com.yy.hiyo.module.homepage.noactionuser.Social");
        r5.e((h) r6);
        return;
    L24:
        return;
    }

    private final void G0() {
        if (w() == true) goto L6;
        return;
    L6:
        if (this.p != ActionType.kActionTypeNone.getValue()) goto L8;
        return;
    L8:
        if (this.q != null) goto L11;
        return;
    L11:
        if (this.p == ActionType.kActionTypeGame.getValue()) goto L15;
        if (this.p == ActionType.kActionTypeGameCoin.getValue()) goto L15;
    L19:
        if (r0() == true) goto L21;
        return;
    L21:
        DefaultWindow r0 = (DefaultWindow) s();
        if (r0 == null) goto L36;
        Ref$BooleanRef r1 = new Ref$BooleanRef();
        r1.element = true;
        com.yy.hiyo.module.homepage.returnuser.f r4 = new com.yy.hiyo.module.homepage.returnuser.f(q(), this.p, this.q, this.s);
        this.r = r4;
        r4.setIReturnViewCallback(new e(r1, this));
        com.yy.hiyo.module.homepage.returnuser.f r5 = this.r;
        if (r5 == null) goto L26;
        r5.setListener(new f(r1, this));
    L26:
        com.yy.hiyo.module.homepage.returnuser.f r2 = this.r;
        if (r2 == null) goto L29;
        r2.setCanHideOutside(false);
    L29:
        r0.getPanelLayer().xc(this.r, true);
        NoActionUserActiveStatic r3 = NoActionUserActiveStatic.a;
        ActionInfo r6 = this.q;
        Integer r7 = Integer.valueOf(this.p);
        GameInfo r8 = this.s;
        if (r8 == null) goto L32;
        String r9 = r8.gid;
    L33:
        r3.g("return_windows_show", r6, r7, r9);
        return;
    L32:
        r9 = null;
        goto L33
    L36:
        return;
    L15:
        if (this.s != null) goto L19;
        m.l("NoActionUserExperiment", "showReturnUserPanel mGameInfo == null !!!", new Object[0]);
    }

    public static final /* synthetic */ boolean S(NoActionUserExperiment r0) {
        return r0.r0();
    }

    public static final /* synthetic */ void T(NoActionUserExperiment r0) {
        r0.s0();
    }

    public static final /* synthetic */ void U(NoActionUserExperiment r0) {
        r0.t0();
    }

    public static final /* synthetic */ void V(NoActionUserExperiment r0) {
        r0.u0();
    }

    public static final /* synthetic */ ActionInfo W(NoActionUserExperiment r0) {
        return r0.q;
    }

    public static final /* synthetic */ int X(NoActionUserExperiment r0) {
        return r0.p;
    }

    public static final /* synthetic */ GameInfo Y(NoActionUserExperiment r0) {
        return r0.s;
    }

    public static final /* synthetic */ g Z(NoActionUserExperiment r0) {
        return r0.n;
    }

    public static final /* synthetic */ String a0() {
        return x;
    }

    public static final /* synthetic */ String b0() {
        return y;
    }

    public static final /* synthetic */ boolean c0() {
        return v;
    }

    public static final /* synthetic */ boolean d0() {
        return w;
    }

    public static final /* synthetic */ void e0(NoActionUserExperiment r0) {
        r0.y0();
    }

    public static final /* synthetic */ void f0(NoActionUserExperiment r0) {
        r0.z0();
    }

    public static final /* synthetic */ void g0(NoActionUserExperiment r0, ReportLoginRsp r1) {
        r0.B0(r1);
    }

    public static final /* synthetic */ void h0(NoActionUserExperiment r0, net.ihago.act.api.returnusers.ReportLoginRsp r1) {
        r0.D0(r1);
    }

    public static final /* synthetic */ boolean i0(NoActionUserExperiment r0) {
        return r0.w();
    }

    public static final /* synthetic */ void j0(NoActionUserExperiment r0, GameInfo r1) {
        r0.s = r1;
    }

    public static final /* synthetic */ void k0(NoActionUserExperiment r0, g r1) {
        r0.n = r1;
    }

    public static final /* synthetic */ void l0(String r0) {
        x = r0;
    }

    public static final /* synthetic */ void m0(String r0) {
        y = r0;
    }

    public static final /* synthetic */ void n0(boolean r0) {
        v = r0;
    }

    public static final /* synthetic */ void o0(boolean r0) {
        w = r0;
    }

    public static final /* synthetic */ void p0(NoActionUserExperiment r0) {
        r0.E0();
    }

    public static final /* synthetic */ void q0(NoActionUserExperiment r0) {
        r0.G0();
    }

    private final boolean r0() {
        if (com.yy.framework.core.ui.dialog.frame.YYDialog.b.hasDialogShowing() == false) goto L6;
        m.l("NoActionUserExperiment", "canShowDialog false, has other dialog showing", new Object[0]);
        return false;
    L6:
        com.yy.hiyo.module.homepage.returnuser.f r0 = this.r;
        if (r0 != null) goto L9;
    L11:
        boolean r1 = false;
    L12:
        if (r1 == false) goto L15;
        m.l("NoActionUserExperiment", "canShowDialog false, returnUserPanel showing", new Object[0]);
        return false;
    L15:
        g r2 = this.n;
        if (r2 != null) goto L18;
    L20:
        boolean r3 = false;
    L21:
        if (r3 == false) goto L24;
        m.l("NoActionUserExperiment", "canShowDialog false, noActionPanel showing", new Object[0]);
        return false;
    L24:
        return true;
    L18:
        if (r2.isShowing() != true) goto L20;
        r3 = true;
        goto L21
    L9:
        if (r0.isShowing() != true) goto L11;
        r1 = true;
        goto L12
    }

    private final void s0() {
        if (w == false) goto L5;
        return;
    L5:
        if (v == true) goto L9;
        K();
        return;
    }

    private final void t0() {
        g r0 = this.n;
        if (r0 == null) goto L15;
        this.n = null;
        AbstractWindow r2 = s();
        if ((r2 instanceof DefaultWindow) == false) goto L7;
        DefaultWindow r3 = (DefaultWindow) r2;
    L8:
        r0.setCloseByOutSide(false);
        if (r3 == null) goto L13;
        e0 r4 = r3.getPanelLayer();
        if (r4 == null) goto L13;
        r4.jc(r0, false);
    L13:
        this.l = 0;
        this.m = null;
        v = false;
        s0();
        return;
    L7:
        r3 = null;
        goto L8
    }

    private final void u0() {
        com.yy.hiyo.module.homepage.returnuser.f r0 = this.r;
        if (r0 == null) goto L15;
        this.r = null;
        AbstractWindow r2 = s();
        if ((r2 instanceof DefaultWindow) == false) goto L7;
        DefaultWindow r3 = (DefaultWindow) r2;
    L9:
        if (r3 == null) goto L13;
        e0 r4 = r3.getPanelLayer();
        if (r4 == null) goto L13;
        r4.jc(r0, false);
    L13:
        this.p = ActionType.kActionTypeNone.getValue();
        this.q = null;
        this.s = null;
        w = false;
        s0();
        return;
    L7:
        r3 = null;
        goto L9
    }

    private final void v0() {
        m.l("NoActionUserExperiment", "doReportLogin", new Object[0]);
        if (v == false) goto L6;
        A0();
    L6:
        if (w == false) goto L9;
        C0();
        return;
    }

    private final u w0() {
        return (u) this.t.getValue();
    }

    private final com.yy.hiyo.module.homepage.noactionuser.e x0() {
        return (com.yy.hiyo.module.homepage.noactionuser.e) this.o.getValue();
    }

    private final void y0() {
        boolean r1 = true;
        m.l("NoActionUserExperiment", "handleAfterAwardForReturnUser : %s", new Object[]{Integer.valueOf(this.p)});
        ActionInfo r2 = this.q;
        String r5 = null;
        if (r2 == null) goto L5;
        String r3 = r2.jump_url;
    L7:
        if (CommonExtensionsKt.k(r3) == false) goto L11;
        m.l("NoActionUserExperiment", "handleAfterAwardForReturnUser jump to url: " + r3, new Object[0]);
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r3);
        u0();
        return;
    L11:
        if (this.p != ActionType.kActionTypeGame.getValue()) goto L13;
    L35:
        GameInfo r4 = this.s;
        if (r4 == null) goto L38;
        r5 = r4.gid;
    L38:
        if (r5 != null) goto L40;
    L43:
        if (r1 == false) goto L46;
        m.d("NoActionUserExperiment", "goToGame gid is null!!!", new Object[0]);
        return;
    L46:
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(com.yy.base.env.a.a() + "game/jumpGame?gameId=" + r5 + "&openGameSource=" + GameContextDef$GameFrom.RETURN_HAGO_GAME);
    L47:
        u0();
        return;
    L40:
        if (r5.length() == 0) goto L43;
        r1 = false;
        goto L43
    L13:
        if (this.p == ActionType.kActionTypeGameCoin.getValue()) goto L35;
        if (this.p != ActionType.kActionTypeChannel.getValue()) goto L18;
    L23:
        ActionInfo r6 = this.q;
        if (r6 == null) goto L26;
        r5 = r6.room_id;
    L26:
        if (r5 != null) goto L28;
    L31:
        if (r1 == false) goto L34;
        m.d("NoActionUserExperiment", "RoomId is null!!!, need go to channelList!!", new Object[0]);
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(com.yy.base.env.a.a() + "voiceRoom/list?isDeepLink=true&show_guide=false");
        return;
    L34:
        EnterParam r0 = EnterParam.of(r5).Z(53).a0(new EntryInfo(FirstEntType.SUB_WINDOW, "4", null, 4, null)).V();
        Intrinsics.checkNotNullExpressionValue(r0, "of(roomId)\n             …\n                .build()");
        ((t) ServiceManagerProxy.getService(t.class)).zd(r0);
        goto L47
    L28:
        if (r5.length() == 0) goto L31;
        r1 = false;
        goto L31
    L18:
        if (this.p == ActionType.kActionTypeChannelDiamond.getValue()) goto L23;
        if (this.p != ActionType.kActionTypeMall.getValue()) goto L47;
        com.yy.hiyo.coins.base.f.b(ServiceManagerProxy.d(), "returnUser");
        goto L47
    L5:
        r3 = null;
        goto L7
    }

    private final void z0() {
        m.l("NoActionUserExperiment", "start getAward: %s", new Object[]{Integer.valueOf(this.p)});
        GrowthExperimentController r0 = r();
        if (r0 == null) goto L6;
        r0.GO(new b(this));
        return;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void E(@NotNull Message r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    @Nullable
    public Object F(@NotNull Message r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        if (r2.what != com.yy.appbase.growth.l.a0) goto L17;
        g r3 = this.n;
        boolean r0 = false;
        if (r3 == null) goto L7;
        boolean r4 = r3.isShowing();
    L8:
        if (r4 == true) goto L14;
        com.yy.hiyo.module.homepage.returnuser.f r5 = this.r;
        if (r5 == null) goto L12;
        boolean r6 = r5.isShowing();
    L13:
        if (r6 == true) goto L14;
    L16:
        return Boolean.valueOf(r0);
    L12:
        r6 = false;
    L14:
        r0 = true;
        goto L16
    L7:
        r4 = false;
        goto L8
    L17:
        return null;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void G(@NotNull y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
        if (r2.a != a0.x) goto L6;
        v0();
        return;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void I() {
        m.l("NoActionUserExperiment", "onRecycle", new Object[0]);
        v = false;
        w = false;
        x = null;
        y = null;
        Q();
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void J(@Nullable String r1, @Nullable String r2, @Nullable PageType r3, @Nullable PageType r4) {
        super.J(r1, r2, r3, r4);
        if (w() == false) goto L6;
        F0();
        G0();
        return;
    }
}
