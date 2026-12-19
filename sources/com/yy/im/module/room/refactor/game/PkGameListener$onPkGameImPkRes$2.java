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
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
final class PkGameListener$onPkGameImPkRes$2 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ GameInfo $gameInfo;
    final /* synthetic */ IMGameResBean $imGameResBean;
    final /* synthetic */ boolean $isFromDiscoveryPage;
    final /* synthetic */ String $mSendInvitePkId;
    final /* synthetic */ Map<String, Object> $payload;
    final /* synthetic */ PkGameListener this$0;

    PkGameListener$onPkGameImPkRes$2(PkGameListener r1, GameInfo r2, String r3, Map<String, ? extends Object> r4, IMGameResBean r5, boolean r6) {
        this.this$0 = r1;
        this.$gameInfo = r2;
        this.$mSendInvitePkId = r3;
        this.$payload = r4;
        this.$imGameResBean = r5;
        this.$isFromDiscoveryPage = r6;
        super(1);
    }

    public static /* synthetic */ void a(GameMessageModel r0, boolean r1) {
        invoke$lambda$1(r0, r1);
    }

    private static final void invoke$lambda$1(GameMessageModel r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "$model");
        com.yy.hiyo.im.base.m r3 = com.yy.hiyo.im.n.a.B(r1, r2);
        if (r3 == null) goto L12;
        c0 r4 = ServiceManagerProxy.d();
        if (r4 == null) goto L13;
        r r5 = (r) r4.U(r.class);
        if (r5 == null) goto L14;
        com.yy.hiyo.im.l r6 = r5.wx();
        if (r6 == null) goto L15;
        r6.a(r3, null);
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
        PkGameListener.l(this.this$0).Vc(this.$gameInfo, this.$mSendInvitePkId, null, r14, this.$payload);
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
        final boolean r19 = this.$isFromDiscoveryPage;
        u.q(new q(r2, r19));
        com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent(ThirdTrackEvent.d));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042069").p("function_id", "start_game_invite_click").p("gid", this.$gameInfo.gid).p("invite_source", "1").p("invite_type", "1"));
        return;
    L15:
        r18 = null;
        goto L16
    }
}
