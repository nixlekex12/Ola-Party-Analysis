package com.yy.hiyo.channel.plugins.teamup.push;

import android.content.Context;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.unifyconfig.config.sb;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.TeamUpUserConfig;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.teamup.base.push.bean.TeamUpRecommendRoomBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.g0;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import net.ihago.room.srv.teamupmatch.GetRecommendRoomRes;
import net.ihago.room.srv.teamupmatch.RecommendRoomInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class TeamUpNotifyController extends com.yy.framework.core.l {

    @NotNull
    private final com.yy.framework.core.m a;

    @NotNull
    private final kotlin.j b;

    static final class a<T> implements androidx.core.util.a {
        public static final a<T> a = null;

        static {
            a = new a();
        }

        a() {
        }

        @Override // androidx.core.util.a
        public final void accept(Object r3) {
            com.yy.base.logger.m.l("TeamUpNotifyController", "showTeamUpNotify success", new Object[0]);
        }
    }

    static final class b<T> implements androidx.core.util.a {
        public static final b<T> a = null;

        static {
            a = new b();
        }

        b() {
        }

        @Override // androidx.core.util.a
        public final void accept(Object r3) {
            com.yy.base.logger.m.l("TeamUpNotifyController", "showTeamUpNotify2 success", new Object[0]);
        }
    }

    public static final class c implements TeamUpNotifyView.b {

        @NotNull
        private final Runnable a;
        final /* synthetic */ Function0<Unit> b;

        c(final TeamUpNotifyView r1, Function0<Unit> r2) {
            this.b = r2;
            this.a = new j(r1);
        }

        public static /* synthetic */ void e(TeamUpNotifyView r0) {
            f(r0);
        }

        private static final void f(TeamUpNotifyView r1) {
            Intrinsics.checkNotNullParameter(r1, "$this_apply");
            r1.Ec();
        }

        @Override // com.yy.hiyo.channel.plugins.teamup.push.TeamUpNotifyView.b
        public void Y() {
        }

        @Override // com.yy.hiyo.channel.plugins.teamup.push.TeamUpNotifyView.b
        public void a(@NotNull TeamUpNotifyView r3) {
            Intrinsics.checkNotNullParameter(r3, "v");
            u.Y(this.a);
            u.X(this.a, 5000);
        }

        @Override // com.yy.hiyo.channel.plugins.teamup.push.TeamUpNotifyView.b
        public void b(@NotNull TeamUpNotifyView r2) {
            Intrinsics.checkNotNullParameter(r2, "v");
            this.b.invoke();
        }

        @Override // com.yy.hiyo.channel.plugins.teamup.push.TeamUpNotifyView.b
        public void c(@NotNull TeamUpNotifyView r3) {
            Intrinsics.checkNotNullParameter(r3, "v");
            u.Y(this.a);
            u.X(this.a, 5000);
        }

        @Override // com.yy.hiyo.channel.plugins.teamup.push.TeamUpNotifyView.b
        public void d(@NotNull TeamUpNotifyView r2) {
            Intrinsics.checkNotNullParameter(r2, "v");
            u.Y(this.a);
        }
    }

    public static final class d implements TeamUpNotifyView.a {
        final /* synthetic */ Function0<Unit> a;
        final /* synthetic */ TeamUpRecommendRoomBean b;

        d(Function0<Unit> r1, TeamUpRecommendRoomBean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.plugins.teamup.push.TeamUpNotifyView.a
        public void a(@NotNull String r11) {
            Intrinsics.checkNotNullParameter(r11, "cid");
            this.a.invoke();
            v r0 = v.r();
            Message r1 = Message.obtain();
            r1.what = com.yy.appbase.a.d.f;
            EnterParam r12 = EnterParam.obtain(r11, EnterParam.e.x);
            r12.setExtra("back_to_module", "team_up");
            r12.entryInfo = new EntryInfo(FirstEntType.OTHER_ROOM_LIST, null, null, 6, null);
            r1.obj = r12;
            r0.v(r1);
            if (Intrinsics.c(this.b.getStatisticEnterType(), "room") == false) goto L6;
            com.yy.yylite.commonbase.hiido.a r13 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "top_enterroom_window_click").p("room_id", this.b.getCid()).p("gid", this.b.getGid());
            Intrinsics.checkNotNullExpressionValue(r13, "obtain()\n               …    .put(\"gid\", data.gid)");
            com.yy.appbase.extensions.e.b(r13);
            return;
        }
    }

    public TeamUpNotifyController(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.a = r2;
        this.b = kotlin.k.b(TeamUpNotifyController$service$2.INSTANCE);
    }

    public static /* synthetic */ void AO(TeamUpNotifyController r0, TeamUpRecommendRoomBean r1) {
        NO(r0, r1);
    }

    public static final /* synthetic */ com.yy.framework.core.ui.f BO(TeamUpNotifyController r0) {
        return r0.mWindowMgr;
    }

    public static final /* synthetic */ com.yy.hiyo.teamup.base.push.a CO(TeamUpNotifyController r0) {
        return r0.DO();
    }

    private final com.yy.hiyo.teamup.base.push.a DO() {
        return (com.yy.hiyo.teamup.base.push.a) this.b.getValue();
    }

    private static final void EO(TeamUpNotifyController r2, Throwable r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.base.logger.m.l("TeamUpNotifyController", "showTeamUpNotify failed " + r3, new Object[0]);
        r2.KO().h(b.a, new h());
    }

    private static final void FO(Throwable r2) {
        com.yy.base.logger.m.l("TeamUpNotifyController", "showTeamUpNotify2 failed " + r2, new Object[0]);
    }

    private final void GO(TeamUpRecommendRoomBean r5) {
        EnterParam r0 = EnterParam.of(r5.getCid()).V();
        BaseImMsg r1 = new BaseImMsg();
        Long r2 = (Long) r.j0(r5.getUids());
        if (r2 == null) goto L5;
        long r3 = r2.longValue();
    L6:
        r1.setFrom(r3);
        com.yy.hiyo.channel.base.bean.u r4 = new com.yy.hiyo.channel.base.bean.u(r0, r1, x0.k(R.string.team_up_invite_notify_msg));
        r4.b("channel_enter_from", Integer.valueOf(EnterParam.e.x));
        r4.b("back_to_module", "team_up");
        r4.b("gid", r5.getGid());
        r4.b("statistic_enter_type", r5.getStatisticEnterType());
        Message r6 = Message.obtain();
        r6.what = com.yy.framework.core.d.SHOW_CHANNEL_TOAST_MSG;
        r6.arg1 = 3;
        r6.obj = r4;
        v.r().v(r6);
        if (Intrinsics.c(r5.getStatisticEnterType(), "room") == false) goto L10;
        com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "top_enterroom_window_show").p("room_id", r5.getCid()).p("gid", r5.getGid());
        Intrinsics.checkNotNullExpressionValue(r7, "obtain()\n               …    .put(\"gid\", data.gid)");
        com.yy.appbase.extensions.e.b(r7);
        return;
    L10:
        return;
    L5:
        r3 = 0;
        goto L6
    }

    private final com.yy.base.taskexecutor.job.a<?> HO() {
        com.yy.base.logger.m.l("TeamUpNotifyController", "showTeamUpNotify", new Object[0]);
        com.yy.base.taskexecutor.job.a r0 = com.yy.base.taskexecutor.job.a.e(Unit.a).c(new f());
        Intrinsics.checkNotNullExpressionValue(r0, "just(Unit)\n            .…          }\n            }");
        com.yy.base.taskexecutor.job.a<?> r1 = com.yy.base.taskexecutor.job.d.c(r0, new TeamUpNotifyController$showTeamUpNotify$2(this)).c(new g(this));
        Intrinsics.checkNotNullExpressionValue(r1, "private fun showTeamUpNo…    )\n            }\n    }");
        return r1;
    }

    private static final void IO(Unit r10) {
        sb.a r11 = sb.b;
        int r0 = r11.d();
        long r1 = r11.c();
        boolean r12 = true;
        if (r0 > 0) goto L5;
    L7:
        boolean r6 = false;
    L8:
        if (r6 == false) goto L27;
        long r3 = d1.n("key_last_time_show_team_up_notify", 0);
        if (s1.r(r3, System.currentTimeMillis()) == true) goto L12;
        com.yy.base.logger.m.l("TeamUpNotifyController", "showTeamUpNotify 非同一日，重置次数", new Object[0]);
        d1.w("key_show_team_up_notify_times", 0);
    L12:
        int r7 = d1.l("key_show_team_up_notify_times", 0);
        if ((System.currentTimeMillis() - r3) < r1) goto L15;
        boolean r4 = true;
    L16:
        if (r4 == false) goto L25;
        if (r7 < r0) goto L20;
        r12 = false;
    L20:
        if (r12 == false) goto L23;
        return;
    L23:
        throw new IllegalStateException(("showTeamUpNotify 当天已经超过次数 " + r0 + " 次").toString());
    L25:
        throw new IllegalStateException(("showTeamUpNotify 距离上次间隔不足 " + s1.c.c(r1) + " 分钟").toString());
    L15:
        r4 = false;
        goto L16
    L27:
        throw new IllegalStateException("showTeamUpNotify config invalid".toString());
    L5:
        if (r1 <= 0) goto L7;
        r6 = true;
        goto L8
    }

    private static final void JO(TeamUpNotifyController r1, TeamUpRecommendRoomBean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r2.setStatisticEnterType("channel");
        Intrinsics.checkNotNullExpressionValue(r2, RemoteMessageConst.DATA);
        r1.GO(r2);
        d1.x("key_last_time_show_team_up_notify", System.currentTimeMillis());
        d1.w("key_show_team_up_notify_times", d1.l("key_show_team_up_notify_times", 0) + 1);
    }

    private final com.yy.base.taskexecutor.job.a<?> KO() {
        com.yy.base.logger.m.l("TeamUpNotifyController", "showTeamUpNotify2", new Object[0]);
        com.yy.base.taskexecutor.job.a r0 = com.yy.base.taskexecutor.job.d.c(com.yy.base.taskexecutor.job.d.c(com.yy.base.taskexecutor.job.d.f(m1.class), TeamUpNotifyController$showTeamUpNotify2$1.INSTANCE), TeamUpNotifyController$showTeamUpNotify2$2.INSTANCE).c(new com.yy.hiyo.channel.plugins.teamup.push.a());
        Intrinsics.checkNotNullExpressionValue(r0, "ITeamUpGameService::clas…          }\n            }");
        com.yy.base.taskexecutor.job.a<?> r1 = com.yy.base.taskexecutor.job.d.c(r0, TeamUpNotifyController$showTeamUpNotify2$4.INSTANCE).j().f(new com.yy.hiyo.channel.plugins.teamup.push.b()).i().c(new com.yy.hiyo.channel.plugins.teamup.push.c(this));
        Intrinsics.checkNotNullExpressionValue(r1, "ITeamUpGameService::clas…          )\n            }");
        return r1;
    }

    private static final void LO(TeamUpUserConfig r6) {
        if (r6.getRecentPlayGangUp30Min() == false) goto L23;
        int r7 = sb.b.e();
        boolean r0 = true;
        if (r7 <= 0) goto L7;
        boolean r2 = true;
    L8:
        if (r2 == false) goto L21;
        if (s1.r(d1.n("key_last_time_show_team_up_room_notify", 0), System.currentTimeMillis()) == true) goto L13;
        com.yy.base.logger.m.l("TeamUpNotifyController", "showTeamUpNotify2 非同一日，重置次数", new Object[0]);
        d1.w("key_show_team_up_room_notify_times", 0);
    L13:
        if (d1.l("key_show_team_up_room_notify_times", 0) < r7) goto L16;
        r0 = false;
    L16:
        if (r0 == false) goto L19;
        return;
    L19:
        throw new IllegalStateException(("showTeamUpNotify2 当天已经超过次数 " + r7 + " 次").toString());
    L21:
        throw new IllegalStateException("showTeamUpNotify2 notify max less or equals than 0".toString());
    L7:
        r2 = false;
        goto L8
    L23:
        throw new IllegalStateException("showTeamUpNotify2 recent gang up time less than 30 min".toString());
    }

    private static final TeamUpRecommendRoomBean MO(GetRecommendRoomRes r10) {
        String r0 = r10.room.cid;
        Intrinsics.checkNotNullExpressionValue(r0, "recommendRoomRes.room.cid");
        if (r0.length() <= 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L26;
        TeamUpRecommendRoomBean r2 = new TeamUpRecommendRoomBean();
        String r3 = r10.room.cid;
        Intrinsics.checkNotNullExpressionValue(r3, "recommendRoomRes.room.cid");
        r2.setCid(r3);
        String r4 = r10.room.gid;
        Intrinsics.checkNotNullExpressionValue(r4, "recommendRoomRes.room.gid");
        r2.setGid(r4);
        List<RecommendRoomInfo.SeatInfo> r5 = r10.room.seats;
        Intrinsics.checkNotNullExpressionValue(r5, "recommendRoomRes.room.seats");
        Iterator<T> r6 = r5.iterator();
    L9:
        if (r6.hasNext() == false) goto L17;
        RecommendRoomInfo.SeatInfo r7 = (RecommendRoomInfo.SeatInfo) r6.next();
        Long r8 = r10.room.owner;
        Intrinsics.checkNotNullExpressionValue(r8, "recommendRoomRes.room.owner");
        if (r8.longValue() <= 0) goto L15;
        if (Intrinsics.c(r10.room.owner, r7.uid) == false) goto L15;
        List<Long> r9 = r2.getUids();
        Long r11 = r7.uid;
        Intrinsics.checkNotNullExpressionValue(r11, "seatUser.uid");
        r9.add(0, r11);
    L15:
        List<Long> r12 = r2.getUids();
        Long r13 = r7.uid;
        Intrinsics.checkNotNullExpressionValue(r13, "seatUser.uid");
        r12.add(r13);
        goto L9
    L17:
        if (r2.getUids().size() >= 5) goto L23;
        List<Long> r14 = r2.getUids();
        IntRange r15 = kotlin.ranges.l.o(0, 5 - r2.getUids().size());
        ArrayList r16 = new ArrayList(r.w(r15, 10));
        Iterator<Integer> r17 = r15.iterator();
    L20:
        if (r17.hasNext() == false) goto L22;
        ((g0) r17).nextInt();
        r16.add(0L);
        goto L20
    L22:
        r14.addAll(r16);
    L23:
        r2.setStatisticEnterType("room");
        return r2;
    L26:
        throw new IllegalStateException("showTeamUpNotify2 recommend room cid is null or empty".toString());
    L5:
        r1 = false;
        goto L6
    }

    private static final void NO(TeamUpNotifyController r1, TeamUpRecommendRoomBean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "teamUpRecommendData");
        r1.OO(r2);
        d1.w("key_show_team_up_room_notify_times", d1.l("key_show_team_up_room_notify_times", 0) + 1);
        d1.x("key_last_time_show_team_up_room_notify", System.currentTimeMillis());
    }

    private final void OO(TeamUpRecommendRoomBean r10) {
        com.yy.base.logger.m.l("TeamUpNotifyController", "showTeamUpSpecialNotifyView", new Object[0]);
        Context r4 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r4, "mContext");
        final TeamUpNotifyView r0 = new TeamUpNotifyView(r4, null, 0, 6, null);
        Function0<Unit> r1 = new TeamUpNotifyController$showTeamUpSpecialNotifyView$showNotifyView$1(this, r0);
        final Function0<Unit> r2 = new TeamUpNotifyController$showTeamUpSpecialNotifyView$hideNotifyView$1(this, r0);
        r0.setData(r10);
        r0.setPushAnimListener(new c(r0, r2));
        r0.setClickListener(new d(r2, r10));
        r1.invoke();
        u.X(new com.yy.hiyo.channel.plugins.teamup.push.d(r2), 5000);
        if (Intrinsics.c(r10.getStatisticEnterType(), "room") == false) goto L6;
        com.yy.yylite.commonbase.hiido.a r11 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "top_enterroom_window_show").p("room_id", r10.getCid()).p("gid", r10.getGid());
        Intrinsics.checkNotNullExpressionValue(r11, "obtain()\n               …    .put(\"gid\", data.gid)");
        com.yy.appbase.extensions.e.b(r11);
        return;
    }

    private static final void PO(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    public static /* synthetic */ void tO(TeamUpUserConfig r0) {
        LO(r0);
    }

    public static /* synthetic */ void uO(Function0 r0) {
        PO(r0);
    }

    public static /* synthetic */ void vO(TeamUpNotifyController r0, TeamUpRecommendRoomBean r1) {
        JO(r0, r1);
    }

    public static /* synthetic */ void wO(TeamUpNotifyController r0, Throwable r1) {
        EO(r0, r1);
    }

    public static /* synthetic */ void xO(Unit r0) {
        IO(r0);
    }

    public static /* synthetic */ void yO(Throwable r0) {
        FO(r0);
    }

    public static /* synthetic */ TeamUpRecommendRoomBean zO(GetRecommendRoomRes r0) {
        return MO(r0);
    }

    @NotNull
    public final com.yy.framework.core.m getEnv() {
        return this.a;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
        if (r6.what != com.yy.appbase.a.r.e) goto L14;
        com.yy.base.logger.m.l("TeamUpNotifyController", "handleMessage TeamUpListDef.SHOW_TEAM_UP_NOTIFY", new Object[0]);
        TeamUpRecommendRoomBean r0 = new TeamUpRecommendRoomBean();
        r0.setCid("C_1446386804457546460_V1_ID_881_ID");
        r0.setGid("MLBB");
        r0.getUids().add(101706966L);
        if (r0.getUids().size() >= 5) goto L11;
        List<Long> r1 = r0.getUids();
        IntRange r7 = kotlin.ranges.l.o(0, 5 - r0.getUids().size());
        ArrayList r2 = new ArrayList(r.w(r7, 10));
        Iterator<Integer> r8 = r7.iterator();
    L8:
        if (r8.hasNext() == false) goto L10;
        ((g0) r8).nextInt();
        r2.add(0L);
        goto L8
    L10:
        r1.addAll(r2);
    L11:
        OO(r0);
        KO();
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@NotNull y r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.NOTIFICATION);
        if (r3.a != com.yy.framework.core.e.k) goto L6;
        HO().h(a.a, new e(this));
        return;
    }
}
