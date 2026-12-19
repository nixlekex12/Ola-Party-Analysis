package com.yy.hiyo.channel.module.recommend.friendbroadcast.data;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.common.f;
import com.yy.appbase.common.j;
import com.yy.appbase.common.m;
import com.yy.hiyo.proto.callback.k;
import common.Page;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.friendbcst.GetNewPublishCountReq;
import net.ihago.channel.srv.friendbcst.GetNewPublishCountRes;
import net.ihago.channel.srv.friendbcst.GetPublishedListReq;
import net.ihago.channel.srv.friendbcst.GetPublishedListRes;
import net.ihago.channel.srv.friendbcst.PublishedItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final C1436a f = null;

    @NotNull
    private final t<Boolean> a;

    @NotNull
    private final List<PublishedItem> b;

    @NotNull
    private final t<Boolean> c;

    @NotNull
    private final t<Integer> d;

    @NotNull
    private com.yy.hiyo.channel.module.recommend.friendbroadcast.data.b e;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.friendbroadcast.data.a$a, reason: collision with other inner class name */
    public static final class C1436a {
        private C1436a() {
        }

        public /* synthetic */ C1436a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends k<GetPublishedListRes> {
        final /* synthetic */ f<com.yy.hiyo.channel.module.recommend.friendbroadcast.data.c> g;

        b(f<com.yy.hiyo.channel.module.recommend.friendbroadcast.data.c> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetPublishedListRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            f<com.yy.hiyo.channel.module.recommend.friendbroadcast.data.c> r0 = this.g;
            long r1 = r5;
            if (r4 != null) goto L5;
            r4 = "";
        L5:
            r0.a(r1, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetPublishedListRes) r1, r2, r4);
        }

        public void x(@NotNull GetPublishedListRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.w(r2, r3, r5);
            if (q(r3) == false) goto L5;
            f<com.yy.hiyo.channel.module.recommend.friendbroadcast.data.c> r4 = this.g;
            List<PublishedItem> r6 = r2.items;
            Intrinsics.checkNotNullExpressionValue(r6, "message.items");
            Page r7 = r2.page;
            Intrinsics.checkNotNullExpressionValue(r7, "message.page");
            r4.onSuccess(new com.yy.hiyo.channel.module.recommend.friendbroadcast.data.c(r6, r7));
            return;
        L5:
            f<com.yy.hiyo.channel.module.recommend.friendbroadcast.data.c> r8 = this.g;
            if (r5 != null) goto L8;
            r5 = "";
        L8:
            r8.a(r3, r5);
        }
    }

    public static final class c implements f<com.yy.hiyo.channel.module.recommend.friendbroadcast.data.c> {
        final /* synthetic */ a a;
        final /* synthetic */ t<m<com.yy.appbase.common.k<PublishedItem>>> b;

        c(a r1, t<m<com.yy.appbase.common.k<PublishedItem>>> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
            com.yy.base.logger.m.d("FriendBroadcastListRepository", "requestLoadMore fail (curpage:" + this.a.d() + ") code=" + r4 + ", msg=" + r6, new Object[0]);
            this.a.f().q(Boolean.FALSE);
            this.b.q(m.a.a(r4, r6));
        }

        public void b(@Nullable com.yy.hiyo.channel.module.recommend.friendbroadcast.data.c r7) {
            com.yy.base.logger.m.l("FriendBroadcastListRepository", "requestLoadMore onSuccess(curpage:" + this.a.d() + ')', new Object[0]);
            t<Boolean> r0 = this.a.f();
            Boolean r2 = Boolean.FALSE;
            r0.q(r2);
            if (r7 == null) goto L5;
            a.a(this.a, r7.b());
            this.a.e().q(Boolean.valueOf(this.a.d().e()));
            this.b.q(m.a.b(new com.yy.appbase.common.a(r7.a(), this.a.d().e())));
            this.a.h().addAll(r7.a());
            return;
        L5:
            this.a.e().q(r2);
            this.b.q(m.a.b(new com.yy.appbase.common.a(r.m(), false, 2, null)));
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(com.yy.hiyo.channel.module.recommend.friendbroadcast.data.c r1) {
            b(r1);
        }
    }

    public static final class d extends k<GetNewPublishCountRes> {
        final /* synthetic */ a g;

        d(a r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetNewPublishCountRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            com.yy.base.logger.m.l("FriendBroadcastListRepository", "requestNewPublishCount fail (curpage:" + this.g.d() + ") code=" + r4 + ", msg=" + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetNewPublishCountRes) r1, r2, r4);
        }

        public void x(@NotNull GetNewPublishCountRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            if (q(r3) == false) goto L5;
            this.g.g().q(Integer.valueOf((int) r2.count.longValue()));
            return;
        L5:
            com.yy.base.logger.m.l("FriendBroadcastListRepository", "requestNewPublishCount fail (curpage:" + this.g.d() + ") code=" + r3 + ", msg=" + r5, new Object[0]);
        }
    }

    public static final class e implements f<com.yy.hiyo.channel.module.recommend.friendbroadcast.data.c> {
        final /* synthetic */ a a;
        final /* synthetic */ t<m<com.yy.appbase.common.k<PublishedItem>>> b;

        e(a r1, t<m<com.yy.appbase.common.k<PublishedItem>>> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
            com.yy.base.logger.m.d("FriendBroadcastListRepository", "requestRefresh fail code=" + r4 + ", msg=" + r6, new Object[0]);
            this.a.f().q(Boolean.FALSE);
            this.b.q(m.a.a(r4, r6));
        }

        public void b(@Nullable com.yy.hiyo.channel.module.recommend.friendbroadcast.data.c r7) {
            com.yy.base.logger.m.l("FriendBroadcastListRepository", "requestRefresh onSuccess(curpage:" + this.a.d() + ')', new Object[0]);
            t<Boolean> r0 = this.a.f();
            Boolean r2 = Boolean.FALSE;
            r0.q(r2);
            this.a.h().clear();
            if (r7 == null) goto L5;
            a.a(this.a, r7.b());
            this.a.e().q(Boolean.valueOf(this.a.d().e()));
            this.b.q(m.a.b(new j(r7.a(), this.a.d().e())));
            this.a.h().addAll(r7.a());
            return;
        L5:
            this.a.e().q(r2);
            this.a.d().a();
            this.b.q(m.a.b(new j(r.m(), false, 2, null)));
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(com.yy.hiyo.channel.module.recommend.friendbroadcast.data.c r1) {
            b(r1);
        }
    }

    static {
        f = new C1436a(null);
    }

    public a() {
        t<Boolean> r0 = new t();
        this.a = r0;
        this.b = new ArrayList();
        this.c = new t();
        this.d = new t();
        this.e = new com.yy.hiyo.channel.module.recommend.friendbroadcast.data.b();
        r0.q(Boolean.FALSE);
    }

    public static final /* synthetic */ void a(a r0, Page r1) {
        r0.b(r1);
    }

    private final void b(Page r4) {
        com.yy.hiyo.channel.module.recommend.friendbroadcast.data.b r0 = this.e;
        Long r1 = r4.offset;
        Intrinsics.checkNotNullExpressionValue(r1, "page.offset");
        r0.f(r1.longValue());
        com.yy.hiyo.channel.module.recommend.friendbroadcast.data.b r2 = this.e;
        Long r3 = r4.snap;
        Intrinsics.checkNotNullExpressionValue(r3, "page.snap");
        r2.g(r3.longValue());
        com.yy.hiyo.channel.module.recommend.friendbroadcast.data.b r5 = this.e;
        Long r6 = r4.total;
        Intrinsics.checkNotNullExpressionValue(r6, "page.total");
        r5.h(r6.longValue());
    }

    public final void c(@NotNull com.yy.hiyo.channel.module.recommend.friendbroadcast.data.b r4, @NotNull f<com.yy.hiyo.channel.module.recommend.friendbroadcast.data.c> r5) {
        Intrinsics.checkNotNullParameter(r4, "pagingInfo");
        Intrinsics.checkNotNullParameter(r5, "callback");
        Page r6 = new Page.Builder().snap(Long.valueOf(r4.c())).limit(20L).offset(Long.valueOf(r4.b())).total(Long.valueOf(r4.d())).build();
        GetPublishedListReq.Builder r7 = new GetPublishedListReq.Builder().page(r6);
        com.yy.hiyo.proto.r.o().H(r7.build(), new b(r5));
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.friendbroadcast.data.b d() {
        return this.e;
    }

    @NotNull
    public final t<Boolean> e() {
        return this.c;
    }

    @NotNull
    public final t<Boolean> f() {
        return this.a;
    }

    @NotNull
    public final t<Integer> g() {
        return this.d;
    }

    @NotNull
    public final List<PublishedItem> h() {
        return this.b;
    }

    @NotNull
    public final LiveData<m<com.yy.appbase.common.k<PublishedItem>>> i() {
        t r0 = new t();
        this.a.q(Boolean.TRUE);
        c(this.e, new c(this, r0));
        return r0;
    }

    public final void j() {
        GetNewPublishCountReq r0 = new GetNewPublishCountReq.Builder().snap(Long.valueOf(this.e.c())).build();
        com.yy.hiyo.proto.r.o().H(r0, new d(this));
    }

    @NotNull
    public final LiveData<m<com.yy.appbase.common.k<PublishedItem>>> k() {
        t r0 = new t();
        com.yy.hiyo.channel.module.recommend.friendbroadcast.data.b r1 = this.e;
        r1.g(0);
        r1.f(0);
        c(r1, new e(this, r0));
        return r0;
    }
}
