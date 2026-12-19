package com.yy.hiyo.cactivity.hall;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.hiyo.cactivity.mine.base.AbsPageData;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import common.Page;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.GetRecommendListReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class HallListService implements com.yy.hiyo.cactivity.mine.base.a {

    @NotNull
    private final String a;
    private final int b;

    @NotNull
    private final AbsPageData c;

    public HallListService(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "tabId");
        this.a = r2;
        this.b = r3;
        this.c = new AbsPageData(r2, r3);
    }

    public static final /* synthetic */ boolean d(HallListService r0, String r1) {
        return r0.f(r1);
    }

    public static final /* synthetic */ AbsPageData e(HallListService r0) {
        return r0.c;
    }

    private final boolean f(String r4) {
        Iterator<Object> r0 = this.c.getList().iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        Object r1 = r0.next();
        if ((r1 instanceof com.yy.hiyo.cactivity.base.bean.a) == false) goto L4;
        if (Intrinsics.c(((com.yy.hiyo.cactivity.base.bean.a) r1).a(), r4) == false) goto L4;
        return true;
    L11:
        return false;
    }

    @Override // com.yy.hiyo.cactivity.mine.base.a
    @NotNull
    public AbsPageData a() {
        return this.c;
    }

    @Override // com.yy.hiyo.cactivity.mine.base.a
    public void b(@Nullable final com.yy.appbase.callback.b<Object> r4) {
        Page r0 = new Page.Builder().limit(20L).offset(0L).snap(0L).build();
        GetRecommendListReq r1 = new GetRecommendListReq.Builder().tab_id(this.a).flag(Integer.valueOf(this.b)).page(r0).build();
        p0.a r2 = p0.a;
        Object r3 = net.ihago.channel.srv.callact.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r3, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r1, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.channel.srv.callact.a) ((l) r3)).r(r1).a().a(new HallListService$requestRefresh$1(this, r4)).a(new HallListService$requestRefresh$2(r4));
    }

    @Override // com.yy.hiyo.cactivity.mine.base.a
    public void c(@Nullable final com.yy.appbase.callback.b<Object> r4) {
        GetRecommendListReq r0 = new GetRecommendListReq.Builder().tab_id(this.a).page(this.c.getCurPage()).build();
        p0.a r1 = p0.a;
        Object r2 = net.ihago.channel.srv.callact.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r2, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.channel.srv.callact.a) ((l) r2)).r(r0).a().a(new HallListService$requestLoadMore$1(this, r4)).a(new HallListService$requestLoadMore$2(r4));
    }
}
