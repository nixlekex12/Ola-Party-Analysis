package com.yy.hiyo.ktvtool.space;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.squareup.wire.AndroidMessage;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.hiyo.ktvtool.base.bean.KTV3dPopularData;
import com.yy.hiyo.ktvtool.base.bean.PopularProgress;
import com.yy.hiyo.ktvtool.base.bean.RoomRank;
import com.yy.hiyo.ktvtool.base.bean.SingingSong;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.space.ktv.popularity.GetRoomPopRankSimpleInfoReq;
import net.ihago.space.ktv.popularity.GetUserPopInfoAndConfigReq;
import net.ihago.space.ktv.popularity.GetUserPopInfoAndConfigRes;
import net.ihago.space.ktv.popularity.NotifyURI;
import net.ihago.space.ktv.popularity.PolLevelConfig;
import net.ihago.space.ktv.popularity.PopAddMsg;
import net.ihago.space.ktv.popularity.RoomRankHeadChangeMsg;
import net.ihago.space.ktv.popularity.SpaceRoomNotify;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class KTV3dPopularService implements com.yy.hiyo.ktvtool.base.service.a {

    @NotNull
    public static final a f = null;

    @NotNull
    private final KTV3dService a;

    @NotNull
    private final KTV3dPopularData b;

    @NotNull
    private final j c;

    @NotNull
    private final com.yy.base.event.kvo.helper.a d;

    @NotNull
    private final c e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b<T> implements Comparator {
        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r1, T r2) {
            return kotlin.comparisons.a.d(((PolLevelConfig) r1).end, ((PolLevelConfig) r2).end);
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.hiyo.proto.callback.f<SpaceRoomNotify> {
        final /* synthetic */ KTV3dPopularService a;

        c(KTV3dPopularService r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull SpaceRoomNotify r9) {
            Intrinsics.checkNotNullParameter(r9, "notify");
            List<Integer> r0 = r9.uris;
            Intrinsics.checkNotNullExpressionValue(r0, "notify.uris");
            KTV3dPopularService r1 = this.a;
            Iterator<T> r2 = r0.iterator();
        L4:
            if (r2.hasNext() == false) goto L32;
            Integer r3 = (Integer) r2.next();
            int r4 = NotifyURI.NOTIFY_POP_CHANGE.getValue();
            if (r3 == null) goto L24;
            if (r3.intValue() != r4) goto L24;
            PopAddMsg r5 = r9.pop_add_msg;
            if (r5 == null) goto L4;
            Intrinsics.checkNotNullExpressionValue(r5, "pop_add_msg");
            m.l("KTV3dPopularService", "onNotify NOTIFY_POP_CHANGE: " + r5.add_pop, new Object[0]);
            Long r6 = r5.uid;
            long r7 = KTV3dPopularService.d(r1).getPopularProgress().getCurSinger();
            if (r6 == null) goto L4;
            if (r6.longValue() != r7) goto L4;
            KTV3dPopularService.d(r1).getPopularProgress().setNotifyAnim(true);
            PopularProgress r8 = KTV3dPopularService.d(r1).getPopularProgress();
            Integer r10 = r5.new_level;
            Intrinsics.checkNotNullExpressionValue(r10, "it.new_level");
            r8.setCurLevel(r10.intValue());
            PopularProgress r11 = KTV3dPopularService.d(r1).getPopularProgress();
            Long r12 = r5.cur_level_start;
            Intrinsics.checkNotNullExpressionValue(r12, "it.cur_level_start");
            r11.setLower(r12.longValue());
            Boolean r13 = r5.is_highest_level;
            Intrinsics.checkNotNullExpressionValue(r13, "it.is_highest_level");
            if (r13.booleanValue() == false) goto L20;
            PopularProgress r14 = KTV3dPopularService.d(r1).getPopularProgress();
            Long r15 = r5.cur_level_start;
            Intrinsics.checkNotNullExpressionValue(r15, "it.cur_level_start");
            long r16 = r15.longValue();
        L21:
            r14.setUpper(r16);
            PopularProgress r17 = KTV3dPopularService.d(r1).getPopularProgress();
            Long r18 = r5.new_pop;
            Intrinsics.checkNotNullExpressionValue(r18, "it.new_pop");
            r17.setCurScore(r18.longValue());
            Boolean r19 = r5.is_level_up;
            Intrinsics.checkNotNullExpressionValue(r19, "it.is_level_up");
            if (r19.booleanValue() == false) goto L4;
            KTV3dPopularService.d(r1).getPopularProgress().notifyUpgrade();
            goto L4
        L20:
            r14 = KTV3dPopularService.d(r1).getPopularProgress();
            r16 = r5.cur_level_end.longValue() + 1;
        L24:
            int r20 = NotifyURI.NOTIFY_ROOM_RANK_HEAD_CHANGE.getValue();
            if (r3 == null) goto L4;
            if (r3.intValue() != r20) goto L4;
            RoomRankHeadChangeMsg r21 = r9.room_rank_head_change_notify;
            if (r21 == null) goto L4;
            Intrinsics.checkNotNullExpressionValue(r21, "room_rank_head_change_notify");
            m.l("KTV3dPopularService", "onNotify NOTIFY_ROOM_RANK_HEAD_CHANGE: " + r21.user_images, new Object[0]);
            ArrayList r22 = new ArrayList();
            List<String> r23 = r21.user_images;
            Intrinsics.checkNotNullExpressionValue(r23, "it.user_images");
            r22.addAll(r23);
            KTV3dPopularService.d(r1).getRoomRank().setAvatars(r22);
            goto L4
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.space.ktv.popularity";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((SpaceRoomNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public static final class d extends k<GetUserPopInfoAndConfigRes> {
        final /* synthetic */ KTV3dPopularService g;
        final /* synthetic */ long h;

        d(KTV3dPopularService r1, long r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetUserPopInfoAndConfigRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            KTV3dPopularService.e(this.g, r5, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetUserPopInfoAndConfigRes) r1, r2, r4);
        }

        public void x(@NotNull GetUserPopInfoAndConfigRes r7, long r8, @Nullable String r10) {
            Intrinsics.checkNotNullParameter(r7, "res");
            super.w(r7, r8, r10);
            if (r.u(r8) == false) goto L12;
            KTV3dPopularService r0 = this.g;
            Long r1 = r7.current_pop;
            Intrinsics.checkNotNullExpressionValue(r1, "res.current_pop");
            long r3 = r1.longValue();
            List<PolLevelConfig> r2 = r7.level_score_configs;
            Intrinsics.checkNotNullExpressionValue(r2, "res.level_score_configs");
            PolLevelConfig r4 = KTV3dPopularService.c(r0, r3, r2);
            if (r4 == null) goto L11;
            m.l("KTV3dPopularService", "query lv success, uid: " + this.h + ", level: " + r4.level + ", begin: " + r4.begin + ", end: " + r4.end + ", cur: " + r7.current_pop, new Object[0]);
            PopularProgress r9 = KTV3dPopularService.d(this.g).getPopularProgress();
            Integer r11 = r4.level;
            Intrinsics.checkNotNullExpressionValue(r11, "target.level");
            r9.setCurLevel(r11.intValue());
            PopularProgress r12 = KTV3dPopularService.d(this.g).getPopularProgress();
            Long r13 = r4.begin;
            Intrinsics.checkNotNullExpressionValue(r13, "target.begin");
            r12.setLower(r13.longValue());
            Boolean r14 = r4.is_highest_level;
            Intrinsics.checkNotNullExpressionValue(r14, "target.is_highest_level");
            if (r14.booleanValue() == false) goto L9;
            PopularProgress r15 = KTV3dPopularService.d(this.g).getPopularProgress();
            Long r16 = r4.begin;
            Intrinsics.checkNotNullExpressionValue(r16, "target.begin");
            long r17 = r16.longValue();
        L10:
            r15.setUpper(r17);
            PopularProgress r18 = KTV3dPopularService.d(this.g).getPopularProgress();
            Long r19 = r7.current_pop;
            Intrinsics.checkNotNullExpressionValue(r19, "res.current_pop");
            r18.setCurScore(r19.longValue());
            PopularProgress r20 = KTV3dPopularService.d(this.g).getPopularProgress();
            String r21 = r7.pop_link;
            Intrinsics.checkNotNullExpressionValue(r21, "res.pop_link");
            r20.setJumpH5(r21);
            return;
        L9:
            r15 = KTV3dPopularService.d(this.g).getPopularProgress();
            r17 = r4.end.longValue() + 1;
            goto L10
        L11:
            m.l("KTV3dPopularService", "query lv fail, not found config, score: " + r7.current_pop, new Object[0]);
        L12:
            KTV3dPopularService.e(this.g, r8, r10);
        }
    }

    static {
        f = new a(null);
    }

    public KTV3dPopularService(@NotNull KTV3dService r3) {
        Intrinsics.checkNotNullParameter(r3, "ktV3dService");
        this.a = r3;
        this.b = new KTV3dPopularData();
        this.c = kotlin.k.b(KTV3dPopularService$rpcService$2.INSTANCE);
        com.yy.base.event.kvo.helper.a r0 = new com.yy.base.event.kvo.helper.a(this);
        this.d = r0;
        c r1 = new c(this);
        this.e = r1;
        r0.d(r3.getData().getCurSinging());
        r.o().B(r1);
    }

    public static final /* synthetic */ PolLevelConfig c(KTV3dPopularService r0, long r1, List r3) {
        return r0.f(r1, r3);
    }

    public static final /* synthetic */ KTV3dPopularData d(KTV3dPopularService r0) {
        return r0.b;
    }

    public static final /* synthetic */ void e(KTV3dPopularService r0, long r1, String r3) {
        r0.i(r1, r3);
    }

    private final PolLevelConfig f(long r7, List<PolLevelConfig> r9) {
        ArrayList r0 = new ArrayList();
        r0.addAll(r9);
        if (r0.size() <= 1) goto L5;
        kotlin.collections.r.z(r0, new b());
    L5:
        PolLevelConfig r10 = (PolLevelConfig) kotlin.collections.r.v0(r0);
        if (r10 == null) goto L10;
        Long r2 = r10.end;
        Intrinsics.checkNotNullExpressionValue(r2, "last.end");
        if (r7 < r2.longValue()) goto L10;
        return r10;
    L10:
        Iterator r11 = r0.iterator();
    L12:
        if (r11.hasNext() == false) goto L21;
        Object r1 = r11.next();
        PolLevelConfig r3 = (PolLevelConfig) r1;
        Long r4 = r3.begin;
        Intrinsics.checkNotNullExpressionValue(r4, "it.begin");
        if (r7 < r4.longValue()) goto L18;
        Long r5 = r3.end;
        Intrinsics.checkNotNullExpressionValue(r5, "it.end");
        if (r7 > r5.longValue()) goto L18;
        boolean r6 = true;
    L19:
        if (r6 == false) goto L12;
    L23:
        return (PolLevelConfig) r1;
    L18:
        r6 = false;
        goto L19
    L21:
        r1 = null;
        goto L23
    }

    private final net.ihago.space.ktv.popularity.a g() {
        return (net.ihago.space.ktv.popularity.a) this.c.getValue();
    }

    private final void i(long r3, String r5) {
        m.l("KTV3dPopularService", "query lv fail, code: " + r3 + ", reason: " + r5, new Object[0]);
    }

    @Override // com.yy.hiyo.ktvtool.base.service.a
    public void a(@NotNull final com.yy.appbase.callback.b<String> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        GetUserPopInfoAndConfigReq r0 = new GetUserPopInfoAndConfigReq.Builder().uid(Long.valueOf(com.yy.appbase.account.b.n())).build();
        net.ihago.space.ktv.popularity.a r1 = g();
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        r1.b(r0).d(this.a.k().getChannel().e()).a().a(new KTV3dPopularService$getMyRankUrl$1(r4)).a(new KTV3dPopularService$getMyRankUrl$2(r4));
    }

    @Override // com.yy.hiyo.ktvtool.base.service.a
    public void b(@NotNull final com.yy.appbase.callback.b<RoomRank> r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        final RoomRank r0 = this.b.getRoomRank();
        if (r0.isValid() == false) goto L5;
        r5.O1(r0, new Object[0]);
        return;
    L5:
        GetRoomPopRankSimpleInfoReq r1 = new GetRoomPopRankSimpleInfoReq.Builder().build();
        net.ihago.space.ktv.popularity.a r2 = g();
        Intrinsics.checkNotNullExpressionValue(r1, HiAnalyticsConstant.Direction.REQUEST);
        r2.a(r1).d(this.a.k().getChannel().e()).a().a(new KTV3dPopularService$getRoomRank$1(r0, r5)).a(new KTV3dPopularService$getRoomRank$2(r5));
    }

    @Override // com.yy.hiyo.ktvtool.base.service.a
    @NotNull
    public KTV3dPopularData getData() {
        return this.b;
    }

    public final void h() {
        this.d.a();
        r.o().S(this.e);
    }

    @KvoMethodAnnotation(name = "kvo_cur_singer", sourceClass = SingingSong.class)
    public final void onSingerChange(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "kvoEvent");
        Object r7 = r6.n(0L);
        Intrinsics.checkNotNullExpressionValue(r7, "kvoEvent.caseNewValue(0L)");
        long r2 = ((Number) r7).longValue();
        this.b.getPopularProgress().setCurSinger(r2);
        this.b.getPopularProgress().reset();
        if (r2 <= 0) goto L6;
        GetUserPopInfoAndConfigReq r8 = new GetUserPopInfoAndConfigReq.Builder().uid(Long.valueOf(r2)).build();
        r.o().N(this.a.k().getChannel().e(), r8, new d(this, r2));
        return;
    }
}
