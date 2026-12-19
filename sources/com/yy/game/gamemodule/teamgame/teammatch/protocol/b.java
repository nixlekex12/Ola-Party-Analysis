package com.yy.game.gamemodule.teamgame.teammatch.protocol;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.game.gamemodule.teamgame.teammatch.model.TeamInfo;
import com.yy.game.gamemodule.teamgame.teammatch.provider.TeamRoomDataModel;
import com.yy.hiyo.game.base.TeamUserInfo;
import com.yy.hiyo.proto.r;
import ikxd.pkgame.IKXDPKGameUri;
import ikxd.pkgame.IKXDPkGameProto;
import ikxd.pkgame.TeamChangeNotify;
import ikxd.pkgame.TeamImInviteAcceptNotify;
import ikxd.pkgame.TeamMatchCancelNotify;
import ikxd.pkgame.TeamMatchNotify;
import ikxd.pkgame.TeamMatchStartNotify;
import ikxd.pkgame.UserInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private f a;
    private com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.c b;
    private com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.b c;

    class a implements Runnable {
        final /* synthetic */ TeamMatchStartNotify a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ int d;
        final /* synthetic */ b f;

        a(b r1, TeamMatchStartNotify r2, String r3, String r4, int r5) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            m.l("TeamGameNotifyHandler", "TeamMatchStartNotify:teamId:" + this.a.team_id, new Object[0]);
            TeamRoomDataModel r0 = TeamRoomDataModel.instance;
            TeamInfo r3 = r0.getTeamInfo(this.b);
            if (r3 != null) goto L7;
            m.l("TeamGameNotifyHandler", "TeamMatchStartNotify:teamId:" + this.b + "内容空", new Object[0]);
            return;
        L7:
            if (r3.getStatus() != 1) goto L11;
            String r1 = this.b;
            int r2 = 2;
        L9:
            r0.setTeamStatus(r1, r2);
        L14:
            if (b.f(this.f) == null) goto L17;
            b.f(this.f).bo(this.c, this.b, this.d);
            return;
        L17:
            return;
        L11:
            if (r3.getStatus() != 4) goto L14;
            r1 = this.b;
            r2 = 5;
            goto L9
        }
    }

    /* JADX INFO: renamed from: com.yy.game.gamemodule.teamgame.teammatch.protocol.b$b, reason: collision with other inner class name */
    class RunnableC0945b implements Runnable {
        final /* synthetic */ TeamChangeNotify a;
        final /* synthetic */ boolean b;
        final /* synthetic */ String c;
        final /* synthetic */ int d;
        final /* synthetic */ int f;
        final /* synthetic */ String g;
        final /* synthetic */ long h;
        final /* synthetic */ List i;
        final /* synthetic */ b j;

        RunnableC0945b(b r1, TeamChangeNotify r2, boolean r3, String r4, int r5, int r6, String r7, long r8, List r10) {
            this.j = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
            this.g = r7;
            this.h = r8;
            this.i = r10;
        }

        @Override // java.lang.Runnable
        public void run() {
            m.l("TeamGameNotifyHandler", "TeamChangeNotify:teamId:" + this.a.team_id + ", gameId:" + this.a.game_id, new Object[0]);
            TeamRoomDataModel r0 = TeamRoomDataModel.instance;
            TeamInfo r1 = r0.changeTeamInfo(this.b, this.c, this.d, this.f, this.g, this.h, this.i);
            if (this.b == false) goto L12;
            if (r1 != null) goto L6;
        L8:
            if (r1 != null) goto L10;
        L18:
            if (b.f(this.j) == null) goto L21;
            b.f(this.j).Wr(r1);
            return;
        L21:
            return;
        L10:
            if (r1.getStatus() != 5) goto L18;
            String r2 = this.g;
            int r3 = 6;
        L16:
            r0.setTeamStatus(r2, r3);
            goto L18
        L6:
            if (r1.getStatus() != 2) goto L8;
            r2 = this.g;
            r3 = 3;
            goto L16
        L12:
            if (r1 == null) goto L18;
            if (r1.getStatus() == 5) goto L18;
            r2 = this.g;
            r3 = 4;
            goto L16
        }
    }

    class c implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ int b;
        final /* synthetic */ String c;
        final /* synthetic */ long d;
        final /* synthetic */ List f;
        final /* synthetic */ String g;
        final /* synthetic */ String h;
        final /* synthetic */ boolean i;
        final /* synthetic */ TeamMatchNotify j;
        final /* synthetic */ b k;

        c(b r1, String r2, int r3, String r4, long r5, List r7, String r8, String r9, boolean r10, TeamMatchNotify r11) {
            this.k = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r7;
            this.g = r8;
            this.h = r9;
            this.i = r10;
            this.j = r11;
        }

        @Override // java.lang.Runnable
        public void run() {
            TeamRoomDataModel r10 = TeamRoomDataModel.instance;
            TeamInfo r0 = r10.initTeamInfo(this.a, this.b, this.c, this.d, this.f, this.g, this.h, this.i);
            r10.setTeamStatus(this.c, 7);
            m.l("TeamGameNotifyHandler", "TeamMatchNotify:通知的是:teamId:" + this.j.team_id + ", gameId:" + this.j.game_id + ", isGoldGame: " + this.i, new Object[0]);
            if (b.f(this.k) == null) goto L6;
            b.f(this.k).iO(r0);
            return;
        }
    }

    class d implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ TeamUserInfo b;
        final /* synthetic */ TeamMatchCancelNotify c;
        final /* synthetic */ String d;
        final /* synthetic */ int f;
        final /* synthetic */ b g;

        d(b r1, String r2, TeamUserInfo r3, TeamMatchCancelNotify r4, String r5, int r6) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
        }

        @Override // java.lang.Runnable
        public void run() {
            TeamRoomDataModel r0 = TeamRoomDataModel.instance;
            r0.removeTeamNumber(this.a, this.b);
            m.l("TeamGameNotifyHandler", "TeamMatchCancelNotify:取消匹配:teamId:" + this.c.team_id + ", gameId:" + this.c.game_id, new Object[0]);
            TeamInfo r1 = r0.getTeamInfo(this.a);
            if (r1 != null) goto L7;
            m.l("TeamGameNotifyHandler", "匹配取消通知时候，收到的teamId:" + this.a + "没有对应消息", new Object[0]);
            return;
        L7:
            if (r1.getTeamUserInfoList().size() <= 1) goto L9;
        L14:
            r0.setTeamStatus(this.a, 4);
        L16:
            if (b.f(this.g) == null) goto L19;
            b.f(this.g).Rt(this.a, this.d, this.b, this.f);
            return;
        L19:
            return;
        L9:
            if (r1.getStatus() == 5) goto L14;
            if (r1.getStatus() != 2) goto L16;
            r0.setTeamStatus(this.a, 1);
            goto L16
        }
    }

    class e implements Runnable {
        final /* synthetic */ TeamImInviteAcceptNotify a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ int d;
        final /* synthetic */ boolean f;
        final /* synthetic */ b g;

        e(b r1, TeamImInviteAcceptNotify r2, String r3, String r4, int r5, boolean r6) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
        }

        @Override // java.lang.Runnable
        public void run() {
            m.l("TeamGameNotifyHandler", "handlerTeamImInviteAcceptNotify:teamId:" + this.a.team_id + ", gameId:" + this.a.game_id, new Object[0]);
            if (b.g(this.g) == null) goto L6;
            b.g(this.g).nn(this.b, this.c, this.d, this.f);
            return;
        }
    }

    private class f implements com.yy.hiyo.proto.callback.f<IKXDPkGameProto> {
        final /* synthetic */ b a;

        private f(b r1) {
            this.a = r1;
        }

        /* synthetic */ f(b r1, a r2) {
            this(r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NonNull IKXDPkGameProto r3) {
            IKXDPKGameUri r0 = r3.uri;
            if (r0 != IKXDPKGameUri.kUriTeamMatchCancelNotify) goto L6;
            b.a(this.a, r3);
            return;
        L6:
            if (r0 != IKXDPKGameUri.kUriTeamChangeNotify) goto L9;
            b.b(this.a, r3);
            return;
        L9:
            if (r0 != IKXDPKGameUri.kUriTeamMatchNotify) goto L12;
            b.c(this.a, r3);
            return;
        L12:
            if (r0 != IKXDPKGameUri.kUriTeamMatchStartNotify) goto L15;
            b.d(this.a, r3);
            return;
        L15:
            if (r0 != IKXDPKGameUri.kUriTeamImInviteAcceptNotify) goto L22;
            b.e(this.a, r3);
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public String h1() {
            return "ikxd_pkgame_d";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(@NonNull Object r1) {
            a((IKXDPkGameProto) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public b() {
    }

    static /* synthetic */ void a(b r0, IKXDPkGameProto r1) {
        r0.j(r1);
    }

    static /* synthetic */ void b(b r0, IKXDPkGameProto r1) {
        r0.i(r1);
    }

    static /* synthetic */ void c(b r0, IKXDPkGameProto r1) {
        r0.k(r1);
    }

    static /* synthetic */ void d(b r0, IKXDPkGameProto r1) {
        r0.l(r1);
    }

    static /* synthetic */ void e(b r0, IKXDPkGameProto r1) {
        r0.m(r1);
    }

    static /* synthetic */ com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.c f(b r0) {
        return r0.b;
    }

    static /* synthetic */ com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.b g(b r0) {
        return r0.c;
    }

    private void h(Runnable r2) {
        if (u.O() == false) goto L5;
        r2.run();
        return;
    L5:
        u.W(r2);
    }

    private void i(IKXDPkGameProto r13) {
        m.l("TeamGameNotifyHandler", "TeamChangeNotify:收到消息通知", new Object[0]);
        TeamChangeNotify r2 = r13.team_change_notify;
        if (r2 != null) goto L7;
        m.l("TeamGameNotifyHandler", "TeamChangeNotify:没有内容", new Object[0]);
        return;
    L7:
        if (r13.header == null) goto L9;
        m.l("TeamGameNotifyHandler", "TeamChangeNotify:请求的seqId:" + r13.header.seqid, new Object[0]);
    L9:
        boolean r3 = r2.can_play.booleanValue();
        String r4 = r2.game_id;
        int r5 = r2.team_template.intValue();
        int r6 = r2.player_number.intValue();
        List<UserInfo> r0 = r2.players;
        ArrayList r10 = new ArrayList();
        Iterator<UserInfo> r1 = r0.iterator();
        long r8 = 0;
    L11:
        if (r1.hasNext() == false) goto L15;
        UserInfo r7 = r1.next();
        r10.add(n(r7));
        if (r7.b_captain.booleanValue() == false) goto L11;
        r8 = r7.uid.longValue();
        goto L11
    L15:
        h(new RunnableC0945b(this, r2, r3, r4, r5, r6, r2.team_id, r8, r10));
    }

    private void j(IKXDPkGameProto r12) {
        m.l("TeamGameNotifyHandler", "TeamMatchCancelNotify:收到消息通知", new Object[0]);
        TeamMatchCancelNotify r8 = r12.team_match_cancel_notify;
        if (r8 != null) goto L7;
        m.l("TeamGameNotifyHandler", "TeamMatchCancelNotify:没有内容", new Object[0]);
        return;
    L7:
        if (r12.header == null) goto L9;
        m.l("TeamGameNotifyHandler", "TeamMatchCancelNotify:请求的seqId:" + r12.header.seqid, new Object[0]);
    L9:
        h(new d(this, r8.team_id, n(r8.cancel_user), r8, r8.game_id, r8.team_template.intValue()));
    }

    private void k(IKXDPkGameProto r16) {
        m.l("TeamGameNotifyHandler", "TeamMatchNotify:收到消息通知", new Object[0]);
        TeamMatchNotify r11 = r16.team_match_notify;
        if (com.yy.hiyo.game.framework.report.metric.a.a <= 0) goto L5;
        long r4 = SystemClock.elapsedRealtime() - com.yy.hiyo.game.framework.report.metric.a.a;
    L6:
        if (r11 != null) goto L10;
        m.l("TeamGameNotifyHandler", "TeamMatchNotify:没有内容", new Object[0]);
        com.yy.hiyo.game.framework.report.metric.a.a = 0;
        com.yy.hiyo.game.framework.report.metric.b.a("pkGame/TeamMatchNotify", r4, "2002");
        return;
    L10:
        if (r16.header == null) goto L12;
        m.l("TeamGameNotifyHandler", "TeamMatchNotify:请求的seqId:" + r16.header.seqid, new Object[0]);
    L12:
        String r2 = r11.game_id;
        int r3 = r11.team_template.intValue();
        List<UserInfo> r0 = r11.players;
        ArrayList r8 = new ArrayList();
        Iterator<UserInfo> r1 = r0.iterator();
        long r5 = 0;
    L14:
        if (r1.hasNext() == false) goto L18;
        UserInfo r6 = r1.next();
        r8.add(n(r6));
        if (r6.b_captain.booleanValue() == false) goto L14;
        r5 = r6.uid.longValue();
        goto L14
    L18:
        h(new c(this, r2, r3, r11.team_id, r5, r8, r11.room_id, r11.url, r11.is_gold.booleanValue(), r11));
        return;
    L5:
        r4 = 0;
        goto L6
    }

    private void l(IKXDPkGameProto r11) {
        m.l("TeamGameNotifyHandler", "TeamMatchStartNotify:收到消息通知", new Object[0]);
        TeamMatchStartNotify r6 = r11.team_match_start_notify;
        if (r6 != null) goto L7;
        m.l("TeamGameNotifyHandler", "TeamMatchStartNotify:没有内容", new Object[0]);
        return;
    L7:
        if (r11.header == null) goto L9;
        m.l("TeamGameNotifyHandler", "TeamMatchStartNotify:请求的seqId:" + r11.header.seqid, new Object[0]);
    L9:
        h(new a(this, r6, r6.team_id, r6.game_id, r6.team_template.intValue()));
    }

    private void m(IKXDPkGameProto r12) {
        m.l("TeamGameNotifyHandler", "handlerTeamImInviteAcceptNotify:收到消息通知", new Object[0]);
        TeamImInviteAcceptNotify r6 = r12.team_im_invite_accept_notify;
        if (r6 != null) goto L7;
        m.l("TeamGameNotifyHandler", "handlerTeamImInviteAcceptNotify:没有内容", new Object[0]);
        return;
    L7:
        if (r12.header == null) goto L9;
        m.l("TeamGameNotifyHandler", "handlerTeamImInviteAcceptNotify:请求的seqId:" + r12.header.seqid, new Object[0]);
    L9:
        h(new e(this, r6, r6.game_id, r6.team_id, r6.team_template.intValue(), r6.accept.booleanValue()));
    }

    private TeamUserInfo n(UserInfo r4) {
        TeamUserInfo r0 = new TeamUserInfo();
        r0.setUid(r4.uid.longValue());
        r0.setSeatNumber(r4.seat_number.intValue());
        r0.setCaptain(r4.b_captain.booleanValue());
        return r0;
    }

    public void o(com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.b r1) {
        this.c = r1;
    }

    public void p(com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.c r1) {
        this.b = r1;
    }

    public void q() {
        if (this.a != null) goto L5;
        this.a = new f(this, null);
    L5:
        r.o().B(this.a);
    }

    public void r() {
        if (this.a == null) goto L6;
        r.o().S(this.a);
        return;
    }
}
