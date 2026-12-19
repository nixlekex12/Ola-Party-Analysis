package com.yy.hiyo.teamup.list.player;

import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.g0;
import com.yy.base.utils.r;
import com.yy.hiyo.teamup.list.base.TeamUpPlayerModuleData;
import com.yy.hiyo.teamup.list.bean.FilterContentBean;
import com.yy.hiyo.teamup.list.bean.FilterItemBean;
import com.yy.hiyo.teamup.list.bean.TeamUpFilter;
import com.yy.hiyo.teamup.list.bean.TeamUpPlayerBean;
import com.yy.hiyo.teamup.list.bean.UserStatusBean;
import common.Page;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.srv.teamupmatch.GangUpPlayer;
import net.ihago.room.srv.teamupmatch.GetGangUpPlayersReq;
import net.ihago.room.srv.teamupmatch.GetGangUpPlayersRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class TeamUpPlayerService implements com.yy.hiyo.teamup.list.base.d {

    @NotNull
    public static final a c = null;

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final com.yy.base.cache.e<UserStatusBean> b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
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

    public static final class c extends com.yy.hiyo.proto.callback.k<GetGangUpPlayersRes> {
        final /* synthetic */ TeamUpPlayerService g;

        c(TeamUpPlayerService r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetGangUpPlayersRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            TeamUpPlayerService.d(this.g).setLoadingMore(false);
            com.yy.base.logger.m.l("TeamUpPlayerService", "requestLoadMore onError code = " + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetGangUpPlayersRes) r1, r2, r4);
        }

        public void x(@NotNull GetGangUpPlayersRes r6, long r7, @Nullable String r9) {
            Intrinsics.checkNotNullParameter(r6, "res");
            TeamUpPlayerService.d(this.g).setLoadingMore(false);
            if (q(r7) == false) goto L9;
            TeamUpPlayerModuleData r8 = TeamUpPlayerService.d(this.g);
            Long r10 = r6.page.offset;
            Intrinsics.checkNotNullExpressionValue(r10, "res.page.offset");
            r8.setCurrOffset(r10.longValue());
            TeamUpPlayerModuleData r11 = TeamUpPlayerService.d(this.g);
            Long r12 = r6.page.snap;
            Intrinsics.checkNotNullExpressionValue(r12, "res.page.snap");
            r11.setCurrSnap(r12.longValue());
            TeamUpPlayerModuleData r13 = TeamUpPlayerService.d(this.g);
            Long r14 = r6.page.offset;
            Intrinsics.checkNotNullExpressionValue(r14, "res.page.offset");
            long r15 = r14.longValue();
            Long r2 = r6.page.total;
            Intrinsics.checkNotNullExpressionValue(r2, "res.page.total");
            if (r15 >= r2.longValue()) goto L7;
            boolean r16 = true;
        L8:
            r13.setHasMore(r16);
            com.yy.base.event.kvo.list.a<Object> r17 = TeamUpPlayerService.d(this.g).getDataList();
            TeamUpPlayerService r18 = this.g;
            List<GangUpPlayer> r19 = r6.players;
            Intrinsics.checkNotNullExpressionValue(r19, "res.players");
            r17.addAll(TeamUpPlayerService.c(r18, TeamUpPlayerService.b(r18, r19)));
            com.yy.base.logger.m.l("TeamUpPlayerService", "requestLoadMore onSuccess page = " + r6.page, new Object[0]);
            return;
        L7:
            r16 = false;
            goto L8
        L9:
            com.yy.base.logger.m.l("TeamUpPlayerService", "requestLoadMore error code = " + r7, new Object[0]);
        }
    }

    @SourceDebugExtension
    public static final class d implements com.yy.appbase.service.callback.h {
        final /* synthetic */ TeamUpPlayerService a;
        final /* synthetic */ List<Long> b;

        d(TeamUpPlayerService r1, List<Long> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.callback.h
        public void b(@Nullable HashMap<Long, Boolean> r5) {
            if (r5 == null) goto L9;
            Set<Map.Entry<Long, Boolean>> r6 = r5.entrySet();
            if (r6 == null) goto L11;
            TeamUpPlayerService r0 = this.a;
            Iterator<T> r7 = r6.iterator();
        L7:
            if (r7.hasNext() == false) goto L12;
            Map.Entry r1 = (Map.Entry) r7.next();
            Object r2 = r1.getKey();
            Intrinsics.checkNotNullExpressionValue(r2, "it.key");
            r0.Id(((Number) r2).longValue()).setValue("online_status", r1.getValue());
            goto L7
        L12:
            return;
        L11:
            return;
        }

        @Override // com.yy.appbase.service.callback.h
        public void c(@Nullable String r2, @Nullable Exception r3) {
            com.yy.base.logger.m.d("TeamUpPlayerService", "fetchOnlineStatus failed, code: " + r2 + ", uidList: " + this.b, new Object[0]);
        }
    }

    public static final class e extends com.yy.hiyo.proto.callback.k<GetGangUpPlayersRes> {
        final /* synthetic */ TeamUpPlayerService g;

        e(TeamUpPlayerService r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetGangUpPlayersRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "reason");
            com.yy.base.logger.m.l("TeamUpPlayerService", "requestRefresh onError code = " + r3, new Object[0]);
            TeamUpPlayerService.f(this.g);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetGangUpPlayersRes) r1, r2, r4);
        }

        public void x(@NotNull GetGangUpPlayersRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, "res");
            boolean r1 = false;
            if (q(r6) == false) goto L12;
            com.yy.base.logger.m.l("TeamUpPlayerService", "requestRefresh onSuccess", new Object[0]);
            TeamUpPlayerModuleData r7 = TeamUpPlayerService.d(this.g);
            Long r9 = r5.page.offset;
            Intrinsics.checkNotNullExpressionValue(r9, "res.page.offset");
            r7.setCurrOffset(r9.longValue());
            TeamUpPlayerModuleData r10 = TeamUpPlayerService.d(this.g);
            Long r11 = r5.page.snap;
            Intrinsics.checkNotNullExpressionValue(r11, "res.page.snap");
            r10.setCurrSnap(r11.longValue());
            TeamUpPlayerModuleData r12 = TeamUpPlayerService.d(this.g);
            Long r13 = r5.page.offset;
            Intrinsics.checkNotNullExpressionValue(r13, "res.page.offset");
            long r14 = r13.longValue();
            Long r0 = r5.page.total;
            Intrinsics.checkNotNullExpressionValue(r0, "res.page.total");
            if (r14 >= r0.longValue()) goto L7;
            r1 = true;
        L7:
            r12.setHasMore(r1);
            com.yy.base.event.kvo.list.a<Object> r15 = TeamUpPlayerService.d(this.g).getDataList();
            TeamUpPlayerService r16 = this.g;
            List<GangUpPlayer> r17 = r5.players;
            Intrinsics.checkNotNullExpressionValue(r17, "res.players");
            r15.d(TeamUpPlayerService.b(r16, r17));
            TeamUpPlayerService.e(this.g);
            if (r.f(TeamUpPlayerService.d(this.g).getDataList()) == false) goto L10;
            TeamUpPlayerModuleData r18 = TeamUpPlayerService.d(this.g);
            TeamUpPlayerModuleData.Status r19 = TeamUpPlayerModuleData.Status.NoData;
        L11:
            r18.setStatus(r19);
            return;
        L10:
            r18 = TeamUpPlayerService.d(this.g);
            r19 = TeamUpPlayerModuleData.Status.ShowData;
            goto L11
        L12:
            com.yy.base.logger.m.l("TeamUpPlayerService", "requestFirstPage error code = " + r6, new Object[0]);
            TeamUpPlayerService.f(this.g);
        }
    }

    public static final class f extends com.yy.base.cache.e.c<UserStatusBean> {
        f() {
        }

        @Override // com.yy.base.cache.e.c
        public /* bridge */ /* synthetic */ UserStatusBean b(com.yy.base.cache.h r1) {
            return d(r1);
        }

        @Override // com.yy.base.cache.e.c
        public void c(@NotNull com.yy.base.cache.h r2, @NotNull com.yy.base.cache.i<UserStatusBean> r3) {
            Intrinsics.checkNotNullParameter(r2, "cacheKey");
            Intrinsics.checkNotNullParameter(r3, "cacheObject");
        }

        @Nullable
        public UserStatusBean d(@NotNull com.yy.base.cache.h r4) {
            Intrinsics.checkNotNullParameter(r4, "cacheKey");
            UserStatusBean r0 = new UserStatusBean();
            Object r5 = r4.b(0);
            Intrinsics.checkNotNullExpressionValue(r5, "cacheKey.keyAt(0)");
            r0.uid = ((Number) r5).longValue();
            return r0;
        }
    }

    static {
        c = new a(null);
    }

    public TeamUpPlayerService() {
        this.a = kotlin.k.b(TeamUpPlayerService$moduleData$2.INSTANCE);
        com.yy.base.cache.e<UserStatusBean> r0 = com.yy.base.cache.g.b(UserStatusBean.class, new f());
        Intrinsics.checkNotNullExpressionValue(r0, "buildCache(\n        User…atusBean?>) {}\n        })");
        this.b = r0;
    }

    public static final /* synthetic */ List b(TeamUpPlayerService r0, List r1) {
        return r0.h(r1);
    }

    public static final /* synthetic */ List c(TeamUpPlayerService r0, List r1) {
        return r0.i(r1);
    }

    public static final /* synthetic */ TeamUpPlayerModuleData d(TeamUpPlayerService r0) {
        return r0.n();
    }

    public static final /* synthetic */ void e(TeamUpPlayerService r0) {
        r0.p();
    }

    public static final /* synthetic */ void f(TeamUpPlayerService r0) {
        r0.s();
    }

    private final List<TeamUpPlayerBean> h(List<GangUpPlayer> r9) {
        ArrayList r0 = new ArrayList();
        ArrayList r1 = new ArrayList();
        Iterator<T> r10 = r9.iterator();
    L4:
        if (r10.hasNext() == false) goto L6;
        GangUpPlayer r2 = (GangUpPlayer) r10.next();
        TeamUpPlayerBean r3 = new TeamUpPlayerBean();
        String r4 = r2.avatar;
        Intrinsics.checkNotNullExpressionValue(r4, "it.avatar");
        r3.setAvatar(r4);
        String r5 = r2.nickname;
        Intrinsics.checkNotNullExpressionValue(r5, "it.nickname");
        r3.setNickname(r5);
        Long r6 = r2.uid;
        Intrinsics.checkNotNullExpressionValue(r6, "it.uid");
        r3.setUid(r6.longValue());
        Long r7 = r2.sex;
        Intrinsics.checkNotNullExpressionValue(r7, "it.sex");
        r3.setSex(r7.longValue());
        r3.setAge(r2.age.intValue());
        String r8 = r2.gid;
        Intrinsics.checkNotNullExpressionValue(r8, "it.gid");
        r3.setGid(r8);
        String r11 = r2.rank_title;
        Intrinsics.checkNotNullExpressionValue(r11, "it.rank_title");
        r3.setRankTitle(r11);
        String r12 = r2.city;
        Intrinsics.checkNotNullExpressionValue(r12, "it.city");
        r3.setCity(r12);
        r0.add(r3);
        Long r13 = r2.uid;
        Intrinsics.checkNotNullExpressionValue(r13, "it.uid");
        r1.add(r13);
        goto L4
    L6:
        q(r1);
        return r0;
    }

    private final List<TeamUpPlayerBean> i(List<TeamUpPlayerBean> r5) {
        LinkedHashMap r0 = new LinkedHashMap();
        Iterator<T> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        Object r1 = r6.next();
        r0.put(Long.valueOf(((TeamUpPlayerBean) r1).getUid()), r1);
        goto L4
    L6:
        Iterator<Object> r7 = n().getDataList().iterator();
    L8:
        if (r7.hasNext() == false) goto L12;
        Object r2 = r7.next();
        if ((r2 instanceof TeamUpPlayerBean) == false) goto L8;
        r0.remove(Long.valueOf(((TeamUpPlayerBean) r2).getUid()));
        goto L8
    L12:
        Collection r8 = r0.values();
        Intrinsics.checkNotNullExpressionValue(r8, "map.values");
        return kotlin.collections.r.U0(r8);
    }

    private final List<FilterItemBean> l() {
        com.yy.base.event.kvo.list.a<Object> r0 = n().getDataList();
        if (r.f(r0) == false) goto L5;
        return null;
    L5:
        if ((r0.get(0) instanceof TeamUpFilter) == false) goto L10;
        Object r1 = r0.get(0);
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.teamup.list.bean.TeamUpFilter");
        return ((TeamUpFilter) r1).getMDataList();
    L10:
        return null;
    }

    private final TeamUpPlayerModuleData n() {
        return (TeamUpPlayerModuleData) this.a.getValue();
    }

    private final void p() {
        com.yy.base.event.kvo.list.a<Object> r0 = n().getDataList();
        if (r.f(r0) == false) goto L6;
        r0.add(0, n().getFilter());
        r0.add(1, new com.yy.hiyo.teamup.list.bean.a());
        return;
    L6:
        if ((r0.get(0) instanceof TeamUpFilter) == true) goto L10;
        r0.add(0, n().getFilter());
        return;
    }

    private final void q(List<Long> r4) {
        ArrayList<Long> r0 = new ArrayList();
        r0.addAll(r4);
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L8;
        g0 r2 = (g0) r1.U(g0.class);
        if (r2 == null) goto L9;
        r2.oy(r0, new d(this, r4));
        return;
    L9:
        return;
    }

    private final void s() {
        if (r.f(n().getDataList()) == false) goto L5;
        TeamUpPlayerModuleData r0 = n();
        TeamUpPlayerModuleData.Status r1 = TeamUpPlayerModuleData.Status.Error;
    L6:
        r0.setStatus(r1);
        return;
    L5:
        r0 = n();
        r1 = TeamUpPlayerModuleData.Status.ShowData;
        goto L6
    }

    @Override // com.yy.hiyo.teamup.list.base.d
    public void B() {
        com.yy.base.logger.m.l("TeamUpPlayerService", "requestRefresh start", new Object[0]);
        GetGangUpPlayersReq.Builder r0 = new GetGangUpPlayersReq.Builder();
        Page r1 = new Page.Builder().limit(20L).offset(0L).snap(0L).build();
        List<FilterItemBean> r2 = l();
        if (r2 == null) goto L20;
        Iterator<T> r3 = r2.iterator();
    L6:
        if (r3.hasNext() == false) goto L20;
        FilterItemBean r4 = (FilterItemBean) r3.next();
        FilterItemBean.Type r5 = r4.getType();
        int r6 = b.a[r5.ordinal()];
        String r7 = null;
        if (r6 != 1) goto L10;
        FilterContentBean r8 = r4.getSelectedItem();
        if (r8 == null) goto L19;
        r7 = r8.getFiled();
    L19:
        r0.sex = r7;
        goto L6
    L10:
        if (r6 != 2) goto L6;
        FilterContentBean r9 = r4.getSelectedItem();
        if (r9 == null) goto L15;
        r7 = r9.getFiled();
    L15:
        r0.gid = r7;
    L20:
        GetGangUpPlayersReq r10 = r0.page(r1).build();
        if (r.f(n().getDataList()) == false) goto L23;
        TeamUpPlayerModuleData r11 = n();
        TeamUpPlayerModuleData.Status r12 = TeamUpPlayerModuleData.Status.Loading;
    L24:
        r11.setStatus(r12);
        com.yy.hiyo.proto.r.o().H(r10, new e(this));
        return;
    L23:
        r11 = n();
        r12 = TeamUpPlayerModuleData.Status.Refresh;
        goto L24
    }

    @Override // com.yy.hiyo.teamup.list.base.d
    public void F1() {
        if (n().getLoadingMore() == false) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l("TeamUpPlayerService", "requestLoadMore start", new Object[0]);
        GetGangUpPlayersReq.Builder r0 = new GetGangUpPlayersReq.Builder();
        Page r1 = new Page.Builder().limit(Long.valueOf(n().getCurrLimit())).offset(Long.valueOf(n().getCurrOffset())).snap(Long.valueOf(n().getCurrSnap())).build();
        List<FilterItemBean> r2 = l();
        if (r2 == null) goto L23;
        Iterator<T> r3 = r2.iterator();
    L9:
        if (r3.hasNext() == false) goto L23;
        FilterItemBean r4 = (FilterItemBean) r3.next();
        FilterItemBean.Type r5 = r4.getType();
        int r6 = b.a[r5.ordinal()];
        String r7 = null;
        if (r6 != 1) goto L13;
        FilterContentBean r8 = r4.getSelectedItem();
        if (r8 == null) goto L22;
        r7 = r8.getFiled();
    L22:
        r0.sex = r7;
        goto L9
    L13:
        if (r6 != 2) goto L9;
        FilterContentBean r9 = r4.getSelectedItem();
        if (r9 == null) goto L18;
        r7 = r9.getFiled();
    L18:
        r0.gid = r7;
    L23:
        GetGangUpPlayersReq r10 = r0.page(r1).build();
        n().setLoadingMore(true);
        com.yy.hiyo.proto.r.o().H(r10, new c(this));
    }

    @Override // com.yy.hiyo.teamup.list.base.d
    @NotNull
    public UserStatusBean Id(long r3) {
        UserStatusBean r4 = this.b.m(com.yy.base.cache.h.a(new Object[]{Long.valueOf(r3)}));
        Intrinsics.checkNotNullExpressionValue(r4, "userStatusCache.get(JCacheKey.buildCacheKey(uid))");
        return r4;
    }

    @Override // com.yy.hiyo.teamup.list.base.d
    public void S0() {
        n().getFilter().refreshData();
    }

    @Override // com.yy.hiyo.teamup.list.base.d
    @NotNull
    public TeamUpPlayerModuleData a() {
        return n();
    }
}
