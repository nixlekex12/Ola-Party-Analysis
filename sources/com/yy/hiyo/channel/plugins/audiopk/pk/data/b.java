package com.yy.hiyo.channel.plugins.audiopk.pk.data;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import biz.SeatUser;
import biz.UserInfo;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.p1;
import com.yy.hiyo.pk.base.audio.bean.f;
import com.yy.hiyo.pk.base.audio.bean.g;
import com.yy.hiyo.pk.base.audio.bean.h;
import com.yy.hiyo.pk.base.audio.bean.i;
import com.yy.hiyo.pk.base.audio.bean.j;
import com.yy.hiyo.pk.base.audio.bean.k;
import com.yy.hiyo.pk.base.audio.bean.m;
import com.yy.hiyo.pk.base.audio.bean.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.roompk.CatchUpAdjustNotify;
import net.ihago.channel.srv.roompk.CatchUpFailNotify;
import net.ihago.channel.srv.roompk.CatchUpNotify;
import net.ihago.channel.srv.roompk.CatchUpSuccessNotify;
import net.ihago.channel.srv.roompk.ContriShortNotify;
import net.ihago.channel.srv.roompk.GiftInfo;
import net.ihago.channel.srv.roompk.PlayAgainStatus;
import net.ihago.channel.srv.roompk.PunishNotify;
import net.ihago.channel.srv.roompk.RankItem;
import net.ihago.channel.srv.roompk.ReadyNotify;
import net.ihago.channel.srv.roompk.ResultNotify;
import net.ihago.channel.srv.roompk.ScoreNotify;
import net.ihago.channel.srv.roompk.Seat;
import net.ihago.channel.srv.roompk.SeatScore;
import net.ihago.channel.srv.roompk.StartNotify;
import net.ihago.channel.srv.roompk.StateAdjustNotify;
import net.ihago.channel.srv.roompk.Status;
import net.ihago.channel.srv.roompk.Team;
import net.ihago.channel.srv.roompk.TeamTheme;
import net.ihago.channel.srv.roompk.Teams;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public class b implements com.yy.hiyo.pk.base.audio.a, com.yy.hiyo.pk.base.audio.b {
    private boolean A;

    @Nullable
    private com.yy.hiyo.pk.base.audio.bean.d B;

    @NotNull
    private t<com.yy.hiyo.pk.base.audio.bean.c> C;
    private long D;

    @Nullable
    private List<UserInfo> E;
    private long F;

    @Nullable
    private Runnable G;

    @NotNull
    private String a;
    private int b;
    private long c;

    @NotNull
    private final com.yy.appbase.safelivedata.a<com.yy.appbase.eventobserver.a<f>> d;

    @NotNull
    private final com.yy.appbase.safelivedata.a<com.yy.appbase.eventobserver.a<Long>> f;
    private long g;

    @Nullable
    private m h;

    @Nullable
    private i i;

    @Nullable
    private m j;

    @Nullable
    private i k;

    @NotNull
    private final List<j> l;

    @NotNull
    private final List<j> m;

    @NotNull
    private final t<Integer> n;

    @Nullable
    private String o;
    private long p;

    @Nullable
    private h q;

    @Nullable
    private com.yy.hiyo.pk.base.audio.bean.b r;

    @NotNull
    private final List<com.yy.hiyo.pk.base.audio.bean.a> s;

    @NotNull
    private List<UserInfo> t;

    @NotNull
    private final List<com.yy.hiyo.pk.base.audio.bean.a> u;

    @NotNull
    private List<UserInfo> v;
    private int w;

    @NotNull
    private final t<Integer> x;

    @Nullable
    private k y;

    @NotNull
    private final t<k> z;

    public b() {
        this.a = "";
        this.d = new com.yy.appbase.safelivedata.a();
        this.f = new com.yy.appbase.safelivedata.a();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.n = new com.yy.appbase.safelivedata.a();
        this.s = new ArrayList();
        this.t = new ArrayList();
        this.u = new ArrayList();
        this.v = new ArrayList();
        this.x = new com.yy.appbase.safelivedata.a();
        this.z = new com.yy.appbase.safelivedata.a();
        this.C = new com.yy.appbase.safelivedata.a();
    }

    private final void X(List<Seat> r5, List<j> r6, k r7, String r8) {
        Iterator<T> r9 = r5.iterator();
    L4:
        if (r9.hasNext() == false) goto L16;
        Seat r0 = (Seat) r9.next();
        j r1 = j.g.b(r0);
        if (r7 == null) goto L15;
        if (Intrinsics.c(r7.a(), r8) == false) goto L15;
        int r3 = (int) r7.b();
        Integer r2 = r0.user.seat;
        if (r2 == null) goto L15;
        if (r3 != r2.intValue()) goto L15;
        r1.k(true);
    L15:
        r6.add(r1);
        goto L4
    }

    public static /* synthetic */ void g(b r0) {
        j(r0);
    }

    private final void h() {
        this.F = System.currentTimeMillis();
        getOwnLastJoinUsers().clear();
        if (this.E == null) goto L7;
        List<UserInfo> r0 = getOwnLastJoinUsers();
        List<UserInfo> r2 = this.E;
        Intrinsics.e(r2);
        r0.addAll(r2);
        this.E = null;
        UserInfo r3 = (UserInfo) r.v0(getOwnLastJoinUsers());
        if (r3 == null) goto L7;
        C(new com.yy.hiyo.pk.base.audio.bean.d(r3, 1, false, true, 4, null));
    L7:
        this.G = null;
        t(this, false, 1, null);
    }

    private final void i(List<UserInfo> r12, List<UserInfo> r13, boolean r14) {
        if (this.G == null) goto L5;
        boolean r0 = true;
    L6:
        long r2 = System.currentTimeMillis();
        UserInfo r4 = (UserInfo) r.v0(r12);
        if (r4 == null) goto L16;
        Long r5 = r4.uid;
        long r7 = com.yy.appbase.account.b.n();
        if (r5 == null) goto L16;
        if (r5.longValue() != r7) goto L16;
        if (Math.abs(r2 - this.F) >= 5000) goto L16;
        r0 = true;
    L16:
        if (r0 == true) goto L21;
        this.F = System.currentTimeMillis();
        r12.clear();
        r12.addAll(r13);
        UserInfo r3 = (UserInfo) r.v0(r12);
        if (r3 == null) goto L28;
        C(new com.yy.hiyo.pk.base.audio.bean.d(r3, 1, !r14, true));
        return;
    L28:
        return;
    L21:
        if ((!r13.isEmpty()) == false) goto L23;
        ArrayList r15 = new ArrayList(r13);
    L24:
        this.E = r15;
        if (this.G != null) goto L30;
        Runnable r16 = new a(this);
        this.G = r16;
        u.X(r16, 5000);
        return;
    L30:
        return;
    L23:
        r15 = null;
        goto L24
    L5:
        r0 = false;
        goto L6
    }

    private static final void j(b r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.h();
    }

    private final void k() {
        D("");
        I(0);
        J(0);
        v(0);
        A(null);
        x(null);
        z(null);
        w(null);
        F(null);
        G(0);
        H(null);
        y(false);
        C(null);
        getOwnContributionUsers().clear();
        getOtherContributionUsers().clear();
        getOwnLastJoinUsers().clear();
        getOtherLastJoinUsers().clear();
        this.w = 0;
        c().n(getPkSeatAlert());
        e().q(null);
        this.F = 0;
        this.E = null;
        Runnable r0 = this.G;
        if (r0 == null) goto L5;
        u.Z(r0);
    L5:
        this.G = null;
    }

    private final j o(List<j> r5, long r6) {
        Iterator<T> r7 = r5.iterator();
    L4:
        if (r7.hasNext() == false) goto L11;
        j r0 = (j) r7.next();
        Long r1 = r0.d().uid;
        if (r1 == null) goto L4;
        if (r1.longValue() != r6) goto L4;
        return r0;
    L11:
        return null;
    }

    private final boolean q(int r1, int r2, int r3) {
        if (r2 != r3) goto L5;
        if (r2 >= r1) goto L5;
        return true;
    L5:
        return false;
    }

    private final boolean r(List<j> r6, List<j> r7, List<j> r8, List<j> r9) {
        if (r6.size() == r7.size()) goto L5;
    L28:
        return true;
    L5:
        if (r8.size() != r9.size()) goto L28;
        Iterator<T> r10 = r7.iterator();
        int r1 = 0;
    L9:
        if (r10.hasNext() == false) goto L17;
        Object r3 = r10.next();
        int r4 = r1 + 1;
        if (r1 >= 0) goto L14;
        r.v();
    L14:
        if (Intrinsics.c(r6.get(r1).d().uid, ((j) r3).d().uid) == false) goto L15;
        r1 = r4;
        goto L9
    L15:
        return true;
    L17:
        Iterator<T> r11 = r9.iterator();
        int r12 = 0;
    L19:
        if (r11.hasNext() == false) goto L27;
        Object r13 = r11.next();
        int r2 = r12 + 1;
        if (r12 >= 0) goto L24;
        r.v();
    L24:
        if (Intrinsics.c(r8.get(r12).d().uid, ((j) r13).d().uid) == false) goto L25;
        r12 = r2;
        goto L19
    L25:
        return true;
    L27:
        return false;
    }

    private final void s(boolean r2) {
        if (r2 == false) goto L4;
        t<Integer> r3 = a();
        int r0 = 2;
    L5:
        r3.q(Integer.valueOf(r0));
        return;
    L4:
        r3 = a();
        r0 = 1;
        goto L5
    }

    static /* synthetic */ void t(b r0, boolean r1, int r2, Object r3) {
        if (r3 != null) goto L9;
        if ((r2 & 1) == 0) goto L6;
        r1 = false;
    L6:
        r0.s(r1);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: notifySeatsData");
    }

    private final void u() {
        if (getOwnTeam() != null) goto L5;
        return;
    L5:
        if (getOtherTeam() == null) goto L9;
        m r1 = getOwnTeam();
        Intrinsics.e(r1);
        int r2 = r1.d();
        m r3 = getOtherTeam();
        Intrinsics.e(r3);
        n r0 = new n(r2, r3.d());
        com.yy.base.logger.m.l("FTAPk_Data", "notifyTheme:" + r0, new Object[0]);
        com.yy.hiyo.channel.plugins.audiopk.widget.theme.b.a.M().n(r0);
        return;
    }

    public void A(@Nullable m r1) {
        this.h = r1;
    }

    public void B(long r1) {
        this.D = r1;
    }

    public void C(@Nullable com.yy.hiyo.pk.base.audio.bean.d r1) {
        this.B = r1;
    }

    public void D(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public void E(@Nullable h r1) {
        this.q = r1;
    }

    public void F(@Nullable String r1) {
        this.o = r1;
    }

    public void G(long r1) {
        this.p = r1;
    }

    public void H(@Nullable k r1) {
        this.y = r1;
    }

    public void I(int r1) {
        this.b = r1;
    }

    public void J(long r1) {
        this.c = r1;
    }

    public final void K(@NotNull PunishNotify r6) {
        Intrinsics.checkNotNullParameter(r6, "notify");
        if (isLegalPkState(getPkState(), 301, true) == true) goto L5;
        return;
    L5:
        Long r0 = r6.seconds;
        Intrinsics.checkNotNullExpressionValue(r0, "notify.seconds");
        J(r0.longValue());
        String r1 = r6.punish_text.get(SystemUtils.f());
        if (TextUtils.isEmpty(r1) == false) goto L8;
        r1 = r6.punish_text.get("en");
    L8:
        String r7 = r6.punish_id;
        Intrinsics.checkNotNullExpressionValue(r7, "notify.punish_id");
        if (r1 != null) goto L11;
        r1 = "";
    L11:
        E(new h(r7, r1));
        I(301);
        this.d.n(new com.yy.appbase.eventobserver.a(new f(getPkState(), getStateLeftSeconds())));
    }

    public final void L(@NotNull ReadyNotify r6) {
        Intrinsics.checkNotNullParameter(r6, "notify");
        boolean r0 = p1.m(getPkId(), r6.pk_id);
        if (isLegalPkState(getPkState(), 99, r0) == true) goto L5;
        return;
    L5:
        if (r0 == true) goto L7;
        k();
    L7:
        String r1 = r6.pk_id;
        Intrinsics.checkNotNullExpressionValue(r1, "notify.pk_id");
        D(r1);
        Long r2 = r6.seconds;
        Intrinsics.checkNotNullExpressionValue(r2, "notify.seconds");
        J(r2.longValue());
        Teams r7 = r6.teams;
        Intrinsics.checkNotNullExpressionValue(r7, "notify.teams");
        P(r7);
        I(99);
        this.d.n(new com.yy.appbase.eventobserver.a(new f(getPkState(), getStateLeftSeconds())));
    }

    public final void M(@NotNull ResultNotify r6) {
        Intrinsics.checkNotNullParameter(r6, "notify");
        if (isLegalPkState(getPkState(), 300, true) == true) goto L5;
        return;
    L5:
        F(r6.win_cid);
        Long r0 = r6.winning_streak;
        Intrinsics.checkNotNullExpressionValue(r0, "notify.winning_streak");
        G(r0.longValue());
        Long r1 = r6.seconds;
        Intrinsics.checkNotNullExpressionValue(r1, "notify.seconds");
        J(r1.longValue());
        getOwnContributionUsers().clear();
        List<RankItem> r7 = r6.contri_ranks;
        Intrinsics.checkNotNullExpressionValue(r7, "notify.contri_ranks");
        Iterator<T> r8 = r7.iterator();
    L7:
        if (r8.hasNext() == false) goto L13;
        RankItem r2 = (RankItem) r8.next();
        List<com.yy.hiyo.pk.base.audio.bean.a> r3 = getOwnContributionUsers();
        com.yy.hiyo.pk.base.audio.bean.a.C2210a r4 = com.yy.hiyo.pk.base.audio.bean.a.f;
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        m r5 = getOwnTeam();
        if (r5 == null) goto L11;
        int r9 = r5.d();
    L12:
        r3.add(r4.b(r2, r9));
        goto L7
    L11:
        r9 = TeamTheme.TEAM_THEME_ICE.getValue();
        goto L12
    L13:
        I(300);
        this.d.n(new com.yy.appbase.eventobserver.a(new f(getPkState(), getStateLeftSeconds())));
    }

    public final void N(@NotNull StartNotify r6) {
        Intrinsics.checkNotNullParameter(r6, "notify");
        boolean r0 = p1.m(getPkId(), r6.pk_id);
        if (isLegalPkState(getPkState(), 100, r0) == true) goto L5;
        return;
    L5:
        if (r0 == true) goto L7;
        k();
    L7:
        String r1 = r6.pk_id;
        Intrinsics.checkNotNullExpressionValue(r1, "notify.pk_id");
        D(r1);
        Long r2 = r6.seconds;
        Intrinsics.checkNotNullExpressionValue(r2, "notify.seconds");
        J(r2.longValue());
        Teams r7 = r6.teams;
        Intrinsics.checkNotNullExpressionValue(r7, "notify.teams");
        P(r7);
        I(100);
        this.d.n(new com.yy.appbase.eventobserver.a(new f(getPkState(), getStateLeftSeconds())));
    }

    public final void O(@NotNull Status r34, @Nullable PlayAgainStatus r35) {
        Intrinsics.checkNotNullParameter(r34, "status");
        boolean r3 = p1.m(getPkId(), r34.pk_id);
        int r4 = getPkState();
        Integer r5 = r34.state;
        Intrinsics.checkNotNullExpressionValue(r5, "status.state");
        if (isLegalPkState(r4, r5.intValue(), r3) == true) goto L5;
        return;
    L5:
        if (r3 == true) goto L7;
        k();
    L7:
        String r6 = r34.pk_id;
        Intrinsics.checkNotNullExpressionValue(r6, "status.pk_id");
        D(r6);
        Integer r7 = r34.state;
        Intrinsics.checkNotNullExpressionValue(r7, "status.state");
        I(r7.intValue());
        Long r8 = r34.state_left_seconds;
        Intrinsics.checkNotNullExpressionValue(r8, "status.state_left_seconds");
        J(r8.longValue());
        Long r9 = r34.left_seconds;
        Intrinsics.checkNotNullExpressionValue(r9, "status.left_seconds");
        v(r9.longValue());
        this.d.n(new com.yy.appbase.eventobserver.a(new f(getPkState(), getStateLeftSeconds())));
        if (r35 == null) goto L10;
        String r10 = r35.invite_id;
    L11:
        if (r10 != null) goto L13;
    L16:
        boolean r11 = true;
    L17:
        if (r11 == false) goto L19;
    L21:
        String r12 = r34.punish_id;
        Intrinsics.checkNotNullExpressionValue(r12, "status.punish_id");
        E(new h(r12, ""));
        F(r34.win_cid);
        Long r2 = r34.winning_streak;
        Intrinsics.checkNotNullExpressionValue(r2, "status.winning_streak");
        G(r2.longValue());
        m.a r13 = m.f;
        Team r14 = r34.teams.own_side;
        Intrinsics.checkNotNullExpressionValue(r14, "status.teams.own_side");
        A(r13.b(r14));
        Team r15 = r34.teams.other_side;
        Intrinsics.checkNotNullExpressionValue(r15, "status.teams.other_side");
        x(r13.b(r15));
        t<com.yy.hiyo.pk.base.audio.bean.c> r16 = e();
        com.yy.hiyo.pk.base.audio.bean.c.a r17 = com.yy.hiyo.pk.base.audio.bean.c.i;
        List<g> r18 = r17.b(r34.teams.own_side.prop_action_v2);
        List<g> r19 = r17.b(r34.teams.other_side.prop_action_v2);
        Long r20 = r34.teams.own_side.score;
        Intrinsics.checkNotNullExpressionValue(r20, "status.teams.own_side.score");
        long r110 = r20.longValue();
        Long r21 = r34.teams.other_side.score;
        Intrinsics.checkNotNullExpressionValue(r21, "status.teams.other_side.score");
        long r111 = r21.longValue();
        String r22 = r34.teams.own_side.label_icon;
        Intrinsics.checkNotNullExpressionValue(r22, "status.teams.own_side.label_icon");
        String r23 = r34.teams.own_side.label_jump;
        Intrinsics.checkNotNullExpressionValue(r23, "status.teams.own_side.label_jump");
        String r24 = r34.teams.other_side.label_icon;
        Intrinsics.checkNotNullExpressionValue(r24, "status.teams.other_side.label_icon");
        String r25 = r34.teams.other_side.label_jump;
        Intrinsics.checkNotNullExpressionValue(r25, "status.teams.other_side.label_jump");
        r16.q(new com.yy.hiyo.pk.base.audio.bean.c(r18, r19, r110, r111, r22, r23, r24, r25));
        Long r26 = r34.state_pk_finish_timestamp;
        Intrinsics.checkNotNullExpressionValue(r26, "status.state_pk_finish_timestamp");
        B(r26.longValue());
        String r27 = r34.catch_up_cid;
        m r28 = getOwnTeam();
        if (r28 == null) goto L24;
        String r29 = r28.b();
    L26:
        if (Intrinsics.c(r27, r29) == true) goto L35;
        String r30 = r34.catch_up_cid;
        m r31 = getOtherTeam();
        if (r31 == null) goto L30;
        String r32 = r31.b();
    L32:
        if (Intrinsics.c(r30, r32) == true) goto L35;
        String r33 = null;
        H(null);
    L40:
        ArrayList r36 = new ArrayList(this.l);
        this.l.clear();
        List<Seat> r37 = r34.teams.own_side.users;
        Intrinsics.checkNotNullExpressionValue(r37, "status.teams.own_side.users");
        List<j> r38 = this.l;
        k r39 = getPkSeatAlert();
        m r40 = getOwnTeam();
        if (r40 == null) goto L43;
        String r41 = r40.b();
    L44:
        X(r37, r38, r39, r41);
        ArrayList r42 = new ArrayList(this.m);
        this.m.clear();
        List<Seat> r43 = r34.teams.other_side.users;
        Intrinsics.checkNotNullExpressionValue(r43, "status.teams.other_side.users");
        List<j> r44 = this.m;
        k r45 = getPkSeatAlert();
        m r112 = getOtherTeam();
        if (r112 == null) goto L47;
        r33 = r112.b();
    L47:
        X(r43, r44, r45, r33);
        Team r46 = r34.teams.own_side;
        Intrinsics.checkNotNullExpressionValue(r46, "status.teams.own_side");
        z(r13.h(r46));
        Team r47 = r34.teams.other_side;
        Intrinsics.checkNotNullExpressionValue(r47, "status.teams.other_side");
        w(r13.h(r47));
        getOwnContributionUsers().clear();
        List<com.yy.hiyo.pk.base.audio.bean.a> r48 = getOwnContributionUsers();
        Team r49 = r34.teams.own_side;
        Intrinsics.checkNotNullExpressionValue(r49, "status.teams.own_side");
        r48.addAll(r13.d(r49));
        getOtherContributionUsers().clear();
        List<com.yy.hiyo.pk.base.audio.bean.a> r50 = getOtherContributionUsers();
        Team r51 = r34.teams.other_side;
        Intrinsics.checkNotNullExpressionValue(r51, "status.teams.other_side");
        r50.addAll(r13.d(r51));
        List<UserInfo> r52 = getOwnLastJoinUsers();
        Team r53 = r34.teams.own_side;
        Intrinsics.checkNotNullExpressionValue(r53, "status.teams.own_side");
        i(r52, r13.f(r53), false);
        getOtherLastJoinUsers().clear();
        List<UserInfo> r54 = getOtherLastJoinUsers();
        Team r55 = r34.teams.other_side;
        Intrinsics.checkNotNullExpressionValue(r55, "status.teams.other_side");
        r54.addAll(r13.f(r55));
        Boolean r1 = r34.is_join;
        Intrinsics.checkNotNullExpressionValue(r1, "status.is_join");
        y(r1.booleanValue());
        c().n(getPkSeatAlert());
        t<Integer> r56 = b();
        int r57 = this.w + 1;
        this.w = r57;
        r56.n(Integer.valueOf(r57));
        s(r(r36, this.l, r42, this.m));
        u();
        return;
    L43:
        r41 = r33;
        goto L44
    L30:
        r32 = null;
    L35:
        r33 = null;
        String r58 = r34.catch_up_cid;
        Intrinsics.checkNotNullExpressionValue(r58, "status.catch_up_cid");
        String r59 = r34.catch_up_id;
        Intrinsics.checkNotNullExpressionValue(r59, "status.catch_up_id");
        Long r60 = r34.percent;
        Intrinsics.checkNotNullExpressionValue(r60, "status.percent");
        long r210 = r60.longValue();
        Long r61 = r34.catch_up_left_seconds;
        Intrinsics.checkNotNullExpressionValue(r61, "status.catch_up_left_seconds");
        long r211 = r61.longValue();
        Long r62 = r34.danger_seat;
        Intrinsics.checkNotNullExpressionValue(r62, "status.danger_seat");
        long r212 = r62.longValue();
        k r63 = getPkSeatAlert();
        if (r63 == null) goto L38;
        Map<String, String> r213 = r63.f();
    L39:
        H(new k(r58, r59, r210, r211, r212, r213, 0, 64, null));
        goto L40
    L38:
        r213 = null;
        goto L39
    L24:
        r29 = null;
        goto L26
    L19:
        if (getPkState() != 500) goto L21;
        com.yy.hiyo.pk.base.audio.bean.b.a r64 = com.yy.hiyo.pk.base.audio.bean.b.f;
        Intrinsics.e(r35);
        setPkAgainState(r64.a(r35));
        goto L21
    L13:
        if (r10.length() == 0) goto L16;
        r11 = false;
        goto L17
    L10:
        r10 = null;
        goto L11
    }

    public final void P(@NotNull Teams r22) {
        Intrinsics.checkNotNullParameter(r22, "teams");
        m.a r2 = m.f;
        Team r3 = r22.own_side;
        Intrinsics.checkNotNullExpressionValue(r3, "teams.own_side");
        A(r2.b(r3));
        Team r4 = r22.other_side;
        Intrinsics.checkNotNullExpressionValue(r4, "teams.other_side");
        x(r2.b(r4));
        ArrayList r5 = new ArrayList(this.l);
        this.l.clear();
        List<Seat> r6 = r22.own_side.users;
        Intrinsics.checkNotNullExpressionValue(r6, "teams.own_side.users");
        List<j> r7 = this.l;
        k r8 = getPkSeatAlert();
        m r9 = getOwnTeam();
        String r10 = null;
        if (r9 == null) goto L5;
        String r11 = r9.b();
    L6:
        X(r6, r7, r8, r11);
        ArrayList r12 = new ArrayList(this.m);
        this.m.clear();
        List<Seat> r13 = r22.other_side.users;
        Intrinsics.checkNotNullExpressionValue(r13, "teams.other_side.users");
        List<j> r14 = this.m;
        k r15 = getPkSeatAlert();
        m r16 = getOtherTeam();
        if (r16 == null) goto L9;
        r10 = r16.b();
    L9:
        X(r13, r14, r15, r10);
        Team r17 = r22.own_side;
        Intrinsics.checkNotNullExpressionValue(r17, "teams.own_side");
        z(r2.h(r17));
        Team r18 = r22.other_side;
        Intrinsics.checkNotNullExpressionValue(r18, "teams.other_side");
        w(r2.h(r18));
        t<com.yy.hiyo.pk.base.audio.bean.c> r19 = e();
        com.yy.hiyo.pk.base.audio.bean.c.a r20 = com.yy.hiyo.pk.base.audio.bean.c.i;
        List<g> r21 = r20.b(r22.own_side.prop_action_v2);
        List<g> r110 = r20.b(r22.other_side.prop_action_v2);
        Long r23 = r22.own_side.score;
        Intrinsics.checkNotNullExpressionValue(r23, "teams.own_side.score");
        long r111 = r23.longValue();
        Long r24 = r22.other_side.score;
        Intrinsics.checkNotNullExpressionValue(r24, "teams.other_side.score");
        long r112 = r24.longValue();
        String r25 = r22.own_side.label_icon;
        Intrinsics.checkNotNullExpressionValue(r25, "teams.own_side.label_icon");
        String r26 = r22.own_side.label_jump;
        Intrinsics.checkNotNullExpressionValue(r26, "teams.own_side.label_jump");
        String r27 = r22.other_side.label_icon;
        Intrinsics.checkNotNullExpressionValue(r27, "teams.other_side.label_icon");
        String r28 = r22.other_side.label_jump;
        Intrinsics.checkNotNullExpressionValue(r28, "teams.other_side.label_jump");
        r19.q(new com.yy.hiyo.pk.base.audio.bean.c(r21, r110, r111, r112, r25, r26, r27, r28));
        getOwnContributionUsers().clear();
        List<com.yy.hiyo.pk.base.audio.bean.a> r0 = getOwnContributionUsers();
        Team r29 = r22.own_side;
        Intrinsics.checkNotNullExpressionValue(r29, "teams.own_side");
        r0.addAll(r2.d(r29));
        getOtherContributionUsers().clear();
        List<com.yy.hiyo.pk.base.audio.bean.a> r1 = getOtherContributionUsers();
        Team r30 = r22.other_side;
        Intrinsics.checkNotNullExpressionValue(r30, "teams.other_side");
        r1.addAll(r2.d(r30));
        List<UserInfo> r31 = getOwnLastJoinUsers();
        Team r32 = r22.own_side;
        Intrinsics.checkNotNullExpressionValue(r32, "teams.own_side");
        i(r31, r2.f(r32), true);
        getOtherLastJoinUsers().clear();
        List<UserInfo> r33 = getOtherLastJoinUsers();
        Team r34 = r22.other_side;
        Intrinsics.checkNotNullExpressionValue(r34, "teams.other_side");
        r33.addAll(r2.f(r34));
        t<Integer> r35 = b();
        int r36 = this.w + 1;
        this.w = r36;
        r35.n(Integer.valueOf(r36));
        s(r(r5, this.l, r12, this.m));
        u();
        return;
    L5:
        r11 = null;
        goto L6
    }

    public final void Q() {
        I(500);
    }

    public final void R(@NotNull ContriShortNotify r10) {
        Intrinsics.checkNotNullParameter(r10, "notify");
        String r0 = r10.cid;
        m r1 = getOwnTeam();
        String r2 = null;
        if (r1 == null) goto L5;
        String r3 = r1.b();
    L7:
        if (Intrinsics.c(r0, r3) == false) goto L17;
        getOwnContributionUsers().clear();
        List<RankItem> r4 = r10.contri_ranks;
        Intrinsics.checkNotNullExpressionValue(r4, "notify.contri_ranks");
        Iterator<T> r5 = r4.iterator();
    L10:
        if (r5.hasNext() == false) goto L16;
        RankItem r6 = (RankItem) r5.next();
        List<com.yy.hiyo.pk.base.audio.bean.a> r7 = getOwnContributionUsers();
        com.yy.hiyo.pk.base.audio.bean.a.C2210a r8 = com.yy.hiyo.pk.base.audio.bean.a.f;
        Intrinsics.checkNotNullExpressionValue(r6, "it");
        m r9 = getOwnTeam();
        if (r9 == null) goto L14;
        int r11 = r9.d();
    L15:
        r7.add(r8.b(r6, r11));
        goto L10
    L14:
        r11 = TeamTheme.TEAM_THEME_ICE.getValue();
        goto L15
    L16:
        List<UserInfo> r12 = getOwnLastJoinUsers();
        List<UserInfo> r13 = r10.joins;
        Intrinsics.checkNotNullExpressionValue(r13, "notify.joins");
        i(r12, r13, true);
        t(this, false, 1, null);
    L31:
        t<Integer> r14 = b();
        int r15 = this.w + 1;
        this.w = r15;
        r14.n(Integer.valueOf(r15));
        return;
    L17:
        String r16 = r10.cid;
        m r17 = getOtherTeam();
        if (r17 == null) goto L21;
        r2 = r17.b();
    L21:
        if (Intrinsics.c(r16, r2) == false) goto L31;
        getOtherContributionUsers().clear();
        List<RankItem> r18 = r10.contri_ranks;
        Intrinsics.checkNotNullExpressionValue(r18, "notify.contri_ranks");
        Iterator<T> r19 = r18.iterator();
    L24:
        if (r19.hasNext() == false) goto L30;
        RankItem r20 = (RankItem) r19.next();
        List<com.yy.hiyo.pk.base.audio.bean.a> r21 = getOtherContributionUsers();
        com.yy.hiyo.pk.base.audio.bean.a.C2210a r22 = com.yy.hiyo.pk.base.audio.bean.a.f;
        Intrinsics.checkNotNullExpressionValue(r20, "it");
        m r23 = getOtherTeam();
        if (r23 == null) goto L28;
        int r24 = r23.d();
    L29:
        r21.add(r22.b(r20, r24));
        goto L24
    L28:
        r24 = TeamTheme.TEAM_THEME_FIRE.getValue();
        goto L29
    L30:
        getOtherLastJoinUsers().clear();
        List<UserInfo> r25 = getOtherLastJoinUsers();
        List<UserInfo> r110 = r10.joins;
        Intrinsics.checkNotNullExpressionValue(r110, "notify.joins");
        r25.addAll(r110);
        goto L31
    L5:
        r3 = null;
        goto L7
    }

    public final void S(@NotNull StateAdjustNotify r6) {
        Intrinsics.checkNotNullParameter(r6, "notify");
        boolean r0 = p1.m(getPkId(), r6.pk_id);
        int r1 = getPkState();
        Integer r2 = r6.state;
        Intrinsics.checkNotNullExpressionValue(r2, "notify.state");
        if (isLegalPkState(r1, r2.intValue(), r0) == true) goto L5;
        return;
    L5:
        if (r0 == true) goto L7;
        k();
    L7:
        String r3 = r6.pk_id;
        Intrinsics.checkNotNullExpressionValue(r3, "notify.pk_id");
        D(r3);
        Integer r4 = r6.state;
        Intrinsics.checkNotNullExpressionValue(r4, "notify.state");
        I(r4.intValue());
        Long r7 = r6.state_left_seconds;
        Intrinsics.checkNotNullExpressionValue(r7, "notify.state_left_seconds");
        J(r7.longValue());
        this.d.n(new com.yy.appbase.eventobserver.a(new f(getPkState(), getStateLeftSeconds())));
    }

    public final void T(@NotNull ScoreNotify r22) {
        Intrinsics.checkNotNullParameter(r22, "score");
        String r2 = r22.cid;
        m r3 = getOwnTeam();
        if (r3 == null) goto L5;
        String r4 = r3.b();
    L7:
        if (Intrinsics.c(r2, r4) == false) goto L33;
        z(i.c.b(r22));
        Long r5 = r22.danger_seat;
        Intrinsics.checkNotNullExpressionValue(r5, "score.danger_seat");
        if (r5.longValue() <= 0) goto L21;
        Iterator<T> r6 = this.l.iterator();
    L12:
        if (r6.hasNext() == false) goto L14;
        ((j) r6.next()).k(false);
        goto L12
    L14:
        int r7 = ((int) r22.danger_seat.longValue()) - 1;
        k r13 = getPkSeatAlert();
        if (r13 == null) goto L19;
        Long r14 = r22.danger_seat;
        Intrinsics.checkNotNullExpressionValue(r14, "score.danger_seat");
        r13.h(r14.longValue());
    L19:
        if (this.l.size() <= r7) goto L21;
        this.l.get(r7).k(true);
    L21:
        List<SeatScore> r8 = r22.seat_score;
        Intrinsics.checkNotNullExpressionValue(r8, "score.seat_score");
        Iterator<T> r9 = r8.iterator();
    L23:
        if (r9.hasNext() == false) goto L27;
        SeatScore r10 = (SeatScore) r9.next();
        List<j> r11 = this.l;
        Long r15 = r10.uid;
        Intrinsics.checkNotNullExpressionValue(r15, "it.uid");
        j r12 = o(r11, r15.longValue());
        if (r12 == null) goto L23;
        Long r16 = r10.seat_level;
        Intrinsics.checkNotNullExpressionValue(r16, "it.seat_level");
        r12.g(r16.longValue());
        Long r17 = r10.seat_score;
        Intrinsics.checkNotNullExpressionValue(r17, "it.seat_score");
        r12.h(r17.longValue());
        goto L23
    L27:
        GiftInfo r18 = r22.gift_info;
        if (r18 == null) goto L32;
        Long r19 = r18.gift_pk_value;
        Intrinsics.checkNotNullExpressionValue(r19, "score.gift_info.gift_pk_value");
        if (r19.longValue() <= 0) goto L32;
        UserInfo r110 = r22.gift_info.gift_user;
        Intrinsics.checkNotNullExpressionValue(r110, "score.gift_info.gift_user");
        Long r1 = r22.gift_info.gift_pk_value;
        Intrinsics.checkNotNullExpressionValue(r1, "score.gift_info.gift_pk_value");
        C(new com.yy.hiyo.pk.base.audio.bean.d(r110, r1.longValue(), false, false, 12, null));
    L32:
        t<Integer> r20 = b();
        int r21 = this.w + 1;
        this.w = r21;
        r20.n(Integer.valueOf(r21));
        t(this, false, 1, null);
        return;
    L33:
        String r23 = r22.cid;
        m r111 = getOtherTeam();
        if (r111 == null) goto L36;
        String r112 = r111.b();
    L38:
        if (Intrinsics.c(r23, r112) == false) goto L71;
        w(i.c.b(r22));
        Long r24 = r22.danger_seat;
        Intrinsics.checkNotNullExpressionValue(r24, "score.danger_seat");
        if (r24.longValue() <= 0) goto L52;
        Iterator<T> r25 = this.m.iterator();
    L43:
        if (r25.hasNext() == false) goto L45;
        ((j) r25.next()).k(false);
        goto L43
    L45:
        int r26 = ((int) r22.danger_seat.longValue()) - 1;
        k r27 = getPkSeatAlert();
        if (r27 == null) goto L50;
        Long r28 = r22.danger_seat;
        Intrinsics.checkNotNullExpressionValue(r28, "score.danger_seat");
        r27.h(r28.longValue());
    L50:
        if (this.m.size() <= r26) goto L52;
        this.m.get(r26).k(true);
    L52:
        List<SeatScore> r29 = r22.seat_score;
        Intrinsics.checkNotNullExpressionValue(r29, "score.seat_score");
        Iterator<T> r30 = r29.iterator();
    L54:
        if (r30.hasNext() == false) goto L32;
        SeatScore r31 = (SeatScore) r30.next();
        List<j> r32 = this.m;
        Long r33 = r31.uid;
        Intrinsics.checkNotNullExpressionValue(r33, "it.uid");
        j r34 = o(r32, r33.longValue());
        if (r34 == null) goto L54;
        Long r35 = r31.seat_level;
        Intrinsics.checkNotNullExpressionValue(r35, "it.seat_level");
        r34.g(r35.longValue());
        Long r36 = r31.seat_score;
        Intrinsics.checkNotNullExpressionValue(r36, "it.seat_score");
        r34.h(r36.longValue());
        goto L54
    L71:
        return;
    L36:
        r112 = null;
        goto L38
    L5:
        r4 = null;
        goto L7
    }

    public final void U(@NotNull CatchUpFailNotify r13) {
        Intrinsics.checkNotNullParameter(r13, "notify");
        m r0 = getOwnTeam();
        if (r0 == null) goto L5;
        String r1 = r0.b();
    L7:
        if (Intrinsics.c(r1, r13.cid) == false) goto L18;
        Iterator<T> r2 = this.l.iterator();
    L10:
        if (r2.hasNext() == false) goto L17;
        j r6 = (j) r2.next();
        int r8 = (int) r13.seat_index.longValue();
        Integer r7 = r6.d().seat;
        if (r7 == null) goto L10;
        if (r8 != r7.intValue()) goto L10;
        r6.j(new SeatUser(r6.d().seat, r6.d().uid, Long.valueOf(r6.d().status.longValue() | 64), r6.d().ts));
    L17:
        H(k.h.a(r13));
        c().n(getPkSeatAlert());
        t(this, false, 1, null);
        return;
    L18:
        m r3 = getOtherTeam();
        if (r3 == null) goto L21;
        String r4 = r3.b();
    L23:
        if (Intrinsics.c(r4, r13.cid) == false) goto L48;
        Iterator<T> r5 = this.m.iterator();
    L26:
        if (r5.hasNext() == false) goto L17;
        j r9 = (j) r5.next();
        int r10 = (int) r13.seat_index.longValue();
        Integer r11 = r9.d().seat;
        if (r11 == null) goto L26;
        if (r10 != r11.intValue()) goto L26;
        r9.j(new SeatUser(r9.d().seat, r9.d().uid, Long.valueOf(r9.d().status.longValue() | 64), r9.d().ts));
        goto L26
    L48:
        return;
    L21:
        r4 = null;
        goto L23
    L5:
        r1 = null;
        goto L7
    }

    public final void V(@NotNull CatchUpNotify r8) {
        Intrinsics.checkNotNullParameter(r8, "notify");
        H(k.h.b(r8));
        Long r0 = r8.danger_seat;
        Intrinsics.checkNotNullExpressionValue(r0, "notify.danger_seat");
        if (r0.longValue() <= 0) goto L43;
        int r1 = ((int) r8.danger_seat.longValue()) - 1;
        String r2 = r8.cid;
        m r3 = getOwnTeam();
        if (r3 == null) goto L7;
        String r4 = r3.b();
    L9:
        if (Intrinsics.c(r2, r4) == true) goto L11;
    L23:
        String r9 = r8.cid;
        m r5 = getOtherTeam();
        if (r5 == null) goto L26;
        String r6 = r5.b();
    L28:
        if (Intrinsics.c(r9, r6) == true) goto L30;
    L42:
        t(this, false, 1, null);
        goto L43
    L30:
        if (this.m.size() <= r1) goto L42;
        Iterator<T> r10 = this.m.iterator();
        int r7 = 0;
    L33:
        if (r10.hasNext() == false) goto L42;
        Object r11 = r10.next();
        int r12 = r7 + 1;
        if (r7 >= 0) goto L37;
        r.v();
    L37:
        j r13 = (j) r11;
        if (r7 != r1) goto L40;
        boolean r14 = true;
    L41:
        r13.k(r14);
        r7 = r12;
        goto L33
    L40:
        r14 = false;
        goto L41
    L26:
        r6 = null;
        goto L28
    L11:
        if (this.l.size() <= r1) goto L23;
        Iterator<T> r15 = this.l.iterator();
        int r16 = 0;
    L14:
        if (r15.hasNext() == false) goto L42;
        Object r17 = r15.next();
        int r18 = r16 + 1;
        if (r16 >= 0) goto L18;
        r.v();
    L18:
        j r19 = (j) r17;
        if (r16 != r1) goto L21;
        boolean r20 = true;
    L22:
        r19.k(r20);
        r16 = r18;
        goto L14
    L21:
        r20 = false;
        goto L22
    L7:
        r4 = null;
    L43:
        c().n(getPkSeatAlert());
    }

    public final void W(@NotNull CatchUpSuccessNotify r6) {
        Intrinsics.checkNotNullParameter(r6, "notify");
        m r0 = getOwnTeam();
        if (r0 == null) goto L5;
        String r1 = r0.b();
    L7:
        if (Intrinsics.c(r1, r6.cid) == false) goto L13;
        Iterator<T> r2 = this.l.iterator();
    L10:
        if (r2.hasNext() == false) goto L12;
        ((j) r2.next()).k(false);
    L12:
        H(k.h.c(r6));
        c().n(getPkSeatAlert());
        t(this, false, 1, null);
        return;
    L13:
        m r3 = getOtherTeam();
        if (r3 == null) goto L16;
        String r4 = r3.b();
    L18:
        if (Intrinsics.c(r4, r6.cid) == false) goto L26;
        Iterator<T> r5 = this.m.iterator();
    L21:
        if (r5.hasNext() == false) goto L12;
        ((j) r5.next()).k(false);
        goto L21
    L26:
        return;
    L16:
        r4 = null;
        goto L18
    L5:
        r1 = null;
        goto L7
    }

    public final void Y(@NotNull String r5, long r6, int r8) {
        Intrinsics.checkNotNullParameter(r5, "surrenderCid");
        m r0 = getOwnTeam();
        if (r0 == null) goto L5;
        String r1 = r0.b();
    L7:
        if (Intrinsics.c(r5, r1) == false) goto L13;
        j r7 = o(this.l, r6);
        if (r7 == null) goto L12;
    L11:
        r7.i(r8);
    L12:
        t(this, false, 1, null);
        return;
    L13:
        m r2 = getOtherTeam();
        if (r2 == null) goto L16;
        String r3 = r2.b();
    L18:
        if (Intrinsics.c(r5, r3) == false) goto L23;
        r7 = o(this.m, r6);
        if (r7 != null) goto L11;
    L23:
        return;
    L16:
        r3 = null;
        goto L18
    L5:
        r1 = null;
        goto L7
    }

    public final void Z(@NotNull CatchUpAdjustNotify r3) {
        Intrinsics.checkNotNullParameter(r3, "notify");
        if (Intrinsics.c(r3.pk_id, getPkId()) == false) goto L12;
        k r0 = getPkSeatAlert();
        if (r0 == null) goto L7;
        String r1 = r0.c();
    L9:
        if (Intrinsics.c(r1, r3.catch_up_id) == false) goto L13;
        this.f.n(new com.yy.appbase.eventobserver.a(r3.catch_up_left_seconds));
        return;
    L13:
        return;
    L7:
        r1 = null;
        goto L9
    }

    @Override // com.yy.hiyo.pk.base.audio.b
    @NotNull
    public t<Integer> a() {
        return this.n;
    }

    @Override // com.yy.hiyo.pk.base.audio.b
    @NotNull
    public t<Integer> b() {
        return this.x;
    }

    @Override // com.yy.hiyo.pk.base.audio.b
    @NotNull
    public t<k> c() {
        return this.z;
    }

    @Override // com.yy.hiyo.pk.base.audio.b
    @NotNull
    public LiveData<com.yy.appbase.eventobserver.a<f>> d() {
        return this.d;
    }

    @Override // com.yy.hiyo.pk.base.audio.b
    @NotNull
    public t<com.yy.hiyo.pk.base.audio.bean.c> e() {
        return this.C;
    }

    @Override // com.yy.hiyo.pk.base.audio.b
    @NotNull
    public LiveData<com.yy.appbase.eventobserver.a<Long>> f() {
        return this.f;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    @NotNull
    public List<com.yy.hiyo.pk.base.audio.bean.a> getOtherContributionUsers() {
        return this.u;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    @NotNull
    public List<UserInfo> getOtherLastJoinUsers() {
        return this.v;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    @Nullable
    public i getOtherPkScore() {
        return this.k;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    @Nullable
    public m getOtherTeam() {
        return this.j;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    @NotNull
    public List<com.yy.hiyo.pk.base.audio.bean.a> getOwnContributionUsers() {
        return this.s;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    public boolean getOwnIsJoin() {
        return this.A;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    @NotNull
    public List<UserInfo> getOwnLastJoinUsers() {
        return this.t;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    @Nullable
    public i getOwnPkScore() {
        return this.i;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    @Nullable
    public m getOwnTeam() {
        return this.h;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    @Nullable
    public com.yy.hiyo.pk.base.audio.bean.b getPkAgainState() {
        return this.r;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    public long getPkFinishTime() {
        return this.D;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    @Nullable
    public com.yy.hiyo.pk.base.audio.bean.d getPkGiftScore() {
        return this.B;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    @NotNull
    public String getPkId() {
        return this.a;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    @Nullable
    public h getPkPunishment() {
        return this.q;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    @Nullable
    public String getPkResultCid() {
        return this.o;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    public long getPkResultWinNumber() {
        return this.p;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    @Nullable
    public k getPkSeatAlert() {
        return this.y;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    public int getPkState() {
        return this.b;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    public long getStateLeftSeconds() {
        return this.c;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    public boolean isLegalPkState(int r6, int r7, boolean r8) {
        if (r8 == true) goto L6;
        return true;
    L6:
        if (q(r6, r7, 100) == false) goto L10;
        com.yy.base.logger.m.l("FTAPk_Data", "isLegalPkState: false, oldState:" + r6 + ",newState:" + r7, new Object[0]);
        return false;
    L10:
        if (q(r6, r7, 300) == false) goto L14;
        com.yy.base.logger.m.l("FTAPk_Data", "isLegalPkState: false, oldState:" + r6 + ",newState:" + r7, new Object[0]);
        return false;
    L14:
        if (q(r6, r7, 301) == false) goto L18;
        com.yy.base.logger.m.l("FTAPk_Data", "isLegalPkState: false, oldState:" + r6 + ",newState:" + r7, new Object[0]);
        return false;
    L18:
        if (r6 == 500) goto L24;
        if (r6 == 0) goto L24;
        if (q(r6, r7, 99) == false) goto L24;
        com.yy.base.logger.m.l("FTAPk_Data", "isLegalPkState: false, oldState:" + r6 + ",newState:" + r7, new Object[0]);
        return false;
    L24:
        return true;
    }

    public final void l(@NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, "surrenderCid");
        m r0 = getOwnTeam();
        if (r0 == null) goto L5;
        String r1 = r0.b();
    L7:
        if (Intrinsics.c(r7, r1) == false) goto L14;
        Iterator<T> r8 = this.l.iterator();
        boolean r3 = false;
    L10:
        if (r8.hasNext() == false) goto L20;
        j r4 = (j) r8.next();
        if (r4.c() == 0) goto L10;
        r4.i(0);
        r3 = true;
    L20:
        if (r3 == false) goto L33;
        t(this, false, 1, null);
        return;
    L33:
        return;
    L14:
        Iterator<T> r9 = this.m.iterator();
        r3 = false;
    L16:
        if (r9.hasNext() == false) goto L20;
        j r5 = (j) r9.next();
        if (r5.c() == 0) goto L16;
        r5.i(0);
        r3 = true;
        goto L16
    L5:
        r1 = null;
        goto L7
    }

    @NotNull
    public final List<j> m() {
        return this.m;
    }

    @NotNull
    public final List<j> n() {
        return this.l;
    }

    public final void p(@NotNull String r11, long r12) {
        Intrinsics.checkNotNullParameter(r11, "surrenderCid");
        m r0 = getOwnTeam();
        if (r0 == null) goto L5;
        String r1 = r0.b();
    L7:
        if (Intrinsics.c(r11, r1) == false) goto L9;
        List<j> r13 = this.l;
    L17:
        if (r13 == null) goto L43;
        Iterator<T> r14 = r13.iterator();
    L19:
        int r2 = 1;
        if (r14.hasNext() == false) goto L34;
        j r3 = (j) r14.next();
        Long r4 = r3.d().uid;
        if (r4 == null) goto L27;
        if (r4.longValue() != 0) goto L27;
        r3.i(0);
    L27:
        if (r4 != null) goto L30;
    L32:
        r2 = 2;
    L33:
        r3.i(r2);
        goto L19
    L30:
        if (r4.longValue() != r12) goto L32;
    L34:
        t(this, false, 1, null);
        return;
    L43:
        return;
    L9:
        m r5 = getOtherTeam();
        if (r5 == null) goto L12;
        String r6 = r5.b();
    L14:
        if (Intrinsics.c(r11, r6) == false) goto L16;
        r13 = this.m;
        goto L17
    L16:
        r13 = null;
        goto L17
    L12:
        r6 = null;
        goto L14
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    public void setPkAgainState(@Nullable com.yy.hiyo.pk.base.audio.bean.b r1) {
        this.r = r1;
    }

    public void v(long r1) {
        this.g = r1;
    }

    public void w(@Nullable i r1) {
        this.k = r1;
    }

    public void x(@Nullable m r1) {
        this.j = r1;
    }

    public void y(boolean r1) {
        this.A = r1;
    }

    public void z(@Nullable i r1) {
        this.i = r1;
    }
}
