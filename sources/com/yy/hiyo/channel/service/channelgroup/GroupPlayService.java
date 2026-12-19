package com.yy.hiyo.channel.service.channelgroup;

import android.os.SystemClock;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.BaseRoomGameContext;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.GroupPlayData;
import com.yy.hiyo.channel.base.bean.RoomMode;
import com.yy.hiyo.channel.base.bean.SeatData;
import com.yy.hiyo.channel.base.bean.g2;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.o0;
import com.yy.hiyo.channel.base.service.u0;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.edge.Notify;
import net.ihago.channel.srv.edge.TeamUpMicQueueJoinReq;
import net.ihago.channel.srv.edge.TeamUpMicQueueJoinRes;
import net.ihago.channel.srv.edge.TeamUpMicQueueLeaveReq;
import net.ihago.channel.srv.edge.TeamUpMicQueueLeaveRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class GroupPlayService extends com.yy.hiyo.channel.service.a implements o0 {

    @NotNull
    public static final a k = null;

    @NotNull
    private final com.yy.base.event.kvo.helper.a d;

    @NotNull
    private final j f;

    @NotNull
    private final j g;

    @NotNull
    private final j h;

    @NotNull
    private final j i;

    @NotNull
    private final c j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends k<TeamUpMicQueueLeaveRes> {
        b() {
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((TeamUpMicQueueLeaveRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "reason");
            super.u(r2, r3);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((TeamUpMicQueueLeaveRes) r1, r2, r4);
        }

        public void x(@NotNull TeamUpMicQueueLeaveRes r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
            super.w(r2, r3, r5);
            m.l("GroupPlayService", "waitMicReq onResponse code:" + r3 + " msg:" + r5, new Object[0]);
            q(r3);
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.hiyo.channel.base.callback.forwardjoinnotify.a {
        final /* synthetic */ GroupPlayService a;

        c(GroupPlayService r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.callback.forwardjoinnotify.a
        public void u(@NotNull Object r6) {
            Intrinsics.checkNotNullParameter(r6, "notify");
            if ((r6 instanceof Notify) == false) goto L16;
            Notify r7 = (Notify) r6;
            List<Long> r0 = r7.team_up_mic_queue.uids;
            Intrinsics.checkNotNullExpressionValue(r0, "notify.team_up_mic_queue.uids");
            if ((!r0.isEmpty()) == false) goto L13;
            ArrayList r1 = new ArrayList();
            List<Long> r8 = r7.team_up_mic_queue.uids;
            if (r8 == null) goto L12;
            Iterator<T> r9 = r8.iterator();
        L10:
            if (r9.hasNext() == false) goto L12;
            Long r2 = (Long) r9.next();
            g2 r3 = new g2();
            Intrinsics.checkNotNullExpressionValue(r2, "it");
            r3.b(r2.longValue());
            r1.add(r3);
        L12:
            GroupPlayService.Th(this.a).getMWaitSeatList().d(r1);
            return;
        L13:
            GroupPlayService.Th(this.a).getMWaitSeatList().clear();
            return;
        }
    }

    public static final class d extends k<TeamUpMicQueueJoinRes> {
        final /* synthetic */ GroupPlayService g;
        final /* synthetic */ long h;

        d(GroupPlayService r1, long r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((TeamUpMicQueueJoinRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r5, int r6) {
            Intrinsics.checkNotNullParameter(r5, "reason");
            super.u(r5, r6);
            com.yy.hiyo.channel.cbase.channelhiido.a.a.p0(GroupPlayService.Nh(this.g).e(), false);
            i.I("teamup/joinWaitMic", SystemClock.uptimeMillis() - this.h, String.valueOf(r6));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((TeamUpMicQueueJoinRes) r1, r2, r4);
        }

        public void x(@NotNull TeamUpMicQueueJoinRes r5, long r6, @NotNull String r8) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.MessageBody.MSG);
            super.w(r5, r6, r8);
            m.l("GroupPlayService", "waitMicReq onResponse code:" + r6 + " msg:" + r8, new Object[0]);
            if (q(r6) == false) goto L5;
            com.yy.hiyo.channel.cbase.channelhiido.a.a.p0(GroupPlayService.Nh(this.g).e(), true);
        L6:
            i.I("teamup/joinWaitMic", SystemClock.uptimeMillis() - this.h, String.valueOf(r6));
            return;
        L5:
            com.yy.hiyo.channel.cbase.channelhiido.a.a.p0(GroupPlayService.Nh(this.g).e(), false);
            goto L6
        }
    }

    static {
        k = new a(null);
    }

    public GroupPlayService(@NotNull final com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(r2);
        this.d = new com.yy.base.event.kvo.helper.a(this);
        this.f = kotlin.k.b(GroupPlayService$mData$2.INSTANCE);
        this.g = kotlin.k.b(new GroupPlayService$seatService$2(r2));
        this.h = kotlin.k.b(new GroupPlayService$gamePlayService$2(r2));
        this.i = kotlin.k.b(new GroupPlayService$msgBubbleService$2(r2));
        Wh();
        oi();
        this.j = new c(this);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.base.service.j Nh(GroupPlayService r0) {
        return r0.a;
    }

    public static final /* synthetic */ GroupPlayData Th(GroupPlayService r0) {
        return r0.bi();
    }

    private final void Wh() {
        m.l("GroupPlayService", "bindObserver", new Object[0]);
        this.d.d(Zh().B6());
        this.d.d(fi().g6());
    }

    private final com.yy.hiyo.channel.base.service.c Zh() {
        return (com.yy.hiyo.channel.base.service.c) this.h.getValue();
    }

    private final GroupPlayData bi() {
        return (GroupPlayData) this.f.getValue();
    }

    private final MsgBubbleService ci() {
        return (MsgBubbleService) this.i.getValue();
    }

    private final h1 fi() {
        return (h1) this.g.getValue();
    }

    private final boolean gi() {
        EnterParam r0 = this.a.v();
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L23;
        y r2 = this.a.x();
        if (r2 == null) goto L18;
        ChannelDetailInfo r3 = r2.a1();
        if (r3 == null) goto L18;
        ChannelInfo r4 = r3.baseInfo;
        if (r4 == null) goto L18;
        if (r4.isFamily() == true) goto L18;
        boolean r5 = true;
    L19:
        if (r5 == false) goto L23;
        if (a().getMFirstCreate() == false) goto L23;
        return true;
    L18:
        r5 = false;
    L23:
        return false;
    L5:
        if (r0.entry != 23) goto L7;
        r1 = true;
        goto L8
    }

    private final void ki() {
        m.l("GroupPlayService", "unBindObserver", new Object[0]);
        this.d.a();
    }

    private final void oi() {
        bi().setValue("kvo_channel_group_panel_real_status", Boolean.valueOf(A2()));
    }

    @Override // com.yy.hiyo.channel.base.service.o0
    public boolean A2() {
        if (this.a.R2().yf().mode == 1) goto L5;
        return false;
    L5:
        boolean r0 = bi().getMIsPannelSpread();
        List<m1> r3 = fi().Af();
        BaseRoomGameContext r4 = Zh().B6();
        if (r4 == null) goto L8;
        Boolean r5 = Boolean.valueOf(r4.getGamePlaying());
    L9:
        com.yy.base.event.kvo.list.a<g2> r6 = a().getMWaitSeatList();
        if (r0 == false) goto L18;
        if ((!r3.isEmpty()) == false) goto L14;
    L19:
        return true;
    L14:
        if (Intrinsics.c(r5, Boolean.TRUE) == true) goto L19;
        if ((!r6.isEmpty()) == true) goto L19;
    L18:
        if (gi() == true) goto L19;
        return false;
    L8:
        r5 = null;
        goto L9
    }

    @Override // com.yy.hiyo.channel.base.service.o0
    public void G2() {
        m.l("GroupPlayService", "clearFirstCreate", new Object[0]);
        bi().setValue("kvo_first_create_channel_group", Boolean.FALSE);
    }

    @Override // com.yy.hiyo.channel.base.service.o0
    public void Kc() {
        m.l("GroupPlayService", "waitMicReq", new Object[0]);
        long r0 = SystemClock.uptimeMillis();
        TeamUpMicQueueJoinReq r2 = new TeamUpMicQueueJoinReq.Builder().cid(this.a.e()).build();
        r.o().H(r2, new d(this, r0));
    }

    @Override // com.yy.hiyo.channel.base.service.o0
    public void U9() {
        this.a.N2().dd(this.j);
    }

    @Override // com.yy.hiyo.channel.base.service.o0
    public void Y(boolean r4) {
        m.l("GroupPlayService", "setHasCheckRole:" + r4, new Object[0]);
        bi().setValue("kvo_channel_group_check_role", Boolean.valueOf(r4));
    }

    @Override // com.yy.hiyo.channel.base.service.o0
    public void Z(boolean r4) {
        m.l("GroupPlayService", "setPannelSpreadStatus mIsSpread:" + r4, new Object[0]);
        bi().setValue("kvo_channel_group_panel_spread_status", Boolean.valueOf(r4));
        oi();
    }

    @Override // com.yy.hiyo.channel.base.service.o0
    public void Z4() {
        m.l("GroupPlayService", "leaveWaitMicReq", new Object[0]);
        TeamUpMicQueueLeaveReq r0 = new TeamUpMicQueueLeaveReq.Builder().cid(this.a.e()).build();
        r.o().H(r0, new b());
    }

    @Override // com.yy.hiyo.channel.base.service.o0
    @NotNull
    public GroupPlayData a() {
        return bi();
    }

    @Override // com.yy.hiyo.channel.base.service.o0
    @NotNull
    public List<g2> e9() {
        return bi().getMWaitSeatList();
    }

    public final void hi() {
        bi().setRoomMode(RoomMode.PUBLIC_SCREEN_MODE);
        bi().setMIsPannelSpread(false);
        bi().getMWaitSeatList().clear();
    }

    @Override // com.yy.hiyo.channel.base.service.o0
    @NotNull
    public u0 kc() {
        return ci();
    }

    @Override // com.yy.hiyo.channel.service.a, com.yy.hiyo.channel.base.service.pluginservice.a, com.yy.hiyo.channel.base.service.f
    public void onDestroy() {
        super.onDestroy();
        hi();
        ci().e();
        ki();
    }

    @Override // com.yy.hiyo.channel.service.a
    public void sh(boolean r2, @NotNull ChannelDetailInfo r3, @NotNull x r4) {
        Intrinsics.checkNotNullParameter(r3, "info");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.sh(r2, r3, r4);
        ci().j(r2, r3, r4);
    }

    @Override // com.yy.hiyo.channel.base.service.o0
    public void tg() {
        this.a.N2().D(this.j);
    }

    @KvoMethodAnnotation(name = "game_playing", sourceClass = BaseRoomGameContext.class)
    public final void updateGameMode(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (r3.i() == false) goto L5;
        return;
    L5:
        Boolean r4 = (Boolean) r3.o();
        if (r4 == null) goto L9;
        m.l("GroupPlayService", "GAME_PLAYING:" + r4.booleanValue(), new Object[0]);
        oi();
        return;
    }

    @KvoMethodAnnotation(name = "isSeatChanged", sourceClass = SeatData.class)
    public final void updateSeatChange(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (r3.i() == false) goto L5;
        return;
    L5:
        m.l("GroupPlayService", "updateSeatChange", new Object[0]);
        oi();
    }

    @Override // com.yy.hiyo.channel.base.service.o0
    public boolean v2() {
        Iterator<g2> r0 = bi().getMWaitSeatList().iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        if (r0.next().a() != com.yy.appbase.account.b.n()) goto L4;
        return true;
    L9:
        return false;
    }

    @Override // com.yy.hiyo.channel.service.a
    public void xh() {
        super.xh();
        ci().k();
    }
}
