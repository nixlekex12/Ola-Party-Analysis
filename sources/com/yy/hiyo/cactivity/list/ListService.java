package com.yy.hiyo.cactivity.list;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.cactivity.base.bean.RoomListData;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import common.Page;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.GetRoomActsReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ListService implements com.yy.hiyo.cactivity.base.service.g {

    @NotNull
    public static final a b = null;

    @NotNull
    private final kotlin.j a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public ListService() {
        this.a = kotlin.k.b(ListService$roomListCache$2.INSTANCE);
    }

    private final com.yy.base.cache.e<RoomListData> g() {
        Object r0 = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-roomListCache>(...)");
        return (com.yy.base.cache.e) r0;
    }

    @Override // com.yy.hiyo.cactivity.base.service.g
    @NotNull
    public RoomListData a(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        RoomListData r5 = g().m(com.yy.base.cache.h.a(new Object[]{r4}));
        Intrinsics.checkNotNullExpressionValue(r5, "roomListCache.get(JCacheKey.buildCacheKey(cid))");
        return r5;
    }

    @Override // com.yy.hiyo.cactivity.base.service.g
    public void b(@NotNull com.yy.hiyo.cactivity.base.param.d r1) {
        com.yy.hiyo.cactivity.base.service.g.a.c(this, r1);
    }

    @Override // com.yy.hiyo.cactivity.base.service.g
    public void c(@NotNull com.yy.hiyo.cactivity.base.param.d r1) {
        com.yy.hiyo.cactivity.base.service.g.a.e(this, r1);
    }

    @Override // com.yy.hiyo.cactivity.base.service.g
    public void d(@Nullable AbstractWindow r1) {
        com.yy.hiyo.cactivity.base.service.g.a.a(this, r1);
    }

    @Override // com.yy.hiyo.cactivity.base.service.g
    public void e() {
        com.yy.hiyo.cactivity.base.service.g.a.d(this);
    }

    @Override // com.yy.hiyo.cactivity.base.service.g
    public void f(@NotNull final String r5) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        final RoomListData r0 = a(r5);
        GetRoomActsReq r1 = new GetRoomActsReq.Builder().cid(r5).page(r0.getCurPage()).build();
        p0.a r2 = p0.a;
        Object r3 = net.ihago.channel.srv.callact.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r3, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r1, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.channel.srv.callact.a) ((l) r3)).t(r1).a().a(new ListService$loadMore$1(r5, r0)).a(new ListService$loadMore$2(r5));
    }

    @Override // com.yy.hiyo.cactivity.base.service.g
    public void refresh(@NotNull final String r4) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        Page r0 = new Page.Builder().limit(20L).offset(0L).snap(0L).build();
        GetRoomActsReq r1 = new GetRoomActsReq.Builder().cid(r4).page(r0).build();
        p0.a r2 = p0.a;
        Object r3 = net.ihago.channel.srv.callact.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r3, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r1, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.channel.srv.callact.a) ((l) r3)).t(r1).a().a(new AnonymousClass1(r4, this)).a(new AnonymousClass2(r4));
    }
}
