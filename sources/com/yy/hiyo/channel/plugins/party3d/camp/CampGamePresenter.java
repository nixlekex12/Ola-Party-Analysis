package com.yy.hiyo.channel.plugins.party3d.camp;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.dialog.e0;
import com.yy.appbase.ui.dialog.x;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.CampData;
import com.yy.hiyo.channel.base.bean.l1;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.bean.y1;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.camp.ICampGamePresenter;
import com.yy.hiyo.game.base.callback.IAppCallGameCallback;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class CampGamePresenter extends ICampGamePresenter {

    @NotNull
    public static final a k = null;

    @NotNull
    private final j1 h;

    @Nullable
    private com.yy.framework.core.ui.dialog.frame.h i;

    @NotNull
    private final com.yy.base.event.kvo.helper.a j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements x {
        final /* synthetic */ CampGamePresenter a;

        b(CampGamePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void a() {
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            m.l("CampGamePresenter_TAG", "confirm leave football game", new Object[0]);
            ((FootballPresenter) this.a.getPresenter(FootballPresenter.class)).tf();
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void cancel() {
            m.l("CampGamePresenter_TAG", "cancel leave football game", new Object[0]);
        }
    }

    public static final class c implements IAppCallGameCallback {
        final /* synthetic */ Function1<String, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function1<? super String, Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.base.callback.IAppCallGameCallback
        public void onCallback(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
            JSONObject r4 = new JSONObject(r3).optJSONObject(RemoteMessageConst.DATA);
            if (r4 == null) goto L5;
            String r5 = r4.optString("key");
        L6:
            this.a.invoke(r5);
            return;
        L5:
            r5 = null;
            goto L6
        }
    }

    public static final class d implements IAppCallGameCallback {
        final /* synthetic */ CampGamePresenter a;
        final /* synthetic */ Function1<Boolean, Unit> b;

        /* JADX WARN: Multi-variable type inference failed */
        d(CampGamePresenter r1, Function1<? super Boolean, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.game.base.callback.IAppCallGameCallback
        public void onCallback(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            boolean r5 = new JSONObject(r4).optBoolean("showScoreboard", false);
            m.l("CampGamePresenter_TAG", "queryShowFootballUI result: " + r5, new Object[0]);
            this.a.getChannel().M2().J1().a().setShowFootballUI(r5);
            Function1<Boolean, Unit> r0 = this.b;
            if (r0 == null) goto L6;
            r0.invoke(Boolean.valueOf(r5));
            return;
        }
    }

    static {
        k = new a(null);
    }

    public CampGamePresenter() {
        this.h = new com.yy.hiyo.channel.plugins.party3d.camp.a(this);
        this.j = new com.yy.base.event.kvo.helper.a(this);
    }

    public static /* synthetic */ void lf(CampGamePresenter r0, List r1) {
        qf(r0, r1);
    }

    public static final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h mf(CampGamePresenter r0) {
        return r0.i;
    }

    private static final void qf(CampGamePresenter r8, List r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        Intrinsics.checkNotNullExpressionValue(r9, "seatUsers");
        Iterator r10 = r9.iterator();
    L3:
        boolean r1 = true;
        if (r10.hasNext() == false) goto L11;
        Object r0 = r10.next();
        if (((m1) r0).b != com.yy.appbase.account.b.n()) goto L8;
        boolean r3 = true;
    L9:
        if (r3 == false) goto L3;
    L12:
        if (r0 != null) goto L15;
        r1 = false;
    L15:
        if (r1 == true) goto L25;
        com.yy.framework.core.ui.dialog.frame.h r11 = r8.i;
        if (r11 == null) goto L26;
        r11.a();
        return;
    L26:
        return;
    L25:
        return;
    L8:
        r3 = false;
        goto L9
    L11:
        r0 = null;
        goto L12
    }

    @Override // com.yy.hiyo.channel.component.camp.ICampGamePresenter, com.yy.hiyo.game.service.callback.a
    public void I3() {
        m.l("CampGamePresenter_TAG", "openLeaveFootballDialog", new Object[0]);
        com.yy.framework.core.ui.dialog.frame.h r0 = this.i;
        Intrinsics.e(r0);
        e0 r1 = new e0();
        String r2 = x0.k(R.string.camp_leave_football_game_tip);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.camp_leave_football_game_tip)");
        r1.q(r2);
        r1.n(new b(this));
        r0.x(r1);
    }

    @Override // com.yy.hiyo.channel.component.camp.ICampGamePresenter, com.yy.hiyo.game.service.callback.a
    public void P5() {
        m.l("CampGamePresenter_TAG", "openChooseTeamDialog", new Object[0]);
        ((FootballPresenter) getPresenter(FootballPresenter.class)).qf(new CampGamePresenter$openChooseTeamDialog$1(this));
    }

    @Override // com.yy.hiyo.channel.component.camp.ICampGamePresenter, com.yy.hiyo.game.service.callback.a
    public void X7(boolean r4) {
        m.l("CampGamePresenter_TAG", "onNotifyFootballUIChange showFootballUI: " + r4, new Object[0]);
        getChannel().M2().J1().a().setShowFootballUI(r4);
    }

    @Override // com.yy.hiyo.channel.component.camp.ICampGamePresenter, com.yy.hiyo.game.service.callback.a
    public void Xb() {
        m.l("CampGamePresenter_TAG", "onNotifyFinishGoal", new Object[0]);
        ((GoalAnimPresenter) getPresenter(GoalAnimPresenter.class)).rf();
    }

    @Override // com.yy.hiyo.channel.component.camp.ICampGamePresenter, com.yy.hiyo.game.service.callback.a
    public void Yb(boolean r11, long r12, int r14, int r15) {
        m.l("CampGamePresenter_TAG", "onNotifyStartGoal isBlue: " + r11 + ", uid: " + r12, new Object[0]);
        y1 r0 = getChannel().M2().J1().a().getTeam();
        ((GoalAnimPresenter) getPresenter(GoalAnimPresenter.class)).nf(r0.a().contains(Long.valueOf(r12)), r12, r14, r15);
        if (r12 == com.yy.appbase.account.b.n()) goto L5;
        return;
    L5:
        if ((!r0.b().isEmpty()) == true) goto L7;
    L9:
        boolean r6 = false;
    L10:
        int r7 = r0.b().size() + r0.a().size();
        if (r11 == false) goto L13;
        List<Long> r13 = r0.a();
    L14:
        com.yy.hiyo.channel.plugins.party3d.camp.c.a.d("camp_unity_3d", e(), r11, r6, r7, r13.size());
        return;
    L13:
        r13 = r0.b();
        goto L14
    L7:
        if ((!r0.a().isEmpty()) == false) goto L9;
        r6 = true;
        goto L10
    }

    @Override // com.yy.hiyo.channel.component.camp.ICampGamePresenter, com.yy.hiyo.game.service.callback.a
    public void e6(@Nullable Function1<? super Boolean, Unit> r4) {
        m.l("CampGamePresenter_TAG", "queryShowFootballUI", new Object[0]);
        ((IGamePlayPresenter) getPresenter(IGamePlayPresenter.class)).jf("{}", AppNotifyGameDefine.CampGetShowScoreboard, new d(this, r4));
    }

    @Override // com.yy.hiyo.channel.component.camp.ICampGamePresenter, com.yy.hiyo.game.service.callback.a
    @NotNull
    public String eb() {
        l1 r0 = getChannel().M2().J1().a().getScore();
        y1 r1 = getChannel().M2().J1().a().getTeam();
        JSONObject r2 = com.yy.base.utils.json.a.e();
        JSONObject r3 = com.yy.base.utils.json.a.e();
        r3.put("uids", new JSONArray(r1.a()));
        r3.put("score", r0.a());
        r2.put("blue", r3);
        JSONObject r4 = com.yy.base.utils.json.a.e();
        r4.put("uids", new JSONArray(r1.b()));
        r4.put("score", r0.b());
        r2.put("red", r4);
        m.l("CampGamePresenter_TAG", "queryFootballInfo: " + r2, new Object[0]);
        String r5 = r2.toString();
        Intrinsics.checkNotNullExpressionValue(r5, "jsonObject.toString()");
        return r5;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        this.i = new com.yy.framework.core.ui.dialog.frame.h(r2.getContext());
        getChannel().T2().o2(this.h);
        this.j.d(getChannel().M2().J1().a());
    }

    @Override // com.yy.hiyo.channel.component.camp.ICampGamePresenter
    public void jf(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "key");
        m.l("CampGamePresenter_TAG", "notifyChangeVision key: " + r4, new Object[0]);
        ((IGamePlayPresenter) getPresenter(IGamePlayPresenter.class)).hd(AppNotifyGameDefine.CampChangeVisionNotify, new com.yy.hiyo.channel.plugins.party3d.camp.d(r4));
    }

    @Override // com.yy.hiyo.channel.component.camp.ICampGamePresenter
    public void kf(@NotNull Function1<? super String, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        m.l("CampGamePresenter_TAG", "queryCurVision", new Object[0]);
        ((IGamePlayPresenter) getPresenter(IGamePlayPresenter.class)).jf("{}", AppNotifyGameDefine.CampGetCurrentVision, new c(r4));
    }

    public void nf(@NotNull List<Long> r4, @NotNull List<Long> r5) {
        Intrinsics.checkNotNullParameter(r4, "blue");
        Intrinsics.checkNotNullParameter(r5, "red");
        m.l("CampGamePresenter_TAG", "notifyFootballPlayerChange blue: " + r4 + ", red: " + r5, new Object[0]);
        ((IGamePlayPresenter) getPresenter(IGamePlayPresenter.class)).hd(AppNotifyGameDefine.CampFootballPlayerChangeNotify, new y1(r4, r5));
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.j.a();
        getChannel().T2().Q6(this.h);
        com.yy.framework.core.ui.dialog.frame.h r0 = this.i;
        Intrinsics.e(r0);
        r0.g();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @KvoMethodAnnotation(name = "kvo_football_team", sourceClass = CampData.class)
    public final void onPlayerChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "kvoEventIntent");
        y1 r3 = (y1) r2.o();
        if (r3 == null) goto L6;
        nf(r3.a(), r3.b());
        ((BottomPresenter) getPresenter(BottomPresenter.class)).Di();
        return;
    }

    @KvoMethodAnnotation(name = "kvo_football_score", sourceClass = CampData.class)
    public final void onScoreChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "kvoEventIntent");
        l1 r3 = (l1) r2.o();
        if (r3 == null) goto L6;
        pf(r3.a(), r3.b());
        return;
    }

    public void pf(int r4, int r5) {
        m.l("CampGamePresenter_TAG", "notifyScoreChange blue: " + r4 + ", res: " + r5, new Object[0]);
        ((IGamePlayPresenter) getPresenter(IGamePlayPresenter.class)).hd(AppNotifyGameDefine.CampFootballScoreChangeNotify, new l1(r4, r5));
    }
}
