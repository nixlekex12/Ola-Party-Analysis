package com.yy.hiyo.gamelist.gamegrowth;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.hiyo.game.base.BaseGameReqBean;
import com.yy.hiyo.game.base.IMGamePkAcceptNotifyBean;
import com.yy.hiyo.game.base.IMGamePkCancelNotifyBean;
import com.yy.hiyo.game.base.IMGamePkNotifyBean;
import com.yy.hiyo.game.base.IMGameResBean;
import com.yy.hiyo.game.base.IMPKAcceptResBean;
import com.yy.hiyo.game.service.callback.i;
import com.yy.hiyo.game.service.callback.j;
import com.yy.hiyo.proto.p0;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.game.api.growthtask.GetActBannerReq;
import net.ihago.game.api.growthtask.ReportInviteFriendTaskReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class GameGrowthServiceImp implements com.yy.hiyo.gamelist.base.service.gamegrowth.b {

    @Nullable
    private volatile Long a;

    @Nullable
    private volatile String b;

    public static final class a implements j {
        final /* synthetic */ GameGrowthServiceImp a;

        a(GameGrowthServiceImp r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public /* synthetic */ void a(IMGamePkCancelNotifyBean r1) {
            i.b(this, r1);
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public /* synthetic */ void b(IMPKAcceptResBean r1) {
            i.d(this, r1);
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public void c(@Nullable IMGamePkAcceptNotifyBean r5) {
            boolean r0 = true;
            if (r5 != null) goto L5;
        L7:
            r0 = false;
        L8:
            if (r0 == false) goto L10;
            GameGrowthServiceImp.d(this.a, r5.getGameId());
            GameGrowthServiceImp.e(this.a, Long.valueOf(r5.getAcceptUid()));
        L10:
            m.l("GameGrowthServiceImp", "onPKGameAcceptNotify " + GameGrowthServiceImp.c(this.a) + ' ' + GameGrowthServiceImp.b(this.a), new Object[0]);
            return;
        L5:
            if (r5.isAccept() != true) goto L7;
            goto L7
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public /* synthetic */ void d(IMGamePkNotifyBean r1) {
            i.c(this, r1);
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public /* synthetic */ void e(IMGameResBean r1, boolean r2, Map r3) {
            i.h(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public /* synthetic */ void f() {
            i.e(this);
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public /* synthetic */ void g(BaseGameReqBean r1) {
            i.f(this, r1);
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public /* synthetic */ void h(IMGameResBean r1) {
            i.g(this, r1);
        }
    }

    public GameGrowthServiceImp() {
        ((com.yy.hiyo.game.service.j) ServiceManagerProxy.getService(com.yy.hiyo.game.service.j.class)).yn().XA(new a(this));
    }

    public static final /* synthetic */ String b(GameGrowthServiceImp r0) {
        return r0.b;
    }

    public static final /* synthetic */ Long c(GameGrowthServiceImp r0) {
        return r0.a;
    }

    public static final /* synthetic */ void d(GameGrowthServiceImp r0, String r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ void e(GameGrowthServiceImp r0, Long r1) {
        r0.a = r1;
    }

    @Override // com.yy.hiyo.gamelist.base.service.gamegrowth.b
    public void Dw(@NotNull final Function1<? super com.yy.hiyo.gamelist.base.service.gamegrowth.a, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "cb");
        net.ihago.game.api.growthtask.a r0 = (net.ihago.game.api.growthtask.a) p0.a.a(net.ihago.game.api.growthtask.a.class);
        GetActBannerReq r1 = new GetActBannerReq.Builder().build();
        Intrinsics.checkNotNullExpressionValue(r1, "Builder().build()");
        r0.a(r1).a().a(new GameGrowthServiceImp$reqGameTabBannerInfo$1(r4)).a(new GameGrowthServiceImp$reqGameTabBannerInfo$2(r4));
    }

    @Override // com.yy.hiyo.gamelist.base.service.gamegrowth.b
    public void oG(@NotNull String r7, long r8, @NotNull String r10) {
        Intrinsics.checkNotNullParameter(r7, "gid");
        Intrinsics.checkNotNullParameter(r10, "sessionId");
        Long r0 = this.a;
        if (r0 != null) goto L6;
    L10:
        m.l("GameGrowthServiceImp", "report not match " + this.a + ' ' + this.b, new Object[0]);
        return;
    L6:
        if (r8 != r0.longValue()) goto L10;
        if (Intrinsics.c(r7, this.b) == false) goto L10;
        m.l("GameGrowthServiceImp", "report " + this.a + ' ' + this.b, new Object[0]);
        net.ihago.game.api.growthtask.a r1 = (net.ihago.game.api.growthtask.a) p0.a.a(net.ihago.game.api.growthtask.a.class);
        ReportInviteFriendTaskReq r9 = new ReportInviteFriendTaskReq.Builder().friend_uid(Long.valueOf(r8)).gid(r7).session_id(r10).build();
        Intrinsics.checkNotNullExpressionValue(r9, "Builder()\n              …                 .build()");
        r1.b(r9).a();
    }

    @Override // com.yy.hiyo.gamelist.base.service.gamegrowth.b
    public void x2() {
        this.b = null;
        this.a = null;
    }
}
