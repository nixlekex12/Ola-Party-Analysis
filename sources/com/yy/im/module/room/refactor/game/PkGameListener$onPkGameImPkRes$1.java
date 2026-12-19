package com.yy.im.module.room.refactor.game;

import android.text.TextUtils;
import com.yy.appbase.im.GameMessageModel;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.g0;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.game.base.IMGameResBean;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.im.r;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
final class PkGameListener$onPkGameImPkRes$1 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ GameInfo $gameInfo;
    final /* synthetic */ IMGameResBean $imGameResBean;
    final /* synthetic */ String $mSendInvitePkId;
    final /* synthetic */ PkGameListener this$0;

    PkGameListener$onPkGameImPkRes$1(PkGameListener r1, GameInfo r2, String r3, IMGameResBean r4) {
        this.this$0 = r1;
        this.$gameInfo = r2;
        this.$mSendInvitePkId = r3;
        this.$imGameResBean = r4;
        super(1);
    }

    public static /* synthetic */ void a(GameMessageModel r0) {
        invoke$lambda$1(r0);
    }

    private static final void invoke$lambda$1(GameMessageModel r2) {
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

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer r1) {
        invoke(r1.intValue());
        return Unit.a;
    }

    public final void invoke(int r14) {
        PkGameListener.l(this.this$0).V3();
        PkGameListener.l(this.this$0).y3();
        PkGameListener.l(this.this$0).Vc(this.$gameInfo, this.$mSendInvitePkId, null, r14, j0.h());
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        com.yy.hiyo.game.service.j r1 = (com.yy.hiyo.game.service.j) r0.U(com.yy.hiyo.game.service.j.class);
        if (r1 == null) goto L7;
        r1.ZF(this.$gameInfo, com.yy.appbase.account.b.n(), PkGameListener.m(this.this$0), this.$mSendInvitePkId, 1, System.currentTimeMillis(), 0, this.$imGameResBean.isGoldGame());
    L7:
        com.yy.base.logger.m.l("PkGameListener", "开始发送邀请", new Object[0]);
        final GameMessageModel r2 = new GameMessageModel();
        r2.setPkId(this.$mSendInvitePkId);
        r2.setType(0);
        r2.setToUserId(this.$imGameResBean.getTargetUid());
        r2.setGameId(this.$imGameResBean.getGameId());
        r2.setGameName(this.$gameInfo.getGname());
        r2.setCoinGradeType(this.$imGameResBean.getCoinGradeType());
        r2.setImGameInviteSource(PkGameListener.l(this.this$0).Bd());
        r2.setPrecipitationSource(PkGameListener.l(this.this$0).P4());
        r2.setWinCount(r14);
        if (TextUtils.isEmpty(this.$gameInfo.getModulerVer()) == true) goto L10;
        Integer r15 = Integer.valueOf(this.$gameInfo.getModulerVer());
        Intrinsics.checkNotNullExpressionValue(r15, "valueOf(gameInfo.modulerVer)");
        r2.setGameVersion(r15.intValue());
    L10:
        r2.setInviteType(1);
        c0 r16 = ServiceManagerProxy.d();
        if (r16 == null) goto L15;
        g0 r17 = (g0) r16.U(g0.class);
        if (r17 == null) goto L15;
        UserInfoKS r18 = r17.u3(com.yy.appbase.account.b.n());
    L16:
        if (r18 == null) goto L18;
        r2.setFromUserName(r18.nick);
        r2.setFromUserAvatar(r18.avatar);
        r2.setFromUserSex(r18.sex);
    L18:
        u.q(new p(r2));
        com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent(ThirdTrackEvent.d));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042069").p("function_id", "start_game_invite_click").p("gid", this.$gameInfo.gid).p("invite_source", "1").p("invite_type", "1"));
        return;
    L15:
        r18 = null;
        goto L16
    }
}
