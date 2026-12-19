package com.yy.hiyo.teamup.list.player;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.architecture.LifecycleWindow2;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.list.KvoListHelper;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.base.service.ITeamUpGameProfileService;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.hiyo.teamup.list.base.TeamUpPlayerService2Data;
import com.yy.hiyo.teamup.list.bean.Game;
import com.yy.hiyo.teamup.list.bean.TeamUpFilter;
import com.yy.hiyo.teamup.list.o;
import com.yy.hiyo.teamup.list.viewholder.p;
import java.util.Collection;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.srv.teamupmatch.GangUpPlayer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class TeamUpPlayerWindow2 extends LifecycleWindow2 {

    @NotNull
    private final com.yy.hiyo.teamup.list.player.a f;
    private final com.yy.hiyo.teamup.list.base.c g;
    private final m1 h;

    @NotNull
    private final com.yy.base.event.kvo.helper.a i;

    @NotNull
    private final SimpleTitleBar j;

    @NotNull
    private final CommonStatusLayout k;

    @NotNull
    private final ViewGroup l;

    @NotNull
    private final SmartRefreshLayout m;

    @NotNull
    private final YYRecyclerView n;

    @NotNull
    private final me.drakeet.multitype.f o;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;
        public static final /* synthetic */ int[] b = null;

        static {
            int[] r0 = new int[TeamUpPlayerService2Data.RefreshingState.values().length];
            r0[TeamUpPlayerService2Data.RefreshingState.NONE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L18
        L33:
            r0[TeamUpPlayerService2Data.RefreshingState.LOADING.ordinal()] = 2;     // Catch: NoSuchFieldError -> L19
        L43:
            r0[TeamUpPlayerService2Data.RefreshingState.LOADING_MORE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L20
        L35:
            r0[TeamUpPlayerService2Data.RefreshingState.ERROR.ordinal()] = 4;     // Catch: NoSuchFieldError -> L21
        L10:
            a = r0;
            int[] r1 = new int[KvoListHelper.KvoListChangeType.values().length];
            r1[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Insert.ordinal()] = 1;     // Catch: NoSuchFieldError -> L22
        L39:
            r1[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Replace.ordinal()] = 2;     // Catch: NoSuchFieldError -> L23
        L27:
            r1[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Remove.ordinal()] = 3;     // Catch: NoSuchFieldError -> L24
        L37:
            r1[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Move.ordinal()] = 4;     // Catch: NoSuchFieldError -> L25
        L31:
            r1[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Reload.ordinal()] = 5;     // Catch: NoSuchFieldError -> L26
        L16:
            b = r1;
        }
    }

    @SourceDebugExtension
    public static final class b extends RecyclerView.l {
        final /* synthetic */ YYRecyclerView a;

        b(YYRecyclerView r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            RecyclerView.m r6 = this.a.getLayoutManager();
            Intrinsics.f(r6, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            if (((LinearLayoutManager) r6).getPosition(r3) != 0) goto L5;
            float r7 = 10;
            r2.set(0, w0.d(r7), 0, w0.d(r7));
            return;
        L5:
            r2.set(0, 0, 0, w0.d(10));
        }
    }

    public static final class c implements com.yy.appbase.common.event.c {
        final /* synthetic */ TeamUpPlayerWindow2 a;

        public static final class a implements com.yy.appbase.common.event.b {
            final /* synthetic */ TeamUpPlayerWindow2 a;

            a(TeamUpPlayerWindow2 r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.common.event.b
            public void ne(@NotNull com.yy.appbase.common.event.a r1, @Nullable Map<String, ? extends Object> r2) {
                Intrinsics.checkNotNullParameter(r1, "event");
                if ((r1 instanceof com.yy.hiyo.teamup.list.event.b) == false) goto L6;
                TeamUpPlayerWindow2.Ic(this.a).AA(false);
                return;
            }
        }

        c(TeamUpPlayerWindow2 r1) {
            this.a = r1;
        }

        @NotNull
        public a a() {
            return new a(this.a);
        }

        @Override // com.yy.appbase.common.event.c
        public /* bridge */ /* synthetic */ com.yy.appbase.common.event.b getEventHandler() {
            return a();
        }
    }

    public static final class d extends ITeamUpGameProfileService.a {
        final /* synthetic */ TeamUpPlayerWindow2 a;

        d(TeamUpPlayerWindow2 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.a, com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.b
        public void S1() {
            super.S1();
            TeamUpPlayerWindow2.Jc(this.a).jc().c(null, "", true, ITeamUpGameProfileService.OpenTeamUpSource.TEAM_UP_MASTER_LIST_EDIT_PROFILE, null);
        }
    }

    public TeamUpPlayerWindow2(@NotNull Context r3, @NotNull com.yy.hiyo.teamup.list.player.a r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "uiCallBack");
        super(r3, r4, "TeamUpPlayerWindow2");
        this.f = r4;
        this.g = (com.yy.hiyo.teamup.list.base.c) ServiceManagerProxy.getService(com.yy.hiyo.teamup.list.base.c.class);
        this.h = (m1) ServiceManagerProxy.getService(m1.class);
        this.i = new com.yy.base.event.kvo.helper.a(this);
        LayoutInflater.from(r3).inflate(R.layout.window_team_up_player_2, getBaseLayer(), true);
        View r5 = findViewById(R.id.player_title_bar);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.player_title_bar)");
        this.j = (SimpleTitleBar) r5;
        View r6 = findViewById(R.id.player_status_layout);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.player_status_layout)");
        this.k = (CommonStatusLayout) r6;
        View r7 = findViewById(R.id.player_filter_container);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.player_filter_container)");
        this.l = (ViewGroup) r7;
        View r8 = findViewById(R.id.player_refresh_layout);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.player_refresh_layout)");
        this.m = (SmartRefreshLayout) r8;
        View r9 = findViewById(R.id.player_list_view);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.player_list_view)");
        this.n = (YYRecyclerView) r9;
        this.o = new me.drakeet.multitype.f();
    }

    public static /* synthetic */ void Ac(TeamUpPlayerWindow2 r0) {
        Nc(r0);
    }

    public static /* synthetic */ void Bc(TeamUpPlayerWindow2 r0, View r1) {
        Vc(r0, r1);
    }

    public static /* synthetic */ void Cc(TeamUpPlayerWindow2 r0, int r1) {
        Oc(r0, r1);
    }

    public static /* synthetic */ void Ec(TeamUpPlayerWindow2 r0, View r1) {
        Mc(r0, r1);
    }

    public static /* synthetic */ void Fc(TeamUpPlayerWindow2 r0, com.scwang.smartrefresh.layout.api.i r1) {
        Sc(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.teamup.list.base.c Ic(TeamUpPlayerWindow2 r0) {
        return r0.g;
    }

    public static final /* synthetic */ m1 Jc(TeamUpPlayerWindow2 r0) {
        return r0.h;
    }

    public static final /* synthetic */ void Kc(TeamUpPlayerWindow2 r0) {
        r0.Uc();
    }

    private static final void Mc(TeamUpPlayerWindow2 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.f.onBack();
    }

    private static final void Nc(TeamUpPlayerWindow2 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.g.AA(true);
    }

    private static final void Oc(TeamUpPlayerWindow2 r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 != 1) goto L6;
        r1.g.AA(true);
        return;
    }

    private static final void Sc(TeamUpPlayerWindow2 r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        if ((!r1.g.getData().getPlayerList().isEmpty()) == false) goto L6;
        r1.g.AA(true);
        return;
    }

    private static final void Tc(TeamUpPlayerWindow2 r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.g.P4();
    }

    private final void Uc() {
        ITeamUpGameProfileService.DefaultImpls.b(this.h.jc(), null, ITeamUpGameProfileService.OpenTeamUpSource.TEAM_UP_MASTER_LIST_EDIT_PROFILE, new d(this), null, 8, null);
    }

    private static final void Vc(TeamUpPlayerWindow2 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Uc();
    }

    public static /* synthetic */ void xc(TeamUpPlayerWindow2 r0, com.scwang.smartrefresh.layout.api.i r1) {
        Tc(r0, r1);
    }

    @KvoMethodAnnotation(name = "kvo_team_up_filter_list", sourceClass = TeamUpFilter.class)
    public final void filterListChanged(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        ViewGroup r0 = this.l;
        Collection r4 = (Collection) r3.o();
        int r1 = 0;
        if (r4 != null) goto L5;
    L8:
        boolean r5 = true;
    L9:
        if (r5 == false) goto L11;
        r1 = 8;
    L11:
        r0.setVisibility(r1);
        return;
    L5:
        if (r4.isEmpty() == true) goto L8;
        r5 = false;
        goto L9
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @NotNull
    public View getNeedOffsetView() {
        return this.j;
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
        this.j.setNavOnClickListener(new i(this));
        YYRecyclerView r0 = this.n;
        me.drakeet.multitype.f r1 = this.o;
        r1.y(this.g.getData().getPlayerList());
        r1.w(GangUpPlayer.class, p.t.a());
        r0.setAdapter(r1);
        r0.setLayoutManager(new LinearLayoutManager(r0.getContext(), 1, false));
        r0.addItemDecoration(new b(r0));
        CommonStatusLayout r2 = this.k;
        r2.setNoDataCallback(new j(this));
        r2.setRequestCallback(new k(this));
        SmartRefreshLayout r3 = this.m;
        r3.T(new l(this));
        r3.R(new m(this));
        View r4 = View.inflate(getContext(), R.layout.teamup_filter_vh, this.l);
        Intrinsics.checkNotNullExpressionValue(r4, "inflate(context, R.layou…lter_vh, filterContainer)");
        com.yy.hiyo.teamup.list.viewholder.i r5 = new com.yy.hiyo.teamup.list.viewholder.i(r4);
        r5.C(this.g.getData().getFilterData());
        r5.v(new c(this));
        this.g.ka();
        TeamUpFilter r6 = this.g.getData().getFilterData();
        String r7 = d1.p("last_team_up_plugin_id", "");
        Intrinsics.checkNotNullExpressionValue(r7, "gid");
        if (kotlin.text.h.C(r7) == false) goto L5;
        Game r8 = null;
    L6:
        r6.refreshData(r8);
        this.g.AA(true);
        this.i.d(this.g.getData().getFilterData());
        this.i.d(this.g.getData());
        o.a.s();
        return;
    L5:
        r8 = new Game(r7, "");
        goto L6
    }

    @Override // com.yy.architecture.LifecycleWindow2
    protected void onDestroy() {
        super.onDestroy();
        this.i.a();
    }

    @KvoMethodAnnotation(name = "playerList", sourceClass = TeamUpPlayerService2Data.class)
    public final void playerListChanged(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        KvoListHelper.a r0 = KvoListHelper.a(r3);
        KvoListHelper.KvoListChangeType r4 = KvoListHelper.b(r3);
        int r5 = a.b[r4.ordinal()];
        if (r5 != 1) goto L5;
        this.o.notifyItemRangeInserted(r0.a, r0.b);
        return;
    L5:
        if (r5 != 2) goto L7;
        this.o.notifyItemRangeChanged(r0.a, r0.b);
        return;
    L7:
        if (r5 != 3) goto L9;
        this.o.notifyItemRangeRemoved(r0.a, r0.b);
        return;
    L9:
        if (r5 != 4) goto L11;
        me.drakeet.multitype.f r6 = this.o;
        int r1 = r0.a;
        r6.notifyItemMoved(r1, r0.b + r1);
        return;
    L11:
        if (r5 != 5) goto L23;
        this.o.notifyDataSetChanged();
        this.n.scrollToPosition(0);
        return;
    }

    @KvoMethodAnnotation(name = "playerListHasMore", sourceClass = TeamUpPlayerService2Data.class)
    public final void playerListHasMore(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        SmartRefreshLayout r0 = this.m;
        Boolean r3 = (Boolean) r2.o();
        if (r3 != null) goto L5;
        boolean r4 = false;
    L6:
        r0.K(r4);
        return;
    L5:
        r4 = r3.booleanValue();
        goto L6
    }

    @KvoMethodAnnotation(name = "playerListRefreshingState", sourceClass = TeamUpPlayerService2Data.class)
    public final void playerRefreshingStateChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        TeamUpPlayerService2Data.RefreshingState r3 = (TeamUpPlayerService2Data.RefreshingState) r2.o();
        if (r3 != null) goto L5;
        return;
    L5:
        int r4 = a.a[r3.ordinal()];
        if (r4 != 1) goto L8;
        this.m.w();
        this.m.r();
        if (this.g.getData().getPlayerList().isEmpty() == false) goto L23;
        this.k.showNoData();
        return;
    L23:
        this.k.showContent();
        return;
    L8:
        if (r4 == 2) goto L17;
        if (r4 != 3) goto L12;
        this.k.showContent();
        this.m.n();
        return;
    L12:
        if (r4 != 4) goto L30;
        this.m.w();
        this.m.r();
        this.k.showError();
        return;
    L30:
        return;
    L17:
        if (this.g.getData().getPlayerList().isEmpty() == false) goto L19;
        this.k.showLoading();
        return;
    L19:
        this.k.showContent();
        this.m.r();
        this.m.p();
    }

    @KvoMethodAnnotation(name = "titleBarShowEditGameProfileBtn", sourceClass = TeamUpPlayerService2Data.class)
    public final void titleBarShowEditGameProfileBtnChanged(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        if (Intrinsics.c(r4.o(), Boolean.TRUE) == false) goto L7;
        this.j.D3(R.drawable.icon_teamup_master_page_edit_game_info, new n(this));
        if (d1.g("is_dilaog_game_profile_show", false) == true) goto L9;
        this.h.jc().d(new AnonymousClass2(this), AnonymousClass3.INSTANCE);
        return;
    L9:
        return;
    L7:
        this.j.D3(0, null);
    }
}
