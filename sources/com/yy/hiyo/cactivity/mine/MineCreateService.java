package com.yy.hiyo.cactivity.mine;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.hiyo.cactivity.mine.base.AbsPageData;
import com.yy.hiyo.proto.p0;
import common.Page;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.GetMyCreateActsReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class MineCreateService implements com.yy.hiyo.cactivity.mine.base.a {

    @NotNull
    private final AbsPageData a;

    public MineCreateService() {
        this.a = new AbsPageData(null, 0, 3, null);
    }

    public static final /* synthetic */ AbsPageData d(MineCreateService r0) {
        return r0.a;
    }

    @Override // com.yy.hiyo.cactivity.mine.base.a
    @NotNull
    public AbsPageData a() {
        return this.a;
    }

    @Override // com.yy.hiyo.cactivity.mine.base.a
    public void b(@Nullable final com.yy.appbase.callback.b<Object> r4) {
        Page r0 = new Page.Builder().limit(20L).offset(0L).snap(0L).build();
        GetMyCreateActsReq r1 = new GetMyCreateActsReq.Builder().page(r0).build();
        p0.a r2 = p0.a;
        Object r3 = net.ihago.channel.srv.callact.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r3, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r1, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.channel.srv.callact.a) ((com.yy.hiyo.proto.l) r3)).p(r1).a().a(new MineCreateService$requestRefresh$1(this, r4)).a(new MineCreateService$requestRefresh$2(r4));
    }

    @Override // com.yy.hiyo.cactivity.mine.base.a
    public void c(@Nullable final com.yy.appbase.callback.b<Object> r4) {
        GetMyCreateActsReq r0 = new GetMyCreateActsReq.Builder().page(this.a.getCurPage()).build();
        p0.a r1 = p0.a;
        Object r2 = net.ihago.channel.srv.callact.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r2, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.channel.srv.callact.a) ((com.yy.hiyo.proto.l) r2)).p(r0).a().a(new MineCreateService$requestLoadMore$1(this, r4)).a(new MineCreateService$requestLoadMore$2(r4));
    }
}
