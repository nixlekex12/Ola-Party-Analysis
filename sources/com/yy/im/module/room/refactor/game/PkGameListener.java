package com.yy.im.module.room.refactor.game;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.im.GameMessageModel;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.callback.a0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.game.base.BaseGameReqBean;
import com.yy.hiyo.game.base.GameNotificationDef;
import com.yy.hiyo.game.base.IMGamePkAcceptNotifyBean;
import com.yy.hiyo.game.base.IMGamePkCancelNotifyBean;
import com.yy.hiyo.game.base.IMGamePkNotifyBean;
import com.yy.hiyo.game.base.IMGameReqBean;
import com.yy.hiyo.game.base.IMGameResBean;
import com.yy.hiyo.game.base.IMPKAcceptResBean;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.bean.GameContextDef$GameFrom;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.game.service.w;
import com.yy.hiyo.im.r;
import com.yy.im.chatim.IMContext;
import common.ERet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class PkGameListener implements com.yy.hiyo.game.service.callback.j {

    @NotNull
    public static final a f = null;

    @NotNull
    private final IMContext a;
    private final long b;

    @NotNull
    private final com.yy.im.module.room.refactor.callback.a c;
    private boolean d;

    @NotNull
    private final PkGameListener e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<Integer> {
        final /* synthetic */ Function1<Integer, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super Integer, Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Integer r1, Object[] r2) {
            a(r1.intValue(), r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            this.a.invoke(-1);
        }

        public void a(int r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            this.a.invoke(Integer.valueOf(r2));
        }
    }

    public static final class c implements a0 {
        final /* synthetic */ List<Long> a;
        final /* synthetic */ PkGameListener b;
        final /* synthetic */ IMGamePkAcceptNotifyBean c;
        final /* synthetic */ GameInfo d;

        c(List<Long> r1, PkGameListener r2, IMGamePkAcceptNotifyBean r3, GameInfo r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, @NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
            Intrinsics.checkNotNullParameter(r3, "response");
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r3, @Nullable List<UserInfoKS> r4) {
            if (r4 != null) goto L4;
        L8:
            PkGameListener.p(this.b);
            return;
        L4:
            if (r4.size() != this.a.size()) goto L8;
            PkGameListener.o(this.b, r4, this.c, this.d);
        }

        @Override // com.yy.appbase.service.callback.a0
        public int id() {
            return 0;
        }
    }

    public static final class d implements a0 {
        final /* synthetic */ List<Long> a;
        final /* synthetic */ PkGameListener b;
        final /* synthetic */ GameInfo c;
        final /* synthetic */ IMPKAcceptResBean d;

        d(List<Long> r1, PkGameListener r2, GameInfo r3, IMPKAcceptResBean r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, @NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
            Intrinsics.checkNotNullParameter(r3, "response");
            PkGameListener.p(this.b);
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r17, @Nullable List<UserInfoKS> r18) {
            if (r18 != null) goto L5;
        L58:
            PkGameListener.p(this.b);
            return;
        L5:
            if (r18.size() != this.a.size()) goto L58;
            Iterator<UserInfoKS> r3 = r18.iterator();
            UserInfoKS r5 = null;
            UserInfoKS r6 = null;
        L9:
            if (r3.hasNext() == false) goto L18;
            UserInfoKS r7 = r3.next();
            if (r7 == null) goto L9;
            if (r7.uid == com.yy.appbase.account.b.n()) goto L14;
            if (r7.uid != PkGameListener.m(this.b)) goto L9;
            r6 = r7;
            goto L9
        L14:
            r5 = r7;
            goto L9
        L18:
            if (r5 == null) goto L56;
            if (r6 == null) goto L56;
            PkGameListener.l(this.b).rd(true);
            PkGameListener.l(this.b).Za(this.c, this.d.getPkId());
            if (this.c.getGameMode() != 7) goto L38;
            com.yy.hiyo.game.service.bean.d r4 = new com.yy.hiyo.game.service.bean.d(GameContextDef$JoinFrom.FROM_IM);
            if (this.c.getExt() == null) goto L26;
            r4.addAllKV(this.c.getExt());
        L26:
            r4.t(r6);
            r4.w(this.d.getPkId());
            r4.addExtendValue("first_ent_type", 15);
            r4.addExtendValue("second_ent_type", 2);
            c0 r8 = ServiceManagerProxy.d();
            if (r8 == null) goto L31;
            com.yy.hiyo.game.service.f r2 = (com.yy.hiyo.game.service.f) r8.U(com.yy.hiyo.game.service.f.class);
            if (r2 == null) goto L31;
            r2.R6(this.c, r4, null);
        L31:
            com.yy.base.logger.m.l("PkGameListener", "onWindowDetach解绑游戏监听", new Object[0]);
            c0 r9 = ServiceManagerProxy.d();
            if (r9 == null) goto L54;
            com.yy.hiyo.game.service.j r1 = (com.yy.hiyo.game.service.j) r9.U(com.yy.hiyo.game.service.j.class);
            if (r1 == null) goto L54;
            w r10 = r1.yn();
            if (r10 == null) goto L54;
        L53:
            r10.EL(PkGameListener.n(this.b));
        L54:
            PkGameListener.l(this.b).Aa();
            return;
        L38:
            com.yy.hiyo.game.service.bean.pkgame.a r11 = new com.yy.hiyo.game.service.bean.pkgame.a(GameContextDef$JoinFrom.FROM_IM);
            r11.setGameUrl(this.d.getResource().getUrl());
            r11.setGameInfo(this.c);
            r11.setPlayerSessionId(this.d.getResource().getRoomid());
            r11.updateUserInfo(r5.uid, r5);
            r11.updateUserInfo(r6.uid, r6);
            r11.addExtendValue("isGoldGame", Boolean.valueOf(this.d.isGoldGame()));
            r11.addExtendValue("first_ent_type", 15);
            r11.addExtendValue("second_ent_type", 2);
            r11.addExtendValue("coin_grade", ((com.yy.hiyo.coins.base.g) ServiceManagerProxy.getService(com.yy.hiyo.coins.base.g.class)).EF(this.d.getCoinGradeType()));
            r11.addExtendValue("game_from", GameContextDef$GameFrom.GAME_ACCEPT_GAME.getId());
            c0 r12 = ServiceManagerProxy.d();
            if (r12 == null) goto L45;
            com.yy.hiyo.game.service.f r13 = (com.yy.hiyo.game.service.f) r12.U(com.yy.hiyo.game.service.f.class);
            if (r13 == null) goto L45;
            if (r13.Yx(this.c, r11) != 0) goto L45;
            boolean r14 = true;
        L46:
            if (r14 == false) goto L54;
            com.yy.base.logger.m.l("PkGameListener", "onWindowDetach解绑游戏监听", new Object[0]);
            c0 r15 = ServiceManagerProxy.d();
            if (r15 == null) goto L54;
            com.yy.hiyo.game.service.j r16 = (com.yy.hiyo.game.service.j) r15.U(com.yy.hiyo.game.service.j.class);
            if (r16 == null) goto L54;
            r10 = r16.yn();
            if (r10 == null) goto L54;
        L45:
            r14 = false;
        L56:
            PkGameListener.p(this.b);
        }

        @Override // com.yy.appbase.service.callback.a0
        public int id() {
            return 0;
        }
    }

    static {
        f = new a(null);
    }

    public PkGameListener(@NotNull IMContext r2, long r3, @NotNull com.yy.im.module.room.refactor.callback.a r5) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r5, "callback");
        this.a = r2;
        this.b = r3;
        this.c = r5;
        this.e = this;
    }

    public static /* synthetic */ void i(PkGameListener r0) {
        v(r0);
    }

    public static /* synthetic */ void j(PkGameListener r0) {
        r(r0);
    }

    public static /* synthetic */ void k(GameMessageModel r0) {
        s(r0);
    }

    public static final /* synthetic */ com.yy.im.module.room.refactor.callback.a l(PkGameListener r0) {
        return r0.c;
    }

    public static final /* synthetic */ long m(PkGameListener r2) {
        return r2.b;
    }

    public static final /* synthetic */ PkGameListener n(PkGameListener r0) {
        return r0.e;
    }

    public static final /* synthetic */ void o(PkGameListener r0, List r1, IMGamePkAcceptNotifyBean r2, GameInfo r3) {
        r0.t(r1, r2, r3);
    }

    public static final /* synthetic */ void p(PkGameListener r0) {
        r0.u();
    }

    private final void q(long r3, String r5, Function1<? super Integer, Unit> r6) {
        ((com.yy.hiyo.game.service.q) ServiceManagerProxy.getService(com.yy.hiyo.game.service.q.class)).zi(r3, r5, new b(r6));
    }

    private static final void r(PkGameListener r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        ToastUtils.q(r2.a.getContext(), x0.k(R.string.im_invitation_canceled_tips), 20);
    }

    private static final void s(GameMessageModel r2) {
        Intrinsics.checkNotNullParameter(r2, "$model");
        com.yy.hiyo.im.base.m r3 = com.yy.hiyo.im.n.a.A(r2);
        if (r3 == null) goto L12;
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L13;
        r r1 = (r) r0.U(r.class);
        if (r1 == null) goto L14;
        com.yy.hiyo.im.l r4 = r1.wx();
        if (r4 == null) goto L15;
        r4.a(r3, null);
        return;
    L15:
        return;
    L14:
        return;
    L13:
        return;
    }

    private final void t(List<UserInfoKS> r19, IMGamePkAcceptNotifyBean r20, GameInfo r21) {
        Iterator<UserInfoKS> r4 = r19.iterator();
        UserInfoKS r6 = null;
        UserInfoKS r7 = null;
    L4:
        if (r4.hasNext() == false) goto L13;
        UserInfoKS r8 = r4.next();
        if (r8 == null) goto L4;
        if (r8.uid == com.yy.appbase.account.b.n()) goto L9;
        if (r8.uid != this.b) goto L4;
        r7 = r8;
        goto L4
    L9:
        r6 = r8;
        goto L4
    L13:
        if (r6 == null) goto L153;
        if (r7 == null) goto L156;
        c0 r5 = ServiceManagerProxy.d();
        if (r5 == null) goto L23;
        com.yy.hiyo.game.service.j r9 = (com.yy.hiyo.game.service.j) r5.U(com.yy.hiyo.game.service.j.class);
        if (r9 == null) goto L23;
        if (r9.Ei(r20.getPkId()) != true) goto L23;
        boolean r10 = true;
    L24:
        if (r10 == false) goto L130;
        this.c.rd(true);
        if (com.yy.base.logger.m.o() == false) goto L28;
    L30:
        this.c.Za(r21, r20.getPkId());
        int r14 = 4;
        if (r21.getGameMode() != 7) goto L80;
        com.yy.hiyo.game.service.bean.d r11 = new com.yy.hiyo.game.service.bean.d(GameContextDef$JoinFrom.FROM_IM);
        if (r21.getExt() == null) goto L35;
        r11.addAllKV(r21.getExt());
    L35:
        com.yy.im.chatim.data.a r12 = this.a.Q();
        if (r12 == null) goto L38;
        Integer r13 = Integer.valueOf(r12.o());
    L39:
        if (r13 != null) goto L42;
    L44:
        if (r13 != null) goto L47;
    L49:
        if (r13 != null) goto L52;
    L54:
        boolean r15 = false;
    L55:
        if (r15 == false) goto L57;
        r14 = 2;
    L68:
        r11.addExtendValue("first_ent_type", 15);
        r11.addExtendValue("second_ent_type", 1);
        r11.addExtendValue("third_ent_type", Integer.valueOf(r14));
        r11.w(r20.getPkId());
        r11.t(r7);
        r11.addExtendValue("game_from", GameContextDef$GameFrom.GAME_INVITE_JOIN.getId());
        r11.addExtendValue("game_from", GameContextDef$GameFrom.GAME_BE_INVITE_JOIN.getId());
        c0 r16 = ServiceManagerProxy.d();
        if (r16 == null) goto L73;
        com.yy.hiyo.game.service.f r2 = (com.yy.hiyo.game.service.f) r16.U(com.yy.hiyo.game.service.f.class);
        if (r2 == null) goto L73;
        r2.R6(r21, r11, null);
    L73:
        com.yy.base.logger.m.l("PkGameListener", "onWindowDetach解绑游戏监听", new Object[0]);
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L135;
        com.yy.hiyo.game.service.j r3 = (com.yy.hiyo.game.service.j) r1.U(com.yy.hiyo.game.service.j.class);
        if (r3 == null) goto L135;
        w r17 = r3.yn();
        if (r17 == null) goto L135;
    L128:
        r17.EL(this.e);
    L135:
        if (this.d == false) goto L137;
        this.d = false;
    L137:
        c0 r18 = ServiceManagerProxy.d();
        if (r18 == null) goto L154;
        com.yy.hiyo.game.service.j r22 = (com.yy.hiyo.game.service.j) r18.U(com.yy.hiyo.game.service.j.class);
        if (r22 == null) goto L155;
        r22.KD(r20.getPkId());
        return;
    L155:
        return;
    L154:
        return;
    L57:
        if (r13 != null) goto L60;
    L62:
        if (r13 != null) goto L65;
    L67:
        r14 = 0;
        goto L68
    L65:
        if (r13.intValue() != 19) goto L67;
    L60:
        if (r13.intValue() != 7) goto L62;
        r14 = 3;
        goto L68
    L52:
        if (r13.intValue() != 21) goto L54;
    L48:
        r15 = true;
        goto L55
    L47:
        if (r13.intValue() != 3) goto L49;
    L42:
        if (r13.intValue() != 4) goto L44;
        r14 = 1;
        goto L68
    L38:
        r13 = null;
        goto L39
    L80:
        com.yy.hiyo.game.service.bean.pkgame.a r23 = new com.yy.hiyo.game.service.bean.pkgame.a(GameContextDef$JoinFrom.FROM_IM);
        r23.setGameUrl(r20.getResource().getUrl());
        r23.setGameInfo(r21);
        r23.setPlayerSessionId(r20.getResource().getRoomid());
        r23.updateUserInfo(r6.uid, r6);
        r23.updateUserInfo(r7.uid, r7);
        r23.addExtendValue("isGoldGame", Boolean.valueOf(r20.isGoldGame()));
        com.yy.im.chatim.data.a r24 = this.a.Q();
        if (r24 == null) goto L83;
        Integer r110 = Integer.valueOf(r24.o());
    L84:
        if (r110 != null) goto L87;
    L89:
        if (r110 != null) goto L92;
    L94:
        if (r110 != null) goto L97;
    L99:
        boolean r25 = false;
    L100:
        if (r25 == false) goto L102;
        r14 = 2;
    L113:
        r23.addExtendValue("first_ent_type", 15);
        r23.addExtendValue("second_ent_type", 1);
        r23.addExtendValue("third_ent_type", Integer.valueOf(r14));
        r23.addExtendValue("coin_grade", ((com.yy.hiyo.coins.base.g) ServiceManagerProxy.getService(com.yy.hiyo.coins.base.g.class)).EF(r20.getCoinGradeType()));
        r23.addExtendValue("game_from", GameContextDef$GameFrom.GAME_BE_INVITE_JOIN.getId());
        c0 r26 = ServiceManagerProxy.d();
        if (r26 == null) goto L120;
        com.yy.hiyo.game.service.f r27 = (com.yy.hiyo.game.service.f) r26.U(com.yy.hiyo.game.service.f.class);
        if (r27 == null) goto L120;
        if (r27.Yx(r21, r23) != 0) goto L120;
        boolean r28 = true;
    L121:
        if (r28 == false) goto L135;
        com.yy.base.logger.m.l("PkGameListener", "onWindowDetach解绑游戏监听", new Object[0]);
        c0 r29 = ServiceManagerProxy.d();
        if (r29 == null) goto L135;
        com.yy.hiyo.game.service.j r30 = (com.yy.hiyo.game.service.j) r29.U(com.yy.hiyo.game.service.j.class);
        if (r30 == null) goto L135;
        r17 = r30.yn();
        if (r17 == null) goto L135;
    L120:
        r28 = false;
        goto L121
    L102:
        if (r110 != null) goto L105;
    L107:
        if (r110 != null) goto L110;
    L112:
        r14 = 0;
        goto L113
    L110:
        if (r110.intValue() != 19) goto L112;
    L105:
        if (r110.intValue() != 7) goto L107;
        r14 = 3;
        goto L113
    L97:
        if (r110.intValue() != 21) goto L99;
    L93:
        r25 = true;
        goto L100
    L92:
        if (r110.intValue() != 3) goto L94;
    L87:
        if (r110.intValue() != 4) goto L89;
        r14 = 1;
        goto L113
    L83:
        r110 = null;
        goto L84
    L28:
        if (com.yy.base.logger.m.o() == true) goto L30;
        com.yy.base.logger.m.o();
        goto L30
    L130:
        if (com.yy.base.logger.m.o() == true) goto L135;
        if (com.yy.base.logger.m.o() == true) goto L135;
        com.yy.base.logger.m.o();
    L23:
        r10 = false;
        goto L24
    L156:
        return;
    }

    private final void u() {
        if (this.a.isDestroy() == false) goto L5;
        return;
    L5:
        u.W(new o(this));
    }

    private static final void v(PkGameListener r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        ToastUtils.q(r2.a.getContext(), x0.k(R.string.game_invalid), 20);
    }

    @Override // com.yy.hiyo.game.service.callback.j
    public void a(@Nullable IMGamePkCancelNotifyBean r1) {
    }

    @Override // com.yy.hiyo.game.service.callback.j
    public void b(@Nullable IMPKAcceptResBean r7) {
        Object[] r0 = new Object[1];
        if (r7 == null) goto L5;
        String r1 = r7.getPkId();
    L6:
        r0[0] = r1;
        com.yy.base.logger.m.l("PkGameListener", "mPkGameListener onPkAcceptRes %s", r0);
        if (this.a.isDestroy() == false) goto L9;
        return;
    L9:
        Integer r2 = this.a.j0();
        if (r2 != null) goto L13;
    L14:
        com.yy.base.logger.m.l("PkGameListener", "当前窗口不是IM界面，不处理onPkAcceptRes", new Object[0]);
        return;
    L13:
        if (r2.intValue() != 100) goto L14;
        if (r7 != null) goto L18;
        return;
    L18:
        c0 r3 = ServiceManagerProxy.d();
        if (r3 == null) goto L34;
        com.yy.hiyo.game.service.i r4 = (com.yy.hiyo.game.service.i) r3.U(com.yy.hiyo.game.service.i.class);
        if (r4 == null) goto L35;
        GameInfo r5 = r4.getGameInfoByGid(r7.getGameId());
        if (r5 != null) goto L26;
        return;
    L26:
        if (r7.getCode() != ERet.kRetErrImPkInviteOutOfDate.getValue()) goto L29;
        this.c.Za(r5, r7.getPkId());
        u.W(new m(this));
        return;
    L29:
        final GameMessageModel r6 = new GameMessageModel();
        if (r7.isAccept() == false) goto L32;
        ArrayList r8 = new ArrayList(2);
        r8.add(Long.valueOf(this.b));
        r8.add(Long.valueOf(com.yy.appbase.account.b.n()));
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(r8, new d(r8, this, r5, r7));
        return;
    L32:
        r6.setPkId(r7.getPkId());
        r6.setType(2);
        r6.setToUserId(this.b);
        r6.setGameId(r7.getGameId());
        r6.setGameName(r5.getGname());
        Integer r9 = Integer.valueOf(r5.getModulerVer());
        Intrinsics.checkNotNullExpressionValue(r9, "valueOf(gameInfo.modulerVer)");
        r6.setGameVersion(r9.intValue());
        u.q(new n(r6));
        return;
    L35:
        return;
    L34:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.game.service.callback.j
    public void c(@Nullable IMGamePkAcceptNotifyBean r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (p1.E(r6.getGameId()) == false) goto L6;
        return;
    L6:
        if (this.a.isDestroy() == true) goto L37;
        com.yy.base.logger.m.l("PkGameListener", "mPkGameListener onPKGameAcceptNotify %s", new Object[]{r6.getPkId()});
        if (this.d == true) goto L17;
        Integer r1 = this.a.j0();
        if (r1 != null) goto L14;
    L15:
        com.yy.base.logger.m.l("PkGameListener", "当前窗口不是IM界面，不处理onPKGameAcceptNotify", new Object[0]);
        return;
    L14:
        if (r1.intValue() != 100) goto L15;
    L17:
        c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L33;
        com.yy.hiyo.game.service.i r3 = (com.yy.hiyo.game.service.i) r2.U(com.yy.hiyo.game.service.i.class);
        if (r3 == null) goto L34;
        GameInfo r4 = r3.getGameInfoByGid(r6.getGameId());
        if (r4 != null) goto L25;
        return;
    L25:
        if (r6.isAccept() == false) goto L28;
        ArrayList r0 = new ArrayList(2);
        r0.add(Long.valueOf(this.b));
        r0.add(Long.valueOf(com.yy.appbase.account.b.n()));
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(r0, new c(r0, this, r6, r4));
        return;
    L28:
        if (r6.getRefuseType() != 1) goto L36;
        ToastUtils.q(this.a.getContext(), x0.k(R.string.tips_game_friend_not_support), 1);
        return;
    L36:
        return;
    L34:
        return;
    L33:
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.j
    public void d(@NotNull IMGamePkNotifyBean r2) {
        Intrinsics.checkNotNullParameter(r2, "imGameResBean");
    }

    @Override // com.yy.hiyo.game.service.callback.j
    public void e(@Nullable IMGameResBean r12, boolean r13, @NotNull Map<String, ? extends Object> r14) {
        Intrinsics.checkNotNullParameter(r14, "payload");
        Object[] r1 = new Object[1];
        if (r12 == null) goto L5;
        String r2 = r12.getPkId();
    L6:
        r1[0] = r2;
        com.yy.base.logger.m.l("PkGameListener", "mPkGameListener onPkGameImPkRes %s", r1);
        if (r12 != null) goto L9;
        return;
    L9:
        String r7 = r12.getPkId();
        String r3 = r12.getGameId();
        this.c.dd(r12.getPkId(), r12.getGameId());
        c0 r4 = ServiceManagerProxy.d();
        if (r4 == null) goto L29;
        com.yy.hiyo.game.service.i r5 = (com.yy.hiyo.game.service.i) r4.U(com.yy.hiyo.game.service.i.class);
        if (r5 == null) goto L30;
        GameInfo r6 = r5.getGameInfoByGid(r12.getGameId());
        if (r6 != null) goto L16;
        return;
    L16:
        if (r12.getCode() != 1011) goto L20;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.tips_game_full), 1);
        z.i().l(y.a(GameNotificationDef.GAME_FULL));
        return;
    L20:
        if (r12.getCode() != 1010) goto L24;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.game_maintening), 1);
        z.i().l(y.a(GameNotificationDef.GAME_MAINTAINING));
        return;
    L24:
        if (r12.getCode() != 1001) goto L27;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.nogame_matchfail_tip), 1);
        z.i().l(y.a(GameNotificationDef.GAME_MATCH_NOT_HAVE));
        return;
    L27:
        long r8 = com.yy.appbase.account.b.n();
        Intrinsics.checkNotNullExpressionValue(r3, "gameId");
        q(r8, r3, new PkGameListener$onPkGameImPkRes$2(this, r6, r7, r14, r12, r13));
        return;
    L30:
        return;
    L29:
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.hiyo.game.service.callback.j
    public void f() {
        com.yy.base.logger.m.l("PkGameListener", "onPkCancelRes", new Object[0]);
        if (this.a.isDestroy() == false) goto L5;
        return;
    L5:
        this.a.p().hg();
    }

    @Override // com.yy.hiyo.game.service.callback.j
    public void g(@Nullable BaseGameReqBean r4) {
        com.yy.base.logger.m.l("PkGameListener", "onPkFail", new Object[0]);
        if ((r4 instanceof IMGameReqBean) == true) goto L5;
        return;
    L5:
        if (this.a.isDestroy() == true) goto L9;
        this.a.y().Cf(((IMGameReqBean) r4).getGameId());
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.j
    public void h(@Nullable IMGameResBean r10) {
        Object[] r1 = new Object[1];
        if (r10 == null) goto L5;
        String r2 = r10.getPkId();
    L6:
        r1[0] = r2;
        com.yy.base.logger.m.l("PkGameListener", "mPkGameListener onPkGameImPkRes %s", r1);
        if (r10 != null) goto L9;
        return;
    L9:
        String r3 = r10.getPkId();
        String r4 = r10.getGameId();
        this.c.dd(r10.getPkId(), r10.getGameId());
        c0 r5 = ServiceManagerProxy.d();
        if (r5 == null) goto L29;
        com.yy.hiyo.game.service.i r6 = (com.yy.hiyo.game.service.i) r5.U(com.yy.hiyo.game.service.i.class);
        if (r6 == null) goto L30;
        GameInfo r7 = r6.getGameInfoByGid(r10.getGameId());
        if (r7 != null) goto L16;
        return;
    L16:
        if (r10.getCode() != 1011) goto L20;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.tips_game_full), 1);
        z.i().l(y.a(GameNotificationDef.GAME_FULL));
        return;
    L20:
        if (r10.getCode() != 1010) goto L24;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.game_maintening), 1);
        z.i().l(y.a(GameNotificationDef.GAME_MAINTAINING));
        return;
    L24:
        if (r10.getCode() != 1001) goto L27;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.nogame_matchfail_tip), 1);
        z.i().l(y.a(GameNotificationDef.GAME_MATCH_NOT_HAVE));
        return;
    L27:
        long r8 = com.yy.appbase.account.b.n();
        Intrinsics.checkNotNullExpressionValue(r4, "gameId");
        q(r8, r4, new PkGameListener$onPkGameImPkRes$1(this, r7, r3, r10));
        return;
    L30:
        return;
    L29:
        return;
    L5:
        r2 = null;
        goto L6
    }
}
