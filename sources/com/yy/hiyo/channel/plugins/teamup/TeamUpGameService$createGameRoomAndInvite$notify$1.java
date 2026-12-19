package com.yy.hiyo.channel.plugins.teamup;

import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.im.r;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.srv.teamupmatch.IncReservedCountReq;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class TeamUpGameService$createGameRoomAndInvite$notify$1 implements com.yy.framework.core.t {
    final /* synthetic */ TeamUpGameService a;
    final /* synthetic */ long b;
    final /* synthetic */ String c;

    TeamUpGameService$createGameRoomAndInvite$notify$1(TeamUpGameService r1, long r2, String r4) {
        this.a = r1;
        this.b = r2;
        this.c = r4;
    }

    public static /* synthetic */ void a(Unit r0) {
        h(r0);
    }

    public static /* synthetic */ Unit b(long r0, String r2, String r3, Pair r4, com.yy.hiyo.channel.base.service.j r5) {
        return g(r0, r2, r3, r4, r5);
    }

    public static /* synthetic */ void c(Throwable r0) {
        i(r0);
    }

    public static /* synthetic */ com.yy.hiyo.channel.base.service.j d(String r0, com.yy.hiyo.channel.base.l r1) {
        return f(r0, r1);
    }

    private final void e(final String r7) {
        com.yy.framework.core.z.i().t(com.yy.appbase.notify.a.H, this);
        TeamUpGameService.l(this.a).remove(this);
        com.yy.base.logger.m.l("TeamUpGameService", "createGameRoomAndInvite enter channel notify", new Object[0]);
        com.yy.base.taskexecutor.job.a r0 = com.yy.base.taskexecutor.job.d.c(com.yy.base.taskexecutor.job.d.f(com.yy.hiyo.channel.base.l.class), TeamUpGameService$createGameRoomAndInvite$notify$1$invite$channelTask$1.INSTANCE).f(new h(r7));
        com.yy.base.taskexecutor.job.a r1 = com.yy.base.taskexecutor.job.d.c(com.yy.base.taskexecutor.job.d.f(g0.class), TeamUpGameService$createGameRoomAndInvite$notify$1$invite$1.INSTANCE);
        final long r3 = this.b;
        com.yy.base.taskexecutor.job.a r2 = com.yy.base.taskexecutor.job.d.c(r1, new TeamUpGameService$createGameRoomAndInvite$notify$1$invite$2(r3));
        final long r4 = this.b;
        final String r5 = this.c;
        r2.m(r0, new i(r4, r7, r5)).c(new j()).b(new k()).g();
    }

    private static final com.yy.hiyo.channel.base.service.j f(String r1, com.yy.hiyo.channel.base.l r2) {
        Intrinsics.checkNotNullParameter(r1, "$channelId");
        com.yy.hiyo.channel.base.service.j r3 = r2.tm(r1);
        if (r3 == null) goto L6;
        return r3;
    L6:
        throw new IllegalStateException("Required value was null.".toString());
    }

    private static final Unit g(long r22, String r24, String r25, Pair r26, com.yy.hiyo.channel.base.service.j r27) {
        Intrinsics.checkNotNullParameter(r24, "$channelId");
        Intrinsics.checkNotNullParameter(r25, "$gid");
        UserInfoKS r0 = (UserInfoKS) r26.component1();
        UserInfoKS r5 = (UserInfoKS) r26.component2();
        com.yy.hiyo.im.n r1 = com.yy.hiyo.im.n.a;
        String r4 = r5.avatar;
        String r2 = r5.nick;
        ChannelDetailInfo r3 = r27.x().a1();
        if (r3 == null) goto L7;
        ChannelInfo r6 = r3.baseInfo;
        if (r6 == null) goto L7;
        String r7 = r6.name;
    L8:
        if (r7 != null) goto L10;
        r7 = "";
    L10:
        android.util.Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> r8 = r1.L(r22, r4, r2, r24, r7, r0.avatar, null, Intrinsics.c(r0.city, r5.city), "", "", "", "", "", "", "", r25, "", r27.R2().yf().mode);
        com.yy.hiyo.im.l r9 = ((r) ServiceManagerProxy.getService(r.class)).wx();
        Intrinsics.checkNotNullExpressionValue(r9, "getService(ImService::cl…             .sendService");
        com.yy.hiyo.im.l.a.a(r9, (com.yy.hiyo.im.base.m) r8.first, (ImMessageDBBean) r8.second, null, 4, null);
        com.yy.hiyo.proto.r.o().H(new IncReservedCountReq.Builder().to_uid(Long.valueOf(r5.uid)).build(), new com.yy.hiyo.proto.callback.k("IncReservedCountReq"));
        return Unit.a;
    L7:
        r7 = null;
        goto L8
    }

    private static final void h(Unit r2) {
        com.yy.base.logger.m.l("TeamUpGameService", "createGameRoomAndInvite success", new Object[0]);
    }

    private static final void i(Throwable r2) {
        com.yy.base.logger.m.l("TeamUpGameService", "createGameRoomAndInvite error " + r2, new Object[0]);
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r5) {
        String r0 = null;
        if (r5 == null) goto L5;
        Object r1 = r5.b;
    L7:
        if ((r1 instanceof String) == false) goto L9;
        r0 = (String) r1;
    L9:
        boolean r2 = true;
        if (r0 != null) goto L12;
    L15:
        boolean r3 = true;
    L16:
        if (r3 == true) goto L25;
        if (r5 != null) goto L19;
    L21:
        r2 = false;
    L22:
        if (r2 == false) goto L26;
        Object r6 = r5.b;
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.String");
        e((String) r6);
        return;
    L26:
        return;
    L19:
        if (com.yy.appbase.notify.a.Z != r5.a) goto L21;
    L25:
        return;
    L12:
        if (r0.length() == 0) goto L15;
        r3 = false;
        goto L16
    L5:
        r1 = null;
        goto L7
    }
}
