package com.yy.hiyo.teamup.list;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.PopupWindow;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.utils.d1;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.module.recommend.base.bean.f1;
import com.yy.hiyo.channel.module.recommend.base.bean.u0;
import com.yy.hiyo.teamup.list.base.TeamUpListModuleData;
import com.yy.hiyo.teamup.list.bean.FilterContentBean;
import com.yy.hiyo.teamup.list.bean.FilterItemBean;
import com.yy.hiyo.teamup.list.bean.Game;
import com.yy.hiyo.teamup.list.bean.SeatUserBean;
import com.yy.hiyo.teamup.list.bean.TeamUpActivityBean;
import com.yy.hiyo.teamup.list.bean.TeamUpFollowBean;
import com.yy.hiyo.teamup.list.bean.TeamUpRecommendRoomBean;
import common.Page;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.collections.j0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.gangup.api.mission.GetEntryReq;
import net.ihago.gangup.api.mission.GetEntryRes;
import net.ihago.room.api.rrec.GetGangupTabReq;
import net.ihago.room.api.rrec.GetGangupTabRes;
import net.ihago.room.api.rrec.Tab;
import net.ihago.room.srv.teamupmatch.GetFollowRoomsReq;
import net.ihago.room.srv.teamupmatch.GetFollowRoomsRes;
import net.ihago.room.srv.teamupmatch.GetRecommendRoomReq;
import net.ihago.room.srv.teamupmatch.GetRecommendRoomRes;
import net.ihago.room.srv.teamupmatch.RecommendRoomInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class TeamUpListService implements com.yy.hiyo.teamup.list.base.b {

    @NotNull
    public static final a c = null;

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final kotlin.j b;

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
            r0[FilterItemBean.Type.GENDER.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L13:
            r0[FilterItemBean.Type.GAME.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L19:
            r0[FilterItemBean.Type.MATCH.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L15:
            r0[FilterItemBean.Type.NONE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L7:
            a = r0;
        }
    }

    @SourceDebugExtension
    public static final class c<T> implements Comparator {
        public c() {
        }

        @Override // java.util.Comparator
        public final int compare(T r1, T r2) {
            return kotlin.comparisons.a.d((Integer) ((Map.Entry) r1).getKey(), (Integer) ((Map.Entry) r2).getKey());
        }
    }

    public static final class d extends com.yy.hiyo.proto.callback.k<GetEntryRes> {
        final /* synthetic */ TeamUpListService g;

        d(TeamUpListService r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetEntryRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "reason");
            com.yy.base.logger.m.d("TeamUpListService", "fetchTeamUpCenterActivity onError code = " + r3, new Object[0]);
            this.g.a().setCompletedTaskRequest(true);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetEntryRes) r1, r2, r4);
        }

        public void x(@NotNull GetEntryRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            if (q(r3) == true) goto L5;
            com.yy.base.logger.m.d("TeamUpListService", "fetchTeamUpCenterActivity onResponse code = " + r3, new Object[0]);
        L14:
            this.g.a().setCompletedTaskRequest(true);
            return;
        L5:
            if (TextUtils.isEmpty(r2.icon) == true) goto L14;
            if (TextUtils.isEmpty(r2.jump_url) == true) goto L14;
            Boolean r4 = r2.show;
            Intrinsics.checkNotNullExpressionValue(r4, "res.show");
            if (r4.booleanValue() == false) goto L14;
            TeamUpListService r6 = this.g;
            Long r7 = r2.show_limit;
            Intrinsics.checkNotNullExpressionValue(r7, "res.show_limit");
            if (TeamUpListService.h(r6, r7.longValue()) == false) goto L14;
            TeamUpActivityBean r8 = new TeamUpActivityBean();
            String r9 = r2.icon;
            Intrinsics.checkNotNullExpressionValue(r9, "res.icon");
            r8.setIconUrl(r9);
            String r10 = r2.jump_url;
            Intrinsics.checkNotNullExpressionValue(r10, "res.jump_url");
            r8.setJumpUrl(r10);
            String r11 = r2.title;
            Intrinsics.checkNotNullExpressionValue(r11, "res.title");
            r8.setTitle(r11);
            String r12 = r2.btn_txt;
            Intrinsics.checkNotNullExpressionValue(r12, "res.btn_txt");
            r8.setBtnTex(r12);
            this.g.a().setNewUser(Intrinsics.c(r2.ext.get("is_new_user"), "1"));
            this.g.a().setCenterAc(r8);
        }
    }

    public static final class e extends com.yy.hiyo.proto.callback.k<GetFollowRoomsRes> {
        final /* synthetic */ TeamUpListService g;

        e(TeamUpListService r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetFollowRoomsRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "reason");
            com.yy.base.logger.m.l("TeamUpListService", "getFollowOnlineTotal onError code = " + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetFollowRoomsRes) r1, r2, r4);
        }

        public void x(@NotNull GetFollowRoomsRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            if (q(r4) == false) goto L5;
            TeamUpListService.f(this.g, r3);
            com.yy.base.logger.m.l("TeamUpListService", "getFollowOnlineTotal onSuccess res = " + r3, new Object[0]);
            return;
        L5:
            com.yy.base.logger.m.l("TeamUpListService", "getFollowOnlineTotal error code = " + r4, new Object[0]);
        }
    }

    public static final class f extends com.yy.hiyo.proto.callback.k<GetRecommendRoomRes> {
        final /* synthetic */ TeamUpListService g;

        f(TeamUpListService r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetRecommendRoomRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "reason");
            com.yy.base.logger.m.l("TeamUpListService", "getRecommendRoom onError code = " + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetRecommendRoomRes) r1, r2, r4);
        }

        public void x(@NotNull GetRecommendRoomRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            if (q(r4) == false) goto L5;
            TeamUpListService.c(this.g, r3);
            com.yy.base.logger.m.l("TeamUpListService", "getRecommendRoom onSuccess", new Object[0]);
            return;
        L5:
            com.yy.base.logger.m.l("TeamUpListService", "getRecommendRoom error code = " + r4, new Object[0]);
        }
    }

    @SourceDebugExtension
    public static final class g extends com.yy.hiyo.proto.callback.k<GetFollowRoomsRes> {
        final /* synthetic */ TeamUpListService g;
        final /* synthetic */ boolean h;

        g(TeamUpListService r1, boolean r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetFollowRoomsRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            com.yy.base.logger.m.l("TeamUpListService", "requestFollowOnlineRefresh onError code = " + r4, new Object[0]);
            TeamUpListService.d(this.g).setFollowLoadingMore(false);
            TeamUpListService.l(this.g);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetFollowRoomsRes) r1, r2, r4);
        }

        public void x(@NotNull GetFollowRoomsRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, "res");
            boolean r0 = false;
            TeamUpListService.d(this.g).setFollowLoadingMore(false);
            if (q(r6) == false) goto L19;
            com.yy.base.logger.m.l("TeamUpListService", "requestFollowOnlineRefresh onSuccess res = " + r5, new Object[0]);
            TeamUpListModuleData r7 = TeamUpListService.d(this.g);
            Long r9 = r5.page.offset;
            Intrinsics.checkNotNullExpressionValue(r9, "res.page.offset");
            r7.setFollowCurrOffset(r9.longValue());
            TeamUpListModuleData r10 = TeamUpListService.d(this.g);
            Long r11 = r5.page.snap;
            Intrinsics.checkNotNullExpressionValue(r11, "res.page.snap");
            r10.setFollowCurrSnap(r11.longValue());
            TeamUpListModuleData r12 = TeamUpListService.d(this.g);
            Long r13 = r5.page.limit;
            Intrinsics.checkNotNullExpressionValue(r13, "res.page.limit");
            r12.setFollowCurrLimit(r13.longValue());
            TeamUpListModuleData r14 = TeamUpListService.d(this.g);
            Long r15 = r5.page.offset;
            Intrinsics.checkNotNullExpressionValue(r15, "res.page.offset");
            long r16 = r15.longValue();
            Long r1 = r5.page.total;
            Intrinsics.checkNotNullExpressionValue(r1, "res.page.total");
            if (r16 >= r1.longValue()) goto L7;
            r0 = true;
        L7:
            r14.setFollowHasMore(r0);
            ArrayList r17 = new ArrayList();
            if (this.h == false) goto L10;
            r17.addAll(TeamUpListService.d(this.g).getFollowOnlineList());
        L10:
            List<GetFollowRoomsRes.Item> r18 = r5.items;
            Intrinsics.checkNotNullExpressionValue(r18, "res.items");
            Iterator<T> r19 = r18.iterator();
        L12:
            if (r19.hasNext() == false) goto L14;
            GetFollowRoomsRes.Item r20 = (GetFollowRoomsRes.Item) r19.next();
            com.yy.hiyo.teamup.list.bean.e r2 = new com.yy.hiyo.teamup.list.bean.e();
            String r3 = r20.avatar;
            Intrinsics.checkNotNullExpressionValue(r3, "it.avatar");
            r2.g(r3);
            String r4 = r20.cid;
            Intrinsics.checkNotNullExpressionValue(r4, "it.cid");
            r2.i(r4);
            String r21 = r20.gid;
            Intrinsics.checkNotNullExpressionValue(r21, "it.gid");
            r2.j(r21);
            Long r22 = r20.uid;
            Intrinsics.checkNotNullExpressionValue(r22, "it.uid");
            r2.n(r22.longValue());
            String r23 = r20.nickname;
            Intrinsics.checkNotNullExpressionValue(r23, "it.nickname");
            r2.k(r23);
            Long r24 = r20.online_num;
            Intrinsics.checkNotNullExpressionValue(r24, "it.online_num");
            r2.m(r24.longValue());
            Boolean r25 = r20.on_seat;
            Intrinsics.checkNotNullExpressionValue(r25, "it.on_seat");
            r2.l(r25.booleanValue());
            String r26 = r20.name;
            Intrinsics.checkNotNullExpressionValue(r26, "it.name");
            r2.h(r26);
            r17.add(r2);
            goto L12
        L14:
            TeamUpListService.d(this.g).getFollowOnlineList().clear();
            TeamUpListService.d(this.g).getFollowOnlineList().d(r17);
            if (r.f(TeamUpListService.d(this.g).getFollowOnlineList()) == false) goto L17;
            TeamUpListModuleData r27 = TeamUpListService.d(this.g);
            TeamUpListModuleData.Status r28 = TeamUpListModuleData.Status.NoData;
        L18:
            r27.setFollowStatus(r28);
            TeamUpListService.f(this.g, r5);
            return;
        L17:
            r27 = TeamUpListService.d(this.g);
            r28 = TeamUpListModuleData.Status.ShowData;
            goto L18
        L19:
            com.yy.base.logger.m.l("TeamUpListService", "requestFirstPage error code = " + r6, new Object[0]);
            TeamUpListService.l(this.g);
        }
    }

    public static final class h extends com.yy.hiyo.proto.callback.k<GetGangupTabRes> {
        final /* synthetic */ TeamUpListService g;
        final /* synthetic */ long h;

        h(TeamUpListService r1, long r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetGangupTabRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r5, int r6) {
            Intrinsics.checkNotNullParameter(r5, "reason");
            com.yy.base.logger.m.l("TeamUpListService", "requestRefresh onError code = " + r6, new Object[0]);
            TeamUpListService.i(this.g);
            com.yy.yylite.commonbase.hiido.i.I("teamup/getTeamUpTab", SystemClock.uptimeMillis() - this.h, String.valueOf(r6));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetGangupTabRes) r1, r2, r4);
        }

        public void x(@NotNull GetGangupTabRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, "res");
            if (q(r6) == false) goto L9;
            com.yy.base.logger.m.l("TeamUpListService", "requestRefresh onSuccess", new Object[0]);
            com.yy.hiyo.teamup.list.b r9 = com.yy.hiyo.teamup.list.b.a;
            Tab r7 = r5.tab;
            Intrinsics.checkNotNullExpressionValue(r7, "res.tab");
            f1 r10 = r9.d(r7);
            TeamUpListService.d(this.g).getTotalChannels().clear();
            TeamUpListService.d(this.g).setCurrOffset(r10.c());
            TeamUpListService.d(this.g).setCurrSnap(0);
            TeamUpListService.d(this.g).setHasMore(r10.b());
            TeamUpListService.d(this.g).getDataList().clear();
            TeamUpListService.d(this.g).setTabExtraDataMap(r10.d().d(false));
            List r11 = TeamUpListService.b(this.g, r10.a());
            TeamUpListService.e(this.g, r11);
            TeamUpListService.d(this.g).getDataList().d(r11);
            if (r.f(TeamUpListService.d(this.g).getDataList()) == false) goto L7;
            TeamUpListModuleData r12 = TeamUpListService.d(this.g);
            TeamUpListModuleData.Status r13 = TeamUpListModuleData.Status.NoData;
        L8:
            r12.setStatus(r13);
        L10:
            com.yy.yylite.commonbase.hiido.i.I("teamup/getTeamUpTab", SystemClock.uptimeMillis() - this.h, String.valueOf(r6));
            return;
        L7:
            r12 = TeamUpListService.d(this.g);
            r13 = TeamUpListModuleData.Status.ShowData;
            goto L8
        L9:
            com.yy.base.logger.m.l("TeamUpListService", "requestFirstPage error code = " + r6, new Object[0]);
            TeamUpListService.i(this.g);
            goto L10
        }
    }

    static {
        c = new a(null);
    }

    public TeamUpListService() {
        this.a = kotlin.k.b(TeamUpListService$moduleData$2.INSTANCE);
        this.b = kotlin.k.b(TeamUpListService$gameListModel$2.INSTANCE);
    }

    public static final /* synthetic */ List b(TeamUpListService r0, List r1) {
        return r0.n(r1);
    }

    public static final /* synthetic */ void c(TeamUpListService r0, GetRecommendRoomRes r1) {
        r0.p(r1);
    }

    public static final /* synthetic */ TeamUpListModuleData d(TeamUpListService r0) {
        return r0.t();
    }

    public static final /* synthetic */ void e(TeamUpListService r0, List r1) {
        r0.u(r1);
    }

    public static final /* synthetic */ void f(TeamUpListService r0, GetFollowRoomsRes r1) {
        r0.v(r1);
    }

    public static final /* synthetic */ boolean h(TeamUpListService r0, long r1) {
        return r0.x(r1);
    }

    public static final /* synthetic */ void i(TeamUpListService r0) {
        r0.y();
    }

    public static final /* synthetic */ void l(TeamUpListService r0) {
        r0.z();
    }

    private final List<Object> n(List<? extends com.yy.appbase.recommend.bean.c> r10) {
        LinkedHashMap r0 = new LinkedHashMap();
        Iterator<T> r11 = r10.iterator();
    L4:
        if (r11.hasNext() == false) goto L6;
        Object r1 = r11.next();
        r0.put(((com.yy.appbase.recommend.bean.c) r1).getId(), r1);
        goto L4
    L6:
        Iterator<T> r12 = t().getTotalChannels().iterator();
    L8:
        if (r12.hasNext() == false) goto L10;
        r0.remove(((com.yy.appbase.recommend.bean.c) r12.next()).getId());
        goto L8
    L10:
        Map<Integer, Object> r13 = t().getTabExtraDataMap();
        if (r13 != null) goto L13;
        r13 = j0.h();
    L13:
        int r2 = t().getDataList().size();
        LinkedList r3 = new LinkedList();
        ArrayList r4 = new ArrayList();
        Collection r5 = r0.values();
        Intrinsics.checkNotNullExpressionValue(r5, "channelMap.values");
        Iterator r6 = kotlin.collections.r.U0(r5).iterator();
        int r7 = 0;
    L15:
        if (r6.hasNext() == false) goto L20;
        Object r8 = r6.next();
        int r9 = r7 + 1;
        if (r7 >= 0) goto L19;
        kotlin.collections.r.v();
    L19:
        com.yy.appbase.recommend.bean.c r14 = (com.yy.appbase.recommend.bean.c) r8;
        r14.setColor(com.yy.appbase.recommend.data.a.a.d(r7 + r2));
        r3.add(r14);
        Intrinsics.checkNotNullExpressionValue(r14, "channel");
        r4.add(r14);
        r7 = r9;
        goto L15
    L20:
        t().getTotalChannels().addAll(r4);
        int r15 = r2;
    L21:
        boolean r16 = true;
        if (r15 > (r3.size() + r2)) goto L42;
        Object r17 = r13.get(Integer.valueOf(r15));
        if (r17 == null) goto L40;
        if ((r17 instanceof u0) == false) goto L28;
        boolean r18 = true;
    L29:
        if (r18 == false) goto L31;
        boolean r19 = true;
    L32:
        if (r19 == false) goto L34;
        boolean r20 = true;
    L35:
        if (r20 == true) goto L38;
        r16 = r17 instanceof com.yy.hiyo.teamup.list.bean.b;
    L38:
        if (r16 == false) goto L40;
        r3.add(r15 - r2, r17);
        goto L40
    L34:
        r20 = r17 instanceof com.yy.hiyo.teamup.list.bean.f;
        goto L35
    L31:
        r19 = r17 instanceof com.yy.appbase.recommend.bean.a;
        goto L32
    L28:
        r18 = r17 instanceof com.yy.hiyo.channel.module.recommend.base.bean.l;
    L40:
        r15 = r15 + 1;
        goto L21
    L42:
        if (t().getHasMore() == true) goto L74;
        int r21 = r2 + r3.size();
        LinkedHashMap r22 = new LinkedHashMap();
        Iterator<Map.Entry<Integer, Object>> r110 = r13.entrySet().iterator();
    L45:
        if (r110.hasNext() == false) goto L52;
        Map.Entry<Integer, Object> r23 = r110.next();
        if (r23.getKey().intValue() < r21) goto L49;
        boolean r24 = true;
    L50:
        if (r24 == false) goto L45;
        r22.put(r23.getKey(), r23.getValue());
        goto L45
    L49:
        r24 = false;
        goto L50
    L52:
        List r111 = kotlin.collections.r.J0(r22.entrySet(), new c());
        ArrayList r25 = new ArrayList(kotlin.collections.r.w(r111, 10));
        Iterator r112 = r111.iterator();
    L54:
        if (r112.hasNext() == false) goto L56;
        r25.add(((Map.Entry) r112.next()).getValue());
        goto L54
    L56:
        Iterator r113 = r25.iterator();
    L58:
        if (r113.hasNext() == false) goto L74;
        Object r26 = r113.next();
        if ((r26 instanceof u0) == false) goto L62;
        boolean r27 = true;
    L63:
        if (r27 == false) goto L65;
        boolean r28 = true;
    L66:
        if (r28 == false) goto L68;
        boolean r29 = true;
    L69:
        if (r29 == false) goto L71;
        boolean r30 = true;
    L72:
        if (r30 == false) goto L58;
        r3.add(r26);
        goto L58
    L71:
        r30 = r26 instanceof com.yy.hiyo.teamup.list.bean.b;
        goto L72
    L68:
        r29 = r26 instanceof com.yy.hiyo.teamup.list.bean.f;
        goto L69
    L65:
        r28 = r26 instanceof com.yy.appbase.recommend.bean.a;
        goto L66
    L62:
        r27 = r26 instanceof com.yy.hiyo.channel.module.recommend.base.bean.l;
    L74:
        return r3;
    }

    private final void p(GetRecommendRoomRes r11) {
        TeamUpRecommendRoomBean r0 = new TeamUpRecommendRoomBean();
        if (TextUtils.isEmpty(r11.room.cid) == false) goto L5;
        return;
    L5:
        String r1 = r11.room.cid;
        Intrinsics.checkNotNullExpressionValue(r1, "res.room.cid");
        r0.setCid(r1);
        String r2 = r11.room.gid;
        Intrinsics.checkNotNullExpressionValue(r2, "res.room.gid");
        r0.setGid(r2);
        r0.setOwnerRank(String.valueOf(r11.room.owner_rank));
        r0.setUserRank(String.valueOf(r11.user_rank));
        if (r11.room.convent_info.info.size() <= 0) goto L8;
        String r3 = "1";
    L9:
        r0.setMatchStatus(r3);
        List<RecommendRoomInfo.SeatInfo> r4 = r11.room.seats;
        Intrinsics.checkNotNullExpressionValue(r4, "res.room.seats");
        Iterator<T> r5 = r4.iterator();
    L10:
        int r6 = 0;
        if (r5.hasNext() == false) goto L18;
        RecommendRoomInfo.SeatInfo r7 = (RecommendRoomInfo.SeatInfo) r5.next();
        SeatUserBean r8 = new SeatUserBean();
        String r9 = r7.avatar;
        Intrinsics.checkNotNullExpressionValue(r9, "it.avatar");
        r8.setAvatarUrl(r9);
        Integer r10 = r7.sex;
        Intrinsics.checkNotNullExpressionValue(r10, "it.sex");
        r8.setSex(r10.intValue());
        Long r12 = r7.uid;
        Intrinsics.checkNotNullExpressionValue(r12, "it.uid");
        r8.setUid(r12.longValue());
        Long r13 = r11.room.owner;
        Intrinsics.checkNotNullExpressionValue(r13, "res.room.owner");
        if (r13.longValue() <= 0) goto L17;
        if (Intrinsics.c(r11.room.owner, r7.uid) == false) goto L17;
        r0.getList().add(0, r8);
    L17:
        r0.getList().add(r8);
        goto L10
    L18:
        int r14 = 5 - r0.getList().size();
        if (r14 <= 0) goto L22;
    L20:
        if (r6 >= r14) goto L22;
        SeatUserBean r15 = new SeatUserBean();
        r15.setUid(0);
        r0.getList().add(r15);
        r6 = r6 + 1;
    L22:
        a().setRecommendRoomData(r0);
        return;
    L8:
        r3 = "3";
        goto L9
    }

    private final GetEntryReq q(int r2) {
        GetEntryReq r3 = new GetEntryReq.Builder().entry_type(Integer.valueOf(r2)).build();
        Intrinsics.checkNotNullExpressionValue(r3, "Builder()\n            .e…ion)\n            .build()");
        return r3;
    }

    private final List<FilterItemBean> s() {
        if (r.f(t().getFilter().getMDataList()) == false) goto L5;
        return null;
    L5:
        return t().getFilter().getMDataList();
    }

    private final TeamUpListModuleData t() {
        return (TeamUpListModuleData) this.a.getValue();
    }

    private final void u(List<Object> r7) {
        Iterator<Object> r0 = r7.iterator();
        int r1 = 0;
        int r2 = 0;
    L4:
        if (r0.hasNext() == false) goto L9;
        if ((r0.next() instanceof u0) == true) goto L10;
        r2 = r2 + 1;
    L10:
        if (r2 != (-1)) goto L12;
        Iterator<Object> r3 = r7.iterator();
        int r4 = 0;
    L18:
        if (r3.hasNext() == false) goto L29;
        Object r5 = r3.next();
        if ((r5 instanceof com.yy.appbase.recommend.bean.g) == false) goto L22;
    L25:
        boolean r6 = true;
    L26:
        if (r6 == true) goto L30;
        r4 = r4 + 1;
    L30:
        if (r4 != (-1)) goto L31;
    L15:
        r7.add(r1, t().getFilter());
        return;
    L31:
        r7.add(r4, t().getFilter());
        return;
    L22:
        if ((r5 instanceof com.yy.hiyo.channel.module.recommend.base.bean.l) == true) goto L25;
        r6 = false;
        goto L26
    L29:
        r4 = -1;
        goto L30
    L12:
        if ((r2 - 1) < 0) goto L15;
        r1 = r2;
        goto L15
    L9:
        r2 = -1;
        goto L10
    }

    private final void v(GetFollowRoomsRes r4) {
        if (r4.items.size() <= 0) goto L5;
        TeamUpFollowBean r0 = new TeamUpFollowBean();
        String r1 = r4.items.get(0).avatar;
        Intrinsics.checkNotNullExpressionValue(r1, "res.items[0].avatar");
        r0.setAvatar(r1);
        Long r5 = r4.page.total;
        Intrinsics.checkNotNullExpressionValue(r5, "res.page.total");
        r0.setTotal(r5.longValue());
        t().setFollowTotal(r0);
        return;
    L5:
        TeamUpFollowBean r6 = new TeamUpFollowBean();
        r6.setAvatar("");
        r6.setTotal(0);
        t().setFollowTotal(r6);
    }

    private final boolean x(long r10) {
        if (r10 >= 0) goto L6;
        return true;
    L6:
        if (r10 != 0) goto L13;
        int r11 = d1.l("key_team_up_list_dialog_once" + com.yy.appbase.account.b.n(), 0);
        if (r11 != 0) goto L11;
        d1.w("key_team_up_list_dialog_once" + com.yy.appbase.account.b.n(), r11 + 1);
        return true;
    L11:
        return false;
    L13:
        if (Intrinsics.c(com.yy.base.utils.m.n(), d1.o("key_team_up_list_day" + com.yy.appbase.account.b.n())) == true) goto L15;
        d1.w("key_team_up_list_dialog_times" + com.yy.appbase.account.b.n(), 0);
        d1.y("key_team_up_list_day" + com.yy.appbase.account.b.n(), com.yy.base.utils.m.n());
    L15:
        long r0 = d1.n("key_team_up_list_dialog_times" + com.yy.appbase.account.b.n(), 0);
        if (r0 >= r10) goto L19;
        d1.x("key_team_up_list_dialog_times" + com.yy.appbase.account.b.n(), r0 + 1);
        return true;
    L19:
        return false;
    }

    private final void y() {
        if (r.f(t().getDataList()) == false) goto L5;
        TeamUpListModuleData r0 = t();
        TeamUpListModuleData.Status r1 = TeamUpListModuleData.Status.Error;
    L6:
        r0.setStatus(r1);
        return;
    L5:
        r0 = t();
        r1 = TeamUpListModuleData.Status.ShowData;
        goto L6
    }

    private final void z() {
        if (r.f(t().getFollowOnlineList()) == false) goto L5;
        TeamUpListModuleData r0 = t();
        TeamUpListModuleData.Status r1 = TeamUpListModuleData.Status.Error;
    L6:
        r0.setFollowStatus(r1);
        return;
    L5:
        r0 = t();
        r1 = TeamUpListModuleData.Status.ShowData;
        goto L6
    }

    @Override // com.yy.hiyo.teamup.list.base.b
    public void B() {
        com.yy.base.logger.m.l("TeamUpListService", "requestRefresh start", new Object[0]);
        GetGangupTabReq.Builder r0 = new GetGangupTabReq.Builder();
        List<FilterItemBean> r1 = s();
        if (r1 == null) goto L25;
        Iterator<T> r2 = r1.iterator();
    L6:
        if (r2.hasNext() == false) goto L25;
        FilterItemBean r3 = (FilterItemBean) r2.next();
        FilterItemBean.Type r4 = r3.getType();
        int r5 = b.a[r4.ordinal()];
        if (r5 != 1) goto L10;
        FilterContentBean r6 = r3.getSelectedItem();
        if (r6 == null) goto L23;
        String r7 = r6.getFiled();
    L24:
        r0.sex = r7;
        goto L6
    L23:
        r7 = null;
        goto L24
    L10:
        if (r5 != 2) goto L12;
        List<FilterContentBean> r8 = r3.getSelectedItems();
        ArrayList r9 = new ArrayList(kotlin.collections.r.w(r8, 10));
        Iterator<T> r10 = r8.iterator();
    L17:
        if (r10.hasNext() == false) goto L19;
        r9.add(((FilterContentBean) r10.next()).getFiled());
        goto L17
    L19:
        r0.gids = r9;
        goto L6
    L12:
        if (r5 != 3) goto L6;
        r0.convene_filters = r3.getSelectedMap();
    L25:
        GetGangupTabReq r11 = r0.build();
        if (r.f(t().getDataList()) == false) goto L28;
        TeamUpListModuleData r12 = t();
        TeamUpListModuleData.Status r13 = TeamUpListModuleData.Status.Loading;
    L29:
        r12.setStatus(r13);
        long r14 = SystemClock.uptimeMillis();
        com.yy.hiyo.proto.r.o().H(r11, new h(this, r14));
        return;
    L28:
        r12 = t();
        r13 = TeamUpListModuleData.Status.Refresh;
        goto L29
    }

    @Override // com.yy.hiyo.teamup.list.base.b
    public boolean Dd(int r4) {
        if (r4 >= 0) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == true) goto L10;
    L16:
        return false;
    L10:
        if ((t().getDataList().get(r4) instanceof com.yy.hiyo.teamup.list.bean.f) == false) goto L16;
        if (t().getDataList().remove(r4) != null) goto L17;
        return false;
    L17:
        return true;
    L5:
        if (r4 >= t().getDataList().size()) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.hiyo.teamup.list.base.b
    public void Ka(boolean r5) {
        com.yy.base.logger.m.l("TeamUpListService", "requestFollowOnlineRefresh start. more:" + r5, new Object[0]);
        if (r5 == false) goto L8;
        if (t().getFollowLoadingMore() == false) goto L8;
        return;
    L8:
        if (r5 == true) goto L10;
        Page.Builder r2 = new Page.Builder();
        long r1 = 0;
        Page.Builder r0 = r2.limit(20L).offset(0L);
    L11:
        GetFollowRoomsReq r3 = new GetFollowRoomsReq.Builder().page(r0.snap(Long.valueOf(r1)).build()).build();
        if (r.f(t().getFollowOnlineList()) == false) goto L14;
        TeamUpListModuleData r4 = t();
        TeamUpListModuleData.Status r6 = TeamUpListModuleData.Status.Loading;
    L15:
        r4.setFollowStatus(r6);
        if (r5 == false) goto L18;
        t().setFollowLoadingMore(true);
    L18:
        com.yy.hiyo.proto.r.o().H(r3, new g(this, r5));
        return;
    L14:
        r4 = t();
        r6 = TeamUpListModuleData.Status.Refresh;
        goto L15
    L10:
        r2 = new Page.Builder();
        r0 = r2.limit(20L).offset(Long.valueOf(t().getFollowCurrOffset()));
        r1 = t().getFollowCurrSnap();
        goto L11
    }

    @Override // com.yy.hiyo.teamup.list.base.b
    public void Ko() {
        com.yy.base.logger.m.l("TeamUpListService", "getFollowOnlineTotal", new Object[0]);
        Page r0 = new Page.Builder().limit(1L).offset(0L).snap(0L).build();
        GetFollowRoomsReq r1 = new GetFollowRoomsReq.Builder().page(r0).build();
        com.yy.hiyo.proto.r.o().H(r1, new e(this));
    }

    @Override // com.yy.hiyo.teamup.list.base.b
    public void Pa(@Nullable Game r2) {
        t().getFilter().refreshData(r2);
    }

    @Override // com.yy.hiyo.teamup.list.base.b
    public void S0() {
        t().getFilter().refreshData();
    }

    @Override // com.yy.hiyo.teamup.list.base.b
    public void T1(@NotNull View r5, @Nullable com.yy.hiyo.teamup.list.d r6, @Nullable PopupWindow.OnDismissListener r7) {
        Intrinsics.checkNotNullParameter(r5, "view");
        Context r1 = r5.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "view.context");
        com.yy.hiyo.teamup.list.view.p r0 = new com.yy.hiyo.teamup.list.view.p(r1, -1, -2);
        if (r7 == null) goto L5;
        r0.e(r7);
    L5:
        r0.d(r6);
        r0.showAsDropDown(r5);
    }

    @Override // com.yy.hiyo.teamup.list.base.b
    @NotNull
    public TeamUpListModuleData a() {
        return t();
    }

    @Override // com.yy.hiyo.teamup.list.base.b
    public void en() {
        com.yy.base.logger.m.l("TeamUpListService", "fetchTeamUpCenterActivity", new Object[0]);
        GetEntryReq r0 = q(2);
        com.yy.hiyo.proto.r.o().H(r0, new d(this));
    }

    @Override // com.yy.hiyo.teamup.list.base.b
    public void jv(@Nullable String r4) {
        com.yy.base.logger.m.l("TeamUpListService", "getRecommendRoom", new Object[0]);
        GetRecommendRoomReq.Builder r0 = new GetRecommendRoomReq.Builder();
        if (r4 == null) goto L5;
        String r5 = CommonExtensionsKt.h(r4);
    L6:
        r0.gid = r5;
        GetRecommendRoomReq r6 = r0.build();
        com.yy.hiyo.proto.r.o().H(r6, new f(this));
        return;
    L5:
        r5 = null;
        goto L6
    }
}
