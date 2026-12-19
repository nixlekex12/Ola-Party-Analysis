package com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.teamBattle.ChallengeInfo;
import net.ihago.channel.srv.teamBattle.CreateTeamReq;
import net.ihago.channel.srv.teamBattle.CreateTeamRes;
import net.ihago.channel.srv.teamBattle.GetChannelTeamsReq;
import net.ihago.channel.srv.teamBattle.GetChannelTeamsRes;
import net.ihago.channel.srv.teamBattle.GetTeamGameFromReconnectReq;
import net.ihago.channel.srv.teamBattle.GetTeamGameFromReconnectRes;
import net.ihago.channel.srv.teamBattle.JoinTeamReq;
import net.ihago.channel.srv.teamBattle.JoinTeamRes;
import net.ihago.channel.srv.teamBattle.QuitTeamReq;
import net.ihago.channel.srv.teamBattle.QuitTeamRes;
import net.ihago.channel.srv.teamBattle.TeamInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class t {

    @NotNull
    public static final t a = null;
    private static final String b = null;

    public static final class a extends com.yy.hiyo.proto.callback.d<CreateTeamRes> {
        final /* synthetic */ com.yy.appbase.callback.b<CreateTeamRes> d;

        a(com.yy.appbase.callback.b<CreateTeamRes> r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, @Nullable String r4, int r5) {
            com.yy.base.featurelog.d.b(t.a(), "createTeam error,code:" + r5 + ",reason:" + r4, new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.featurelog.d.b(t.a(), "createTeam timeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(CreateTeamRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull CreateTeamRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            if (com.yy.hiyo.proto.r.u(r5) == false) goto L5;
            this.d.O1(r4, new Object[0]);
            com.yy.base.featurelog.d.b(t.a(), "createTeam():" + r4, new Object[0]);
            return;
        L5:
            com.yy.base.featurelog.d.a(t.a(), "createTeam onResponse Error, code:" + r5 + ", msg:" + r7, new Object[0]);
            com.yy.appbase.callback.b<CreateTeamRes> r6 = this.d;
            int r8 = (int) r5;
            if (r7 != null) goto L8;
            r7 = "";
        L8:
            r6.W8(r8, r7, new Object[0]);
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.d<GetChannelTeamsRes> {
        final /* synthetic */ i d;

        b(i r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, @Nullable String r4, int r5) {
            com.yy.base.featurelog.d.b(t.a(), "getAllTeams error,code:" + r5 + ",reason:" + r4, new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.featurelog.d.b(t.a(), "getAllTeams timeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetChannelTeamsRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetChannelTeamsRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            if (com.yy.hiyo.proto.r.u(r4) == false) goto L5;
            i r5 = this.d;
            List<TeamInfo> r7 = r3.teamInfos;
            Intrinsics.checkNotNullExpressionValue(r7, "message.teamInfos");
            List<ChallengeInfo> r8 = r3.clgInfos;
            Intrinsics.checkNotNullExpressionValue(r8, "message.clgInfos");
            r5.b(r7, r8);
            return;
        L5:
            com.yy.base.featurelog.d.a(t.a(), "getAllTeams onResponse Error, code:" + r4 + ", msg:" + r6, new Object[0]);
            i r9 = this.d;
            if (r6 != null) goto L8;
            r6 = "";
        L8:
            r9.a(r4, r6);
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.d<GetTeamGameFromReconnectRes> {
        final /* synthetic */ com.yy.appbase.callback.b<GetTeamGameFromReconnectRes> d;

        c(com.yy.appbase.callback.b<GetTeamGameFromReconnectRes> r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @Nullable String r3, int r4) {
            com.yy.base.featurelog.d.b(t.a(), "getTeamGameFromReconnect error:" + r3, new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.featurelog.d.b(t.a(), "getTeamGameFromReconnect timeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetTeamGameFromReconnectRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetTeamGameFromReconnectRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            super.l(r4, r5, r7);
            if (com.yy.hiyo.proto.r.u(r5) == false) goto L5;
            this.d.O1(r4, new Object[0]);
            return;
        L5:
            com.yy.base.logger.m.d(t.a(), "getTeamGameFromReconnect error,code:" + r5 + ",msg:" + r7, new Object[0]);
        }
    }

    public static final class d extends com.yy.hiyo.proto.callback.d<JoinTeamRes> {
        final /* synthetic */ com.yy.appbase.callback.b<JoinTeamRes> d;

        d(com.yy.appbase.callback.b<JoinTeamRes> r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, @Nullable String r4, int r5) {
            com.yy.base.featurelog.d.b(t.a(), "joinTeam error,code:" + r5 + ",reason:" + r4, new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.featurelog.d.b(t.a(), "joinTeam timeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(JoinTeamRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull JoinTeamRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            if (com.yy.hiyo.proto.r.u(r5) == false) goto L5;
            this.d.O1(r4, new Object[0]);
            return;
        L5:
            com.yy.base.featurelog.d.a(t.a(), "joinTeam onResponse Error, code:" + r5 + ", msg:" + r7, new Object[0]);
            com.yy.appbase.callback.b<JoinTeamRes> r6 = this.d;
            int r8 = (int) r5;
            if (r7 != null) goto L8;
            r7 = "";
        L8:
            r6.W8(r8, r7, new Object[0]);
        }
    }

    public static final class e extends com.yy.hiyo.proto.callback.d<QuitTeamRes> {
        final /* synthetic */ com.yy.appbase.callback.b<QuitTeamRes> d;

        e(com.yy.appbase.callback.b<QuitTeamRes> r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, @Nullable String r4, int r5) {
            com.yy.base.featurelog.d.b(t.a(), "quitTeam error,code:" + r5 + ",reason:" + r4, new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.featurelog.d.b(t.a(), "quitTeam timeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(QuitTeamRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull QuitTeamRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            if (com.yy.hiyo.proto.r.u(r5) == false) goto L5;
            this.d.O1(r4, new Object[0]);
            return;
        L5:
            com.yy.base.featurelog.d.a(t.a(), "quitTeam onResponse Error, code:" + r5 + ", msg:" + r7, new Object[0]);
            com.yy.appbase.callback.b<QuitTeamRes> r6 = this.d;
            int r8 = (int) r5;
            if (r7 != null) goto L8;
            r7 = "";
        L8:
            r6.W8(r8, r7, new Object[0]);
        }
    }

    static {
        t r0 = new t();
        a = r0;
        b = r0.getClass().getSimpleName();
    }

    private t() {
    }

    public static final /* synthetic */ String a() {
        return b;
    }

    public void b(long r2, @NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull String r7, int r8, @NotNull com.yy.appbase.callback.b<CreateTeamRes> r9) {
        Intrinsics.checkNotNullParameter(r4, "gameId");
        Intrinsics.checkNotNullParameter(r5, "gameName");
        Intrinsics.checkNotNullParameter(r6, "iconUrl");
        Intrinsics.checkNotNullParameter(r7, "cid");
        Intrinsics.checkNotNullParameter(r9, "callback");
        CreateTeamReq r3 = new CreateTeamReq.Builder().uid(Long.valueOf(r2)).gameID(r4).cid(r7).template(Integer.valueOf(r8)).gameName(r5).icon(r6).build();
        Intrinsics.checkNotNullExpressionValue(r3, "Builder().uid(uid).gameI…me).icon(iconUrl).build()");
        com.yy.hiyo.proto.r.o().M(r3, new a(r9));
    }

    public void c(@NotNull String r3, @NotNull i r4) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r4, "callback");
        GetChannelTeamsReq r5 = new GetChannelTeamsReq.Builder().cid(r3).build();
        Intrinsics.checkNotNullExpressionValue(r5, "Builder().cid(channelId).build()");
        com.yy.hiyo.proto.r.o().M(r5, new b(r4));
    }

    public final void d(@NotNull String r3, @NotNull com.yy.appbase.callback.b<GetTeamGameFromReconnectRes> r4) {
        Intrinsics.checkNotNullParameter(r3, "gameId");
        Intrinsics.checkNotNullParameter(r4, "callback");
        GetTeamGameFromReconnectReq r5 = new GetTeamGameFromReconnectReq.Builder().gameId(r3).build();
        com.yy.hiyo.proto.r.o().M(r5, new c(r4));
    }

    public void e(long r2, @NotNull String r4, @NotNull String r5, @NotNull com.yy.appbase.callback.b<JoinTeamRes> r6) {
        Intrinsics.checkNotNullParameter(r4, "teamId");
        Intrinsics.checkNotNullParameter(r5, "cid");
        Intrinsics.checkNotNullParameter(r6, "callback");
        JoinTeamReq r3 = new JoinTeamReq.Builder().uid(Long.valueOf(r2)).teamID(r4).cid(r5).build();
        Intrinsics.checkNotNullExpressionValue(r3, "Builder().uid(uid).teamID(teamId).cid(cid).build()");
        com.yy.hiyo.proto.r.o().M(r3, new d(r6));
    }

    public void f(long r2, @NotNull String r4, @NotNull String r5, @NotNull com.yy.appbase.callback.b<QuitTeamRes> r6) {
        Intrinsics.checkNotNullParameter(r4, "teamId");
        Intrinsics.checkNotNullParameter(r5, "cid");
        Intrinsics.checkNotNullParameter(r6, "callback");
        QuitTeamReq r3 = new QuitTeamReq.Builder().uid(Long.valueOf(r2)).teamID(r4).cid(r5).build();
        Intrinsics.checkNotNullExpressionValue(r3, "Builder().uid(uid).teamID(teamId).cid(cid).build()");
        com.yy.hiyo.proto.r.o().M(r3, new e(r6));
    }
}
