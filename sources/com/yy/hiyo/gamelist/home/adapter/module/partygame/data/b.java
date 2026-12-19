package com.yy.hiyo.gamelist.home.adapter.module.partygame.data;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.common.f;
import com.yy.appbase.common.j;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.callback.k;
import common.Page;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.GetChannels4GameHomePageReq;
import net.ihago.room.api.rrec.GetChannels4GameHomePageRes;
import net.ihago.room.api.rrec.GetRoomTabItems4RealTimeReq;
import net.ihago.room.api.rrec.GetRoomTabItems4RealTimeRes;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    @NotNull
    public static final a e = null;

    @NotNull
    private final String a;

    @NotNull
    private final t<Boolean> b;

    @NotNull
    private final t<Boolean> c;

    @NotNull
    private com.yy.hiyo.gamelist.home.adapter.module.partygame.data.a d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.adapter.module.partygame.data.b$b, reason: collision with other inner class name */
    public static final class C1902b extends k<GetRoomTabItems4RealTimeRes> {
        final /* synthetic */ f<com.yy.appbase.unifyconfig.config.data.f> g;

        C1902b(f<com.yy.appbase.unifyconfig.config.data.f> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetRoomTabItems4RealTimeRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            m.l("PartyGameListRepository", "fetchRealTimeStatus onError code = " + r5, new Object[0]);
            f<com.yy.appbase.unifyconfig.config.data.f> r0 = this.g;
            long r1 = (long) r5;
            if (r4 != null) goto L5;
            r4 = "";
        L5:
            r0.a(r1, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetRoomTabItems4RealTimeRes) r1, r2, r4);
        }

        public void x(@NotNull GetRoomTabItems4RealTimeRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            super.w(r4, r5, r7);
            m.l("PartyGameListRepository", "fetchRealTimeStatus onResponse code = " + r5 + " interval " + r4.interval, new Object[0]);
            if (q(r5) == false) goto L5;
            f<com.yy.appbase.unifyconfig.config.data.f> r6 = this.g;
            Long r8 = r4.interval;
            Intrinsics.checkNotNullExpressionValue(r8, "message.interval");
            long r0 = r8.longValue();
            Map<String, RoomTabItem> r9 = r4.items;
            Intrinsics.checkNotNullExpressionValue(r9, "message.items");
            r6.onSuccess(new com.yy.appbase.unifyconfig.config.data.f(r0, r9));
            return;
        L5:
            f<com.yy.appbase.unifyconfig.config.data.f> r10 = this.g;
            if (r7 != null) goto L8;
            r7 = "";
        L8:
            r10.a(r5, r7);
        }
    }

    public static final class c extends k<GetChannels4GameHomePageRes> {
        final /* synthetic */ f<com.yy.hiyo.gamelist.home.adapter.module.partygame.data.d> g;

        c(f<com.yy.hiyo.gamelist.home.adapter.module.partygame.data.d> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetChannels4GameHomePageRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            f<com.yy.hiyo.gamelist.home.adapter.module.partygame.data.d> r0 = this.g;
            long r1 = r5;
            if (r4 != null) goto L5;
            r4 = "";
        L5:
            r0.a(r1, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetChannels4GameHomePageRes) r1, r2, r4);
        }

        public void x(@NotNull GetChannels4GameHomePageRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            super.w(r4, r5, r7);
            if (q(r5) == false) goto L5;
            f<com.yy.hiyo.gamelist.home.adapter.module.partygame.data.d> r6 = this.g;
            List<RoomTabItem> r8 = r4.channels;
            Intrinsics.checkNotNullExpressionValue(r8, "message.channels");
            Page r0 = r4.page;
            Intrinsics.checkNotNullExpressionValue(r0, "message.page");
            Long r9 = r4.interval;
            Intrinsics.checkNotNullExpressionValue(r9, "message.interval");
            r6.onSuccess(new com.yy.hiyo.gamelist.home.adapter.module.partygame.data.d(r8, r0, r9.longValue()));
            return;
        L5:
            f<com.yy.hiyo.gamelist.home.adapter.module.partygame.data.d> r10 = this.g;
            if (r7 != null) goto L8;
            r7 = "";
        L8:
            r10.a(r5, r7);
        }
    }

    public static final class d implements f<com.yy.hiyo.gamelist.home.adapter.module.partygame.data.d> {
        final /* synthetic */ b a;
        final /* synthetic */ t<com.yy.appbase.common.m<com.yy.appbase.common.k<RoomTabItem>>> b;

        d(b r1, t<com.yy.appbase.common.m<com.yy.appbase.common.k<RoomTabItem>>> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
            m.d("PartyGameListRepository", "requestLoadMore fail (curpage:" + this.a.e() + ") code=" + r4 + ", msg=" + r6, new Object[0]);
            this.a.g().q(Boolean.FALSE);
            this.b.q(com.yy.appbase.common.m.a.a(r4, r6));
        }

        public void b(@Nullable com.yy.hiyo.gamelist.home.adapter.module.partygame.data.d r8) {
            m.l("PartyGameListRepository", "requestLoadMore onSuccess(curpage:" + this.a.e() + ')', new Object[0]);
            t<Boolean> r0 = this.a.g();
            Boolean r2 = Boolean.FALSE;
            r0.q(r2);
            if (r8 == null) goto L5;
            b.a(this.a, r8.c());
            this.a.f().q(Boolean.valueOf(this.a.e().e()));
            this.b.q(com.yy.appbase.common.m.a.b(new com.yy.appbase.unifyconfig.config.data.a(r8.a(), this.a.e().e(), r8.b())));
            return;
        L5:
            this.a.f().q(r2);
            this.b.q(com.yy.appbase.common.m.a.b(new com.yy.appbase.common.a(r.m(), false, 2, null)));
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(com.yy.hiyo.gamelist.home.adapter.module.partygame.data.d r1) {
            b(r1);
        }
    }

    public static final class e implements f<com.yy.hiyo.gamelist.home.adapter.module.partygame.data.d> {
        final /* synthetic */ b a;
        final /* synthetic */ t<com.yy.appbase.common.m<com.yy.appbase.common.k<RoomTabItem>>> b;

        e(b r1, t<com.yy.appbase.common.m<com.yy.appbase.common.k<RoomTabItem>>> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
            m.d("PartyGameListRepository", "requestRefresh fail code=" + r4 + ", msg=" + r6, new Object[0]);
            this.a.g().q(Boolean.FALSE);
            this.b.q(com.yy.appbase.common.m.a.a(r4, r6));
        }

        public void b(@Nullable com.yy.hiyo.gamelist.home.adapter.module.partygame.data.d r8) {
            m.l("PartyGameListRepository", "requestRefresh onSuccess(curpage:" + this.a.e() + ')', new Object[0]);
            t<Boolean> r0 = this.a.g();
            Boolean r2 = Boolean.FALSE;
            r0.q(r2);
            if (r8 == null) goto L5;
            b.a(this.a, r8.c());
            this.a.f().q(Boolean.valueOf(this.a.e().e()));
            this.b.q(com.yy.appbase.common.m.a.b(new com.yy.appbase.unifyconfig.config.data.c(r8.a(), this.a.e().e(), r8.b())));
            return;
        L5:
            this.a.f().q(r2);
            this.a.e().a();
            this.b.q(com.yy.appbase.common.m.a.b(new j(r.m(), false, 2, null)));
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(com.yy.hiyo.gamelist.home.adapter.module.partygame.data.d r1) {
            b(r1);
        }
    }

    static {
        e = new a(null);
    }

    public b(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        this.a = r2;
        t<Boolean> r3 = new t();
        this.b = r3;
        this.c = new t();
        this.d = new com.yy.hiyo.gamelist.home.adapter.module.partygame.data.a();
        r3.q(Boolean.FALSE);
    }

    public static final /* synthetic */ void a(b r0, Page r1) {
        r0.b(r1);
    }

    private final void b(Page r4) {
        com.yy.hiyo.gamelist.home.adapter.module.partygame.data.a r0 = this.d;
        Long r1 = r4.offset;
        Intrinsics.checkNotNullExpressionValue(r1, "page.offset");
        r0.f(r1.longValue());
        com.yy.hiyo.gamelist.home.adapter.module.partygame.data.a r2 = this.d;
        Long r3 = r4.snap;
        Intrinsics.checkNotNullExpressionValue(r3, "page.snap");
        r2.g(r3.longValue());
        com.yy.hiyo.gamelist.home.adapter.module.partygame.data.a r5 = this.d;
        Long r6 = r4.total;
        Intrinsics.checkNotNullExpressionValue(r6, "page.total");
        r5.h(r6.longValue());
    }

    private final void d(com.yy.hiyo.gamelist.home.adapter.module.partygame.data.a r4, f<com.yy.hiyo.gamelist.home.adapter.module.partygame.data.d> r5) {
        Page r6 = new Page.Builder().snap(Long.valueOf(r4.c())).limit(3L).offset(Long.valueOf(r4.b())).total(Long.valueOf(r4.d())).build();
        GetChannels4GameHomePageReq.Builder r7 = new GetChannels4GameHomePageReq.Builder().game_id(this.a).page(r6);
        com.yy.hiyo.proto.r.o().H(r7.build(), new c(r5));
    }

    private final LiveData<com.yy.appbase.common.m<com.yy.appbase.common.k<RoomTabItem>>> i() {
        t r0 = new t();
        this.b.q(Boolean.TRUE);
        m.l("PartyGameListRepository", "requestLoadMore begin", new Object[0]);
        d(this.d, new d(this, r0));
        return r0;
    }

    private final LiveData<com.yy.appbase.common.m<com.yy.appbase.common.k<RoomTabItem>>> j() {
        t r0 = new t();
        com.yy.hiyo.gamelist.home.adapter.module.partygame.data.a r1 = this.d;
        r1.g(0);
        r1.f(0);
        m.l("PartyGameListRepository", "requestRefresh begin", new Object[0]);
        d(r1, new e(this, r0));
        return r0;
    }

    public final void c(@NotNull String r2, @NotNull List<String> r3, @NotNull f<com.yy.appbase.unifyconfig.config.data.f> r4) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        Intrinsics.checkNotNullParameter(r3, "cids");
        Intrinsics.checkNotNullParameter(r4, "callback");
        GetRoomTabItems4RealTimeReq.Builder r5 = new GetRoomTabItems4RealTimeReq.Builder().game_id(r2).cids(r3);
        com.yy.hiyo.proto.r.o().H(r5.build(), new C1902b(r4));
    }

    @NotNull
    public final com.yy.hiyo.gamelist.home.adapter.module.partygame.data.a e() {
        return this.d;
    }

    @NotNull
    public final t<Boolean> f() {
        return this.c;
    }

    @NotNull
    public final t<Boolean> g() {
        return this.b;
    }

    @NotNull
    public final LiveData<com.yy.appbase.common.m<com.yy.appbase.common.k<RoomTabItem>>> h(boolean r4) {
        if (r4 == false) goto L7;
        m.l("PartyGameListRepository", "refresh requestRefresh() force firstPageData", new Object[0]);
        return j();
    L7:
        if (Intrinsics.c(this.c.f(), Boolean.TRUE) == false) goto L9;
        m.l("PartyGameListRepository", "refresh requestLoadMore() hasMore", new Object[0]);
        return i();
    L9:
        m.l("PartyGameListRepository", "refresh requestRefresh() hasMore", new Object[0]);
        return j();
    }
}
