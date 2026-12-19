package com.yy.hiyo.teamup.list.player;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.bean.TeamUpUserConfig;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.hiyo.teamup.list.base.TeamUpPlayerService2Data;
import com.yy.hiyo.teamup.list.bean.FilterContentBean;
import com.yy.hiyo.teamup.list.bean.FilterItemBean;
import common.Page;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.srv.teamupmatch.GangUpPlayer;
import net.ihago.room.srv.teamupmatch.GetGangUpPlayersReq;
import net.ihago.room.srv.teamupmatch.GetGangUpPlayersRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class TeamUpPlayerService2 implements com.yy.hiyo.teamup.list.base.c {
    private final m1 a;

    @Nullable
    private GetGangUpPlayersReq b;

    @NotNull
    private final TeamUpPlayerService2Data c;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[FilterItemBean.Type.values().length];
            r0[FilterItemBean.Type.GENDER.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[FilterItemBean.Type.GAME.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ TeamUpPlayerService2 a;

        public b(TeamUpPlayerService2 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TeamUpPlayerService2Data.RefreshingState r0 = this.a.getData().getPlayerListRefreshingState();
            TeamUpPlayerService2Data.RefreshingState r1 = TeamUpPlayerService2Data.RefreshingState.LOADING_MORE;
            if (r0 != r1) goto L5;
            return;
        L5:
            if (this.a.getData().getPlayerListRefreshingState() != TeamUpPlayerService2Data.RefreshingState.ERROR) goto L7;
            return;
        L7:
            if (this.a.getData().getPlayerListRefreshingState() == TeamUpPlayerService2Data.RefreshingState.LOADING) goto L13;
            this.a.getData().setPlayerListRefreshingState(r1);
            com.yy.base.logger.m.l("TeamUpPlayerService2", "requestPlayerLoadMore start", new Object[0]);
            GetGangUpPlayersReq r2 = TeamUpPlayerService2.d(this.a).page(new Page.Builder().limit(20L).offset(Long.valueOf(this.a.getData().getPlayerListCurOffset())).snap(Long.valueOf(this.a.getData().getPlayerListCurSnapshot())).build()).build();
            TeamUpPlayerService2.e(this.a, r2).i().c(new c(this.a)).b(new d(this.a)).g();
            return;
        }
    }

    static final class c<T> implements androidx.core.util.a {
        final /* synthetic */ TeamUpPlayerService2 a;

        c(TeamUpPlayerService2 r1) {
            this.a = r1;
        }

        public final void a(Pair<Page, ? extends List<GangUpPlayer>> r8) {
            Page r0 = r8.component1();
            List<GangUpPlayer> r9 = r8.component2();
            this.a.getData().getPlayerListRefreshingState();
            TeamUpPlayerService2Data.RefreshingState r1 = TeamUpPlayerService2Data.RefreshingState.NONE;
            boolean r2 = false;
            com.yy.base.logger.m.l("TeamUpPlayerService2", "requestPlayerLoadMore success", new Object[0]);
            TeamUpPlayerService2Data r3 = this.a.getData();
            Long r4 = r0.offset;
            Intrinsics.checkNotNullExpressionValue(r4, "page.offset");
            r3.setPlayerListCurOffset(r4.longValue());
            TeamUpPlayerService2Data r5 = this.a.getData();
            Long r6 = r0.snap;
            Intrinsics.checkNotNullExpressionValue(r6, "page.snap");
            r5.setPlayerListCurSnapshot(r6.longValue());
            TeamUpPlayerService2Data r7 = this.a.getData();
            Long r10 = r0.offset;
            Intrinsics.checkNotNullExpressionValue(r10, "page.offset");
            long r11 = r10.longValue();
            Long r12 = r0.total;
            Intrinsics.checkNotNullExpressionValue(r12, "page.total");
            if (r11 >= r12.longValue()) goto L5;
            r2 = true;
        L5:
            r7.setPlayerListHasMore(r2);
            this.a.getData().getPlayerList().addAll(r9);
            this.a.getData().setPlayerListRefreshingState(TeamUpPlayerService2Data.RefreshingState.NONE);
        }

        @Override // androidx.core.util.a
        public /* bridge */ /* synthetic */ void accept(Object r1) {
            a((Pair) r1);
        }
    }

    static final class d<T> implements androidx.core.util.a {
        final /* synthetic */ TeamUpPlayerService2 a;

        d(TeamUpPlayerService2 r1) {
            this.a = r1;
        }

        public final void a(Throwable r3) {
            com.yy.base.logger.m.l("TeamUpPlayerService2", "requestPlayerLoadMore error " + r3, new Object[0]);
            this.a.getData().setPlayerListRefreshingState(TeamUpPlayerService2Data.RefreshingState.NONE);
        }

        @Override // androidx.core.util.a
        public /* bridge */ /* synthetic */ void accept(Object r1) {
            a((Throwable) r1);
        }
    }

    public static final class e implements com.yy.appbase.callback.b<TeamUpUserConfig> {
        final /* synthetic */ TeamUpPlayerService2 a;

        e(TeamUpPlayerService2 r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(TeamUpUserConfig r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            this.a.getData().setTitleBarShowEditGameProfileBtn(false);
        }

        public void a(@Nullable TeamUpUserConfig r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            TeamUpPlayerService2Data r4 = this.a.getData();
            if (r2 == null) goto L5;
            boolean r5 = r2.isExpert();
        L6:
            r4.setTitleBarShowEditGameProfileBtn(r5);
            return;
        L5:
            r5 = false;
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class f implements Runnable {
        final /* synthetic */ TeamUpPlayerService2 a;
        final /* synthetic */ boolean b;

        public f(TeamUpPlayerService2 r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TeamUpPlayerService2Data.RefreshingState r0 = this.a.getData().getPlayerListRefreshingState();
            TeamUpPlayerService2Data.RefreshingState r1 = TeamUpPlayerService2Data.RefreshingState.LOADING;
            if (r0 == r1) goto L13;
            GetGangUpPlayersReq r2 = TeamUpPlayerService2.d(this.a).page(new Page.Builder().limit(20L).offset(0L).snap(0L).build()).build();
            if (Intrinsics.c(r2, TeamUpPlayerService2.c(this.a)) == true) goto L8;
        L10:
            TeamUpPlayerService2.f(this.a, r2);
            this.a.getData().setPlayerListRefreshingState(r1);
            com.yy.base.logger.m.l("TeamUpPlayerService2", "requestPlayerRefresh", new Object[0]);
            TeamUpPlayerService2.e(this.a, r2).i().c(new g(this.a)).b(new h(this.a)).g();
            return;
        L8:
            if (this.b == true) goto L10;
            this.a.getData().setPlayerListRefreshingState(TeamUpPlayerService2Data.RefreshingState.NONE);
            return;
        }
    }

    static final class g<T> implements androidx.core.util.a {
        final /* synthetic */ TeamUpPlayerService2 a;

        g(TeamUpPlayerService2 r1) {
            this.a = r1;
        }

        public final void a(Pair<Page, ? extends List<GangUpPlayer>> r8) {
            Page r0 = r8.component1();
            List<GangUpPlayer> r9 = r8.component2();
            boolean r1 = false;
            com.yy.base.logger.m.l("TeamUpPlayerService2", "requestPlayerRefresh success", new Object[0]);
            TeamUpPlayerService2Data r2 = this.a.getData();
            Long r3 = r0.offset;
            Intrinsics.checkNotNullExpressionValue(r3, "page.offset");
            r2.setPlayerListCurOffset(r3.longValue());
            TeamUpPlayerService2Data r4 = this.a.getData();
            Long r5 = r0.snap;
            Intrinsics.checkNotNullExpressionValue(r5, "page.snap");
            r4.setPlayerListCurSnapshot(r5.longValue());
            TeamUpPlayerService2Data r6 = this.a.getData();
            Long r7 = r0.offset;
            Intrinsics.checkNotNullExpressionValue(r7, "page.offset");
            long r10 = r7.longValue();
            Long r11 = r0.total;
            Intrinsics.checkNotNullExpressionValue(r11, "page.total");
            if (r10 >= r11.longValue()) goto L5;
            r1 = true;
        L5:
            r6.setPlayerListHasMore(r1);
            this.a.getData().getPlayerList().d(r9);
            this.a.getData().setPlayerListRefreshingState(TeamUpPlayerService2Data.RefreshingState.NONE);
        }

        @Override // androidx.core.util.a
        public /* bridge */ /* synthetic */ void accept(Object r1) {
            a((Pair) r1);
        }
    }

    static final class h<T> implements androidx.core.util.a {
        final /* synthetic */ TeamUpPlayerService2 a;

        h(TeamUpPlayerService2 r1) {
            this.a = r1;
        }

        public final void a(Throwable r3) {
            com.yy.base.logger.m.l("TeamUpPlayerService2", "requestPlayerRefresh error " + r3, new Object[0]);
            this.a.getData().setPlayerListRefreshingState(TeamUpPlayerService2Data.RefreshingState.ERROR);
        }

        @Override // androidx.core.util.a
        public /* bridge */ /* synthetic */ void accept(Object r1) {
            a((Throwable) r1);
        }
    }

    public TeamUpPlayerService2() {
        this.a = (m1) ServiceManagerProxy.getService(m1.class);
        this.c = new TeamUpPlayerService2Data();
    }

    public static /* synthetic */ Pair b(GetGangUpPlayersRes r0) {
        return l(r0);
    }

    public static final /* synthetic */ GetGangUpPlayersReq c(TeamUpPlayerService2 r0) {
        return r0.b;
    }

    public static final /* synthetic */ GetGangUpPlayersReq.Builder d(TeamUpPlayerService2 r0) {
        return r0.h();
    }

    public static final /* synthetic */ com.yy.base.taskexecutor.job.a e(TeamUpPlayerService2 r0, GetGangUpPlayersReq r1) {
        return r0.i(r1);
    }

    public static final /* synthetic */ void f(TeamUpPlayerService2 r0, GetGangUpPlayersReq r1) {
        r0.b = r1;
    }

    private final GetGangUpPlayersReq.Builder h() {
        GetGangUpPlayersReq.Builder r0 = new GetGangUpPlayersReq.Builder();
        Iterator<FilterItemBean> r1 = getData().getFilterData().getMDataList().iterator();
    L4:
        if (r1.hasNext() == false) goto L18;
        FilterItemBean r2 = r1.next();
        FilterItemBean.Type r3 = r2.getType();
        int r4 = a.a[r3.ordinal()];
        String r5 = null;
        if (r4 != 1) goto L8;
        FilterContentBean r6 = r2.getSelectedItem();
        if (r6 == null) goto L17;
        r5 = r6.getFiled();
    L17:
        r0.sex = r5;
        goto L4
    L8:
        if (r4 != 2) goto L4;
        FilterContentBean r7 = r2.getSelectedItem();
        if (r7 == null) goto L13;
        r5 = r7.getFiled();
    L13:
        r0.gid = r5;
        goto L4
    L18:
        return r0;
    }

    private final com.yy.base.taskexecutor.job.a<Pair<Page, List<GangUpPlayer>>> i(GetGangUpPlayersReq r2) {
        com.yy.base.taskexecutor.job.a r3 = com.yy.base.taskexecutor.job.a.e(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "just(req)");
        com.yy.base.taskexecutor.job.a<Pair<Page, List<GangUpPlayer>>> r4 = com.yy.base.taskexecutor.job.d.c(r3, TeamUpPlayerService2$getPlayerListTask$1.INSTANCE).j().f(new com.yy.hiyo.teamup.list.player.c());
        Intrinsics.checkNotNullExpressionValue(r4, "just(req)\n            .f…          )\n            }");
        return r4;
    }

    private static final Pair l(GetGangUpPlayersRes r2) {
        return new Pair(r2.page, r2.players);
    }

    @Override // com.yy.hiyo.teamup.list.base.c
    public void AA(boolean r7) {
        if (u.O() == false) goto L12;
        TeamUpPlayerService2Data.RefreshingState r0 = getData().getPlayerListRefreshingState();
        TeamUpPlayerService2Data.RefreshingState r1 = TeamUpPlayerService2Data.RefreshingState.LOADING;
        if (r0 == r1) goto L16;
        GetGangUpPlayersReq r2 = d(this).page(new Page.Builder().limit(20L).offset(0L).snap(0L).build()).build();
        if (Intrinsics.c(r2, c(this)) == false) goto L11;
        if (r7 == true) goto L11;
        getData().setPlayerListRefreshingState(TeamUpPlayerService2Data.RefreshingState.NONE);
        return;
    L11:
        f(this, r2);
        getData().setPlayerListRefreshingState(r1);
        com.yy.base.logger.m.l("TeamUpPlayerService2", "requestPlayerRefresh", new Object[0]);
        e(this, r2).i().c(new g(this)).b(new h(this)).g();
        return;
    L16:
        return;
    L12:
        u.W(new f(this, r7));
    }

    @Override // com.yy.hiyo.teamup.list.base.c
    public void P4() {
        if (u.O() == false) goto L12;
        TeamUpPlayerService2Data.RefreshingState r0 = getData().getPlayerListRefreshingState();
        TeamUpPlayerService2Data.RefreshingState r1 = TeamUpPlayerService2Data.RefreshingState.LOADING_MORE;
        if (r0 != r1) goto L7;
        return;
    L7:
        if (getData().getPlayerListRefreshingState() != TeamUpPlayerService2Data.RefreshingState.ERROR) goto L9;
        return;
    L9:
        if (getData().getPlayerListRefreshingState() == TeamUpPlayerService2Data.RefreshingState.LOADING) goto L17;
        getData().setPlayerListRefreshingState(r1);
        com.yy.base.logger.m.l("TeamUpPlayerService2", "requestPlayerLoadMore start", new Object[0]);
        e(this, d(this).page(new Page.Builder().limit(20L).offset(Long.valueOf(getData().getPlayerListCurOffset())).snap(Long.valueOf(getData().getPlayerListCurSnapshot())).build()).build()).i().c(new c(this)).b(new d(this)).g();
        return;
    L17:
        return;
    L12:
        u.W(new b(this));
    }

    @Override // com.yy.hiyo.teamup.list.base.c
    @NotNull
    public TeamUpPlayerService2Data getData() {
        return this.c;
    }

    @Override // com.yy.hiyo.teamup.list.base.c
    public void ka() {
        this.a.XH(true, new e(this));
    }
}
