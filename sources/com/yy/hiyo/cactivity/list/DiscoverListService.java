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
import net.ihago.channel.srv.callact.GetRecommendListReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class DiscoverListService implements com.yy.hiyo.cactivity.base.service.g {

    @NotNull
    public static final a b = null;

    @NotNull
    private RoomListData a;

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

    public DiscoverListService() {
        this.a = new RoomListData("discover_list");
    }

    @Override // com.yy.hiyo.cactivity.base.service.g
    @NotNull
    public RoomListData a(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        return this.a;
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
        GetRecommendListReq r1 = new GetRecommendListReq.Builder().page(r0.getCurPage()).build();
        p0.a r2 = p0.a;
        Object r3 = net.ihago.channel.srv.callact.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r3, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r1, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.channel.srv.callact.a) ((l) r3)).r(r1).a().a(new DiscoverListService$loadMore$1(r5, r0)).a(new DiscoverListService$loadMore$2(r5));
    }

    @Override // com.yy.hiyo.cactivity.base.service.g
    public void refresh(@NotNull final String r4) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        Page r0 = new Page.Builder().limit(20L).offset(0L).snap(0L).build();
        GetRecommendListReq r1 = new GetRecommendListReq.Builder().page(r0).build();
        p0.a r2 = p0.a;
        Object r3 = net.ihago.channel.srv.callact.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r3, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r1, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.channel.srv.callact.a) ((l) r3)).r(r1).a().a(new AnonymousClass1(r4, this)).a(new AnonymousClass2(r4));
    }
}
