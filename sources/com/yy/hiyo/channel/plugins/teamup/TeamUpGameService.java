package com.yy.hiyo.channel.plugins.teamup;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.dialog.k0;
import com.yy.appbase.unifyconfig.config.sb;
import com.yy.base.taskexecutor.job.SingleErrorException;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.base.bean.FinishTeamUpCardMsg;
import com.yy.hiyo.channel.base.bean.GameFiledBean;
import com.yy.hiyo.channel.base.bean.TeamUpCardItemList;
import com.yy.hiyo.channel.base.bean.TeamUpGameData;
import com.yy.hiyo.channel.base.bean.TeamUpGameInfoBean;
import com.yy.hiyo.channel.base.bean.TeamUpGidRank;
import com.yy.hiyo.channel.base.bean.TeamUpRank;
import com.yy.hiyo.channel.base.bean.TeamUpSeatConfig;
import com.yy.hiyo.channel.base.bean.TeamUpUserConfig;
import com.yy.hiyo.channel.base.bean.a2;
import com.yy.hiyo.channel.base.bean.b2;
import com.yy.hiyo.channel.base.bean.c2;
import com.yy.hiyo.channel.base.bean.z1;
import com.yy.hiyo.channel.base.service.ITeamUpGameProfileService;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.hiyo.channel.plugins.teamup.profile.TeamUpGamePresenter;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.webservice.event.JsEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import net.ihago.room.srv.teamupmatch.BatchGetGameInfosReq;
import net.ihago.room.srv.teamupmatch.BatchGetGameInfosRes;
import net.ihago.room.srv.teamupmatch.ConveneReq;
import net.ihago.room.srv.teamupmatch.ConveneRes;
import net.ihago.room.srv.teamupmatch.ConveneStatus;
import net.ihago.room.srv.teamupmatch.DelGameInfoReq;
import net.ihago.room.srv.teamupmatch.DelGameInfoRes;
import net.ihago.room.srv.teamupmatch.DismissTeamReq;
import net.ihago.room.srv.teamupmatch.DismissTeamRes;
import net.ihago.room.srv.teamupmatch.FinishTeamReq;
import net.ihago.room.srv.teamupmatch.FinishTeamRes;
import net.ihago.room.srv.teamupmatch.GameConfig;
import net.ihago.room.srv.teamupmatch.GameFieldValue;
import net.ihago.room.srv.teamupmatch.GameInfo;
import net.ihago.room.srv.teamupmatch.GameInfos;
import net.ihago.room.srv.teamupmatch.GetConveneInfoReq;
import net.ihago.room.srv.teamupmatch.GetGameConfigReq;
import net.ihago.room.srv.teamupmatch.GetGameConfigRes;
import net.ihago.room.srv.teamupmatch.GetGameConveneConfigReq;
import net.ihago.room.srv.teamupmatch.GetGameConveneConfigRes;
import net.ihago.room.srv.teamupmatch.GetTeamsReq;
import net.ihago.room.srv.teamupmatch.GetTeamsRes;
import net.ihago.room.srv.teamupmatch.GetUserOptionRes;
import net.ihago.room.srv.teamupmatch.JoinTeamReq;
import net.ihago.room.srv.teamupmatch.JoinTeamRes;
import net.ihago.room.srv.teamupmatch.LeaveTeamReq;
import net.ihago.room.srv.teamupmatch.LeaveTeamRes;
import net.ihago.room.srv.teamupmatch.SummonTeamReq;
import net.ihago.room.srv.teamupmatch.SummonTeamRes;
import net.ihago.room.srv.teamupmatch.Team;
import net.ihago.room.srv.teamupmatch.TeamNotify;
import net.ihago.room.srv.teamupmatch.UpdateTeamReq;
import net.ihago.room.srv.teamupmatch.UpdateTeamRes;
import net.ihago.room.srv.teamupmatch.Uri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class TeamUpGameService implements m1 {

    @NotNull
    private static final a n = null;

    @Nullable
    private com.yy.hiyo.channel.plugins.teamup.profile.view.q a;

    @Nullable
    private com.yy.framework.core.ui.dialog.frame.h b;

    @NotNull
    private final kotlin.j c;

    @NotNull
    private final com.yy.framework.core.t d;

    @NotNull
    private final com.yy.framework.core.t f;

    @NotNull
    private final kotlin.j g;

    @NotNull
    private final Object h;

    @NotNull
    private final com.yy.hiyo.proto.callback.f<TeamNotify> i;

    @NotNull
    private final Object j;

    @NotNull
    private final TeamUpUserConfig k;

    @NotNull
    private final com.yy.framework.core.t l;

    @NotNull
    private final Set<com.yy.framework.core.t> m;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<SummonTeamRes> {
        final /* synthetic */ long g;
        final /* synthetic */ TeamUpGameService h;

        b(long r1, TeamUpGameService r3) {
            this.g = r1;
            this.h = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SummonTeamRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r5, int r6) {
            Intrinsics.checkNotNullParameter(r5, "reason");
            super.u(r5, r6);
            com.yy.yylite.commonbase.hiido.i.I("teamup/createTeamUpCard", SystemClock.uptimeMillis() - this.g, String.valueOf(r6));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SummonTeamRes) r1, r2, r4);
        }

        public void x(@NotNull SummonTeamRes r8, long r9, @NotNull String r11) {
            Intrinsics.checkNotNullParameter(r8, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.MessageBody.MSG);
            super.w(r8, r9, r11);
            com.yy.base.logger.m.l("TeamUpGameService", "createTeamUpCard onResponse code:" + r9 + " msg:" + r11, new Object[0]);
            if (q(r9) == false) goto L5;
        L8:
            long r3 = SystemClock.uptimeMillis() - this.g;
            String r10 = "0";
        L9:
            com.yy.yylite.commonbase.hiido.i.I("teamup/createTeamUpCard", r3, r10);
            if (r9 != 4001) goto L13;
            TeamUpGameService.D0(this.h, false, 1, null);
            return;
        L13:
            return;
        L5:
            if (r9 == 4001) goto L8;
            r3 = SystemClock.uptimeMillis() - this.g;
            r10 = String.valueOf(r9);
            goto L9
        }
    }

    @SourceDebugExtension
    public static final class c extends com.yy.hiyo.proto.callback.k<DelGameInfoRes> {
        final /* synthetic */ TeamUpGameService g;
        final /* synthetic */ String h;

        c(TeamUpGameService r1, String r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((DelGameInfoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            super.u(r3, r4);
            com.yy.base.logger.m.d("TeamUpGameService", "deleteGameCardInfoList onError code: %d, reason: %s", new Object[]{Integer.valueOf(r4), r3});
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((DelGameInfoRes) r1, r2, r4);
        }

        public void x(@NotNull DelGameInfoRes r3, long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
            super.w(r3, r4, r6);
            com.yy.base.logger.m.l("TeamUpGameService", "deleteGameCardInfoList onResponse code:" + r4 + " msg:" + r6, new Object[0]);
            if (q(r4) == false) goto L55;
            List<TeamUpGameInfoBean> r5 = TeamUpGameService.q(this.g).getGameInfoMap().get(Long.valueOf(com.yy.appbase.account.b.n()));
            if (r5 == null) goto L12;
            String r7 = this.h;
            ArrayList r8 = new ArrayList();
            Iterator<T> r9 = r5.iterator();
        L8:
            if (r9.hasNext() == false) goto L13;
            Object r0 = r9.next();
            if (Intrinsics.c(((TeamUpGameInfoBean) r0).getGid(), r7) == false) goto L8;
            r8.add(r0);
        L13:
            if (r8 != null) goto L15;
        L18:
            boolean r10 = true;
        L19:
            if (r10 == true) goto L23;
            List<TeamUpGameInfoBean> r11 = TeamUpGameService.q(this.g).getGameInfoMap().get(Long.valueOf(com.yy.appbase.account.b.n()));
            if (r11 == null) goto L23;
            Intrinsics.e(r8);
            r11.remove(r8.get(0));
        L23:
            com.yy.base.event.kvo.list.a<TeamUpGameInfoBean> r12 = TeamUpGameService.q(this.g).getGameInfoList();
            String r13 = this.h;
            ArrayList r14 = new ArrayList();
            Iterator<TeamUpGameInfoBean> r15 = r12.iterator();
        L25:
            if (r15.hasNext() == false) goto L30;
            TeamUpGameInfoBean r1 = r15.next();
            if (Intrinsics.c(r1.getGid(), r13) == false) goto L25;
            r14.add(r1);
            goto L25
        L30:
            if (r14.isEmpty() == true) goto L32;
            TeamUpGameService.q(this.g).getGameInfoList().remove(r14.get(0));
        L32:
            List<a2> r16 = TeamUpGameService.q(this.g).getGameConfigMap().get(this.h);
            if (r16 == null) goto L41;
            Iterator<T> r17 = r16.iterator();
        L36:
            if (r17.hasNext() == false) goto L41;
            a2 r18 = (a2) r17.next();
            r18.f("");
            Iterator<T> r19 = r18.b().iterator();
        L39:
            if (r19.hasNext() == false) goto L36;
            ((b2) r19.next()).f(false);
        L41:
            ToastUtils.m(com.yy.base.g.b, R.string.tip_game_card_delete_toast, 0);
            return;
        L15:
            if (r8.isEmpty() == true) goto L18;
            r10 = false;
            goto L19
        L12:
            r8 = null;
            goto L13
        }
    }

    public static final class d extends com.yy.hiyo.proto.callback.k<DismissTeamRes> {
        d() {
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((DismissTeamRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "reason");
            super.u(r2, r3);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((DismissTeamRes) r1, r2, r4);
        }

        public void x(@NotNull DismissTeamRes r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
            super.w(r2, r3, r5);
            com.yy.base.logger.m.l("TeamUpGameService", "deleteGameCardInfoList onResponse code:" + r3 + " msg:" + r5, new Object[0]);
            q(r3);
        }
    }

    public static final class e implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ TeamUpGameService a;
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> b;

        e(TeamUpGameService r1, com.yy.appbase.callback.b<Boolean> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r4, @Nullable String r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            com.yy.appbase.callback.b<Boolean> r0 = this.b;
            if (r0 == null) goto L6;
            r0.W8(r4, r5, new Object[]{r6});
            return;
        }

        public void a(@Nullable Boolean r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            this.a.qg(com.yy.appbase.account.b.n(), this.b);
        }
    }

    @SourceDebugExtension
    public static final class f extends com.yy.hiyo.proto.callback.k<GetTeamsRes> {
        final /* synthetic */ TeamUpGameService g;
        final /* synthetic */ long h;
        final /* synthetic */ TeamUpCardItemList i;

        f(TeamUpGameService r1, long r2, TeamUpCardItemList r4) {
            this.g = r1;
            this.h = r2;
            this.i = r4;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetTeamsRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r5, int r6) {
            Intrinsics.checkNotNullParameter(r5, "reason");
            super.u(r5, r6);
            this.g.a().setCompletedFetchCardList(true);
            com.yy.yylite.commonbase.hiido.i.I("teamup/getTeamUpCard", SystemClock.uptimeMillis() - this.h, String.valueOf(r6));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetTeamsRes) r1, r2, r4);
        }

        public void x(@NotNull GetTeamsRes r5, long r6, @NotNull String r8) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.MessageBody.MSG);
            super.w(r5, r6, r8);
            com.yy.base.logger.m.l("TeamUpGameService", "fetchTeamUpCardList onResponse code:" + r6 + " msg:" + r8, new Object[0]);
            if (q(r6) == false) goto L18;
            ArrayList r9 = new ArrayList();
            List<Team> r7 = r5.teams;
            if (r7 == null) goto L10;
            TeamUpGameService r0 = this.g;
            Iterator<T> r10 = r7.iterator();
        L8:
            if (r10.hasNext() == false) goto L10;
            Team r1 = (Team) r10.next();
            Intrinsics.checkNotNullExpressionValue(r1, "it");
            r9.add(TeamUpGameService.v(r0, r1));
        L10:
            Object r11 = TeamUpGameService.p(this.g);
            TeamUpCardItemList r2 = this.i;
            monitor-enter(r11);
            r2.getSourceInfoList().clear();     // Catch: Throwable -> L15
            r2.getSourceInfoList().addAll(r9);     // Catch: Throwable -> L15
            r2.getGameInfoList().clear();     // Catch: Throwable -> L15
            r2.getGameInfoList().addAll(r9);     // Catch: Throwable -> L15
            monitor-exit(r11);
        L15:
            th = move-exception;
            throw th;
        L18:
            this.g.a().setCompletedFetchCardList(true);
            com.yy.yylite.commonbase.hiido.i.I("teamup/getTeamUpCard", SystemClock.uptimeMillis() - this.h, String.valueOf(r6));
        }
    }

    public static final class g extends com.yy.hiyo.proto.callback.k<FinishTeamRes> {
        final /* synthetic */ long g;

        g(long r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((FinishTeamRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r5, int r6) {
            Intrinsics.checkNotNullParameter(r5, "reason");
            super.u(r5, r6);
            com.yy.yylite.commonbase.hiido.i.I("teamup/finishTeamUpCard", SystemClock.uptimeMillis() - this.g, String.valueOf(r6));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((FinishTeamRes) r1, r2, r4);
        }

        public void x(@NotNull FinishTeamRes r5, long r6, @NotNull String r8) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.MessageBody.MSG);
            super.w(r5, r6, r8);
            com.yy.base.logger.m.l("TeamUpGameService", "finishCompletedTeamUp onResponse code:" + r6 + " msg:" + r8, new Object[0]);
            q(r6);
            com.yy.yylite.commonbase.hiido.i.I("teamup/finishTeamUpCard", SystemClock.uptimeMillis() - this.g, String.valueOf(r6));
        }
    }

    @SourceDebugExtension
    public static final class h extends com.yy.hiyo.proto.callback.k<BatchGetGameInfosRes> {
        final /* synthetic */ TeamUpGameService g;
        final /* synthetic */ long h;
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> i;

        h(TeamUpGameService r1, long r2, com.yy.appbase.callback.b<Boolean> r4) {
            this.g = r1;
            this.h = r2;
            this.i = r4;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((BatchGetGameInfosRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r5, int r6) {
            Intrinsics.checkNotNullParameter(r5, "reason");
            com.yy.appbase.callback.b<Boolean> r0 = this.i;
            if (r0 == null) goto L5;
            r0.O1(Boolean.FALSE, new Object[0]);
        L5:
            super.u(r5, r6);
            com.yy.base.logger.m.d("TeamUpGameService", "getGameConfig onError code: %d, reason: %s", new Object[]{Integer.valueOf(r6), r5});
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((BatchGetGameInfosRes) r1, r2, r4);
        }

        public void x(@NotNull BatchGetGameInfosRes r11, long r12, @NotNull String r14) {
            Intrinsics.checkNotNullParameter(r11, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r14, RemoteMessageConst.MessageBody.MSG);
            super.w(r11, r12, r14);
            com.yy.base.logger.m.l("TeamUpGameService", "getGameCardInfo onResponse code:" + r12 + " msg:" + r14, new Object[0]);
            if (q(r12) == false) goto L30;
            TeamUpGameService.q(this.g).getGameInfoMap().clear();
            TeamUpGameService.q(this.g).getGameInfoList().clear();
            Map<Long, GameInfos> r13 = r11.infos;
            if (r13 == null) goto L27;
            Intrinsics.checkNotNullExpressionValue(r13, "message.infos");
            TeamUpGameService r15 = this.g;
            long r8 = this.h;
            Iterator<Map.Entry<Long, GameInfos>> r16 = r13.entrySet().iterator();
        L8:
            if (r16.hasNext() == false) goto L20;
            Map.Entry<Long, GameInfos> r17 = r16.next();
            List<GameInfo> r1 = r17.getValue().infos;
            Intrinsics.checkNotNullExpressionValue(r1, "it.value.infos");
            List<TeamUpGameInfoBean> r2 = r15.u0(r1);
            Map<Long, List<TeamUpGameInfoBean>> r3 = TeamUpGameService.q(r15).getGameInfoMap();
            Long r4 = r17.getKey();
            Intrinsics.checkNotNullExpressionValue(r4, "it.key");
            r3.put(r4, r2);
            Long r5 = r17.getKey();
            long r6 = com.yy.appbase.account.b.n();
            if (r5 != null) goto L13;
        L15:
            List<GameInfo> r18 = r17.getValue().infos;
            Intrinsics.checkNotNullExpressionValue(r18, "it.value.infos");
            Iterator<T> r19 = r18.iterator();
        L17:
            if (r19.hasNext() == false) goto L8;
            String r7 = ((GameInfo) r19.next()).gid;
            Intrinsics.checkNotNullExpressionValue(r7, "gameInfo.gid");
            TeamUpGameService.N(r15, r8, r7, null, 4, null);
            goto L17
        L13:
            if (r5.longValue() != r6) goto L15;
            TeamUpGameService.q(r15).getGameInfoList().addAll(r2);
            TeamUpGameService.D(r15, r2, false, 2, null);
            goto L15
        L20:
            if (r11.infos.containsKey(Long.valueOf(this.h)) == false) goto L24;
            com.yy.appbase.callback.b<Boolean> r110 = this.i;
            if (r110 == null) goto L36;
            r110.O1(Boolean.TRUE, new Object[0]);
            return;
        L36:
            return;
        L24:
            com.yy.appbase.callback.b<Boolean> r111 = this.i;
            if (r111 == null) goto L38;
            r111.O1(Boolean.FALSE, new Object[0]);
            return;
        L38:
            return;
        L27:
            com.yy.appbase.callback.b<Boolean> r112 = this.i;
            if (r112 == null) goto L40;
            r112.O1(Boolean.FALSE, new Object[0]);
            return;
        L40:
            return;
        L30:
            com.yy.appbase.callback.b<Boolean> r113 = this.i;
            if (r113 == null) goto L42;
            r113.O1(Boolean.FALSE, new Object[0]);
            return;
        }
    }

    @SourceDebugExtension
    public static final class i extends com.yy.hiyo.proto.callback.k<GetGameConfigRes> {
        final /* synthetic */ TeamUpGameService g;
        final /* synthetic */ String h;
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> i;

        i(TeamUpGameService r1, String r2, com.yy.appbase.callback.b<Boolean> r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetGameConfigRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r5, int r6) {
            Intrinsics.checkNotNullParameter(r5, "reason");
            super.u(r5, r6);
            com.yy.appbase.callback.b<Boolean> r0 = this.i;
            if (r0 == null) goto L5;
            r0.O1(Boolean.FALSE, new Object[0]);
        L5:
            com.yy.base.logger.m.d("TeamUpGameService", "getGameConfig onError code: %d, reason: %s", new Object[]{Integer.valueOf(r6), r5});
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetGameConfigRes) r1, r2, r4);
        }

        public void x(@NotNull GetGameConfigRes r5, long r6, @NotNull String r8) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.MessageBody.MSG);
            super.w(r5, r6, r8);
            com.yy.base.logger.m.l("TeamUpGameService", "getGameConfig onResponse code:" + r6 + " msg:" + r8, new Object[0]);
            if (q(r6) == false) goto L13;
            ArrayList r7 = new ArrayList();
            List<GameConfig.FieldConfig> r9 = r5.config.fields;
            if (r9 == null) goto L10;
            TeamUpGameService r10 = this.g;
            String r1 = this.h;
            Iterator<T> r11 = r9.iterator();
        L8:
            if (r11.hasNext() == false) goto L10;
            GameConfig.FieldConfig r2 = (GameConfig.FieldConfig) r11.next();
            Intrinsics.checkNotNullExpressionValue(r2, "it");
            r7.add(TeamUpGameService.x(r10, r2, r1, r5.field_icons));
        L10:
            Map<String, List<a2>> r12 = TeamUpGameService.q(this.g).getGameConfigMap();
            String r13 = this.h;
            Intrinsics.e(r13);
            r12.put(r13, r7);
            Map<String, String> r14 = TeamUpGameService.q(this.g).getGameConfigBgMap();
            String r15 = this.h;
            String r16 = r5.config.background;
            Intrinsics.checkNotNullExpressionValue(r16, "message.config.background");
            r14.put(r15, r16);
            this.g.H();
            TeamUpGameService.q(this.g).setValue("kvo_select_team_up_game_gid", this.h);
            com.yy.appbase.callback.b<Boolean> r17 = this.i;
            if (r17 == null) goto L18;
            r17.O1(Boolean.TRUE, new Object[0]);
            return;
        L18:
            return;
        L13:
            com.yy.appbase.callback.b<Boolean> r18 = this.i;
            if (r18 == null) goto L20;
            r18.O1(Boolean.FALSE, new Object[0]);
            return;
        }
    }

    public static final class j implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ TeamUpGameService a;
        final /* synthetic */ long b;
        final /* synthetic */ String c;
        final /* synthetic */ TeamUpRank d;

        j(TeamUpGameService r1, long r2, String r4, TeamUpRank r5) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable Boolean r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            if (Intrinsics.c(r4, Boolean.TRUE) == false) goto L6;
            TeamUpGameService.t(this.a, this.b, this.c, this.d);
            return;
        }
    }

    @SourceDebugExtension
    public static final class k extends com.yy.hiyo.proto.callback.k<GetGameConveneConfigRes> {
        final /* synthetic */ TeamUpGameService g;
        final /* synthetic */ String h;
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> i;
        final /* synthetic */ long j;

        k(TeamUpGameService r1, String r2, com.yy.appbase.callback.b<Boolean> r3, long r4) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
            this.j = r4;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetGameConveneConfigRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r5, int r6) {
            Intrinsics.checkNotNullParameter(r5, "reason");
            super.u(r5, r6);
            com.yy.appbase.callback.b<Boolean> r0 = this.i;
            if (r0 == null) goto L5;
            r0.W8(r6, r5, new Object[0]);
        L5:
            com.yy.base.logger.m.d("TeamUpGameService", "getGameMatchConfig onError code: %d, reason: %s", new Object[]{Integer.valueOf(r6), r5});
            com.yy.yylite.commonbase.hiido.i.I("teamup/matchConfig", SystemClock.uptimeMillis() - this.j, String.valueOf(r6));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetGameConveneConfigRes) r1, r2, r4);
        }

        public void x(@NotNull GetGameConveneConfigRes r9, long r10, @NotNull String r12) {
            Intrinsics.checkNotNullParameter(r9, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.MessageBody.MSG);
            super.w(r9, r10, r12);
            com.yy.base.logger.m.l("TeamUpGameService", "getGameMatchConfig onResponse code:" + r10 + " msg:" + r12, new Object[0]);
            if (q(r10) == false) goto L18;
            ArrayList r13 = new ArrayList();
            List<GameConfig.FieldConfig> r11 = r9.config.fields;
            if (r11 == null) goto L11;
            TeamUpGameService r0 = this.g;
            Iterator<T> r14 = r11.iterator();
        L8:
            if (r14.hasNext() == false) goto L11;
            GameConfig.FieldConfig r3 = (GameConfig.FieldConfig) r14.next();
            Intrinsics.checkNotNullExpressionValue(r3, "it");
            r13.add(TeamUpGameService.n0(r0, r3, null, null, 6, null));
        L11:
            if ((!r13.isEmpty()) == false) goto L15;
            Map<String, List<a2>> r15 = TeamUpGameService.q(this.g).getMatchConfigMap();
            String r1 = this.h;
            Intrinsics.e(r1);
            r15.put(r1, r13);
            this.g.E();
            TeamUpGameService.q(this.g).setValue("kvo_get_game_match_gid", this.h);
            com.yy.appbase.callback.b<Boolean> r16 = this.i;
            if (r16 == null) goto L21;
            r16.O1(Boolean.TRUE, new Object[0]);
        L21:
            com.yy.yylite.commonbase.hiido.i.I("teamup/matchConfig", SystemClock.uptimeMillis() - this.j, String.valueOf(r10));
            return;
        L15:
            com.yy.appbase.callback.b<Boolean> r17 = this.i;
            if (r17 == null) goto L21;
            r17.O1(Boolean.FALSE, new Object[0]);
            goto L21
        L18:
            com.yy.appbase.callback.b<Boolean> r18 = this.i;
            if (r18 == null) goto L21;
            r18.W8((int) r10, r12, new Object[0]);
            goto L21
        }
    }

    public static final class l implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ TeamUpGameService a;
        final /* synthetic */ GameInfo b;
        final /* synthetic */ com.yy.appbase.callback.b<List<String>> c;

        l(TeamUpGameService r1, GameInfo r2, com.yy.appbase.callback.b<List<String>> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            com.yy.appbase.callback.b<List<String>> r4 = this.c;
            if (r4 == null) goto L6;
            r4.O1(kotlin.collections.r.m(), new Object[0]);
            return;
        }

        public void a(@Nullable Boolean r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            if (Intrinsics.c(r3, Boolean.TRUE) == false) goto L7;
            TeamUpGameInfoBean r5 = this.a.t0(this.b);
            com.yy.appbase.callback.b<List<String>> r0 = this.c;
            if (r0 == null) goto L11;
            r0.O1(this.a.T(r5), new Object[0]);
            return;
        L11:
            return;
        L7:
            com.yy.appbase.callback.b<List<String>> r6 = this.c;
            if (r6 == null) goto L13;
            r6.O1(kotlin.collections.r.m(), new Object[0]);
            return;
        }
    }

    public static final class m extends com.yy.hiyo.proto.callback.k<JoinTeamRes> {
        final /* synthetic */ long g;
        final /* synthetic */ TeamUpGameService h;

        m(long r1, TeamUpGameService r3) {
            this.g = r1;
            this.h = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((JoinTeamRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r5, int r6) {
            Intrinsics.checkNotNullParameter(r5, "reason");
            super.u(r5, r6);
            com.yy.yylite.commonbase.hiido.i.I("teamup/joinTeamUpCard", SystemClock.uptimeMillis() - this.g, String.valueOf(r6));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((JoinTeamRes) r1, r2, r4);
        }

        public void x(@NotNull JoinTeamRes r7, long r8, @NotNull String r10) {
            Intrinsics.checkNotNullParameter(r7, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.MessageBody.MSG);
            super.w(r7, r8, r10);
            com.yy.base.logger.m.l("TeamUpGameService", "joinTeamUpCard onResponse code:" + r8 + " msg:" + r10, new Object[0]);
            if (q(r8) == false) goto L5;
        L8:
            long r2 = SystemClock.uptimeMillis() - this.g;
            String r9 = "0";
        L9:
            com.yy.yylite.commonbase.hiido.i.I("teamup/joinTeamUpCard", r2, r9);
            if (r8 != 4001) goto L13;
            this.h.C0(true);
            return;
        L13:
            return;
        L5:
            if (r8 == 4001) goto L8;
            r2 = SystemClock.uptimeMillis() - this.g;
            r9 = String.valueOf(r8);
            goto L9
        }
    }

    public static final class n extends com.yy.hiyo.proto.callback.k<LeaveTeamRes> {
        n() {
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((LeaveTeamRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "reason");
            super.u(r2, r3);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((LeaveTeamRes) r1, r2, r4);
        }

        public void x(@NotNull LeaveTeamRes r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
            super.w(r2, r3, r5);
            com.yy.base.logger.m.l("TeamUpGameService", "leaveTeamUpCard onResponse code:" + r3 + " msg:" + r5, new Object[0]);
            q(r3);
        }
    }

    public static final class o implements com.yy.hiyo.proto.callback.f<TeamNotify> {
        final /* synthetic */ TeamUpGameService a;

        o(TeamUpGameService r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull TeamNotify r5) {
            Intrinsics.checkNotNullParameter(r5, "notify");
            Integer r0 = r5.uri;
            int r1 = Uri.UriSummon.getValue();
            if (r0 != null) goto L6;
        L9:
            int r2 = Uri.UriDismiss.getValue();
            if (r0 != null) goto L13;
        L15:
            int r3 = Uri.UriFinish.getValue();
            if (r0 != null) goto L19;
        L21:
            int r4 = Uri.UriJoin.getValue();
            if (r0 != null) goto L25;
        L27:
            int r6 = Uri.UriLeave.getValue();
            if (r0 != null) goto L31;
        L33:
            int r7 = Uri.UriUpdate.getValue();
            if (r0 != null) goto L37;
            return;
        L37:
            if (r0.intValue() != r7) goto L41;
            TeamUpGameService r8 = this.a;
            String r9 = r5.update_team_notify.team.from_cid;
            Intrinsics.checkNotNullExpressionValue(r9, "notify.update_team_notify.team.from_cid");
            List<Team> r10 = r5.update_team_notify.team_list;
            String r11 = "notify.update_team_notify.team_list";
        L8:
            Intrinsics.checkNotNullExpressionValue(r10, r11);
            TeamUpGameService.A(r8, r9, r10);
            return;
        L41:
            return;
        L31:
            if (r0.intValue() != r6) goto L33;
            r8 = this.a;
            r9 = r5.leave_notify.team.from_cid;
            Intrinsics.checkNotNullExpressionValue(r9, "notify.leave_notify.team.from_cid");
            r10 = r5.leave_notify.team_list;
            r11 = "notify.leave_notify.team_list";
            goto L8
        L25:
            if (r0.intValue() != r4) goto L27;
            r8 = this.a;
            r9 = r5.join_notify.team.from_cid;
            Intrinsics.checkNotNullExpressionValue(r9, "notify.join_notify.team.from_cid");
            r10 = r5.join_notify.team_list;
            r11 = "notify.join_notify.team_list";
            goto L8
        L19:
            if (r0.intValue() != r3) goto L21;
            TeamUpGameService r12 = this.a;
            String r13 = r5.finish_notify.team.from_cid;
            Intrinsics.checkNotNullExpressionValue(r13, "notify.finish_notify.team.from_cid");
            List<Team> r14 = r5.finish_notify.team_list;
            Intrinsics.checkNotNullExpressionValue(r14, "notify.finish_notify.team_list");
            TeamUpGameService.A(r12, r13, r14);
            FinishTeamUpCardMsg r15 = new FinishTeamUpCardMsg();
            Long r16 = r5.finish_notify.from_uid;
            Intrinsics.checkNotNullExpressionValue(r16, "notify.finish_notify.from_uid");
            r15.setFromUid(r16.longValue());
            r15.setMeJoin(r5.finish_notify.team.seat_users.contains(Long.valueOf(com.yy.appbase.account.b.n())));
            String r17 = r5.finish_notify.team.gid;
            Intrinsics.checkNotNullExpressionValue(r17, "notify.finish_notify.team.gid");
            r15.setGid(r17);
            String r18 = r5.finish_notify.team.title;
            Intrinsics.checkNotNullExpressionValue(r18, "notify.finish_notify.team.title");
            r15.setTeamTitle(r18);
            TeamUpGameService r19 = this.a;
            GameInfo r20 = r5.finish_notify.team.convene_info;
            Intrinsics.checkNotNullExpressionValue(r20, "notify.finish_notify.team.convene_info");
            r15.setTeamMatchInfo(TeamUpGameService.y(r19, r20));
            List<Long> r21 = r15.getSeatList();
            List<Long> r22 = r5.finish_notify.team.seat_users;
            Intrinsics.checkNotNullExpressionValue(r22, "notify.finish_notify.team.seat_users");
            r21.addAll(r22);
            String r23 = r5.finish_notify.cid;
            Intrinsics.checkNotNullExpressionValue(r23, "notify.finish_notify.cid");
            r15.setCid(r23);
            this.a.a().setFinishTeamUpCardMsg(r15);
            return;
        L13:
            if (r0.intValue() != r2) goto L15;
            r8 = this.a;
            r9 = r5.dismiss_notify.team.from_cid;
            Intrinsics.checkNotNullExpressionValue(r9, "notify.dismiss_notify.team.from_cid");
            r10 = r5.dismiss_notify.team_list;
            r11 = "notify.dismiss_notify.team_list";
            goto L8
        L6:
            if (r0.intValue() != r1) goto L9;
            r8 = this.a;
            r9 = r5.summon_notify.team.from_cid;
            Intrinsics.checkNotNullExpressionValue(r9, "notify.summon_notify.team.from_cid");
            r10 = r5.summon_notify.team_list;
            r11 = "notify.summon_notify.team_list";
            goto L8
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.room.srv.teamupmatch";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((TeamNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public static final class p extends com.yy.hiyo.proto.callback.k<ConveneRes> {
        final /* synthetic */ int g;
        final /* synthetic */ String h;
        final /* synthetic */ TeamUpGameService i;
        final /* synthetic */ List<GameFieldValue> j;
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> k;

        p(int r1, String r2, TeamUpGameService r3, List<GameFieldValue> r4, com.yy.appbase.callback.b<Boolean> r5) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
            this.j = r4;
            this.k = r5;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ConveneRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r5, int r6) {
            Intrinsics.checkNotNullParameter(r5, "reason");
            super.u(r5, r6);
            com.yy.appbase.callback.b<Boolean> r0 = this.k;
            if (r0 == null) goto L5;
            r0.O1(Boolean.FALSE, new Object[0]);
        L5:
            com.yy.base.logger.m.d("TeamUpGameService", "reportMatchInfo onError code: %d, reason: %s", new Object[]{Integer.valueOf(r6), r5});
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ConveneRes) r1, r2, r4);
        }

        public void x(@NotNull ConveneRes r3, long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
            super.w(r3, r4, r6);
            com.yy.base.logger.m.l("TeamUpGameService", "reportMatchInfo onResponse code:" + r4 + " msg:" + r6, new Object[0]);
            if (q(r4) == false) goto L12;
            boolean r5 = true;
            if (this.g == 1) goto L8;
            r5 = false;
        L8:
            com.yy.base.logger.m.l("TeamUpGameService", "reportMatchInfo gid:" + this.h + " match:" + r5, new Object[0]);
            TeamUpGameService.q(this.i).getMatchStatusMap().put(this.h, Boolean.valueOf(r5));
            TeamUpGameService.u(this.i);
            TeamUpGameService.z(this.i, this.h, this.j);
            com.yy.appbase.callback.b<Boolean> r7 = this.k;
            if (r7 == null) goto L13;
            r7.O1(Boolean.TRUE, new Object[0]);
            return;
        L13:
            return;
        }
    }

    @SourceDebugExtension
    public static final class q extends com.yy.hiyo.proto.callback.k<net.ihago.channel.srv.mgr.GetGameConfigRes> {
        final /* synthetic */ TeamUpSeatConfig g;
        final /* synthetic */ TeamUpGameService h;

        q(TeamUpSeatConfig r1, TeamUpGameService r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((net.ihago.channel.srv.mgr.GetGameConfigRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            super.u(r3, r4);
            com.yy.base.logger.m.d("TeamUpGameService", "requestTeamUpSeatConfig onError code: %d, reason: %s", new Object[]{Integer.valueOf(r4), r3});
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((net.ihago.channel.srv.mgr.GetGameConfigRes) r1, r2, r4);
        }

        public void x(@NotNull net.ihago.channel.srv.mgr.GetGameConfigRes r5, long r6, @NotNull String r8) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.MessageBody.MSG);
            super.w(r5, r6, r8);
            com.yy.base.logger.m.l("TeamUpGameService", "requestTeamUpSeatConfig onResponse code:" + r6 + " msg:" + r8, new Object[0]);
            Map<String, net.ihago.channel.srv.mgr.GameConfig> r7 = r5.config;
            Intrinsics.checkNotNullExpressionValue(r7, "message.config");
            TeamUpSeatConfig r9 = this.g;
            TeamUpGameService r10 = this.h;
            Iterator<Map.Entry<String, net.ihago.channel.srv.mgr.GameConfig>> r11 = r7.entrySet().iterator();
        L4:
            if (r11.hasNext() == false) goto L15;
            Map.Entry<String, net.ihago.channel.srv.mgr.GameConfig> r12 = r11.next();
            if (Intrinsics.c(r9.getGid(), r12.getKey()) == false) goto L9;
            Integer r0 = r12.getValue().seat_num;
            Intrinsics.checkNotNullExpressionValue(r0, "it.value.seat_num");
            r9.setCount(r0.intValue());
        L9:
            if (TeamUpGameService.q(r10).getTeamUpSeatConfig().get(r12.getKey()) == null) goto L10;
            TeamUpSeatConfig r1 = TeamUpGameService.q(r10).getTeamUpSeatConfig().get(r12.getKey());
            if (r1 == null) goto L4;
            Integer r13 = r12.getValue().seat_num;
            Intrinsics.checkNotNullExpressionValue(r13, "it.value.seat_num");
            r1.setCount(r13.intValue());
            goto L4
        L10:
            String r2 = r12.getKey();
            Intrinsics.checkNotNullExpressionValue(r2, "it.key");
            TeamUpSeatConfig r3 = new TeamUpSeatConfig(r2);
            Integer r4 = r12.getValue().seat_num;
            Intrinsics.checkNotNullExpressionValue(r4, "it.value.seat_num");
            r3.setCount(r4.intValue());
            Map<String, TeamUpSeatConfig> r14 = TeamUpGameService.q(r10).getTeamUpSeatConfig();
            String r15 = r12.getKey();
            Intrinsics.checkNotNullExpressionValue(r15, "it.key");
            r14.put(r15, r3);
            goto L4
        }
    }

    public static final class r implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ TeamUpGameService a;
        final /* synthetic */ long b;
        final /* synthetic */ String c;
        final /* synthetic */ TeamUpRank d;

        r(TeamUpGameService r1, long r2, String r4, TeamUpRank r5) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable Boolean r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            TeamUpGameService.n(this.a, this.b, this.c, this.d);
        }
    }

    public static final class s extends com.yy.hiyo.proto.callback.k<UpdateTeamRes> {
        s() {
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((UpdateTeamRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "reason");
            super.u(r2, r3);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((UpdateTeamRes) r1, r2, r4);
        }

        public void x(@NotNull UpdateTeamRes r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
            super.w(r2, r3, r5);
            com.yy.base.logger.m.l("TeamUpGameService", "updateTeamUpCard onResponse code:" + r3 + " msg:" + r5, new Object[0]);
            q(r3);
        }
    }

    static {
        n = new a(null);
    }

    public TeamUpGameService() {
        this.c = kotlin.k.b(TeamUpGameService$mData$2.INSTANCE);
        com.yy.framework.core.t r0 = new com.yy.hiyo.channel.plugins.teamup.d(this);
        this.d = r0;
        com.yy.framework.core.t r1 = new com.yy.hiyo.channel.plugins.teamup.e(this);
        this.f = r1;
        this.g = kotlin.k.b(TeamUpGameService$gameProfileService$2.INSTANCE);
        this.h = new Object();
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.s, r0);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.r, r0);
        com.yy.framework.core.z.i().p(com.yy.framework.core.a0.l0, r1);
        this.i = new o(this);
        this.j = new Object();
        this.k = new TeamUpUserConfig();
        com.yy.framework.core.t r2 = new com.yy.hiyo.channel.plugins.teamup.f(this);
        this.l = r2;
        d0();
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.q, r2);
        this.m = new LinkedHashSet();
    }

    public static final /* synthetic */ void A(TeamUpGameService r0, String r1, List r2) {
        r0.L0(r1, r2);
    }

    private final void A0(long r1, String r3, String r4) {
        jD(r1, r3).setRank(r4);
    }

    public static /* synthetic */ void D(TeamUpGameService r0, List r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        r0.C(r1, r2);
    }

    public static /* synthetic */ void D0(TeamUpGameService r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = false;
    L5:
        r0.C0(r1);
    }

    private static final void E0(TeamUpGameService r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.framework.core.ui.dialog.frame.h r2 = r1.b;
        Intrinsics.e(r2);
        r2.a();
    }

    private static final void F0(TeamUpGameService r0, com.yy.framework.core.y r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d0();
    }

    private final void G0(final String r3, List<GameFieldValue> r4) {
        kotlin.collections.r.H(a().getMatchInfoList(), new TeamUpGameService$updateMatchInfo$1(r3));
        a().getMatchInfoList().add(w0(r3, r4));
    }

    private final void K(long r8, String r10, TeamUpRank r11) {
        List<a2> r0 = S().getGameConfigMap().get(r10);
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L11;
        g0(r8, r10, r11);
        return;
    L11:
        F9(r10, new j(this, r8, r10, r11));
        return;
    L5:
        if (r0.isEmpty() == true) goto L8;
        r1 = false;
        goto L9
    }

    private final void L0(String r4, List<Team> r5) {
        TeamUpCardItemList r0 = wq(r4);
        ArrayList r1 = new ArrayList();
        Iterator<T> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r1.add(l0((Team) r6.next()));
        goto L4
    L6:
        Object r7 = this.h;
        monitor-enter(r7);
        r0.getSourceInfoList().clear();     // Catch: Throwable -> L12
        r0.getSourceInfoList().addAll(r1);     // Catch: Throwable -> L12
        monitor-exit(r7);
        cb(r4);
        return;
    L12:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ void N(TeamUpGameService r0, long r1, String r3, TeamUpRank r4, int r5, Object r6) {
        if ((r5 & 4) == 0) goto L5;
        r4 = null;
    L5:
        r0.K(r1, r3, r4);
    }

    private final List<GameFieldValue> O(String r7) {
        List<a2> r8 = S().getMatchConfigMap().get(r7);
        ArrayList r0 = new ArrayList();
        if (r8 == null) goto L25;
        Iterator<T> r9 = r8.iterator();
    L6:
        if (r9.hasNext() == false) goto L25;
        a2 r1 = (a2) r9.next();
        String r2 = r1.e();
        int r3 = r2.hashCode();
        if (r3 != 3556653) goto L10;
        r2.equals("text");
    L23:
        String r4 = r1.a();
    L24:
        r0.add(new GameFieldValue(r1.c(), r4, "", new ArrayList()));
        goto L6
    L10:
        if (r3 == 1191572447) goto L19;
        if (r3 != 1651384357) goto L23;
        if (r2.equals("multi_selector") == false) goto L23;
        r4 = x0(r1.b());
        goto L24
    L19:
        if (r2.equals("selector") == false) goto L23;
        r4 = z0(r1.b());
    L25:
        return r0;
    }

    private final TeamUpGamePresenter R() {
        return (TeamUpGamePresenter) this.g.getValue();
    }

    private final TeamUpGameData S() {
        return (TeamUpGameData) this.c.getValue();
    }

    private static final void W(TeamUpGameService r5, GetUserOptionRes r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Pair[] r0 = new Pair[6];
        boolean r2 = false;
        r0[0] = kotlin.o.a("key_is_expert", r6.is_expert);
        r0[1] = kotlin.o.a("key_is_new_user", r6.is_new_user);
        r0[2] = kotlin.o.a("key_show_edit_entrance", r6.show_edit_entrance);
        Boolean r1 = r6.have_enter_gangup_room;
        Intrinsics.checkNotNullExpressionValue(r1, "res.have_enter_gangup_room");
        if (r1.booleanValue() == false) goto L5;
    L6:
        r2 = true;
    L7:
        r0[3] = kotlin.o.a("key_have_enter_gangup_room", Boolean.valueOf(r2));
        r0[4] = kotlin.o.a("key_recent_play_gangup_30", r6.recent_play_gangup_30);
        r0[5] = kotlin.o.a("key_gangup_hobbyist", r6.gangup_hobbyist);
        r5.tA(j0.k(r0));
        return;
    L5:
        if (r5.k.getHaveEnterGangUpRoom() == false) goto L7;
        goto L6
    }

    private static final void X(com.yy.appbase.callback.b r3, TeamUpGameService r4, GetUserOptionRes r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.base.logger.m.l("TeamUpGameService", "getUserConfig success", new Object[0]);
        if (r3 == null) goto L6;
        r3.O1(r4.k, new Object[0]);
        return;
    }

    private static final void Y(com.yy.appbase.callback.b r4, Throwable r5) {
        StringBuilder r0 = new StringBuilder();
        r0.append("getUserConfig error ");
        if (r5 == null) goto L5;
        String r1 = r5.getMessage();
    L6:
        r0.append(r1);
        com.yy.base.logger.m.l("TeamUpGameService", r0.toString(), new Object[0]);
        if ((r5 instanceof SingleErrorException) == false) goto L10;
        if (r4 == null) goto L18;
        SingleErrorException r6 = (SingleErrorException) r5;
        r4.W8((int) r6.getErrorCode(), r6.getMessage(), new Object[0]);
        return;
    L18:
        return;
    L10:
        if (r4 != null) goto L12;
        return;
    L12:
        if (r5 == null) goto L15;
        String r7 = r5.getMessage();
        if (r7 == null) goto L15;
    L16:
        r4.W8(-1, r7, new Object[0]);
        return;
    L15:
        r7 = "";
        goto L16
    L5:
        r1 = null;
        goto L6
    }

    private final void Z(com.yy.framework.core.y r3) {
        if (r3.a != com.yy.framework.core.a0.l0) goto L6;
        Object r4 = r3.b;
        Intrinsics.f(r4, "null cannot be cast to non-null type android.content.Context");
        iH((Context) r4);
        return;
    }

    public static /* synthetic */ void b(TeamUpGameService r0) {
        E0(r0);
    }

    public static /* synthetic */ void c(com.yy.appbase.callback.b r0, Throwable r1) {
        Y(r0, r1);
    }

    public static /* synthetic */ void d(TeamUpGameService r0, GetUserOptionRes r1) {
        W(r0, r1);
    }

    private final void d0() {
        tA(j0.k(new Pair[]{kotlin.o.a("key_have_enter_gangup_room", Boolean.valueOf(com.yy.appbase.account.a.a().getBoolean("key_have_enter_gang_up_room", false))), kotlin.o.a("key_gangup_hobbyist", Boolean.valueOf(com.yy.appbase.account.a.a().getBoolean("key_is_gang_up_preference_user", false))), kotlin.o.a("key_recent_play_gangup_30", Boolean.valueOf(com.yy.appbase.account.a.a().getBoolean("key_recent_play_gangup_30", false)))}));
        m1.a.a(this, true, null, 2, null);
    }

    public static /* synthetic */ void e(TeamUpGameService r0, com.yy.framework.core.y r1) {
        q0(r0, r1);
    }

    public static /* synthetic */ void f(TeamUpGameService r0, com.yy.framework.core.y r1) {
        F0(r0, r1);
    }

    private final void g0(long r8, String r10, TeamUpRank r11) {
        TeamUpGameInfoBean r0 = J(r8, r10);
        String r2 = "";
        if (r0 == null) goto L12;
        List<GameFiledBean> r1 = r0.getList();
        if (r1 == null) goto L12;
        Iterator<T> r3 = r1.iterator();
        String r4 = "";
    L8:
        if (r3.hasNext() == false) goto L13;
        GameFiledBean r5 = (GameFiledBean) r3.next();
        if (Intrinsics.c(r5.getFiled(), "rank_title") == false) goto L8;
        r4 = r5.getValue();
    L13:
        List<a2> r6 = S().getGameConfigMap().get(r10);
        if (r6 == null) goto L28;
        Iterator<T> r7 = r6.iterator();
    L17:
        if (r7.hasNext() == false) goto L28;
        a2 r9 = (a2) r7.next();
        if (Intrinsics.c(r9.c(), "rank_title") == false) goto L17;
        Iterator<T> r12 = r9.b().iterator();
    L22:
        if (r12.hasNext() == false) goto L17;
        b2 r13 = (b2) r12.next();
        if (Intrinsics.c(r13.e(), r4) == false) goto L22;
        r2 = r13.d();
        if (TextUtils.isEmpty(r2) == false) goto L22;
        r2 = r4;
    L28:
        if (r11 == null) goto L30;
        r11.setRank(r2);
        return;
    L30:
        A0(r8, r10, r2);
        return;
    L12:
        r4 = "";
        goto L13
    }

    public static /* synthetic */ void h(com.yy.appbase.callback.b r0, TeamUpGameService r1, GetUserOptionRes r2) {
        X(r0, r1, r2);
    }

    private final void h0(com.yy.framework.core.y r3) {
        int r4 = r3.a;
        boolean r1 = true;
        if (r4 != com.yy.framework.core.e.s) goto L6;
    L9:
        if (r1 == false) goto L12;
        resetData();
        return;
    L12:
        return;
    L6:
        if (r4 == com.yy.framework.core.e.r) goto L9;
        r1 = false;
        goto L9
    }

    public static /* synthetic */ void i(TeamUpGameService r0, com.yy.framework.core.y r1) {
        i0(r0, r1);
    }

    private static final void i0(TeamUpGameService r1, com.yy.framework.core.y r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r1.h0(r2);
    }

    private final void k0() {
        S().setValue("kvo_team_up_match_status", Boolean.valueOf(!S().getMatchGidStatus()));
    }

    public static final /* synthetic */ Set l(TeamUpGameService r0) {
        return r0.m;
    }

    private final z1 l0(Team r4) {
        z1 r0 = new z1();
        String r1 = r4.id;
        Intrinsics.checkNotNullExpressionValue(r1, "team.id");
        r0.m(r1);
        Long r2 = r4.leader;
        Intrinsics.checkNotNullExpressionValue(r2, "team.leader");
        r0.n(r2.longValue());
        List<Long> r3 = r4.seat_users;
        Intrinsics.checkNotNullExpressionValue(r3, "team.seat_users");
        r0.q(r3);
        String r5 = r4.gid;
        Intrinsics.checkNotNullExpressionValue(r5, "team.gid");
        r0.l(r5);
        String r6 = r4.from_cid;
        Intrinsics.checkNotNullExpressionValue(r6, "team.from_cid");
        r0.j(r6);
        Integer r7 = r4.seat_num;
        Intrinsics.checkNotNullExpressionValue(r7, "team.seat_num");
        r0.p(r7.intValue());
        String r8 = r4.title;
        Intrinsics.checkNotNullExpressionValue(r8, "team.title");
        r0.r(r8);
        GameInfo r9 = r4.convene_info;
        Intrinsics.checkNotNullExpressionValue(r9, "team.convene_info");
        r0.o(v0(r9));
        r0.k(r4.convene_info);
        return r0;
    }

    private final a2 m0(GameConfig.FieldConfig r8, String r9, Map<String, String> r10) {
        a2 r0 = new a2();
        String r1 = r8.field_type;
        Intrinsics.checkNotNullExpressionValue(r1, "config.field_type");
        r0.j(r1);
        String r2 = r8.field;
        Intrinsics.checkNotNullExpressionValue(r2, "config.field");
        r0.h(r2);
        String r3 = r8.field_desc;
        Intrinsics.checkNotNullExpressionValue(r3, "config.field_desc");
        r0.i(r3);
        r0.b().clear();
        List<GameConfig.FieldConfig.FieldSelectorConfig> r4 = r8.field_options;
        if (r4 != null) goto L5;
    L8:
        boolean r5 = true;
    L9:
        if (r5 == true) goto L19;
        List<GameConfig.FieldConfig.FieldSelectorConfig> r6 = r8.field_options;
        Intrinsics.checkNotNullExpressionValue(r6, "config.field_options");
        Iterator<T> r7 = r6.iterator();
    L12:
        if (r7.hasNext() == false) goto L19;
        GameConfig.FieldConfig.FieldSelectorConfig r11 = (GameConfig.FieldConfig.FieldSelectorConfig) r7.next();
        b2 r12 = new b2();
        String r13 = r11.value;
        Intrinsics.checkNotNullExpressionValue(r13, "it.value");
        r12.j(r13);
        String r14 = r11.desc;
        Intrinsics.checkNotNullExpressionValue(r14, "it.desc");
        r12.i(r14);
        Boolean r15 = r11.is_unset_value;
        Intrinsics.checkNotNullExpressionValue(r15, "it.is_unset_value");
        r12.h(r15.booleanValue());
        if (r10 == null) goto L18;
        if (TextUtils.isEmpty(r9) == true) goto L18;
        StringBuilder r16 = new StringBuilder();
        Intrinsics.e(r9);
        r16.append(r9);
        r16.append('_');
        r16.append(r8.field);
        r16.append('_');
        r16.append(r11.value);
        r12.g(r10.get(r16.toString()));
    L18:
        r0.b().add(r12);
    L19:
        return r0;
    L5:
        if (r4.isEmpty() == true) goto L8;
        r5 = false;
        goto L9
    }

    public static final /* synthetic */ void n(TeamUpGameService r0, long r1, String r3, TeamUpRank r4) {
        r0.K(r1, r3, r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ a2 n0(TeamUpGameService r1, GameConfig.FieldConfig r2, String r3, Map r4, int r5, Object r6) {
        if ((r5 & 2) == 0) goto L6;
        r3 = null;
    L6:
        if ((r5 & 4) == 0) goto L9;
        r4 = null;
    L9:
        return r1.m0(r2, r3, r4);
    }

    public static final /* synthetic */ Object p(TeamUpGameService r0) {
        return r0.h;
    }

    public static final /* synthetic */ TeamUpGameData q(TeamUpGameService r0) {
        return r0.S();
    }

    private static final void q0(TeamUpGameService r1, com.yy.framework.core.y r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r1.Z(r2);
    }

    private final void resetData() {
        S().getGameConfigMap().clear();
        S().getGameConfigBgMap().clear();
        S().getGameInfoList().clear();
        S().getGameInfoMap().clear();
        S().getMatchStatusMap().clear();
        S().getMatchInfoList().clear();
        S().getMatchConfigMap().clear();
    }

    public static final /* synthetic */ TeamUpUserConfig s(TeamUpGameService r0) {
        return r0.k;
    }

    public static final /* synthetic */ void t(TeamUpGameService r0, long r1, String r3, TeamUpRank r4) {
        r0.g0(r1, r3, r4);
    }

    public static final /* synthetic */ void u(TeamUpGameService r0) {
        r0.k0();
    }

    public static final /* synthetic */ z1 v(TeamUpGameService r0, Team r1) {
        return r0.l0(r1);
    }

    private final String v0(GameInfo r4) {
        Iterator<T> r5 = T(t0(r4)).iterator();
        String r0 = "";
    L4:
        if (r5.hasNext() == false) goto L9;
        String r1 = (String) r5.next();
        if (TextUtils.isEmpty(r0) == true) goto L8;
        r0 = r0 + " / ";
    L8:
        r0 = r0 + r1;
        goto L4
    L9:
        return r0;
    }

    private final TeamUpGameInfoBean w0(String r6, List<GameFieldValue> r7) {
        TeamUpGameInfoBean r0 = new TeamUpGameInfoBean();
        r0.setGid(r6);
        if (r7 == null) goto L22;
        Iterator<T> r8 = r7.iterator();
    L6:
        if (r8.hasNext() == false) goto L22;
        GameFieldValue r9 = (GameFieldValue) r8.next();
        String r1 = r9.field;
        if (Intrinsics.c(r1, "game_uid") == true) goto L9;
        if (Intrinsics.c(r1, "nickname") == true) goto L12;
        GameFiledBean r2 = new GameFiledBean();
        String r3 = r9.field;
        String r4 = "";
        if (r3 != null) goto L16;
        r3 = "";
    L17:
        r2.setFiled(r3);
        String r10 = r9.value;
        if (r10 == null) goto L21;
        Intrinsics.checkNotNullExpressionValue(r10, "newIt.value ?: \"\"");
        r4 = r10;
    L21:
        r2.setValue(r4);
        r0.getList().add(r2);
        goto L6
    L16:
        Intrinsics.checkNotNullExpressionValue(r3, "newIt.field ?: \"\"");
        goto L17
    L12:
        String r11 = r9.value;
        Intrinsics.checkNotNullExpressionValue(r11, "newIt.value");
        r0.setNick(r11);
        goto L6
    L9:
        String r12 = r9.value;
        Intrinsics.checkNotNullExpressionValue(r12, "newIt.value");
        r0.setId(r12);
    L22:
        return r0;
    }

    public static final /* synthetic */ a2 x(TeamUpGameService r0, GameConfig.FieldConfig r1, String r2, Map r3) {
        return r0.m0(r1, r2, r3);
    }

    private final String x0(List<b2> r6) {
        Iterator<T> r7 = r6.iterator();
        String r1 = "";
    L4:
        if (r7.hasNext() == false) goto L12;
        b2 r2 = (b2) r7.next();
        if (r2.a() == false) goto L4;
        if (TextUtils.isEmpty(r1) == false) goto L10;
        String r3 = "";
    L11:
        r1 = r1 + (r3 + r2.e());
        goto L4
    L10:
        r3 = ",";
        goto L11
    L12:
        return r1;
    }

    public static final /* synthetic */ String y(TeamUpGameService r0, GameInfo r1) {
        return r0.v0(r1);
    }

    public static final /* synthetic */ void z(TeamUpGameService r0, String r1, List r2) {
        r0.G0(r1, r2);
    }

    private final String z0(List<b2> r3) {
        Iterator<T> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L9;
        b2 r0 = (b2) r4.next();
        if (r0.a() == false) goto L4;
        return r0.e();
    L9:
        return "";
    }

    @Override // com.yy.hiyo.channel.base.service.m1
    public void Bc(@NotNull String r6, @NotNull String r7, @Nullable String r8) {
        Intrinsics.checkNotNullParameter(r6, "cid");
        Intrinsics.checkNotNullParameter(r7, "title");
        if (TextUtils.isEmpty(r8) == false) goto L5;
        r8 = " ";
    L5:
        sb.a r0 = sb.b;
        Intrinsics.e(r8);
        int r1 = r0.b(r8);
        List<GameFieldValue> r2 = O(r8);
        long r3 = SystemClock.uptimeMillis();
        SummonTeamReq r9 = new SummonTeamReq.Builder().from_cid(r6).seat_num(Integer.valueOf(r1)).title(r7).gid(r8).info(r2).build();
        com.yy.hiyo.proto.r.o().I(r6, r9, new b(r3, this));
    }

    @Override // com.yy.hiyo.channel.base.service.m1
    public boolean Br(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "cid");
        Iterator<z1> r7 = wq(r6).getGameInfoList().iterator();
    L4:
        if (r7.hasNext() == false) goto L9;
        if (r7.next().e() != com.yy.appbase.account.b.n()) goto L4;
        return true;
    L9:
        return false;
    }

    public final void C(@NotNull List<TeamUpGameInfoBean> r13, boolean r14) {
        Intrinsics.checkNotNullParameter(r13, "list");
        Iterator<T> r15 = r13.iterator();
    L4:
        if (r15.hasNext() == false) goto L61;
        TeamUpGameInfoBean r0 = (TeamUpGameInfoBean) r15.next();
        TeamUpGameData r1 = S();
        if (r14 == false) goto L8;
        Map<String, List<a2>> r2 = r1.getMatchConfigMap();
    L9:
        List<a2> r3 = r2.get(r0.getGid());
        if (r3 == null) goto L4;
        Iterator<T> r4 = r3.iterator();
    L13:
        if (r4.hasNext() == false) goto L4;
        a2 r5 = (a2) r4.next();
        if (Intrinsics.c(r5.c(), "game_uid") == true) goto L16;
        if (Intrinsics.c(r5.c(), "nickname") == true) goto L20;
        String r6 = r5.e();
        int r7 = r6.hashCode();
        if (r7 != 3556653) goto L24;
        if (r6.equals("text") == false) goto L13;
        Iterator<T> r8 = r0.getList().iterator();
    L57:
        if (r8.hasNext() == false) goto L13;
        GameFiledBean r9 = (GameFiledBean) r8.next();
        if (Intrinsics.c(r9.getFiled(), r5.c()) == false) goto L57;
        r5.f(r9.getValue());
        goto L57
    L24:
        if (r7 != 1191572447) goto L26;
        if (r6.equals("selector") == false) goto L13;
        Iterator<T> r10 = r0.getList().iterator();
    L45:
        if (r10.hasNext() == false) goto L13;
        GameFiledBean r11 = (GameFiledBean) r10.next();
        if (Intrinsics.c(r11.getFiled(), r5.c()) == false) goto L45;
        Iterator<T> r12 = r5.b().iterator();
    L50:
        if (r12.hasNext() == false) goto L45;
        b2 r16 = (b2) r12.next();
        r16.f(Intrinsics.c(r16.e(), r11.getValue()));
        goto L50
    L26:
        if (r7 != 1651384357) goto L13;
        if (r6.equals("multi_selector") == false) goto L13;
        Iterator<T> r17 = r0.getList().iterator();
    L33:
        if (r17.hasNext() == false) goto L13;
        GameFiledBean r18 = (GameFiledBean) r17.next();
        if (Intrinsics.c(r18.getFiled(), r5.c()) == false) goto L33;
        List r19 = kotlin.text.h.J0(r18.getValue(), new String[]{","}, false, 0, 6, null);
        Iterator<T> r20 = r5.b().iterator();
    L38:
        if (r20.hasNext() == false) goto L33;
        b2 r21 = (b2) r20.next();
        r21.f(r19.contains(r21.e()));
        goto L38
    L20:
        String r22 = r0.getNick();
    L17:
        r5.f(r22);
        goto L13
    L16:
        r22 = r0.getId();
        goto L17
    L8:
        r2 = r1.getGameConfigMap();
        goto L9
    }

    public final void C0(boolean r5) {
        if (this.b != null) goto L17;
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L15;
        com.yy.appbase.service.h r1 = (com.yy.appbase.service.h) r0.U(com.yy.appbase.service.h.class);
        if (r1 == null) goto L15;
        com.yy.framework.service.h r2 = r1.mN();
        if (r2 == null) goto L15;
        com.yy.framework.core.ui.f r3 = r2.k2();
        if (r3 == null) goto L15;
        AbstractWindow r4 = r3.f();
        if (r4 == null) goto L15;
        Context r6 = r4.getContext();
    L16:
        this.b = new com.yy.framework.core.ui.dialog.frame.h(r6);
    L15:
        r6 = null;
    L17:
        com.yy.framework.core.ui.dialog.frame.h r7 = this.b;
        if (r7 == null) goto L20;
        r7.a();
    L20:
        if (r5 == false) goto L22;
        int r8 = R.string.tip_re_join_teamup_card;
    L23:
        k0 r9 = new k0(x0.k(r8), true, new com.yy.hiyo.channel.plugins.teamup.g(this), false);
        r9.f(false);
        r9.e(x0.k(R.string.tip_full_in_seat_ok));
        com.yy.framework.core.ui.dialog.frame.h r10 = this.b;
        Intrinsics.e(r10);
        r10.x(r9);
        return;
    L22:
        r8 = R.string.tip_re_create_teamup_card;
        goto L23
    }

    @Override // com.yy.hiyo.channel.base.service.m1
    public boolean Cr(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        Iterator<z1> r5 = wq(r4).getGameInfoList().iterator();
    L4:
        if (r5.hasNext() == false) goto L9;
        if (r5.next().h().contains(Long.valueOf(com.yy.appbase.account.b.n())) == false) goto L4;
        return true;
    L9:
        return false;
    }

    @Override // com.yy.hiyo.channel.base.service.m1
    public void Cy(@Nullable String r4) {
        com.yy.base.logger.m.l("TeamUpGameService", "deleteGameCardInfoList gid:" + r4, new Object[0]);
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        com.yy.hiyo.proto.r.o().H(new DelGameInfoReq.Builder().gid(r4).build(), new c(this, r4));
    }

    @Override // com.yy.hiyo.channel.base.service.m1
    @NotNull
    public List<c2> Dq(@NotNull TeamUpGameInfoBean r14) {
        Intrinsics.checkNotNullParameter(r14, "info");
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = r14.getList().iterator();
    L4:
        if (r1.hasNext() == false) goto L53;
        GameFiledBean r2 = (GameFiledBean) r1.next();
        List<a2> r3 = S().getGameConfigMap().get(r14.getGid());
        if (r3 == null) goto L4;
        Iterator<T> r4 = r3.iterator();
    L9:
        if (r4.hasNext() == false) goto L4;
        a2 r5 = (a2) r4.next();
        if (Intrinsics.c(r2.getFiled(), r5.c()) == false) goto L9;
        c2 r6 = new c2();
        r6.d(r5.d());
        r6.e(r2.getFiled());
        String r7 = r5.e();
        int r8 = r7.hashCode();
        if (r8 == 3556653) goto L49;
        if (r8 == 1191572447) goto L36;
        if (r8 == 1651384357) goto L20;
    L52:
        r0.add(r6);
        goto L9
    L20:
        if (r7.equals("multi_selector") == false) goto L52;
        Iterator r9 = kotlin.text.h.J0(r2.getValue(), new String[]{","}, false, 0, 6, null).iterator();
    L24:
        if (r9.hasNext() == false) goto L52;
        String r10 = (String) r9.next();
        Iterator<T> r11 = r5.b().iterator();
    L27:
        if (r11.hasNext() == false) goto L24;
        b2 r12 = (b2) r11.next();
        if (Intrinsics.c(r12.e(), r10) == false) goto L27;
        List<String> r13 = r6.b();
        if (TextUtils.isEmpty(r12.d()) == false) goto L33;
        String r15 = r12.e();
    L34:
        r13.add(r15);
        goto L27
    L33:
        r15 = r12.d();
        goto L34
    L36:
        if (r7.equals("selector") == false) goto L52;
        Iterator<T> r16 = r5.b().iterator();
    L40:
        if (r16.hasNext() == false) goto L52;
        b2 r17 = (b2) r16.next();
        if (Intrinsics.c(r17.e(), r2.getValue()) == false) goto L40;
        List<String> r18 = r6.b();
        if (TextUtils.isEmpty(r17.d()) == false) goto L46;
        String r19 = r17.e();
    L47:
        r18.add(r19);
        goto L40
    L46:
        r19 = r17.d();
        goto L47
    L49:
        if (r7.equals("text") == false) goto L52;
        r6.b().add(r2.getValue());
        goto L52
    L53:
        return r0;
    }

    public final void E() {
        C(S().getMatchInfoList(), true);
    }

    @Override // com.yy.hiyo.channel.base.service.m1
    @NotNull
    public JsEvent[] F(@NotNull com.yy.framework.core.m r3) {
        Intrinsics.checkNotNullParameter(r3, "environment");
        return new JsEvent[]{new com.yy.hiyo.channel.module.js.event.i(), new com.yy.hiyo.channel.plugins.teamup.js.g()};
    }

    @Override // com.yy.hiyo.channel.base.service.m1
    public void F9(@Nullable String r5, @Nullable com.yy.appbase.callback.b<Boolean> r6) {
        com.yy.base.logger.m.l("TeamUpGameService", "getGameConfig gid:" + r5, new Object[0]);
        if (TextUtils.isEmpty(r5) == false) goto L8;
        if (r6 == null) goto L17;
        r6.O1(Boolean.FALSE, new Object[0]);
        return;
    L17:
        return;
    L8:
        if (S().getGameConfigMap().get(r5) != null) goto L10;
    L15:
        com.yy.hiyo.proto.r.o().H(new GetGameConfigReq.Builder().gid(r5).build(), new i(this, r5, r6));
        return;
    L10:
        if (S().getGameConfigBgMap().get(r5) == null) goto L15;
        H();
        S().setValue("kvo_select_team_up_game_gid", r5);
        if (r6 == null) goto L18;
        r6.O1(Boolean.TRUE, new Object[0]);
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.m1
    public void Fg(@Nullable String r2, @Nullable com.yy.appbase.callback.b<Boolean> r3) {
        F9(r2, new e(this, r3));
    }

    @Override // com.yy.hiyo.channel.base.service.m1
    public void Fm(@NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        Intrinsics.checkNotNullParameter(r4, "id");
        DismissTeamReq r5 = new DismissTeamReq.Builder().id(r4).build();
        com.yy.hiyo.proto.r.o().I(r3, r5, new d());
    }

    public final void H() {
        List<TeamUpGameInfoBean> r0 = S().getGameInfoMap().get(Long.valueOf(com.yy.appbase.account.b.n()));
        if (r0 == null) goto L6;
        D(this, r0, false, 2, null);
        return;
    }

    @Nullable
    public TeamUpGameInfoBean J(long r2, @Nullable String r4) {
        List<TeamUpGameInfoBean> r3 = S().getGameInfoMap().get(Long.valueOf(r2));
        if (r3 == null) goto L10;
        Iterator<T> r5 = r3.iterator();
    L6:
        if (r5.hasNext() == false) goto L15;
        TeamUpGameInfoBean r6 = (TeamUpGameInfoBean) r5.next();
        if (Intrinsics.c(r6.getGid(), r4) == false) goto L6;
        return r6;
    L15:
        return null;
    L10:
        return null;
    }

    @Override // com.yy.hiyo.channel.base.service.m1
    public void K9(@NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        Intrinsics.checkNotNullParameter(r4, "id");
        LeaveTeamReq r5 = new LeaveTeamReq.Builder().id(r4).build();
        com.yy.hiyo.proto.r.o().I(r3, r5, new n());
    }

    @NotNull
    public final List<String> T(@NotNull TeamUpGameInfoBean r13) {
        Intrinsics.checkNotNullParameter(r13, "info");
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = r13.getList().iterator();
    L4:
        if (r1.hasNext() == false) goto L52;
        GameFiledBean r2 = (GameFiledBean) r1.next();
        List<a2> r3 = S().getMatchConfigMap().get(r13.getGid());
        if (r3 == null) goto L4;
        Iterator<T> r4 = r3.iterator();
    L9:
        if (r4.hasNext() == false) goto L4;
        a2 r5 = (a2) r4.next();
        if (Intrinsics.c(r2.getFiled(), r5.c()) == false) goto L9;
        String r6 = r5.e();
        int r7 = r6.hashCode();
        if (r7 != 3556653) goto L15;
        if (r6.equals("text") == false) goto L9;
        r0.add(r2.getValue());
        goto L9
    L15:
        if (r7 != 1191572447) goto L17;
        if (r6.equals("selector") == false) goto L9;
        Iterator<T> r8 = r5.b().iterator();
    L40:
        if (r8.hasNext() == false) goto L9;
        b2 r9 = (b2) r8.next();
        if (Intrinsics.c(r9.e(), r2.getValue()) == false) goto L40;
        if (TextUtils.isEmpty(r9.d()) == false) goto L46;
        String r10 = r9.e();
    L47:
        r0.add(r10);
        goto L40
    L46:
        r10 = r9.d();
        goto L47
    L17:
        if (r7 != 1651384357) goto L9;
        if (r6.equals("multi_selector") == false) goto L9;
        Iterator r11 = kotlin.text.h.J0(r2.getValue(), new String[]{","}, false, 0, 6, null).iterator();
    L24:
        if (r11.hasNext() == false) goto L9;
        String r12 = (String) r11.next();
        Iterator<T> r14 = r5.b().iterator();
    L27:
        if (r14.hasNext() == false) goto L24;
        b2 r15 = (b2) r14.next();
        if (Intrinsics.c(r15.e(), r12) == false) goto L27;
        if (TextUtils.isEmpty(r15.d()) == false) goto L33;
        String r16 = r15.e();
    L34:
        r0.add(r16);
        goto L27
    L33:
        r16 = r15.d();
        goto L34
    L52:
        return r0;
    }

    @Override // com.yy.hiyo.channel.base.service.m1
    public void WD(@NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        Intrinsics.checkNotNullParameter(r6, "id");
        long r0 = SystemClock.uptimeMillis();
        JoinTeamReq r7 = new JoinTeamReq.Builder().id(r6).build();
        com.yy.hiyo.proto.r.o().I(r5, r7, new m(r0, this));
    }

    @Override // com.yy.hiyo.channel.base.service.m1
    public void WI(@Nullable String r10, @Nullable com.yy.appbase.callback.b<Boolean> r11) {
        com.yy.base.logger.m.l("TeamUpGameService", "getGameMatchConfig gid:" + r10, new Object[0]);
        if (TextUtils.isEmpty(r10) == false) goto L8;
        if (r11 == null) goto L15;
        r11.W8(-1, "gid is empty", new Object[0]);
        return;
    L15:
        return;
    L8:
        if (S().getMatchConfigMap().get(r10) == null) goto L13;
        E();
        S().setValue("kvo_get_game_match_gid", r10);
        if (r11 == null) goto L16;
        r11.O1(Boolean.TRUE, new Object[0]);
        return;
    L16:
        return;
    L13:
        long r5 = SystemClock.uptimeMillis();
        com.yy.hiyo.proto.r.o().M(new GetGameConveneConfigReq.Builder().gid(r10).build(), new k(this, r10, r11, r5));
    }

    @Override // com.yy.hiyo.channel.base.service.m1
    @NotNull
    public TeamUpUserConfig XH(boolean r3, @Nullable final com.yy.appbase.callback.b<TeamUpUserConfig> r4) {
        if (r3 == true) goto L6;
        com.yy.weight.extensions.k.w(this, new TeamUpGameService$getUserConfig$1(r4, this));
    L5:
        return this.k;
    L6:
        com.yy.base.logger.m.l("TeamUpGameService", "getUserConfig from service", new Object[0]);
        com.yy.base.taskexecutor.job.a r5 = com.yy.base.taskexecutor.job.a.e(Unit.a);
        Intrinsics.checkNotNullExpressionValue(r5, "just(Unit)");
        com.yy.base.taskexecutor.job.d.c(r5, TeamUpGameService$getUserConfig$2.INSTANCE).j().c(new com.yy.hiyo.channel.plugins.teamup.a(this)).i().h(new com.yy.hiyo.channel.plugins.teamup.b(r4, this), new com.yy.hiyo.channel.plugins.teamup.c(r4));
        goto L5
    }

    @Override // com.yy.hiyo.channel.base.service.m1
    public void Xf(@Nullable final String r3, @Nullable String r4, @Nullable final com.yy.appbase.callback.b<Boolean> r5) {
        GetConveneInfoReq r6 = new GetConveneInfoReq.Builder().gid(r3).cid(r4).build();
        com.yy.hiyo.proto.r.o().M(r6, new TeamUpGameService$getGameMatchInfo$1(this, r3, r5));
    }

    @Override // com.yy.hiyo.channel.base.service.m1
    public void Ye(@NotNull String r11, int r12, @Nullable String r13, @Nullable com.yy.appbase.callback.b<Boolean> r14) {
        Intrinsics.checkNotNullParameter(r11, "gid");
        com.yy.base.logger.m.l("TeamUpGameService", "reportMatchInfo gid:" + r11 + " status:" + r12, new Object[0]);
        if (TextUtils.isEmpty(r11) == false) goto L8;
        com.yy.base.logger.m.d("TeamUpGameService", "reportMatchInfo gid is empty", new Object[0]);
        if (r14 == null) goto L22;
        r14.O1(Boolean.FALSE, new Object[0]);
        return;
    L22:
        return;
    L8:
        if (r12 != 0) goto L10;
        d1.x("key_long_team_up_match_cancel_time" + r11 + r13 + com.yy.appbase.account.b.n(), System.currentTimeMillis());
    L10:
        List<GameFieldValue> r6 = O(r11);
        if (r6.isEmpty() == false) goto L16;
        com.yy.base.logger.m.d("TeamUpGameService", "reportMatchInfo gameFileList is empty", new Object[0]);
        if (r14 == null) goto L23;
        r14.O1(Boolean.FALSE, new Object[0]);
        return;
    L23:
        return;
    L16:
        ConveneStatus r3 = ConveneStatus.ConveneStatusNone;
        if (r12 != 0) goto L19;
        ConveneStatus r4 = ConveneStatus.ConveneStatusNone;
    L20:
        com.yy.hiyo.proto.r.o().M(new ConveneReq.Builder().gid(r11).cid(r13).status(r4).info(r6).build(), new p(r12, r11, this, r6, r14));
        return;
    L19:
        r4 = ConveneStatus.ConveneStatusConvening;
        goto L20
    }

    @Override // com.yy.hiyo.channel.base.service.m1
    public void ZM() {
        a().getMatchStatusMap().clear();
        k0();
    }

    @Override // com.yy.hiyo.channel.base.service.m1
    @NotNull
    public TeamUpGameData a() {
        return S();
    }

    @Override // com.yy.hiyo.channel.base.service.m1
    public void bm(@NotNull TeamUpRank r10) {
        Intrinsics.checkNotNullParameter(r10, "rankInfo");
        String r5 = r10.getGid();
        long r7 = r10.getUid();
        List<TeamUpGameInfoBean> r0 = S().getGameInfoMap().get(Long.valueOf(r7));
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L11;
        K(r7, r5, r10);
        return;
    L11:
        qg(r7, new r(this, r7, r5, r10));
        return;
    L5:
        if (r0.isEmpty() == true) goto L8;
        r1 = false;
        goto L9
    }

    @Override // com.yy.hiyo.channel.base.service.m1
    public void cb(@NotNull String r14) {
        Intrinsics.checkNotNullParameter(r14, "cid");
        TeamUpCardItemList r0 = wq(r14);
        com.yy.base.event.kvo.list.a<z1> r1 = r0.getSourceInfoList();
        c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L7;
        com.yy.hiyo.channel.base.l r3 = (com.yy.hiyo.channel.base.l) r2.U(com.yy.hiyo.channel.base.l.class);
        if (r3 == null) goto L7;
        com.yy.hiyo.channel.base.service.j r15 = r3.tm(r14);
    L8:
        if (r15 == null) goto L12;
        h1 r16 = r15.T2();
        if (r16 == null) goto L12;
        List<com.yy.hiyo.channel.base.bean.m1> r17 = r16.rb();
    L13:
        ArrayList r4 = new ArrayList();
        ArrayList r5 = new ArrayList();
        Iterator<z1> r6 = r1.iterator();
    L15:
        if (r6.hasNext() == false) goto L35;
        z1 r7 = r6.next();
        boolean r8 = false;
        if (r7.h().contains(Long.valueOf(com.yy.appbase.account.b.n())) == true) goto L18;
        if (r17 == null) goto L28;
        Iterator<T> r9 = r17.iterator();
    L22:
        if (r9.hasNext() == false) goto L26;
        Object r10 = r9.next();
        if (r7.h().contains(Long.valueOf(((com.yy.hiyo.channel.base.bean.m1) r10).b)) == false) goto L22;
    L27:
        com.yy.hiyo.channel.base.bean.m1 r11 = (com.yy.hiyo.channel.base.bean.m1) r10;
    L29:
        if (r11 == null) goto L31;
        r8 = true;
    L31:
        Intrinsics.checkNotNullExpressionValue(r7, "card");
        if (r8 == true) goto L33;
        r5.add(r7);
        goto L15
    L33:
        r4.add(r7);
        goto L15
    L26:
        r10 = null;
        goto L27
    L28:
        r11 = null;
        goto L29
    L18:
        Intrinsics.checkNotNullExpressionValue(r7, "card");
        r4.add(0, r7);
        goto L15
    L35:
        Object r18 = this.h;
        monitor-enter(r18);
        r0.getGameInfoList().clear();     // Catch: Throwable -> L40
        r0.getGameInfoList().addAll(r4);     // Catch: Throwable -> L40
        r0.getGameInfoList().addAll(r5);     // Catch: Throwable -> L40
        monitor-exit(r18);
        return;
    L40:
        th = move-exception;
        throw th;
    L12:
        r17 = null;
    L7:
        r15 = null;
        goto L8
    }

    @Override // com.yy.hiyo.channel.base.service.m1
    public void gy() {
        List<com.yy.hiyo.game.base.bean.GameInfo> r0 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getCreateRoomOuterGameList();
        Intrinsics.checkNotNullExpressionValue(r0, "gameInfoList");
        Iterator<T> r1 = r0.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        com.yy.hiyo.game.base.bean.GameInfo r2 = (com.yy.hiyo.game.base.bean.GameInfo) r1.next();
        ((m1) ServiceManagerProxy.getService(m1.class)).F9(r2.gid, null);
        goto L4
    }

    @Override // com.yy.hiyo.channel.base.service.m1
    public void hK() {
        com.yy.hiyo.proto.r.o().B(this.i);
    }

    @Override // com.yy.hiyo.channel.base.service.m1
    public void ho(@NotNull String r5, @NotNull TeamUpCardItemList r6) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        Intrinsics.checkNotNullParameter(r6, "list");
        a().setCompletedFetchCardList(false);
        long r0 = SystemClock.uptimeMillis();
        GetTeamsReq r7 = new GetTeamsReq.Builder().cid(r5).build();
        com.yy.hiyo.proto.r.o().H(r7, new f(this, r0, r6));
    }

    @Override // com.yy.hiyo.channel.base.service.m1
    public void iH(@Nullable Context r4) {
        if (this.a != null) goto L5;
        this.a = new com.yy.hiyo.channel.plugins.teamup.profile.view.q(null, null, ITeamUpGameProfileService.OpenTeamUpSource.TEAM_UP_NORMAL);
    L5:
        com.yy.framework.core.ui.dialog.frame.h r0 = this.b;
        if (r0 == null) goto L9;
        r0.a();
    L9:
        if (this.b != null) goto L24;
        if (r4 != null) goto L23;
        c0 r5 = ServiceManagerProxy.d();
        if (r5 == null) goto L22;
        com.yy.appbase.service.h r6 = (com.yy.appbase.service.h) r5.U(com.yy.appbase.service.h.class);
        if (r6 == null) goto L22;
        com.yy.framework.service.h r7 = r6.mN();
        if (r7 == null) goto L22;
        com.yy.framework.core.ui.f r8 = r7.k2();
        if (r8 == null) goto L22;
        AbstractWindow r9 = r8.f();
        if (r9 == null) goto L22;
        r4 = r9.getContext();
    L22:
        r4 = null;
    L23:
        this.b = new com.yy.framework.core.ui.dialog.frame.h(r4);
    L24:
        com.yy.framework.core.ui.dialog.frame.h r10 = this.b;
        if (r10 == null) goto L27;
        r10.x(this.a);
    L27:
        com.yy.hiyo.channel.plugins.teamup.profile.view.q r11 = this.a;
        if (r11 == null) goto L31;
        r11.C("", false);
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.m1
    public boolean jA(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        return !wq(r2).getGameInfoList().isEmpty();
    }

    @Override // com.yy.hiyo.channel.base.service.m1
    @NotNull
    public TeamUpRank jD(long r4, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "gid");
        TeamUpGidRank r0 = S().getUserRankMap().get(Long.valueOf(r4));
        if (r0 != null) goto L5;
        Long r1 = Long.valueOf(r4);
        S().getUserRankMap().put(r1, new TeamUpGidRank(r4));
        r0 = S().getUserRankMap().get(Long.valueOf(r4));
    L5:
        Intrinsics.e(r0);
        TeamUpRank r2 = r0.getGidRankMap().get(r6);
        if (r2 != null) goto L8;
        r0.getGidRankMap().put(r6, new TeamUpRank(r4, r6));
        r2 = r0.getGidRankMap().get(r6);
    L8:
        Intrinsics.e(r2);
        return r2;
    }

    @Override // com.yy.hiyo.channel.base.service.m1
    @NotNull
    public ITeamUpGameProfileService jc() {
        return R();
    }

    @Override // com.yy.hiyo.channel.base.service.m1
    public void nI(@NotNull GameInfo r3, @Nullable com.yy.appbase.callback.b<List<String>> r4) {
        Intrinsics.checkNotNullParameter(r3, "info");
        List<a2> r0 = S().getMatchConfigMap().get(r3.gid);
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        WI(r3.gid, new l(this, r3, r4));
        return;
    L11:
        TeamUpGameInfoBean r5 = t0(r3);
        if (r4 == null) goto L16;
        r4.O1(T(r5), new Object[0]);
        return;
    L16:
        return;
    L5:
        if (r0.isEmpty() == true) goto L8;
        r1 = false;
        goto L9
    }

    @Override // com.yy.hiyo.channel.base.service.m1
    @NotNull
    public TeamUpSeatConfig nb(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "gid");
        TeamUpSeatConfig r0 = S().getTeamUpSeatConfig().get(r3);
        if (r0 != null) goto L6;
        TeamUpSeatConfig r1 = new TeamUpSeatConfig(r3);
        S().getTeamUpSeatConfig().put(r3, r1);
        return r1;
    L6:
        return r0;
    }

    @Override // com.yy.hiyo.channel.base.service.m1
    public void o3(@NotNull TeamUpSeatConfig r4) {
        Intrinsics.checkNotNullParameter(r4, "config");
        com.yy.base.logger.m.l("TeamUpGameService", "requestTeamUpSeatConfig", new Object[0]);
        TeamUpSeatConfig r0 = S().getTeamUpSeatConfig().get(r4.getGid());
        if (r0 != null) goto L5;
    L8:
        net.ihago.channel.srv.mgr.GetGameConfigReq r1 = new net.ihago.channel.srv.mgr.GetGameConfigReq.Builder().build();
        com.yy.hiyo.proto.r.o().H(r1, new q(r4, this));
        return;
    L5:
        if (r0.getCount() == (-1)) goto L8;
        r4.setCount(r0.getCount());
    }

    @Override // com.yy.hiyo.channel.base.service.m1
    public void p6(@NotNull String r10, long r11, boolean r13) {
        Intrinsics.checkNotNullParameter(r10, "gid");
        TeamUpGameService$createGameRoomAndInvite$notify$1 r0 = new TeamUpGameService$createGameRoomAndInvite$notify$1(this, r11, r10);
        this.m.add(r0);
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.Z, r0);
        com.yy.framework.core.v r1 = com.yy.framework.core.v.r();
        Message r2 = Message.obtain();
        r2.what = com.yy.appbase.a.d.J0;
        Bundle r3 = new Bundle();
        r3.putString("gid", r10);
        String r4 = "";
        r3.putString(RemoteMessageConst.Notification.CHANNEL_ID, "");
        r3.putBoolean("groupParty", false);
        r3.putBoolean("mini", true);
        d0 r14 = d0.a;
        String r15 = x0.k(R.string.im_enter_team_up_channel_title);
        Intrinsics.checkNotNullExpressionValue(r15, "getString(R.string.im_enter_team_up_channel_title)");
        Object[] r6 = new Object[1];
        c0 r7 = ServiceManagerProxy.d();
        if (r7 == null) goto L9;
        com.yy.hiyo.game.service.i r8 = (com.yy.hiyo.game.service.i) r7.U(com.yy.hiyo.game.service.i.class);
        if (r8 == null) goto L9;
        com.yy.hiyo.game.base.bean.GameInfo r12 = r8.getGameInfoByIdWithType(r10, GameInfoSource.IN_VOICE_ROOM);
        if (r12 == null) goto L9;
        String r16 = r12.getGname();
    L10:
        if (r16 == null) goto L13;
        r4 = r16;
    L13:
        r6[0] = r4;
        String r17 = String.format(r15, Arrays.copyOf(r6, 1));
        Intrinsics.checkNotNullExpressionValue(r17, "format(format, *args)");
        r3.putString("channelName", r17);
        r2.setData(r3);
        r1.v(r2);
        com.yy.framework.core.v r18 = com.yy.framework.core.v.r();
        Message r19 = Message.obtain();
        Bundle r5 = new Bundle();
        r5.putLong("target_uid", r11);
        r5.putInt("im_page_source", 18);
        r19.setData(r5);
        r19.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        r18.n(r19);
        return;
    L9:
        r16 = null;
        goto L10
    }

    @Override // com.yy.hiyo.channel.base.service.m1
    public void pv(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "id");
        Intrinsics.checkNotNullParameter(r5, "cid");
        long r0 = SystemClock.uptimeMillis();
        FinishTeamReq r6 = new FinishTeamReq.Builder().id(r4).cid(r5).build();
        com.yy.hiyo.proto.r.o().H(r6, new g(r0));
    }

    @Override // com.yy.hiyo.channel.base.service.m1
    public void qg(long r4, @Nullable com.yy.appbase.callback.b<Boolean> r6) {
        ArrayList r0 = new ArrayList();
        r0.add(Long.valueOf(r4));
        BatchGetGameInfosReq r1 = new BatchGetGameInfosReq.Builder().uids(r0).build();
        com.yy.hiyo.proto.r.o().H(r1, new h(this, r4, r6));
    }

    @Override // com.yy.hiyo.channel.base.service.m1
    @Nullable
    public Boolean qz(@Nullable String r2) {
        return a().getMatchStatusMap().get(r2);
    }

    @NotNull
    public final TeamUpGameInfoBean t0(@NotNull GameInfo r3) {
        Intrinsics.checkNotNullParameter(r3, "info");
        String r0 = r3.gid;
        Intrinsics.checkNotNullExpressionValue(r0, "info.gid");
        return w0(r0, r3.info);
    }

    @Override // com.yy.hiyo.channel.base.service.m1
    public void tA(@NotNull Map<String, ? extends Object> r6) {
        Intrinsics.checkNotNullParameter(r6, "userConfigKeyAndValues");
        Object r0 = this.j;
        monitor-enter(r0);
        Iterator<Map.Entry<String, ? extends Object>> r7 = r6.entrySet().iterator();     // Catch: Throwable -> L80
    L6:
        if (r7.hasNext() == false) goto L77;
        Map.Entry<String, ? extends Object> r1 = r7.next();     // Catch: Throwable -> L80
        String r2 = r1.getKey();     // Catch: Throwable -> L80
        Object r3 = r1.getValue();     // Catch: Throwable -> L80
        Boolean r4 = null;
        switch(r2.hashCode()) {
            case -1878718209: goto L67;
            case -839715961: goto L56;
            case -574153367: goto L45;
            case 1750710431: goto L34;
            case 1758078062: goto L23;
            case 1819976393: goto L11;
            default: goto L6;
        };     // Catch: Throwable -> L80
    L11:
        if (r2.equals("key_gangup_hobbyist") == false) goto L6;
        if ((r3 instanceof Boolean) == false) goto L16;
        r4 = (Boolean) r3;     // Catch: Throwable -> L80
    L16:
        if (r4 == null) goto L20;
        boolean r5 = r4.booleanValue();     // Catch: Throwable -> L80
        com.yy.appbase.account.a.a().putBoolean("key_is_gang_up_preference_user", r5);     // Catch: Throwable -> L80
        TeamUpUserConfig r8 = this.k;     // Catch: Throwable -> L80
        String r9 = "key_gangup_hobbyist";
        Boolean r10 = Boolean.valueOf(r5);     // Catch: Throwable -> L80
    L18:
        r8.setValue(r9, r10);     // Catch: Throwable -> L80
        goto L6
    L20:
        monitor-exit(r0);
        return;
    L23:
        if (r2.equals("key_have_enter_gangup_room") == false) goto L6;
        if ((r3 instanceof Boolean) == false) goto L28;
        r4 = (Boolean) r3;     // Catch: Throwable -> L80
    L28:
        if (r4 == null) goto L31;
        boolean r11 = r4.booleanValue();     // Catch: Throwable -> L80
        com.yy.appbase.account.a.a().putBoolean("key_have_enter_gang_up_room", r11);     // Catch: Throwable -> L80
        r8 = this.k;     // Catch: Throwable -> L80
        r9 = "key_have_enter_gangup_room";
        r10 = Boolean.valueOf(r11);     // Catch: Throwable -> L80
        goto L18
    L31:
        monitor-exit(r0);
        return;
    L34:
        if (r2.equals("key_is_new_user") == false) goto L6;
        if ((r3 instanceof Boolean) == false) goto L39;
        r4 = (Boolean) r3;     // Catch: Throwable -> L80
    L39:
        if (r4 == null) goto L42;
        boolean r12 = r4.booleanValue();     // Catch: Throwable -> L80
        r8 = this.k;     // Catch: Throwable -> L80
        r9 = "key_is_new_user";
        r10 = Boolean.valueOf(r12);     // Catch: Throwable -> L80
        goto L18
    L42:
        monitor-exit(r0);
        return;
    L45:
        if (r2.equals("key_show_edit_entrance") == false) goto L6;
        if ((r3 instanceof Boolean) == false) goto L50;
        r4 = (Boolean) r3;     // Catch: Throwable -> L80
    L50:
        if (r4 == null) goto L53;
        boolean r13 = r4.booleanValue();     // Catch: Throwable -> L80
        r8 = this.k;     // Catch: Throwable -> L80
        r9 = "key_show_edit_entrance";
        r10 = Boolean.valueOf(r13);     // Catch: Throwable -> L80
        goto L18
    L53:
        monitor-exit(r0);
        return;
    L56:
        if (r2.equals("key_recent_play_gangup_30") == false) goto L6;
        if ((r3 instanceof Boolean) == false) goto L61;
        r4 = (Boolean) r3;     // Catch: Throwable -> L80
    L61:
        if (r4 == null) goto L64;
        boolean r14 = r4.booleanValue();     // Catch: Throwable -> L80
        com.yy.appbase.account.a.a().putBoolean("key_recent_play_gangup_30", r14);     // Catch: Throwable -> L80
        r8 = this.k;     // Catch: Throwable -> L80
        r9 = "key_recent_play_gangup_30";
        r10 = Boolean.valueOf(r14);     // Catch: Throwable -> L80
        goto L18
    L64:
        monitor-exit(r0);
        return;
    L67:
        if (r2.equals("key_is_expert") == false) goto L6;
        if ((r3 instanceof Boolean) == false) goto L72;
        r4 = (Boolean) r3;     // Catch: Throwable -> L80
    L72:
        if (r4 == null) goto L75;
        boolean r15 = r4.booleanValue();     // Catch: Throwable -> L80
        r8 = this.k;     // Catch: Throwable -> L80
        r9 = "key_is_expert";
        r10 = Boolean.valueOf(r15);     // Catch: Throwable -> L80
        goto L18
    L75:
        monitor-exit(r0);
        return;
    L77:
        Unit r16 = Unit.a;     // Catch: Throwable -> L80
        monitor-exit(r0);
        return;
    L80:
        th = move-exception;
        throw th;
    }

    @NotNull
    public final List<TeamUpGameInfoBean> u0(@NotNull List<GameInfo> r9) {
        Intrinsics.checkNotNullParameter(r9, "list");
        ArrayList r0 = new ArrayList();
        Iterator<T> r10 = r9.iterator();
    L4:
        if (r10.hasNext() == false) goto L18;
        GameInfo r1 = (GameInfo) r10.next();
        TeamUpGameInfoBean r2 = new TeamUpGameInfoBean();
        String r3 = r1.gid;
        Intrinsics.checkNotNullExpressionValue(r3, "it.gid");
        r2.setGid(r3);
        List<GameFieldValue> r4 = r1.info;
        if (r4 == null) goto L17;
        Intrinsics.checkNotNullExpressionValue(r4, "info");
        Iterator<T> r5 = r4.iterator();
    L9:
        if (r5.hasNext() == false) goto L17;
        GameFieldValue r6 = (GameFieldValue) r5.next();
        if (Intrinsics.c(r6.field, "game_uid") == true) goto L12;
        if (Intrinsics.c(r6.field, "nickname") == true) goto L15;
        GameFiledBean r7 = new GameFiledBean();
        String r8 = r6.field;
        Intrinsics.checkNotNullExpressionValue(r8, "newIt.field");
        r7.setFiled(r8);
        String r11 = r6.value;
        Intrinsics.checkNotNullExpressionValue(r11, "newIt.value");
        r7.setValue(r11);
        r2.getList().add(r7);
        goto L9
    L15:
        String r12 = r6.value;
        Intrinsics.checkNotNullExpressionValue(r12, "newIt.value");
        r2.setNick(r12);
        goto L9
    L12:
        String r13 = r6.value;
        Intrinsics.checkNotNullExpressionValue(r13, "newIt.value");
        r2.setId(r13);
    L17:
        r0.add(r2);
        goto L4
    L18:
        return r0;
    }

    @Override // com.yy.hiyo.channel.base.service.m1
    @NotNull
    public TeamUpCardItemList wq(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        if (S().getTeamUpCardMap().get(r3) != null) goto L5;
        S().getTeamUpCardMap().put(r3, new TeamUpCardItemList());
    L5:
        TeamUpCardItemList r4 = S().getTeamUpCardMap().get(r3);
        Intrinsics.e(r4);
        return r4;
    }

    @Override // com.yy.hiyo.channel.base.service.m1
    public void xJ() {
        com.yy.hiyo.proto.r.o().S(this.i);
    }

    @Override // com.yy.hiyo.channel.base.service.m1
    @Nullable
    public String yM(@Nullable String r2) {
        return S().getGameConfigBgMap().get(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.m1
    public void yj(@NotNull String r4, @NotNull String r5, @Nullable String r6) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        Intrinsics.checkNotNullParameter(r5, "title");
        if (TextUtils.isEmpty(r6) == false) goto L5;
        r6 = " ";
    L5:
        sb.a r0 = sb.b;
        Intrinsics.e(r6);
        int r1 = r0.b(r6);
        List<GameFieldValue> r2 = O(r6);
        UpdateTeamReq r7 = new UpdateTeamReq.Builder().seat_num(Integer.valueOf(r1)).title(r5).gid(r6).info(r2).build();
        com.yy.hiyo.proto.r.o().I(r4, r7, new s());
    }
}
