package com.yy.hiyo.teamup.list;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.appbase.service.i0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.zb;
import com.yy.architecture.LifecycleWindow2;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.list.KvoListHelper;
import com.yy.base.utils.d1;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.j1;
import com.yy.hiyo.channel.base.service.c0;
import com.yy.hiyo.channel.base.utils.ChannelStatsHelper;
import com.yy.hiyo.teamup.list.base.TeamUpListModuleData;
import com.yy.hiyo.teamup.list.bean.Game;
import com.yy.hiyo.teamup.list.bean.TeamUpActivityBean;
import com.yy.hiyo.teamup.list.bean.TeamUpFilter;
import com.yy.hiyo.teamup.list.bean.TeamUpFollowBean;
import com.yy.hiyo.teamup.list.bean.TeamUpRecommendRoomBean;
import com.yy.hiyo.teamup.newuserundertake.retainpanel.TeamUpRetainPanel;
import com.yy.webservice.WebEnvSettings;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class TeamUpListWindow extends LifecycleWindow2 implements com.yy.appbase.common.event.c {

    @NotNull
    public static final a t = null;

    @Nullable
    private final EntryInfo f;

    @Nullable
    private final Game g;

    @NotNull
    private final com.yy.hiyo.teamup.list.e h;

    @NotNull
    private final com.yy.base.event.kvo.helper.a i;

    @NotNull
    private final com.yy.hiyo.teamup.list.base.a j;

    @NotNull
    private final com.yy.hiyo.teamup.list.base.b k;

    @NotNull
    private final me.drakeet.multitype.f l;
    private long m;

    @Nullable
    private com.yy.framework.core.ui.dialog.frame.h n;

    @Nullable
    private com.yy.hiyo.teamup.list.view.i o;
    private boolean p;

    @Nullable
    private String q;

    @NotNull
    private final Runnable r;

    @NotNull
    private final Runnable s;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;
        public static final /* synthetic */ int[] b = null;

        static {
            int[] r0 = new int[KvoListHelper.KvoListChangeType.values().length];
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Insert.ordinal()] = 1;     // Catch: NoSuchFieldError -> L18
        L31:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Replace.ordinal()] = 2;     // Catch: NoSuchFieldError -> L19
        L43:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Remove.ordinal()] = 3;     // Catch: NoSuchFieldError -> L20
        L33:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Reload.ordinal()] = 4;     // Catch: NoSuchFieldError -> L21
        L35:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Move.ordinal()] = 5;     // Catch: NoSuchFieldError -> L22
        L11:
            a = r0;
            int[] r1 = new int[TeamUpListModuleData.Status.values().length];
            r1[TeamUpListModuleData.Status.ShowData.ordinal()] = 1;     // Catch: NoSuchFieldError -> L23
        L29:
            r1[TeamUpListModuleData.Status.Loading.ordinal()] = 2;     // Catch: NoSuchFieldError -> L24
        L37:
            r1[TeamUpListModuleData.Status.NoData.ordinal()] = 3;     // Catch: NoSuchFieldError -> L25
        L27:
            r1[TeamUpListModuleData.Status.Error.ordinal()] = 4;     // Catch: NoSuchFieldError -> L26
        L16:
            b = r1;
        }
    }

    public static final class c implements com.yy.appbase.common.event.b {
        final /* synthetic */ TeamUpListWindow a;

        public static final class a implements com.yy.hiyo.teamup.list.d {
            final /* synthetic */ TeamUpListWindow a;

            a(TeamUpListWindow r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.teamup.list.d
            public void a(@NotNull TeamUpFilter r2) {
                Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
                TeamUpListWindow.Ec(this.a).a().setFilter(r2);
                TeamUpListWindow.Ec(this.a).B();
            }
        }

        c(TeamUpListWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.common.event.b
        public void ne(@NotNull com.yy.appbase.common.event.a r5, @Nullable Map<String, ? extends Object> r6) {
            Intrinsics.checkNotNullParameter(r5, "event");
            if ((r5 instanceof com.yy.hiyo.teamup.list.event.h) == false) goto L6;
            Message r7 = new Message();
            r7.what = com.yy.framework.core.d.SHOW_ROOM_GAME_MATCH_PAGE;
            r7.obj = ((com.yy.hiyo.teamup.list.event.h) r5).a().a();
            Bundle r8 = new Bundle();
            r8.putInt("key_first_ent_type", FirstEntType.OTHER_ROOM_LIST.getValue());
            r8.putString("key_sec_ent_type", "4");
            r8.putString("key_third_ent_type", "1");
            r7.setData(r8);
            com.yy.framework.core.v.r().v(r7);
            return;
        L6:
            if ((r5 instanceof com.yy.hiyo.teamup.list.event.f) == false) goto L9;
            com.yy.hiyo.teamup.list.event.f r9 = (com.yy.hiyo.teamup.list.event.f) r5;
            ((c0) ServiceManagerProxy.getService(c0.class)).Y9(r9.a(), true, TeamUpListWindow.Bc(this.a), null);
            o.a.p(r9.a());
            return;
        L9:
            if ((r5 instanceof com.yy.appbase.recommend.common.f) == false) goto L15;
            com.yy.appbase.recommend.common.f r10 = (com.yy.appbase.recommend.common.f) r5;
            EnterParam.b r11 = EnterParam.of(r10.a().getId());
            r11.Z(181);
            r11.a0(TeamUpListWindow.Bc(this.a));
            r11.o0("ROOM_LIST_EVENT", TeamUpListWindow.xc(this.a, r10.a(), r10.b()));
            EnterParam r12 = r11.V();
            com.yy.appbase.recommend.bean.c r13 = r10.a();
            if (r13.getPluginType() <= 0) goto L13;
            r12.setExtra("pluginType", Integer.valueOf(r13.getPluginType()));
        L13:
            r12.setExtra("key_if_screen", Boolean.valueOf(r13.isScreenLiving()));
            Message r14 = Message.obtain();
            r14.what = com.yy.appbase.a.d.f;
            r14.obj = r12;
            com.yy.framework.core.v.r().v(r14);
            return;
        L15:
            if ((r5 instanceof com.yy.appbase.recommend.common.a) == false) goto L18;
            com.yy.appbase.recommend.common.a r15 = (com.yy.appbase.recommend.common.a) r5;
            TeamUpListWindow.Ic(this.a, r15.c().b());
            o.a.a(r15.c().a(), r15.c().b());
            return;
        L18:
            if ((r5 instanceof com.yy.hiyo.teamup.list.event.b) == false) goto L21;
            TeamUpListWindow.Ec(this.a).B();
            return;
        L21:
            if ((r5 instanceof com.yy.hiyo.teamup.list.event.g) == false) goto L24;
            TeamUpListWindow.Ec(this.a).Dd(((com.yy.hiyo.teamup.list.event.g) r5).a());
            return;
        L24:
            if ((r5 instanceof com.yy.hiyo.teamup.list.event.d) == false) goto L27;
            Context r0 = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(r0, "context");
            com.yy.hiyo.teamup.list.view.f r16 = new com.yy.hiyo.teamup.list.view.f(r0);
            r16.setClickListener(new a(this.a));
            r16.U(this.a, ((com.yy.hiyo.teamup.list.event.d) r5).a());
            return;
        L27:
            if ((r5 instanceof com.yy.appbase.recommend.common.b) == false) goto L37;
            com.yy.appbase.recommend.common.b r17 = (com.yy.appbase.recommend.common.b) r5;
            o.a.b(r17.a().a(), r17.a().b());
            return;
        }
    }

    public static final class d implements com.yy.appbase.unifyconfig.e<zb> {
        final /* synthetic */ TeamUpListWindow a;

        d(TeamUpListWindow r1) {
            this.a = r1;
        }

        public void a(@Nullable zb r6) {
            UnifyConfig.INSTANCE.unregisterListener(BssCode.TEAM_UP_LIST_RELEVANCE_CONFIG, this);
            if (r6 == null) goto L15;
            TeamUpListWindow r0 = this.a;
            long r3 = 0;
            if (TeamUpListWindow.Ac(r0) != null) goto L11;
            TeamUpListWindow.Jc(r0, r6.a());
            Runnable r1 = TeamUpListWindow.Cc(r0);
            Long r7 = r6.c();
            if (r7 == null) goto L9;
        L8:
            r3 = r7.longValue();
        L9:
            com.yy.base.taskexecutor.u.X(r1, r3 * ((long) 1000));
            return;
        L11:
            if (r6.d(TeamUpListWindow.Ac(r0).getGid()) == false) goto L17;
            r1 = TeamUpListWindow.Cc(r0);
            r7 = r6.c();
            if (r7 == null) goto L9;
        L17:
            return;
        }

        @Override // com.yy.appbase.unifyconfig.e
        public /* bridge */ /* synthetic */ void le(com.yy.appbase.unifyconfig.config.a r1) {
            a((zb) r1);
        }
    }

    public static final class e {
        final /* synthetic */ TeamUpListWindow a;
        final /* synthetic */ TeamUpRecommendRoomBean b;

        e(TeamUpListWindow r1, TeamUpRecommendRoomBean r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    static {
        t = new a(null);
    }

    public static final /* synthetic */ Game Ac(TeamUpListWindow r0) {
        return r0.g;
    }

    public static final /* synthetic */ EntryInfo Bc(TeamUpListWindow r0) {
        return r0.f;
    }

    public static final /* synthetic */ Runnable Cc(TeamUpListWindow r0) {
        return r0.r;
    }

    public static final /* synthetic */ com.yy.hiyo.teamup.list.base.b Ec(TeamUpListWindow r0) {
        return r0.k;
    }

    public static final /* synthetic */ com.yy.hiyo.teamup.list.e Fc(TeamUpListWindow r0) {
        return r0.h;
    }

    public static final /* synthetic */ void Ic(TeamUpListWindow r0, String r1) {
        r0.Uc(r1);
    }

    public static final /* synthetic */ void Jc(TeamUpListWindow r0, String r1) {
        r0.q = r1;
    }

    private final j1 Kc(com.yy.appbase.recommend.bean.c r4, int r5) {
        j1 r0 = new j1();
        r0.E(r4.getContentTagId());
        r0.Q(String.valueOf(r5 + 1));
        return r0;
    }

    public static /* synthetic */ void Nc(TeamUpListWindow r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = false;
    L5:
        r0.Mc(r1);
    }

    private final void Oc() {
        this.k.en();
    }

    private final void Sc() {
        if (this.p == false) goto L5;
        return;
    L5:
        this.p = true;
        com.yy.base.logger.m.l("cpt", "pickPanel ab = " + com.yy.appbase.abtest.newab.d.v().getTest() + ", key = " + d1.g("t_u_game_level_pick_is_show66", false), new Object[0]);
        if (com.yy.appbase.abtest.newab.d.v().matchB() == false) goto L8;
    L12:
        Oc();
        return;
    L8:
        if (d1.g("t_u_game_level_pick_is_show66", false) == true) goto L12;
        UnifyConfig.INSTANCE.getConfigData(BssCode.TEAM_UP_LIST_RELEVANCE_CONFIG, new d(this));
    }

    private final void Tc() {
        com.yy.base.taskexecutor.u.Z(this.r);
        com.yy.base.logger.m.l("cpt", "retainPanel ab = " + com.yy.appbase.abtest.newab.d.u().getTest() + ", key = " + d1.g("key_t_u_retain_panel_is_show1", false), new Object[0]);
        if (com.yy.appbase.abtest.newab.d.u().matchB() == false) goto L5;
    L16:
        this.h.onBack();
        return;
    L5:
        if (d1.g("key_t_u_retain_panel_is_show1", false) == true) goto L16;
        zb r0 = (zb) UnifyConfig.INSTANCE.getConfigDataBySpecifiedType(BssCode.TEAM_UP_LIST_RELEVANCE_CONFIG);
        if (r0 == null) goto L32;
        Long r1 = r0.b();
        if (r1 == null) goto L32;
        long r2 = r1.longValue();
        StringBuilder r3 = new StringBuilder();
        r3.append("minTime ");
        ChannelStatsHelper r5 = ChannelStatsHelper.a;
        r3.append(r5.c());
        com.yy.base.logger.m.l("cpt", r3.toString(), new Object[0]);
        if (r5.c() > ((r2 * ((long) 60)) * ((long) 1000))) goto L14;
        boolean r4 = true;
    L15:
        if (r4 == false) goto L16;
        Iterator<Object> r6 = this.k.a().getDataList().iterator();
    L20:
        if (r6.hasNext() == false) goto L29;
        Object r7 = r6.next();
        if ((r7 instanceof com.yy.appbase.recommend.bean.g) == true) goto L24;
    L26:
        boolean r8 = false;
    L27:
        if (r8 == false) goto L20;
    L30:
        if (r7 == null) goto L32;
        StringBuilder r9 = new StringBuilder();
        r9.append("get a room: id = ");
        com.yy.appbase.recommend.bean.g r10 = (com.yy.appbase.recommend.bean.g) r7;
        r9.append(r10.getId());
        r9.append(" , name = ");
        r9.append(r10.getName());
        com.yy.base.logger.m.l("cpt", r9.toString(), new Object[0]);
        Context r11 = getContext();
        Intrinsics.checkNotNullExpressionValue(r11, "context");
        new TeamUpRetainPanel(r11, r10, this, new TeamUpListWindow$handleShowRetainPanel$1$2$1(this)).L3();
        return;
    L24:
        if (ChannelStatsHelper.a.g(((com.yy.appbase.recommend.bean.g) r7).getId()) == true) goto L26;
        r8 = true;
        goto L27
    L29:
        r7 = null;
        goto L30
    L14:
        r4 = false;
    L32:
        this.h.onBack();
    }

    private final void Uc(String r3) {
        String r4 = kotlin.text.h.f1(r3).toString();
        if ((!kotlin.text.h.C(r4)) == true) goto L5;
        return;
    L5:
        if (com.yy.base.env.a.b(r4) == false) goto L11;
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L18;
        i0 r1 = (i0) r0.U(i0.class);
        if (r1 == null) goto L19;
        r1.nO(r4);
        return;
    L19:
        return;
    L18:
        return;
    L11:
        WebEnvSettings r2 = new WebEnvSettings();
        r2.url = r4;
        r2.backBtnResId = R.drawable.nav_back_white;
        r2.usePageTitle = false;
        r2.isFullScreen = true;
        r2.disablePullRefresh = true;
        com.yy.appbase.service.c0 r5 = ServiceManagerProxy.d();
        if (r5 == null) goto L21;
        h0 r6 = (h0) r5.U(h0.class);
        if (r6 == null) goto L22;
        r6.loadUrl(r2);
        return;
    L22:
        return;
    }

    private final void Yc(TeamUpActivityBean r3) {
        if (Intrinsics.c(com.yy.base.g.u, "TeamUpListWindow") == true) goto L7;
        com.yy.base.logger.m.l("TeamUpListWindow", "not in current win " + com.yy.base.g.u + " ,not show activity dialog", new Object[0]);
        return;
    L7:
        if (this.o != null) goto L9;
        this.o = new com.yy.hiyo.teamup.list.view.i();
    L9:
        com.yy.framework.core.ui.dialog.frame.h r0 = this.n;
        if (r0 == null) goto L13;
        r0.a();
    L13:
        if (this.n != null) goto L15;
        this.n = new com.yy.framework.core.ui.dialog.frame.h(getContext());
    L15:
        com.yy.framework.core.ui.dialog.frame.h r1 = this.n;
        if (r1 == null) goto L18;
        r1.x(this.o);
    L18:
        com.yy.hiyo.teamup.list.view.i r2 = this.o;
        if (r2 == null) goto L21;
        r2.s(r3.getTitle());
    L21:
        com.yy.hiyo.teamup.list.view.i r4 = this.o;
        if (r4 == null) goto L24;
        r4.l(r3.getBtnTex());
    L24:
        com.yy.hiyo.teamup.list.view.i r5 = this.o;
        if (r5 == null) goto L27;
        r5.j(r3.getIconUrl());
    L27:
        com.yy.hiyo.teamup.list.view.i r6 = this.o;
        if (r6 == null) goto L30;
        r6.p(r3.getJumpUrl(), Boolean.valueOf(this.k.a().getNewUser()));
    L30:
        com.yy.hiyo.teamup.list.view.i r7 = this.o;
        if (r7 == null) goto L34;
        r7.t(Boolean.valueOf(this.k.a().getNewUser()));
        return;
    }

    private final void showContent() {
        throw null;
    }

    private final void showError() {
        throw null;
    }

    private final void showLoading() {
        throw null;
    }

    private final void showNoData() {
        throw null;
    }

    public static final /* synthetic */ j1 xc(TeamUpListWindow r0, com.yy.appbase.recommend.bean.c r1, int r2) {
        return r0.Kc(r1, r2);
    }

    public final void Mc(boolean r2) {
        throw null;
    }

    public final boolean Vc() {
        Tc();
        return true;
    }

    @Override // com.yy.appbase.common.event.c
    @NotNull
    public com.yy.appbase.common.event.b getEventHandler() {
        return new c(this);
    }

    @Nullable
    public final com.yy.framework.core.ui.dialog.frame.h getMDialogLinkManager() {
        return this.n;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        throw null;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.architecture.LifecycleWindow2
    protected void onCreate() {
        super.onCreate();
        this.k.Pa(this.g);
        this.k.B();
        this.k.Ko();
        o.a.q();
        this.m = System.currentTimeMillis();
    }

    @Override // com.yy.architecture.LifecycleWindow2
    protected void onDestroy() {
        super.onDestroy();
        com.yy.base.taskexecutor.u.Z(this.r);
        this.i.a();
        this.k.a().reset();
        this.n = null;
        this.o = null;
        o.a.u(this.m);
        com.yy.base.taskexecutor.u.Z(this.s);
    }

    @Override // com.yy.architecture.LifecycleWindow2, com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        com.yy.framework.core.ui.dialog.frame.h r0 = this.n;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    @Override // com.yy.architecture.LifecycleWindow2, com.yy.framework.core.ui.r
    public void onHidden() {
        super.onHidden();
        com.yy.base.taskexecutor.u.Z(this.r);
    }

    @Override // com.yy.architecture.LifecycleWindow2, com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        this.j.Uu();
        this.j.eO();
    }

    public final void setMDialogLinkManager(@Nullable com.yy.framework.core.ui.dialog.frame.h r1) {
        this.n = r1;
    }

    @KvoMethodAnnotation(name = "kvo_center_activity", sourceClass = TeamUpListModuleData.class)
    public final void updateCenterAc(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (r2.i() == false) goto L5;
        return;
    L5:
        TeamUpActivityBean r3 = (TeamUpActivityBean) r2.o();
        if (r3 == null) goto L9;
        Yc(r3);
        return;
    }

    @KvoMethodAnnotation(name = "kvo_follow_total", sourceClass = TeamUpListModuleData.class)
    public final void updateFollowTotal(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "eventIntent");
        if (r6.i() == false) goto L5;
        return;
    L5:
        TeamUpFollowBean r7 = (TeamUpFollowBean) r6.o();
        if (r7 != null) goto L8;
        return;
    L8:
        if (isAttachToWindow() == false) goto L12;
        int r4 = (r7.getTotal() > 0 ? 1 : (r7.getTotal() == 0 ? 0 : -1));
        throw null;
    }

    @KvoMethodAnnotation(name = "kvo_has_more", sourceClass = TeamUpListModuleData.class)
    public final void updateHasMore(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        Boolean r3 = (Boolean) r2.o();
        if (r3 != null) goto L5;
        return;
    L5:
        r3.booleanValue();
        throw null;
    }

    @KvoMethodAnnotation(name = "kvo_loading_more", sourceClass = TeamUpListModuleData.class)
    public final void updateLoadMore(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        Boolean r3 = (Boolean) r2.o();
        if (r3 == null) goto L9;
        r3.booleanValue();
        if (r3.booleanValue() == false) goto L8;
        return;
    L8:
        throw null;
    }

    @KvoMethodAnnotation(name = "kvo_data_list", sourceClass = TeamUpListModuleData.class)
    public final void updatePageData(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "kvoEvent");
        if (r3.i() == false) goto L6;
        return;
    L6:
        if (((com.yy.base.event.kvo.list.a) r3.o()) == null) goto L23;
        KvoListHelper.a r0 = KvoListHelper.a(r3);
        KvoListHelper.KvoListChangeType r4 = KvoListHelper.b(r3);
        int r5 = b.a[r4.ordinal()];
        if (r5 != 1) goto L10;
        this.l.notifyItemRangeInserted(r0.a, r0.b);
        goto L23
    L10:
        if (r5 != 2) goto L12;
        this.l.notifyItemRangeChanged(r0.a, r0.b);
        goto L23
    L12:
        if (r5 != 3) goto L14;
        this.l.notifyItemRangeRemoved(r0.a, r0.b);
        goto L23
    L14:
        if (r5 != 4) goto L16;
        this.l.notifyDataSetChanged();
        goto L23
    L16:
        if (r5 != 5) goto L23;
        me.drakeet.multitype.f r6 = this.l;
        int r1 = r0.a;
        r6.notifyItemMoved(r1, r0.b + r1);
    L23:
        Sc();
    }

    @KvoMethodAnnotation(name = "kvo_recommend_data", sourceClass = TeamUpListModuleData.class)
    public final void updatePushWinShow(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "eventIntent");
        if (r4.i() == false) goto L5;
        return;
    L5:
        TeamUpRecommendRoomBean r5 = (TeamUpRecommendRoomBean) r4.o();
        if (r5 != null) goto L8;
        return;
    L8:
        if (isAttachToWindow() == true) goto L10;
        return;
    L10:
        if (Intrinsics.c(com.yy.base.g.u, "TeamUpListWindow") == true) goto L13;
        com.yy.base.logger.m.l("TeamUpListWindow", "not in current win " + com.yy.base.g.u + " ,not show recommend win", new Object[0]);
        return;
    L13:
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (TextUtils.isEmpty(r5.getCid()) == true) goto L28;
        String r1 = r5.getCid();
        if (r0 == null) goto L20;
        com.yy.hiyo.channel.base.service.j r2 = r0.T0();
        if (r2 == null) goto L20;
        String r3 = r2.e();
    L22:
        if (Intrinsics.c(r1, r3) == true) goto L29;
        new e(this, r5);
        throw null;
    L29:
        return;
    L20:
        r3 = null;
        goto L22
    }

    @KvoMethodAnnotation(name = "kvo_completed_center_activity_request", sourceClass = TeamUpListModuleData.class)
    public final void updateRecommendRoom(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (this.k.a().getCompletedTaskRequest() == false) goto L10;
        com.yy.hiyo.teamup.list.base.b r3 = this.k;
        Game r0 = this.g;
        if (r0 == null) goto L7;
        String r1 = r0.getGid();
    L8:
        r3.jv(r1);
        return;
    L7:
        r1 = null;
        goto L8
    }

    @KvoMethodAnnotation(name = "kvo_page_status", sourceClass = TeamUpListModuleData.class)
    public final void updateStatus(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        TeamUpListModuleData.Status r3 = (TeamUpListModuleData.Status) r2.o();
        if (r3 == null) goto L18;
        int r4 = b.b[r3.ordinal()];
        if (r4 != 1) goto L7;
        showContent();
        return;
    L7:
        if (r4 != 2) goto L9;
        showLoading();
        return;
    L9:
        if (r4 != 3) goto L11;
        showNoData();
        return;
    L11:
        if (r4 != 4) goto L22;
        showError();
        return;
    L22:
        return;
    }
}
