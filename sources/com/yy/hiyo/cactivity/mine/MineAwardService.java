package com.yy.hiyo.cactivity.mine;

import androidx.annotation.Keep;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.cactivity.mine.base.AbsPageData;
import com.yy.hiyo.proto.p0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.GetWinAwardsReq;
import net.ihago.channel.srv.callact.WinAward;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class MineAwardService implements com.yy.hiyo.cactivity.mine.base.a {

    @NotNull
    private final net.ihago.channel.srv.callact.a a;

    @NotNull
    private final AbsPageData b;

    @Keep
    @Nullable
    private t receiveNotify;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ MineAwardService a;

        public a(MineAwardService r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            t r0 = MineAwardService.f(this.a);
            if (r0 == null) goto L6;
            z.i().t(com.yy.appbase.notify.a.h1, r0);
            return;
        }
    }

    public MineAwardService() {
        p0.a r0 = p0.a;
        Object r1 = net.ihago.channel.srv.callact.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        this.a = (net.ihago.channel.srv.callact.a) ((com.yy.hiyo.proto.l) r1);
        this.b = new AbsPageData(null, 0, 3, null);
    }

    public static /* synthetic */ void d(Function1 r0, MineAwardService r1, y r2) {
        h(r0, r1, r2);
    }

    public static final /* synthetic */ AbsPageData e(MineAwardService r0) {
        return r0.b;
    }

    public static final /* synthetic */ t f(MineAwardService r0) {
        return r0.receiveNotify;
    }

    private static final void h(Function1 r2, MineAwardService r3, y r4) {
        Intrinsics.checkNotNullParameter(r2, "$next");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.base.logger.m.l("MineAward", "receiveAward success notify, " + r4.b, new Object[0]);
        r2.invoke(Boolean.TRUE);
        u.X(new a(r3), 0);
    }

    @Override // com.yy.hiyo.cactivity.mine.base.a
    @NotNull
    public AbsPageData a() {
        return this.b;
    }

    @Override // com.yy.hiyo.cactivity.mine.base.a
    public void b(@Nullable final com.yy.appbase.callback.b<Object> r4) {
        this.a.u(new GetWinAwardsReq(this.b.getCurPage())).a().a(new MineAwardService$requestRefresh$1(this, r4)).a(new MineAwardService$requestRefresh$2(r4));
    }

    @Override // com.yy.hiyo.cactivity.mine.base.a
    public void c(@Nullable final com.yy.appbase.callback.b<Object> r4) {
        this.a.u(new GetWinAwardsReq(this.b.getCurPage())).a().a(new MineAwardService$requestLoadMore$1(this, r4)).a(new MineAwardService$requestLoadMore$2(r4));
    }

    public final void g(@NotNull WinAward r4, @NotNull final Function1<? super Boolean, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "award");
        Intrinsics.checkNotNullParameter(r5, "next");
        com.yy.base.logger.m.l("MineAward", "receiveAward rank_type " + r4.rank_type + ", act_id " + r4.act_info.act_id + ", cid " + r4.act_info.cid, new Object[0]);
        t r0 = new i(r5, this);
        this.receiveNotify = r0;
        z.i().p(com.yy.appbase.notify.a.h1, r0);
        ((i0) ServiceManagerProxy.getService(i0.class)).nO("hago://channel/receiveActivityAward?cid=" + r4.act_info.cid + "&act_id=" + r4.act_info.act_id + "&receive_location=3");
    }
}
