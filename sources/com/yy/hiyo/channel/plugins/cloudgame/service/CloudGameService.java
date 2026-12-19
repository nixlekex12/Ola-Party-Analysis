package com.yy.hiyo.channel.plugins.cloudgame.service;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.proto.j0;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import common.Result;
import java.util.List;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.ymicro.srv.cloudgaming.GetGiftConfReq;
import net.ihago.ymicro.srv.cloudgaming.GetRoomGameStatusReq;
import net.ihago.ymicro.srv.cloudgaming.GetRoomGameStatusRes;
import net.ihago.ymicro.srv.cloudgaming.LaunchGameReq;
import net.ihago.ymicro.srv.cloudgaming.LaunchGameRes;
import net.matrix.room.api.like.LikeReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class CloudGameService extends b {

    @NotNull
    private final j d;
    private volatile long f;
    private volatile boolean g;

    @NotNull
    private final Object h;

    public CloudGameService(@NotNull com.yy.hiyo.channel.base.service.j r3) {
        Intrinsics.checkNotNullParameter(r3, "channel");
        super(r3);
        this.d = k.b(CloudGameService$mRpcService$2.INSTANCE);
        this.f = 1;
        this.h = new Object();
    }

    public static /* synthetic */ void bi(CloudGameService r0) {
        hi(r0);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.base.service.j ci(CloudGameService r0) {
        return r0.a;
    }

    public static final /* synthetic */ String fi(CloudGameService r0, Result r1) {
        return r0.oi(r1);
    }

    private final void gi() {
        u.r(new a(this), 500);
    }

    private static final void hi(final CloudGameService r6) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        Object r0 = r6.h;
        monitor-enter(r0);
        long r1 = r6.f;     // Catch: Throwable -> L8
        r6.f = 1;     // Catch: Throwable -> L8
        r6.g = false;     // Catch: Throwable -> L8
        Unit r4 = Unit.a;     // Catch: Throwable -> L8
        monitor-exit(r0);
        m.l("CloudGameService", "doLike waitingCount: " + r1, new Object[0]);
        p0.a r2 = p0.a;
        Object r3 = net.matrix.room.api.like.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r3, "T::class.java.newInstance()");
        LikeReq r5 = new LikeReq.Builder().room_id(r6.a.e()).like_num(Long.valueOf(r1)).build();
        Intrinsics.checkNotNullExpressionValue(r5, "Builder()\n              …num(waitingCount).build()");
        ((net.matrix.room.api.like.a) ((l) r3)).a(r5).a().a(new CloudGameService$doLike$1$2(r6)).a(CloudGameService$doLike$1$3.INSTANCE);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    private final net.ihago.ymicro.srv.cloudgaming.a ki() {
        return (net.ihago.ymicro.srv.cloudgaming.a) this.d.getValue();
    }

    private final String oi(Result r3) {
        return "Result(errcode=" + r3.errcode + ", errmsg=" + r3.errmsg + ')';
    }

    @Override // com.yy.hiyo.channel.plugins.cloudgame.service.b
    public void Nh() {
        Object r0 = this.h;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.g == false) goto L7;
        this.f++;     // Catch: Throwable -> L10
    L8:
        monitor-exit(r0);
        return;
    L7:
        this.g = true;     // Catch: Throwable -> L10
        gi();     // Catch: Throwable -> L10
        Unit r1 = Unit.a;     // Catch: Throwable -> L10
        goto L8
    }

    @Override // com.yy.hiyo.channel.plugins.cloudgame.service.b
    public void Th(@Nullable final com.yy.hiyo.proto.callback.k<GetRoomGameStatusRes> r4) {
        m.l("CloudGameService", "requestCurrentStatus", new Object[0]);
        ki().c(new GetRoomGameStatusReq()).d(this.a.e()).a().a(new CloudGameService$requestCurrentStatus$1(this, r4)).a(new CloudGameService$requestCurrentStatus$2(r4));
    }

    @Override // com.yy.hiyo.channel.plugins.cloudgame.service.b
    public void Wh(@NotNull String r4, @NotNull String r5, @NotNull final Function1<? super List<? extends GiftItemInfo>, Unit> r6) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        Intrinsics.checkNotNullParameter(r5, "gid");
        Intrinsics.checkNotNullParameter(r6, "callback");
        m.l("CloudGameService", "requestGiftList cid: " + r4 + ", gid: " + r5, new Object[0]);
        GetGiftConfReq r7 = new GetGiftConfReq.Builder().gid(r5).build();
        net.ihago.ymicro.srv.cloudgaming.a r0 = ki();
        Intrinsics.checkNotNullExpressionValue(r7, HiAnalyticsConstant.Direction.REQUEST);
        r0.b(r7).d(r4).a().a(new CloudGameService$requestGiftList$1(this, r6)).a(CloudGameService$requestGiftList$2.INSTANCE);
    }

    @Override // com.yy.hiyo.channel.plugins.cloudgame.service.b
    public void Zh(@NotNull String r11, @NotNull String r12, @NotNull final com.yy.hiyo.proto.callback.k<LaunchGameRes> r13) {
        Intrinsics.checkNotNullParameter(r11, "gid");
        Intrinsics.checkNotNullParameter(r12, "clientSession");
        Intrinsics.checkNotNullParameter(r13, "callback");
        m.l("CloudGameService", "requestServerSession gid: " + r11, new Object[0]);
        j0.a.a(ki().d(new LaunchGameReq(r11, r12, Boolean.FALSE)), false, null, 15000, 3, null).d(this.a.e()).a().a(new CloudGameService$requestServerSession$1(this, r13)).a(new CloudGameService$requestServerSession$2(r13));
    }
}
