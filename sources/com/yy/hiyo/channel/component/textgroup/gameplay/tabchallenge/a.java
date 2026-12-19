package com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.callback.m;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.teamBattle.CancleChallengeReq;
import net.ihago.channel.srv.teamBattle.CancleChallengeRes;
import net.ihago.channel.srv.teamBattle.ECode;
import net.ihago.channel.srv.teamBattle.GetChallengeConfigReq;
import net.ihago.channel.srv.teamBattle.GetChallengeConfigRes;
import net.ihago.channel.srv.teamBattle.GetRankFirstPersonReq;
import net.ihago.channel.srv.teamBattle.GetRankFirstPersonRes;
import net.ihago.channel.srv.teamBattle.MakeChallengeReq;
import net.ihago.channel.srv.teamBattle.MakeChallengeRes;
import net.ihago.channel.srv.teamBattle.RankItem;
import net.ihago.channel.srv.teamBattle.RankType;
import net.ihago.channel.srv.teamBattle.ReportChallengerStatusReq;
import net.ihago.channel.srv.teamBattle.ReportChallengerStatusRes;
import net.ihago.channel.srv.teamBattle.RequestChallengeReq;
import net.ihago.channel.srv.teamBattle.RequestChallengeRes;
import net.ihago.channel.srv.teamBattle.SendWinStreakCardReq;
import net.ihago.channel.srv.teamBattle.SendWinStreakCardRes;
import net.ihago.channel.srv.teamBattle.UserInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    public static final C1367a a = null;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.a$a, reason: collision with other inner class name */
    public static final class C1367a {
        private C1367a() {
        }

        public /* synthetic */ C1367a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends k<CancleChallengeRes> {
        final /* synthetic */ a g;
        final /* synthetic */ m<Long> h;

        b(a r1, m<Long> r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((CancleChallengeRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((CancleChallengeRes) r1, r2, r4);
        }

        public void x(@NotNull CancleChallengeRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.w(r2, r3, r5);
            a.a(this.g, r3);
            m<Long> r4 = this.h;
            if (r4 == null) goto L5;
            r4.onSuccess(Long.valueOf(r3));
        L5:
            com.yy.base.logger.m.l("ChallengeDataModel", "cancelChallenge code = %s, msg =%s", new Object[]{Long.valueOf(r3), r5});
        }
    }

    public static final class c extends k<MakeChallengeRes> {
        final /* synthetic */ a g;

        c(a r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((MakeChallengeRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((MakeChallengeRes) r1, r2, r4);
        }

        public void x(@NotNull MakeChallengeRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.w(r2, r3, r5);
            a.a(this.g, r3);
            r.u(r3);
            com.yy.base.logger.m.l("ChallengeDataModel", "createChallenge code = %s, msg =%s", new Object[]{Long.valueOf(r3), r5});
        }
    }

    public static final class d extends k<GetChallengeConfigRes> {
        final /* synthetic */ a g;
        final /* synthetic */ m<List<Integer>> h;

        d(a r1, m<List<Integer>> r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetChallengeConfigRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetChallengeConfigRes) r1, r2, r4);
        }

        public void x(@NotNull GetChallengeConfigRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.w(r2, r3, r5);
            a.a(this.g, r3);
            if (q(r3) == false) goto L7;
            m<List<Integer>> r0 = this.h;
            if (r0 == null) goto L7;
            r0.onSuccess(r2.winstreakConfs);
        L7:
            com.yy.base.logger.m.l("ChallengeDataModel", "showChallengeSettingPage code = %s, msg =%s", new Object[]{Long.valueOf(r3), r5});
        }
    }

    public static final class e extends k<GetRankFirstPersonRes> {
        final /* synthetic */ a g;
        final /* synthetic */ m<List<String>> h;

        e(a r1, m<List<String>> r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetRankFirstPersonRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetRankFirstPersonRes) r1, r2, r4);
        }

        public void x(@NotNull GetRankFirstPersonRes r10, long r11, @Nullable String r13) {
            Intrinsics.checkNotNullParameter(r10, CrashHianalyticsData.MESSAGE);
            super.w(r10, r11, r13);
            a.a(this.g, r11);
            Map<Integer, RankItem> r12 = r10.firstMap;
            RankItem r0 = r12.get(Integer.valueOf(RankType.Rank1v1.getValue()));
            RankItem r1 = r12.get(Integer.valueOf(RankType.Rankchallenge.getValue()));
            RankItem r14 = r12.get(Integer.valueOf(RankType.RankMulti.getValue()));
            ArrayList r2 = new ArrayList();
            if (r0 == null) goto L9;
            UserInfo r3 = r0.userinfo;
            if (r3 == null) goto L9;
            Long r6 = r3.uid;
            Intrinsics.checkNotNullExpressionValue(r6, "it.uid");
            if (r6.longValue() <= 0) goto L9;
            r2.add(r3.avatar);
        L9:
            if (r1 == null) goto L15;
            UserInfo r4 = r1.userinfo;
            if (r4 == null) goto L15;
            Long r5 = r4.uid;
            Intrinsics.checkNotNullExpressionValue(r5, "it.uid");
            if (r5.longValue() <= 0) goto L15;
            r2.add(r4.avatar);
        L15:
            if (r14 == null) goto L22;
            UserInfo r15 = r14.userinfo;
            if (r15 == null) goto L22;
            Long r7 = r15.uid;
            Intrinsics.checkNotNullExpressionValue(r7, "it.uid");
            if (r7.longValue() <= 0) goto L22;
            r2.add(r15.avatar);
        L22:
            if (q(r11) == false) goto L26;
            m<List<String>> r16 = this.h;
            if (r16 == null) goto L26;
            r16.onSuccess(r2);
        L26:
            com.yy.base.logger.m.l("ChallengeDataModel", "reportChallengeStatus code = %s, msg =%s", new Object[]{Long.valueOf(r11), r13});
        }
    }

    public static final class f extends k<ReportChallengerStatusRes> {
        final /* synthetic */ a g;

        f(a r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ReportChallengerStatusRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ReportChallengerStatusRes) r1, r2, r4);
        }

        public void x(@NotNull ReportChallengerStatusRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.w(r2, r3, r5);
            a.a(this.g, r3);
            com.yy.base.logger.m.l("ChallengeDataModel", "reportChallengeStatus code = %s, msg =%s", new Object[]{Long.valueOf(r3), r5});
        }
    }

    public static final class g extends k<RequestChallengeRes> {
        final /* synthetic */ a g;
        final /* synthetic */ m<Long> h;

        g(a r1, m<Long> r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((RequestChallengeRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((RequestChallengeRes) r1, r2, r4);
        }

        public void x(@NotNull RequestChallengeRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.w(r2, r3, r5);
            a.a(this.g, r3);
            if (q(r3) == false) goto L5;
            this.h.onSuccess(Long.valueOf(r3));
        L5:
            com.yy.base.logger.m.l("ChallengeDataModel", "requstChallenge code = %s, msg =%s", new Object[]{Long.valueOf(r3), r5});
        }
    }

    public static final class h extends k<SendWinStreakCardRes> {
        final /* synthetic */ a g;

        h(a r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SendWinStreakCardRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SendWinStreakCardRes) r1, r2, r4);
        }

        public void x(@NotNull SendWinStreakCardRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.w(r2, r3, r5);
            a.a(this.g, r3);
            com.yy.base.logger.m.l("ChallengeDataModel", "sendStrakCard code = %s, msg =%s", new Object[]{Long.valueOf(r3), r5});
        }
    }

    static {
        a = new C1367a(null);
    }

    public a() {
    }

    public static final /* synthetic */ void a(a r0, long r1) {
        r0.c(r1);
    }

    private final void c(long r4) {
        if (r4 != ECode.NONE_CHALLENGE.getValue()) goto L7;
        String r5 = x0.k(R.string.short_tips_no_challenge);
        String r6 = "getString(R.string.short_tips_no_challenge)";
    L5:
        Intrinsics.checkNotNullExpressionValue(r5, r6);
        ToastUtils.q(com.yy.base.g.b, r5, 0);
        return;
    L7:
        if (r4 != ECode.HAS_CHALLENGE_CREATED.getValue()) goto L10;
        r5 = x0.k(R.string.short_tips_has_challenge);
        r6 = "getString(R.string.short_tips_has_challenge)";
        goto L5
    L10:
        if (r4 != ECode.HAS_BEGON_CHALLENGE.getValue()) goto L13;
        r5 = x0.k(R.string.short_tips_already_start);
        r6 = "getString(R.string.short_tips_already_start)";
        goto L5
    L13:
        if (r4 != ECode.HAS_OVER_CHALLENGE.getValue()) goto L16;
        r5 = x0.k(R.string.short_tips_over);
        r6 = "getString(R.string.short_tips_over)";
        goto L5
    L16:
        if (r4 != ECode.GAME_NOT_EXIST.getValue()) goto L19;
        r5 = x0.k(R.string.short_tips_not_exit);
        r6 = "getString(R.string.short_tips_not_exit)";
        goto L5
    L19:
        if (r4 != ECode.CHALLENGER_DOWNLOADING.getValue()) goto L22;
        r5 = x0.k(R.string.short_tips_downloading);
        r6 = "getString(R.string.short_tips_downloading)";
        goto L5
    L22:
        if (r4 != ECode.GAME_MAINTAINING.getValue()) goto L26;
        r5 = x0.k(R.string.short_tips_maintaining);
        r6 = "getString(R.string.short_tips_maintaining)";
        goto L5
    }

    public final void b(@NotNull String r3, @NotNull String r4, @NotNull m<Long> r5) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r4, "teamId");
        Intrinsics.checkNotNullParameter(r5, "callBack");
        CancleChallengeReq r6 = new CancleChallengeReq.Builder().teamId(r4).build();
        r.o().N(r3, r6, new b(this, r5));
    }

    public final void d(@NotNull String r2, int r3, @NotNull List<String> r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r4, "gidList");
        MakeChallengeReq r5 = new MakeChallengeReq.Builder().challengeConf(Integer.valueOf(r3)).gid(r4).build();
        r.o().N(r2, r5, new c(this));
    }

    public final void e(@NotNull String r4, @Nullable m<List<Integer>> r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        GetChallengeConfigReq r0 = new GetChallengeConfigReq.Builder().build();
        r.o().N(r4, r0, new d(this, r5));
    }

    public final void f(@NotNull String r4, @NotNull m<List<String>> r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r5, "callBack");
        GetRankFirstPersonReq r0 = new GetRankFirstPersonReq.Builder().build();
        r.o().N(r4, r0, new e(this, r5));
    }

    public final void g(@NotNull String r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r4, "teamId");
        Intrinsics.checkNotNullParameter(r5, "gameId");
        ReportChallengerStatusReq r6 = new ReportChallengerStatusReq.Builder().teamID(r4).uID(Long.valueOf(com.yy.appbase.account.b.n())).build();
        r.o().N(r3, r6, new f(this));
    }

    public final void h(@NotNull String r2, @NotNull String r3, long r4, @NotNull m<Long> r6) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r3, "teamId");
        Intrinsics.checkNotNullParameter(r6, "callBack");
        RequestChallengeReq r5 = new RequestChallengeReq.Builder().teamID(r3).deferUID(Long.valueOf(r4)).build();
        r.o().N(r2, r5, new g(this, r6));
    }

    public final void i(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        SendWinStreakCardReq r0 = new SendWinStreakCardReq.Builder().uid(Long.valueOf(com.yy.appbase.account.b.n())).cid(r4).build();
        r.o().N(r4, r0, new h(this));
    }
}
