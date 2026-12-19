package com.yy.hiyo.gamelist.growth;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.growth.AbsExperiment;
import com.yy.appbase.growth.GrowthExperimentController;
import com.yy.appbase.growth.n;
import com.yy.appbase.im.GameMessageModel;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.home.PageType;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.g1;
import com.yy.base.utils.p1;
import com.yy.framework.core.a0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.hiyo.annotations.GrowthExperimentCreator;
import com.yy.hiyo.game.base.BaseGameReqBean;
import com.yy.hiyo.game.base.IMGamePkAcceptNotifyBean;
import com.yy.hiyo.game.base.IMGamePkCancelNotifyBean;
import com.yy.hiyo.game.base.IMGamePkNotifyBean;
import com.yy.hiyo.game.base.IMGameResBean;
import com.yy.hiyo.game.base.IMPKAcceptReqBean;
import com.yy.hiyo.game.base.IMPKAcceptResBean;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.bean.GameContextDef$GameFrom;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.gamelist.home.HomeMainControllerNew;
import com.yy.hiyo.proto.r;
import common.ERet;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import net.ihago.act.api.lowactive.BlankReq;
import net.ihago.act.api.lowactive.BlankRsp;
import net.ihago.act.api.lowactive.GameInfo;
import net.ihago.act.api.lowactive.GetFloatLayerRsp;
import net.ihago.act.api.lowactive.UserGroup;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class NewUserPathExperiment extends AbsExperiment {

    @NotNull
    public static final a t = null;

    @Nullable
    private static String u;
    private boolean l;

    @Nullable
    private GameInfo m;

    @Nullable
    private com.yy.hiyo.gamelist.growth.newuser.j n;

    @Nullable
    private Long o;

    @Nullable
    private Long p;
    private long q;

    @Nullable
    private com.yy.appbase.im.a r;

    @NotNull
    private final kotlin.j s;

    @GrowthExperimentCreator
    public static final class NewUserPathExperimentCreator extends com.yy.appbase.growth.d {
        public NewUserPathExperimentCreator() {
        }

        @Override // com.yy.appbase.growth.d
        @NotNull
        protected AbsExperiment p() {
            return new NewUserPathExperiment();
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
            NewUserPathExperiment.m0(null);
        }

        @Override // com.yy.appbase.growth.d
        protected boolean y() {
            return true;
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[UserGroup.values().length];
            r0[UserGroup.UG_R0.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[UserGroup.UG_R1.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[UserGroup.UG_R2.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    public static final class c implements n {
        final /* synthetic */ Function2<com.yy.hiyo.game.base.bean.GameInfo, Boolean, Unit> a;
        final /* synthetic */ com.yy.hiyo.game.base.bean.GameInfo b;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function2<? super com.yy.hiyo.game.base.bean.GameInfo, ? super Boolean, Unit> r1, com.yy.hiyo.game.base.bean.GameInfo r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.growth.n
        public void onResult(@Nullable String r2, boolean r3) {
            this.a.invoke(this.b, Boolean.valueOf(r3));
        }
    }

    public static final class d extends com.yy.hiyo.proto.callback.k<GetFloatLayerRsp> {
        final /* synthetic */ NewUserPathExperiment g;

        d(NewUserPathExperiment r1) {
            this.g = r1;
        }

        public static /* synthetic */ void x(GetFloatLayerRsp r0, NewUserPathExperiment r1) {
            z(r0, r1);
        }

        private static final void z(GetFloatLayerRsp r2, NewUserPathExperiment r3) {
            Intrinsics.checkNotNullParameter(r2, "$res");
            Intrinsics.checkNotNullParameter(r3, "this$0");
            if (r2.group == UserGroup.UG_UnKown) goto L5;
        L7:
            NewUserPathExperiment.g0(r3, r2);
            return;
        L5:
            if (r3.D() == false) goto L7;
            r2 = new GetFloatLayerRsp.Builder().group(UserGroup.UG_R2).game(new GameInfo.Builder().id("yangyangdazuozhan_yn").name("羊羊大作战").mode(1).icon("https://o-id.ihago.net/ikxd/c713c25cf0ed8a3f47dd80d950a92484.png").build()).build();
            Intrinsics.checkNotNullExpressionValue(r2, "Builder()\n              …                 .build()");
            goto L7
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            y((GetFloatLayerRsp) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            com.yy.base.logger.m.d("NewUserPathExperiment", "requestNewUserPath error.code:" + r4 + ", msg:" + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            y((GetFloatLayerRsp) r1, r2, r4);
        }

        public void y(@NotNull final GetFloatLayerRsp r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, "res");
            if (q(r5) == false) goto L5;
            com.yy.base.logger.m.l("NewUserPathExperiment", "requestNewUserPath success group: " + r4.group, new Object[0]);
            final NewUserPathExperiment r6 = this.g;
            u.X(new h(r4, r6), 10000);
            return;
        L5:
            com.yy.base.logger.m.d("NewUserPathExperiment", "requestNewUserPath error.code:" + r5 + ", msg:" + r7, new Object[0]);
        }
    }

    public static final class e implements com.yy.hiyo.game.service.callback.j {
        final /* synthetic */ NewUserPathExperiment a;
        final /* synthetic */ GameMessageModel b;

        e(NewUserPathExperiment r1, GameMessageModel r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public /* synthetic */ void a(IMGamePkCancelNotifyBean r1) {
            com.yy.hiyo.game.service.callback.i.b(this, r1);
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public void b(@Nullable IMPKAcceptResBean r11) {
            if (r11 != null) goto L5;
            return;
        L5:
            if (r11.getCode() != ERet.kRetErrImPkInviteOutOfDate.getValue()) goto L8;
            com.yy.base.logger.m.l("NewUserPathExperiment", "onPkAcceptRes outOfDate", new Object[0]);
            return;
        L8:
            NewUserPathExperiment r2 = this.a;
            GameMessageModel r3 = this.b;
            String r4 = r11.getGameId();
            Intrinsics.checkNotNullExpressionValue(r4, "imGameResBean.gameId");
            boolean r5 = r11.isAccept();
            String r6 = r11.getResource().getUrl();
            Intrinsics.checkNotNullExpressionValue(r6, "imGameResBean.resource.url");
            String r7 = r11.getResource().getRoomid();
            Intrinsics.checkNotNullExpressionValue(r7, "imGameResBean.resource.roomid");
            String r8 = r11.getPkId();
            Intrinsics.checkNotNullExpressionValue(r8, "imGameResBean.pkId");
            NewUserPathExperiment.i0(r2, r3, r4, r5, r6, r7, r8, r11.isGoldGame());
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public /* synthetic */ void c(IMGamePkAcceptNotifyBean r1) {
            com.yy.hiyo.game.service.callback.i.a(this, r1);
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public /* synthetic */ void d(IMGamePkNotifyBean r1) {
            com.yy.hiyo.game.service.callback.i.c(this, r1);
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public /* synthetic */ void e(IMGameResBean r1, boolean r2, Map r3) {
            com.yy.hiyo.game.service.callback.i.h(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public /* synthetic */ void f() {
            com.yy.hiyo.game.service.callback.i.e(this);
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public /* synthetic */ void g(BaseGameReqBean r1) {
            com.yy.hiyo.game.service.callback.i.f(this, r1);
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public /* synthetic */ void h(IMGameResBean r1) {
            com.yy.hiyo.game.service.callback.i.g(this, r1);
        }
    }

    public static final class f extends com.yy.hiyo.proto.callback.k<BlankRsp> {
        f() {
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((BlankRsp) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((BlankRsp) r1, r2, r4);
        }

        public void x(@NotNull BlankRsp r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
        }
    }

    public static final class g implements t {
        final /* synthetic */ long a;
        final /* synthetic */ g0 b;
        final /* synthetic */ UserInfoKS c;

        g(long r1, g0 r3, UserInfoKS r4) {
            this.a = r1;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r7) {
            Intrinsics.checkNotNullParameter(r7, "userInfoList");
            Iterator<? extends UserInfoKS> r8 = r7.iterator();
        L4:
            if (r8.hasNext() == false) goto L12;
            UserInfoKS r0 = r8.next();
            if (r0.uid != this.a) goto L4;
            this.b.tr(r0, this.c);
            return;
        }
    }

    static {
        t = new a(null);
    }

    public NewUserPathExperiment() {
        this.s = kotlin.k.b(new NewUserPathExperiment$mImLifeListener$2(this));
        m("NewUserPathExperiment");
        P(false);
        HomeMainControllerNew.a.a(new com.yy.hiyo.gamelist.growth.e(this));
    }

    private final boolean A0() {
        if (com.yy.base.env.l.h0 <= ((e().a().q().b() * 60) * 1000)) goto L6;
        com.yy.base.logger.m.l("NewUserPathExperiment", "satisfiedR0Condition yesterday run time not satisfied , time:" + com.yy.base.env.l.h0, new Object[0]);
        return false;
    L6:
        E0();
        return true;
    }

    private final boolean B0() {
        if (com.yy.base.env.l.h0 <= ((e().a().q().b() * 60) * 1000)) goto L7;
        com.yy.base.logger.m.l("NewUserPathExperiment", "satisfiedR2Condition yesterday run time not satisfied, time:" + com.yy.base.env.l.h0 + ' ', new Object[0]);
        return false;
    L7:
        if (this.l == false) goto L10;
        com.yy.base.logger.m.l("NewUserPathExperiment", "satisfiedR2Condition home item has clicked", new Object[0]);
        return false;
    L10:
        StringBuilder r1 = new StringBuilder();
        r1.append("satisfiedR2Condition currentTab: ");
        AbstractWindow r2 = s();
        if (r2 == null) goto L13;
        String r3 = r2.getName();
    L14:
        r1.append(com.yy.appbase.constant.b.b(r3));
        com.yy.base.logger.m.b("NewUserPathExperiment", r1.toString(), new Object[0]);
        if (z() == true) goto L17;
        return false;
    L17:
        E0();
        return true;
    L13:
        r3 = null;
        goto L14
    }

    private final void C0(long r1, boolean r3) {
        if (r3 == false) goto L4;
        this.o = Long.valueOf(r1);
        Calendar r2 = Calendar.getInstance();
        r2.setTimeInMillis(System.currentTimeMillis());
        r2.add(5, 1);
        long r4 = r2.getTimeInMillis();
    L5:
        this.p = Long.valueOf(r4);
        u.q(new com.yy.hiyo.gamelist.growth.c(this));
        return;
    L4:
        r4 = 0;
        this.o = 0L;
        goto L5
    }

    private static final void D0(NewUserPathExperiment r7) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        JSONObject r0 = com.yy.base.utils.json.a.e();     // Catch: Exception -> L12
        Long r2 = r7.o;     // Catch: Exception -> L12
        long r3 = 0;
        if (r2 == null) goto L6;
        long r5 = r2.longValue();     // Catch: Exception -> L12
    L7:
        r0.put("uid", r5);     // Catch: Exception -> L12
        Long r8 = r7.p;     // Catch: Exception -> L12
        if (r8 == null) goto L10;
        r3 = r8.longValue();     // Catch: Exception -> L12
    L10:
        r0.put("timestamp", r3);     // Catch: Exception -> L12
        com.yy.appbase.account.a.a().putString("key_new_user_ai_invite", r0.toString());     // Catch: Exception -> L12
        return;
    L6:
        r5 = 0;
    L12:
        e = move-exception;
        com.yy.base.logger.m.c("NewUserPathExperiment", "setAiInvite error", e, new Object[0]);
    }

    private final void E0() {
        u = com.yy.base.utils.l.a(Calendar.getInstance().getTime(), "yyyy-MM-dd");
        SharedPreferences.Editor r0 = g1.d().edit();
        if (r0 == null) goto L7;
        SharedPreferences.Editor r1 = r0.putString("new_user_path_has_shown_path" + com.yy.appbase.account.b.n(), u);
        if (r1 == null) goto L7;
        r1.apply();
    L7:
        com.yy.base.logger.m.l("NewUserPathExperiment", "updateReportTime date: " + u, new Object[0]);
    }

    public static /* synthetic */ void S(NewUserPathExperiment r0, Ref$BooleanRef r1) {
        t0(r0, r1);
    }

    public static /* synthetic */ void T(NewUserPathExperiment r0) {
        D0(r0);
    }

    public static /* synthetic */ void U(NewUserPathExperiment r0, com.yy.hiyo.gamelist.base.bean.d r1) {
        X(r0, r1);
    }

    public static /* synthetic */ void V(Function1 r0, long r1, NewUserPathExperiment r3) {
        x0(r0, r1, r3);
    }

    public static /* synthetic */ void W(NewUserPathExperiment r0, Function1 r1, long r2) {
        w0(r0, r1, r2);
    }

    private static final void X(NewUserPathExperiment r0, com.yy.hiyo.gamelist.base.bean.d r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.l = true;
        r0.u0();
    }

    private final void Y(final GameMessageModel r10) {
        boolean r2 = false;
        com.yy.base.logger.m.l("NewUserPathExperiment", "acceptShadowAiInvite shadowAi: " + r10.getShadowUid() + ", fromUid: " + r10.getFromUserId() + ", nick: " + r10.getFromUserName() + ", avatar: " + r10.getFromUserAvatar(), new Object[0]);
        if (r10.getGameTimeLimitType() != 1) goto L13;
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L11;
        com.yy.hiyo.game.service.j r3 = (com.yy.hiyo.game.service.j) r1.U(com.yy.hiyo.game.service.j.class);
        if (r3 == null) goto L11;
        if (r3.Ei(r10.getPkId()) == true) goto L11;
        r2 = true;
    L11:
        if (r2 == false) goto L13;
        return;
    L13:
        c0 r4 = ServiceManagerProxy.d();
        com.yy.hiyo.game.service.j r5 = null;
        if (r4 == null) goto L16;
        com.yy.hiyo.game.service.i r6 = (com.yy.hiyo.game.service.i) r4.U(com.yy.hiyo.game.service.i.class);
    L17:
        if (r6 != null) goto L19;
        return;
    L19:
        com.yy.hiyo.game.base.bean.GameInfo r7 = r6.getGameInfoByGid(r10.getGameId());
        if (r7 != null) goto L22;
        return;
    L22:
        c0 r8 = ServiceManagerProxy.d();
        if (r8 == null) goto L25;
        IGameService r9 = (IGameService) r8.U(IGameService.class);
    L26:
        if (r9 != null) goto L28;
        return;
    L28:
        boolean r11 = r9.ry(r7);
        if (r10.getGameTimeLimitType() != 1) goto L48;
        if (r11 == false) goto L46;
        c0 r12 = ServiceManagerProxy.d();
        if (r12 == null) goto L34;
        g0 r13 = (g0) r12.U(g0.class);
    L35:
        if (r13 != null) goto L37;
        return;
    L37:
        UserInfoKS r14 = r13.u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r14, "iUserInfoService.getUserInfo(AccountUtil.getUid())");
        if (r14.ver > 0) goto L40;
        return;
    L40:
        c0 r15 = ServiceManagerProxy.d();
        if (r15 == null) goto L43;
        r5 = (com.yy.hiyo.game.service.j) r15.U(com.yy.hiyo.game.service.j.class);
    L43:
        if (r5 != null) goto L45;
        return;
    L45:
        q0(r10, r14, r5, r7);
        return;
    L34:
        r13 = null;
        goto L35
    L46:
        n0(r7.gid, new NewUserPathExperiment$acceptShadowAiInvite$1(this, r10));
        return;
    L48:
        return;
    L25:
        r9 = null;
        goto L26
    L16:
        r6 = null;
        goto L17
    }

    public static final /* synthetic */ void Z(NewUserPathExperiment r0, GameMessageModel r1) {
        r0.Y(r1);
    }

    public static final /* synthetic */ void a0(NewUserPathExperiment r0, String r1, Function2 r2) {
        r0.n0(r1, r2);
    }

    public static final /* synthetic */ com.yy.appbase.im.a b0(NewUserPathExperiment r0) {
        return r0.r;
    }

    public static final /* synthetic */ com.yy.appbase.im.c c0(NewUserPathExperiment r0) {
        return r0.p0();
    }

    public static final /* synthetic */ GameInfo d0(NewUserPathExperiment r0) {
        return r0.m;
    }

    public static final /* synthetic */ long e0(NewUserPathExperiment r2) {
        return r2.q;
    }

    public static final /* synthetic */ Long f0(NewUserPathExperiment r0) {
        return r0.o;
    }

    public static final /* synthetic */ void g0(NewUserPathExperiment r0, GetFloatLayerRsp r1) {
        r0.s0(r1);
    }

    public static final /* synthetic */ void h0(NewUserPathExperiment r0) {
        r0.u0();
    }

    public static final /* synthetic */ void i0(NewUserPathExperiment r0, GameMessageModel r1, String r2, boolean r3, String r4, String r5, String r6, boolean r7) {
        r0.z0(r1, r2, r3, r4, r5, r6, r7);
    }

    public static final /* synthetic */ void j0(NewUserPathExperiment r0, long r1, boolean r3) {
        r0.C0(r1, r3);
    }

    public static final /* synthetic */ void k0(NewUserPathExperiment r0, com.yy.appbase.im.a r1) {
        r0.r = r1;
    }

    public static final /* synthetic */ void l0(NewUserPathExperiment r0, long r1) {
        r0.q = r1;
    }

    public static final /* synthetic */ void m0(String r0) {
        u = r0;
    }

    private final void n0(String r7, Function2<? super com.yy.hiyo.game.base.bean.GameInfo, ? super Boolean, Unit> r8) {
        if (r7 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        DefaultWindow r4 = null;
        if (r2 == false) goto L13;
        com.yy.base.logger.m.d("NewUserPathExperiment", "canPlay():gameId is empty!!!", new Object[0]);
        r8.invoke(null, Boolean.FALSE);
        return;
    L13:
        com.yy.hiyo.game.service.i r3 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        if (r3 == null) goto L16;
        com.yy.hiyo.game.base.bean.GameInfo r5 = r3.getGameInfoByGid(r7);
    L17:
        if (r5 != null) goto L21;
        com.yy.base.logger.m.d("NewUserPathExperiment", "canPlay(): gameInfo(" + r7 + ") is null!!!", new Object[0]);
        r8.invoke(null, Boolean.FALSE);
        return;
    L21:
        if (((IGameService) ServiceManagerProxy.getService(IGameService.class)).ry(r5) == true) goto L30;
        com.yy.hiyo.gamelist.growth.newuser.e r1 = new com.yy.hiyo.gamelist.growth.newuser.e(q(), r7, new c(r8, r5));
        AbstractWindow r9 = s();
        if ((r9 instanceof DefaultWindow) == false) goto L25;
        r4 = (DefaultWindow) r9;
    L25:
        if (r4 == null) goto L45;
        e0 r10 = r4.getPanelLayer();
        if (r10 == null) goto L46;
        r10.xc(r1, true);
        return;
    L46:
        return;
    L45:
        return;
    L30:
        c0 r11 = ServiceManagerProxy.d();
        if (r11 == null) goto L35;
        com.yy.hiyo.game.service.f r12 = (com.yy.hiyo.game.service.f) r11.U(com.yy.hiyo.game.service.f.class);
        if (r12 == null) goto L35;
        boolean r13 = r12.isPlaying();
    L36:
        if (r13 == false) goto L40;
        com.yy.base.logger.m.d("NewUserPathExperiment", "canPlay():game is playing!!!", new Object[0]);
        r8.invoke(r5, Boolean.FALSE);
        return;
    L40:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L43;
        r8.invoke(r5, Boolean.FALSE);
        return;
    L43:
        r8.invoke(r5, Boolean.TRUE);
        return;
    L35:
        r13 = false;
        goto L36
    L16:
        r5 = null;
        goto L17
    L5:
        if (r7.length() == 0) goto L8;
        r2 = false;
        goto L9
    }

    private final void o0() {
        if (u != null) goto L5;
        u = g1.d().getString("new_user_path_has_shown_path" + com.yy.appbase.account.b.n(), "");
    L5:
        String r0 = com.yy.base.utils.l.a(Calendar.getInstance().getTime(), "yyyy-MM-dd");
        com.yy.base.logger.m.l("NewUserPathExperiment", "precondition reportTime: " + u + ", date: " + r0, new Object[0]);
        if (p1.n(r0, u) == false) goto L8;
        return;
    L8:
        GrowthExperimentController r1 = r();
        if (r1 == null) goto L12;
        r1.IO(new d(this));
        return;
    }

    private final com.yy.appbase.im.c p0() {
        return (com.yy.appbase.im.c) this.s.getValue();
    }

    private final void q0(GameMessageModel r4, UserInfoKS r5, com.yy.hiyo.game.service.j r6, com.yy.hiyo.game.base.bean.GameInfo r7) {
        IMPKAcceptReqBean r8 = IMPKAcceptReqBean.newBuilder().pk_id(r4.getPkId()).accept(true).isGoldGame(r4.isGoldGame()).my_sex(r5.sex).my_nick(r5.nick).my_pic_url(r5.avatar).gameVersion(r7.getModulerVer()).build();
        if (IMPKAcceptReqBean.checkBean(r8) == true) goto L6;
        return;
    L6:
        if (r4.getInviteType() == 1) goto L8;
    L10:
        c0 r9 = ServiceManagerProxy.d();
        if (r9 == null) goto L16;
        com.yy.hiyo.game.service.j r10 = (com.yy.hiyo.game.service.j) r9.U(com.yy.hiyo.game.service.j.class);
        if (r10 == null) goto L17;
        r10.KD(r4.getPkId());
        return;
    L17:
        return;
    L16:
        return;
    L8:
        if (r6.yn() == null) goto L10;
        r6.yn().mO(r8, new e(this, r4));
        goto L10
    }

    private final void r0(long r3, long r5) {
        com.yy.base.logger.m.l("NewUserPathExperiment", "handleReturnIm shadowUid: " + r3 + ", aiUid: " + r5, new Object[0]);
        r.o().M(new BlankReq.Builder().build(), new f());
        ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).V(r5);
    }

    private final void s0(GetFloatLayerRsp r12) {
        com.yy.base.logger.m.l("NewUserPathExperiment", "handleUserGroup, group: " + r12.group, new Object[0]);
        UserGroup r0 = r12.group;
        if (r0 != null) goto L5;
        int r1 = -1;
    L7:
        if (r1 != 1) goto L9;
        return;
    L9:
        if (r1 == 2) goto L20;
        if (r1 == 3) goto L14;
        com.yy.base.logger.m.d("NewUserPathExperiment", "handleUserGroup: unknown userGroup", new Object[0]);
        return;
    L14:
        if (B0() == false) goto L27;
        com.yy.base.logger.m.l("NewUserPathExperiment", "show new user float view", new Object[0]);
        final Ref$BooleanRef r2 = new Ref$BooleanRef();
        r2.element = true;
        Context r4 = q();
        GameInfo r7 = r12.game;
        Intrinsics.checkNotNullExpressionValue(r7, "data.game");
        this.n = new com.yy.hiyo.gamelist.growth.newuser.j(r4, null, 0, r7, new NewUserPathExperiment$handleUserGroup$1(r2, this), 6, null);
        com.yy.framework.core.ui.f r3 = v();
        if (r3 == null) goto L18;
        r3.a(this.n);
    L18:
        this.m = r12.game;
        u.X(new com.yy.hiyo.gamelist.growth.g(this, r2), e().a().q().a() * 1000);
        v.r().a(com.yy.framework.core.d.MSG_DISABLE_SHOW_NOTIFY_TOAST);
        L();
        return;
    L27:
        return;
    L20:
        if (A0() == false) goto L29;
        GrowthExperimentController r13 = r();
        if (r13 == null) goto L30;
        r13.FO(UserGroup.UG_R1);
        return;
    L30:
        return;
    L29:
        return;
    L5:
        r1 = b.a[r0.ordinal()];
        goto L7
    }

    private static final void t0(NewUserPathExperiment r1, Ref$BooleanRef r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$exitBySelf");
        com.yy.hiyo.gamelist.growth.newuser.j r3 = r1.n;
        if (r3 == null) goto L8;
        r2.element = false;
        if (r3 == null) goto L9;
        r3.B3();
        return;
    L9:
        return;
    }

    private final void u0() {
        com.yy.hiyo.gamelist.growth.newuser.j r0 = this.n;
        if (r0 == null) goto L8;
        if (r0 == null) goto L6;
        com.yy.weight.extensions.k.E(r0);
    L6:
        this.n = null;
        Q();
        Message r1 = Message.obtain();
        r1.what = com.yy.framework.core.d.MSG_DISABLE_SHOW_NOTIFY_TOAST;
        r1.arg1 = 1;
        v.r().v(r1);
        return;
    }

    private final void v0(final long r2, final Function1<? super Boolean, Unit> r4) {
        if (this.o == null) goto L5;
        r4.invoke(Boolean.valueOf(y0(this, r2)));
        return;
    L5:
        u.q(new com.yy.hiyo.gamelist.growth.d(this, r4, r2));
    }

    private static final void w0(final NewUserPathExperiment r6, final Function1 r7, final long r8) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        Intrinsics.checkNotNullParameter(r7, "$callback");
        JSONObject r0 = com.yy.base.utils.json.a.f(com.yy.appbase.account.a.a().getString("key_new_user_ai_invite", "{}"));
        r6.o = Long.valueOf(r0.optLong("uid", 0));
        r6.p = Long.valueOf(r0.optLong("timestamp", 0));
        u.W(new com.yy.hiyo.gamelist.growth.f(r7, r8, r6));
    }

    private static final void x0(Function1 r1, long r2, NewUserPathExperiment r4) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        r1.invoke(Boolean.valueOf(y0(r4, r2)));
    }

    private static final boolean y0(NewUserPathExperiment r3, long r4) {
        Long r0 = r3.o;
        if (r0 != null) goto L6;
    L14:
        return false;
    L6:
        if (r0.longValue() != r4) goto L14;
        Long r5 = r3.p;
        if (r5 == null) goto L10;
        long r6 = r5.longValue();
    L12:
        if (r6 < System.currentTimeMillis()) goto L14;
        return true;
    L10:
        r6 = 0;
        goto L12
    }

    private final void z0(GameMessageModel r16, String r17, boolean r18, String r19, String r20, String r21, boolean r22) {
        com.yy.base.logger.m.l("NewUserPathExperiment", "onImInviteAcceptRes gameId=%s, isAccept=%b", new Object[]{r17, Boolean.valueOf(r18)});
        c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L5;
        com.yy.hiyo.game.service.i r3 = (com.yy.hiyo.game.service.i) r2.U(com.yy.hiyo.game.service.i.class);
    L6:
        if (r3 != null) goto L8;
        return;
    L8:
        com.yy.hiyo.game.base.bean.GameInfo r0 = r3.getGameInfoByGid(r17);
        if (r0 != null) goto L11;
        return;
    L11:
        if (r18 == false) goto L58;
        c0 r4 = ServiceManagerProxy.d();
        if (r4 == null) goto L15;
        g0 r5 = (g0) r4.U(g0.class);
    L16:
        if (r5 != null) goto L18;
        return;
    L18:
        long r7 = r16.getFromUserId();
        long r9 = r16.getShadowUid();
        com.yy.base.logger.m.l("NewUserPathExperiment", "onInviteAcceptRes otherUserInfoUid: " + r7 + ", otherShadowUid: " + r9, new Object[0]);
        UserInfoKS r6 = r5.u3(r7);
        Intrinsics.checkNotNullExpressionValue(r6, "userInfoService.getUserInfo(otherUserInfoUid)");
        r6.setValue("shadowUid", Long.valueOf(r9));
        UserInfoKS r8 = r5.u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r8, "userInfoService.getUserInfo(AccountUtil.getUid())");
        if (r9 == 0) goto L25;
        UserInfoKS r10 = r5.u3(r9);
        Intrinsics.checkNotNullExpressionValue(r10, "userInfoService.getUserInfo(otherShadowUid)");
        if (r10.ver <= 0) goto L23;
        r5.tr(r10, r6);
    L27:
        String r11 = "";
        if (p1.E(r6.nick) == false) goto L34;
        String r12 = r16.getFromUserName();
        if (r12 != null) goto L32;
        r12 = "";
    L32:
        r6.setValue("nick", r12);
    L34:
        if (p1.E(r6.avatar) == false) goto L41;
        String r13 = r16.getFromUserAvatar();
        if (r13 == null) goto L39;
        r11 = r13;
    L39:
        r6.setValue("avatar", r11);
    L41:
        if (r16.getInviteType() == 1) goto L43;
        return;
    L43:
        if (r0.getGameMode() != 7) goto L52;
        com.yy.hiyo.game.service.bean.d r14 = new com.yy.hiyo.game.service.bean.d(GameContextDef$JoinFrom.FROM_NOTIFY);
        if (r0.getExt() == null) goto L47;
        r14.addAllKV(r0.getExt());
    L47:
        r14.w(r21);
        r14.t(r6);
        c0 r15 = ServiceManagerProxy.d();
        if (r15 == null) goto L60;
        com.yy.hiyo.game.service.f r1 = (com.yy.hiyo.game.service.f) r15.U(com.yy.hiyo.game.service.f.class);
        if (r1 == null) goto L61;
        r1.R6(r0, r14, null);
        return;
    L61:
        return;
    L60:
        return;
    L52:
        com.yy.hiyo.game.service.bean.pkgame.a r23 = new com.yy.hiyo.game.service.bean.pkgame.a(GameContextDef$JoinFrom.FROM_NOTIFY);
        r23.setGameUrl(r19);
        r23.setGameInfo(r0);
        r23.setPlayerSessionId(r20);
        r23.updateUserInfo(r6.uid, r6);
        r23.updateUserInfo(r8.uid, r8);
        r23.addExtendValue("isGoldGame", Boolean.valueOf(r22));
        r23.addExtendValue("game_from", GameContextDef$GameFrom.GAME_ACCEPT_GAME.getId());
        c0 r24 = ServiceManagerProxy.d();
        if (r24 == null) goto L63;
        com.yy.hiyo.game.service.f r25 = (com.yy.hiyo.game.service.f) r24.U(com.yy.hiyo.game.service.f.class);
        if (r25 == null) goto L64;
        r25.Yx(r0, r23);
        return;
    L64:
        return;
    L63:
        return;
    L23:
        r5.EB(r9, new g(r9, r5, r6));
        goto L27
    L25:
        if (r6.ver > 0) goto L27;
        r5.EB(r7, null);
        goto L27
    L15:
        r5 = null;
        goto L16
    L58:
        return;
    L5:
        r3 = null;
        goto L6
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void E(@NotNull Message r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.MSG);
        int r0 = r7.what;
        if (r0 != com.yy.appbase.growth.l.b0) goto L8;
        Bundle r8 = r7.getData();
        if (r8 != null) goto L7;
        return;
    L7:
        C0(r8.getLong("ai_uid"), r8.getBoolean("wait_response"));
        return;
    L8:
        final n r3 = null;
        final com.yy.appbase.im.a r4 = null;
        GameMessageModel r5 = null;
        if (r0 != com.yy.appbase.growth.l.c0) goto L19;
        Bundle r1 = r7.getData();
        if (r1 != null) goto L14;
        com.yy.base.logger.m.w("NewUserPathExperiment", "NEW_USER_CHECK_AI_OBSERVE ignore, bundle is null", new Object[0]);
        return;
    L14:
        final long r2 = r1.getLong("target_uid");
        Object r9 = r7.obj;
        if ((r9 instanceof com.yy.appbase.im.a) == false) goto L17;
        r4 = (com.yy.appbase.im.a) r9;
    L17:
        v0(r2, new NewUserPathExperiment$onMessage$1(this, r2, r4));
        return;
    L19:
        if (r0 != com.yy.appbase.growth.l.d0) goto L26;
        Bundle r10 = r7.getData();
        if (r10 != null) goto L24;
        com.yy.base.logger.m.w("NewUserPathExperiment", "NEW_USER_SHADOW_AI_RETURN_IM ignore, bundle is null", new Object[0]);
        return;
    L24:
        r0(r10.getLong("shadow_uid"), r10.getLong("ai_uid"));
        return;
    L26:
        if (r0 != com.yy.appbase.growth.l.e0) goto L35;
        Object r11 = r7.obj;
        if ((r11 instanceof GameMessageModel) == false) goto L30;
        r5 = (GameMessageModel) r11;
    L30:
        if (r5 != null) goto L33;
        com.yy.base.logger.m.w("NewUserPathExperiment", "NEW_USER_SHADOW_AI_GAME_INVITE ignore, gameMessageModel is null", new Object[0]);
        return;
    L33:
        Y(r5);
        return;
    L35:
        if (r0 != com.yy.appbase.growth.l.f0) goto L49;
        Bundle r6 = r7.getData();
        if (r6 != null) goto L40;
        com.yy.base.logger.m.w("NewUserPathExperiment", "NEW_USER_SHADOW_AI_GAME_DOWNLOAD ignore, bundle is null", new Object[0]);
        return;
    L40:
        final String r12 = r6.getString("game_id");
        Object r13 = r7.obj;
        if ((r13 instanceof n) == false) goto L43;
        r3 = (n) r13;
    L43:
        n0(r12, new NewUserPathExperiment$onMessage$2(r3, r12));
        return;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    @Nullable
    public Object F(@NotNull Message r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        return null;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void G(@NotNull y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
        if (r2.a != a0.x) goto L6;
        o0();
        return;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void I() {
        u = null;
        Q();
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void J(@Nullable String r1, @Nullable String r2, @Nullable PageType r3, @Nullable PageType r4) {
        super.J(r1, r2, r3, r4);
        if (com.yy.appbase.constant.b.c(r2) == true) goto L5;
    L9:
        com.yy.hiyo.gamelist.growth.newuser.j r5 = this.n;
        if (r5 == null) goto L15;
        com.yy.weight.extensions.k.E(r5);
        return;
    L15:
        return;
    L5:
        if (r4 != PageType.PLAY) goto L9;
        com.yy.hiyo.gamelist.growth.newuser.j r6 = this.n;
        if (r6 == null) goto L13;
        com.yy.weight.extensions.k.Y(r6);
        return;
    }
}
