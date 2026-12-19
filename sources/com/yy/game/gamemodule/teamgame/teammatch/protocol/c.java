package com.yy.game.gamemodule.teamgame.teammatch.protocol;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.game.gamemodule.teamgame.teammatch.model.TeamInfo;
import com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.q;
import com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.s;
import com.yy.game.gamemodule.teamgame.teammatch.provider.TeamRoomDataModel;
import com.yy.hiyo.game.base.TeamUserInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.proto.r;
import common.Header;
import ikxd.pkgame.CreateTeamReq;
import ikxd.pkgame.CreateTeamRes;
import ikxd.pkgame.IKXDPKGameUri;
import ikxd.pkgame.IKXDPkGameProto;
import ikxd.pkgame.ImCancelCreateTeamReq;
import ikxd.pkgame.ImInviteCreateTeamReq;
import ikxd.pkgame.ImInviteCreateTeamRes;
import ikxd.pkgame.JoinTeamReq;
import ikxd.pkgame.JoinTeamRes;
import ikxd.pkgame.LeaveTeamReq;
import ikxd.pkgame.TeamChangeTemplateReq;
import ikxd.pkgame.TeamGetGameInfoReq;
import ikxd.pkgame.TeamGetGameInfoRes;
import ikxd.pkgame.TeamGetTeamInfoReq;
import ikxd.pkgame.TeamGetTeamInfoRes;
import ikxd.pkgame.TeamHeartbeatReq;
import ikxd.pkgame.TeamImInviteAcceptReq;
import ikxd.pkgame.TeamImInviteAcceptRes;
import ikxd.pkgame.TeamMatchCancelReq;
import ikxd.pkgame.TeamMatchReq;
import ikxd.pkgame.TeamMatchRes;
import ikxd.pkgame.TeamPlayAgainReq;
import ikxd.pkgame.TeamPlayAgainRes;
import ikxd.pkgame.UserInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    class a extends com.yy.hiyo.proto.callback.d<IKXDPkGameProto> {
        final /* synthetic */ com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.g d;

        /* JADX INFO: renamed from: com.yy.game.gamemodule.teamgame.teammatch.protocol.c$a$a, reason: collision with other inner class name */
        class RunnableC0946a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ int b;
            final /* synthetic */ a c;

            RunnableC0946a(a r1, String r2, int r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.c.d == null) goto L6;
                com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamGetTeamInfo:失败原因:" + this.a + ", code:" + this.b, new Object[0]);
                this.c.d.b((long) this.b);
                return;
            }
        }

        a(com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.g r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((IKXDPkGameProto) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            u.W(new RunnableC0946a(this, r2, r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            if (this.d == null) goto L5;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamGetTeamInfo:超时", new Object[0]);
            this.d.b(10000);
        L5:
            return false;
        }

        public void m(@Nullable IKXDPkGameProto r22) {
            if (r22 != null) goto L6;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "CreateTeam:请求的IKXDPkGameProto为空", new Object[0]);
            return;
        L6:
            Header r4 = r22.header;
            if (r4 != null) goto L10;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamGetTeamInfo:请求的Header为空", new Object[0]);
            return;
        L10:
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamGetTeamInfo:seqId:" + r4.seqid, new Object[0]);
            long r7 = 0;
            if (r4.code.longValue() != 0) goto L30;
            TeamGetTeamInfoRes r1 = r22.team_get_team_info_res;
            String r11 = r1.game_id;
            String r5 = r1.team_id;
            int r12 = r1.team_template.intValue();
            int r14 = r1.player_number.intValue();
            long r6 = r1.heartbeat_interval_seconds.longValue();
            boolean r18 = r1.is_matching.booleanValue();
            boolean r10 = r1.can_play.booleanValue();
            List<UserInfo> r9 = r1.players;
            ArrayList r15 = new ArrayList();
            Iterator<UserInfo> r13 = r9.iterator();
        L14:
            if (r13.hasNext() == false) goto L19;
            UserInfo r16 = r13.next();
            TeamUserInfo r2 = new TeamUserInfo();
            Iterator<UserInfo> r23 = r13;
            long r19 = r6;
            r2.setUid(r16.uid.longValue());
            r2.setCaptain(r16.b_captain.booleanValue());
            r2.setSeatNumber(r16.seat_number.intValue());
            r15.add(r2);
            if (r16.b_captain.booleanValue() == false) goto L18;
            r7 = r16.uid.longValue();
        L18:
            r13 = r23;
            r6 = r19;
            goto L14
        L19:
            long r110 = r6;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamGetTeamInfo:获取成功:" + r1, new Object[0]);
            TeamRoomDataModel r3 = TeamRoomDataModel.instance;
            TeamInfo r8 = r3.initTeamInfo(r10, r11, r12, r5, r14, r7, r15);
            if (r8 != null) goto L22;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamGetTeamInfo:teamId:" + r5 + "为空", new Object[0]);
        L27:
            com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.g r17 = this.d;
            if (r17 == null) goto L37;
            r17.a(r8, r110);
            return;
        L37:
            return;
        L22:
            String r20 = r8.getTeamId();
            if (r18 == false) goto L25;
            int r21 = 5;
        L26:
            r3.setTeamStatus(r20, r21);
            goto L27
        L25:
            r21 = 4;
            goto L26
        L30:
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamGetTeamInfo:失败:" + r4.code, new Object[0]);
            com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.g r24 = this.d;
            if (r24 == null) goto L39;
            r24.b(r4.code.longValue());
            return;
        }
    }

    class b extends com.yy.hiyo.proto.callback.d<IKXDPkGameProto> {
        final /* synthetic */ com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.d d;

        class a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ int b;
            final /* synthetic */ b c;

            a(b r1, String r2, int r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.c.d == null) goto L6;
                com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamGetGameInfo:失败原因:" + this.a + ", code:" + this.b, new Object[0]);
                this.c.d.a((long) this.b);
                return;
            }
        }

        b(com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.d r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((IKXDPkGameProto) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            u.W(new a(this, r2, r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            if (this.d == null) goto L5;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamGetGameInfo:超时", new Object[0]);
            this.d.a(10000);
        L5:
            return false;
        }

        public void m(@Nullable IKXDPkGameProto r12) {
            if (r12 != null) goto L6;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "CreateTeam:请求的IKXDPkGameProto为空", new Object[0]);
            return;
        L6:
            Header r2 = r12.header;
            if (r2 != null) goto L10;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamGetGameInfo:请求的Header为空", new Object[0]);
            return;
        L10:
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamGetGameInfo:seqId:" + r2.seqid, new Object[0]);
            if (r2.code.longValue() != 0) goto L19;
            TeamGetGameInfoRes r13 = r12.team_get_game_info_res;
            String r3 = r13.game_id;
            String r4 = r13.room_id;
            int r5 = r13.team_template.intValue();
            String r6 = r13.url;
            List<UserInfo> r14 = r13.players;
            ArrayList r7 = new ArrayList();
            Iterator<UserInfo> r15 = r14.iterator();
        L14:
            if (r15.hasNext() == false) goto L16;
            UserInfo r8 = r15.next();
            TeamUserInfo r9 = new TeamUserInfo();
            r9.setUid(r8.uid.longValue());
            r9.setCaptain(r8.b_captain.booleanValue());
            r9.setSeatNumber(r8.seat_number.intValue());
            r7.add(r9);
            goto L14
        L16:
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamGetGameInfo:成功:gameId:" + r3 + ", roomId:" + r4, new Object[0]);
            com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.d r10 = this.d;
            if (r10 == null) goto L24;
            r10.b(r3, r4, r5, r6, r7);
            return;
        L24:
            return;
        L19:
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamGetGameInfo:失败:" + r2.code, new Object[0]);
            com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.d r16 = this.d;
            if (r16 == null) goto L26;
            r16.a(r2.code.longValue());
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.game.gamemodule.teamgame.teammatch.protocol.c$c, reason: collision with other inner class name */
    class C0947c extends com.yy.hiyo.proto.callback.d<IKXDPkGameProto> {
        final /* synthetic */ com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.i d;
        final /* synthetic */ long f;
        final /* synthetic */ boolean g;
        final /* synthetic */ String h;

        /* JADX INFO: renamed from: com.yy.game.gamemodule.teamgame.teammatch.protocol.c$c$a */
        class a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ int b;
            final /* synthetic */ C0947c c;

            a(C0947c r1, String r2, int r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.c.d == null) goto L6;
                com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamImInviteAccept:失败原因:" + this.a + ", code:" + this.b + ",teamId:" + this.c.h + "inviteUid:" + this.c.f + "accept:" + this.c.g, new Object[0]);
                C0947c r0 = this.c;
                r0.d.a(r0.h, r0.f, r0.g, (long) this.b);
                return;
            }
        }

        C0947c(com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.i r1, long r2, boolean r4, String r5) {
            this.d = r1;
            this.f = r2;
            this.g = r4;
            this.h = r5;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((IKXDPkGameProto) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            u.W(new a(this, r2, r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r11) {
            if (this.d == null) goto L5;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamImInviteAccept:超时:teamId:" + this.h + "inviteUid:" + this.f + "accept:" + this.g, new Object[0]);
            this.d.a(this.h, this.f, this.g, 10000);
        L5:
            return false;
        }

        public void m(@Nullable IKXDPkGameProto r11) {
            if (r11 != null) goto L6;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "CreateTeam:请求的IKXDPkGameProto为空", new Object[0]);
            return;
        L6:
            Header r2 = r11.header;
            if (r2 != null) goto L10;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamImInviteAccept:请求的Header为空", new Object[0]);
            return;
        L10:
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamImInviteAccept:seqId:" + r2.seqid, new Object[0]);
            if (r2.code.longValue() != 0) goto L15;
            TeamImInviteAcceptRes r12 = r11.team_im_invite_accept_res;
            String r3 = r12.team_id;
            int r7 = r12.team_template.intValue();
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamImInviteAccept:成功:" + r3, new Object[0]);
            com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.i r4 = this.d;
            if (r4 == null) goto L19;
            r4.b(r3, this.f, this.g, r7);
            return;
        L19:
            return;
        L15:
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamImInviteAccept:失败:" + r2.code, new Object[0]);
            com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.i r5 = this.d;
            if (r5 == null) goto L21;
            r5.a(this.h, this.f, this.g, r2.code.longValue());
            return;
        }
    }

    class d extends com.yy.hiyo.proto.callback.d<IKXDPkGameProto> {
        final /* synthetic */ com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.a d;
        final /* synthetic */ String f;

        class a implements Runnable {
            final /* synthetic */ d a;

            a(d r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.a r0 = this.a.d;
                if (r0 == null) goto L6;
                r0.b();
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ d a;

            b(d r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.a r0 = this.a.d;
                if (r0 == null) goto L6;
                r0.b();
                return;
            }
        }

        d(com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.a r1, String r2) {
            this.d = r1;
            this.f = r2;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((IKXDPkGameProto) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            u.W(new b(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            u.W(new a(this));
            return false;
        }

        public void m(@Nullable IKXDPkGameProto r8) {
            if (r8 != null) goto L6;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "CreateTeam:请求的IKXDPkGameProto为空", new Object[0]);
            return;
        L6:
            Header r9 = r8.header;
            if (r9 != null) goto L10;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamHeartbeat:请求的Header为空", new Object[0]);
            return;
        L10:
            com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.a r2 = this.d;
            if (r2 == null) goto L14;
            r2.a(r9.code.longValue());
        L14:
            if (r9.code.longValue() != 0) goto L19;
            if (com.yy.base.g.f == false) goto L29;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamHeartbeat:开始心跳:" + this.f, new Object[0]);
            return;
        L29:
            return;
        L19:
            if (r9.code.longValue() != 2001) goto L26;
            TeamRoomDataModel r3 = TeamRoomDataModel.instance;
            TeamInfo r4 = r3.getTeamInfo(this.f);
            if (r4 == null) goto L26;
            if (r4.getStatus() == 7) goto L26;
            r3.setTeamStatus(this.f, 8);
        L26:
            if (com.yy.base.g.f == false) goto L31;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamHeartbeat:开始心跳失败:" + r9.code, new Object[0]);
            return;
        }
    }

    class e extends com.yy.hiyo.proto.callback.d<IKXDPkGameProto> {
        final /* synthetic */ s d;
        final /* synthetic */ String f;

        e(s r1, String r2) {
            this.d = r1;
            this.f = r2;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((IKXDPkGameProto) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return false;
        }

        public void m(@Nullable IKXDPkGameProto r6) {
            if (r6 != null) goto L5;
            com.yy.base.logger.m.d("TeamGameProtocolHelper", "changeTeamTemplateReq:请求的IKXDPkGameProto为空", new Object[0]);
            return;
        L5:
            Header r7 = r6.header;
            if (r7.code.longValue() != 0) goto L8;
            this.d.b(this.f);
            return;
        L8:
            this.d.a(this.f, r7.code.longValue());
        }
    }

    class f implements Runnable {
        final /* synthetic */ TeamUserInfo a;

        f(TeamUserInfo r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "createTeam userinfo :%s", new Object[]{this.a.toString()});
        }
    }

    class g extends com.yy.hiyo.proto.callback.d<IKXDPkGameProto> {
        final /* synthetic */ com.yy.game.gamemodule.teamgame.teammatch.services.f d;

        class a implements Runnable {
            final /* synthetic */ g a;

            a(g r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a.d == null) goto L6;
                com.yy.base.logger.m.l("TeamGameProtocolHelper", "createTeam:超时", new Object[0]);
                this.a.d.a(10000);
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ int b;
            final /* synthetic */ g c;

            b(g r1, String r2, int r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.c.d == null) goto L6;
                com.yy.base.logger.m.l("TeamGameProtocolHelper", "createTeam:失败原因:" + this.a + ", code:" + this.b, new Object[0]);
                this.c.d.a((long) this.b);
                return;
            }
        }

        g(com.yy.game.gamemodule.teamgame.teammatch.services.f r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((IKXDPkGameProto) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            u.W(new b(this, r2, r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            u.W(new a(this));
            return false;
        }

        public void m(@Nullable IKXDPkGameProto r11) {
            if (r11 != null) goto L6;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "CreateTeam:请求的IKXDPkGameProto为空", new Object[0]);
            return;
        L6:
            Header r2 = r11.header;
            if (r2 != null) goto L10;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "CreateTeam:请求的Header为空", new Object[0]);
            return;
        L10:
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "CreateTeam:seqId:" + r2.seqid, new Object[0]);
            if (r2.code.longValue() != 0) goto L19;
            CreateTeamRes r12 = r11.create_team_res;
            if (r12 != null) goto L15;
            return;
        L15:
            String r4 = r12.game_id;
            int r5 = r12.team_template.intValue();
            String r6 = r12.team_id;
            int r7 = r12.player_number.intValue();
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "CreateTeam:创建成功:" + r6, new Object[0]);
            long r8 = r12.heartbeat_interval_seconds.longValue();
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "CreateTeam:获取到的心跳时间:" + r8 + ", 创建的team:" + r6, new Object[0]);
            TeamRoomDataModel r13 = TeamRoomDataModel.instance;
            TeamInfo r0 = r13.initTeamInfo(true, r4, r5, r6, r7);
            r13.setTeamStatus(r0.getTeamId(), 1);
            com.yy.game.gamemodule.teamgame.teammatch.services.f r14 = this.d;
            if (r14 == null) goto L28;
            r14.b(r0, r8);
            return;
        L28:
            return;
        L19:
            if (r2.code.longValue() != 2003) goto L22;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "CreateTeam:正在游戏中", new Object[0]);
        L24:
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "CreateTeam:失败:" + r2.code, new Object[0]);
            com.yy.game.gamemodule.teamgame.teammatch.services.f r15 = this.d;
            if (r15 == null) goto L30;
            r15.a(r2.code.longValue());
            return;
        L30:
            return;
        L22:
            if (r2.code.longValue() != 2005) goto L24;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "CreateTeam:正在队伍中", new Object[0]);
            goto L24
        }
    }

    class h extends com.yy.hiyo.proto.callback.d<IKXDPkGameProto> {
        final /* synthetic */ com.yy.game.gamemodule.teamgame.teammatch.services.f d;

        class a implements Runnable {
            final /* synthetic */ h a;

            a(h r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a.d == null) goto L6;
                com.yy.base.logger.m.l("TeamGameProtocolHelper", "ImInviteCreateTeam:超时", new Object[0]);
                this.a.d.a(10000);
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ int b;
            final /* synthetic */ h c;

            b(h r1, String r2, int r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.c.d == null) goto L6;
                com.yy.base.logger.m.l("TeamGameProtocolHelper", "ImInviteCreateTeam:失败原因:" + this.a + ", code:" + this.b, new Object[0]);
                this.c.d.a((long) this.b);
                return;
            }
        }

        h(com.yy.game.gamemodule.teamgame.teammatch.services.f r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((IKXDPkGameProto) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            u.W(new b(this, r2, r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            u.W(new a(this));
            return false;
        }

        public void m(@Nullable IKXDPkGameProto r13) {
            if (r13 != null) goto L6;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "CreateTeam:请求的IKXDPkGameProto为空", new Object[0]);
            return;
        L6:
            Header r2 = r13.header;
            if (r2 != null) goto L10;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "ImInviteCreateTeam:请求的Header为空", new Object[0]);
            return;
        L10:
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "ImInviteCreateTeam:seqId:" + r2.seqid, new Object[0]);
            if (r2.code.longValue() == 0) goto L17;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "ImInviteCreateTeam not success %d", new Object[]{r2.code});
            com.yy.game.gamemodule.teamgame.teammatch.services.f r14 = this.d;
            if (r14 == null) goto L26;
            r14.a(r2.code.longValue());
            return;
        L26:
            return;
        L17:
            if (r2.code.longValue() != 0) goto L24;
            ImInviteCreateTeamRes r15 = r13.im_invite_create_team_res;
            if (r15 != null) goto L21;
            return;
        L21:
            String r8 = r15.game_id;
            int r9 = r15.team_template.intValue();
            String r10 = r15.team_id;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "ImInviteCreateTeam:创建成功:" + r10, new Object[0]);
            TeamRoomDataModel r16 = TeamRoomDataModel.instance;
            TeamInfo r0 = r16.initTeamInfo(true, r8, r9, r10, 0);
            r16.setTeamStatus(r0.getTeamId(), 1);
            com.yy.game.gamemodule.teamgame.teammatch.services.f r17 = this.d;
            if (r17 == null) goto L27;
            r17.c(r0);
            return;
        L27:
            return;
        L24:
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "ImInviteCreateTeam:失败:" + r2.code, new Object[0]);
        }
    }

    class i extends com.yy.hiyo.proto.callback.d<IKXDPkGameProto> {
        final /* synthetic */ String d;
        final /* synthetic */ com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.h f;
        final /* synthetic */ long g;

        class a implements Runnable {
            final /* synthetic */ i a;

            a(i r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a.f == null) goto L6;
                com.yy.base.logger.m.l("TeamGameProtocolHelper", "ImCancelCreateTeam:超时", new Object[0]);
                this.a.f.a(10000);
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ int b;
            final /* synthetic */ i c;

            b(i r1, String r2, int r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.c.f == null) goto L6;
                com.yy.base.logger.m.l("TeamGameProtocolHelper", "ImCancelCreateTeam:失败原因:" + this.a + ", code:" + this.b, new Object[0]);
                this.c.f.a((long) this.b);
                return;
            }
        }

        i(String r1, com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.h r2, long r3) {
            this.d = r1;
            this.f = r2;
            this.g = r3;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((IKXDPkGameProto) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            u.W(new b(this, r2, r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            u.W(new a(this));
            return false;
        }

        public void m(@Nullable IKXDPkGameProto r8) {
            if (r8 != null) goto L6;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "CreateTeam:请求的IKXDPkGameProto为空", new Object[0]);
            return;
        L6:
            Header r9 = r8.header;
            if (r9 != null) goto L10;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "ImCancelCreateTeam:请求的Header为空", new Object[0]);
            return;
        L10:
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "ImCancelCreateTeam:seqId:" + r9.seqid, new Object[0]);
            if (r9.code.longValue() != 0) goto L15;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "ImCancelCreateTeam:取消成功:" + this.d, new Object[0]);
            com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.h r10 = this.f;
            if (r10 == null) goto L19;
            r10.b(this.d, this.g);
            return;
        L19:
            return;
        L15:
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "ImCancelCreateTeam:失败:" + r9.code + ", teamId:" + this.d, new Object[0]);
            com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.h r0 = this.f;
            if (r0 == null) goto L21;
            r0.a(r9.code.longValue());
            return;
        }
    }

    class j extends com.yy.hiyo.proto.callback.d<IKXDPkGameProto> {
        final /* synthetic */ com.yy.game.gamemodule.teamgame.teammatch.services.c d;
        final /* synthetic */ String f;
        final /* synthetic */ int g;

        class a implements Runnable {
            final /* synthetic */ j a;

            a(j r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a.d == null) goto L6;
                com.yy.base.logger.m.l("TeamGameProtocolHelper", "JoinTeam:超时", new Object[0]);
                j r0 = this.a;
                r0.d.a(10000, r0.g);
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ int b;
            final /* synthetic */ j c;

            b(j r1, String r2, int r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.c.d == null) goto L6;
                com.yy.base.logger.m.l("TeamGameProtocolHelper", "JoinTeam:失败原因:" + this.a + ", code:" + this.b, new Object[0]);
                j r0 = this.c;
                r0.d.a((long) this.b, r0.g);
                return;
            }
        }

        j(com.yy.game.gamemodule.teamgame.teammatch.services.c r1, String r2, int r3) {
            this.d = r1;
            this.f = r2;
            this.g = r3;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((IKXDPkGameProto) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            u.W(new b(this, r2, r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            u.W(new a(this));
            return false;
        }

        public void m(@Nullable IKXDPkGameProto r19) {
            if (r19 != null) goto L6;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "CreateTeam:请求的IKXDPkGameProto为空", new Object[0]);
            return;
        L6:
            Header r4 = r19.header;
            if (r4 != null) goto L10;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "JoinTeam:请求的Header为空", new Object[0]);
            return;
        L10:
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "JoinTeam:seqId:" + r4.seqid, new Object[0]);
            long r7 = 0;
            if (r4.code.longValue() != 0) goto L26;
            JoinTeamRes r1 = r19.join_team_res;
            if (r1 != null) goto L15;
            return;
        L15:
            String r11 = r1.game_id;
            int r12 = r1.team_template.intValue();
            String r5 = r1.team_id;
            int r14 = r1.player_number.intValue();
            long r6 = r1.heartbeat_interval_seconds.longValue();
            boolean r10 = r1.can_play.booleanValue();
            List<UserInfo> r2 = r1.players;
            ArrayList r15 = new ArrayList();
            Iterator<UserInfo> r3 = r2.iterator();
        L17:
            if (r3.hasNext() == false) goto L22;
            UserInfo r9 = r3.next();
            TeamUserInfo r13 = new TeamUserInfo();
            r13.setCaptain(r9.b_captain.booleanValue());
            r13.setSeatNumber(r9.seat_number.intValue());
            Iterator<UserInfo> r110 = r3;
            r13.setUid(r9.uid.longValue());
            r15.add(r13);
            if (r9.b_captain.booleanValue() == false) goto L21;
            r7 = r9.uid.longValue();
        L21:
            r3 = r110;
            goto L17
        L22:
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "JoinTeam:加入成功:" + r5, new Object[0]);
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "JoinTeam:获取到的心跳时间:" + r6 + "，加入的team:" + r5, new Object[0]);
            TeamRoomDataModel r0 = TeamRoomDataModel.instance;
            TeamInfo r8 = r0.initTeamInfo(r10, r11, r12, r5, r14, r7, r15);
            r0.setTeamStatus(r5, 4);
            com.yy.game.gamemodule.teamgame.teammatch.services.c r16 = this.d;
            if (r16 == null) goto L47;
            r16.b(r8, r6);
            return;
        L47:
            return;
        L26:
            if (r4.code.longValue() != 2003) goto L29;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "JoinTeam:正在游戏中", new Object[0]);
            RoomStatusDataModel.instance.setStatus(0);
        L40:
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "JoinTeam:失败:" + r4.code + ", teamId:" + this.f, new Object[0]);
            com.yy.game.gamemodule.teamgame.teammatch.services.c r17 = this.d;
            if (r17 == null) goto L49;
            r17.a(r4.code.longValue(), this.g);
            return;
        L49:
            return;
        L29:
            if (r4.code.longValue() != 2002) goto L32;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "JoinTeam:游戏已经开始了:" + this.f, new Object[0]);
            goto L40
        L32:
            if (r4.code.longValue() != 2000) goto L35;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "JoinTeam:队伍满员了:" + this.f, new Object[0]);
            goto L40
        L35:
            if (r4.code.longValue() != 2001) goto L38;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "JoinTeam:组队失效:" + this.f, new Object[0]);
            goto L40
        L38:
            if (r4.code.longValue() != 2004) goto L40;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "JoinTeam:邀请者已经离开:" + this.f, new Object[0]);
            goto L40
        }
    }

    class k extends com.yy.hiyo.proto.callback.d<IKXDPkGameProto> {
        final /* synthetic */ String d;
        final /* synthetic */ com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.k f;

        class a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ int b;
            final /* synthetic */ k c;

            a(k r1, String r2, int r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.c.f == null) goto L6;
                com.yy.base.logger.m.l("TeamGameProtocolHelper", "LeaveTeam:失败原因:" + this.a + ", code:" + this.b + ", teamId:" + this.c.d, new Object[0]);
                k r0 = this.c;
                r0.f.b(r0.d, (long) this.b);
                return;
            }
        }

        k(String r1, com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.k r2) {
            this.d = r1;
            this.f = r2;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((IKXDPkGameProto) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            u.W(new a(this, r2, r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            if (this.f == null) goto L5;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "LeaveTeam:超时:teamId:" + this.d, new Object[0]);
            this.f.b(this.d, 10000);
        L5:
            return false;
        }

        public void m(@Nullable IKXDPkGameProto r9) {
            if (r9 != null) goto L6;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "CreateTeam:请求的IKXDPkGameProto为空", new Object[0]);
            return;
        L6:
            Header r2 = r9.header;
            if (r2 != null) goto L10;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "LeaveTeam:请求的Header为空", new Object[0]);
            return;
        L10:
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "LeaveTeam:seqId:" + r2.seqid, new Object[0]);
            if (r2.code.longValue() == 0) goto L13;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "LeaveTeam:失败:" + r2.code + ", teamId:" + this.d, new Object[0]);
            com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.k r10 = this.f;
            if (r10 == null) goto L24;
            r10.b(this.d, r2.code.longValue());
            return;
        L24:
            return;
        L13:
            if (r9.leave_team_res != null) goto L15;
            return;
        L15:
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "LeaveTeam:离开成功:" + this.d, new Object[0]);
            com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.k r11 = this.f;
            if (r11 == null) goto L22;
            r11.a(this.d);
            return;
        }
    }

    class l extends com.yy.hiyo.proto.callback.d<IKXDPkGameProto> {
        final /* synthetic */ long d;
        final /* synthetic */ boolean f;
        final /* synthetic */ String g;
        final /* synthetic */ com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.l h;

        class a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ int b;
            final /* synthetic */ l c;

            a(l r1, String r2, int r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.c.h == null) goto L6;
                com.yy.hiyo.game.framework.report.metric.b.a("pkGame/kUriTeamMatchReq", SystemClock.elapsedRealtime() - this.c.d, "99999");
                com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamMatch:失败原因:" + this.a + ", code:" + this.b, new Object[0]);
                this.c.h.a((long) this.b);
                return;
            }
        }

        l(long r1, boolean r3, String r4, com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.l r5) {
            this.d = r1;
            this.f = r3;
            this.g = r4;
            this.h = r5;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((IKXDPkGameProto) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            u.W(new a(this, r2, r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r6) {
            if (this.h == null) goto L5;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamMatch:超时", new Object[0]);
            com.yy.hiyo.game.framework.report.metric.b.a("pkGame/kUriTeamMatchReq", SystemClock.elapsedRealtime() - this.d, "2005");
            this.h.a(10000);
        L5:
            return false;
        }

        public void m(@Nullable IKXDPkGameProto r12) {
            long r0 = SystemClock.elapsedRealtime() - this.d;
            if (r12 != null) goto L7;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "CreateTeam:请求的IKXDPkGameProto为空", new Object[0]);
            String r13 = "2004";
        L5:
            com.yy.hiyo.game.framework.report.metric.b.a("pkGame/kUriTeamMatchReq", r0, r13);
            return;
        L7:
            Header r5 = r12.header;
            if (r5 != null) goto L10;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamMatch:请求的Header为空", new Object[0]);
            r13 = "2001";
            goto L5
        L10:
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamMatch:seqId:" + r5.seqid, new Object[0]);
            if (r5.code.longValue() != 0) goto L35;
            TeamMatchRes r14 = r12.team_match_res;
            if (r14 != null) goto L16;
            r13 = "2002";
            goto L5
        L16:
            if (this.f == false) goto L18;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamMatch:开始游戏成功:" + this.g, new Object[0]);
        L32:
            com.yy.hiyo.game.framework.report.metric.a.a = SystemClock.elapsedRealtime();
            com.yy.hiyo.game.framework.report.metric.b.a("pkGame/kUriTeamMatchReq", r0, "0");
            com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.l r15 = this.h;
            if (r15 == null) goto L39;
            r15.b(this.g, this.f);
            return;
        L39:
            return;
        L18:
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamMatch:发送匹配请求成功:" + this.g + " ,isGoldGame:" + r14.is_gold, new Object[0]);
            TeamRoomDataModel r3 = TeamRoomDataModel.instance;
            TeamInfo r4 = r3.getTeamInfo(this.g);
            if (r4 != null) goto L21;
            r13 = "2003";
            goto L5
        L21:
            r4.setGoldGame(r14.is_gold.booleanValue());
            if (r4.getStatus() != 4) goto L25;
        L23:
            r3.setTeamStatus(this.g, 5);
            goto L32
        L25:
            if (r4.getStatus() != 1) goto L28;
        L26:
            r3.setTeamStatus(this.g, 2);
            goto L32
        L28:
            if (r4.getStatus() != 0) goto L32;
            if (r4.getTeamUserInfoList().size() > 1) goto L23;
        L35:
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamMatch:发送匹配请求失败:" + r5.code, new Object[0]);
            com.yy.hiyo.game.framework.report.metric.b.a("pkGame/kUriTeamMatchReq", r0, String.valueOf(r5.code));
            com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.l r16 = this.h;
            if (r16 == null) goto L41;
            r16.a(r5.code.longValue());
            return;
        }
    }

    class m extends com.yy.hiyo.proto.callback.d<IKXDPkGameProto> {
        final /* synthetic */ com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.m d;
        final /* synthetic */ String f;

        class a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ int b;
            final /* synthetic */ m c;

            a(m r1, String r2, int r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.c.d == null) goto L6;
                com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamMatchCancel:teamId:" + this.c.f + "，失败原因:" + this.a + ", code:" + this.b, new Object[0]);
                m r0 = this.c;
                r0.d.b(r0.f, 10000);
                return;
            }
        }

        m(com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.m r1, String r2) {
            this.d = r1;
            this.f = r2;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((IKXDPkGameProto) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            u.W(new a(this, r2, r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            if (this.d == null) goto L5;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamMatchCancel:超时:teamId:" + this.f, new Object[0]);
            this.d.b(this.f, 10000);
        L5:
            return false;
        }

        public void m(@Nullable IKXDPkGameProto r9) {
            if (r9 != null) goto L6;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "CreateTeam:请求的IKXDPkGameProto为空", new Object[0]);
            return;
        L6:
            Header r2 = r9.header;
            if (r2 != null) goto L10;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamMatchCancel:请求的Header为空", new Object[0]);
            return;
        L10:
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamMatchCancel:seqId:" + r2.seqid, new Object[0]);
            if (r2.code.longValue() == 0) goto L13;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamMatchCancel:匹配取消Team失败:" + r2.code, new Object[0]);
            com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.m r10 = this.d;
            if (r10 == null) goto L23;
            r10.b(this.f, r2.code.longValue());
        L23:
            if (r2.code.longValue() != 2002) goto L31;
            TeamRoomDataModel r11 = TeamRoomDataModel.instance;
            TeamInfo r0 = r11.getTeamInfo(this.f);
            if (r0 != null) goto L27;
            return;
        L27:
            if (r0.getStatus() == 7) goto L33;
            r11.setTeamStatus(this.f, 8);
            return;
        L33:
            return;
        L31:
            return;
        L13:
            if (r9.team_match_cancel_res != null) goto L15;
            return;
        L15:
            com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.m r12 = this.d;
            if (r12 == null) goto L18;
            r12.a(this.f);
        L18:
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamMatchCancel:匹配取消Team成功:" + this.f, new Object[0]);
        }
    }

    class n extends com.yy.hiyo.proto.callback.d<IKXDPkGameProto> {
        final /* synthetic */ q d;
        final /* synthetic */ String f;
        final /* synthetic */ GameInfo g;

        class a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ int b;
            final /* synthetic */ n c;

            a(n r1, String r2, int r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.c.d == null) goto L6;
                com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamPlayAgain::gameId:" + this.c.g.getGid() + "roomId:" + this.c.f + "，失败原因:" + this.a + ", code:" + this.b, new Object[0]);
                n r0 = this.c;
                r0.d.a(r0.g.getGid(), this.c.f, 10000);
                return;
            }
        }

        n(q r1, String r2, GameInfo r3) {
            this.d = r1;
            this.f = r2;
            this.g = r3;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((IKXDPkGameProto) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            u.W(new a(this, r2, r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r6) {
            if (this.d == null) goto L5;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamPlayAgain:超时:gameId:" + this.g.getGid() + "roomId:" + this.f, new Object[0]);
            this.d.a(this.g.getGid(), this.f, 10000);
        L5:
            return false;
        }

        public void m(@Nullable IKXDPkGameProto r20) {
            if (r20 != null) goto L6;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "CreateTeam:请求的IKXDPkGameProto为空", new Object[0]);
            return;
        L6:
            Header r4 = r20.header;
            if (r4 != null) goto L10;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamPlayAgain:请求的Header为空", new Object[0]);
            return;
        L10:
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamPlayAgain:seqId:" + r4.seqid, new Object[0]);
            long r7 = 0;
            if (r4.code.longValue() != 0) goto L33;
            TeamPlayAgainRes r1 = r20.team_play_again_res;
            if (r1 != null) goto L15;
            return;
        L15:
            String r5 = r1.team_id;
            boolean r10 = r1.can_play.booleanValue();
            List<UserInfo> r6 = r1.players;
            ArrayList r8 = new ArrayList();
            Iterator<UserInfo> r9 = r6.iterator();
        L16:
            long r15 = r7;
        L18:
            if (r9.hasNext() == false) goto L22;
            UserInfo r11 = r9.next();
            TeamUserInfo r12 = new TeamUserInfo();
            r12.setCaptain(r11.b_captain.booleanValue());
            r12.setSeatNumber(r11.seat_number.intValue());
            r12.setUid(r11.uid.longValue());
            r8.add(r12);
            if (r11.b_captain.booleanValue() == false) goto L18;
            r7 = r11.uid.longValue();
            goto L16
        L22:
            String r13 = r1.game_id;
            int r14 = r1.team_template.intValue();
            int r16 = r1.player_number.intValue();
            long r17 = r1.heartbeat_interval_seconds.longValue();
            TeamRoomDataModel r2 = TeamRoomDataModel.instance;
            TeamInfo r18 = r2.changeTeamInfo(r10, r13, r14, r16, r5, r15, r8);
            q r19 = this.d;
            if (r19 == null) goto L25;
            r19.b(r18, r17);
        L25:
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamPlayAgain:重玩成功:" + r13 + ", roomId:" + this.f + ", teamId:" + r5, new Object[0]);
            if (r18 != null) goto L30;
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamPlayAgain:teamId:" + r5 + "为空", new Object[0]);
            return;
        L30:
            if (r6.size() > 1) goto L32;
            r2.setTeamStatus(r5, 1);
            return;
        L32:
            r2.setTeamStatus(r5, 4);
            return;
        L33:
            com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamPlayAgain:重玩失败:" + r4.code, new Object[0]);
            q r3 = this.d;
            if (r3 == null) goto L42;
            r3.a(this.g.getGid(), this.f, r4.code.longValue());
            return;
        }
    }

    public static void a(String r2, int r3, s r4) {
        if (TextUtils.isEmpty(r2) == false) goto L6;
        com.yy.base.logger.m.l("TeamGameProtocolHelper", "changeTeamTemplateReq:teamId为空", new Object[0]);
        return;
    L6:
        TeamChangeTemplateReq r5 = new TeamChangeTemplateReq.Builder().team_id(r2).target_template(Integer.valueOf(r3)).build();
        Header r0 = r.o().l("ikxd_pkgame_d");
        IKXDPkGameProto r6 = new IKXDPkGameProto.Builder().header(r0).uri(IKXDPKGameUri.kUriTeamChangeTemplateReq).team_change_template_req(r5).build();
        r.o().G(r6, new e(r4, r2));
    }

    public static void b(@NonNull GameInfo r4, @NonNull int r5, boolean r6, @NonNull TeamUserInfo r7, @NonNull com.yy.game.gamemodule.teamgame.teammatch.services.f r8) {
        if (r7 != null) goto L5;
    L20:
        com.yy.base.logger.m.l("TeamGameProtocolHelper", "CreateTeam:用户信息为空", new Object[0]);
        return;
    L5:
        if (r7.getUserInfoKS() == null) goto L20;
        if (r4 != null) goto L10;
        com.yy.base.logger.m.l("TeamGameProtocolHelper", "CreateTeam:游戏信息为空", new Object[0]);
        return;
    L10:
        u.q(new f(r7));
        CreateTeamReq.Builder r9 = new CreateTeamReq.Builder().game_id(r4.gid).team_template(Integer.valueOf(r5));
        if (r7.getUserInfoKS().nick != null) goto L13;
        String r2 = "";
    L14:
        CreateTeamReq.Builder r10 = r9.nick(r2).sex(Integer.valueOf(r7.getUserInfoKS().sex)).is_gold(Boolean.valueOf(r4.isGoldMode()));
        if (r6 == false) goto L17;
        long r3 = 1;
    L18:
        CreateTeamReq r11 = r10.from_type(Long.valueOf(r3)).game_ver(Long.valueOf(p1.P(r4.getModulerVer()))).avatar(r7.getUserInfoKS().avatar).supported_tpls(r4.getMutiModeIdList()).build();
        Header r12 = r.o().l("ikxd_pkgame_d");
        IKXDPkGameProto r13 = new IKXDPkGameProto.Builder().header(r12).uri(IKXDPKGameUri.kUriCreateTeamReq).create_team_req(r11).build();
        com.yy.base.logger.m.l("TeamGameProtocolHelper", "CreateTeam:seqId:" + r12.seqid, new Object[0]);
        r.o().G(r13, new g(r8));
        return;
    L17:
        r3 = 0;
        goto L18
    L13:
        r2 = r7.getUserInfoKS().nick;
        goto L14
    }

    public static void c(String r6, long r7, @NonNull com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.h r9) {
        if (TextUtils.isEmpty(r6) == false) goto L6;
        com.yy.base.logger.m.l("TeamGameProtocolHelper", "ImCancelCreateTeam:TeamId为空", new Object[0]);
        return;
    L6:
        ImCancelCreateTeamReq r0 = new ImCancelCreateTeamReq.Builder().team_id(r6).target_uid(Long.valueOf(r7)).build();
        Header r3 = r.o().l("ikxd_pkgame_d");
        IKXDPkGameProto r1 = new IKXDPkGameProto.Builder().header(r3).uri(IKXDPKGameUri.kUriImCancelCreateTeamReq).im_cancel_create_team_req(r0).build();
        com.yy.base.logger.m.l("TeamGameProtocolHelper", "ImCancelCreateTeam:seqId:" + r3.seqid, new Object[0]);
        r.o().G(r1, new i(r6, r9, r7));
    }

    public static void d(@NonNull GameInfo r4, @NonNull int r5, @NonNull UserInfoKS r6, @NonNull long r7, @NonNull com.yy.game.gamemodule.teamgame.teammatch.services.f r9) {
        if (r6 != null) goto L6;
        com.yy.base.logger.m.l("TeamGameProtocolHelper", "ImInviteCreateTeam:用户想信息为空", new Object[0]);
        return;
    L6:
        if (r4 != null) goto L9;
        com.yy.base.logger.m.l("TeamGameProtocolHelper", "imInviteCreateTeam:游戏信息为空", new Object[0]);
        return;
    L9:
        ImInviteCreateTeamReq.Builder r2 = new ImInviteCreateTeamReq.Builder();
        r2.game_id(r4.getGid()).team_template(Integer.valueOf(r5)).nick(r6.nick).sex(Integer.valueOf(r6.sex)).avatar(r6.avatar).target_uid(Long.valueOf(r7)).supported_tpls(r4.getMutiModeIdList()).game_ver(Long.valueOf(p1.P(r4.getModulerVer())));
        Header r8 = r.o().l("ikxd_pkgame_d");
        IKXDPkGameProto r10 = new IKXDPkGameProto.Builder().header(r8).uri(IKXDPKGameUri.kUriImInviteCreateTeamReq).im_invite_create_team_req(r2.build()).build();
        com.yy.base.logger.m.l("TeamGameProtocolHelper", "ImInviteCreateTeam:seqId:" + r8.seqid, new Object[0]);
        r.o().G(r10, new h(r9));
    }

    public static void e(@NonNull GameInfo r7, @NonNull int r8, @NonNull String r9, @NonNull TeamUserInfo r10, @NonNull long r11, com.yy.game.gamemodule.teamgame.teammatch.services.c r13) {
        if (r10 != null) goto L6;
        com.yy.base.logger.m.l("TeamGameProtocolHelper", "JoinTeam:用户想信息为空", new Object[0]);
        return;
    L6:
        if (r7 != null) goto L10;
        com.yy.base.logger.m.l("TeamGameProtocolHelper", "CreateTeam:游戏信息为空", new Object[0]);
        return;
    L10:
        if (TextUtils.isEmpty(r9) == false) goto L13;
        com.yy.base.logger.m.l("TeamGameProtocolHelper", "JoinTeam:teamId为空", new Object[0]);
        return;
    L13:
        String r2 = r10.getUserInfoKS().nick;
        String r4 = "";
        if (p1.E(r2) == false) goto L16;
        r2 = "";
    L16:
        String r3 = r10.getUserInfoKS().avatar;
        if (p1.E(r3) == true) goto L20;
        r4 = r3;
    L20:
        JoinTeamReq.Builder r5 = new JoinTeamReq.Builder();
        r5.avatar(r4).game_id(r7.gid).game_ver(Long.valueOf(p1.P(r7.getModulerVer()))).team_template(Integer.valueOf(r8)).invite_uid(Long.valueOf(r11)).nick(r2).sex(Integer.valueOf(r10.getUserInfoKS().sex)).team_id(r9).supported_tpls(r7.getMutiModeIdList());
        Header r12 = r.o().l("ikxd_pkgame_d");
        IKXDPkGameProto r14 = new IKXDPkGameProto.Builder().header(r12).uri(IKXDPKGameUri.kUriJoinTeamReq).join_team_req(r5.build()).build();
        com.yy.base.logger.m.l("TeamGameProtocolHelper", "JoinTeam:seqId:" + r12.seqid, new Object[0]);
        r.o().G(r14, new j(r13, r9, r8));
    }

    public static void f(String r6, com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.k r7) {
        if (TextUtils.isEmpty(r6) == false) goto L6;
        com.yy.base.logger.m.l("TeamGameProtocolHelper", "LeaveTeam:teamId为空", new Object[0]);
        return;
    L6:
        LeaveTeamReq r0 = new LeaveTeamReq.Builder().team_id(r6).build();
        Header r3 = r.o().l("ikxd_pkgame_d");
        IKXDPkGameProto r1 = new IKXDPkGameProto.Builder().header(r3).uri(IKXDPKGameUri.kUriLeaveTeamReq).leave_team_req(r0).build();
        com.yy.base.logger.m.l("TeamGameProtocolHelper", "LeaveTeam:seqId:" + r3.seqid, new Object[0]);
        r.o().G(r1, new k(r6, r7));
    }

    public static void g(String r3, com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.a r4) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamHeartbeat:teamId为空", new Object[0]);
        return;
    L6:
        TeamHeartbeatReq r0 = new TeamHeartbeatReq.Builder().team_id(r3).build();
        Header r1 = r.o().l("ikxd_pkgame_d");
        IKXDPkGameProto r2 = new IKXDPkGameProto.Builder().header(r1).uri(IKXDPKGameUri.kUriTeamHeartbeatReq).team_heartbeat_req(r0).build();
        r.o().G(r2, new d(r4, r3));
    }

    public static void h(com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.d r4) {
        TeamGetGameInfoReq r0 = new TeamGetGameInfoReq.Builder().build();
        Header r1 = r.o().l("ikxd_pkgame_d");
        IKXDPkGameProto r2 = new IKXDPkGameProto.Builder().header(r1).uri(IKXDPKGameUri.kUriTeamGetGameInfoReq).team_get_game_info_req(r0).build();
        com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamGetGameInfo:seqId:" + r1.seqid, new Object[0]);
        r.o().G(r2, new b(r4));
    }

    public static void i(com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.g r4) {
        TeamGetTeamInfoReq r0 = new TeamGetTeamInfoReq.Builder().build();
        Header r1 = r.o().l("ikxd_pkgame_d");
        IKXDPkGameProto r2 = new IKXDPkGameProto.Builder().header(r1).uri(IKXDPKGameUri.kUriTeamGetTeamInfoReq).team_get_team_info_req(r0).build();
        com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamGetTeamInfo:seqId:" + r1.seqid, new Object[0]);
        r.o().G(r2, new a(r4));
    }

    public static void j(String r6, boolean r7, long r8, int r10, long r11, GameInfo r13, com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.i r14) {
        if (TextUtils.isEmpty(r6) == false) goto L6;
        com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamImInviteAccept:teamId为空", new Object[0]);
        return;
    L6:
        TeamImInviteAcceptReq r12 = new TeamImInviteAcceptReq.Builder().team_id(r6).accept(Boolean.valueOf(r7)).invite_uid(Long.valueOf(r8)).team_template(Integer.valueOf(r10)).game_ver(Long.valueOf(r11)).supported_tpls(r13.getMutiModeIdList()).build();
        Header r15 = r.o().l("ikxd_pkgame_d");
        IKXDPkGameProto r16 = new IKXDPkGameProto.Builder().header(r15).uri(IKXDPKGameUri.kUriTeamImInviteAcceptReq).team_im_invite_accept_req(r12).build();
        com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamImInviteAccept:seqId:" + r15.seqid, new Object[0]);
        r.o().G(r16, new C0947c(r14, r8, r7, r6));
    }

    public static void k(String r12, GameInfo r13, int r14, boolean r15, boolean r16, com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.l r17) {
        if (TextUtils.isEmpty(r12) == false) goto L6;
        com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamMatch:请求的teamId为空", new Object[0]);
        return;
    L6:
        if (r13 != null) goto L9;
        com.yy.base.logger.m.l("TeamGameProtocolHelper", "CreateTeam:游戏信息为空", new Object[0]);
        return;
    L9:
        com.yy.hiyo.game.framework.report.metric.a.a = 0;
        long r7 = SystemClock.elapsedRealtime();
        TeamMatchReq r0 = new TeamMatchReq.Builder().team_id(r12).game_id(r13.gid).team_template(Integer.valueOf(r14)).b_start(Boolean.valueOf(r15)).is_gold(Boolean.valueOf(r16)).build();
        Header r1 = r.o().l("ikxd_pkgame_d");
        IKXDPkGameProto r2 = new IKXDPkGameProto.Builder().header(r1).uri(IKXDPKGameUri.kUriTeamMatchReq).team_match_req(r0).build();
        com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamMatch:seqId:" + r1.seqid, new Object[0]);
        r.o().G(r2, new l(r7, r15, r12, r17));
    }

    public static void l(String r6, com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.m r7) {
        if (TextUtils.isEmpty(r6) == false) goto L6;
        com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamMatchCancel:teamId为空", new Object[0]);
        return;
    L6:
        TeamMatchCancelReq r0 = new TeamMatchCancelReq.Builder().team_id(r6).build();
        Header r3 = r.o().l("ikxd_pkgame_d");
        IKXDPkGameProto r1 = new IKXDPkGameProto.Builder().header(r3).uri(IKXDPKGameUri.kUriTeamMatchCancelReq).team_match_cancel_req(r0).build();
        com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamMatchCancel:seqId:" + r3.seqid, new Object[0]);
        r.o().G(r1, new m(r7, r6));
    }

    public static void m(GameInfo r4, int r5, TeamUserInfo r6, String r7, int r8, q r9) {
        if (r6 != null) goto L6;
        com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamPlayAgain:用户想信息为空", new Object[0]);
        return;
    L6:
        if (r4 != null) goto L9;
        com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamPlayAgain:gameinfo信息为空", new Object[0]);
        return;
    L9:
        TeamPlayAgainReq r10 = new TeamPlayAgainReq.Builder().game_id(r4.getGid()).avatar(r6.getUserInfoKS().avatar).team_template(Integer.valueOf(r5)).nick(r6.getUserInfoKS().nick).room_id(r7).seat_number(Integer.valueOf(r8)).sex(Integer.valueOf(r6.getUserInfoKS().sex)).game_ver(Long.valueOf(p1.P(r4.getModulerVer()))).supported_tpls(r4.getMutiModeIdList()).build();
        Header r11 = r.o().l("ikxd_pkgame_d");
        IKXDPkGameProto r12 = new IKXDPkGameProto.Builder().header(r11).uri(IKXDPKGameUri.kUriTeamPlayAgainReq).team_play_again_req(r10).build();
        com.yy.base.logger.m.l("TeamGameProtocolHelper", "TeamPlayAgain:seqId:" + r11.seqid, new Object[0]);
        r.o().G(r12, new n(r9, r7, r4));
    }
}
